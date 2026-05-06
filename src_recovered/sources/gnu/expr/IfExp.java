package gnu.expr;

import gnu.bytecode.Type;
import gnu.mapping.CallContext;
import gnu.mapping.OutPort;

/* JADX INFO: loaded from: classes.dex */
public class IfExp extends Expression {
    Expression else_clause;
    Expression test;
    Expression then_clause;

    public IfExp(Expression i, Expression t, Expression e) {
        this.test = i;
        this.then_clause = t;
        this.else_clause = e;
    }

    public Expression getTest() {
        return this.test;
    }

    public Expression getThenClause() {
        return this.then_clause;
    }

    public Expression getElseClause() {
        return this.else_clause;
    }

    protected final Language getLanguage() {
        return Language.getDefaultLanguage();
    }

    @Override // gnu.expr.Expression
    protected boolean mustCompile() {
        return false;
    }

    @Override // gnu.expr.Expression, gnu.mapping.Procedure
    public void apply(CallContext ctx) throws Throwable {
        if (getLanguage().isTrue(this.test.eval(ctx))) {
            this.then_clause.apply(ctx);
        } else if (this.else_clause != null) {
            this.else_clause.apply(ctx);
        }
    }

    Expression select(boolean truth) {
        return truth ? this.then_clause : this.else_clause == null ? QuoteExp.voidExp : this.else_clause;
    }

    @Override // gnu.expr.Expression
    public void compile(Compilation comp, Target target) {
        compile(this.test, this.then_clause, this.else_clause == null ? QuoteExp.voidExp : this.else_clause, comp, target);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0096 A[PHI: r5
  0x0096: PHI (r5v1 'falseLabel' gnu.bytecode.Label) = 
  (r5v0 'falseLabel' gnu.bytecode.Label)
  (r5v0 'falseLabel' gnu.bytecode.Label)
  (r5v0 'falseLabel' gnu.bytecode.Label)
  (r5v2 'falseLabel' gnu.bytecode.Label)
 binds: [B:32:0x0076, B:34:0x007f, B:36:0x008a, B:38:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void compile(gnu.expr.Expression r11, gnu.expr.Expression r12, gnu.expr.Expression r13, gnu.expr.Compilation r14, gnu.expr.Target r15) {
        /*
            gnu.expr.Language r6 = r14.getLanguage()
            gnu.bytecode.CodeAttr r2 = r14.getCode()
            r5 = 0
            boolean r10 = r15 instanceof gnu.expr.ConditionalTarget
            if (r10 == 0) goto L74
            boolean r10 = r13 instanceof gnu.expr.QuoteExp
            if (r10 == 0) goto L74
            r4 = 1
            r10 = r13
            gnu.expr.QuoteExp r10 = (gnu.expr.QuoteExp) r10
            java.lang.Object r9 = r10.getValue()
            boolean r10 = r6.isTrue(r9)
            if (r10 == 0) goto L6e
            r10 = r15
            gnu.expr.ConditionalTarget r10 = (gnu.expr.ConditionalTarget) r10
            gnu.bytecode.Label r5 = r10.ifTrue
        L24:
            if (r5 != 0) goto L2b
            gnu.bytecode.Label r5 = new gnu.bytecode.Label
            r5.<init>(r2)
        L2b:
            if (r11 != r12) goto L98
            boolean r10 = r15 instanceof gnu.expr.ConditionalTarget
            if (r10 == 0) goto L98
            boolean r10 = r12 instanceof gnu.expr.ReferenceExp
            if (r10 == 0) goto L98
            r7 = 1
            r10 = r15
            gnu.expr.ConditionalTarget r10 = (gnu.expr.ConditionalTarget) r10
            gnu.bytecode.Label r8 = r10.ifTrue
        L3b:
            gnu.expr.ConditionalTarget r3 = new gnu.expr.ConditionalTarget
            r3.<init>(r8, r5, r6)
            if (r7 == 0) goto L45
            r10 = 0
            r3.trueBranchComesFirst = r10
        L45:
            r11.compile(r14, r3)
            r2.emitIfThen()
            if (r7 != 0) goto L57
            r8.define(r2)
            gnu.bytecode.Variable r1 = r14.callContextVar
            r12.compileWithPosition(r14, r15)
            r14.callContextVar = r1
        L57:
            if (r4 != 0) goto La3
            r2.emitElse()
            r5.define(r2)
            gnu.bytecode.Variable r1 = r14.callContextVar
            if (r13 != 0) goto L9f
            gnu.mapping.Values r10 = gnu.mapping.Values.empty
            r14.compileConstant(r10, r15)
        L68:
            r14.callContextVar = r1
        L6a:
            r2.emitFi()
            return
        L6e:
            r10 = r15
            gnu.expr.ConditionalTarget r10 = (gnu.expr.ConditionalTarget) r10
            gnu.bytecode.Label r5 = r10.ifFalse
            goto L24
        L74:
            boolean r10 = r13 instanceof gnu.expr.ExitExp
            if (r10 == 0) goto L96
            r10 = r13
            gnu.expr.ExitExp r10 = (gnu.expr.ExitExp) r10
            gnu.expr.Expression r10 = r10.result
            boolean r10 = r10 instanceof gnu.expr.QuoteExp
            if (r10 == 0) goto L96
            r10 = r13
            gnu.expr.ExitExp r10 = (gnu.expr.ExitExp) r10
            gnu.expr.BlockExp r0 = r10.block
            gnu.expr.Target r10 = r0.exitTarget
            boolean r10 = r10 instanceof gnu.expr.IgnoreTarget
            if (r10 == 0) goto L96
            gnu.bytecode.ExitableBlock r10 = r0.exitableBlock
            gnu.bytecode.Label r5 = r10.exitIsGoto()
            if (r5 == 0) goto L96
            r4 = 1
            goto L24
        L96:
            r4 = 0
            goto L24
        L98:
            r7 = 0
            gnu.bytecode.Label r8 = new gnu.bytecode.Label
            r8.<init>(r2)
            goto L3b
        L9f:
            r13.compileWithPosition(r14, r15)
            goto L68
        La3:
            r2.setUnreachable()
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.expr.IfExp.compile(gnu.expr.Expression, gnu.expr.Expression, gnu.expr.Expression, gnu.expr.Compilation, gnu.expr.Target):void");
    }

    @Override // gnu.expr.Expression
    protected <R, D> R visit(ExpVisitor<R, D> visitor, D d) {
        return visitor.visitIfExp(this, d);
    }

    @Override // gnu.expr.Expression
    protected <R, D> void visitChildren(ExpVisitor<R, D> visitor, D d) {
        this.test = visitor.visitAndUpdate(this.test, d);
        if (visitor.exitValue == null) {
            this.then_clause = visitor.visitAndUpdate(this.then_clause, d);
        }
        if (visitor.exitValue == null && this.else_clause != null) {
            this.else_clause = visitor.visitAndUpdate(this.else_clause, d);
        }
    }

    @Override // gnu.expr.Expression
    public Type getType() {
        Type t1 = this.then_clause.getType();
        Type t2 = this.else_clause == null ? Type.voidType : this.else_clause.getType();
        return Language.unionType(t1, t2);
    }

    @Override // gnu.expr.Expression
    public void print(OutPort out) {
        out.startLogicalBlock("(If ", false, ")");
        out.setIndentation(-2, false);
        this.test.print(out);
        out.writeSpaceLinear();
        this.then_clause.print(out);
        if (this.else_clause != null) {
            out.writeSpaceLinear();
            this.else_clause.print(out);
        }
        out.endLogicalBlock(")");
    }
}
