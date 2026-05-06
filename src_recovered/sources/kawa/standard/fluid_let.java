package kawa.standard;

import gnu.expr.Declaration;
import gnu.expr.Expression;
import gnu.expr.FluidLetExp;
import gnu.expr.ReferenceExp;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.mapping.Symbol;
import kawa.lang.Syntax;
import kawa.lang.SyntaxForm;
import kawa.lang.Translator;

/* JADX INFO: loaded from: classes.dex */
public class fluid_let extends Syntax {
    public static final fluid_let fluid_let = new fluid_let();
    Expression defaultInit;
    boolean star;

    static {
        fluid_let.setName("fluid-set");
    }

    public fluid_let(boolean star, Expression defaultInit) {
        this.star = star;
        this.defaultInit = defaultInit;
    }

    public fluid_let() {
        this.star = false;
    }

    @Override // kawa.lang.Syntax
    public Expression rewrite(Object obj, Translator tr) {
        if (!(obj instanceof Pair)) {
            return tr.syntaxError("missing let arguments");
        }
        Pair pair = (Pair) obj;
        return rewrite(pair.getCar(), pair.getCdr(), tr);
    }

    public Expression rewrite(Object obj, Object obj2, Translator translator) {
        Expression referenceExp;
        int length = this.star ? 1 : LList.length(obj);
        Expression[] expressionArr = new Expression[length];
        FluidLetExp fluidLetExp = new FluidLetExp(expressionArr);
        for (int i = 0; i < length; i++) {
            Pair pair = (Pair) obj;
            Object objPushPositionOf = translator.pushPositionOf(pair);
            try {
                Object car = pair.getCar();
                if ((car instanceof String) || (car instanceof Symbol)) {
                    referenceExp = this.defaultInit;
                } else {
                    if (car instanceof Pair) {
                        Pair pair2 = (Pair) car;
                        if ((pair2.getCar() instanceof String) || (pair2.getCar() instanceof Symbol) || (pair2.getCar() instanceof SyntaxForm)) {
                            car = pair2.getCar();
                            if (car instanceof SyntaxForm) {
                                car = ((SyntaxForm) car).getDatum();
                            }
                            if (pair2.getCdr() == LList.Empty) {
                                referenceExp = this.defaultInit;
                            } else {
                                if (pair2.getCdr() instanceof Pair) {
                                    Pair pair3 = (Pair) pair2.getCdr();
                                    if (pair3.getCdr() == LList.Empty) {
                                        referenceExp = translator.rewrite(pair3.getCar());
                                    }
                                }
                                break;
                            }
                        }
                    }
                    break;
                }
                Declaration declarationAddDeclaration = fluidLetExp.addDeclaration(car);
                Declaration declarationLookup = translator.lexical.lookup(car, false);
                if (declarationLookup != null) {
                    declarationLookup.maybeIndirectBinding(translator);
                    declarationAddDeclaration.base = declarationLookup;
                    declarationLookup.setFluid(true);
                    declarationLookup.setCanWrite(true);
                }
                declarationAddDeclaration.setCanWrite(true);
                declarationAddDeclaration.setFluid(true);
                declarationAddDeclaration.setIndirectBinding(true);
                if (referenceExp == null) {
                    referenceExp = new ReferenceExp(car);
                }
                expressionArr[i] = referenceExp;
                declarationAddDeclaration.noteValue(null);
                obj = pair.getCdr();
                translator.popPositionOf(objPushPositionOf);
            } finally {
                translator.popPositionOf(objPushPositionOf);
            }
        }
        translator.push(fluidLetExp);
        if (this.star && obj != LList.Empty) {
            fluidLetExp.body = rewrite(obj, obj2, translator);
        } else {
            fluidLetExp.body = translator.rewrite_body(obj2);
        }
        translator.pop(fluidLetExp);
        Expression expressionSyntaxError = fluidLetExp;
        return expressionSyntaxError;
    }
}
