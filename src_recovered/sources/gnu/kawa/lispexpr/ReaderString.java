package gnu.kawa.lispexpr;

import android.support.v7.appcompat.R;
import gnu.mapping.InPort;
import gnu.text.Lexer;
import gnu.text.LineBufferedReader;
import gnu.text.SyntaxException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ReaderString extends ReadTableEntry {
    @Override // gnu.kawa.lispexpr.ReadTableEntry
    public Object read(Lexer in, int ch, int count) throws SyntaxException, IOException {
        return readString(in, ch, count);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [gnu.text.Lexer] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [char] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r3v0 */
    public static String readString(Lexer lexer, int i, int i2) throws SyntaxException, IOException {
        int i3;
        int i4 = lexer.tokenBufferLength;
        LineBufferedReader port = lexer.getPort();
        char c = 0;
        char escape = i;
        if (port instanceof InPort) {
            c = ((InPort) port).readState;
            ((InPort) port).readState = (char) i;
        }
        while (true) {
            ?? r3 = escape;
            if (r3 == 13) {
                try {
                    escape = port.read();
                    if (escape == 10) {
                        continue;
                    }
                } finally {
                    lexer.tokenBufferLength = i4;
                    if (port instanceof InPort) {
                        ((InPort) port).readState = c;
                    }
                }
            } else if (port.pos < port.limit && r3 != 10) {
                char[] cArr = port.buffer;
                int i5 = port.pos;
                port.pos = i5 + 1;
                escape = cArr[i5];
            } else {
                escape = port.read();
            }
            if (escape != i) {
                switch (escape) {
                    case 13:
                        if (port.getConvertCR()) {
                            i3 = 10;
                            escape = escape;
                        } else {
                            i3 = 13;
                            escape = 32;
                        }
                        lexer.tokenBufferAppend(i3);
                        continue;
                    case R.styleable.Theme_textColorAlertDialogListItem /* 92 */:
                        if (lexer instanceof LispReader) {
                            escape = ((LispReader) lexer).readEscape();
                        } else {
                            escape = port.read();
                        }
                        if (escape == -2) {
                            escape = 10;
                        }
                        break;
                }
                if (escape < 0) {
                    lexer.eofError("unexpected EOF in string literal");
                }
                lexer.tokenBufferAppend(escape);
            } else {
                return new String(lexer.tokenBuffer, i4, lexer.tokenBufferLength - i4).intern();
            }
        }
    }
}
