package gnu.kawa.lispexpr;

import android.support.v7.appcompat.R;
import gnu.bytecode.Access;
import gnu.bytecode.Type;
import gnu.expr.Keyword;
import gnu.kawa.reflect.Invoke;
import gnu.kawa.util.GeneralHashTable;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.mapping.InPort;
import gnu.mapping.Procedure;
import gnu.mapping.Symbol;
import gnu.mapping.Values;
import gnu.text.Lexer;
import gnu.text.LineBufferedReader;
import gnu.text.SyntaxException;
import java.io.IOException;
import java.util.regex.Pattern;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public class ReaderDispatchMisc extends ReadTableEntry {
    private static ReaderDispatchMisc instance = new ReaderDispatchMisc();
    protected int code;

    public static ReaderDispatchMisc getInstance() {
        return instance;
    }

    public ReaderDispatchMisc() {
        this.code = -1;
    }

    public ReaderDispatchMisc(int code) {
        this.code = code;
    }

    @Override // gnu.kawa.lispexpr.ReadTableEntry
    public Object read(Lexer in, int ch, int count) throws SyntaxException, IOException {
        GeneralHashTable<Integer, Object> map;
        Object list;
        int length;
        Object objApplyN;
        LineBufferedReader port;
        LispReader reader = (LispReader) in;
        char saveReadState = 0;
        if (this.code >= 0) {
            ch = this.code;
        }
        switch (ch) {
            case 33:
                return LispReader.readSpecial(reader);
            case 35:
                if ((in instanceof LispReader) && (map = ((LispReader) in).sharedStructureTable) != null) {
                    Integer key = Integer.valueOf(count);
                    Object object = map.get(key, in);
                    if (object != in) {
                        return object;
                    }
                }
                in.error("an unrecognized #n# back-reference was read");
                return Values.empty;
            case 44:
                if (reader.getPort().peek() == 40 && (length = LList.listLength((list = reader.readObject()), false)) > 0 && (((Pair) list).getCar() instanceof Symbol)) {
                    String name = ((Pair) list).getCar().toString();
                    Object proc = ReadTable.getCurrent().getReaderCtor(name);
                    if (proc == null) {
                        in.error("unknown reader constructor " + name);
                    } else if (!(proc instanceof Procedure) && !(proc instanceof Type)) {
                        in.error("reader constructor must be procedure or type name");
                    } else {
                        int length2 = length - 1;
                        int parg = proc instanceof Type ? 1 : 0;
                        Object[] args = new Object[parg + length2];
                        Object argList = ((Pair) list).getCdr();
                        for (int i = 0; i < length2; i++) {
                            Pair pair = (Pair) argList;
                            args[parg + i] = pair.getCar();
                            argList = pair.getCdr();
                        }
                        try {
                            if (parg > 0) {
                                args[0] = proc;
                                objApplyN = Invoke.make.applyN(args);
                            } else {
                                objApplyN = ((Procedure) proc).applyN(args);
                            }
                            return objApplyN;
                        } catch (Throwable ex) {
                            in.error("caught " + ex + " applying reader constructor " + name);
                        }
                    }
                } else {
                    in.error("a non-empty list starting with a symbol must follow #,");
                }
                return Boolean.FALSE;
            case 47:
                return readRegex(in, ch, count);
            case R.styleable.Theme_toolbarNavigationButtonStyle /* 58 */:
                int startPos = reader.tokenBufferLength;
                reader.readToken(reader.read(), 'P', ReadTable.getCurrent());
                String name2 = new String(reader.tokenBuffer, startPos, reader.tokenBufferLength - startPos);
                reader.tokenBufferLength = startPos;
                return Keyword.make(name2.intern());
            case R.styleable.Theme_popupMenuStyle /* 59 */:
                port = reader.getPort();
                if (port instanceof InPort) {
                    saveReadState = ((InPort) port).readState;
                    ((InPort) port).readState = ';';
                }
                try {
                    reader.readObject();
                    if (port instanceof InPort) {
                        ((InPort) port).readState = saveReadState;
                    }
                    return Values.empty;
                } finally {
                }
            case R.styleable.Theme_editTextColor /* 61 */:
                Object object2 = reader.readObject();
                if (!(in instanceof LispReader)) {
                    return object2;
                }
                LispReader lin = (LispReader) in;
                GeneralHashTable<Integer, Object> map2 = lin.sharedStructureTable;
                if (map2 == null) {
                    map2 = new GeneralHashTable<>();
                    lin.sharedStructureTable = map2;
                }
                map2.put(Integer.valueOf(count), object2);
                return object2;
            case R.styleable.Theme_searchViewStyle /* 66 */:
                return LispReader.readNumberWithRadix(0, reader, 2);
            case R.styleable.Theme_listPreferredItemHeightSmall /* 68 */:
                return LispReader.readNumberWithRadix(0, reader, 10);
            case R.styleable.Theme_listPreferredItemHeightLarge /* 69 */:
            case R.styleable.Theme_listPopupWindowStyle /* 73 */:
                reader.tokenBufferAppend(35);
                reader.tokenBufferAppend(ch);
                return LispReader.readNumberWithRadix(2, reader, 0);
            case 70:
                int ch2 = in.peek();
                if (Character.isDigit((char) ch2)) {
                    return LispReader.readSimpleVector(reader, Access.FIELD_CONTEXT);
                }
                return Boolean.FALSE;
            case R.styleable.Theme_listChoiceBackgroundIndicator /* 79 */:
                return LispReader.readNumberWithRadix(0, reader, 8);
            case 82:
                if (count > 36) {
                    in.error("the radix " + count + " is too big (max is 36)");
                    count = 36;
                }
                return LispReader.readNumberWithRadix(0, reader, count);
            case 83:
            case R.styleable.Theme_colorControlHighlight /* 85 */:
                return LispReader.readSimpleVector(reader, (char) ch);
            case R.styleable.Theme_colorControlActivated /* 84 */:
                return Boolean.TRUE;
            case R.styleable.Theme_alertDialogStyle /* 88 */:
                return LispReader.readNumberWithRadix(0, reader, 16);
            case R.styleable.Theme_textColorAlertDialogListItem /* 92 */:
                return LispReader.readCharacter(reader);
            case 124:
                port = reader.getPort();
                if (port instanceof InPort) {
                    saveReadState = ((InPort) port).readState;
                    ((InPort) port).readState = '|';
                }
                try {
                    reader.readNestedComment('#', '|');
                    if (port instanceof InPort) {
                        ((InPort) port).readState = saveReadState;
                    }
                    return Values.empty;
                } finally {
                }
            default:
                in.error("An invalid #-construct was read.");
                return Values.empty;
        }
    }

    public static Pattern readRegex(Lexer in, int ch, int count) throws SyntaxException, IOException {
        int startPos = in.tokenBufferLength;
        LineBufferedReader port = in.getPort();
        char saveReadState = 0;
        int flags = 0;
        if (port instanceof InPort) {
            saveReadState = ((InPort) port).readState;
            ((InPort) port).readState = IOUtils.DIR_SEPARATOR_UNIX;
        }
        while (true) {
            try {
                int c = port.read();
                if (c < 0) {
                    in.eofError("unexpected EOF in regex literal");
                }
                if (c == ch) {
                    break;
                }
                if (c == 92) {
                    c = port.read();
                    if ((c != 32 && c != 9 && c != 13 && c != 10) || !(in instanceof LispReader) || (c = ((LispReader) in).readEscape(c)) != -2) {
                        if (c < 0) {
                            in.eofError("unexpected EOF in regex literal");
                        }
                        if (c != ch) {
                            in.tokenBufferAppend(92);
                        }
                    }
                }
                in.tokenBufferAppend(c);
            } finally {
                in.tokenBufferLength = startPos;
                if (port instanceof InPort) {
                    ((InPort) port).readState = saveReadState;
                }
            }
        }
        String pattern = new String(in.tokenBuffer, startPos, in.tokenBufferLength - startPos);
        while (true) {
            int c2 = in.peek();
            if (c2 == 105 || c2 == 73) {
                flags |= 66;
            } else if (c2 == 115 || c2 == 83) {
                flags |= 32;
            } else if (c2 == 109 || c2 == 77) {
                flags |= 8;
            } else {
                if (!Character.isLetter(c2)) {
                    break;
                }
                in.error("unrecognized regex option '" + ((char) c2) + '\'');
            }
            in.skip();
        }
        return Pattern.compile(pattern, flags);
    }
}
