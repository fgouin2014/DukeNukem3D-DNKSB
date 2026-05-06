package com.appybuilder.fgouin2014.DNK_09_BETA_C;

import android.support.v4.app.FragmentTransaction;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.Clock;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.HandlesEventDispatching;
import com.google.appinventor.components.runtime.VideoPlayer;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.util.RetValManager;
import com.google.appinventor.components.runtime.util.RuntimeErrorAlert;
import com.google.youngandroid.runtime;
import gnu.expr.Language;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleInfo;
import gnu.expr.ModuleMethod;
import gnu.kawa.functions.Apply;
import gnu.kawa.functions.Format;
import gnu.kawa.functions.GetNamedPart;
import gnu.kawa.reflect.Invoke;
import gnu.kawa.reflect.SlotGet;
import gnu.kawa.reflect.SlotSet;
import gnu.lists.Consumer;
import gnu.lists.FString;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.lists.PairWithPosition;
import gnu.lists.VoidConsumer;
import gnu.mapping.CallContext;
import gnu.mapping.Environment;
import gnu.mapping.Procedure;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.Symbol;
import gnu.mapping.Values;
import gnu.mapping.WrongType;
import gnu.math.IntNum;
import kawa.lang.Promise;
import kawa.lib.lists;
import kawa.lib.misc;
import kawa.lib.strings;
import kawa.standard.Scheme;
import kawa.standard.require;

/* JADX INFO: compiled from: Screen1.yail */
/* JADX INFO: loaded from: classes.dex */
public class Screen1 extends Form implements Runnable {
    static final SimpleSymbol Lit0;
    static final SimpleSymbol Lit1;
    static final IntNum Lit10;
    static final SimpleSymbol Lit11;
    static final SimpleSymbol Lit12;
    static final SimpleSymbol Lit13;
    static final IntNum Lit14;
    static final SimpleSymbol Lit15;
    static final SimpleSymbol Lit16;
    static final SimpleSymbol Lit17;
    static final SimpleSymbol Lit18;
    static final SimpleSymbol Lit19;
    static final SimpleSymbol Lit2;
    static final SimpleSymbol Lit20;
    static final SimpleSymbol Lit21;
    static final FString Lit22;
    static final SimpleSymbol Lit23;
    static final SimpleSymbol Lit24;
    static final SimpleSymbol Lit25;
    static final IntNum Lit26;
    static final SimpleSymbol Lit27;
    static final IntNum Lit28;
    static final SimpleSymbol Lit29;
    static final SimpleSymbol Lit3;
    static final FString Lit30;
    static final SimpleSymbol Lit31;
    static final PairWithPosition Lit32;
    static final SimpleSymbol Lit4;
    static final IntNum Lit5;
    static final SimpleSymbol Lit6;
    static final SimpleSymbol Lit7;
    static final IntNum Lit8;
    static final SimpleSymbol Lit9;
    public static Screen1 Screen1;
    static final ModuleMethod lambda$Fn1 = null;
    static final ModuleMethod lambda$Fn2 = null;
    static final ModuleMethod lambda$Fn3 = null;
    static final ModuleMethod lambda$Fn4 = null;
    static final ModuleMethod lambda$Fn5 = null;
    static final ModuleMethod lambda$Fn6 = null;
    static final ModuleMethod lambda$Fn7 = null;
    static final ModuleMethod lambda$Fn8 = null;
    static final ModuleMethod lambda$Fn9 = null;
    public Boolean $Stdebug$Mnform$St;
    public final ModuleMethod $define;
    public Clock Clock1;
    public final ModuleMethod Clock1$Timer;
    public VideoPlayer VideoPlayer1;
    public final ModuleMethod VideoPlayer1$Completed;
    public final ModuleMethod add$Mnto$Mncomponents;
    public final ModuleMethod add$Mnto$Mnevents;
    public final ModuleMethod add$Mnto$Mnform$Mndo$Mnafter$Mncreation;
    public final ModuleMethod add$Mnto$Mnform$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvar$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvars;
    public final ModuleMethod android$Mnlog$Mnform;
    public LList components$Mnto$Mncreate;
    public final ModuleMethod dispatchEvent;
    public LList events$Mnto$Mnregister;
    public LList form$Mndo$Mnafter$Mncreation;
    public Environment form$Mnenvironment;
    public Symbol form$Mnname$Mnsymbol;
    public Environment global$Mnvar$Mnenvironment;
    public LList global$Mnvars$Mnto$Mncreate;
    public final ModuleMethod is$Mnbound$Mnin$Mnform$Mnenvironment;
    public final ModuleMethod lookup$Mnhandler;
    public final ModuleMethod lookup$Mnin$Mnform$Mnenvironment;
    public final ModuleMethod process$Mnexception;
    public final ModuleMethod send$Mnerror;
    static final SimpleSymbol Lit54 = (SimpleSymbol) new SimpleSymbol("lookup-handler").readResolve();
    static final SimpleSymbol Lit53 = (SimpleSymbol) new SimpleSymbol("dispatchEvent").readResolve();
    static final SimpleSymbol Lit52 = (SimpleSymbol) new SimpleSymbol("send-error").readResolve();
    static final SimpleSymbol Lit51 = (SimpleSymbol) new SimpleSymbol("add-to-form-do-after-creation").readResolve();
    static final SimpleSymbol Lit50 = (SimpleSymbol) new SimpleSymbol("add-to-global-vars").readResolve();
    static final SimpleSymbol Lit49 = (SimpleSymbol) new SimpleSymbol("add-to-components").readResolve();
    static final SimpleSymbol Lit48 = (SimpleSymbol) new SimpleSymbol("add-to-events").readResolve();
    static final SimpleSymbol Lit47 = (SimpleSymbol) new SimpleSymbol("add-to-global-var-environment").readResolve();
    static final SimpleSymbol Lit46 = (SimpleSymbol) new SimpleSymbol("is-bound-in-form-environment").readResolve();
    static final SimpleSymbol Lit45 = (SimpleSymbol) new SimpleSymbol("lookup-in-form-environment").readResolve();
    static final SimpleSymbol Lit44 = (SimpleSymbol) new SimpleSymbol("add-to-form-environment").readResolve();
    static final SimpleSymbol Lit43 = (SimpleSymbol) new SimpleSymbol("android-log-form").readResolve();
    static final SimpleSymbol Lit42 = (SimpleSymbol) new SimpleSymbol("Timer").readResolve();
    static final SimpleSymbol Lit41 = (SimpleSymbol) new SimpleSymbol("Clock1$Timer").readResolve();
    static final SimpleSymbol Lit40 = (SimpleSymbol) new SimpleSymbol("Start").readResolve();
    static final FString Lit39 = new FString("com.google.appinventor.components.runtime.Clock");
    static final IntNum Lit38 = IntNum.make(500);
    static final SimpleSymbol Lit37 = (SimpleSymbol) new SimpleSymbol("TimerInterval").readResolve();
    static final SimpleSymbol Lit36 = (SimpleSymbol) new SimpleSymbol("Clock1").readResolve();
    static final FString Lit35 = new FString("com.google.appinventor.components.runtime.Clock");
    static final SimpleSymbol Lit34 = (SimpleSymbol) new SimpleSymbol("Completed").readResolve();
    static final SimpleSymbol Lit33 = (SimpleSymbol) new SimpleSymbol("VideoPlayer1$Completed").readResolve();

    static {
        SimpleSymbol simpleSymbol = (SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_TEXT).readResolve();
        Lit12 = simpleSymbol;
        Lit32 = PairWithPosition.make(simpleSymbol, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen1.yail", 155811);
        Lit31 = (SimpleSymbol) new SimpleSymbol("Visible").readResolve();
        Lit30 = new FString("com.google.appinventor.components.runtime.VideoPlayer");
        Lit29 = (SimpleSymbol) new SimpleSymbol("Source").readResolve();
        Lit28 = IntNum.make(-2);
        Lit27 = (SimpleSymbol) new SimpleSymbol("Width").readResolve();
        Lit26 = IntNum.make(240);
        Lit25 = (SimpleSymbol) new SimpleSymbol("Height").readResolve();
        Lit24 = (SimpleSymbol) new SimpleSymbol("ControlsEnabled").readResolve();
        Lit23 = (SimpleSymbol) new SimpleSymbol("VideoPlayer1").readResolve();
        Lit22 = new FString("com.google.appinventor.components.runtime.VideoPlayer");
        Lit21 = (SimpleSymbol) new SimpleSymbol("VersionName").readResolve();
        Lit20 = (SimpleSymbol) new SimpleSymbol("TitleVisible").readResolve();
        Lit19 = (SimpleSymbol) new SimpleSymbol("Sizing").readResolve();
        Lit18 = (SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN).readResolve();
        Lit17 = (SimpleSymbol) new SimpleSymbol("ShowStatusBar").readResolve();
        Lit16 = (SimpleSymbol) new SimpleSymbol("ScreenOrientation").readResolve();
        Lit15 = (SimpleSymbol) new SimpleSymbol("Icon").readResolve();
        Lit14 = IntNum.make(new int[]{-16777216, 0});
        Lit13 = (SimpleSymbol) new SimpleSymbol("BackgroundColor").readResolve();
        Lit11 = (SimpleSymbol) new SimpleSymbol("AppName").readResolve();
        Lit10 = IntNum.make(2);
        Lit9 = (SimpleSymbol) new SimpleSymbol("AlignVertical").readResolve();
        Lit8 = IntNum.make(3);
        Lit7 = (SimpleSymbol) new SimpleSymbol("AlignHorizontal").readResolve();
        Lit6 = (SimpleSymbol) new SimpleSymbol("number").readResolve();
        Lit5 = IntNum.make(new int[]{Component.COLOR_ORANGE, 0});
        Lit4 = (SimpleSymbol) new SimpleSymbol("ActionBarColor").readResolve();
        Lit3 = (SimpleSymbol) new SimpleSymbol("p$procedure").readResolve();
        Lit2 = (SimpleSymbol) new SimpleSymbol("*the-null-value*").readResolve();
        Lit1 = (SimpleSymbol) new SimpleSymbol("getMessage").readResolve();
        Lit0 = (SimpleSymbol) new SimpleSymbol("Screen1").readResolve();
    }

    public Screen1() {
        ModuleInfo.register(this);
        frame frameVar = new frame();
        frameVar.$main = this;
        this.android$Mnlog$Mnform = new ModuleMethod(frameVar, 1, Lit43, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnform$Mnenvironment = new ModuleMethod(frameVar, 2, Lit44, 8194);
        this.lookup$Mnin$Mnform$Mnenvironment = new ModuleMethod(frameVar, 3, Lit45, 8193);
        this.is$Mnbound$Mnin$Mnform$Mnenvironment = new ModuleMethod(frameVar, 5, Lit46, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnglobal$Mnvar$Mnenvironment = new ModuleMethod(frameVar, 6, Lit47, 8194);
        this.add$Mnto$Mnevents = new ModuleMethod(frameVar, 7, Lit48, 8194);
        this.add$Mnto$Mncomponents = new ModuleMethod(frameVar, 8, Lit49, 16388);
        this.add$Mnto$Mnglobal$Mnvars = new ModuleMethod(frameVar, 9, Lit50, 8194);
        this.add$Mnto$Mnform$Mndo$Mnafter$Mncreation = new ModuleMethod(frameVar, 10, Lit51, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.send$Mnerror = new ModuleMethod(frameVar, 11, Lit52, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.process$Mnexception = new ModuleMethod(frameVar, 12, "process-exception", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.dispatchEvent = new ModuleMethod(frameVar, 13, Lit53, 16388);
        this.lookup$Mnhandler = new ModuleMethod(frameVar, 14, Lit54, 8194);
        ModuleMethod moduleMethod = new ModuleMethod(frameVar, 15, null, 0);
        moduleMethod.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:552");
        lambda$Fn1 = moduleMethod;
        this.$define = new ModuleMethod(frameVar, 16, "$define", 0);
        lambda$Fn2 = new ModuleMethod(frameVar, 17, null, 0);
        lambda$Fn4 = new ModuleMethod(frameVar, 18, null, 0);
        lambda$Fn3 = new ModuleMethod(frameVar, 19, null, 0);
        lambda$Fn5 = new ModuleMethod(frameVar, 20, null, 0);
        lambda$Fn6 = new ModuleMethod(frameVar, 21, null, 0);
        lambda$Fn7 = new ModuleMethod(frameVar, 22, null, 0);
        this.VideoPlayer1$Completed = new ModuleMethod(frameVar, 23, Lit33, 0);
        lambda$Fn8 = new ModuleMethod(frameVar, 24, null, 0);
        lambda$Fn9 = new ModuleMethod(frameVar, 25, null, 0);
        this.Clock1$Timer = new ModuleMethod(frameVar, 26, Lit41, 0);
    }

    public Object lookupInFormEnvironment(Symbol symbol) {
        return lookupInFormEnvironment(symbol, Boolean.FALSE);
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        CallContext callContext = CallContext.getInstance();
        Consumer consumer = callContext.consumer;
        callContext.consumer = VoidConsumer.instance;
        try {
            run(callContext);
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        ModuleBody.runCleanup(callContext, th, consumer);
    }

    public final void run(CallContext $ctx) {
        Consumer $result = $ctx.consumer;
        Object objFind = require.find("com.google.youngandroid.runtime");
        try {
            ((Runnable) objFind).run();
            this.$Stdebug$Mnform$St = Boolean.FALSE;
            this.form$Mnenvironment = Environment.make(Lit0.toString());
            FString fStringStringAppend = strings.stringAppend(Lit0.toString(), "-global-vars");
            this.global$Mnvar$Mnenvironment = Environment.make(fStringStringAppend == null ? null : fStringStringAppend.toString());
            Screen1 = null;
            this.form$Mnname$Mnsymbol = Lit0;
            this.events$Mnto$Mnregister = LList.Empty;
            this.components$Mnto$Mncreate = LList.Empty;
            this.global$Mnvars$Mnto$Mncreate = LList.Empty;
            this.form$Mndo$Mnafter$Mncreation = LList.Empty;
            Object objFind2 = require.find("com.google.youngandroid.runtime");
            try {
                ((Runnable) objFind2).run();
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit3, lambda$Fn2), $result);
                } else {
                    addToGlobalVars(Lit3, lambda$Fn3);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit4, Lit5, Lit6);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit7, Lit8, Lit6);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit9, Lit10, Lit6);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit11, "Duke Nukem's Quotes & Soundbord", Lit12);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit13, Lit14, Lit6);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit15, "dukeIcon.png", Lit12);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit16, "portrait", Lit12);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit17, Boolean.FALSE, Lit18);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit19, "Responsive", Lit12);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit20, Boolean.FALSE, Lit18);
                    Values.writeValues(runtime.setAndCoerceProperty$Ex(Lit0, Lit21, "1.01 Beta", Lit12), $result);
                } else {
                    addToFormDoAfterCreation(new Promise(lambda$Fn5));
                }
                this.VideoPlayer1 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit22, Lit23, lambda$Fn6), $result);
                } else {
                    addToComponents(Lit0, Lit30, Lit23, lambda$Fn7);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    runtime.addToCurrentFormEnvironment(Lit33, this.VideoPlayer1$Completed);
                } else {
                    addToFormEnvironment(Lit33, this.VideoPlayer1$Completed);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "VideoPlayer1", "Completed");
                } else {
                    addToEvents(Lit23, Lit34);
                }
                this.Clock1 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit35, Lit36, lambda$Fn8), $result);
                } else {
                    addToComponents(Lit0, Lit39, Lit36, lambda$Fn9);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    runtime.addToCurrentFormEnvironment(Lit41, this.Clock1$Timer);
                } else {
                    addToFormEnvironment(Lit41, this.Clock1$Timer);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Clock1", "Timer");
                } else {
                    addToEvents(Lit36, Lit42);
                }
                runtime.initRuntime();
            } catch (ClassCastException e) {
                throw new WrongType(e, "java.lang.Runnable.run()", 1, objFind2);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "java.lang.Runnable.run()", 1, objFind);
        }
    }

    /* JADX INFO: compiled from: Screen1.yail */
    public class frame extends ModuleBody {
        Screen1 $main;

        @Override // gnu.expr.ModuleBody
        public Object apply0(ModuleMethod moduleMethod) throws Throwable {
            switch (moduleMethod.selector) {
                case 15:
                    return Screen1.lambda2();
                case 16:
                    this.$main.$define();
                    return Values.empty;
                case 17:
                    return Screen1.lambda3();
                case 18:
                    return Screen1.lambda5();
                case 19:
                    return Screen1.lambda4();
                case 20:
                    return Screen1.lambda6();
                case 21:
                    return Screen1.lambda7();
                case 22:
                    return Screen1.lambda8();
                case 23:
                    return this.$main.VideoPlayer1$Completed();
                case 24:
                    return Screen1.lambda9();
                case 25:
                    return Screen1.lambda10();
                case 26:
                    return this.$main.Clock1$Timer();
                default:
                    return super.apply0(moduleMethod);
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 15:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 16:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 17:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 18:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 19:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 20:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 21:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 22:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 23:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 24:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 25:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 26:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                default:
                    return super.match0(moduleMethod, callContext);
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 1:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 2:
                case 4:
                case 6:
                case 7:
                case 8:
                case 9:
                default:
                    return super.match1(moduleMethod, obj, callContext);
                case 3:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 5:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 10:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 11:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 12:
                    if (!(obj instanceof Screen1)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 2:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 3:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 4:
                case 5:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                default:
                    return super.match2(moduleMethod, obj, obj2, callContext);
                case 6:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 7:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 9:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 14:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 8:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.value3 = obj3;
                    callContext.value4 = obj4;
                    callContext.proc = moduleMethod;
                    callContext.pc = 4;
                    return 0;
                case 13:
                    if (!(obj instanceof Screen1)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    if (!(obj2 instanceof Component)) {
                        return -786430;
                    }
                    callContext.value2 = obj2;
                    if (!(obj3 instanceof String)) {
                        return -786429;
                    }
                    callContext.value3 = obj3;
                    if (!(obj4 instanceof String)) {
                        return -786428;
                    }
                    callContext.value4 = obj4;
                    callContext.proc = moduleMethod;
                    callContext.pc = 4;
                    return 0;
                default:
                    return super.match4(moduleMethod, obj, obj2, obj3, obj4, callContext);
            }
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) throws Throwable {
            switch (moduleMethod.selector) {
                case 1:
                    this.$main.androidLogForm(obj);
                    return Values.empty;
                case 2:
                case 4:
                case 6:
                case 7:
                case 8:
                case 9:
                default:
                    return super.apply1(moduleMethod, obj);
                case 3:
                    try {
                        return this.$main.lookupInFormEnvironment((Symbol) obj);
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "lookup-in-form-environment", 1, obj);
                    }
                case 5:
                    try {
                        return this.$main.isBoundInFormEnvironment((Symbol) obj) ? Boolean.TRUE : Boolean.FALSE;
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "is-bound-in-form-environment", 1, obj);
                    }
                case 10:
                    this.$main.addToFormDoAfterCreation(obj);
                    return Values.empty;
                case 11:
                    this.$main.sendError(obj);
                    return Values.empty;
                case 12:
                    this.$main.processException(obj);
                    return Values.empty;
            }
        }

        @Override // gnu.expr.ModuleBody
        public Object apply4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4) {
            switch (moduleMethod.selector) {
                case 8:
                    this.$main.addToComponents(obj, obj2, obj3, obj4);
                    return Values.empty;
                case 13:
                    try {
                        try {
                            try {
                                try {
                                    return this.$main.dispatchEvent((Component) obj, (String) obj2, (String) obj3, (Object[]) obj4) ? Boolean.TRUE : Boolean.FALSE;
                                } catch (ClassCastException e) {
                                    throw new WrongType(e, "dispatchEvent", 4, obj4);
                                }
                            } catch (ClassCastException e2) {
                                throw new WrongType(e2, "dispatchEvent", 3, obj3);
                            }
                        } catch (ClassCastException e3) {
                            throw new WrongType(e3, "dispatchEvent", 2, obj2);
                        }
                    } catch (ClassCastException e4) {
                        throw new WrongType(e4, "dispatchEvent", 1, obj);
                    }
                default:
                    return super.apply4(moduleMethod, obj, obj2, obj3, obj4);
            }
        }

        @Override // gnu.expr.ModuleBody
        public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
            switch (moduleMethod.selector) {
                case 2:
                    try {
                        this.$main.addToFormEnvironment((Symbol) obj, obj2);
                        return Values.empty;
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "add-to-form-environment", 1, obj);
                    }
                case 3:
                    try {
                        return this.$main.lookupInFormEnvironment((Symbol) obj, obj2);
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "lookup-in-form-environment", 1, obj);
                    }
                case 4:
                case 5:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                default:
                    return super.apply2(moduleMethod, obj, obj2);
                case 6:
                    try {
                        this.$main.addToGlobalVarEnvironment((Symbol) obj, obj2);
                        return Values.empty;
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "add-to-global-var-environment", 1, obj);
                    }
                case 7:
                    this.$main.addToEvents(obj, obj2);
                    return Values.empty;
                case 9:
                    this.$main.addToGlobalVars(obj, obj2);
                    return Values.empty;
                case 14:
                    return this.$main.lookupHandler(obj, obj2);
            }
        }
    }

    static Object lambda3() {
        return runtime.callYailPrimitive(runtime.close$Mnscreen, LList.Empty, LList.Empty, "close screen");
    }

    static Procedure lambda4() {
        return lambda$Fn4;
    }

    static Object lambda5() {
        return runtime.callYailPrimitive(runtime.close$Mnscreen, LList.Empty, LList.Empty, "close screen");
    }

    static Object lambda6() {
        runtime.setAndCoerceProperty$Ex(Lit0, Lit4, Lit5, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit7, Lit8, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit9, Lit10, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit11, "Duke Nukem's Quotes & Soundbord", Lit12);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit13, Lit14, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit15, "dukeIcon.png", Lit12);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit16, "portrait", Lit12);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit17, Boolean.FALSE, Lit18);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit19, "Responsive", Lit12);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit20, Boolean.FALSE, Lit18);
        return runtime.setAndCoerceProperty$Ex(Lit0, Lit21, "1.01 Beta", Lit12);
    }

    static Object lambda7() {
        runtime.setAndCoerceProperty$Ex(Lit23, Lit24, Boolean.FALSE, Lit18);
        runtime.setAndCoerceProperty$Ex(Lit23, Lit25, Lit26, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit23, Lit27, Lit28, Lit6);
        return runtime.setAndCoerceProperty$Ex(Lit23, Lit29, "videoplayback.mp4", Lit12);
    }

    static Object lambda8() {
        runtime.setAndCoerceProperty$Ex(Lit23, Lit24, Boolean.FALSE, Lit18);
        runtime.setAndCoerceProperty$Ex(Lit23, Lit25, Lit26, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit23, Lit27, Lit28, Lit6);
        return runtime.setAndCoerceProperty$Ex(Lit23, Lit29, "videoplayback.mp4", Lit12);
    }

    public Object VideoPlayer1$Completed() throws Throwable {
        runtime.setThisForm();
        runtime.setAndCoerceProperty$Ex(Lit23, Lit31, Boolean.FALSE, Lit18);
        Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit3, runtime.$Stthe$Mnnull$Mnvalue$St));
        return runtime.callYailPrimitive(runtime.open$Mnanother$Mnscreen, LList.list1("Screen2"), Lit32, "open another screen");
    }

    static Object lambda10() {
        return runtime.setAndCoerceProperty$Ex(Lit36, Lit37, Lit38, Lit6);
    }

    static Object lambda9() {
        return runtime.setAndCoerceProperty$Ex(Lit36, Lit37, Lit38, Lit6);
    }

    public Object Clock1$Timer() {
        runtime.setThisForm();
        return runtime.callComponentMethod(Lit23, Lit40, LList.Empty, LList.Empty);
    }

    public void androidLogForm(Object message) {
    }

    public void addToFormEnvironment(Symbol name, Object object) {
        androidLogForm(Format.formatToString(0, "Adding ~A to env ~A with value ~A", name, this.form$Mnenvironment, object));
        this.form$Mnenvironment.put(name, object);
    }

    public Object lookupInFormEnvironment(Symbol name, Object default$Mnvalue) {
        int i = ((this.form$Mnenvironment == null ? 1 : 0) + 1) & 1;
        if (i != 0) {
            if (!this.form$Mnenvironment.isBound(name)) {
                return default$Mnvalue;
            }
        } else if (i == 0) {
            return default$Mnvalue;
        }
        return this.form$Mnenvironment.get(name);
    }

    public boolean isBoundInFormEnvironment(Symbol name) {
        return this.form$Mnenvironment.isBound(name);
    }

    public void addToGlobalVarEnvironment(Symbol name, Object object) {
        androidLogForm(Format.formatToString(0, "Adding ~A to env ~A with value ~A", name, this.global$Mnvar$Mnenvironment, object));
        this.global$Mnvar$Mnenvironment.put(name, object);
    }

    public void addToEvents(Object component$Mnname, Object event$Mnname) {
        this.events$Mnto$Mnregister = lists.cons(lists.cons(component$Mnname, event$Mnname), this.events$Mnto$Mnregister);
    }

    public void addToComponents(Object container$Mnname, Object component$Mntype, Object component$Mnname, Object init$Mnthunk) {
        this.components$Mnto$Mncreate = lists.cons(LList.list4(container$Mnname, component$Mntype, component$Mnname, init$Mnthunk), this.components$Mnto$Mncreate);
    }

    public void addToGlobalVars(Object var, Object val$Mnthunk) {
        this.global$Mnvars$Mnto$Mncreate = lists.cons(LList.list2(var, val$Mnthunk), this.global$Mnvars$Mnto$Mncreate);
    }

    public void addToFormDoAfterCreation(Object thunk) {
        this.form$Mndo$Mnafter$Mncreation = lists.cons(thunk, this.form$Mndo$Mnafter$Mncreation);
    }

    public void sendError(Object error) {
        RetValManager.sendError(error == null ? null : error.toString());
    }

    public void processException(Object ex) throws Throwable {
        Object objApply1 = Scheme.applyToArgs.apply1(GetNamedPart.getNamedPart.apply2(ex, Lit1));
        RuntimeErrorAlert.alert(this, objApply1 == null ? null : objApply1.toString(), ex instanceof YailRuntimeError ? ((YailRuntimeError) ex).getErrorType() : "Runtime Error", "End Application");
    }

    @Override // com.google.appinventor.components.runtime.Form, com.google.appinventor.components.runtime.HandlesEventDispatching
    public boolean dispatchEvent(Component componentObject, String registeredComponentName, String eventName, Object[] args) throws Throwable {
        Symbol registeredObject = misc.string$To$Symbol(registeredComponentName);
        if (isBoundInFormEnvironment(registeredObject)) {
            if (lookupInFormEnvironment(registeredObject) != componentObject) {
                return false;
            }
            Object handler = lookupHandler(registeredComponentName, eventName);
            try {
                Scheme.apply.apply2(handler, LList.makeList(args, 0));
                return true;
            } catch (Throwable exception) {
                androidLogForm(exception.getMessage());
                exception.printStackTrace();
                processException(exception);
                return false;
            }
        }
        EventDispatcher.unregisterEventForDelegation(this, registeredComponentName, eventName);
        return false;
    }

    public Object lookupHandler(Object componentName, Object eventName) {
        return lookupInFormEnvironment(misc.string$To$Symbol(EventDispatcher.makeFullEventName(componentName == null ? null : componentName.toString(), eventName != null ? eventName.toString() : null)));
    }

    @Override // com.google.appinventor.components.runtime.Form
    public void $define() throws Throwable {
        Language.setDefaults(Scheme.getInstance());
        try {
            run();
        } catch (Exception exception) {
            androidLogForm(exception.getMessage());
            processException(exception);
        }
        Screen1 = this;
        addToFormEnvironment(Lit0, this);
        LList events = this.events$Mnto$Mnregister;
        Object cdr = events;
        while (cdr != LList.Empty) {
            try {
                Pair arg0 = (Pair) cdr;
                Object event$Mninfo = arg0.getCar();
                Object objApply1 = lists.car.apply1(event$Mninfo);
                String string = objApply1 == null ? null : objApply1.toString();
                Object objApply12 = lists.cdr.apply1(event$Mninfo);
                EventDispatcher.registerEventForDelegation(this, string, objApply12 == null ? null : objApply12.toString());
                cdr = arg0.getCdr();
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, cdr);
            }
        }
        try {
            addToGlobalVars(Lit2, lambda$Fn1);
            LList var$Mnval$Mnpairs = lists.reverse(this.global$Mnvars$Mnto$Mncreate);
            Object cdr2 = var$Mnval$Mnpairs;
            while (cdr2 != LList.Empty) {
                try {
                    Pair arg02 = (Pair) cdr2;
                    Object var$Mnval = arg02.getCar();
                    Object var = lists.car.apply1(var$Mnval);
                    Object val$Mnthunk = lists.cadr.apply1(var$Mnval);
                    try {
                        addToGlobalVarEnvironment((Symbol) var, Scheme.applyToArgs.apply1(val$Mnthunk));
                        cdr2 = arg02.getCdr();
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "add-to-global-var-environment", 0, var);
                    }
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "arg0", -2, cdr2);
                }
            }
            Object objReverse = lists.reverse(this.form$Mndo$Mnafter$Mncreation);
            while (objReverse != LList.Empty) {
                try {
                    Pair arg03 = (Pair) objReverse;
                    misc.force(arg03.getCar());
                    objReverse = arg03.getCdr();
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "arg0", -2, objReverse);
                }
            }
            LList component$Mndescriptors = lists.reverse(this.components$Mnto$Mncreate);
            Object cdr3 = component$Mndescriptors;
            while (cdr3 != LList.Empty) {
                try {
                    Pair arg04 = (Pair) cdr3;
                    Object component$Mninfo = arg04.getCar();
                    Object component$Mnname = lists.caddr.apply1(component$Mninfo);
                    lists.cadddr.apply1(component$Mninfo);
                    Object component$Mntype = lists.cadr.apply1(component$Mninfo);
                    Object objApply13 = lists.car.apply1(component$Mninfo);
                    try {
                        Object component$Mncontainer = lookupInFormEnvironment((Symbol) objApply13);
                        Object component$Mnobject = Invoke.make.apply2(component$Mntype, component$Mncontainer);
                        SlotSet.set$Mnfield$Ex.apply3(this, component$Mnname, component$Mnobject);
                        try {
                            addToFormEnvironment((Symbol) component$Mnname, component$Mnobject);
                            cdr3 = arg04.getCdr();
                        } catch (ClassCastException e5) {
                            throw new WrongType(e5, "add-to-form-environment", 0, component$Mnname);
                        }
                    } catch (ClassCastException e6) {
                        throw new WrongType(e6, "lookup-in-form-environment", 0, objApply13);
                    }
                } catch (ClassCastException e7) {
                    throw new WrongType(e7, "arg0", -2, cdr3);
                }
            }
            Object cdr4 = component$Mndescriptors;
            while (cdr4 != LList.Empty) {
                try {
                    Pair arg05 = (Pair) cdr4;
                    Object component$Mninfo2 = arg05.getCar();
                    lists.caddr.apply1(component$Mninfo2);
                    Object init$Mnthunk = lists.cadddr.apply1(component$Mninfo2);
                    if (init$Mnthunk != Boolean.FALSE) {
                        Scheme.applyToArgs.apply1(init$Mnthunk);
                    }
                    cdr4 = arg05.getCdr();
                } catch (ClassCastException e8) {
                    throw new WrongType(e8, "arg0", -2, cdr4);
                }
            }
            Object cdr5 = component$Mndescriptors;
            while (cdr5 != LList.Empty) {
                try {
                    Pair arg06 = (Pair) cdr5;
                    Object component$Mninfo3 = arg06.getCar();
                    Object component$Mnname2 = lists.caddr.apply1(component$Mninfo3);
                    lists.cadddr.apply1(component$Mninfo3);
                    callInitialize(SlotGet.field.apply2(this, component$Mnname2));
                    cdr5 = arg06.getCdr();
                } catch (ClassCastException e9) {
                    throw new WrongType(e9, "arg0", -2, cdr5);
                }
            }
        } catch (YailRuntimeError exception2) {
            processException(exception2);
        }
    }

    public static SimpleSymbol lambda1symbolAppend$V(Object[] argsArray) throws Throwable {
        LList symbols = LList.makeList(argsArray, 0);
        Apply apply = Scheme.apply;
        ModuleMethod moduleMethod = strings.string$Mnappend;
        Object objMake = LList.Empty;
        Object obj = symbols;
        while (obj != LList.Empty) {
            try {
                Pair arg0 = (Pair) obj;
                Object arg02 = arg0.getCdr();
                Object car = arg0.getCar();
                try {
                    objMake = Pair.make(((Symbol) car).toString(), objMake);
                    obj = arg02;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "symbol->string", 1, car);
                }
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "arg0", -2, obj);
            }
        }
        Object objApply2 = apply.apply2(moduleMethod, LList.reverseInPlace(objMake));
        try {
            return misc.string$To$Symbol((CharSequence) objApply2);
        } catch (ClassCastException e3) {
            throw new WrongType(e3, "string->symbol", 1, objApply2);
        }
    }

    static Object lambda2() {
        return null;
    }
}
