package gnu.kawa.lispexpr;

import android.support.v7.appcompat.R;
import com.appybuilder.iab.v3.Constants;
import gnu.bytecode.Access;
import gnu.expr.Keyword;
import gnu.expr.QuoteExp;
import gnu.expr.Special;
import gnu.kawa.util.GeneralHashTable;
import gnu.lists.Convert;
import gnu.lists.FString;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.lists.PairWithPosition;
import gnu.lists.Sequence;
import gnu.mapping.Environment;
import gnu.mapping.InPort;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.Symbol;
import gnu.mapping.Values;
import gnu.math.Complex;
import gnu.math.DComplex;
import gnu.math.DFloNum;
import gnu.math.IntNum;
import gnu.math.RatNum;
import gnu.math.RealNum;
import gnu.text.Char;
import gnu.text.Lexer;
import gnu.text.LineBufferedReader;
import gnu.text.PrettyWriter;
import gnu.text.SourceMessages;
import gnu.text.SyntaxException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class LispReader extends Lexer {
    static final int SCM_COMPLEX = 1;
    public static final int SCM_NUMBERS = 1;
    public static final char TOKEN_ESCAPE_CHAR = 65535;
    protected boolean seenEscapes;
    GeneralHashTable<Integer, Object> sharedStructureTable;

    public LispReader(LineBufferedReader port) {
        super(port);
    }

    public LispReader(LineBufferedReader port, SourceMessages messages) {
        super(port, messages);
    }

    public final void readNestedComment(char c1, char c2) throws SyntaxException, IOException {
        int commentNesting = 1;
        int startLine = this.port.getLineNumber();
        int startColumn = this.port.getColumnNumber();
        do {
            int c = read();
            if (c == 124) {
                c = read();
                if (c == c1) {
                    commentNesting--;
                }
            } else if (c == c1 && (c = read()) == c2) {
                commentNesting++;
            }
            if (c < 0) {
                eofError("unexpected end-of-file in " + c1 + c2 + " comment starting here", startLine + 1, startColumn - 1);
                return;
            }
        } while (commentNesting > 0);
    }

    static char getReadCase() {
        try {
            String read_case_string = Environment.getCurrent().get("symbol-read-case", "P").toString();
            char read_case = read_case_string.charAt(0);
            if (read_case != 'P') {
                if (read_case == 'u') {
                    return 'U';
                }
                if (read_case == 'd' || read_case == 'l' || read_case == 'L') {
                    return 'D';
                }
                if (read_case == 'i') {
                    return Access.INNERCLASS_CONTEXT;
                }
                return read_case;
            }
            return read_case;
        } catch (Exception e) {
            return 'P';
        }
    }

    public Object readValues(int ch, ReadTable rtable) throws SyntaxException, IOException {
        return readValues(ch, rtable.lookup(ch), rtable);
    }

    public Object readValues(int ch, ReadTableEntry entry, ReadTable rtable) throws SyntaxException, IOException {
        int startPos = this.tokenBufferLength;
        this.seenEscapes = false;
        int kind = entry.getKind();
        switch (kind) {
            case 0:
                String err = "invalid character #\\" + ((char) ch);
                if (this.interactive) {
                    fatal(err);
                } else {
                    error(err);
                }
                return Values.empty;
            case 1:
                return Values.empty;
            case 2:
            case 3:
            case 4:
            default:
                return readAndHandleToken(ch, startPos, rtable);
            case 5:
            case 6:
                return entry.read(this, ch, -1);
        }
    }

    protected Object readAndHandleToken(int ch, int startPos, ReadTable rtable) throws SyntaxException, IOException {
        int j;
        Object value;
        readToken(ch, getReadCase(), rtable);
        int endPos = this.tokenBufferLength;
        if (this.seenEscapes || (value = parseNumber(this.tokenBuffer, startPos, endPos - startPos, (char) 0, 0, 1)) == null || (value instanceof String)) {
            char readCase = getReadCase();
            if (readCase == 'I') {
                int upperCount = 0;
                int lowerCount = 0;
                int i = startPos;
                while (i < endPos) {
                    char ci = this.tokenBuffer[i];
                    if (ci == 65535) {
                        i++;
                    } else if (Character.isLowerCase(ci)) {
                        lowerCount++;
                    } else if (Character.isUpperCase(ci)) {
                        upperCount++;
                    }
                    i++;
                }
                if (lowerCount == 0) {
                    readCase = 'D';
                } else if (upperCount == 0) {
                    readCase = 'U';
                } else {
                    readCase = 'P';
                }
            }
            boolean handleUri = endPos >= startPos + 2 && this.tokenBuffer[endPos + (-1)] == '}' && this.tokenBuffer[endPos + (-2)] != 65535 && peek() == 58;
            int packageMarker = -1;
            int lbrace = -1;
            int rbrace = -1;
            int braceNesting = 0;
            int i2 = startPos;
            int j2 = startPos;
            while (i2 < endPos) {
                char ci2 = this.tokenBuffer[i2];
                if (ci2 == 65535) {
                    i2++;
                    if (i2 < endPos) {
                        j = j2 + 1;
                        this.tokenBuffer[j2] = this.tokenBuffer[i2];
                    } else {
                        j = j2;
                    }
                } else {
                    if (handleUri) {
                        if (ci2 == '{') {
                            if (lbrace < 0) {
                                lbrace = j2;
                            } else if (braceNesting == 0) {
                            }
                            braceNesting++;
                        } else if (ci2 == '}' && braceNesting - 1 >= 0 && braceNesting == 0 && rbrace < 0) {
                            rbrace = j2;
                        }
                    }
                    if (braceNesting <= 0) {
                        if (ci2 == ':') {
                            packageMarker = packageMarker >= 0 ? -1 : j2;
                        } else if (readCase == 'U') {
                            ci2 = Character.toUpperCase(ci2);
                        } else if (readCase == 'D') {
                            ci2 = Character.toLowerCase(ci2);
                        }
                    }
                    j = j2 + 1;
                    this.tokenBuffer[j2] = ci2;
                }
                i2++;
                j2 = j;
            }
            int endPos2 = j2;
            int len = endPos2 - startPos;
            if (lbrace >= 0 && rbrace > lbrace) {
                String prefix = lbrace > 0 ? new String(this.tokenBuffer, startPos, lbrace - startPos) : null;
                int lbrace2 = lbrace + 1;
                String uri = new String(this.tokenBuffer, lbrace2, rbrace - lbrace2);
                read();
                int ch2 = read();
                Object rightOperand = readValues(ch2, rtable.lookup(ch2), rtable);
                if (!(rightOperand instanceof SimpleSymbol)) {
                    error("expected identifier in symbol after '{URI}:'");
                }
                Object value2 = Symbol.valueOf(rightOperand.toString(), uri, prefix);
                return value2;
            }
            if (rtable.initialColonIsKeyword && packageMarker == startPos && len > 1) {
                int startPos2 = startPos + 1;
                String str = new String(this.tokenBuffer, startPos2, endPos2 - startPos2);
                Object value3 = Keyword.make(str.intern());
                return value3;
            }
            if (rtable.finalColonIsKeyword && packageMarker == endPos2 - 1 && (len > 1 || this.seenEscapes)) {
                String str2 = new String(this.tokenBuffer, startPos, len - 1);
                Object value4 = Keyword.make(str2.intern());
                return value4;
            }
            Object value5 = rtable.makeSymbol(new String(this.tokenBuffer, startPos, len));
            return value5;
        }
        return value;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        unread(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void readToken(int r9, char r10, gnu.kawa.lispexpr.ReadTable r11) throws gnu.text.SyntaxException, java.io.IOException {
        /*
            r8 = this;
            r7 = 65535(0xffff, float:9.1834E-41)
            r5 = 1
            r2 = 0
            r0 = 0
        L6:
            if (r9 >= 0) goto L10
            if (r2 == 0) goto L36
            java.lang.String r6 = "unexpected EOF between escapes"
            r8.eofError(r6)
        L10:
            gnu.kawa.lispexpr.ReadTableEntry r1 = r11.lookup(r9)
            int r3 = r1.getKind()
            if (r3 != 0) goto L37
            if (r2 == 0) goto L27
            r8.tokenBufferAppend(r7)
            r8.tokenBufferAppend(r9)
        L22:
            int r9 = r8.read()
            goto L6
        L27:
            r6 = 125(0x7d, float:1.75E-43)
            if (r9 != r6) goto L33
            int r0 = r0 + (-1)
            if (r0 < 0) goto L33
            r8.tokenBufferAppend(r9)
            goto L22
        L33:
            r8.unread(r9)
        L36:
            return
        L37:
            char r6 = r11.postfixLookupOperator
            if (r9 != r6) goto L52
            if (r2 != 0) goto L52
            gnu.text.LineBufferedReader r6 = r8.port
            int r4 = r6.peek()
            char r6 = r11.postfixLookupOperator
            if (r4 != r6) goto L4b
            r8.unread(r9)
            goto L36
        L4b:
            boolean r6 = r8.validPostfixLookupStart(r4, r11)
            if (r6 == 0) goto L52
            r3 = 5
        L52:
            r6 = 3
            if (r3 != r6) goto L7a
            int r9 = r8.read()
            if (r9 >= 0) goto L61
            java.lang.String r6 = "unexpected EOF after single escape"
            r8.eofError(r6)
        L61:
            boolean r6 = r11.hexEscapeAfterBackslash
            if (r6 == 0) goto L71
            r6 = 120(0x78, float:1.68E-43)
            if (r9 == r6) goto L6d
            r6 = 88
            if (r9 != r6) goto L71
        L6d:
            int r9 = r8.readHexEscape()
        L71:
            r8.tokenBufferAppend(r7)
            r8.tokenBufferAppend(r9)
            r8.seenEscapes = r5
            goto L22
        L7a:
            r6 = 4
            if (r3 != r6) goto L85
            if (r2 != 0) goto L83
            r2 = r5
        L80:
            r8.seenEscapes = r5
            goto L22
        L83:
            r2 = 0
            goto L80
        L85:
            if (r2 == 0) goto L8e
            r8.tokenBufferAppend(r7)
            r8.tokenBufferAppend(r9)
            goto L22
        L8e:
            switch(r3) {
                case 1: goto L92;
                case 2: goto L96;
                case 3: goto L91;
                case 4: goto La5;
                case 5: goto Laa;
                case 6: goto La0;
                default: goto L91;
            }
        L91:
            goto L22
        L92:
            r8.unread(r9)
            goto L36
        L96:
            r6 = 123(0x7b, float:1.72E-43)
            if (r9 != r6) goto La0
            gnu.kawa.lispexpr.ReadTableEntry r6 = gnu.kawa.lispexpr.ReadTableEntry.brace
            if (r1 != r6) goto La0
            int r0 = r0 + 1
        La0:
            r8.tokenBufferAppend(r9)
            goto L22
        La5:
            r2 = 1
            r8.seenEscapes = r5
            goto L22
        Laa:
            r8.unread(r9)
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.lispexpr.LispReader.readToken(int, char, gnu.kawa.lispexpr.ReadTable):void");
    }

    public Object readObject() throws SyntaxException, IOException {
        int line;
        int column;
        Object value;
        char saveReadState = ((InPort) this.port).readState;
        int startPos = this.tokenBufferLength;
        ((InPort) this.port).readState = ' ';
        try {
            ReadTable rtable = ReadTable.getCurrent();
            do {
                line = this.port.getLineNumber();
                column = this.port.getColumnNumber();
                int ch = this.port.read();
                if (ch < 0) {
                    return Sequence.eofValue;
                }
                value = readValues(ch, rtable);
            } while (value == Values.empty);
            return handlePostfix(value, rtable, line, column);
        } finally {
            this.tokenBufferLength = startPos;
            ((InPort) this.port).readState = saveReadState;
        }
    }

    protected boolean validPostfixLookupStart(int ch, ReadTable rtable) throws IOException {
        if (ch < 0 || ch == 58 || ch == rtable.postfixLookupOperator) {
            return false;
        }
        if (ch == 44) {
            return true;
        }
        int kind = rtable.lookup(ch).getKind();
        return kind == 2 || kind == 6 || kind == 4 || kind == 3;
    }

    Object handlePostfix(Object value, ReadTable rtable, int line, int column) throws SyntaxException, IOException {
        if (value == QuoteExp.voidExp) {
            value = Values.empty;
        }
        while (true) {
            int ch = this.port.peek();
            if (ch < 0 || ch != rtable.postfixLookupOperator) {
                break;
            }
            this.port.read();
            int ch2 = this.port.peek();
            if (!validPostfixLookupStart(ch2, rtable)) {
                unread();
                break;
            }
            int ch3 = this.port.read();
            Object rightOperand = readValues(ch3, rtable.lookup(ch3), rtable);
            value = PairWithPosition.make(LispLanguage.lookup_sym, LList.list2(value, LList.list2(rtable.makeSymbol(LispLanguage.quasiquote_sym), rightOperand)), this.port.getName(), line + 1, column + 1);
        }
        return value;
    }

    private boolean isPotentialNumber(char[] buffer, int start, int end) {
        int sawDigits = 0;
        for (int i = start; i < end; i++) {
            char ch = buffer[i];
            if (Character.isDigit(ch)) {
                sawDigits++;
            } else if (ch == '-' || ch == '+') {
                if (i + 1 == end) {
                    return false;
                }
            } else {
                if (ch == '#') {
                    return true;
                }
                if (Character.isLetter(ch) || ch == '/' || ch == '_' || ch == '^') {
                    if (i == start) {
                        return false;
                    }
                } else if (ch != '.') {
                    return false;
                }
            }
        }
        return sawDigits > 0;
    }

    public static Object parseNumber(CharSequence str, int radix) {
        char[] buf;
        if (str instanceof FString) {
            buf = ((FString) str).data;
        } else {
            buf = str.toString().toCharArray();
        }
        int len = str.length();
        return parseNumber(buf, 0, len, (char) 0, radix, 1);
    }

    public static Object parseNumber(char[] buffer, int start, int count, char exactness, int radix, int flags) {
        int pos;
        int pos2;
        RealNum number;
        RealNum number2;
        RealNum number3;
        double d;
        char prev;
        int pos3;
        int end = start + count;
        if (start >= end) {
            return "no digits";
        }
        int pos4 = start + 1;
        char ch = buffer[start];
        while (ch == '#') {
            if (pos4 >= end) {
                return "no digits";
            }
            int pos5 = pos4 + 1;
            char ch2 = buffer[pos4];
            switch (ch2) {
                case R.styleable.Theme_searchViewStyle /* 66 */:
                case R.styleable.Theme_buttonStyleSmall /* 98 */:
                    if (radix != 0) {
                        return "duplicate radix specifier";
                    }
                    radix = 2;
                    pos3 = pos5;
                    break;
                    break;
                case R.styleable.Theme_listPreferredItemHeightSmall /* 68 */:
                case 'd':
                    if (radix != 0) {
                        return "duplicate radix specifier";
                    }
                    radix = 10;
                    pos3 = pos5;
                    break;
                    break;
                case R.styleable.Theme_listPreferredItemHeightLarge /* 69 */:
                case R.styleable.Theme_listPopupWindowStyle /* 73 */:
                case 'e':
                case 'i':
                    if (exactness != 0) {
                        if (exactness == ' ') {
                            return "non-prefix exactness specifier";
                        }
                        return "duplicate exactness specifier";
                    }
                    exactness = ch2;
                    pos3 = pos5;
                    break;
                    break;
                case R.styleable.Theme_listChoiceBackgroundIndicator /* 79 */:
                case Constants.BILLING_ERROR_CONSUME_FAILED /* 111 */:
                    if (radix != 0) {
                        return "duplicate radix specifier";
                    }
                    radix = 8;
                    pos3 = pos5;
                    break;
                    break;
                case R.styleable.Theme_alertDialogStyle /* 88 */:
                case 'x':
                    if (radix != 0) {
                        return "duplicate radix specifier";
                    }
                    radix = 16;
                    pos3 = pos5;
                    break;
                    break;
                default:
                    int value = 0;
                    while (true) {
                        int dig = Character.digit(ch2, 10);
                        if (dig >= 0) {
                            value = (value * 10) + dig;
                            if (pos5 >= end) {
                                return "missing letter after '#'";
                            }
                            ch2 = buffer[pos5];
                            pos5++;
                        } else if (ch2 == 'R' || ch2 == 'r') {
                            if (radix != 0) {
                                return "duplicate radix specifier";
                            }
                            if (value < 2 || value > 35) {
                                return "invalid radix specifier";
                            }
                            radix = value;
                            pos3 = pos5;
                        } else {
                            return "unknown modifier '#" + ch2 + '\'';
                        }
                        break;
                    }
                    break;
            }
            if (pos3 >= end) {
                return "no digits";
            }
            ch = buffer[pos3];
            pos4 = pos3 + 1;
        }
        if (exactness == 0) {
            exactness = ' ';
        }
        if (radix == 0) {
            int i = count;
            while (true) {
                i--;
                if (i < 0) {
                    radix = 10;
                } else if (buffer[start + i] == '.') {
                    radix = 10;
                }
            }
        }
        boolean negative = ch == '-';
        boolean numeratorNegative = negative;
        boolean sign_seen = ch == '-' || ch == '+';
        if (!sign_seen) {
            pos = pos4;
        } else {
            if (pos4 >= end) {
                return "no digits following sign";
            }
            pos = pos4 + 1;
            ch = buffer[pos4];
        }
        if ((ch == 'i' || ch == 'I') && pos == end && start == pos - 2 && (flags & 1) != 0) {
            char sign = buffer[start];
            if (sign != '+' && sign != '-') {
                return "no digits";
            }
            if (exactness == 'i' || exactness == 'I') {
                return new DComplex(0.0d, negative ? -1.0d : 1.0d);
            }
            return negative ? Complex.imMinusOne() : Complex.imOne();
        }
        int i2 = pos - 1;
        boolean hash_seen = false;
        int exp_seen = -1;
        int digits_start = -1;
        int decimal_point = -1;
        boolean underscore_seen = false;
        IntNum numerator = null;
        long lvalue = 0;
        while (true) {
            int digit = Character.digit(ch, radix);
            if (digit >= 0) {
                if (hash_seen && decimal_point < 0) {
                    return "digit after '#' in number";
                }
                if (digits_start < 0) {
                    digits_start = pos - 1;
                }
                lvalue = (((long) radix) * lvalue) + ((long) digit);
            } else {
                switch (ch) {
                    case '.':
                        if (decimal_point < 0) {
                            if (radix == 10) {
                                decimal_point = pos - 1;
                            }
                        }
                        break;
                    case '/':
                        if (numerator == null) {
                            if (digits_start >= 0) {
                                if (-1 < 0 && decimal_point < 0) {
                                    numerator = valueOf(buffer, digits_start, pos - digits_start, radix, negative, lvalue);
                                    digits_start = -1;
                                    lvalue = 0;
                                    negative = false;
                                    hash_seen = false;
                                    underscore_seen = false;
                                }
                            }
                        }
                        break;
                    case R.styleable.Theme_listPreferredItemHeightSmall /* 68 */:
                    case R.styleable.Theme_listPreferredItemHeightLarge /* 69 */:
                    case 'F':
                    case PrettyWriter.NEWLINE_LITERAL /* 76 */:
                    case 'S':
                    case 'd':
                    case 'e':
                    case 'f':
                    case 'l':
                    case 's':
                        if (pos == end || radix != 10) {
                            pos--;
                            break;
                        } else {
                            char next = buffer[pos];
                            int exp_pos = pos - 1;
                            if (next == '+' || next == '-') {
                                pos++;
                                if (pos >= end || Character.digit(buffer[pos], 10) < 0) {
                                }
                            } else {
                                if (Character.digit(next, 10) < 0) {
                                    pos--;
                                }
                                break;
                            }
                            if (-1 < 0) {
                                if (radix == 10) {
                                    if (digits_start >= 0) {
                                        exp_seen = exp_pos;
                                        do {
                                            pos++;
                                            if (pos >= end) {
                                                break;
                                            }
                                        } while (Character.digit(buffer[pos], 10) >= 0);
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        pos--;
                        break;
                }
                return "no digits";
            }
            if (pos != end) {
                ch = buffer[pos];
                pos++;
            }
        }
        char infnan = 0;
        if (digits_start < 0) {
            if (sign_seen && pos + 4 < end && buffer[pos + 3] == '.' && buffer[pos + 4] == '0') {
                if (buffer[pos] == 'i' && buffer[pos + 1] == 'n' && buffer[pos + 2] == 'f') {
                    infnan = 'i';
                } else if (buffer[pos] == 'n' && buffer[pos + 1] == 'a' && buffer[pos + 2] == 'n') {
                    infnan = 'n';
                }
            }
            if (infnan == 0) {
                return "no digits";
            }
            pos2 = pos + 5;
        } else {
            pos2 = pos;
        }
        if (hash_seen || underscore_seen) {
        }
        boolean inexact = exactness == 'i' || exactness == 'I' || (exactness == ' ' && hash_seen);
        char exp_char = 0;
        if (infnan != 0) {
            double d2 = infnan == 'i' ? Double.POSITIVE_INFINITY : Double.NaN;
            if (negative) {
                d2 = -d2;
            }
            number = new DFloNum(d2);
        } else if (exp_seen >= 0 || decimal_point >= 0) {
            if (digits_start > decimal_point && decimal_point >= 0) {
                digits_start = decimal_point;
            }
            if (numerator != null) {
                return "floating-point number after fraction symbol '/'";
            }
            String str = new String(buffer, digits_start, pos2 - digits_start);
            if (exp_seen >= 0) {
                exp_char = Character.toLowerCase(buffer[exp_seen]);
                if (exp_char != 'e') {
                    int prefix = exp_seen - digits_start;
                    str = str.substring(0, prefix) + 'e' + str.substring(prefix + 1);
                }
            }
            double d3 = Convert.parseDouble(str);
            if (negative) {
                d3 = -d3;
            }
            number = new DFloNum(d3);
        } else {
            IntNum iresult = valueOf(buffer, digits_start, pos2 - digits_start, radix, negative, lvalue);
            if (numerator == null) {
                number2 = iresult;
            } else if (iresult.isZero()) {
                boolean numeratorZero = numerator.isZero();
                if (inexact) {
                    if (numeratorZero) {
                        d = Double.NaN;
                    } else {
                        d = numeratorNegative ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
                    }
                    number3 = new DFloNum(d);
                } else {
                    if (numeratorZero) {
                        return "0/0 is undefined";
                    }
                    number3 = RatNum.make(numerator, iresult);
                }
                number2 = number3;
            } else {
                RealNum number4 = RatNum.make(numerator, iresult);
                number2 = number4;
            }
            if (inexact && number2.isExact()) {
                number = new DFloNum((numeratorNegative && number2.isZero()) ? -0.0d : number2.doubleValue());
            } else {
                number = number2;
            }
        }
        if (exactness == 'e' || exactness == 'E') {
            number = number.toExact();
        }
        if (pos2 < end) {
            int pos6 = pos2 + 1;
            char ch3 = buffer[pos2];
            if (ch3 == '@') {
                Object angle = parseNumber(buffer, pos6, end - pos6, exactness, 10, flags);
                if (!(angle instanceof String)) {
                    if (!(angle instanceof RealNum)) {
                        return "invalid complex polar constant";
                    }
                    RealNum rangle = (RealNum) angle;
                    if (number.isZero() && !rangle.isExact()) {
                        return new DFloNum(0.0d);
                    }
                    return Complex.polar(number, rangle);
                }
                return angle;
            }
            if (ch3 == '-' || ch3 == '+') {
                int pos7 = pos6 - 1;
                Object imag = parseNumber(buffer, pos7, end - pos7, exactness, 10, flags);
                if (imag instanceof String) {
                    return imag;
                }
                if (!(imag instanceof Complex)) {
                    return "invalid numeric constant (" + imag + ")";
                }
                Complex cimag = (Complex) imag;
                RealNum re = cimag.re();
                if (!re.isZero()) {
                    return "invalid numeric constant";
                }
                return Complex.make(number, cimag.im());
            }
            int lcount = 0;
            while (true) {
                if (Character.isLetter(ch3)) {
                    lcount++;
                    if (pos6 != end) {
                        ch3 = buffer[pos6];
                        pos6++;
                    }
                } else {
                    pos6--;
                }
            }
            if (lcount == 1 && ((prev = buffer[pos6 - 1]) == 'i' || prev == 'I')) {
                if (pos6 < end) {
                    return "junk after imaginary suffix 'i'";
                }
                return Complex.make(IntNum.zero(), number);
            }
            return "excess junk after number";
        }
        if ((number instanceof DFloNum) && exp_char > 0 && exp_char != 'e') {
            double d4 = number.doubleValue();
            switch (exp_char) {
                case 'd':
                    break;
                case 'f':
                case 's':
                    break;
                case 'l':
                    break;
            }
            return "no digits";
        }
        return number;
    }

    private static IntNum valueOf(char[] buffer, int digits_start, int number_of_digits, int radix, boolean negative, long lvalue) {
        if (number_of_digits + radix > 28) {
            return IntNum.valueOf(buffer, digits_start, number_of_digits, radix, negative);
        }
        if (negative) {
            lvalue = -lvalue;
        }
        return IntNum.make(lvalue);
    }

    public int readEscape() throws SyntaxException, IOException {
        int c = read();
        if (c >= 0) {
            return readEscape(c);
        }
        eofError("unexpected EOF in character literal");
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a9 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int readEscape(int r11) throws gnu.text.SyntaxException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.lispexpr.LispReader.readEscape(int):int");
    }

    public int readHexEscape() throws SyntaxException, IOException {
        int d;
        int c = 0;
        while (true) {
            d = read();
            int v = Character.digit((char) d, 16);
            if (v < 0) {
                break;
            }
            c = (c << 4) + v;
        }
        if (d != 59 && d >= 0) {
            unread(d);
        }
        return c;
    }

    public final Object readObject(int c) throws SyntaxException, IOException {
        unread(c);
        return readObject();
    }

    public Object readCommand() throws SyntaxException, IOException {
        return readObject();
    }

    protected Object makeNil() {
        return LList.Empty;
    }

    protected Pair makePair(Object car, int line, int column) {
        return makePair(car, LList.Empty, line, column);
    }

    protected Pair makePair(Object car, Object cdr, int line, int column) {
        String pname = this.port.getName();
        return (pname == null || line < 0) ? Pair.make(car, cdr) : PairWithPosition.make(car, cdr, pname, line + 1, column + 1);
    }

    protected void setCdr(Object pair, Object cdr) {
        ((Pair) pair).setCdrBackdoor(cdr);
    }

    public static Object readNumberWithRadix(int previous, LispReader reader, int radix) throws SyntaxException, IOException {
        int startPos = reader.tokenBufferLength - previous;
        reader.readToken(reader.read(), 'P', ReadTable.getCurrent());
        int endPos = reader.tokenBufferLength;
        if (startPos == endPos) {
            reader.error("missing numeric token");
            return IntNum.zero();
        }
        Object result = parseNumber(reader.tokenBuffer, startPos, endPos - startPos, (char) 0, radix, 0);
        if (result instanceof String) {
            reader.error((String) result);
            return IntNum.zero();
        }
        if (result == null) {
            reader.error("invalid numeric constant");
            return IntNum.zero();
        }
        return result;
    }

    public static Object readCharacter(LispReader reader) throws SyntaxException, IOException {
        int ch = reader.read();
        if (ch < 0) {
            reader.eofError("unexpected EOF in character literal");
        }
        int startPos = reader.tokenBufferLength;
        reader.tokenBufferAppend(ch);
        reader.readToken(reader.read(), 'D', ReadTable.getCurrent());
        char[] tokenBuffer = reader.tokenBuffer;
        int length = reader.tokenBufferLength - startPos;
        if (length == 1) {
            return Char.make(tokenBuffer[startPos]);
        }
        String name = new String(tokenBuffer, startPos, length);
        int ch2 = Char.nameToChar(name);
        if (ch2 >= 0) {
            return Char.make(ch2);
        }
        char c = tokenBuffer[startPos];
        if (c == 'x' || c == 'X') {
            int value = 0;
            for (int i = 1; i != length; i++) {
                int v = Character.digit(tokenBuffer[startPos + i], 16);
                if (v >= 0 && (value = (value * 16) + v) <= 1114111) {
                }
            }
            return Char.make(value);
        }
        int ch3 = Character.digit((int) c, 8);
        if (ch3 >= 0) {
            int value2 = ch3;
            for (int i2 = 1; i2 != length; i2++) {
                int ch4 = Character.digit(tokenBuffer[startPos + i2], 8);
                if (ch4 >= 0) {
                    value2 = (value2 * 8) + ch4;
                }
            }
            return Char.make(value2);
        }
        reader.error("unknown character name: " + name);
        return Char.make(63);
    }

    public static Object readSpecial(LispReader reader) throws SyntaxException, IOException {
        int ch = reader.read();
        if (ch < 0) {
            reader.eofError("unexpected EOF in #! special form");
        }
        if (ch == 47 && reader.getLineNumber() == 0 && reader.getColumnNumber() == 3) {
            ReaderIgnoreRestOfLine.getInstance().read(reader, 35, 1);
            return Values.empty;
        }
        int startPos = reader.tokenBufferLength;
        reader.tokenBufferAppend(ch);
        reader.readToken(reader.read(), 'D', ReadTable.getCurrent());
        int length = reader.tokenBufferLength - startPos;
        String name = new String(reader.tokenBuffer, startPos, length);
        if (name.equals("optional")) {
            return Special.optional;
        }
        if (name.equals("rest")) {
            return Special.rest;
        }
        if (name.equals("key")) {
            return Special.key;
        }
        if (name.equals("eof")) {
            return Special.eof;
        }
        if (name.equals("void")) {
            return QuoteExp.voidExp;
        }
        if (name.equals("default")) {
            return Special.dfault;
        }
        if (name.equals("undefined")) {
            return Special.undefined;
        }
        if (name.equals("abstract")) {
            return Special.abstractSpecial;
        }
        if (name.equals("null")) {
            return null;
        }
        reader.error("unknown named constant #!" + name);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static gnu.lists.SimpleVector readSimpleVector(gnu.kawa.lispexpr.LispReader r11, char r12) throws gnu.text.SyntaxException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.lispexpr.LispReader.readSimpleVector(gnu.kawa.lispexpr.LispReader, char):gnu.lists.SimpleVector");
    }
}
