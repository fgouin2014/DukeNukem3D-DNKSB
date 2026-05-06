package kawa.standard;

import gnu.expr.Expression;
import kawa.lang.Syntax;
import kawa.lang.Translator;

/* JADX INFO: loaded from: classes.dex */
public class define_alias extends Syntax {
    public static final define_alias define_alias = new define_alias();

    static {
        define_alias.setName("define-alias");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
    @Override // kawa.lang.Syntax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean scanForDefinitions(gnu.lists.Pair r17, java.util.Vector r18, gnu.expr.ScopeExp r19, kawa.lang.Translator r20) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kawa.standard.define_alias.scanForDefinitions(gnu.lists.Pair, java.util.Vector, gnu.expr.ScopeExp, kawa.lang.Translator):boolean");
    }

    @Override // kawa.lang.Syntax
    public Expression rewrite(Object obj, Translator tr) {
        return tr.syntaxError("define-alias is only allowed in a <body>");
    }
}
