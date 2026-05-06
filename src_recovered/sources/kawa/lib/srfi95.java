package kawa.lib;

import android.support.v4.app.FragmentTransaction;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleInfo;
import gnu.expr.ModuleMethod;
import gnu.kawa.functions.AddOp;
import gnu.kawa.functions.DivideOp;
import gnu.kawa.lispexpr.LangObjType;
import gnu.lists.Consumer;
import gnu.lists.FVector;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.lists.Sequence;
import gnu.mapping.CallContext;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.Values;
import gnu.mapping.WrongType;
import gnu.math.IntNum;
import kawa.standard.Scheme;
import kawa.standard.append;

/* JADX INFO: compiled from: srfi95.scm */
/* JADX INFO: loaded from: classes.dex */
public class srfi95 extends ModuleBody {
    public static final ModuleMethod $Pcsort$Mnlist;
    public static final ModuleMethod $Pcsort$Mnvector;
    public static final ModuleMethod $Pcvector$Mnsort$Ex;
    static final ModuleMethod identity;
    public static final ModuleMethod merge;
    public static final ModuleMethod merge$Ex;
    public static final ModuleMethod sort;
    public static final ModuleMethod sort$Ex;
    public static final ModuleMethod sorted$Qu;
    static final SimpleSymbol Lit12 = (SimpleSymbol) new SimpleSymbol("sort").readResolve();
    static final SimpleSymbol Lit11 = (SimpleSymbol) new SimpleSymbol("%sort-vector").readResolve();
    static final SimpleSymbol Lit10 = (SimpleSymbol) new SimpleSymbol("%vector-sort!").readResolve();
    static final SimpleSymbol Lit9 = (SimpleSymbol) new SimpleSymbol("sort!").readResolve();
    static final SimpleSymbol Lit8 = (SimpleSymbol) new SimpleSymbol("%sort-list").readResolve();
    static final SimpleSymbol Lit7 = (SimpleSymbol) new SimpleSymbol("merge!").readResolve();
    static final SimpleSymbol Lit6 = (SimpleSymbol) new SimpleSymbol("merge").readResolve();
    static final SimpleSymbol Lit5 = (SimpleSymbol) new SimpleSymbol("sorted?").readResolve();
    static final SimpleSymbol Lit4 = (SimpleSymbol) new SimpleSymbol("identity").readResolve();
    static final IntNum Lit3 = IntNum.make(0);
    static final IntNum Lit2 = IntNum.make(1);
    static final IntNum Lit1 = IntNum.make(2);
    static final IntNum Lit0 = IntNum.make(-1);
    public static final srfi95 $instance = new srfi95();

    public static void $PcSortVector(Sequence sequence, Object obj) throws Throwable {
        $PcSortVector(sequence, obj, Boolean.FALSE);
    }

    static {
        srfi95 srfi95Var = $instance;
        identity = new ModuleMethod(srfi95Var, 1, Lit4, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        sorted$Qu = new ModuleMethod(srfi95Var, 2, Lit5, 12290);
        merge = new ModuleMethod(srfi95Var, 4, Lit6, 16387);
        merge$Ex = new ModuleMethod(srfi95Var, 6, Lit7, 16387);
        $Pcsort$Mnlist = new ModuleMethod(srfi95Var, 8, Lit8, 12291);
        sort$Ex = new ModuleMethod(srfi95Var, 9, Lit9, 12290);
        $Pcvector$Mnsort$Ex = new ModuleMethod(srfi95Var, 11, Lit10, 12291);
        $Pcsort$Mnvector = new ModuleMethod(srfi95Var, 12, Lit11, 12290);
        sort = new ModuleMethod(srfi95Var, 14, Lit12, 12290);
        $instance.run();
    }

    public srfi95() {
        ModuleInfo.register(this);
    }

    public static Object isSorted(Object obj, Object obj2) {
        return isSorted(obj, obj2, identity);
    }

    public static Object merge(Object obj, Object obj2, Object obj3) {
        return merge(obj, obj2, obj3, identity);
    }

    public static Object merge$Ex(Object obj, Object obj2, Object obj3) {
        return sort$ClMerge$Ex(obj, obj2, obj3, identity);
    }

    public static Object sort(Sequence sequence, Object obj) {
        return sort(sequence, obj, Boolean.FALSE);
    }

    public static Object sort$Ex(Sequence sequence, Object obj) {
        return sort$Ex(sequence, obj, Boolean.FALSE);
    }

    @Override // gnu.expr.ModuleBody
    public final void run(CallContext $ctx) {
        Consumer consumer = $ctx.consumer;
    }

    static Object identity(Object x) {
        return x;
    }

    @Override // gnu.expr.ModuleBody
    public Object apply1(ModuleMethod moduleMethod, Object obj) {
        return moduleMethod.selector == 1 ? identity(obj) : super.apply1(moduleMethod, obj);
    }

    @Override // gnu.expr.ModuleBody
    public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
        if (moduleMethod.selector != 1) {
            return super.match1(moduleMethod, obj, callContext);
        }
        callContext.value1 = obj;
        callContext.proc = moduleMethod;
        callContext.pc = 1;
        return 0;
    }

    public static Object isSorted(Object seq, Object less$Qu, Object key) throws Throwable {
        if (lists.isNull(seq)) {
            return Boolean.TRUE;
        }
        if (seq instanceof Sequence) {
            try {
                Sequence arr = (Sequence) seq;
                int dimax = arr.size() - 1;
                boolean x = dimax <= 1;
                if (x) {
                    return x ? Boolean.TRUE : Boolean.FALSE;
                }
                Object objValueOf = Integer.valueOf(dimax - 1);
                Object objApply2 = Scheme.applyToArgs.apply2(key, arr.get(dimax));
                while (true) {
                    try {
                        boolean x2 = numbers.isNegative(LangObjType.coerceRealNum(objValueOf));
                        if (x2) {
                            return x2 ? Boolean.TRUE : Boolean.FALSE;
                        }
                        try {
                            Object nxt = Scheme.applyToArgs.apply2(key, arr.get(((Number) objValueOf).intValue()));
                            Object x3 = Scheme.applyToArgs.apply3(less$Qu, nxt, objApply2);
                            if (x3 == Boolean.FALSE) {
                                return x3;
                            }
                            objValueOf = AddOp.$Pl.apply2(Lit0, objValueOf);
                            objApply2 = nxt;
                        } catch (ClassCastException e) {
                            throw new WrongType(e, "gnu.lists.Sequence.get(int)", 2, objValueOf);
                        }
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "negative?", 1, objValueOf);
                    }
                }
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "arr", -2, seq);
            }
        } else {
            if (lists.isNull(lists.cdr.apply1(seq))) {
                return Boolean.TRUE;
            }
            Object last = Scheme.applyToArgs.apply2(key, lists.car.apply1(seq));
            Object objApply1 = lists.cdr.apply1(seq);
            while (true) {
                boolean x4 = lists.isNull(objApply1);
                if (x4) {
                    return x4 ? Boolean.TRUE : Boolean.FALSE;
                }
                Object nxt2 = Scheme.applyToArgs.apply2(key, lists.car.apply1(objApply1));
                Object objApply3 = Scheme.applyToArgs.apply3(less$Qu, nxt2, last);
                try {
                    int i = ((objApply3 != Boolean.FALSE ? 1 : 0) + 1) & 1;
                    if (i == 0) {
                        return i != 0 ? Boolean.TRUE : Boolean.FALSE;
                    }
                    objApply1 = lists.cdr.apply1(objApply1);
                    last = nxt2;
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "x", -2, objApply3);
                }
            }
        }
    }

    @Override // gnu.expr.ModuleBody
    public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
        switch (moduleMethod.selector) {
            case 2:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 9:
                if (!(obj instanceof Sequence)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 12:
                if (!(obj instanceof Sequence)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 14:
                if (!(obj instanceof Sequence)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            default:
                return super.match2(moduleMethod, obj, obj2, callContext);
        }
    }

    @Override // gnu.expr.ModuleBody
    public int match3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, CallContext callContext) {
        switch (moduleMethod.selector) {
            case 2:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 3:
            case 5:
            case 7:
            case 10:
            case 13:
            default:
                return super.match3(moduleMethod, obj, obj2, obj3, callContext);
            case 4:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 6:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 8:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 9:
                if (!(obj instanceof Sequence)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 11:
                if (!(obj instanceof Sequence)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 12:
                if (!(obj instanceof Sequence)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 14:
                if (!(obj instanceof Sequence)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
        }
    }

    public static Object merge(Object a, Object b, Object isLess, Object key) {
        frame frameVar = new frame();
        frameVar.less$Qu = isLess;
        frameVar.key = key;
        if (lists.isNull(a)) {
            return b;
        }
        return lists.isNull(b) ? a : frameVar.lambda1loop(lists.car.apply1(a), Scheme.applyToArgs.apply2(frameVar.key, lists.car.apply1(a)), lists.cdr.apply1(a), lists.car.apply1(b), Scheme.applyToArgs.apply2(frameVar.key, lists.car.apply1(b)), lists.cdr.apply1(b));
    }

    @Override // gnu.expr.ModuleBody
    public int match4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4, CallContext callContext) {
        switch (moduleMethod.selector) {
            case 4:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            case 5:
            default:
                return super.match4(moduleMethod, obj, obj2, obj3, obj4, callContext);
            case 6:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
        }
    }

    /* JADX INFO: compiled from: srfi95.scm */
    public class frame extends ModuleBody {
        Object key;
        Object less$Qu;

        public Object lambda1loop(Object x, Object kx, Object a, Object y, Object ky, Object b) {
            if (Scheme.applyToArgs.apply3(this.less$Qu, ky, kx) != Boolean.FALSE) {
                if (lists.isNull(b)) {
                    return lists.cons(y, lists.cons(x, a));
                }
                return lists.cons(y, lambda1loop(x, kx, a, lists.car.apply1(b), Scheme.applyToArgs.apply2(this.key, lists.car.apply1(b)), lists.cdr.apply1(b)));
            }
            if (lists.isNull(a)) {
                return lists.cons(x, lists.cons(y, b));
            }
            return lists.cons(x, lambda1loop(lists.car.apply1(a), Scheme.applyToArgs.apply2(this.key, lists.car.apply1(a)), lists.cdr.apply1(a), y, ky, b));
        }
    }

    /* JADX INFO: compiled from: srfi95.scm */
    public class frame1 extends ModuleBody {
        Object key;
        Object less$Qu;

        public Object lambda3loop(Object r, Object a, Object kcara, Object b, Object kcarb) {
            if (Scheme.applyToArgs.apply3(this.less$Qu, kcarb, kcara) != Boolean.FALSE) {
                try {
                    ((Pair) r).setCdr(b);
                    if (lists.isNull(lists.cdr.apply1(b))) {
                        try {
                            ((Pair) b).setCdr(a);
                            return Values.empty;
                        } catch (ClassCastException e) {
                            throw new WrongType(e, "set-cdr!", 1, b);
                        }
                    }
                    return lambda3loop(b, a, kcara, lists.cdr.apply1(b), Scheme.applyToArgs.apply2(this.key, lists.cadr.apply1(b)));
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "set-cdr!", 1, r);
                }
            }
            try {
                ((Pair) r).setCdr(a);
                if (lists.isNull(lists.cdr.apply1(a))) {
                    try {
                        ((Pair) a).setCdr(b);
                        return Values.empty;
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "set-cdr!", 1, a);
                    }
                }
                return lambda3loop(a, lists.cdr.apply1(a), Scheme.applyToArgs.apply2(this.key, lists.cadr.apply1(a)), b, kcarb);
            } catch (ClassCastException e4) {
                throw new WrongType(e4, "set-cdr!", 1, r);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object sort$ClMerge$Ex(Object a, Object b, Object isLess, Object key) throws Throwable {
        frame1 frame1Var = new frame1();
        frame1Var.less$Qu = isLess;
        frame1Var.key = key;
        if (!lists.isNull(a)) {
            if (lists.isNull(b)) {
                return a;
            }
            Object kcara = Scheme.applyToArgs.apply2(frame1Var.key, lists.car.apply1(a));
            Object kcarb = Scheme.applyToArgs.apply2(frame1Var.key, lists.car.apply1(b));
            if (Scheme.applyToArgs.apply3(frame1Var.less$Qu, kcarb, kcara) != Boolean.FALSE) {
                if (lists.isNull(lists.cdr.apply1(b))) {
                    try {
                        ((Pair) b).setCdr(a);
                        return b;
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "set-cdr!", 1, b);
                    }
                }
                frame1Var.lambda3loop(b, a, kcara, lists.cdr.apply1(b), Scheme.applyToArgs.apply2(frame1Var.key, lists.cadr.apply1(b)));
                return b;
            }
            if (lists.isNull(lists.cdr.apply1(a))) {
                try {
                    ((Pair) a).setCdr(b);
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "set-cdr!", 1, a);
                }
            } else {
                frame1Var.lambda3loop(a, lists.cdr.apply1(a), Scheme.applyToArgs.apply2(frame1Var.key, lists.cadr.apply1(a)), b, kcarb);
            }
            return a;
        }
        return b;
    }

    @Override // gnu.expr.ModuleBody
    public Object apply4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4) {
        switch (moduleMethod.selector) {
            case 4:
                return merge(obj, obj2, obj3, obj4);
            case 5:
            default:
                return super.apply4(moduleMethod, obj, obj2, obj3, obj4);
            case 6:
                return sort$ClMerge$Ex(obj, obj2, obj3, obj4);
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:14:0x003a */
    /* JADX WARN: Incorrect condition in loop: B:9:0x0020 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object $PcSortList(java.lang.Object r8, java.lang.Object r9, java.lang.Object r10) throws java.lang.Throwable {
        /*
            r7 = 1
            kawa.lib.srfi95$frame0 r4 = new kawa.lib.srfi95$frame0
            r4.<init>()
            r4.seq = r8
            r4.less$Qu = r9
            gnu.expr.Special r3 = gnu.expr.Special.undefined
            r4.keyer = r3
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            if (r10 == r3) goto L3f
            gnu.expr.GenericProc r3 = kawa.lib.lists.car
        L14:
            r4.keyer = r3
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            if (r10 == r3) goto L7a
            java.lang.Object r1 = r4.seq
        L1c:
            boolean r2 = kawa.lib.lists.isNull(r1)
            if (r2 == 0) goto L42
            java.lang.Object r3 = r4.seq
            gnu.lists.LList r3 = (gnu.lists.LList) r3     // Catch: java.lang.ClassCastException -> L95
            int r3 = kawa.lib.lists.length(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r4.lambda2step(r3)
            r4.seq = r3
            java.lang.Object r1 = r4.seq
        L36:
            boolean r2 = kawa.lib.lists.isNull(r1)
            if (r2 == 0) goto L66
            java.lang.Object r3 = r4.seq
        L3e:
            return r3
        L3f:
            gnu.expr.ModuleMethod r3 = kawa.lib.srfi95.identity
            goto L14
        L42:
            r0 = r1
            gnu.lists.Pair r0 = (gnu.lists.Pair) r0     // Catch: java.lang.ClassCastException -> L8b
            r3 = r0
            gnu.kawa.functions.ApplyToArgs r5 = kawa.standard.Scheme.applyToArgs
            gnu.expr.GenericProc r6 = kawa.lib.lists.car
            java.lang.Object r6 = r6.apply1(r1)
            java.lang.Object r5 = r5.apply2(r10, r6)
            gnu.expr.GenericProc r6 = kawa.lib.lists.car
            java.lang.Object r6 = r6.apply1(r1)
            gnu.lists.Pair r5 = kawa.lib.lists.cons(r5, r6)
            kawa.lib.lists.setCar$Ex(r3, r5)
            gnu.expr.GenericProc r3 = kawa.lib.lists.cdr
            java.lang.Object r1 = r3.apply1(r1)
            goto L1c
        L66:
            r0 = r1
            gnu.lists.Pair r0 = (gnu.lists.Pair) r0     // Catch: java.lang.ClassCastException -> L9f
            r3 = r0
            gnu.expr.GenericProc r5 = kawa.lib.lists.cdar
            java.lang.Object r5 = r5.apply1(r1)
            kawa.lib.lists.setCar$Ex(r3, r5)
            gnu.expr.GenericProc r3 = kawa.lib.lists.cdr
            java.lang.Object r1 = r3.apply1(r1)
            goto L36
        L7a:
            java.lang.Object r3 = r4.seq
            gnu.lists.LList r3 = (gnu.lists.LList) r3     // Catch: java.lang.ClassCastException -> La9
            int r3 = kawa.lib.lists.length(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r4.lambda2step(r3)
            goto L3e
        L8b:
            r3 = move-exception
            gnu.mapping.WrongType r4 = new gnu.mapping.WrongType
            java.lang.String r5 = "set-car!"
            r4.<init>(r3, r5, r7, r1)
            throw r4
        L95:
            r4 = move-exception
            gnu.mapping.WrongType r5 = new gnu.mapping.WrongType
            java.lang.String r6 = "length"
            r5.<init>(r4, r6, r7, r3)
            throw r5
        L9f:
            r3 = move-exception
            gnu.mapping.WrongType r4 = new gnu.mapping.WrongType
            java.lang.String r5 = "set-car!"
            r4.<init>(r3, r5, r7, r1)
            throw r4
        La9:
            r4 = move-exception
            gnu.mapping.WrongType r5 = new gnu.mapping.WrongType
            java.lang.String r6 = "length"
            r5.<init>(r4, r6, r7, r3)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kawa.lib.srfi95.$PcSortList(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: compiled from: srfi95.scm */
    public class frame0 extends ModuleBody {
        Object keyer;
        Object less$Qu;
        Object seq;

        public Object lambda2step(Object n) throws Throwable {
            if (Scheme.numGrt.apply2(n, srfi95.Lit1) != Boolean.FALSE) {
                Object j = DivideOp.quotient.apply2(n, srfi95.Lit1);
                Object a = lambda2step(j);
                Object k = AddOp.$Mn.apply2(n, j);
                Object b = lambda2step(k);
                return srfi95.sort$ClMerge$Ex(a, b, this.less$Qu, this.keyer);
            }
            if (Scheme.numEqu.apply2(n, srfi95.Lit1) != Boolean.FALSE) {
                Object x = lists.car.apply1(this.seq);
                Object y = lists.cadr.apply1(this.seq);
                Object p = this.seq;
                this.seq = lists.cddr.apply1(this.seq);
                if (Scheme.applyToArgs.apply3(this.less$Qu, Scheme.applyToArgs.apply2(this.keyer, y), Scheme.applyToArgs.apply2(this.keyer, x)) != Boolean.FALSE) {
                    try {
                        ((Pair) p).setCar(y);
                        Object objApply1 = lists.cdr.apply1(p);
                        try {
                            ((Pair) objApply1).setCar(x);
                        } catch (ClassCastException e) {
                            throw new WrongType(e, "set-car!", 1, objApply1);
                        }
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "set-car!", 1, p);
                    }
                }
                Object objApply12 = lists.cdr.apply1(p);
                try {
                    ((Pair) objApply12).setCdr(LList.Empty);
                    return p;
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "set-cdr!", 1, objApply12);
                }
            }
            if (Scheme.numEqu.apply2(n, srfi95.Lit2) != Boolean.FALSE) {
                Object p2 = this.seq;
                this.seq = lists.cdr.apply1(this.seq);
                try {
                    ((Pair) p2).setCdr(LList.Empty);
                    return p2;
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "set-cdr!", 1, p2);
                }
            }
            return LList.Empty;
        }
    }

    static Object rank$Mn1Array$To$List(Sequence seq) {
        Object objCons = LList.Empty;
        for (int idx = seq.size() - 1; idx >= 0; idx--) {
            objCons = lists.cons(seq.get(idx), objCons);
        }
        return objCons;
    }

    public static Object sort$Ex(Sequence seq, Object less$Qu, Object key) throws Throwable {
        if (!lists.isList(seq)) {
            return $PcVectorSort$Ex(seq, less$Qu, key);
        }
        Object ret = $PcSortList(seq, less$Qu, key);
        if (ret != seq) {
            Object crt = ret;
            while (lists.cdr.apply1(crt) != seq) {
                crt = lists.cdr.apply1(crt);
            }
            try {
                ((Pair) crt).setCdr(ret);
                Object scar = lists.car.apply1(seq);
                Object scdr = lists.cdr.apply1(seq);
                try {
                    ((Pair) seq).setCar(lists.car.apply1(ret));
                    try {
                        ((Pair) seq).setCdr(lists.cdr.apply1(ret));
                        try {
                            ((Pair) ret).setCar(scar);
                            try {
                                ((Pair) ret).setCdr(scdr);
                                return seq;
                            } catch (ClassCastException e) {
                                throw new WrongType(e, "set-cdr!", 1, ret);
                            }
                        } catch (ClassCastException e2) {
                            throw new WrongType(e2, "set-car!", 1, ret);
                        }
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "set-cdr!", 1, seq);
                    }
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "set-car!", 1, seq);
                }
            } catch (ClassCastException e5) {
                throw new WrongType(e5, "set-cdr!", 1, crt);
            }
        }
        return seq;
    }

    public static Object $PcVectorSort$Ex(Sequence seq, Object less$Qu, Object key) throws Throwable {
        Object sorted = $PcSortList(rank$Mn1Array$To$List(seq), less$Qu, key);
        Object obj = Lit3;
        while (!lists.isNull(sorted)) {
            seq.set(((Number) obj).intValue(), lists.car.apply1(sorted));
            sorted = lists.cdr.apply1(sorted);
            Object i = AddOp.$Pl.apply2(obj, Lit2);
            obj = i;
        }
        return seq;
    }

    public static void $PcSortVector(Sequence seq, Object less$Qu, Object key) throws Throwable {
        int dim = seq.size();
        FVector newra = vectors.makeVector(dim);
        Object sorted = $PcSortList(rank$Mn1Array$To$List(seq), less$Qu, key);
        Object obj = Lit3;
        while (!lists.isNull(sorted)) {
            try {
                newra.set(((Number) obj).intValue(), lists.car.apply1(sorted));
                sorted = lists.cdr.apply1(sorted);
                Object i = AddOp.$Pl.apply2(obj, Lit2);
                obj = i;
            } catch (ClassCastException e) {
                throw new WrongType(e, "vector-set!", 1, obj);
            }
        }
    }

    public static Object sort(Sequence seq, Object less$Qu, Object key) throws Throwable {
        if (lists.isList(seq)) {
            return $PcSortList(append.append$V(new Object[]{seq, LList.Empty}), less$Qu, key);
        }
        $PcSortVector(seq, less$Qu, key);
        return Values.empty;
    }

    @Override // gnu.expr.ModuleBody
    public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) throws Throwable {
        switch (moduleMethod.selector) {
            case 2:
                return isSorted(obj, obj2);
            case 9:
                try {
                    return sort$Ex((Sequence) obj, obj2);
                } catch (ClassCastException e) {
                    throw new WrongType(e, "sort!", 1, obj);
                }
            case 12:
                try {
                    $PcSortVector((Sequence) obj, obj2);
                    return Values.empty;
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "%sort-vector", 1, obj);
                }
            case 14:
                try {
                    return sort((Sequence) obj, obj2);
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "sort", 1, obj);
                }
            default:
                return super.apply2(moduleMethod, obj, obj2);
        }
    }

    @Override // gnu.expr.ModuleBody
    public Object apply3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3) throws Throwable {
        switch (moduleMethod.selector) {
            case 2:
                return isSorted(obj, obj2, obj3);
            case 3:
            case 5:
            case 7:
            case 10:
            case 13:
            default:
                return super.apply3(moduleMethod, obj, obj2, obj3);
            case 4:
                return merge(obj, obj2, obj3);
            case 6:
                return merge$Ex(obj, obj2, obj3);
            case 8:
                return $PcSortList(obj, obj2, obj3);
            case 9:
                try {
                    return sort$Ex((Sequence) obj, obj2, obj3);
                } catch (ClassCastException e) {
                    throw new WrongType(e, "sort!", 1, obj);
                }
            case 11:
                try {
                    return $PcVectorSort$Ex((Sequence) obj, obj2, obj3);
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "%vector-sort!", 1, obj);
                }
            case 12:
                try {
                    $PcSortVector((Sequence) obj, obj2, obj3);
                    return Values.empty;
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "%sort-vector", 1, obj);
                }
            case 14:
                try {
                    return sort((Sequence) obj, obj2, obj3);
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "sort", 1, obj);
                }
        }
    }
}
