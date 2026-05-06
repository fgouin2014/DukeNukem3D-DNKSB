package kawa.standard;

import gnu.expr.Declaration;
import gnu.expr.ScopeExp;
import gnu.lists.Pair;
import gnu.mapping.Symbol;
import java.util.Vector;
import kawa.lang.Syntax;
import kawa.lang.Translator;

/* JADX INFO: loaded from: classes.dex */
public class define_variable extends Syntax {
    public static final define_variable define_variable = new define_variable();

    static {
        define_variable.setName("define-variable");
    }

    @Override // kawa.lang.Syntax
    public boolean scanForDefinitions(Pair st, Vector forms, ScopeExp defs, Translator tr) {
        if (!(st.getCdr() instanceof Pair)) {
            return super.scanForDefinitions(st, forms, defs, tr);
        }
        Pair p = (Pair) st.getCdr();
        Object sym = p.getCar();
        if ((sym instanceof String) || (sym instanceof Symbol)) {
            if (defs.lookup(sym) != null) {
                tr.error('e', "duplicate declaration for '" + sym + "'");
            }
            Declaration decl = defs.addDeclaration(sym);
            tr.push(decl);
            decl.setSimple(false);
            decl.setPrivate(true);
            decl.setFlag(268697600L);
            decl.setCanRead(true);
            decl.setCanWrite(true);
            decl.setIndirectBinding(true);
            st = Translator.makePair(st, this, Translator.makePair(p, decl, p.getCdr()));
        }
        forms.addElement(st);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007b  */
    @Override // kawa.lang.Syntax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public gnu.expr.Expression rewriteForm(gnu.lists.Pair r9, kawa.lang.Translator r10) {
        /*
            r8 = this;
            r7 = 1
            java.lang.Object r1 = r9.getCdr()
            r4 = 0
            r0 = 0
            boolean r5 = r1 instanceof gnu.lists.Pair
            if (r5 == 0) goto L5c
            r2 = r1
            gnu.lists.Pair r2 = (gnu.lists.Pair) r2
            java.lang.Object r1 = r2.getCar()
            boolean r5 = r1 instanceof java.lang.String
            if (r5 != 0) goto L1a
            boolean r5 = r1 instanceof gnu.mapping.Symbol
            if (r5 == 0) goto L37
        L1a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r8.getName()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = " is only allowed in a <body>"
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            gnu.expr.Expression r3 = r10.syntaxError(r5)
        L36:
            return r3
        L37:
            boolean r5 = r1 instanceof gnu.expr.Declaration
            if (r5 == 0) goto L5c
            java.lang.Object r0 = r2.getCar()
            gnu.expr.Declaration r0 = (gnu.expr.Declaration) r0
            java.lang.Object r1 = r2.getCdr()
            boolean r5 = r1 instanceof gnu.lists.Pair
            if (r5 == 0) goto L7b
            r2 = r1
            gnu.lists.Pair r2 = (gnu.lists.Pair) r2
            java.lang.Object r5 = r2.getCdr()
            gnu.lists.LList r6 = gnu.lists.LList.Empty
            if (r5 != r6) goto L7b
            java.lang.Object r5 = r2.getCar()
            gnu.expr.Expression r4 = r10.rewrite(r5)
        L5c:
            if (r0 != 0) goto L81
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "invalid syntax for "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = r8.getName()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            gnu.expr.Expression r3 = r10.syntaxError(r5)
            goto L36
        L7b:
            gnu.lists.LList r5 = gnu.lists.LList.Empty
            if (r1 == r5) goto L5c
            r0 = 0
            goto L5c
        L81:
            if (r4 != 0) goto L86
            gnu.expr.QuoteExp r3 = gnu.expr.QuoteExp.voidExp
            goto L36
        L86:
            gnu.expr.SetExp r3 = new gnu.expr.SetExp
            r3.<init>(r0, r4)
            r3.setDefining(r7)
            r3.setSetIfUnbound(r7)
            if (r0 == 0) goto L36
            r3.setBinding(r0)
            gnu.expr.ScopeExp r5 = r0.context
            boolean r5 = r5 instanceof gnu.expr.ModuleExp
            if (r5 == 0) goto La3
            boolean r5 = r0.getCanWrite()
            if (r5 == 0) goto La3
            r4 = 0
        La3:
            r0.noteValue(r4)
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: kawa.standard.define_variable.rewriteForm(gnu.lists.Pair, kawa.lang.Translator):gnu.expr.Expression");
    }
}
