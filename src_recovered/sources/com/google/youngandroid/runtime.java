package com.google.youngandroid;

import android.content.Context;
import android.os.Handler;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.media.TransportMediator;
import android.support.v7.appcompat.R;
import android.text.format.Formatter;
import com.appybuilder.iab.v3.Constants;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.common.YaVersion;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.ComponentContainer;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.util.CsvUtil;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.PropertyUtil;
import com.google.appinventor.components.runtime.util.RetValManager;
import com.google.appinventor.components.runtime.util.YailList;
import com.google.appinventor.components.runtime.util.YailNumberToString;
import gnu.bytecode.ClassType;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleInfo;
import gnu.expr.ModuleMethod;
import gnu.expr.Special;
import gnu.kawa.functions.AddOp;
import gnu.kawa.functions.Apply;
import gnu.kawa.functions.Arithmetic;
import gnu.kawa.functions.BitwiseOp;
import gnu.kawa.functions.DivideOp;
import gnu.kawa.functions.Format;
import gnu.kawa.functions.GetNamedPart;
import gnu.kawa.functions.IsEqual;
import gnu.kawa.functions.MultiplyOp;
import gnu.kawa.lispexpr.LangObjType;
import gnu.kawa.lispexpr.LispLanguage;
import gnu.kawa.reflect.Invoke;
import gnu.kawa.reflect.SlotGet;
import gnu.kawa.reflect.SlotSet;
import gnu.lists.Consumer;
import gnu.lists.FString;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.lists.PairWithPosition;
import gnu.mapping.CallContext;
import gnu.mapping.Environment;
import gnu.mapping.Procedure;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.Symbol;
import gnu.mapping.Values;
import gnu.mapping.WrongType;
import gnu.math.DFloNum;
import gnu.math.IntNum;
import gnu.math.Numeric;
import gnu.math.RealNum;
import gnu.text.Char;
import gnu.text.PrettyWriter;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.regex.Pattern;
import kawa.lang.Macro;
import kawa.lang.Quote;
import kawa.lang.SyntaxForms;
import kawa.lang.SyntaxPattern;
import kawa.lang.SyntaxRule;
import kawa.lang.SyntaxRules;
import kawa.lang.SyntaxTemplate;
import kawa.lang.TemplateScope;
import kawa.lib.lists;
import kawa.lib.misc;
import kawa.lib.numbers;
import kawa.lib.ports;
import kawa.lib.strings;
import kawa.lib.thread;
import kawa.standard.Scheme;
import kawa.standard.expt;
import kawa.standard.syntax_case;

/* JADX INFO: compiled from: runtime5596717543335049868.scm */
/* JADX INFO: loaded from: classes.dex */
public class runtime extends ModuleBody implements Runnable {
    public static final ModuleMethod $Pcset$Mnand$Mncoerce$Mnproperty$Ex;
    public static final ModuleMethod $Pcset$Mnsubform$Mnlayout$Mnproperty$Ex;
    public static Object $Stalpha$Mnopaque$St;
    public static Object $Stcolor$Mnalpha$Mnposition$St;
    public static Object $Stcolor$Mnblue$Mnposition$St;
    public static Object $Stcolor$Mngreen$Mnposition$St;
    public static Object $Stcolor$Mnred$Mnposition$St;
    public static Boolean $Stdebug$St;
    public static final ModuleMethod $Stformat$Mninexact$St;
    public static Object $Stinit$Mnthunk$Mnenvironment$St;
    public static String $Stjava$Mnexception$Mnmessage$St;
    public static final Macro $Stlist$Mnfor$Mnruntime$St;
    public static Object $Stmax$Mncolor$Mncomponent$St;
    public static Object $Stnon$Mncoercible$Mnvalue$St;
    public static IntNum $Stnum$Mnconnections$St;
    public static DFloNum $Stpi$St;
    public static Random $Strandom$Mnnumber$Mngenerator$St;
    public static IntNum $Strepl$Mnport$St;
    public static String $Strepl$Mnserver$Mnaddress$St;
    public static Boolean $Strun$Mntelnet$Mnrepl$St;
    public static Object $Sttest$Mnenvironment$St;
    public static Object $Sttest$Mnglobal$Mnvar$Mnenvironment$St;
    public static Boolean $Sttesting$St;
    public static String $Stthe$Mnempty$Mnstring$Mnprinted$Mnrep$St;
    public static Object $Stthe$Mnnull$Mnvalue$Mnprinted$Mnrep$St;
    public static Object $Stthe$Mnnull$Mnvalue$St;
    public static Object $Stthis$Mnform$St;
    public static Object $Stthis$Mnis$Mnthe$Mnrepl$St;
    public static Object $Stui$Mnhandler$St;
    public static final ModuleMethod $Styail$Mnbreak$St;
    public static SimpleSymbol $Styail$Mnlist$St;
    public static final runtime $instance;
    public static final Class CsvUtil;
    public static final Class Double;
    public static Object ERROR_DIVISION_BY_ZERO;
    public static final Class Float;
    public static final Class Integer;
    public static final Class JavaCollection;
    public static final Class JavaIterator;
    public static final Class KawaEnvironment;
    static final SimpleSymbol Lit0;
    static final SimpleSymbol Lit1;
    static final SimpleSymbol Lit10;
    static final SimpleSymbol Lit100;
    static final SimpleSymbol Lit101;
    static final SimpleSymbol Lit102;
    static final SimpleSymbol Lit103;
    static final PairWithPosition Lit104;
    static final PairWithPosition Lit105;
    static final PairWithPosition Lit106;
    static final PairWithPosition Lit107;
    static final PairWithPosition Lit108;
    static final PairWithPosition Lit109;
    static final SimpleSymbol Lit11;
    static final PairWithPosition Lit110;
    static final SimpleSymbol Lit111;
    static final SimpleSymbol Lit112;
    static final PairWithPosition Lit113;
    static final PairWithPosition Lit114;
    static final PairWithPosition Lit115;
    static final PairWithPosition Lit116;
    static final PairWithPosition Lit117;
    static final SimpleSymbol Lit118;
    static final PairWithPosition Lit119;
    static final SimpleSymbol Lit12;
    static final PairWithPosition Lit120;
    static final PairWithPosition Lit121;
    static final DFloNum Lit13;
    static final DFloNum Lit14;
    static final DFloNum Lit15;
    static final DFloNum Lit16;
    static final IntNum Lit17;
    static final IntNum Lit18;
    static final IntNum Lit19;
    static final PairWithPosition Lit2;
    static final IntNum Lit20;
    static final DFloNum Lit21;
    static final IntNum Lit22;
    static final DFloNum Lit23;
    static final DFloNum Lit24;
    static final IntNum Lit25;
    static final DFloNum Lit26;
    static final SimpleSymbol Lit27;
    static final SimpleSymbol Lit28;
    static final IntNum Lit29;
    static final SimpleSymbol Lit3;
    static final IntNum Lit30;
    static final IntNum Lit31;
    static final IntNum Lit32;
    static final IntNum Lit33;
    static final IntNum Lit34;
    static final IntNum Lit35;
    static final SimpleSymbol Lit36;
    static final SimpleSymbol Lit37;
    static final SimpleSymbol Lit38;
    static final SimpleSymbol Lit39;
    static final SimpleSymbol Lit4;
    static final SyntaxPattern Lit40;
    static final SyntaxTemplate Lit41;
    static final SimpleSymbol Lit42;
    static final SyntaxRules Lit43;
    static final SimpleSymbol Lit44;
    static final SimpleSymbol Lit45;
    static final SimpleSymbol Lit46;
    static final SimpleSymbol Lit47;
    static final SimpleSymbol Lit48;
    static final SimpleSymbol Lit49;
    static final SimpleSymbol Lit5;
    static final SyntaxRules Lit50;
    static final SimpleSymbol Lit51;
    static final SimpleSymbol Lit52;
    static final SimpleSymbol Lit53;
    static final SimpleSymbol Lit54;
    static final SimpleSymbol Lit55;
    static final SimpleSymbol Lit56;
    static final SimpleSymbol Lit57;
    static final SyntaxRules Lit58;
    static final SimpleSymbol Lit59;
    static final SimpleSymbol Lit6;
    static final SyntaxRules Lit60;
    static final SimpleSymbol Lit61;
    static final SyntaxRules Lit62;
    static final SimpleSymbol Lit63;
    static final SyntaxRules Lit64;
    static final SimpleSymbol Lit65;
    static final SyntaxRules Lit66;
    static final SimpleSymbol Lit67;
    static final SyntaxRules Lit68;
    static final SimpleSymbol Lit69;
    static final SimpleSymbol Lit7;
    static final SyntaxRules Lit70;
    static final SimpleSymbol Lit71;
    static final SyntaxRules Lit72;
    static final SimpleSymbol Lit73;
    static final SyntaxRules Lit74;
    static final SimpleSymbol Lit75;
    static final SimpleSymbol Lit76;
    static final SyntaxPattern Lit77;
    static final SyntaxTemplate Lit78;
    static final SimpleSymbol Lit79;
    static final SimpleSymbol Lit8;
    static final SyntaxRules Lit80;
    static final SimpleSymbol Lit81;
    static final SyntaxRules Lit82;
    static final SimpleSymbol Lit83;
    static final SyntaxPattern Lit84;
    static final SyntaxTemplate Lit85;
    static final SyntaxTemplate Lit86;
    static final SyntaxTemplate Lit87;
    static final SimpleSymbol Lit88;
    static final SyntaxTemplate Lit89;
    static final SimpleSymbol Lit9;
    static final SyntaxTemplate Lit90;
    static final SyntaxTemplate Lit91;
    static final SimpleSymbol Lit92;
    static final SyntaxRules Lit93;
    static final SimpleSymbol Lit94;
    static final SyntaxRules Lit95;
    static final SimpleSymbol Lit96;
    static final SimpleSymbol Lit97;
    static final SimpleSymbol Lit98;
    static final SimpleSymbol Lit99;
    public static final Class Long;
    public static final Class Pattern;
    public static final Class Short;
    public static final ClassType SimpleForm;
    public static final Class String;
    public static final Class YailList;
    public static final Class YailNumberToString;
    public static final Class YailRuntimeError;
    public static final ModuleMethod acos$Mndegrees;
    public static final Macro add$Mncomponent;
    public static final ModuleMethod add$Mncomponent$Mnwithin$Mnrepl;
    public static final ModuleMethod add$Mnglobal$Mnvar$Mnto$Mncurrent$Mnform$Mnenvironment;
    public static final ModuleMethod add$Mninit$Mnthunk;
    public static final ModuleMethod add$Mnto$Mncurrent$Mnform$Mnenvironment;
    public static final ModuleMethod all$Mncoercible$Qu;
    public static final ModuleMethod alternate$Mnnumber$Mn$Grstring$Mnbinary;
    public static final Macro and$Mndelayed;
    public static final ModuleMethod android$Mnlog;
    public static final ModuleMethod appinventor$Mnnumber$Mn$Grstring;
    public static final ModuleMethod array$Mn$Grlist;
    public static final ModuleMethod as$Mnnumber;
    public static final ModuleMethod asin$Mndegrees;
    public static final ModuleMethod atan$Mndegrees;
    public static final ModuleMethod atan2$Mndegrees;
    public static final ModuleMethod boolean$Mn$Grstring;
    public static final ModuleMethod call$MnInitialize$Mnof$Mncomponents;
    public static final ModuleMethod call$Mncomponent$Mnmethod;
    public static final ModuleMethod call$Mncomponent$Mntype$Mnmethod;
    public static final ModuleMethod call$Mnwith$Mncoerced$Mnargs;
    public static final ModuleMethod call$Mnyail$Mnprimitive;
    public static final ModuleMethod clarify;
    public static final ModuleMethod clarify1;
    public static final ModuleMethod clear$Mncurrent$Mnform;
    public static final ModuleMethod clear$Mninit$Mnthunks;
    public static Object clip$Mnto$Mnjava$Mnint$Mnrange;
    public static final ModuleMethod close$Mnapplication;
    public static final ModuleMethod close$Mnscreen;
    public static final ModuleMethod close$Mnscreen$Mnwith$Mnplain$Mntext;
    public static final ModuleMethod close$Mnscreen$Mnwith$Mnvalue;
    public static final ModuleMethod coerce$Mnarg;
    public static final ModuleMethod coerce$Mnargs;
    public static final ModuleMethod coerce$Mnto$Mnboolean;
    public static final ModuleMethod coerce$Mnto$Mncomponent;
    public static final ModuleMethod coerce$Mnto$Mncomponent$Mnand$Mnverify;
    public static final ModuleMethod coerce$Mnto$Mncomponent$Mnof$Mntype;
    public static final ModuleMethod coerce$Mnto$Mninstant;
    public static final ModuleMethod coerce$Mnto$Mnnumber;
    public static final ModuleMethod coerce$Mnto$Mnstring;
    public static final ModuleMethod coerce$Mnto$Mntext;
    public static final ModuleMethod coerce$Mnto$Mnyail$Mnlist;
    public static final ModuleMethod convert$Mnto$Mnstrings$Mnfor$Mncsv;
    public static final ModuleMethod cos$Mndegrees;
    public static final Macro def;
    public static final Macro define$Mnevent;
    public static final Macro define$Mnevent$Mnhelper;
    public static final Macro define$Mnform;
    public static final Macro define$Mnform$Mninternal;
    public static final Macro define$Mnrepl$Mnform;
    public static final ModuleMethod degrees$Mn$Grradians;
    public static final ModuleMethod degrees$Mn$Grradians$Mninternal;
    public static final ModuleMethod delete$Mnfrom$Mncurrent$Mnform$Mnenvironment;
    public static final Macro do$Mnafter$Mnform$Mncreation;
    public static final Class errorMessages;
    public static final Macro foreach;
    public static final Macro foreach$Mnwith$Mnbreak;
    public static final ModuleMethod format$Mnas$Mndecimal;
    public static final Macro forrange;
    public static final Macro forrange$Mnwith$Mnbreak;
    public static final Macro gen$Mnevent$Mnname;
    public static final Macro gen$Mnsimple$Mncomponent$Mntype;
    public static final ModuleMethod generate$Mnruntime$Mntype$Mnerror;
    public static final Macro get$Mncomponent;
    public static final ModuleMethod get$Mndisplay$Mnrepresentation;
    public static final ModuleMethod get$Mninit$Mnthunk;
    public static Object get$Mnjson$Mndisplay$Mnrepresentation;
    public static Object get$Mnoriginal$Mndisplay$Mnrepresentation;
    public static final ModuleMethod get$Mnplain$Mnstart$Mntext;
    public static final ModuleMethod get$Mnproperty;
    public static final ModuleMethod get$Mnproperty$Mnand$Mncheck;
    public static final ModuleMethod get$Mnserver$Mnaddress$Mnfrom$Mnwifi;
    public static final ModuleMethod get$Mnstart$Mnvalue;
    public static final Macro get$Mnvar;
    static Numeric highest;
    public static final ModuleMethod in$Mnui;
    public static final ModuleMethod init$Mnruntime;
    public static final ModuleMethod insert$Mnyail$Mnlist$Mnheader;
    public static final ModuleMethod internal$Mnbinary$Mnconvert;
    public static final ModuleMethod is$Mnbase10$Qu;
    public static final ModuleMethod is$Mnbinary$Qu;
    public static final ModuleMethod is$Mncoercible$Qu;
    public static final ModuleMethod is$Mnhexadecimal$Qu;
    public static final ModuleMethod is$Mnnumber$Qu;
    public static final ModuleMethod java$Mncollection$Mn$Grkawa$Mnlist;
    public static final ModuleMethod java$Mncollection$Mn$Gryail$Mnlist;
    public static final ModuleMethod join$Mnstrings;
    public static final ModuleMethod kawa$Mnlist$Mn$Gryail$Mnlist;
    static final ModuleMethod lambda$Fn11;
    static final ModuleMethod lambda$Fn4;
    static final ModuleMethod lambda$Fn7;
    public static final Macro lexical$Mnvalue;
    public static final ModuleMethod lookup$Mncomponent;
    public static final ModuleMethod lookup$Mnglobal$Mnvar$Mnin$Mncurrent$Mnform$Mnenvironment;
    public static final ModuleMethod lookup$Mnin$Mncurrent$Mnform$Mnenvironment;
    static Numeric lowest;
    public static final ModuleMethod make$Mncolor;
    public static final ModuleMethod make$Mndisjunct;
    public static final ModuleMethod make$Mnexact$Mnyail$Mninteger;
    public static final ModuleMethod make$Mnyail$Mnlist;
    public static final ModuleMethod math$Mnconvert$Mnbin$Mndec;
    public static final ModuleMethod math$Mnconvert$Mndec$Mnbin;
    public static final ModuleMethod math$Mnconvert$Mndec$Mnhex;
    public static final ModuleMethod math$Mnconvert$Mnhex$Mndec;
    public static final ModuleMethod open$Mnanother$Mnscreen;
    public static final ModuleMethod open$Mnanother$Mnscreen$Mnwith$Mnstart$Mnvalue;
    public static final Macro or$Mndelayed;
    public static final ModuleMethod padded$Mnstring$Mn$Grnumber;
    public static final ModuleMethod pair$Mnok$Qu;
    public static final ModuleMethod patched$Mnnumber$Mn$Grstring$Mnbinary;
    public static final ModuleMethod process$Mnand$Mndelayed;
    public static final ModuleMethod process$Mnor$Mndelayed;
    public static final Macro process$Mnrepl$Mninput;
    public static final ModuleMethod radians$Mn$Grdegrees;
    public static final ModuleMethod radians$Mn$Grdegrees$Mninternal;
    public static final ModuleMethod random$Mnfraction;
    public static final ModuleMethod random$Mninteger;
    public static final ModuleMethod random$Mnset$Mnseed;
    public static final ModuleMethod remove$Mncomponent;
    public static final ModuleMethod rename$Mncomponent;
    public static final ModuleMethod rename$Mnin$Mncurrent$Mnform$Mnenvironment;
    public static final ModuleMethod reset$Mncurrent$Mnform$Mnenvironment;
    public static final ModuleMethod sanitize$Mnatomic;
    public static final ModuleMethod sanitize$Mncomponent$Mndata;
    public static final ModuleMethod send$Mnto$Mnblock;
    public static final ModuleMethod set$Mnand$Mncoerce$Mnproperty$Ex;
    public static final ModuleMethod set$Mnand$Mncoerce$Mnproperty$Mnand$Mncheck$Ex;
    public static final ModuleMethod set$Mnform$Mnname;
    public static final Macro set$Mnlexical$Ex;
    public static final ModuleMethod set$Mnthis$Mnform;
    public static final Macro set$Mnvar$Ex;
    public static final ModuleMethod set$Mnyail$Mnlist$Mncontents$Ex;
    public static final ModuleMethod show$Mnarglist$Mnno$Mnparens;
    public static final ModuleMethod signal$Mnruntime$Mnerror;
    public static final ModuleMethod signal$Mnruntime$Mnform$Mnerror;
    public static final String simple$Mncomponent$Mnpackage$Mnname;
    public static final ModuleMethod sin$Mndegrees;
    public static final ModuleMethod split$Mncolor;
    public static final ModuleMethod string$Mncontains;
    public static final ModuleMethod string$Mnempty$Qu;
    public static final ModuleMethod string$Mnreplace;
    public static final ModuleMethod string$Mnreplace$Mnall;
    public static final ModuleMethod string$Mnsplit;
    public static final ModuleMethod string$Mnsplit$Mnat$Mnany;
    public static final ModuleMethod string$Mnsplit$Mnat$Mnfirst;
    public static final ModuleMethod string$Mnsplit$Mnat$Mnfirst$Mnof$Mnany;
    public static final ModuleMethod string$Mnsplit$Mnat$Mnspaces;
    public static final ModuleMethod string$Mnstarts$Mnat;
    public static final ModuleMethod string$Mnsubstring;
    public static final ModuleMethod string$Mnto$Mnlower$Mncase;
    public static final ModuleMethod string$Mnto$Mnupper$Mncase;
    public static final ModuleMethod string$Mntrim;
    public static final ModuleMethod symbol$Mnappend;
    public static final ModuleMethod tan$Mndegrees;
    public static final ModuleMethod text$Mndeobfuscate;
    public static final ModuleMethod type$Mn$Grclass;
    public static final Macro use$Mnjson$Mnformat;

    /* JADX INFO: renamed from: while, reason: not valid java name */
    public static final Macro f0while;
    public static final Macro while$Mnwith$Mnbreak;
    public static final ModuleMethod yail$Mnalist$Mnlookup;
    public static final ModuleMethod yail$Mnatomic$Mnequal$Qu;
    public static final ModuleMethod yail$Mnceiling;
    public static final ModuleMethod yail$Mndivide;
    public static final ModuleMethod yail$Mnequal$Qu;
    public static final ModuleMethod yail$Mnfloor;
    public static final ModuleMethod yail$Mnfor$Mneach;
    public static final ModuleMethod yail$Mnfor$Mnrange;
    public static final ModuleMethod yail$Mnfor$Mnrange$Mnwith$Mnnumeric$Mnchecked$Mnargs;
    public static final ModuleMethod yail$Mnlist$Mn$Grkawa$Mnlist;
    public static final ModuleMethod yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
    public static final ModuleMethod yail$Mnlist$Mnappend$Ex;
    public static final ModuleMethod yail$Mnlist$Mncandidate$Qu;
    public static final ModuleMethod yail$Mnlist$Mncontents;
    public static final ModuleMethod yail$Mnlist$Mncopy;
    public static final ModuleMethod yail$Mnlist$Mnempty$Qu;
    public static final ModuleMethod yail$Mnlist$Mnfrom$Mncsv$Mnrow;
    public static final ModuleMethod yail$Mnlist$Mnfrom$Mncsv$Mntable;
    public static final ModuleMethod yail$Mnlist$Mnget$Mnitem;
    public static final ModuleMethod yail$Mnlist$Mnindex;
    public static final ModuleMethod yail$Mnlist$Mninsert$Mnitem$Ex;
    public static final ModuleMethod yail$Mnlist$Mnlength;
    public static final ModuleMethod yail$Mnlist$Mnmember$Qu;
    public static final ModuleMethod yail$Mnlist$Mnpick$Mnrandom;
    public static final ModuleMethod yail$Mnlist$Mnremove$Mnitem$Ex;
    public static final ModuleMethod yail$Mnlist$Mnset$Mnitem$Ex;
    public static final ModuleMethod yail$Mnlist$Mnto$Mncsv$Mnrow;
    public static final ModuleMethod yail$Mnlist$Mnto$Mncsv$Mntable;
    public static final ModuleMethod yail$Mnlist$Qu;
    public static final ModuleMethod yail$Mnnot;
    public static final ModuleMethod yail$Mnnot$Mnequal$Qu;
    public static final ModuleMethod yail$Mnnumber$Mnrange;
    public static final ModuleMethod yail$Mnround;
    static final SimpleSymbol Lit380 = (SimpleSymbol) new SimpleSymbol("add-to-components").readResolve();
    static final SimpleSymbol Lit379 = (SimpleSymbol) new SimpleSymbol(GetNamedPart.INSTANCEOF_METHOD_NAME).readResolve();
    static final SimpleSymbol Lit378 = (SimpleSymbol) new SimpleSymbol("init-components").readResolve();
    static final SimpleSymbol Lit377 = (SimpleSymbol) new SimpleSymbol("reverse").readResolve();
    static final SimpleSymbol Lit376 = (SimpleSymbol) new SimpleSymbol("init-global-variables").readResolve();
    static final SimpleSymbol Lit375 = (SimpleSymbol) new SimpleSymbol("*the-null-value*").readResolve();
    static final SimpleSymbol Lit374 = (SimpleSymbol) new SimpleSymbol("register-events").readResolve();
    static final SimpleSymbol Lit373 = (SimpleSymbol) new SimpleSymbol("try-catch").readResolve();
    static final SimpleSymbol Lit372 = (SimpleSymbol) new SimpleSymbol("symbols").readResolve();
    static final SimpleSymbol Lit371 = (SimpleSymbol) new SimpleSymbol("symbol->string").readResolve();
    static final SimpleSymbol Lit370 = (SimpleSymbol) new SimpleSymbol("string-append").readResolve();
    static final SimpleSymbol Lit369 = (SimpleSymbol) new SimpleSymbol("apply").readResolve();
    static final SimpleSymbol Lit368 = (SimpleSymbol) new SimpleSymbol("field").readResolve();
    static final SimpleSymbol Lit367 = (SimpleSymbol) new SimpleSymbol("cadddr").readResolve();
    static final SimpleSymbol Lit366 = (SimpleSymbol) new SimpleSymbol("caddr").readResolve();
    static final SimpleSymbol Lit365 = (SimpleSymbol) new SimpleSymbol("component-descriptors").readResolve();
    static final SimpleSymbol Lit364 = (SimpleSymbol) new SimpleSymbol("component-object").readResolve();
    static final SimpleSymbol Lit363 = (SimpleSymbol) new SimpleSymbol("component-container").readResolve();
    static final SimpleSymbol Lit362 = (SimpleSymbol) new SimpleSymbol("cadr").readResolve();
    static final SimpleSymbol Lit361 = (SimpleSymbol) new SimpleSymbol("component-info").readResolve();
    static final SimpleSymbol Lit360 = (SimpleSymbol) new SimpleSymbol("var-val-pairs").readResolve();
    static final SimpleSymbol Lit359 = (SimpleSymbol) new SimpleSymbol("add-to-global-var-environment").readResolve();
    static final SimpleSymbol Lit358 = (SimpleSymbol) new SimpleSymbol("var-val").readResolve();
    static final SimpleSymbol Lit357 = (SimpleSymbol) new SimpleSymbol("car").readResolve();
    static final SimpleSymbol Lit356 = (SimpleSymbol) new SimpleSymbol("for-each").readResolve();
    static final SimpleSymbol Lit355 = (SimpleSymbol) new SimpleSymbol("events").readResolve();
    static final SimpleSymbol Lit354 = (SimpleSymbol) new SimpleSymbol("event-info").readResolve();
    static final SimpleSymbol Lit353 = (SimpleSymbol) new SimpleSymbol("registerEventForDelegation").readResolve();
    static final SimpleSymbol Lit352 = (SimpleSymbol) new SimpleSymbol("SimpleEventDispatcher").readResolve();
    static final SimpleSymbol Lit351 = (SimpleSymbol) new SimpleSymbol("define-alias").readResolve();
    static final SimpleSymbol Lit350 = (SimpleSymbol) new SimpleSymbol("componentName").readResolve();
    static final SimpleSymbol Lit349 = (SimpleSymbol) new SimpleSymbol("string->symbol").readResolve();
    static final SimpleSymbol Lit348 = (SimpleSymbol) new SimpleSymbol("lookup-handler").readResolve();
    static final SimpleSymbol Lit347 = (SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.HandlesEventDispatching").readResolve();
    static final SimpleSymbol Lit346 = (SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.EventDispatcher").readResolve();
    static final SimpleSymbol Lit345 = (SimpleSymbol) new SimpleSymbol("process-exception").readResolve();
    static final SimpleSymbol Lit344 = (SimpleSymbol) new SimpleSymbol("exception").readResolve();
    static final SimpleSymbol Lit343 = (SimpleSymbol) new SimpleSymbol("args").readResolve();
    static final SimpleSymbol Lit342 = (SimpleSymbol) new SimpleSymbol("handler").readResolve();
    static final SimpleSymbol Lit341 = (SimpleSymbol) new SimpleSymbol("eventName").readResolve();
    static final SimpleSymbol Lit340 = (SimpleSymbol) new SimpleSymbol("componentObject").readResolve();
    static final SimpleSymbol Lit339 = (SimpleSymbol) new SimpleSymbol("lookup-in-form-environment").readResolve();
    static final SimpleSymbol Lit338 = (SimpleSymbol) new SimpleSymbol("eq?").readResolve();
    static final SimpleSymbol Lit337 = (SimpleSymbol) new SimpleSymbol("registeredObject").readResolve();
    static final SimpleSymbol Lit336 = (SimpleSymbol) new SimpleSymbol("is-bound-in-form-environment").readResolve();
    static final SimpleSymbol Lit335 = (SimpleSymbol) new SimpleSymbol("registeredComponentName").readResolve();
    static final SimpleSymbol Lit334 = (SimpleSymbol) new SimpleSymbol("java.lang.String").readResolve();
    static final SimpleSymbol Lit333 = (SimpleSymbol) new SimpleSymbol("as").readResolve();
    static final SimpleSymbol Lit332 = (SimpleSymbol) new SimpleSymbol("YailRuntimeError").readResolve();
    static final SimpleSymbol Lit331 = (SimpleSymbol) new SimpleSymbol("getMessage").readResolve();
    static final SimpleSymbol Lit330 = (SimpleSymbol) new SimpleSymbol("this").readResolve();
    static final SimpleSymbol Lit329 = (SimpleSymbol) new SimpleSymbol("ex").readResolve();
    static final SimpleSymbol Lit328 = (SimpleSymbol) new SimpleSymbol("send-error").readResolve();
    static final SimpleSymbol Lit327 = (SimpleSymbol) new SimpleSymbol("when").readResolve();
    static final SimpleSymbol Lit326 = (SimpleSymbol) new SimpleSymbol("error").readResolve();
    static final SimpleSymbol Lit325 = (SimpleSymbol) new SimpleSymbol("thunk").readResolve();
    static final SimpleSymbol Lit324 = (SimpleSymbol) new SimpleSymbol("form-do-after-creation").readResolve();
    static final SimpleSymbol Lit323 = (SimpleSymbol) new SimpleSymbol("add-to-form-do-after-creation").readResolve();
    static final SimpleSymbol Lit322 = (SimpleSymbol) new SimpleSymbol("val-thunk").readResolve();
    static final SimpleSymbol Lit321 = (SimpleSymbol) new SimpleSymbol("var").readResolve();
    static final SimpleSymbol Lit320 = (SimpleSymbol) new SimpleSymbol("global-vars-to-create").readResolve();
    static final SimpleSymbol Lit319 = (SimpleSymbol) new SimpleSymbol("init-thunk").readResolve();
    static final SimpleSymbol Lit318 = (SimpleSymbol) new SimpleSymbol("component-type").readResolve();
    static final SimpleSymbol Lit317 = (SimpleSymbol) new SimpleSymbol("container-name").readResolve();
    static final SimpleSymbol Lit316 = (SimpleSymbol) new SimpleSymbol("components-to-create").readResolve();
    static final SimpleSymbol Lit315 = (SimpleSymbol) new SimpleSymbol("set!").readResolve();
    static final SimpleSymbol Lit314 = (SimpleSymbol) new SimpleSymbol("event-name").readResolve();
    static final SimpleSymbol Lit313 = (SimpleSymbol) new SimpleSymbol("component-name").readResolve();
    static final SimpleSymbol Lit312 = (SimpleSymbol) new SimpleSymbol("cons").readResolve();
    static final SimpleSymbol Lit311 = (SimpleSymbol) new SimpleSymbol("events-to-register").readResolve();
    static final SimpleSymbol Lit310 = (SimpleSymbol) new SimpleSymbol("add-to-events").readResolve();
    static final SimpleSymbol Lit309 = (SimpleSymbol) new SimpleSymbol("gnu.lists.LList").readResolve();
    static final SimpleSymbol Lit308 = (SimpleSymbol) new SimpleSymbol("global-var-environment").readResolve();
    static final SimpleSymbol Lit307 = (SimpleSymbol) new SimpleSymbol("format").readResolve();
    static final SimpleSymbol Lit306 = (SimpleSymbol) new SimpleSymbol("make").readResolve();
    static final SimpleSymbol Lit305 = (SimpleSymbol) new SimpleSymbol("isBound").readResolve();
    static final SimpleSymbol Lit304 = (SimpleSymbol) new SimpleSymbol("default-value").readResolve();
    static final SimpleSymbol Lit303 = (SimpleSymbol) new SimpleSymbol("gnu.mapping.Symbol").readResolve();
    static final SimpleSymbol Lit302 = (SimpleSymbol) new SimpleSymbol("object").readResolve();
    static final SimpleSymbol Lit301 = (SimpleSymbol) new SimpleSymbol("form-environment").readResolve();
    static final SimpleSymbol Lit300 = (SimpleSymbol) new SimpleSymbol("name").readResolve();
    static final SimpleSymbol Lit299 = (SimpleSymbol) new SimpleSymbol("android-log-form").readResolve();
    static final SimpleSymbol Lit298 = (SimpleSymbol) new SimpleSymbol("::").readResolve();
    static final SimpleSymbol Lit297 = (SimpleSymbol) new SimpleSymbol("add-to-form-environment").readResolve();
    static final SimpleSymbol Lit296 = (SimpleSymbol) new SimpleSymbol("gnu.mapping.Environment").readResolve();
    static final SimpleSymbol Lit295 = (SimpleSymbol) new SimpleSymbol("message").readResolve();
    static final SimpleSymbol Lit294 = (SimpleSymbol) new SimpleSymbol("*debug-form*").readResolve();
    static final SimpleSymbol Lit293 = (SimpleSymbol) new SimpleSymbol("define").readResolve();
    static final SimpleSymbol Lit292 = (SimpleSymbol) new SimpleSymbol("add-to-global-vars").readResolve();
    static final SimpleSymbol Lit291 = (SimpleSymbol) new SimpleSymbol(LispLanguage.quote_sym).readResolve();
    static final SimpleSymbol Lit290 = (SimpleSymbol) new SimpleSymbol("*this-is-the-repl*").readResolve();
    static final SimpleSymbol Lit289 = (SimpleSymbol) new SimpleSymbol("delay").readResolve();
    static final SimpleSymbol Lit288 = (SimpleSymbol) new SimpleSymbol("proc").readResolve();
    static final SimpleSymbol Lit287 = (SimpleSymbol) new SimpleSymbol("*yail-loop*").readResolve();
    static final SimpleSymbol Lit286 = (SimpleSymbol) new SimpleSymbol("begin").readResolve();
    static final SimpleSymbol Lit285 = (SimpleSymbol) new SimpleSymbol("let").readResolve();
    static final SimpleSymbol Lit284 = (SimpleSymbol) new SimpleSymbol("lambda").readResolve();
    static final SimpleSymbol Lit283 = (SimpleSymbol) new SimpleSymbol("call-with-current-continuation").readResolve();
    static final SimpleSymbol Lit282 = (SimpleSymbol) new SimpleSymbol("loop").readResolve();
    static final SimpleSymbol Lit281 = (SimpleSymbol) new SimpleSymbol("if").readResolve();
    static final SimpleSymbol Lit280 = (SimpleSymbol) new SimpleSymbol(LispLanguage.quasiquote_sym).readResolve();
    static final SimpleSymbol Lit279 = (SimpleSymbol) new SimpleSymbol("$lookup$").readResolve();
    static final SimpleSymbol Lit278 = (SimpleSymbol) new SimpleSymbol("_").readResolve();
    static final SimpleSymbol Lit277 = (SimpleSymbol) new SimpleSymbol("clarify1").readResolve();
    static final SimpleSymbol Lit276 = (SimpleSymbol) new SimpleSymbol("clarify").readResolve();
    static final SimpleSymbol Lit275 = (SimpleSymbol) new SimpleSymbol("set-this-form").readResolve();
    static final SimpleSymbol Lit274 = (SimpleSymbol) new SimpleSymbol("init-runtime").readResolve();
    static final SimpleSymbol Lit273 = (SimpleSymbol) new SimpleSymbol("rename-component").readResolve();
    static final SimpleSymbol Lit272 = (SimpleSymbol) new SimpleSymbol("remove-component").readResolve();
    static final SimpleSymbol Lit271 = (SimpleSymbol) new SimpleSymbol("set-form-name").readResolve();
    static final SimpleSymbol Lit270 = (SimpleSymbol) new SimpleSymbol("clear-current-form").readResolve();
    static final SimpleSymbol Lit269 = (SimpleSymbol) new SimpleSymbol("send-to-block").readResolve();
    static final SimpleSymbol Lit268 = (SimpleSymbol) new SimpleSymbol("in-ui").readResolve();
    static final SyntaxRules Lit267 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\b", new Object[0], 2), "\u0001\u0001", "\u0011\u0018\u0004\t\u0003\b\u0011\u0018\f\b\u000b", new Object[]{Lit268, Lit289}, 0)}, 2);
    static final SimpleSymbol Lit266 = (SimpleSymbol) new SimpleSymbol("process-repl-input").readResolve();
    static final SimpleSymbol Lit265 = (SimpleSymbol) new SimpleSymbol("get-server-address-from-wifi").readResolve();
    static final SimpleSymbol Lit264 = (SimpleSymbol) new SimpleSymbol("close-screen-with-plain-text").readResolve();
    static final SimpleSymbol Lit263 = (SimpleSymbol) new SimpleSymbol("get-plain-start-text").readResolve();
    static final SimpleSymbol Lit262 = (SimpleSymbol) new SimpleSymbol("close-screen-with-value").readResolve();
    static final SimpleSymbol Lit261 = (SimpleSymbol) new SimpleSymbol("get-start-value").readResolve();
    static final SimpleSymbol Lit260 = (SimpleSymbol) new SimpleSymbol("open-another-screen-with-start-value").readResolve();
    static final SimpleSymbol Lit259 = (SimpleSymbol) new SimpleSymbol("open-another-screen").readResolve();
    static final SimpleSymbol Lit258 = (SimpleSymbol) new SimpleSymbol("close-application").readResolve();
    static final SimpleSymbol Lit257 = (SimpleSymbol) new SimpleSymbol("close-screen").readResolve();
    static final SimpleSymbol Lit256 = (SimpleSymbol) new SimpleSymbol("split-color").readResolve();
    static final SimpleSymbol Lit255 = (SimpleSymbol) new SimpleSymbol("make-color").readResolve();
    static final SimpleSymbol Lit254 = (SimpleSymbol) new SimpleSymbol("make-exact-yail-integer").readResolve();
    static final SimpleSymbol Lit253 = (SimpleSymbol) new SimpleSymbol("text-deobfuscate").readResolve();
    static final SimpleSymbol Lit252 = (SimpleSymbol) new SimpleSymbol("string-empty?").readResolve();
    static final SimpleSymbol Lit251 = (SimpleSymbol) new SimpleSymbol("string-replace-all").readResolve();
    static final SimpleSymbol Lit250 = (SimpleSymbol) new SimpleSymbol("string-trim").readResolve();
    static final SimpleSymbol Lit249 = (SimpleSymbol) new SimpleSymbol("string-substring").readResolve();
    static final SimpleSymbol Lit248 = (SimpleSymbol) new SimpleSymbol("string-split-at-spaces").readResolve();
    static final SimpleSymbol Lit247 = (SimpleSymbol) new SimpleSymbol("string-split-at-any").readResolve();
    static final SimpleSymbol Lit246 = (SimpleSymbol) new SimpleSymbol("string-split").readResolve();
    static final SimpleSymbol Lit245 = (SimpleSymbol) new SimpleSymbol("string-split-at-first-of-any").readResolve();
    static final SimpleSymbol Lit244 = (SimpleSymbol) new SimpleSymbol("string-split-at-first").readResolve();
    static final SimpleSymbol Lit243 = (SimpleSymbol) new SimpleSymbol("string-contains").readResolve();
    static final SimpleSymbol Lit242 = (SimpleSymbol) new SimpleSymbol("string-starts-at").readResolve();
    static final SimpleSymbol Lit241 = (SimpleSymbol) new SimpleSymbol("array->list").readResolve();
    static final SimpleSymbol Lit240 = (SimpleSymbol) new SimpleSymbol("make-disjunct").readResolve();
    static final SimpleSymbol Lit239 = (SimpleSymbol) new SimpleSymbol("pair-ok?").readResolve();
    static final SimpleSymbol Lit238 = (SimpleSymbol) new SimpleSymbol("yail-alist-lookup").readResolve();
    static final SimpleSymbol Lit237 = (SimpleSymbol) new SimpleSymbol("yail-number-range").readResolve();
    static final SimpleSymbol Lit236 = (SimpleSymbol) new SimpleSymbol("yail-for-range-with-numeric-checked-args").readResolve();
    static final SimpleSymbol Lit235 = (SimpleSymbol) new SimpleSymbol("yail-for-range").readResolve();
    static final SimpleSymbol Lit234 = (SimpleSymbol) new SimpleSymbol("yail-for-each").readResolve();
    static final SimpleSymbol Lit233 = (SimpleSymbol) new SimpleSymbol("yail-list-pick-random").readResolve();
    static final SimpleSymbol Lit232 = (SimpleSymbol) new SimpleSymbol("yail-list-member?").readResolve();
    static final SimpleSymbol Lit231 = (SimpleSymbol) new SimpleSymbol("yail-list-add-to-list!").readResolve();
    static final SimpleSymbol Lit230 = (SimpleSymbol) new SimpleSymbol("yail-list-append!").readResolve();
    static final SimpleSymbol Lit229 = (SimpleSymbol) new SimpleSymbol("yail-list-insert-item!").readResolve();
    static final SimpleSymbol Lit228 = (SimpleSymbol) new SimpleSymbol("yail-list-remove-item!").readResolve();
    static final SimpleSymbol Lit227 = (SimpleSymbol) new SimpleSymbol("yail-list-set-item!").readResolve();
    static final SimpleSymbol Lit226 = (SimpleSymbol) new SimpleSymbol("yail-list-get-item").readResolve();
    static final SimpleSymbol Lit225 = (SimpleSymbol) new SimpleSymbol("yail-list-index").readResolve();
    static final SimpleSymbol Lit224 = (SimpleSymbol) new SimpleSymbol("yail-list-length").readResolve();
    static final SimpleSymbol Lit223 = (SimpleSymbol) new SimpleSymbol("yail-list-from-csv-row").readResolve();
    static final SimpleSymbol Lit222 = (SimpleSymbol) new SimpleSymbol("yail-list-from-csv-table").readResolve();
    static final SimpleSymbol Lit221 = (SimpleSymbol) new SimpleSymbol("convert-to-strings-for-csv").readResolve();
    static final SimpleSymbol Lit220 = (SimpleSymbol) new SimpleSymbol("yail-list-to-csv-row").readResolve();
    static final SimpleSymbol Lit219 = (SimpleSymbol) new SimpleSymbol("yail-list-to-csv-table").readResolve();
    static final SimpleSymbol Lit218 = (SimpleSymbol) new SimpleSymbol("yail-list-copy").readResolve();
    static final SimpleSymbol Lit217 = (SimpleSymbol) new SimpleSymbol("make-yail-list").readResolve();
    static final SimpleSymbol Lit216 = (SimpleSymbol) new SimpleSymbol("yail-list-empty?").readResolve();
    static final SimpleSymbol Lit215 = (SimpleSymbol) new SimpleSymbol("yail-list->kawa-list").readResolve();
    static final SimpleSymbol Lit214 = (SimpleSymbol) new SimpleSymbol("kawa-list->yail-list").readResolve();
    static final SimpleSymbol Lit213 = (SimpleSymbol) new SimpleSymbol("insert-yail-list-header").readResolve();
    static final SimpleSymbol Lit212 = (SimpleSymbol) new SimpleSymbol("set-yail-list-contents!").readResolve();
    static final SimpleSymbol Lit211 = (SimpleSymbol) new SimpleSymbol("yail-list-contents").readResolve();
    static final SimpleSymbol Lit210 = (SimpleSymbol) new SimpleSymbol("yail-list-candidate?").readResolve();
    static final SimpleSymbol Lit209 = (SimpleSymbol) new SimpleSymbol("yail-list?").readResolve();
    static final SimpleSymbol Lit208 = (SimpleSymbol) new SimpleSymbol("internal-binary-convert").readResolve();
    static final SimpleSymbol Lit207 = (SimpleSymbol) new SimpleSymbol("alternate-number->string-binary").readResolve();
    static final SimpleSymbol Lit206 = (SimpleSymbol) new SimpleSymbol("patched-number->string-binary").readResolve();
    static final SimpleSymbol Lit205 = (SimpleSymbol) new SimpleSymbol("math-convert-dec-bin").readResolve();
    static final SimpleSymbol Lit204 = (SimpleSymbol) new SimpleSymbol("math-convert-bin-dec").readResolve();
    static final SimpleSymbol Lit203 = (SimpleSymbol) new SimpleSymbol("math-convert-hex-dec").readResolve();
    static final SimpleSymbol Lit202 = (SimpleSymbol) new SimpleSymbol("math-convert-dec-hex").readResolve();
    static final SimpleSymbol Lit201 = (SimpleSymbol) new SimpleSymbol("is-binary?").readResolve();
    static final SimpleSymbol Lit200 = (SimpleSymbol) new SimpleSymbol("is-hexadecimal?").readResolve();
    static final SimpleSymbol Lit199 = (SimpleSymbol) new SimpleSymbol("is-base10?").readResolve();
    static final SimpleSymbol Lit198 = (SimpleSymbol) new SimpleSymbol("is-number?").readResolve();
    static final SimpleSymbol Lit197 = (SimpleSymbol) new SimpleSymbol("format-as-decimal").readResolve();
    static final SimpleSymbol Lit196 = (SimpleSymbol) new SimpleSymbol("string-to-lower-case").readResolve();
    static final SimpleSymbol Lit195 = (SimpleSymbol) new SimpleSymbol("string-to-upper-case").readResolve();
    static final SimpleSymbol Lit194 = (SimpleSymbol) new SimpleSymbol("atan2-degrees").readResolve();
    static final SimpleSymbol Lit193 = (SimpleSymbol) new SimpleSymbol("atan-degrees").readResolve();
    static final SimpleSymbol Lit192 = (SimpleSymbol) new SimpleSymbol("acos-degrees").readResolve();
    static final SimpleSymbol Lit191 = (SimpleSymbol) new SimpleSymbol("asin-degrees").readResolve();
    static final SimpleSymbol Lit190 = (SimpleSymbol) new SimpleSymbol("tan-degrees").readResolve();
    static final SimpleSymbol Lit189 = (SimpleSymbol) new SimpleSymbol("cos-degrees").readResolve();
    static final SimpleSymbol Lit188 = (SimpleSymbol) new SimpleSymbol("sin-degrees").readResolve();
    static final SimpleSymbol Lit187 = (SimpleSymbol) new SimpleSymbol("radians->degrees").readResolve();
    static final SimpleSymbol Lit186 = (SimpleSymbol) new SimpleSymbol("degrees->radians").readResolve();
    static final SimpleSymbol Lit185 = (SimpleSymbol) new SimpleSymbol("radians->degrees-internal").readResolve();
    static final SimpleSymbol Lit184 = (SimpleSymbol) new SimpleSymbol("degrees->radians-internal").readResolve();
    static final SimpleSymbol Lit183 = (SimpleSymbol) new SimpleSymbol("yail-divide").readResolve();
    static final SimpleSymbol Lit182 = (SimpleSymbol) new SimpleSymbol("random-integer").readResolve();
    static final SimpleSymbol Lit181 = (SimpleSymbol) new SimpleSymbol("random-fraction").readResolve();
    static final SimpleSymbol Lit180 = (SimpleSymbol) new SimpleSymbol("random-set-seed").readResolve();
    static final SimpleSymbol Lit179 = (SimpleSymbol) new SimpleSymbol("yail-round").readResolve();
    static final SimpleSymbol Lit178 = (SimpleSymbol) new SimpleSymbol("yail-ceiling").readResolve();
    static final SimpleSymbol Lit177 = (SimpleSymbol) new SimpleSymbol("yail-floor").readResolve();
    static final SimpleSymbol Lit176 = (SimpleSymbol) new SimpleSymbol("process-or-delayed").readResolve();
    static final SimpleSymbol Lit175 = (SimpleSymbol) new SimpleSymbol("process-and-delayed").readResolve();
    static final SimpleSymbol Lit174 = (SimpleSymbol) new SimpleSymbol("yail-not-equal?").readResolve();
    static final SimpleSymbol Lit173 = (SimpleSymbol) new SimpleSymbol("as-number").readResolve();
    static final SimpleSymbol Lit172 = (SimpleSymbol) new SimpleSymbol("yail-atomic-equal?").readResolve();
    static final SimpleSymbol Lit171 = (SimpleSymbol) new SimpleSymbol("yail-equal?").readResolve();
    static final SimpleSymbol Lit170 = (SimpleSymbol) new SimpleSymbol("appinventor-number->string").readResolve();
    static final SimpleSymbol Lit169 = (SimpleSymbol) new SimpleSymbol("*format-inexact*").readResolve();
    static final SimpleSymbol Lit168 = (SimpleSymbol) new SimpleSymbol("padded-string->number").readResolve();
    static final SimpleSymbol Lit167 = (SimpleSymbol) new SimpleSymbol("boolean->string").readResolve();
    static final SimpleSymbol Lit166 = (SimpleSymbol) new SimpleSymbol("all-coercible?").readResolve();
    static final SimpleSymbol Lit165 = (SimpleSymbol) new SimpleSymbol("is-coercible?").readResolve();
    static final SimpleSymbol Lit164 = (SimpleSymbol) new SimpleSymbol("coerce-to-boolean").readResolve();
    static final SimpleSymbol Lit163 = (SimpleSymbol) new SimpleSymbol("coerce-to-yail-list").readResolve();
    static final SimpleSymbol Lit162 = (SimpleSymbol) new SimpleSymbol("string-replace").readResolve();
    static final SimpleSymbol Lit161 = (SimpleSymbol) new SimpleSymbol("join-strings").readResolve();
    static final SimpleSymbol Lit160 = (SimpleSymbol) new SimpleSymbol("get-display-representation").readResolve();
    static final SimpleSymbol Lit159 = (SimpleSymbol) new SimpleSymbol("coerce-to-string").readResolve();
    static final SyntaxRules Lit158 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\b", new Object[0], 0), "", "\u0018\u0004", new Object[]{PairWithPosition.make(Lit281, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("*testing*").readResolve(), PairWithPosition.make(Boolean.TRUE, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make((SimpleSymbol) new SimpleSymbol("*").readResolve(), Pair.make(Pair.make(Lit280, Pair.make((SimpleSymbol) new SimpleSymbol("ShowListsAsJson").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 5214219), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make((SimpleSymbol) new SimpleSymbol("SimpleForm").readResolve(), Pair.make(Pair.make(Lit280, Pair.make((SimpleSymbol) new SimpleSymbol("getActiveForm").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 5214238), LList.Empty, "/tmp/runtime5596717543335049868.scm", 5214237), LList.Empty, "/tmp/runtime5596717543335049868.scm", 5214237), "/tmp/runtime5596717543335049868.scm", 5214218), LList.Empty, "/tmp/runtime5596717543335049868.scm", 5214218), "/tmp/runtime5596717543335049868.scm", 5210132), "/tmp/runtime5596717543335049868.scm", 5210122), "/tmp/runtime5596717543335049868.scm", 5210118)}, 0)}, 0);
    static final SimpleSymbol Lit157 = (SimpleSymbol) new SimpleSymbol("use-json-format").readResolve();
    static final SimpleSymbol Lit156 = (SimpleSymbol) new SimpleSymbol("coerce-to-number").readResolve();
    static final SimpleSymbol Lit155 = (SimpleSymbol) new SimpleSymbol("type->class").readResolve();
    static final SimpleSymbol Lit154 = (SimpleSymbol) new SimpleSymbol("coerce-to-component-of-type").readResolve();
    static final SimpleSymbol Lit153 = (SimpleSymbol) new SimpleSymbol("coerce-to-component").readResolve();
    static final SimpleSymbol Lit152 = (SimpleSymbol) new SimpleSymbol("coerce-to-instant").readResolve();
    static final SimpleSymbol Lit151 = (SimpleSymbol) new SimpleSymbol("coerce-to-text").readResolve();
    static final SimpleSymbol Lit150 = (SimpleSymbol) new SimpleSymbol("coerce-arg").readResolve();
    static final SimpleSymbol Lit149 = (SimpleSymbol) new SimpleSymbol("coerce-args").readResolve();
    static final SimpleSymbol Lit148 = (SimpleSymbol) new SimpleSymbol("show-arglist-no-parens").readResolve();
    static final SimpleSymbol Lit147 = (SimpleSymbol) new SimpleSymbol("generate-runtime-type-error").readResolve();
    static final SimpleSymbol Lit146 = (SimpleSymbol) new SimpleSymbol("%set-subform-layout-property!").readResolve();
    static final SimpleSymbol Lit145 = (SimpleSymbol) new SimpleSymbol("%set-and-coerce-property!").readResolve();
    static final SimpleSymbol Lit144 = (SimpleSymbol) new SimpleSymbol("call-with-coerced-args").readResolve();
    static final SimpleSymbol Lit143 = (SimpleSymbol) new SimpleSymbol("yail-not").readResolve();
    static final SimpleSymbol Lit142 = (SimpleSymbol) new SimpleSymbol("signal-runtime-form-error").readResolve();
    static final SimpleSymbol Lit141 = (SimpleSymbol) new SimpleSymbol("signal-runtime-error").readResolve();
    static final SimpleSymbol Lit140 = (SimpleSymbol) new SimpleSymbol("sanitize-atomic").readResolve();
    static final SimpleSymbol Lit139 = (SimpleSymbol) new SimpleSymbol("java-collection->kawa-list").readResolve();
    static final SimpleSymbol Lit138 = (SimpleSymbol) new SimpleSymbol("java-collection->yail-list").readResolve();
    static final SimpleSymbol Lit137 = (SimpleSymbol) new SimpleSymbol("sanitize-component-data").readResolve();
    static final SimpleSymbol Lit136 = (SimpleSymbol) new SimpleSymbol("call-yail-primitive").readResolve();
    static final SimpleSymbol Lit135 = (SimpleSymbol) new SimpleSymbol("call-component-type-method").readResolve();
    static final SimpleSymbol Lit134 = (SimpleSymbol) new SimpleSymbol("call-component-method").readResolve();
    static final SyntaxRules Lit133 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\r\u0017\u0010\b\b", new Object[0], 3), "\u0001\u0001\u0003", "\u0011\u0018\u0004\b\u0011\u0018\f\u0011\b\u0003\b\u0011\u0018\u0014\u0011\u0018\u001c\t\u0010\b\u0011\u0018$\t\u000bA\u0011\u0018,\u0011\u0015\u0013\u00184\u0018<", new Object[]{Lit283, Lit284, Lit285, Lit282, Lit281, Lit286, PairWithPosition.make(PairWithPosition.make(Lit282, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3510278), LList.Empty, "/tmp/runtime5596717543335049868.scm", 3510278), PairWithPosition.make(Lit375, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3514379)}, 1)}, 3);
    static final SimpleSymbol Lit132 = (SimpleSymbol) new SimpleSymbol("while-with-break").readResolve();
    static final SyntaxRules Lit131 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\f\u0017\f\u001f\f'\f/\b", new Object[0], 6), "\u0001\u0001\u0001\u0001\u0001\u0001", "\u0011\u0018\u0004\b\u0011\u0018\f\u0011\b\u0003\b\u0011\u0018\u0014A\u0011\u0018\f\u0011\b\u000b\b\u0013\t\u001b\t#\b+", new Object[]{Lit283, Lit284, Lit235}, 0)}, 6);
    static final SimpleSymbol Lit130 = (SimpleSymbol) new SimpleSymbol("forrange-with-break").readResolve();
    static final SyntaxRules Lit129 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\f\u0017\f\u001f\b", new Object[0], 4), "\u0001\u0001\u0001\u0001", "\u0011\u0018\u0004\b\u0011\u0018\f\u0011\b\u0003\b\u0011\u0018\u0014i\b\u0011\u0018\u001c\b\u0011\u0018\f\u0011\b\u000b\b\u0013\b\u0011\u0018$\u0011\u0018\u001c\b\u001b", new Object[]{Lit283, Lit284, Lit285, Lit288, Lit234}, 0)}, 4);
    static final SimpleSymbol Lit128 = (SimpleSymbol) new SimpleSymbol("foreach-with-break").readResolve();
    static final PairWithPosition Lit127 = PairWithPosition.make(null, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3313677);
    static final PairWithPosition Lit126 = PairWithPosition.make(PairWithPosition.make(Lit287, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3309583), LList.Empty, "/tmp/runtime5596717543335049868.scm", 3309583);
    static final PairWithPosition Lit125 = PairWithPosition.make(Lit286, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3305487);
    static final PairWithPosition Lit124 = PairWithPosition.make(Lit286, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3301389);
    static final PairWithPosition Lit123 = PairWithPosition.make(Lit281, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3297289);
    static final PairWithPosition Lit122 = PairWithPosition.make(Lit285, PairWithPosition.make(Lit287, PairWithPosition.make(LList.Empty, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3293208), "/tmp/runtime5596717543335049868.scm", 3293196), "/tmp/runtime5596717543335049868.scm", 3293191);

    public runtime() {
        ModuleInfo.register(this);
    }

    public static Object lookupGlobalVarInCurrentFormEnvironment(Symbol symbol) {
        return lookupGlobalVarInCurrentFormEnvironment(symbol, Boolean.FALSE);
    }

    public static Object lookupInCurrentFormEnvironment(Symbol symbol) {
        return lookupInCurrentFormEnvironment(symbol, Boolean.FALSE);
    }

    @Override // gnu.expr.ModuleBody
    public final void run(CallContext $ctx) throws Throwable {
        Consumer consumer = $ctx.consumer;
        $Stdebug$St = Boolean.FALSE;
        $Stthis$Mnis$Mnthe$Mnrepl$St = Boolean.FALSE;
        $Sttesting$St = Boolean.FALSE;
        $Stinit$Mnthunk$Mnenvironment$St = Environment.make("init-thunk-environment");
        $Sttest$Mnenvironment$St = Environment.make("test-env");
        $Sttest$Mnglobal$Mnvar$Mnenvironment$St = Environment.make("test-global-var-env");
        $Stthe$Mnnull$Mnvalue$St = null;
        $Stthe$Mnnull$Mnvalue$Mnprinted$Mnrep$St = "*nothing*";
        $Stthe$Mnempty$Mnstring$Mnprinted$Mnrep$St = "*empty-string*";
        $Stnon$Mncoercible$Mnvalue$St = Lit2;
        $Stjava$Mnexception$Mnmessage$St = "An internal system error occurred: ";
        get$Mnoriginal$Mndisplay$Mnrepresentation = lambda$Fn4;
        get$Mnjson$Mndisplay$Mnrepresentation = lambda$Fn7;
        $Strandom$Mnnumber$Mngenerator$St = new Random();
        Object objApply2 = AddOp.$Mn.apply2(expt.expt(Lit19, Lit20), Lit17);
        try {
            highest = (Numeric) objApply2;
            Object objApply1 = AddOp.$Mn.apply1(highest);
            try {
                lowest = (Numeric) objApply1;
                clip$Mnto$Mnjava$Mnint$Mnrange = lambda$Fn11;
                ERROR_DIVISION_BY_ZERO = Integer.valueOf(ErrorMessages.ERROR_DIVISION_BY_ZERO);
                $Stpi$St = Lit21;
                $Styail$Mnlist$St = Lit27;
                $Stmax$Mncolor$Mncomponent$St = numbers.exact(Lit29);
                $Stcolor$Mnalpha$Mnposition$St = numbers.exact(Lit31);
                $Stcolor$Mnred$Mnposition$St = numbers.exact(Lit32);
                $Stcolor$Mngreen$Mnposition$St = numbers.exact(Lit30);
                $Stcolor$Mnblue$Mnposition$St = numbers.exact(Lit18);
                $Stalpha$Mnopaque$St = numbers.exact(Lit29);
                $Strun$Mntelnet$Mnrepl$St = Boolean.TRUE;
                $Stnum$Mnconnections$St = Lit17;
                $Strepl$Mnserver$Mnaddress$St = "NONE";
                $Strepl$Mnport$St = Lit35;
                $Stui$Mnhandler$St = null;
                $Stthis$Mnform$St = null;
            } catch (ClassCastException e) {
                throw new WrongType(e, "lowest", -2, objApply1);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "highest", -2, objApply2);
        }
    }

    public static void androidLog(Object message) {
    }

    @Override // gnu.expr.ModuleBody
    public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
        switch (moduleMethod.selector) {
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
            case 13:
            case 14:
            case 16:
            case 18:
            case 19:
            case 21:
            case 22:
            case 23:
            case 26:
            case 28:
            case 30:
            case 31:
            case 33:
            case 34:
            case 35:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 46:
            case 47:
            case R.styleable.Theme_actionButtonStyle /* 49 */:
            case 50:
            case R.styleable.Theme_buttonBarButtonStyle /* 51 */:
            case R.styleable.Theme_selectableItemBackground /* 52 */:
            case R.styleable.Theme_dividerVertical /* 54 */:
            case R.styleable.Theme_dividerHorizontal /* 55 */:
            case R.styleable.Theme_popupMenuStyle /* 59 */:
            case R.styleable.Theme_searchViewStyle /* 66 */:
            case R.styleable.Theme_listPreferredItemHeight /* 67 */:
            case PrettyWriter.NEWLINE_LITERAL /* 76 */:
            case 77:
            case R.styleable.Theme_listChoiceBackgroundIndicator /* 79 */:
            case R.styleable.Theme_colorPrimary /* 80 */:
            case R.styleable.Theme_colorPrimaryDark /* 81 */:
            case R.styleable.Theme_colorButtonNormal /* 86 */:
            case R.styleable.Theme_colorSwitchThumbNormal /* 87 */:
            case R.styleable.Theme_alertDialogButtonGroupStyle /* 89 */:
            case 100:
            case 103:
            case 118:
            case 123:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case 136:
            case 137:
            case 138:
            case 140:
            case 141:
            case 142:
            case 143:
            case 144:
            case 148:
            case 149:
            case 150:
            case 151:
            case 152:
            case 153:
            case 155:
            case 157:
            case 159:
            case 163:
            case 164:
            case 166:
            case 167:
            case YaVersion.YOUNG_ANDROID_VERSION /* 169 */:
            case 171:
            case 172:
            case 173:
            case 174:
            case 177:
            case 178:
            case 179:
            default:
                return super.match1(moduleMethod, obj, callContext);
            case 15:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 17:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 20:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 24:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 25:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 27:
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 29:
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 32:
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 36:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 42:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 43:
                if (!(obj instanceof Collection)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 44:
                if (!(obj instanceof Collection)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 45:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 48:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_selectableItemBackgroundBorderless /* 53 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_activityChooserViewStyle /* 56 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_toolbarStyle /* 57 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_toolbarNavigationButtonStyle /* 58 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 60:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_editTextColor /* 61 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_editTextBackground /* 62 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_textAppearanceSearchResultTitle /* 63 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 64:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_textColorSearchUrl /* 65 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_listPreferredItemHeightSmall /* 68 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_listPreferredItemHeightLarge /* 69 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 70:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_listPreferredItemPaddingRight /* 71 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_dropDownListViewStyle /* 72 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_listPopupWindowStyle /* 73 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_textAppearanceListItem /* 74 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_textAppearanceListItemSmall /* 75 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 78:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 82:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 83:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_colorControlActivated /* 84 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_colorControlHighlight /* 85 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_alertDialogStyle /* 88 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 90:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_alertDialogTheme /* 91 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_textColorAlertDialogListItem /* 92 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_buttonBarPositiveButtonStyle /* 93 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_buttonBarNegativeButtonStyle /* 94 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_buttonBarNeutralButtonStyle /* 95 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_autoCompleteTextViewStyle /* 96 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_buttonStyle /* 97 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_buttonStyleSmall /* 98 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case R.styleable.Theme_checkboxStyle /* 99 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 101:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 102:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 104:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 105:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 106:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 107:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 108:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 109:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case Constants.BILLING_ERROR_OTHER_ERROR /* 110 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case Constants.BILLING_ERROR_CONSUME_FAILED /* 111 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 112:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 113:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 114:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 115:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 116:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 117:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 119:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 120:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 121:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 122:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 124:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 125:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case TransportMediator.KEYCODE_MEDIA_PLAY /* 126 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case TransportMediator.KEYCODE_MEDIA_PAUSE /* 127 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 128:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 129:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case TransportMediator.KEYCODE_MEDIA_RECORD /* 130 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 139:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 145:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 146:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 147:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 154:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 156:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 158:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case ComponentConstants.TEXTBOX_PREFERRED_WIDTH /* 160 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 161:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 162:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 165:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 168:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 170:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 175:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 176:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 180:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 181:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
        }
    }

    static {
        SimpleSymbol simpleSymbol = (SimpleSymbol) new SimpleSymbol("*yail-break*").readResolve();
        Lit111 = simpleSymbol;
        Lit121 = PairWithPosition.make(simpleSymbol, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3289101);
        Lit120 = PairWithPosition.make(Lit284, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3289093);
        Lit119 = PairWithPosition.make(Lit283, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3284996);
        Lit118 = (SimpleSymbol) new SimpleSymbol("while").readResolve();
        Lit117 = PairWithPosition.make(Lit284, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3264535);
        Lit116 = PairWithPosition.make(Lit235, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3264519);
        Lit115 = PairWithPosition.make(Lit111, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3260429);
        Lit114 = PairWithPosition.make(Lit284, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3260421);
        Lit113 = PairWithPosition.make(Lit283, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3256324);
        Lit112 = (SimpleSymbol) new SimpleSymbol("forrange").readResolve();
        Lit110 = PairWithPosition.make(Lit234, PairWithPosition.make(Lit288, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3186712), "/tmp/runtime5596717543335049868.scm", 3186697);
        Lit109 = PairWithPosition.make(Lit284, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3182611);
        Lit108 = PairWithPosition.make(Lit288, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3182605);
        Lit107 = PairWithPosition.make(Lit285, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3182599);
        Lit106 = PairWithPosition.make(Lit111, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3178509);
        Lit105 = PairWithPosition.make(Lit284, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3178501);
        Lit104 = PairWithPosition.make(Lit283, LList.Empty, "/tmp/runtime5596717543335049868.scm", 3174404);
        Lit103 = (SimpleSymbol) new SimpleSymbol("foreach").readResolve();
        Lit102 = (SimpleSymbol) new SimpleSymbol("reset-current-form-environment").readResolve();
        Lit101 = (SimpleSymbol) new SimpleSymbol("lookup-global-var-in-current-form-environment").readResolve();
        Lit100 = (SimpleSymbol) new SimpleSymbol("add-global-var-to-current-form-environment").readResolve();
        Lit99 = (SimpleSymbol) new SimpleSymbol("rename-in-current-form-environment").readResolve();
        Lit98 = (SimpleSymbol) new SimpleSymbol("delete-from-current-form-environment").readResolve();
        Lit97 = (SimpleSymbol) new SimpleSymbol("lookup-in-current-form-environment").readResolve();
        Lit96 = (SimpleSymbol) new SimpleSymbol("add-to-current-form-environment").readResolve();
        Lit95 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\r\u0007\u0000\b\b", new Object[0], 1), "\u0003", "\u0011\u0018\u0004\u0011\u0018\f1\u0011\u0018\u0014\b\u0005\u0003\b\u0011\u0018\u001c\b\u0011\u0018$\b\u0011\u0018\u0014\b\u0005\u0003", new Object[]{Lit281, Lit290, Lit286, Lit323, Lit289}, 1)}, 1);
        Lit94 = (SimpleSymbol) new SimpleSymbol("do-after-form-creation").readResolve();
        Lit93 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018<\f\u0007\r\u000f\b\b\b\r\u0017\u0010\b\b", new Object[0], 3), "\u0001\u0003\u0003", "\u0011\u0018\u0004\b\u0011\u0018\f\u0011\u0018\u0014¡\u0011\u0018\u001c)\u0011\u0018$\b\u0003\b\u0011\u0018,\u0019\b\r\u000b\b\u0015\u0013\b\u0011\u00184)\u0011\u0018$\b\u0003\b\u0011\u0018,\t\u0010\b\u0011\u0018,\u0019\b\r\u000b\b\u0015\u0013", new Object[]{Lit286, Lit281, Lit290, Lit100, Lit291, Lit284, Lit292}, 1), new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\b", new Object[0], 2), "\u0001\u0001", "\u0011\u0018\u0004\b\u0011\u0018\f\u0011\u0018\u0014Y\u0011\u0018\u001c)\u0011\u0018$\b\u0003\b\u000b\b\u0011\u0018,)\u0011\u0018$\b\u0003\b\u0011\u00184\t\u0010\b\u000b", new Object[]{Lit286, Lit281, Lit290, Lit100, Lit291, Lit292, Lit284}, 0)}, 3);
        Lit92 = (SimpleSymbol) new SimpleSymbol("def").readResolve();
        Lit91 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\b\u0011\u0018\u0004\u0011\u0018\f\u0091\u0011\u0018\u0014\u0011\u0018\u001c)\u0011\u0018$\b\u000b\b\u0011\u0018$\b\u0013\b\u0011\u0018,)\u0011\u0018$\b\u000b\b\u0011\u0018$\b\u0013", new Object[]{Lit281, Lit290, PairWithPosition.make(Lit279, Pair.make(Lit346, Pair.make(Pair.make(Lit280, Pair.make(Lit353, LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 2633745), PairWithPosition.make(Lit333, PairWithPosition.make(Lit347, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("*this-form*").readResolve(), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2637911), "/tmp/runtime5596717543335049868.scm", 2637845), "/tmp/runtime5596717543335049868.scm", 2637841), Lit291, Lit310}, 0);
        Lit90 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\t\u001b\b\"", new Object[0], 0);
        Lit89 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\u0013", new Object[0], 0);
        Lit88 = (SimpleSymbol) new SimpleSymbol("$").readResolve();
        Lit87 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\u000b", new Object[0], 0);
        SimpleSymbol simpleSymbol2 = (SimpleSymbol) new SimpleSymbol("define-event-helper").readResolve();
        Lit79 = simpleSymbol2;
        Lit86 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\u0018\u0004", new Object[]{PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2609164)}, 0);
        Lit85 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\u0018\u0004", new Object[]{PairWithPosition.make(Lit286, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2605066)}, 0);
        Lit84 = new SyntaxPattern("\f\u0007\f\u000f\f\u0017\f\u001f#", new Object[0], 5);
        Lit83 = (SimpleSymbol) new SimpleSymbol("define-event").readResolve();
        Object[] objArr = {Lit278};
        SyntaxPattern syntaxPattern = new SyntaxPattern("\f\u0018\r\u0007\u0000\b\b", new Object[0], 1);
        SimpleSymbol simpleSymbol3 = (SimpleSymbol) new SimpleSymbol("list").readResolve();
        Lit7 = simpleSymbol3;
        Lit82 = new SyntaxRules(objArr, new SyntaxRule[]{new SyntaxRule(syntaxPattern, "\u0003", "\u0011\u0018\u0004\b\u0005\u0003", new Object[]{simpleSymbol3}, 1)}, 1);
        Lit81 = (SimpleSymbol) new SimpleSymbol("*list-for-runtime*").readResolve();
        Lit80 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007,\r\u000f\b\b\b,\r\u0017\u0010\b\b\b", new Object[0], 3), "\u0001\u0003\u0003", "\u0011\u0018\u0004Ù\u0011\u0018\f)\t\u0003\b\r\u000b\b\u0011\u0018\u0014Q\b\r\t\u000b\b\u0011\u0018\u001c\b\u000b\b\u0015\u0013\b\u0011\u0018$\u0011\u0018,Y\u0011\u00184)\u0011\u0018<\b\u0003\b\u0003\b\u0011\u0018D)\u0011\u0018<\b\u0003\b\u0003", new Object[]{Lit286, Lit293, Lit285, Lit137, Lit281, Lit290, Lit96, Lit291, Lit297}, 1)}, 3);
        SimpleSymbol simpleSymbol4 = (SimpleSymbol) new SimpleSymbol("symbol-append").readResolve();
        Lit75 = simpleSymbol4;
        Lit78 = new SyntaxTemplate("\u0001\u0001\u0001", "\u0011\u0018\u0004\t\u000b\u0011\u0018\f\b\u0013", new Object[]{simpleSymbol4, PairWithPosition.make(Lit291, PairWithPosition.make(Lit88, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2375747), "/tmp/runtime5596717543335049868.scm", 2375747)}, 0);
        Lit77 = new SyntaxPattern("\f\u0007\f\u000f\f\u0017\b", new Object[0], 3);
        Lit76 = (SimpleSymbol) new SimpleSymbol("gen-event-name").readResolve();
        Object[] objArr2 = {Lit278};
        SyntaxPattern syntaxPattern2 = new SyntaxPattern("\f\u0018\f\u0007\f\u000f\f\u0017\f\u001f\b", new Object[0], 4);
        SimpleSymbol simpleSymbol5 = Lit293;
        PairWithPosition pairWithPositionMake = PairWithPosition.make(Lit297, PairWithPosition.make(Lit300, PairWithPosition.make(Lit298, PairWithPosition.make(Lit303, PairWithPosition.make(Lit302, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1306692), "/tmp/runtime5596717543335049868.scm", 1306673), "/tmp/runtime5596717543335049868.scm", 1306670), "/tmp/runtime5596717543335049868.scm", 1306665), "/tmp/runtime5596717543335049868.scm", 1306640);
        PairWithPosition pairWithPositionMake2 = PairWithPosition.make(Lit299, PairWithPosition.make(PairWithPosition.make(Lit307, PairWithPosition.make(Boolean.FALSE, PairWithPosition.make("Adding ~A to env ~A with value ~A", PairWithPosition.make(Lit300, PairWithPosition.make(Lit301, PairWithPosition.make(Lit302, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1310817), "/tmp/runtime5596717543335049868.scm", 1310800), "/tmp/runtime5596717543335049868.scm", 1310795), "/tmp/runtime5596717543335049868.scm", 1310759), "/tmp/runtime5596717543335049868.scm", 1310756), "/tmp/runtime5596717543335049868.scm", 1310748), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1310748), "/tmp/runtime5596717543335049868.scm", 1310730);
        SimpleSymbol simpleSymbol6 = Lit279;
        SimpleSymbol simpleSymbol7 = Lit296;
        SimpleSymbol simpleSymbol8 = Lit280;
        SimpleSymbol simpleSymbol9 = (SimpleSymbol) new SimpleSymbol("put").readResolve();
        Lit0 = simpleSymbol9;
        SimpleSymbol simpleSymbol10 = Lit293;
        PairWithPosition pairWithPositionMake3 = PairWithPosition.make(Lit339, PairWithPosition.make(Lit300, PairWithPosition.make(Lit298, PairWithPosition.make(Lit303, PairWithPosition.make(Special.optional, PairWithPosition.make(PairWithPosition.make(Lit304, PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1323105), "/tmp/runtime5596717543335049868.scm", 1323090), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1323090), "/tmp/runtime5596717543335049868.scm", 1323079), "/tmp/runtime5596717543335049868.scm", 1323060), "/tmp/runtime5596717543335049868.scm", 1323057), "/tmp/runtime5596717543335049868.scm", 1323052), "/tmp/runtime5596717543335049868.scm", 1323024);
        SimpleSymbol simpleSymbol11 = Lit281;
        PairWithPosition pairWithPositionMake4 = PairWithPosition.make((SimpleSymbol) new SimpleSymbol("and").readResolve(), PairWithPosition.make(PairWithPosition.make((SimpleSymbol) new SimpleSymbol("not").readResolve(), PairWithPosition.make(PairWithPosition.make(Lit338, PairWithPosition.make(Lit301, PairWithPosition.make(null, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1327150), "/tmp/runtime5596717543335049868.scm", 1327133), "/tmp/runtime5596717543335049868.scm", 1327128), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1327128), "/tmp/runtime5596717543335049868.scm", 1327123), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(Lit296, Pair.make(Pair.make(Lit280, Pair.make(Lit305, LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1331220), PairWithPosition.make(Lit301, PairWithPosition.make(Lit300, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1331269), "/tmp/runtime5596717543335049868.scm", 1331252), "/tmp/runtime5596717543335049868.scm", 1331219), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1331219), "/tmp/runtime5596717543335049868.scm", 1327123), "/tmp/runtime5596717543335049868.scm", 1327118);
        SimpleSymbol simpleSymbol12 = Lit279;
        SimpleSymbol simpleSymbol13 = Lit296;
        SimpleSymbol simpleSymbol14 = Lit280;
        SimpleSymbol simpleSymbol15 = (SimpleSymbol) new SimpleSymbol("get").readResolve();
        Lit1 = simpleSymbol15;
        SimpleSymbol simpleSymbol16 = Lit293;
        PairWithPosition pairWithPositionMake5 = PairWithPosition.make((SimpleSymbol) new SimpleSymbol("dispatchEvent").readResolve(), PairWithPosition.make(Lit340, PairWithPosition.make(Lit298, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.Component").readResolve(), PairWithPosition.make(Lit335, PairWithPosition.make(Lit298, PairWithPosition.make(Lit334, PairWithPosition.make(Lit341, PairWithPosition.make(Lit298, PairWithPosition.make(Lit334, PairWithPosition.make(Lit343, PairWithPosition.make(Lit298, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("java.lang.Object[]").readResolve(), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1691687), "/tmp/runtime5596717543335049868.scm", 1691684), "/tmp/runtime5596717543335049868.scm", 1691679), "/tmp/runtime5596717543335049868.scm", 1687596), "/tmp/runtime5596717543335049868.scm", 1687593), "/tmp/runtime5596717543335049868.scm", 1687583), "/tmp/runtime5596717543335049868.scm", 1683514), "/tmp/runtime5596717543335049868.scm", 1683511), "/tmp/runtime5596717543335049868.scm", 1683487), "/tmp/runtime5596717543335049868.scm", 1679410), "/tmp/runtime5596717543335049868.scm", 1679407), "/tmp/runtime5596717543335049868.scm", 1679391), "/tmp/runtime5596717543335049868.scm", 1679376);
        SimpleSymbol simpleSymbol17 = Lit298;
        SimpleSymbol simpleSymbol18 = (SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN).readResolve();
        Lit6 = simpleSymbol18;
        SimpleSymbol simpleSymbol19 = Lit285;
        PairWithPosition pairWithPositionMake6 = PairWithPosition.make(PairWithPosition.make(Lit337, PairWithPosition.make(PairWithPosition.make(Lit349, PairWithPosition.make(Lit335, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1716276), "/tmp/runtime5596717543335049868.scm", 1716260), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1716260), "/tmp/runtime5596717543335049868.scm", 1716242), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1716241);
        SimpleSymbol simpleSymbol20 = Lit281;
        PairWithPosition pairWithPositionMake7 = PairWithPosition.make(Lit336, PairWithPosition.make(Lit337, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1720372), "/tmp/runtime5596717543335049868.scm", 1720342);
        SimpleSymbol simpleSymbol21 = Lit281;
        PairWithPosition pairWithPositionMake8 = PairWithPosition.make(Lit338, PairWithPosition.make(PairWithPosition.make(Lit339, PairWithPosition.make(Lit337, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1724475), "/tmp/runtime5596717543335049868.scm", 1724447), PairWithPosition.make(Lit340, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1724493), "/tmp/runtime5596717543335049868.scm", 1724447), "/tmp/runtime5596717543335049868.scm", 1724442);
        SimpleSymbol simpleSymbol22 = Lit285;
        PairWithPosition pairWithPositionMake9 = PairWithPosition.make(PairWithPosition.make(Lit342, PairWithPosition.make(PairWithPosition.make(Lit348, PairWithPosition.make(Lit335, PairWithPosition.make(Lit341, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1728592), "/tmp/runtime5596717543335049868.scm", 1728568), "/tmp/runtime5596717543335049868.scm", 1728552), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1728552), "/tmp/runtime5596717543335049868.scm", 1728543), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1728542);
        SimpleSymbol simpleSymbol23 = Lit373;
        SimpleSymbol simpleSymbol24 = Lit286;
        SimpleSymbol simpleSymbol25 = Lit369;
        SimpleSymbol simpleSymbol26 = Lit342;
        SimpleSymbol simpleSymbol27 = Lit279;
        SimpleSymbol simpleSymbol28 = Lit309;
        SimpleSymbol simpleSymbol29 = Lit280;
        SimpleSymbol simpleSymbol30 = (SimpleSymbol) new SimpleSymbol("makeList").readResolve();
        Lit28 = simpleSymbol30;
        PairWithPosition pairWithPositionMake10 = PairWithPosition.make(simpleSymbol27, Pair.make(simpleSymbol28, Pair.make(Pair.make(simpleSymbol29, Pair.make(simpleSymbol30, LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1765428);
        SimpleSymbol simpleSymbol31 = Lit343;
        IntNum intNumMake = IntNum.make(0);
        Lit18 = intNumMake;
        Lit74 = new SyntaxRules(objArr2, new SyntaxRule[]{new SyntaxRule(syntaxPattern2, "\u0001\u0001\u0001\u0001", "\u0011\u0018\u0004)\u0011\u0018\f\b\u0013)\u0011\u0018\u0014\b\u0003)\u0011\u0018\u001c\b\u000b\u0011\u0018$\u0011\u0018,\u0011\u00184Ñ\u0011\u0018<\u0011\u0018D\u0011\u0018L\u0011\u0018T\b\u0011\u0018\\\b\u0011\u0018d\b\u0011\u0018l\b\u000b\u0011\u0018t\u0011\u0018|\u0011\u0018\u0084ā\u0011\u0018<\u0011\u0018\u008c\u0011\u0018L\u0011\u0018T\b\u0011\u0018\u0094\b\u0011\u0018\u009cI\u0011\u0018d\b\u0011\u0018l\b\u000b\u0018¤\u0011\u0018¬a\u0011\u0018<\t\u000b\u0011\u0018L\t\u0003\u0018´\u0091\u0011\u0018<\u0011\u0018¼\u0011\u0018L\u0011\u0018Ä\b\u0011\u0018l\b\u000b\u0011\u0018Ì\u0011\u0018Ô\u0011\u0018Ü\u0011\u0018ä\u0011\u0018ì\u0011\u0018ô\u0011\u0018ü\u0011\u0018Ą\u0011\u0018Č\u0089\u0011\u0018<\u0011\u0018Ĕ\u0011\u0018Ĝ\b\u0011\u0018Ĥ\t\u001b\u0018Ĭ\u0011\u0018Ĵ\u0011\u0018ļ\b\u0011\u0018<\u0011\u0018ń\u0011\u0018L\u0011\u0018Ō\u0011\u0018Ŕ\u0011\u0018Ŝ\u0011\u0018Ť\u0011\u0018Ŭ\u0011\u0018Ŵ\u0011\u0018ż9\u0011\u0018Ƅ\t\u000b\u0018ƌY\u0011\u0018Ɣ)\u0011\u0018l\b\u000b\u0018Ɯ\u0018Ƥ", new Object[]{Lit286, (SimpleSymbol) new SimpleSymbol("module-extends").readResolve(), (SimpleSymbol) new SimpleSymbol("module-name").readResolve(), (SimpleSymbol) new SimpleSymbol("module-static").readResolve(), PairWithPosition.make((SimpleSymbol) new SimpleSymbol("require").readResolve(), PairWithPosition.make((SimpleSymbol) new SimpleSymbol("<com.google.youngandroid.runtime>").readResolve(), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1253393), "/tmp/runtime5596717543335049868.scm", 1253384), PairWithPosition.make(Lit293, PairWithPosition.make(Lit294, PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1261597), "/tmp/runtime5596717543335049868.scm", 1261584), "/tmp/runtime5596717543335049868.scm", 1261576), PairWithPosition.make(Lit293, PairWithPosition.make(PairWithPosition.make(Lit299, PairWithPosition.make(Lit295, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1269794), "/tmp/runtime5596717543335049868.scm", 1269776), PairWithPosition.make(PairWithPosition.make(Lit327, PairWithPosition.make(Lit294, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make((SimpleSymbol) new SimpleSymbol("android.util.Log").readResolve(), Pair.make(Pair.make(Lit280, Pair.make((SimpleSymbol) new SimpleSymbol("i").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1273886), PairWithPosition.make("YAIL", PairWithPosition.make(Lit295, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1273912), "/tmp/runtime5596717543335049868.scm", 1273905), "/tmp/runtime5596717543335049868.scm", 1273885), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1273885), "/tmp/runtime5596717543335049868.scm", 1273872), "/tmp/runtime5596717543335049868.scm", 1273866), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1273866), "/tmp/runtime5596717543335049868.scm", 1269776), "/tmp/runtime5596717543335049868.scm", 1269768), Lit293, Lit301, Lit298, Lit296, PairWithPosition.make(Lit279, Pair.make(Lit296, Pair.make(Pair.make(Lit280, Pair.make(Lit306, LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1298443), Lit371, Lit291, PairWithPosition.make(simpleSymbol5, PairWithPosition.make(pairWithPositionMake, PairWithPosition.make(pairWithPositionMake2, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(simpleSymbol6, Pair.make(simpleSymbol7, Pair.make(Pair.make(simpleSymbol8, Pair.make(simpleSymbol9, LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1314827), PairWithPosition.make(Lit301, PairWithPosition.make(Lit300, PairWithPosition.make(Lit302, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1314877), "/tmp/runtime5596717543335049868.scm", 1314872), "/tmp/runtime5596717543335049868.scm", 1314855), "/tmp/runtime5596717543335049868.scm", 1314826), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1314826), "/tmp/runtime5596717543335049868.scm", 1310730), "/tmp/runtime5596717543335049868.scm", 1306640), "/tmp/runtime5596717543335049868.scm", 1306632), PairWithPosition.make(simpleSymbol10, PairWithPosition.make(pairWithPositionMake3, PairWithPosition.make(PairWithPosition.make(simpleSymbol11, PairWithPosition.make(pairWithPositionMake4, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(simpleSymbol12, Pair.make(simpleSymbol13, Pair.make(Pair.make(simpleSymbol14, Pair.make(simpleSymbol15, LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1335311), PairWithPosition.make(Lit301, PairWithPosition.make(Lit300, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1335356), "/tmp/runtime5596717543335049868.scm", 1335339), "/tmp/runtime5596717543335049868.scm", 1335310), PairWithPosition.make(Lit304, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1339406), "/tmp/runtime5596717543335049868.scm", 1335310), "/tmp/runtime5596717543335049868.scm", 1327118), "/tmp/runtime5596717543335049868.scm", 1327114), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1327114), "/tmp/runtime5596717543335049868.scm", 1323024), "/tmp/runtime5596717543335049868.scm", 1323016), PairWithPosition.make(Lit293, PairWithPosition.make(PairWithPosition.make(Lit336, PairWithPosition.make(Lit300, PairWithPosition.make(Lit298, PairWithPosition.make(Lit303, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1347638), "/tmp/runtime5596717543335049868.scm", 1347635), "/tmp/runtime5596717543335049868.scm", 1347630), "/tmp/runtime5596717543335049868.scm", 1347600), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(Lit296, Pair.make(Pair.make(Lit280, Pair.make(Lit305, LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1351691), PairWithPosition.make(Lit301, PairWithPosition.make(Lit300, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1351740), "/tmp/runtime5596717543335049868.scm", 1351723), "/tmp/runtime5596717543335049868.scm", 1351690), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1351690), "/tmp/runtime5596717543335049868.scm", 1347600), "/tmp/runtime5596717543335049868.scm", 1347592), Lit308, PairWithPosition.make(Lit279, Pair.make(Lit296, Pair.make(Pair.make(Lit280, Pair.make(Lit306, LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1363979), Lit370, PairWithPosition.make("-global-vars", LList.Empty, "/tmp/runtime5596717543335049868.scm", 1372201), PairWithPosition.make(Lit293, PairWithPosition.make(PairWithPosition.make(Lit359, PairWithPosition.make(Lit300, PairWithPosition.make(Lit298, PairWithPosition.make(Lit303, PairWithPosition.make(Lit302, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1380426), "/tmp/runtime5596717543335049868.scm", 1380407), "/tmp/runtime5596717543335049868.scm", 1380404), "/tmp/runtime5596717543335049868.scm", 1380399), "/tmp/runtime5596717543335049868.scm", 1380368), PairWithPosition.make(PairWithPosition.make(Lit299, PairWithPosition.make(PairWithPosition.make(Lit307, PairWithPosition.make(Boolean.FALSE, PairWithPosition.make("Adding ~A to env ~A with value ~A", PairWithPosition.make(Lit300, PairWithPosition.make(Lit308, PairWithPosition.make(Lit302, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1384551), "/tmp/runtime5596717543335049868.scm", 1384528), "/tmp/runtime5596717543335049868.scm", 1384523), "/tmp/runtime5596717543335049868.scm", 1384487), "/tmp/runtime5596717543335049868.scm", 1384484), "/tmp/runtime5596717543335049868.scm", 1384476), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1384476), "/tmp/runtime5596717543335049868.scm", 1384458), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(Lit296, Pair.make(Pair.make(Lit280, Pair.make(Lit0, LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1388555), PairWithPosition.make(Lit308, PairWithPosition.make(Lit300, PairWithPosition.make(Lit302, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1388611), "/tmp/runtime5596717543335049868.scm", 1388606), "/tmp/runtime5596717543335049868.scm", 1388583), "/tmp/runtime5596717543335049868.scm", 1388554), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1388554), "/tmp/runtime5596717543335049868.scm", 1384458), "/tmp/runtime5596717543335049868.scm", 1380368), "/tmp/runtime5596717543335049868.scm", 1380360), PairWithPosition.make(null, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1404968), (SimpleSymbol) new SimpleSymbol("form-name-symbol").readResolve(), Lit303, PairWithPosition.make(Lit293, PairWithPosition.make(Lit311, PairWithPosition.make(Lit298, PairWithPosition.make(Lit309, PairWithPosition.make(PairWithPosition.make(Lit291, PairWithPosition.make(LList.Empty, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1429560), "/tmp/runtime5596717543335049868.scm", 1429560), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1429559), "/tmp/runtime5596717543335049868.scm", 1429543), "/tmp/runtime5596717543335049868.scm", 1429540), "/tmp/runtime5596717543335049868.scm", 1429520), "/tmp/runtime5596717543335049868.scm", 1429512), PairWithPosition.make(Lit293, PairWithPosition.make(Lit316, PairWithPosition.make(Lit298, PairWithPosition.make(Lit309, PairWithPosition.make(PairWithPosition.make(Lit291, PairWithPosition.make(LList.Empty, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1450042), "/tmp/runtime5596717543335049868.scm", 1450042), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1450041), "/tmp/runtime5596717543335049868.scm", 1450025), "/tmp/runtime5596717543335049868.scm", 1450022), "/tmp/runtime5596717543335049868.scm", 1450000), "/tmp/runtime5596717543335049868.scm", 1449992), PairWithPosition.make(Lit293, PairWithPosition.make(PairWithPosition.make(Lit310, PairWithPosition.make(Lit313, PairWithPosition.make(Lit314, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1466414), "/tmp/runtime5596717543335049868.scm", 1466399), "/tmp/runtime5596717543335049868.scm", 1466384), PairWithPosition.make(PairWithPosition.make(Lit315, PairWithPosition.make(Lit311, PairWithPosition.make(PairWithPosition.make(Lit312, PairWithPosition.make(PairWithPosition.make(Lit312, PairWithPosition.make(Lit313, PairWithPosition.make(Lit314, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1474603), "/tmp/runtime5596717543335049868.scm", 1474588), "/tmp/runtime5596717543335049868.scm", 1474582), PairWithPosition.make(Lit311, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1478678), "/tmp/runtime5596717543335049868.scm", 1474582), "/tmp/runtime5596717543335049868.scm", 1474576), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1474576), "/tmp/runtime5596717543335049868.scm", 1470480), "/tmp/runtime5596717543335049868.scm", 1470474), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1470474), "/tmp/runtime5596717543335049868.scm", 1466384), "/tmp/runtime5596717543335049868.scm", 1466376), PairWithPosition.make(Lit293, PairWithPosition.make(PairWithPosition.make(Lit380, PairWithPosition.make(Lit317, PairWithPosition.make(Lit318, PairWithPosition.make(Lit313, PairWithPosition.make(Lit319, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1495120), "/tmp/runtime5596717543335049868.scm", 1495105), "/tmp/runtime5596717543335049868.scm", 1495090), "/tmp/runtime5596717543335049868.scm", 1495075), "/tmp/runtime5596717543335049868.scm", 1495056), PairWithPosition.make(PairWithPosition.make(Lit315, PairWithPosition.make(Lit316, PairWithPosition.make(PairWithPosition.make(Lit312, PairWithPosition.make(PairWithPosition.make(Lit7, PairWithPosition.make(Lit317, PairWithPosition.make(Lit318, PairWithPosition.make(Lit313, PairWithPosition.make(Lit319, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1503305), "/tmp/runtime5596717543335049868.scm", 1503290), "/tmp/runtime5596717543335049868.scm", 1503275), "/tmp/runtime5596717543335049868.scm", 1503260), "/tmp/runtime5596717543335049868.scm", 1503254), PairWithPosition.make(Lit316, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1507350), "/tmp/runtime5596717543335049868.scm", 1503254), "/tmp/runtime5596717543335049868.scm", 1503248), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1503248), "/tmp/runtime5596717543335049868.scm", 1499152), "/tmp/runtime5596717543335049868.scm", 1499146), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1499146), "/tmp/runtime5596717543335049868.scm", 1495056), "/tmp/runtime5596717543335049868.scm", 1495048), PairWithPosition.make(Lit293, PairWithPosition.make(Lit320, PairWithPosition.make(Lit298, PairWithPosition.make(Lit309, PairWithPosition.make(PairWithPosition.make(Lit291, PairWithPosition.make(LList.Empty, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1519675), "/tmp/runtime5596717543335049868.scm", 1519675), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1519674), "/tmp/runtime5596717543335049868.scm", 1519658), "/tmp/runtime5596717543335049868.scm", 1519655), "/tmp/runtime5596717543335049868.scm", 1519632), "/tmp/runtime5596717543335049868.scm", 1519624), PairWithPosition.make(Lit293, PairWithPosition.make(PairWithPosition.make(Lit292, PairWithPosition.make(Lit321, PairWithPosition.make(Lit322, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1531944), "/tmp/runtime5596717543335049868.scm", 1531940), "/tmp/runtime5596717543335049868.scm", 1531920), PairWithPosition.make(PairWithPosition.make(Lit315, PairWithPosition.make(Lit320, PairWithPosition.make(PairWithPosition.make(Lit312, PairWithPosition.make(PairWithPosition.make(Lit7, PairWithPosition.make(Lit321, PairWithPosition.make(Lit322, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1540128), "/tmp/runtime5596717543335049868.scm", 1540124), "/tmp/runtime5596717543335049868.scm", 1540118), PairWithPosition.make(Lit320, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1544214), "/tmp/runtime5596717543335049868.scm", 1540118), "/tmp/runtime5596717543335049868.scm", 1540112), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1540112), "/tmp/runtime5596717543335049868.scm", 1536016), "/tmp/runtime5596717543335049868.scm", 1536010), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1536010), "/tmp/runtime5596717543335049868.scm", 1531920), "/tmp/runtime5596717543335049868.scm", 1531912), PairWithPosition.make(Lit293, PairWithPosition.make(Lit324, PairWithPosition.make(Lit298, PairWithPosition.make(Lit309, PairWithPosition.make(PairWithPosition.make(Lit291, PairWithPosition.make(LList.Empty, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1564732), "/tmp/runtime5596717543335049868.scm", 1564732), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1564731), "/tmp/runtime5596717543335049868.scm", 1564715), "/tmp/runtime5596717543335049868.scm", 1564712), "/tmp/runtime5596717543335049868.scm", 1564688), "/tmp/runtime5596717543335049868.scm", 1564680), PairWithPosition.make(Lit293, PairWithPosition.make(PairWithPosition.make(Lit323, PairWithPosition.make(Lit325, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1572911), "/tmp/runtime5596717543335049868.scm", 1572880), PairWithPosition.make(PairWithPosition.make(Lit315, PairWithPosition.make(Lit324, PairWithPosition.make(PairWithPosition.make(Lit312, PairWithPosition.make(Lit325, PairWithPosition.make(Lit324, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1585174), "/tmp/runtime5596717543335049868.scm", 1581078), "/tmp/runtime5596717543335049868.scm", 1581072), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1581072), "/tmp/runtime5596717543335049868.scm", 1576976), "/tmp/runtime5596717543335049868.scm", 1576970), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1576970), "/tmp/runtime5596717543335049868.scm", 1572880), "/tmp/runtime5596717543335049868.scm", 1572872), PairWithPosition.make(Lit293, PairWithPosition.make(PairWithPosition.make(Lit328, PairWithPosition.make(Lit326, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1593372), "/tmp/runtime5596717543335049868.scm", 1593360), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make((SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.util.RetValManager").readResolve(), Pair.make(Pair.make(Lit280, Pair.make((SimpleSymbol) new SimpleSymbol("sendError").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1597451), PairWithPosition.make(Lit326, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1597522), "/tmp/runtime5596717543335049868.scm", 1597450), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1597450), "/tmp/runtime5596717543335049868.scm", 1593360), "/tmp/runtime5596717543335049868.scm", 1593352), PairWithPosition.make(Lit345, PairWithPosition.make(Lit329, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1605667), "/tmp/runtime5596717543335049868.scm", 1605648), PairWithPosition.make(Lit351, PairWithPosition.make(Lit332, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("<com.google.appinventor.components.runtime.errors.YailRuntimeError>").readResolve(), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1609769), "/tmp/runtime5596717543335049868.scm", 1609752), "/tmp/runtime5596717543335049868.scm", 1609738), Lit281, PairWithPosition.make(PairWithPosition.make(Lit327, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(PairWithPosition.make(Lit330, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1630229), Pair.make(Pair.make(Lit280, Pair.make((SimpleSymbol) new SimpleSymbol("toastAllowed").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1630229), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1630228), PairWithPosition.make(PairWithPosition.make(Lit286, PairWithPosition.make(PairWithPosition.make(Lit328, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(Lit329, Pair.make(Pair.make(Lit280, Pair.make(Lit331, LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1634344), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1634343), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1634343), "/tmp/runtime5596717543335049868.scm", 1634331), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make((SimpleSymbol) new SimpleSymbol("android.widget.Toast").readResolve(), Pair.make(Pair.make(Lit280, Pair.make((SimpleSymbol) new SimpleSymbol("makeText").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1638429), PairWithPosition.make(PairWithPosition.make(Lit330, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1638459), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(Lit329, Pair.make(Pair.make(Lit280, Pair.make(Lit331, LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1638467), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1638466), PairWithPosition.make(IntNum.make(5), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1638482), "/tmp/runtime5596717543335049868.scm", 1638466), "/tmp/runtime5596717543335049868.scm", 1638459), "/tmp/runtime5596717543335049868.scm", 1638428), Pair.make(Pair.make(Lit280, Pair.make((SimpleSymbol) new SimpleSymbol("show").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1638428), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1638427), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1638427), "/tmp/runtime5596717543335049868.scm", 1634331), "/tmp/runtime5596717543335049868.scm", 1634324), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1634324), "/tmp/runtime5596717543335049868.scm", 1630228), "/tmp/runtime5596717543335049868.scm", 1630222), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make((SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.util.RuntimeErrorAlert").readResolve(), Pair.make(Pair.make(Lit280, Pair.make((SimpleSymbol) new SimpleSymbol("alert").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1646607), PairWithPosition.make(PairWithPosition.make(Lit330, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1650703), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(Lit329, Pair.make(Pair.make(Lit280, Pair.make(Lit331, LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1654800), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1654799), PairWithPosition.make(PairWithPosition.make(Lit281, PairWithPosition.make(PairWithPosition.make(Lit379, PairWithPosition.make(Lit329, PairWithPosition.make(Lit332, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1658913), "/tmp/runtime5596717543335049868.scm", 1658910), "/tmp/runtime5596717543335049868.scm", 1658899), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(PairWithPosition.make(Lit333, PairWithPosition.make(Lit332, PairWithPosition.make(Lit329, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1658953), "/tmp/runtime5596717543335049868.scm", 1658936), "/tmp/runtime5596717543335049868.scm", 1658932), Pair.make(Pair.make(Lit280, Pair.make((SimpleSymbol) new SimpleSymbol("getErrorType").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1658932), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1658931), PairWithPosition.make("Runtime Error", LList.Empty, "/tmp/runtime5596717543335049868.scm", 1658971), "/tmp/runtime5596717543335049868.scm", 1658931), "/tmp/runtime5596717543335049868.scm", 1658899), "/tmp/runtime5596717543335049868.scm", 1658895), PairWithPosition.make("End Application", LList.Empty, "/tmp/runtime5596717543335049868.scm", 1662991), "/tmp/runtime5596717543335049868.scm", 1658895), "/tmp/runtime5596717543335049868.scm", 1654799), "/tmp/runtime5596717543335049868.scm", 1650703), "/tmp/runtime5596717543335049868.scm", 1646606), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1646606), "/tmp/runtime5596717543335049868.scm", 1630222), PairWithPosition.make(simpleSymbol16, PairWithPosition.make(pairWithPositionMake5, PairWithPosition.make(simpleSymbol17, PairWithPosition.make(simpleSymbol18, PairWithPosition.make(PairWithPosition.make(simpleSymbol19, PairWithPosition.make(pairWithPositionMake6, PairWithPosition.make(PairWithPosition.make(simpleSymbol20, PairWithPosition.make(pairWithPositionMake7, PairWithPosition.make(PairWithPosition.make(simpleSymbol21, PairWithPosition.make(pairWithPositionMake8, PairWithPosition.make(PairWithPosition.make(simpleSymbol22, PairWithPosition.make(pairWithPositionMake9, PairWithPosition.make(PairWithPosition.make(simpleSymbol23, PairWithPosition.make(PairWithPosition.make(simpleSymbol24, PairWithPosition.make(PairWithPosition.make(simpleSymbol25, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(PairWithPosition.make(pairWithPositionMake10, PairWithPosition.make(simpleSymbol31, PairWithPosition.make(intNumMake, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1765458), "/tmp/runtime5596717543335049868.scm", 1765453), "/tmp/runtime5596717543335049868.scm", 1765427), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1765427), "/tmp/runtime5596717543335049868.scm", 1765419), "/tmp/runtime5596717543335049868.scm", 1765412), PairWithPosition.make(Boolean.TRUE, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1769508), "/tmp/runtime5596717543335049868.scm", 1765412), "/tmp/runtime5596717543335049868.scm", 1761314), PairWithPosition.make(PairWithPosition.make(Lit344, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("java.lang.Throwable").readResolve(), PairWithPosition.make(PairWithPosition.make(Lit286, PairWithPosition.make(PairWithPosition.make(Lit299, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(Lit344, Pair.make(Pair.make(Lit280, Pair.make(Lit331, LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1781816), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1781815), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1781815), "/tmp/runtime5596717543335049868.scm", 1781797), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(Lit344, Pair.make(Pair.make(Lit280, Pair.make((SimpleSymbol) new SimpleSymbol("printStackTrace").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1789990), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1789989), PairWithPosition.make(PairWithPosition.make(Lit345, PairWithPosition.make(Lit344, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1794104), "/tmp/runtime5596717543335049868.scm", 1794085), PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1798181), "/tmp/runtime5596717543335049868.scm", 1794085), "/tmp/runtime5596717543335049868.scm", 1789989), "/tmp/runtime5596717543335049868.scm", 1781797), "/tmp/runtime5596717543335049868.scm", 1777699), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1777699), "/tmp/runtime5596717543335049868.scm", 1773613), "/tmp/runtime5596717543335049868.scm", 1773602), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1773602), "/tmp/runtime5596717543335049868.scm", 1761314), "/tmp/runtime5596717543335049868.scm", 1757217), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1757217), "/tmp/runtime5596717543335049868.scm", 1728542), "/tmp/runtime5596717543335049868.scm", 1728537), PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1802265), "/tmp/runtime5596717543335049868.scm", 1728537), "/tmp/runtime5596717543335049868.scm", 1724442), "/tmp/runtime5596717543335049868.scm", 1724438), PairWithPosition.make(PairWithPosition.make(Lit286, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(Lit346, Pair.make(Pair.make(Lit280, Pair.make((SimpleSymbol) new SimpleSymbol("unregisterEventForDelegation").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1814553), PairWithPosition.make(PairWithPosition.make(Lit333, PairWithPosition.make(Lit347, PairWithPosition.make(PairWithPosition.make(Lit330, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1818720), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1818720), "/tmp/runtime5596717543335049868.scm", 1818654), "/tmp/runtime5596717543335049868.scm", 1818650), PairWithPosition.make(Lit335, PairWithPosition.make(Lit341, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1822770), "/tmp/runtime5596717543335049868.scm", 1822746), "/tmp/runtime5596717543335049868.scm", 1818650), "/tmp/runtime5596717543335049868.scm", 1814552), PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1826840), "/tmp/runtime5596717543335049868.scm", 1814552), "/tmp/runtime5596717543335049868.scm", 1810454), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1810454), "/tmp/runtime5596717543335049868.scm", 1724438), "/tmp/runtime5596717543335049868.scm", 1720342), "/tmp/runtime5596717543335049868.scm", 1720338), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1720338), "/tmp/runtime5596717543335049868.scm", 1716241), "/tmp/runtime5596717543335049868.scm", 1716236), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1716236), "/tmp/runtime5596717543335049868.scm", 1691710), "/tmp/runtime5596717543335049868.scm", 1691707), "/tmp/runtime5596717543335049868.scm", 1679376), "/tmp/runtime5596717543335049868.scm", 1679368), PairWithPosition.make(Lit293, PairWithPosition.make(PairWithPosition.make(Lit348, PairWithPosition.make(Lit350, PairWithPosition.make(Lit341, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1835054), "/tmp/runtime5596717543335049868.scm", 1835040), "/tmp/runtime5596717543335049868.scm", 1835024), PairWithPosition.make(PairWithPosition.make(Lit339, PairWithPosition.make(PairWithPosition.make(Lit349, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(Lit346, Pair.make(Pair.make(Lit280, Pair.make((SimpleSymbol) new SimpleSymbol("makeFullEventName").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1847309), PairWithPosition.make(Lit350, PairWithPosition.make(Lit341, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1851419), "/tmp/runtime5596717543335049868.scm", 1851405), "/tmp/runtime5596717543335049868.scm", 1847308), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1847308), "/tmp/runtime5596717543335049868.scm", 1843211), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1843211), "/tmp/runtime5596717543335049868.scm", 1839114), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1839114), "/tmp/runtime5596717543335049868.scm", 1835024), "/tmp/runtime5596717543335049868.scm", 1835016), PairWithPosition.make((SimpleSymbol) new SimpleSymbol("$define").readResolve(), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1867792), (SimpleSymbol) new SimpleSymbol("void").readResolve(), PairWithPosition.make(Lit293, PairWithPosition.make(PairWithPosition.make(Lit374, PairWithPosition.make(Lit355, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1880099), "/tmp/runtime5596717543335049868.scm", 1880082), PairWithPosition.make(PairWithPosition.make(Lit351, PairWithPosition.make(Lit352, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("<com.google.appinventor.components.runtime.EventDispatcher>").readResolve(), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1888270), "/tmp/runtime5596717543335049868.scm", 1884186), "/tmp/runtime5596717543335049868.scm", 1884172), PairWithPosition.make(PairWithPosition.make(Lit356, PairWithPosition.make(PairWithPosition.make(Lit284, PairWithPosition.make(PairWithPosition.make(Lit354, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1892382), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(Lit352, Pair.make(Pair.make(Lit280, Pair.make(Lit353, LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 1900569), PairWithPosition.make(PairWithPosition.make(Lit333, PairWithPosition.make(Lit347, PairWithPosition.make(PairWithPosition.make(Lit330, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1904735), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1904735), "/tmp/runtime5596717543335049868.scm", 1904669), "/tmp/runtime5596717543335049868.scm", 1904665), PairWithPosition.make(PairWithPosition.make(Lit357, PairWithPosition.make(Lit354, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1908766), "/tmp/runtime5596717543335049868.scm", 1908761), PairWithPosition.make(PairWithPosition.make((SimpleSymbol) new SimpleSymbol("cdr").readResolve(), PairWithPosition.make(Lit354, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1912862), "/tmp/runtime5596717543335049868.scm", 1912857), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1912857), "/tmp/runtime5596717543335049868.scm", 1908761), "/tmp/runtime5596717543335049868.scm", 1904665), "/tmp/runtime5596717543335049868.scm", 1900568), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1900568), "/tmp/runtime5596717543335049868.scm", 1892382), "/tmp/runtime5596717543335049868.scm", 1892374), PairWithPosition.make(Lit355, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1916950), "/tmp/runtime5596717543335049868.scm", 1892374), "/tmp/runtime5596717543335049868.scm", 1892364), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1892364), "/tmp/runtime5596717543335049868.scm", 1884172), "/tmp/runtime5596717543335049868.scm", 1880082), "/tmp/runtime5596717543335049868.scm", 1880074), PairWithPosition.make(Lit293, PairWithPosition.make(PairWithPosition.make(Lit376, PairWithPosition.make(Lit360, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1929257), "/tmp/runtime5596717543335049868.scm", 1929234), PairWithPosition.make(PairWithPosition.make(Lit356, PairWithPosition.make(PairWithPosition.make(Lit284, PairWithPosition.make(PairWithPosition.make(Lit358, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1937438), PairWithPosition.make(PairWithPosition.make(Lit285, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit321, PairWithPosition.make(PairWithPosition.make(Lit357, PairWithPosition.make(Lit358, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1941544), "/tmp/runtime5596717543335049868.scm", 1941539), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1941539), "/tmp/runtime5596717543335049868.scm", 1941534), PairWithPosition.make(PairWithPosition.make(Lit322, PairWithPosition.make(PairWithPosition.make(Lit362, PairWithPosition.make(Lit358, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1945647), "/tmp/runtime5596717543335049868.scm", 1945641), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1945641), "/tmp/runtime5596717543335049868.scm", 1945630), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1945630), "/tmp/runtime5596717543335049868.scm", 1941533), PairWithPosition.make(PairWithPosition.make(Lit359, PairWithPosition.make(Lit321, PairWithPosition.make(PairWithPosition.make(Lit322, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1949757), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1949757), "/tmp/runtime5596717543335049868.scm", 1949753), "/tmp/runtime5596717543335049868.scm", 1949722), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1949722), "/tmp/runtime5596717543335049868.scm", 1941533), "/tmp/runtime5596717543335049868.scm", 1941528), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1941528), "/tmp/runtime5596717543335049868.scm", 1937438), "/tmp/runtime5596717543335049868.scm", 1937430), PairWithPosition.make(Lit360, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1953814), "/tmp/runtime5596717543335049868.scm", 1937430), "/tmp/runtime5596717543335049868.scm", 1937420), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1937420), "/tmp/runtime5596717543335049868.scm", 1929234), "/tmp/runtime5596717543335049868.scm", 1929226), PairWithPosition.make(Lit293, PairWithPosition.make(PairWithPosition.make(Lit378, PairWithPosition.make(Lit365, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1966115), "/tmp/runtime5596717543335049868.scm", 1966098), PairWithPosition.make(PairWithPosition.make(Lit356, PairWithPosition.make(PairWithPosition.make(Lit284, PairWithPosition.make(PairWithPosition.make(Lit361, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1970206), PairWithPosition.make(PairWithPosition.make(Lit285, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit313, PairWithPosition.make(PairWithPosition.make(Lit366, PairWithPosition.make(Lit361, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1974325), "/tmp/runtime5596717543335049868.scm", 1974318), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1974318), "/tmp/runtime5596717543335049868.scm", 1974302), PairWithPosition.make(PairWithPosition.make(Lit319, PairWithPosition.make(PairWithPosition.make(Lit367, PairWithPosition.make(Lit361, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1978418), "/tmp/runtime5596717543335049868.scm", 1978410), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1978410), "/tmp/runtime5596717543335049868.scm", 1978398), PairWithPosition.make(PairWithPosition.make(Lit318, PairWithPosition.make(PairWithPosition.make(Lit362, PairWithPosition.make(Lit361, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1982516), "/tmp/runtime5596717543335049868.scm", 1982510), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1982510), "/tmp/runtime5596717543335049868.scm", 1982494), PairWithPosition.make(PairWithPosition.make(Lit363, PairWithPosition.make(PairWithPosition.make(Lit339, PairWithPosition.make(PairWithPosition.make(Lit357, PairWithPosition.make(Lit361, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1986644), "/tmp/runtime5596717543335049868.scm", 1986639), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1986639), "/tmp/runtime5596717543335049868.scm", 1986611), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1986611), "/tmp/runtime5596717543335049868.scm", 1986590), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1986590), "/tmp/runtime5596717543335049868.scm", 1982494), "/tmp/runtime5596717543335049868.scm", 1978398), "/tmp/runtime5596717543335049868.scm", 1974301), PairWithPosition.make(PairWithPosition.make(Lit285, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit364, PairWithPosition.make(PairWithPosition.make(Lit306, PairWithPosition.make(Lit318, PairWithPosition.make(Lit363, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2003015), "/tmp/runtime5596717543335049868.scm", 2003000), "/tmp/runtime5596717543335049868.scm", 2002994), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2002994), "/tmp/runtime5596717543335049868.scm", 2002976), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2002975), PairWithPosition.make(PairWithPosition.make(Lit315, PairWithPosition.make(PairWithPosition.make(Lit368, PairWithPosition.make(PairWithPosition.make(Lit330, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2011177), PairWithPosition.make(Lit313, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2011184), "/tmp/runtime5596717543335049868.scm", 2011177), "/tmp/runtime5596717543335049868.scm", 2011170), PairWithPosition.make(Lit364, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2011200), "/tmp/runtime5596717543335049868.scm", 2011170), "/tmp/runtime5596717543335049868.scm", 2011164), PairWithPosition.make(PairWithPosition.make(Lit297, PairWithPosition.make(Lit313, PairWithPosition.make(Lit364, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2023492), "/tmp/runtime5596717543335049868.scm", 2023477), "/tmp/runtime5596717543335049868.scm", 2023452), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2023452), "/tmp/runtime5596717543335049868.scm", 2011164), "/tmp/runtime5596717543335049868.scm", 2002975), "/tmp/runtime5596717543335049868.scm", 2002970), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2002970), "/tmp/runtime5596717543335049868.scm", 1974301), "/tmp/runtime5596717543335049868.scm", 1974296), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1974296), "/tmp/runtime5596717543335049868.scm", 1970206), "/tmp/runtime5596717543335049868.scm", 1970198), PairWithPosition.make(Lit365, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2027542), "/tmp/runtime5596717543335049868.scm", 1970198), "/tmp/runtime5596717543335049868.scm", 1970188), PairWithPosition.make(PairWithPosition.make(Lit356, PairWithPosition.make(PairWithPosition.make(Lit284, PairWithPosition.make(PairWithPosition.make(Lit361, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2064414), PairWithPosition.make(PairWithPosition.make(Lit285, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit313, PairWithPosition.make(PairWithPosition.make(Lit366, PairWithPosition.make(Lit361, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2068533), "/tmp/runtime5596717543335049868.scm", 2068526), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2068526), "/tmp/runtime5596717543335049868.scm", 2068510), PairWithPosition.make(PairWithPosition.make(Lit319, PairWithPosition.make(PairWithPosition.make(Lit367, PairWithPosition.make(Lit361, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2072626), "/tmp/runtime5596717543335049868.scm", 2072618), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2072618), "/tmp/runtime5596717543335049868.scm", 2072606), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2072606), "/tmp/runtime5596717543335049868.scm", 2068509), PairWithPosition.make(PairWithPosition.make(Lit327, PairWithPosition.make(Lit319, PairWithPosition.make(PairWithPosition.make(Lit319, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2080811), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2080811), "/tmp/runtime5596717543335049868.scm", 2080800), "/tmp/runtime5596717543335049868.scm", 2080794), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2080794), "/tmp/runtime5596717543335049868.scm", 2068509), "/tmp/runtime5596717543335049868.scm", 2068504), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2068504), "/tmp/runtime5596717543335049868.scm", 2064414), "/tmp/runtime5596717543335049868.scm", 2064406), PairWithPosition.make(Lit365, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2084886), "/tmp/runtime5596717543335049868.scm", 2064406), "/tmp/runtime5596717543335049868.scm", 2064396), PairWithPosition.make(PairWithPosition.make(Lit356, PairWithPosition.make(PairWithPosition.make(Lit284, PairWithPosition.make(PairWithPosition.make(Lit361, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2093086), PairWithPosition.make(PairWithPosition.make(Lit285, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit313, PairWithPosition.make(PairWithPosition.make(Lit366, PairWithPosition.make(Lit361, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2097205), "/tmp/runtime5596717543335049868.scm", 2097198), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2097198), "/tmp/runtime5596717543335049868.scm", 2097182), PairWithPosition.make(PairWithPosition.make(Lit319, PairWithPosition.make(PairWithPosition.make(Lit367, PairWithPosition.make(Lit361, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2101298), "/tmp/runtime5596717543335049868.scm", 2101290), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2101290), "/tmp/runtime5596717543335049868.scm", 2101278), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2101278), "/tmp/runtime5596717543335049868.scm", 2097181), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(PairWithPosition.make(Lit330, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2109467), Pair.make(Pair.make(Lit280, Pair.make((SimpleSymbol) new SimpleSymbol("callInitialize").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 2109467), PairWithPosition.make(PairWithPosition.make(Lit368, PairWithPosition.make(PairWithPosition.make(Lit330, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2109496), PairWithPosition.make(Lit313, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2109503), "/tmp/runtime5596717543335049868.scm", 2109496), "/tmp/runtime5596717543335049868.scm", 2109489), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2109489), "/tmp/runtime5596717543335049868.scm", 2109466), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2109466), "/tmp/runtime5596717543335049868.scm", 2097181), "/tmp/runtime5596717543335049868.scm", 2097176), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2097176), "/tmp/runtime5596717543335049868.scm", 2093086), "/tmp/runtime5596717543335049868.scm", 2093078), PairWithPosition.make(Lit365, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2113558), "/tmp/runtime5596717543335049868.scm", 2093078), "/tmp/runtime5596717543335049868.scm", 2093068), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2093068), "/tmp/runtime5596717543335049868.scm", 2064396), "/tmp/runtime5596717543335049868.scm", 1970188), "/tmp/runtime5596717543335049868.scm", 1966098), "/tmp/runtime5596717543335049868.scm", 1966090), PairWithPosition.make(Lit293, PairWithPosition.make(PairWithPosition.make(Lit75, Lit372, "/tmp/runtime5596717543335049868.scm", 2125842), PairWithPosition.make(PairWithPosition.make(Lit349, PairWithPosition.make(PairWithPosition.make(Lit369, PairWithPosition.make(Lit370, PairWithPosition.make(PairWithPosition.make((SimpleSymbol) new SimpleSymbol("map").readResolve(), PairWithPosition.make(Lit371, PairWithPosition.make(Lit372, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2138152), "/tmp/runtime5596717543335049868.scm", 2138137), "/tmp/runtime5596717543335049868.scm", 2138132), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2138132), "/tmp/runtime5596717543335049868.scm", 2134036), "/tmp/runtime5596717543335049868.scm", 2134029), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2134029), "/tmp/runtime5596717543335049868.scm", 2129932), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2129932), "/tmp/runtime5596717543335049868.scm", 2125842), "/tmp/runtime5596717543335049868.scm", 2125834), PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make((SimpleSymbol) new SimpleSymbol("gnu.expr.Language").readResolve(), Pair.make(Pair.make(Lit280, Pair.make((SimpleSymbol) new SimpleSymbol("setDefaults").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 2158603), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make((SimpleSymbol) new SimpleSymbol("kawa.standard.Scheme").readResolve(), Pair.make(Pair.make(Lit280, Pair.make((SimpleSymbol) new SimpleSymbol("getInstance").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 2158634), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2158633), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2158633), "/tmp/runtime5596717543335049868.scm", 2158602), PairWithPosition.make(Lit373, PairWithPosition.make(PairWithPosition.make((SimpleSymbol) new SimpleSymbol("invoke").readResolve(), PairWithPosition.make(PairWithPosition.make(Lit330, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2195475), PairWithPosition.make(PairWithPosition.make(Lit291, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("run").readResolve(), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2195483), "/tmp/runtime5596717543335049868.scm", 2195483), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2195482), "/tmp/runtime5596717543335049868.scm", 2195475), "/tmp/runtime5596717543335049868.scm", 2195467), PairWithPosition.make(PairWithPosition.make(Lit344, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("java.lang.Exception").readResolve(), PairWithPosition.make(PairWithPosition.make(Lit299, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit279, Pair.make(Lit344, Pair.make(Pair.make(Lit280, Pair.make(Lit331, LList.Empty)), LList.Empty)), "/tmp/runtime5596717543335049868.scm", 2203679), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2203678), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2203678), "/tmp/runtime5596717543335049868.scm", 2203660), PairWithPosition.make(PairWithPosition.make(Lit345, PairWithPosition.make(Lit344, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2207775), "/tmp/runtime5596717543335049868.scm", 2207756), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2207756), "/tmp/runtime5596717543335049868.scm", 2203660), "/tmp/runtime5596717543335049868.scm", 2199574), "/tmp/runtime5596717543335049868.scm", 2199563), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2199563), "/tmp/runtime5596717543335049868.scm", 2195467), "/tmp/runtime5596717543335049868.scm", 2191370), Lit315, PairWithPosition.make(PairWithPosition.make(Lit330, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2211866), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2211866), Lit297, PairWithPosition.make(PairWithPosition.make(Lit330, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2220078), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2220078), PairWithPosition.make(PairWithPosition.make(Lit374, PairWithPosition.make(Lit311, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2228251), "/tmp/runtime5596717543335049868.scm", 2228234), PairWithPosition.make(PairWithPosition.make(Lit373, PairWithPosition.make(PairWithPosition.make(Lit286, PairWithPosition.make(PairWithPosition.make(Lit292, PairWithPosition.make(PairWithPosition.make(Lit291, PairWithPosition.make(Lit375, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2261026), "/tmp/runtime5596717543335049868.scm", 2261026), PairWithPosition.make(PairWithPosition.make(Lit284, PairWithPosition.make(LList.Empty, PairWithPosition.make(null, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2261054), "/tmp/runtime5596717543335049868.scm", 2261051), "/tmp/runtime5596717543335049868.scm", 2261043), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2261043), "/tmp/runtime5596717543335049868.scm", 2261025), "/tmp/runtime5596717543335049868.scm", 2261005), PairWithPosition.make(PairWithPosition.make(Lit376, PairWithPosition.make(PairWithPosition.make(Lit377, PairWithPosition.make(Lit320, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2285613), "/tmp/runtime5596717543335049868.scm", 2285604), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2285604), "/tmp/runtime5596717543335049868.scm", 2285581), PairWithPosition.make(PairWithPosition.make(Lit356, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("force").readResolve(), PairWithPosition.make(PairWithPosition.make(Lit377, PairWithPosition.make(Lit324, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2289702), "/tmp/runtime5596717543335049868.scm", 2289693), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2289693), "/tmp/runtime5596717543335049868.scm", 2289687), "/tmp/runtime5596717543335049868.scm", 2289677), PairWithPosition.make(PairWithPosition.make(Lit378, PairWithPosition.make(PairWithPosition.make(Lit377, PairWithPosition.make(Lit316, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2293799), "/tmp/runtime5596717543335049868.scm", 2293790), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2293790), "/tmp/runtime5596717543335049868.scm", 2293773), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2293773), "/tmp/runtime5596717543335049868.scm", 2289677), "/tmp/runtime5596717543335049868.scm", 2285581), "/tmp/runtime5596717543335049868.scm", 2261005), "/tmp/runtime5596717543335049868.scm", 2240523), PairWithPosition.make(PairWithPosition.make(Lit344, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.errors.YailRuntimeError").readResolve(), PairWithPosition.make(PairWithPosition.make(Lit345, PairWithPosition.make(Lit344, LList.Empty, "/tmp/runtime5596717543335049868.scm", 2306089), "/tmp/runtime5596717543335049868.scm", 2306070), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2306070), "/tmp/runtime5596717543335049868.scm", 2297878), "/tmp/runtime5596717543335049868.scm", 2297867), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2297867), "/tmp/runtime5596717543335049868.scm", 2240523), "/tmp/runtime5596717543335049868.scm", 2236426), LList.Empty, "/tmp/runtime5596717543335049868.scm", 2236426), "/tmp/runtime5596717543335049868.scm", 2228234)}, 0)}, 4);
        Lit73 = (SimpleSymbol) new SimpleSymbol("define-form-internal").readResolve();
        Lit72 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\b", new Object[0], 2), "\u0001\u0001", "\u0011\u0018\u0004\t\u0003\t\u000b\u0018\f", new Object[]{Lit73, PairWithPosition.make(PairWithPosition.make(Lit291, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.ReplForm").readResolve(), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1216562), "/tmp/runtime5596717543335049868.scm", 1216562), PairWithPosition.make(Boolean.TRUE, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1216613), "/tmp/runtime5596717543335049868.scm", 1216561)}, 0)}, 2);
        Lit71 = (SimpleSymbol) new SimpleSymbol("define-repl-form").readResolve();
        Object[] objArr3 = {Lit278};
        SyntaxPattern syntaxPattern3 = new SyntaxPattern("\f\u0018\f\u0007\f\u000f\b", new Object[0], 2);
        SimpleSymbol simpleSymbol32 = Lit291;
        SimpleSymbol simpleSymbol33 = (SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.Form").readResolve();
        Lit12 = simpleSymbol33;
        Lit70 = new SyntaxRules(objArr3, new SyntaxRule[]{new SyntaxRule(syntaxPattern3, "\u0001\u0001", "\u0011\u0018\u0004\t\u0003\t\u000b\u0018\f", new Object[]{Lit73, PairWithPosition.make(PairWithPosition.make(simpleSymbol32, PairWithPosition.make(simpleSymbol33, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1196082), "/tmp/runtime5596717543335049868.scm", 1196082), PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5596717543335049868.scm", 1196129), "/tmp/runtime5596717543335049868.scm", 1196081)}, 0)}, 2);
        Lit69 = (SimpleSymbol) new SimpleSymbol("define-form").readResolve();
        Lit68 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\r\u0007\u0000\b\b", new Object[0], 1), "\u0003", "\u0011\u0018\u0004\b\u0005\u0011\u0018\f\t\u0010\b\u0003", new Object[]{Lit176, Lit284}, 1)}, 1);
        Lit67 = (SimpleSymbol) new SimpleSymbol("or-delayed").readResolve();
        Lit66 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\r\u0007\u0000\b\b", new Object[0], 1), "\u0003", "\u0011\u0018\u0004\b\u0005\u0011\u0018\f\t\u0010\b\u0003", new Object[]{Lit175, Lit284}, 1)}, 1);
        Lit65 = (SimpleSymbol) new SimpleSymbol("and-delayed").readResolve();
        Lit64 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\b", new Object[0], 2), "\u0001\u0001", "\u0011\u0018\u0004\t\u0003\b\u000b", new Object[]{Lit315}, 0)}, 2);
        Lit63 = (SimpleSymbol) new SimpleSymbol("set-lexical!").readResolve();
        Lit62 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\b", new Object[0], 1), "\u0001", "\u0011\u0018\u00049\u0011\u0018\f\t\u0003\u0018\u0014Á\u0011\u0018\u001c\u0091\u0011\u0018$\u0011\u0018,I\u0011\u00184\b\u0011\u0018<\b\u0003\u0018D\u0018L\b\u0003", new Object[]{Lit281, Lit379, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("<java.lang.Package>").readResolve(), LList.Empty, "/tmp/runtime5596717543335049868.scm", 1048606), Lit141, Lit370, "The variable ", Lit160, Lit280, PairWithPosition.make(" is not bound in the current context", LList.Empty, "/tmp/runtime5596717543335049868.scm", 1060890), PairWithPosition.make("Unbound Variable", LList.Empty, "/tmp/runtime5596717543335049868.scm", 1064971)}, 0)}, 1);
        Lit61 = (SimpleSymbol) new SimpleSymbol("lexical-value").readResolve();
        Lit60 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\b", new Object[0], 2), "\u0001\u0001", "\u0011\u0018\u0004)\u0011\u0018\f\b\u0003\b\u000b", new Object[]{Lit100, Lit291}, 0)}, 2);
        Lit59 = (SimpleSymbol) new SimpleSymbol("set-var!").readResolve();
        Lit58 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\b", new Object[0], 1), "\u0001", "\u0011\u0018\u0004)\u0011\u0018\f\b\u0003\u0018\u0014", new Object[]{Lit101, Lit291, PairWithPosition.make(Lit375, LList.Empty, "/tmp/runtime5596717543335049868.scm", 983103)}, 0)}, 1);
        Lit57 = (SimpleSymbol) new SimpleSymbol("get-var").readResolve();
        Lit56 = (SimpleSymbol) new SimpleSymbol("set-and-coerce-property-and-check!").readResolve();
        Lit55 = (SimpleSymbol) new SimpleSymbol("get-property-and-check").readResolve();
        Lit54 = (SimpleSymbol) new SimpleSymbol("coerce-to-component-and-verify").readResolve();
        Lit53 = (SimpleSymbol) new SimpleSymbol("get-property").readResolve();
        Lit52 = (SimpleSymbol) new SimpleSymbol("set-and-coerce-property!").readResolve();
        Lit51 = (SimpleSymbol) new SimpleSymbol("lookup-component").readResolve();
        Lit50 = new SyntaxRules(new Object[]{Lit278}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\b", new Object[0], 1), "\u0001", "\u0011\u0018\u0004\b\u0011\u0018\f\b\u0003", new Object[]{Lit97, Lit291}, 0)}, 1);
        Lit49 = (SimpleSymbol) new SimpleSymbol("get-component").readResolve();
        Lit48 = (SimpleSymbol) new SimpleSymbol("clear-init-thunks").readResolve();
        Lit47 = (SimpleSymbol) new SimpleSymbol("get-init-thunk").readResolve();
        Lit46 = (SimpleSymbol) new SimpleSymbol("add-init-thunk").readResolve();
        Lit45 = (SimpleSymbol) new SimpleSymbol("call-Initialize-of-components").readResolve();
        Lit44 = (SimpleSymbol) new SimpleSymbol("add-component-within-repl").readResolve();
        Object[] objArr4 = {Lit278};
        SyntaxPattern syntaxPattern4 = new SyntaxPattern("\f\u0018\f\u0007\f\u000f\f\u0017\b", new Object[0], 3);
        SimpleSymbol simpleSymbol34 = (SimpleSymbol) new SimpleSymbol("gen-simple-component-type").readResolve();
        Lit39 = simpleSymbol34;
        Lit43 = new SyntaxRules(objArr4, new SyntaxRule[]{new SyntaxRule(syntaxPattern4, "\u0001\u0001\u0001", "\u0011\u0018\u0004\u0081\u0011\u0018\f\t\u0013\u0011\u0018\u0014)\u0011\u0018\u001c\b\u000b\u0018$\b\u0011\u0018,\u0011\u00184¹\u0011\u0018<)\u0011\u0018D\b\u0003)\u0011\u0018\u001c\b\u000b)\u0011\u0018D\b\u0013\u0018L\b\u0011\u0018T)\u0011\u0018D\b\u0003)\u0011\u0018\u001c\b\u000b)\u0011\u0018D\b\u0013\u0018\\", new Object[]{Lit286, Lit293, Lit298, simpleSymbol34, PairWithPosition.make(null, LList.Empty, "/tmp/runtime5596717543335049868.scm", 241741), Lit281, Lit290, Lit44, Lit291, PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5596717543335049868.scm", 262183), Lit380, PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5596717543335049868.scm", 278559)}, 0), new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\f\u0017\r\u001f\u0018\b\b", new Object[0], 4), "\u0001\u0001\u0001\u0003", "\u0011\u0018\u0004\u0081\u0011\u0018\f\t\u0013\u0011\u0018\u0014)\u0011\u0018\u001c\b\u000b\u0018$\b\u0011\u0018,\u0011\u00184ñ\u0011\u0018<)\u0011\u0018D\b\u0003)\u0011\u0018\u001c\b\u000b)\u0011\u0018D\b\u0013\b\u0011\u0018L\t\u0010\b\u001d\u001b\b\u0011\u0018T)\u0011\u0018D\b\u0003)\u0011\u0018\u001c\b\u000b)\u0011\u0018D\b\u0013\b\u0011\u0018L\t\u0010\b\u001d\u001b", new Object[]{Lit286, Lit293, Lit298, Lit39, PairWithPosition.make(null, LList.Empty, "/tmp/runtime5596717543335049868.scm", 290893), Lit281, Lit290, Lit44, Lit291, Lit284, Lit380}, 1)}, 4);
        Lit42 = (SimpleSymbol) new SimpleSymbol("add-component").readResolve();
        Lit41 = new SyntaxTemplate("\u0001\u0001", "\u000b", new Object[0], 0);
        Lit40 = new SyntaxPattern("\f\u0007\f\u000f\b", new Object[0], 2);
        Lit38 = (SimpleSymbol) new SimpleSymbol("android-log").readResolve();
        Lit37 = (SimpleSymbol) new SimpleSymbol("post").readResolve();
        Lit36 = (SimpleSymbol) new SimpleSymbol("getDhcpInfo").readResolve();
        Lit35 = IntNum.make(9999);
        Lit34 = IntNum.make(4);
        Lit33 = IntNum.make(3);
        Lit32 = IntNum.make(16);
        Lit31 = IntNum.make(24);
        Lit30 = IntNum.make(8);
        Lit29 = IntNum.make(255);
        Lit27 = (SimpleSymbol) new SimpleSymbol("*list*").readResolve();
        Lit26 = DFloNum.make(1.0E18d);
        Lit25 = IntNum.make(360);
        Lit24 = DFloNum.make(6.2831853d);
        Lit23 = DFloNum.make(6.2831853d);
        Lit22 = IntNum.make(180);
        Lit21 = DFloNum.make(3.14159265d);
        Lit20 = IntNum.make(30);
        Lit19 = IntNum.make(2);
        Lit17 = IntNum.make(1);
        Lit16 = DFloNum.make(Double.NEGATIVE_INFINITY);
        Lit15 = DFloNum.make(Double.POSITIVE_INFINITY);
        Lit14 = DFloNum.make(Double.NEGATIVE_INFINITY);
        Lit13 = DFloNum.make(Double.POSITIVE_INFINITY);
        Lit11 = (SimpleSymbol) new SimpleSymbol("Screen").readResolve();
        Lit10 = (SimpleSymbol) new SimpleSymbol("any").readResolve();
        Lit9 = (SimpleSymbol) new SimpleSymbol("component").readResolve();
        Lit8 = (SimpleSymbol) new SimpleSymbol("InstantInTime").readResolve();
        Lit5 = (SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_TEXT).readResolve();
        Lit4 = (SimpleSymbol) new SimpleSymbol("number").readResolve();
        Lit3 = (SimpleSymbol) new SimpleSymbol("remove").readResolve();
        Lit2 = PairWithPosition.make((SimpleSymbol) new SimpleSymbol("non-coercible").readResolve(), LList.Empty, "/tmp/runtime5596717543335049868.scm", 3723296);
        errorMessages = ErrorMessages.class;
        JavaIterator = Iterator.class;
        JavaCollection = Collection.class;
        YailRuntimeError = YailRuntimeError.class;
        YailNumberToString = YailNumberToString.class;
        YailList = YailList.class;
        Pattern = Pattern.class;
        String = String.class;
        Short = Short.class;
        Long = Long.class;
        KawaEnvironment = Environment.class;
        Integer = Integer.class;
        Float = Float.class;
        Double = Double.class;
        CsvUtil = CsvUtil.class;
        SimpleForm = ClassType.make("com.google.appinventor.components.runtime.Form");
        $instance = new runtime();
        runtime runtimeVar = $instance;
        android$Mnlog = new ModuleMethod(runtimeVar, 10, Lit38, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        simple$Mncomponent$Mnpackage$Mnname = "com.google.appinventor.components.runtime";
        SimpleSymbol simpleSymbol35 = Lit39;
        ModuleMethod moduleMethod = new ModuleMethod(runtimeVar, 11, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:40");
        gen$Mnsimple$Mncomponent$Mntype = Macro.make(simpleSymbol35, moduleMethod, $instance);
        add$Mncomponent = Macro.make(Lit42, Lit43, $instance);
        add$Mncomponent$Mnwithin$Mnrepl = new ModuleMethod(runtimeVar, 12, Lit44, 16388);
        call$MnInitialize$Mnof$Mncomponents = new ModuleMethod(runtimeVar, 13, Lit45, -4096);
        add$Mninit$Mnthunk = new ModuleMethod(runtimeVar, 14, Lit46, 8194);
        get$Mninit$Mnthunk = new ModuleMethod(runtimeVar, 15, Lit47, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        clear$Mninit$Mnthunks = new ModuleMethod(runtimeVar, 16, Lit48, 0);
        get$Mncomponent = Macro.make(Lit49, Lit50, $instance);
        lookup$Mncomponent = new ModuleMethod(runtimeVar, 17, Lit51, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        set$Mnand$Mncoerce$Mnproperty$Ex = new ModuleMethod(runtimeVar, 18, Lit52, 16388);
        get$Mnproperty = new ModuleMethod(runtimeVar, 19, Lit53, 8194);
        coerce$Mnto$Mncomponent$Mnand$Mnverify = new ModuleMethod(runtimeVar, 20, Lit54, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        get$Mnproperty$Mnand$Mncheck = new ModuleMethod(runtimeVar, 21, Lit55, 12291);
        set$Mnand$Mncoerce$Mnproperty$Mnand$Mncheck$Ex = new ModuleMethod(runtimeVar, 22, Lit56, 20485);
        get$Mnvar = Macro.make(Lit57, Lit58, $instance);
        set$Mnvar$Ex = Macro.make(Lit59, Lit60, $instance);
        lexical$Mnvalue = Macro.make(Lit61, Lit62, $instance);
        set$Mnlexical$Ex = Macro.make(Lit63, Lit64, $instance);
        and$Mndelayed = Macro.make(Lit65, Lit66, $instance);
        or$Mndelayed = Macro.make(Lit67, Lit68, $instance);
        define$Mnform = Macro.make(Lit69, Lit70, $instance);
        define$Mnrepl$Mnform = Macro.make(Lit71, Lit72, $instance);
        define$Mnform$Mninternal = Macro.make(Lit73, Lit74, $instance);
        symbol$Mnappend = new ModuleMethod(runtimeVar, 23, Lit75, -4096);
        SimpleSymbol simpleSymbol36 = Lit76;
        ModuleMethod moduleMethod2 = new ModuleMethod(runtimeVar, 24, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod2.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:577");
        gen$Mnevent$Mnname = Macro.make(simpleSymbol36, moduleMethod2, $instance);
        define$Mnevent$Mnhelper = Macro.make(Lit79, Lit80, $instance);
        $Stlist$Mnfor$Mnruntime$St = Macro.make(Lit81, Lit82, $instance);
        SimpleSymbol simpleSymbol37 = Lit83;
        ModuleMethod moduleMethod3 = new ModuleMethod(runtimeVar, 25, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod3.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:633");
        define$Mnevent = Macro.make(simpleSymbol37, moduleMethod3, $instance);
        def = Macro.make(Lit92, Lit93, $instance);
        do$Mnafter$Mnform$Mncreation = Macro.make(Lit94, Lit95, $instance);
        add$Mnto$Mncurrent$Mnform$Mnenvironment = new ModuleMethod(runtimeVar, 26, Lit96, 8194);
        lookup$Mnin$Mncurrent$Mnform$Mnenvironment = new ModuleMethod(runtimeVar, 27, Lit97, 8193);
        delete$Mnfrom$Mncurrent$Mnform$Mnenvironment = new ModuleMethod(runtimeVar, 29, Lit98, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        rename$Mnin$Mncurrent$Mnform$Mnenvironment = new ModuleMethod(runtimeVar, 30, Lit99, 8194);
        add$Mnglobal$Mnvar$Mnto$Mncurrent$Mnform$Mnenvironment = new ModuleMethod(runtimeVar, 31, Lit100, 8194);
        lookup$Mnglobal$Mnvar$Mnin$Mncurrent$Mnform$Mnenvironment = new ModuleMethod(runtimeVar, 32, Lit101, 8193);
        reset$Mncurrent$Mnform$Mnenvironment = new ModuleMethod(runtimeVar, 34, Lit102, 0);
        foreach = Macro.makeNonHygienic(Lit103, new ModuleMethod(runtimeVar, 35, null, 12291), $instance);
        $Styail$Mnbreak$St = new ModuleMethod(runtimeVar, 36, Lit111, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        forrange = Macro.makeNonHygienic(Lit112, new ModuleMethod(runtimeVar, 37, null, 20485), $instance);
        f0while = Macro.makeNonHygienic(Lit118, new ModuleMethod(runtimeVar, 38, null, -4094), $instance);
        foreach$Mnwith$Mnbreak = Macro.make(Lit128, Lit129, $instance);
        forrange$Mnwith$Mnbreak = Macro.make(Lit130, Lit131, $instance);
        while$Mnwith$Mnbreak = Macro.make(Lit132, Lit133, $instance);
        call$Mncomponent$Mnmethod = new ModuleMethod(runtimeVar, 39, Lit134, 16388);
        call$Mncomponent$Mntype$Mnmethod = new ModuleMethod(runtimeVar, 40, Lit135, 20485);
        call$Mnyail$Mnprimitive = new ModuleMethod(runtimeVar, 41, Lit136, 16388);
        sanitize$Mncomponent$Mndata = new ModuleMethod(runtimeVar, 42, Lit137, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        java$Mncollection$Mn$Gryail$Mnlist = new ModuleMethod(runtimeVar, 43, Lit138, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        java$Mncollection$Mn$Grkawa$Mnlist = new ModuleMethod(runtimeVar, 44, Lit139, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        sanitize$Mnatomic = new ModuleMethod(runtimeVar, 45, Lit140, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        signal$Mnruntime$Mnerror = new ModuleMethod(runtimeVar, 46, Lit141, 8194);
        signal$Mnruntime$Mnform$Mnerror = new ModuleMethod(runtimeVar, 47, Lit142, 12291);
        yail$Mnnot = new ModuleMethod(runtimeVar, 48, Lit143, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        call$Mnwith$Mncoerced$Mnargs = new ModuleMethod(runtimeVar, 49, Lit144, 16388);
        $Pcset$Mnand$Mncoerce$Mnproperty$Ex = new ModuleMethod(runtimeVar, 50, Lit145, 16388);
        $Pcset$Mnsubform$Mnlayout$Mnproperty$Ex = new ModuleMethod(runtimeVar, 51, Lit146, 12291);
        generate$Mnruntime$Mntype$Mnerror = new ModuleMethod(runtimeVar, 52, Lit147, 8194);
        show$Mnarglist$Mnno$Mnparens = new ModuleMethod(runtimeVar, 53, Lit148, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnargs = new ModuleMethod(runtimeVar, 54, Lit149, 12291);
        coerce$Mnarg = new ModuleMethod(runtimeVar, 55, Lit150, 8194);
        coerce$Mnto$Mntext = new ModuleMethod(runtimeVar, 56, Lit151, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnto$Mninstant = new ModuleMethod(runtimeVar, 57, Lit152, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnto$Mncomponent = new ModuleMethod(runtimeVar, 58, Lit153, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnto$Mncomponent$Mnof$Mntype = new ModuleMethod(runtimeVar, 59, Lit154, 8194);
        type$Mn$Grclass = new ModuleMethod(runtimeVar, 60, Lit155, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnto$Mnnumber = new ModuleMethod(runtimeVar, 61, Lit156, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        use$Mnjson$Mnformat = Macro.make(Lit157, Lit158, $instance);
        coerce$Mnto$Mnstring = new ModuleMethod(runtimeVar, 62, Lit159, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        ModuleMethod moduleMethod4 = new ModuleMethod(runtimeVar, 63, Lit160, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod4.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:1295");
        get$Mndisplay$Mnrepresentation = moduleMethod4;
        ModuleMethod moduleMethod5 = new ModuleMethod(runtimeVar, 64, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod5.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:1305");
        lambda$Fn4 = moduleMethod5;
        ModuleMethod moduleMethod6 = new ModuleMethod(runtimeVar, 65, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod6.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:1328");
        lambda$Fn7 = moduleMethod6;
        join$Mnstrings = new ModuleMethod(runtimeVar, 66, Lit161, 8194);
        string$Mnreplace = new ModuleMethod(runtimeVar, 67, Lit162, 8194);
        coerce$Mnto$Mnyail$Mnlist = new ModuleMethod(runtimeVar, 68, Lit163, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnto$Mnboolean = new ModuleMethod(runtimeVar, 69, Lit164, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        is$Mncoercible$Qu = new ModuleMethod(runtimeVar, 70, Lit165, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        all$Mncoercible$Qu = new ModuleMethod(runtimeVar, 71, Lit166, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        boolean$Mn$Grstring = new ModuleMethod(runtimeVar, 72, Lit167, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        padded$Mnstring$Mn$Grnumber = new ModuleMethod(runtimeVar, 73, Lit168, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        $Stformat$Mninexact$St = new ModuleMethod(runtimeVar, 74, Lit169, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        appinventor$Mnnumber$Mn$Grstring = new ModuleMethod(runtimeVar, 75, Lit170, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnequal$Qu = new ModuleMethod(runtimeVar, 76, Lit171, 8194);
        yail$Mnatomic$Mnequal$Qu = new ModuleMethod(runtimeVar, 77, Lit172, 8194);
        as$Mnnumber = new ModuleMethod(runtimeVar, 78, Lit173, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnnot$Mnequal$Qu = new ModuleMethod(runtimeVar, 79, Lit174, 8194);
        process$Mnand$Mndelayed = new ModuleMethod(runtimeVar, 80, Lit175, -4096);
        process$Mnor$Mndelayed = new ModuleMethod(runtimeVar, 81, Lit176, -4096);
        yail$Mnfloor = new ModuleMethod(runtimeVar, 82, Lit177, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnceiling = new ModuleMethod(runtimeVar, 83, Lit178, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnround = new ModuleMethod(runtimeVar, 84, Lit179, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        random$Mnset$Mnseed = new ModuleMethod(runtimeVar, 85, Lit180, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        random$Mnfraction = new ModuleMethod(runtimeVar, 86, Lit181, 0);
        random$Mninteger = new ModuleMethod(runtimeVar, 87, Lit182, 8194);
        ModuleMethod moduleMethod7 = new ModuleMethod(runtimeVar, 88, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod7.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:1582");
        lambda$Fn11 = moduleMethod7;
        yail$Mndivide = new ModuleMethod(runtimeVar, 89, Lit183, 8194);
        degrees$Mn$Grradians$Mninternal = new ModuleMethod(runtimeVar, 90, Lit184, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        radians$Mn$Grdegrees$Mninternal = new ModuleMethod(runtimeVar, 91, Lit185, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        degrees$Mn$Grradians = new ModuleMethod(runtimeVar, 92, Lit186, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        radians$Mn$Grdegrees = new ModuleMethod(runtimeVar, 93, Lit187, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        sin$Mndegrees = new ModuleMethod(runtimeVar, 94, Lit188, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        cos$Mndegrees = new ModuleMethod(runtimeVar, 95, Lit189, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        tan$Mndegrees = new ModuleMethod(runtimeVar, 96, Lit190, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        asin$Mndegrees = new ModuleMethod(runtimeVar, 97, Lit191, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        acos$Mndegrees = new ModuleMethod(runtimeVar, 98, Lit192, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        atan$Mndegrees = new ModuleMethod(runtimeVar, 99, Lit193, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        atan2$Mndegrees = new ModuleMethod(runtimeVar, 100, Lit194, 8194);
        string$Mnto$Mnupper$Mncase = new ModuleMethod(runtimeVar, 101, Lit195, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        string$Mnto$Mnlower$Mncase = new ModuleMethod(runtimeVar, 102, Lit196, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        format$Mnas$Mndecimal = new ModuleMethod(runtimeVar, 103, Lit197, 8194);
        is$Mnnumber$Qu = new ModuleMethod(runtimeVar, 104, Lit198, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        is$Mnbase10$Qu = new ModuleMethod(runtimeVar, 105, Lit199, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        is$Mnhexadecimal$Qu = new ModuleMethod(runtimeVar, 106, Lit200, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        is$Mnbinary$Qu = new ModuleMethod(runtimeVar, 107, Lit201, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        math$Mnconvert$Mndec$Mnhex = new ModuleMethod(runtimeVar, 108, Lit202, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        math$Mnconvert$Mnhex$Mndec = new ModuleMethod(runtimeVar, 109, Lit203, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        math$Mnconvert$Mnbin$Mndec = new ModuleMethod(runtimeVar, Constants.BILLING_ERROR_OTHER_ERROR, Lit204, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        math$Mnconvert$Mndec$Mnbin = new ModuleMethod(runtimeVar, Constants.BILLING_ERROR_CONSUME_FAILED, Lit205, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        patched$Mnnumber$Mn$Grstring$Mnbinary = new ModuleMethod(runtimeVar, 112, Lit206, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        alternate$Mnnumber$Mn$Grstring$Mnbinary = new ModuleMethod(runtimeVar, 113, Lit207, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        internal$Mnbinary$Mnconvert = new ModuleMethod(runtimeVar, 114, Lit208, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Qu = new ModuleMethod(runtimeVar, 115, Lit209, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mncandidate$Qu = new ModuleMethod(runtimeVar, 116, Lit210, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mncontents = new ModuleMethod(runtimeVar, 117, Lit211, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        set$Mnyail$Mnlist$Mncontents$Ex = new ModuleMethod(runtimeVar, 118, Lit212, 8194);
        insert$Mnyail$Mnlist$Mnheader = new ModuleMethod(runtimeVar, 119, Lit213, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        kawa$Mnlist$Mn$Gryail$Mnlist = new ModuleMethod(runtimeVar, 120, Lit214, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mn$Grkawa$Mnlist = new ModuleMethod(runtimeVar, 121, Lit215, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnempty$Qu = new ModuleMethod(runtimeVar, 122, Lit216, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        make$Mnyail$Mnlist = new ModuleMethod(runtimeVar, 123, Lit217, -4096);
        yail$Mnlist$Mncopy = new ModuleMethod(runtimeVar, 124, Lit218, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnto$Mncsv$Mntable = new ModuleMethod(runtimeVar, 125, Lit219, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnto$Mncsv$Mnrow = new ModuleMethod(runtimeVar, TransportMediator.KEYCODE_MEDIA_PLAY, Lit220, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        convert$Mnto$Mnstrings$Mnfor$Mncsv = new ModuleMethod(runtimeVar, TransportMediator.KEYCODE_MEDIA_PAUSE, Lit221, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnfrom$Mncsv$Mntable = new ModuleMethod(runtimeVar, 128, Lit222, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnfrom$Mncsv$Mnrow = new ModuleMethod(runtimeVar, 129, Lit223, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnlength = new ModuleMethod(runtimeVar, TransportMediator.KEYCODE_MEDIA_RECORD, Lit224, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnindex = new ModuleMethod(runtimeVar, 131, Lit225, 8194);
        yail$Mnlist$Mnget$Mnitem = new ModuleMethod(runtimeVar, 132, Lit226, 8194);
        yail$Mnlist$Mnset$Mnitem$Ex = new ModuleMethod(runtimeVar, 133, Lit227, 12291);
        yail$Mnlist$Mnremove$Mnitem$Ex = new ModuleMethod(runtimeVar, 134, Lit228, 8194);
        yail$Mnlist$Mninsert$Mnitem$Ex = new ModuleMethod(runtimeVar, 135, Lit229, 12291);
        yail$Mnlist$Mnappend$Ex = new ModuleMethod(runtimeVar, 136, Lit230, 8194);
        yail$Mnlist$Mnadd$Mnto$Mnlist$Ex = new ModuleMethod(runtimeVar, 137, Lit231, -4095);
        yail$Mnlist$Mnmember$Qu = new ModuleMethod(runtimeVar, 138, Lit232, 8194);
        yail$Mnlist$Mnpick$Mnrandom = new ModuleMethod(runtimeVar, 139, Lit233, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnfor$Mneach = new ModuleMethod(runtimeVar, 140, Lit234, 8194);
        yail$Mnfor$Mnrange = new ModuleMethod(runtimeVar, 141, Lit235, 16388);
        yail$Mnfor$Mnrange$Mnwith$Mnnumeric$Mnchecked$Mnargs = new ModuleMethod(runtimeVar, 142, Lit236, 16388);
        yail$Mnnumber$Mnrange = new ModuleMethod(runtimeVar, 143, Lit237, 8194);
        yail$Mnalist$Mnlookup = new ModuleMethod(runtimeVar, 144, Lit238, 12291);
        pair$Mnok$Qu = new ModuleMethod(runtimeVar, 145, Lit239, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        make$Mndisjunct = new ModuleMethod(runtimeVar, 146, Lit240, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        array$Mn$Grlist = new ModuleMethod(runtimeVar, 147, Lit241, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        string$Mnstarts$Mnat = new ModuleMethod(runtimeVar, 148, Lit242, 8194);
        string$Mncontains = new ModuleMethod(runtimeVar, 149, Lit243, 8194);
        string$Mnsplit$Mnat$Mnfirst = new ModuleMethod(runtimeVar, 150, Lit244, 8194);
        string$Mnsplit$Mnat$Mnfirst$Mnof$Mnany = new ModuleMethod(runtimeVar, 151, Lit245, 8194);
        string$Mnsplit = new ModuleMethod(runtimeVar, 152, Lit246, 8194);
        string$Mnsplit$Mnat$Mnany = new ModuleMethod(runtimeVar, 153, Lit247, 8194);
        string$Mnsplit$Mnat$Mnspaces = new ModuleMethod(runtimeVar, 154, Lit248, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        string$Mnsubstring = new ModuleMethod(runtimeVar, 155, Lit249, 12291);
        string$Mntrim = new ModuleMethod(runtimeVar, 156, Lit250, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        string$Mnreplace$Mnall = new ModuleMethod(runtimeVar, 157, Lit251, 12291);
        string$Mnempty$Qu = new ModuleMethod(runtimeVar, 158, Lit252, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        text$Mndeobfuscate = new ModuleMethod(runtimeVar, 159, Lit253, 8194);
        make$Mnexact$Mnyail$Mninteger = new ModuleMethod(runtimeVar, ComponentConstants.TEXTBOX_PREFERRED_WIDTH, Lit254, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        make$Mncolor = new ModuleMethod(runtimeVar, 161, Lit255, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        split$Mncolor = new ModuleMethod(runtimeVar, 162, Lit256, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        close$Mnscreen = new ModuleMethod(runtimeVar, 163, Lit257, 0);
        close$Mnapplication = new ModuleMethod(runtimeVar, 164, Lit258, 0);
        open$Mnanother$Mnscreen = new ModuleMethod(runtimeVar, 165, Lit259, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        open$Mnanother$Mnscreen$Mnwith$Mnstart$Mnvalue = new ModuleMethod(runtimeVar, 166, Lit260, 8194);
        get$Mnstart$Mnvalue = new ModuleMethod(runtimeVar, 167, Lit261, 0);
        close$Mnscreen$Mnwith$Mnvalue = new ModuleMethod(runtimeVar, 168, Lit262, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        get$Mnplain$Mnstart$Mntext = new ModuleMethod(runtimeVar, YaVersion.YOUNG_ANDROID_VERSION, Lit263, 0);
        close$Mnscreen$Mnwith$Mnplain$Mntext = new ModuleMethod(runtimeVar, 170, Lit264, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        get$Mnserver$Mnaddress$Mnfrom$Mnwifi = new ModuleMethod(runtimeVar, 171, Lit265, 0);
        process$Mnrepl$Mninput = Macro.make(Lit266, Lit267, $instance);
        in$Mnui = new ModuleMethod(runtimeVar, 172, Lit268, 8194);
        send$Mnto$Mnblock = new ModuleMethod(runtimeVar, 173, Lit269, 8194);
        clear$Mncurrent$Mnform = new ModuleMethod(runtimeVar, 174, Lit270, 0);
        set$Mnform$Mnname = new ModuleMethod(runtimeVar, 175, Lit271, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        remove$Mncomponent = new ModuleMethod(runtimeVar, 176, Lit272, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        rename$Mncomponent = new ModuleMethod(runtimeVar, 177, Lit273, 8194);
        init$Mnruntime = new ModuleMethod(runtimeVar, 178, Lit274, 0);
        set$Mnthis$Mnform = new ModuleMethod(runtimeVar, 179, Lit275, 0);
        clarify = new ModuleMethod(runtimeVar, 180, Lit276, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        clarify1 = new ModuleMethod(runtimeVar, 181, Lit277, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
    }

    static Object lambda16(Object stx) {
        Object[] objArrAllocVars = SyntaxPattern.allocVars(2, null);
        if (!Lit40.match(stx, objArrAllocVars, 0)) {
            return syntax_case.error("syntax-case", stx);
        }
        Object[] objArr = new Object[3];
        objArr[0] = "";
        objArr[1] = "";
        Object objExecute = Lit41.execute(objArrAllocVars, TemplateScope.make());
        try {
            objArr[2] = ((Symbol) objExecute).toString();
            return SyntaxForms.makeWithTemplate(stx, strings.stringAppend(objArr));
        } catch (ClassCastException e) {
            throw new WrongType(e, "symbol->string", 1, objExecute);
        }
    }

    public static Object addComponentWithinRepl(Object container$Mnname, Object component$Mntype, Object componentName, Object initPropsThunk) {
        frame frameVar = new frame();
        frameVar.component$Mnname = componentName;
        frameVar.init$Mnprops$Mnthunk = initPropsThunk;
        try {
            Object objLookupInCurrentFormEnvironment = lookupInCurrentFormEnvironment((Symbol) container$Mnname);
            try {
                ComponentContainer container = (ComponentContainer) objLookupInCurrentFormEnvironment;
                Object obj = frameVar.component$Mnname;
                try {
                    frameVar.existing$Mncomponent = lookupInCurrentFormEnvironment((Symbol) obj);
                    frameVar.component$Mnto$Mnadd = Invoke.make.apply2(component$Mntype, container);
                    Object obj2 = frameVar.component$Mnname;
                    try {
                        addToCurrentFormEnvironment((Symbol) obj2, frameVar.component$Mnto$Mnadd);
                        return addInitThunk(frameVar.component$Mnname, frameVar.lambda$Fn1);
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "add-to-current-form-environment", 0, obj2);
                    }
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "lookup-in-current-form-environment", 0, obj);
                }
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "container", -2, objLookupInCurrentFormEnvironment);
            }
        } catch (ClassCastException e4) {
            throw new WrongType(e4, "lookup-in-current-form-environment", 0, container$Mnname);
        }
    }

    @Override // gnu.expr.ModuleBody
    public int match4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4, CallContext callContext) {
        switch (moduleMethod.selector) {
            case 12:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            case 18:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            case 39:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            case 41:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            case R.styleable.Theme_actionButtonStyle /* 49 */:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            case 50:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            case 141:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            case 142:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            default:
                return super.match4(moduleMethod, obj, obj2, obj3, obj4, callContext);
        }
    }

    /* JADX INFO: compiled from: runtime5596717543335049868.scm */
    public class frame extends ModuleBody {
        Object component$Mnname;
        Object component$Mnto$Mnadd;
        Object existing$Mncomponent;
        Object init$Mnprops$Mnthunk;
        final ModuleMethod lambda$Fn1;

        public frame() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 1, null, 0);
            moduleMethod.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:99");
            this.lambda$Fn1 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply0(ModuleMethod moduleMethod) {
            return moduleMethod.selector == 1 ? lambda1() : super.apply0(moduleMethod);
        }

        Object lambda1() throws Throwable {
            if (this.init$Mnprops$Mnthunk != Boolean.FALSE) {
                Scheme.applyToArgs.apply1(this.init$Mnprops$Mnthunk);
            }
            if (this.existing$Mncomponent == Boolean.FALSE) {
                return Values.empty;
            }
            runtime.androidLog(Format.formatToString(0, "Copying component properties for ~A", this.component$Mnname));
            Object obj = this.existing$Mncomponent;
            try {
                Component component = (Component) obj;
                Object obj2 = this.component$Mnto$Mnadd;
                try {
                    return PropertyUtil.copyComponentProperties(component, (Component) obj2);
                } catch (ClassCastException e) {
                    throw new WrongType(e, "com.google.appinventor.components.runtime.util.PropertyUtil.copyComponentProperties(com.google.appinventor.components.runtime.Component,com.google.appinventor.components.runtime.Component)", 2, obj2);
                }
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "com.google.appinventor.components.runtime.util.PropertyUtil.copyComponentProperties(com.google.appinventor.components.runtime.Component,com.google.appinventor.components.runtime.Component)", 1, obj);
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            if (moduleMethod.selector != 1) {
                return super.match0(moduleMethod, callContext);
            }
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
    }

    public static Object call$MnInitializeOfComponents$V(Object[] argsArray) throws Throwable {
        LList component$Mnnames = LList.makeList(argsArray, 0);
        Object cdr = component$Mnnames;
        while (cdr != LList.Empty) {
            try {
                Pair arg0 = (Pair) cdr;
                Object init$Mnthunk = getInitThunk(arg0.getCar());
                if (init$Mnthunk != Boolean.FALSE) {
                    Scheme.applyToArgs.apply1(init$Mnthunk);
                }
                cdr = arg0.getCdr();
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, cdr);
            }
        }
        Object arg02 = component$Mnnames;
        while (arg02 != LList.Empty) {
            try {
                Pair arg03 = (Pair) arg02;
                Object component$Mnname = arg03.getCar();
                try {
                    ((Form) $Stthis$Mnform$St).callInitialize(lookupInCurrentFormEnvironment((Symbol) component$Mnname));
                    arg02 = arg03.getCdr();
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "lookup-in-current-form-environment", 0, component$Mnname);
                }
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "arg0", -2, arg02);
            }
        }
        return Values.empty;
    }

    @Override // gnu.expr.ModuleBody
    public int matchN(ModuleMethod moduleMethod, Object[] objArr, CallContext callContext) {
        switch (moduleMethod.selector) {
            case 13:
                callContext.values = objArr;
                callContext.proc = moduleMethod;
                callContext.pc = 5;
                return 0;
            case 22:
                callContext.values = objArr;
                callContext.proc = moduleMethod;
                callContext.pc = 5;
                return 0;
            case 23:
                callContext.values = objArr;
                callContext.proc = moduleMethod;
                callContext.pc = 5;
                return 0;
            case 37:
                callContext.values = objArr;
                callContext.proc = moduleMethod;
                callContext.pc = 5;
                return 0;
            case 38:
                callContext.values = objArr;
                callContext.proc = moduleMethod;
                callContext.pc = 5;
                return 0;
            case 40:
                callContext.values = objArr;
                callContext.proc = moduleMethod;
                callContext.pc = 5;
                return 0;
            case R.styleable.Theme_colorPrimary /* 80 */:
                callContext.values = objArr;
                callContext.proc = moduleMethod;
                callContext.pc = 5;
                return 0;
            case R.styleable.Theme_colorPrimaryDark /* 81 */:
                callContext.values = objArr;
                callContext.proc = moduleMethod;
                callContext.pc = 5;
                return 0;
            case 123:
                callContext.values = objArr;
                callContext.proc = moduleMethod;
                callContext.pc = 5;
                return 0;
            case 137:
                callContext.values = objArr;
                callContext.proc = moduleMethod;
                callContext.pc = 5;
                return 0;
            default:
                return super.matchN(moduleMethod, objArr, callContext);
        }
    }

    public static Object addInitThunk(Object component$Mnname, Object thunk) {
        return Invoke.invokeStatic.applyN(new Object[]{KawaEnvironment, Lit0, $Stinit$Mnthunk$Mnenvironment$St, component$Mnname, thunk});
    }

    @Override // gnu.expr.ModuleBody
    public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
        switch (moduleMethod.selector) {
            case 14:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 19:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 26:
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 27:
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 30:
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                if (!(obj2 instanceof Symbol)) {
                    return -786430;
                }
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 31:
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 32:
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 46:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case R.styleable.Theme_selectableItemBackground /* 52 */:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case R.styleable.Theme_dividerHorizontal /* 55 */:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case R.styleable.Theme_popupMenuStyle /* 59 */:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case R.styleable.Theme_searchViewStyle /* 66 */:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case R.styleable.Theme_listPreferredItemHeight /* 67 */:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case PrettyWriter.NEWLINE_LITERAL /* 76 */:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 77:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case R.styleable.Theme_listChoiceBackgroundIndicator /* 79 */:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case R.styleable.Theme_colorSwitchThumbNormal /* 87 */:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case R.styleable.Theme_alertDialogButtonGroupStyle /* 89 */:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 100:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 103:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 118:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 131:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 132:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 134:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 136:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 138:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 140:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 143:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 148:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 149:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 150:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 151:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 152:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 153:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 159:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 166:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 172:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 173:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            case 177:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            default:
                return super.match2(moduleMethod, obj, obj2, callContext);
        }
    }

    public static Object getInitThunk(Object component$Mnname) {
        Object obj = $Stinit$Mnthunk$Mnenvironment$St;
        try {
            try {
                boolean x = ((Environment) obj).isBound((Symbol) component$Mnname);
                if (x) {
                    return Invoke.invokeStatic.apply4(KawaEnvironment, Lit1, $Stinit$Mnthunk$Mnenvironment$St, component$Mnname);
                }
                return x ? Boolean.TRUE : Boolean.FALSE;
            } catch (ClassCastException e) {
                throw new WrongType(e, "gnu.mapping.Environment.isBound(gnu.mapping.Symbol)", 2, component$Mnname);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "gnu.mapping.Environment.isBound(gnu.mapping.Symbol)", 1, obj);
        }
    }

    public static void clearInitThunks() {
        $Stinit$Mnthunk$Mnenvironment$St = Environment.make("init-thunk-environment");
    }

    @Override // gnu.expr.ModuleBody
    public int match0(ModuleMethod moduleMethod, CallContext callContext) {
        switch (moduleMethod.selector) {
            case 16:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            case 34:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            case R.styleable.Theme_colorButtonNormal /* 86 */:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            case 163:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            case 164:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            case 167:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            case YaVersion.YOUNG_ANDROID_VERSION /* 169 */:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            case 171:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            case 174:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            case 178:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            case 179:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            default:
                return super.match0(moduleMethod, callContext);
        }
    }

    public static Object lookupComponent(Object comp$Mnname) throws Throwable {
        try {
            Object verified = lookupInCurrentFormEnvironment((Symbol) comp$Mnname, Boolean.FALSE);
            return verified != Boolean.FALSE ? verified : Lit2;
        } catch (ClassCastException e) {
            throw new WrongType(e, "lookup-in-current-form-environment", 0, comp$Mnname);
        }
    }

    public static Object setAndCoerceProperty$Ex(Object component, Object prop$Mnsym, Object property$Mnvalue, Object property$Mntype) {
        return $PcSetAndCoerceProperty$Ex(coerceToComponentAndVerify(component), prop$Mnsym, property$Mnvalue, property$Mntype);
    }

    public static Object getProperty$1(Object component, Object prop$Mnname) {
        return sanitizeComponentData(Invoke.invoke.apply2(coerceToComponentAndVerify(component), prop$Mnname));
    }

    public static Object coerceToComponentAndVerify(Object possible$Mncomponent) {
        Object component = coerceToComponent(possible$Mncomponent);
        return !(component instanceof Component) ? signalRuntimeError(strings.stringAppend("Cannot find the component: ", getDisplayRepresentation(possible$Mncomponent)), "Problem with application") : component;
    }

    public static Object getPropertyAndCheck(Object possible$Mncomponent, Object component$Mntype, Object prop$Mnname) {
        Object component = coerceToComponentOfType(possible$Mncomponent, component$Mntype);
        return !(component instanceof Component) ? signalRuntimeError(Format.formatToString(0, "Property getter was expecting a ~A component but got a ~A instead.", component$Mntype, possible$Mncomponent.getClass().getSimpleName()), "Problem with application") : sanitizeComponentData(Invoke.invoke.apply2(component, prop$Mnname));
    }

    @Override // gnu.expr.ModuleBody
    public int match3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, CallContext callContext) {
        switch (moduleMethod.selector) {
            case 21:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 35:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 47:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case R.styleable.Theme_buttonBarButtonStyle /* 51 */:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case R.styleable.Theme_dividerVertical /* 54 */:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 133:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 135:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 144:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 155:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 157:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            default:
                return super.match3(moduleMethod, obj, obj2, obj3, callContext);
        }
    }

    public static Object setAndCoercePropertyAndCheck$Ex(Object possible$Mncomponent, Object comp$Mntype, Object prop$Mnsym, Object property$Mnvalue, Object property$Mntype) {
        Object component = coerceToComponentOfType(possible$Mncomponent, comp$Mntype);
        return !(component instanceof Component) ? signalRuntimeError(Format.formatToString(0, "Property setter was expecting a ~A component but got a ~A instead.", comp$Mntype, possible$Mncomponent.getClass().getSimpleName()), "Problem with application") : $PcSetAndCoerceProperty$Ex(component, prop$Mnsym, property$Mnvalue, property$Mntype);
    }

    public static SimpleSymbol symbolAppend$V(Object[] argsArray) throws Throwable {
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

    static Object lambda17(Object stx) {
        Object[] objArrAllocVars = SyntaxPattern.allocVars(3, null);
        if (!Lit77.match(stx, objArrAllocVars, 0)) {
            return syntax_case.error("syntax-case", stx);
        }
        return SyntaxForms.makeWithTemplate(stx, Lit78.execute(objArrAllocVars, TemplateScope.make()));
    }

    static Object lambda18(Object stx) {
        Object[] objArrAllocVars = SyntaxPattern.allocVars(5, null);
        if (!Lit84.match(stx, objArrAllocVars, 0)) {
            return syntax_case.error("syntax-case", stx);
        }
        TemplateScope templateScopeMake = TemplateScope.make();
        return Quote.append$V(new Object[]{Lit85.execute(objArrAllocVars, templateScopeMake), Pair.make(Quote.append$V(new Object[]{Lit86.execute(objArrAllocVars, templateScopeMake), LList.consX(new Object[]{symbolAppend$V(new Object[]{Lit87.execute(objArrAllocVars, templateScopeMake), Lit88, Lit89.execute(objArrAllocVars, templateScopeMake)}), Lit90.execute(objArrAllocVars, templateScopeMake)})}), Lit91.execute(objArrAllocVars, templateScopeMake))});
    }

    @Override // gnu.expr.ModuleBody
    public Object apply1(ModuleMethod moduleMethod, Object obj) {
        switch (moduleMethod.selector) {
            case 10:
                androidLog(obj);
                return Values.empty;
            case 11:
                return lambda16(obj);
            case 12:
            case 13:
            case 14:
            case 16:
            case 18:
            case 19:
            case 21:
            case 22:
            case 23:
            case 26:
            case 28:
            case 30:
            case 31:
            case 33:
            case 34:
            case 35:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 46:
            case 47:
            case R.styleable.Theme_actionButtonStyle /* 49 */:
            case 50:
            case R.styleable.Theme_buttonBarButtonStyle /* 51 */:
            case R.styleable.Theme_selectableItemBackground /* 52 */:
            case R.styleable.Theme_dividerVertical /* 54 */:
            case R.styleable.Theme_dividerHorizontal /* 55 */:
            case R.styleable.Theme_popupMenuStyle /* 59 */:
            case R.styleable.Theme_searchViewStyle /* 66 */:
            case R.styleable.Theme_listPreferredItemHeight /* 67 */:
            case PrettyWriter.NEWLINE_LITERAL /* 76 */:
            case 77:
            case R.styleable.Theme_listChoiceBackgroundIndicator /* 79 */:
            case R.styleable.Theme_colorPrimary /* 80 */:
            case R.styleable.Theme_colorPrimaryDark /* 81 */:
            case R.styleable.Theme_colorButtonNormal /* 86 */:
            case R.styleable.Theme_colorSwitchThumbNormal /* 87 */:
            case R.styleable.Theme_alertDialogButtonGroupStyle /* 89 */:
            case 100:
            case 103:
            case 118:
            case 123:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case 136:
            case 137:
            case 138:
            case 140:
            case 141:
            case 142:
            case 143:
            case 144:
            case 148:
            case 149:
            case 150:
            case 151:
            case 152:
            case 153:
            case 155:
            case 157:
            case 159:
            case 163:
            case 164:
            case 166:
            case 167:
            case YaVersion.YOUNG_ANDROID_VERSION /* 169 */:
            case 171:
            case 172:
            case 173:
            case 174:
            case 177:
            case 178:
            case 179:
            default:
                return super.apply1(moduleMethod, obj);
            case 15:
                return getInitThunk(obj);
            case 17:
                return lookupComponent(obj);
            case 20:
                return coerceToComponentAndVerify(obj);
            case 24:
                return lambda17(obj);
            case 25:
                return lambda18(obj);
            case 27:
                try {
                    return lookupInCurrentFormEnvironment((Symbol) obj);
                } catch (ClassCastException e) {
                    throw new WrongType(e, "lookup-in-current-form-environment", 1, obj);
                }
            case 29:
                try {
                    return deleteFromCurrentFormEnvironment((Symbol) obj);
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "delete-from-current-form-environment", 1, obj);
                }
            case 32:
                try {
                    return lookupGlobalVarInCurrentFormEnvironment((Symbol) obj);
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "lookup-global-var-in-current-form-environment", 1, obj);
                }
            case 36:
                return $StYailBreak$St(obj);
            case 42:
                return sanitizeComponentData(obj);
            case 43:
                try {
                    return javaCollection$To$YailList((Collection) obj);
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "java-collection->yail-list", 1, obj);
                }
            case 44:
                try {
                    return javaCollection$To$KawaList((Collection) obj);
                } catch (ClassCastException e5) {
                    throw new WrongType(e5, "java-collection->kawa-list", 1, obj);
                }
            case 45:
                return sanitizeAtomic(obj);
            case 48:
                return yailNot(obj) ? Boolean.TRUE : Boolean.FALSE;
            case R.styleable.Theme_selectableItemBackgroundBorderless /* 53 */:
                return showArglistNoParens(obj);
            case R.styleable.Theme_activityChooserViewStyle /* 56 */:
                return coerceToText(obj);
            case R.styleable.Theme_toolbarStyle /* 57 */:
                return coerceToInstant(obj);
            case R.styleable.Theme_toolbarNavigationButtonStyle /* 58 */:
                return coerceToComponent(obj);
            case 60:
                return type$To$Class(obj);
            case R.styleable.Theme_editTextColor /* 61 */:
                return coerceToNumber(obj);
            case R.styleable.Theme_editTextBackground /* 62 */:
                return coerceToString(obj);
            case R.styleable.Theme_textAppearanceSearchResultTitle /* 63 */:
                return getDisplayRepresentation(obj);
            case 64:
                return lambda4(obj);
            case R.styleable.Theme_textColorSearchUrl /* 65 */:
                return lambda7(obj);
            case R.styleable.Theme_listPreferredItemHeightSmall /* 68 */:
                return coerceToYailList(obj);
            case R.styleable.Theme_listPreferredItemHeightLarge /* 69 */:
                return coerceToBoolean(obj);
            case 70:
                return isIsCoercible(obj) ? Boolean.TRUE : Boolean.FALSE;
            case R.styleable.Theme_listPreferredItemPaddingRight /* 71 */:
                return isAllCoercible(obj);
            case R.styleable.Theme_dropDownListViewStyle /* 72 */:
                return boolean$To$String(obj);
            case R.styleable.Theme_listPopupWindowStyle /* 73 */:
                return paddedString$To$Number(obj);
            case R.styleable.Theme_textAppearanceListItem /* 74 */:
                return $StFormatInexact$St(obj);
            case R.styleable.Theme_textAppearanceListItemSmall /* 75 */:
                return appinventorNumber$To$String(obj);
            case 78:
                return asNumber(obj);
            case 82:
                return yailFloor(obj);
            case 83:
                return yailCeiling(obj);
            case R.styleable.Theme_colorControlActivated /* 84 */:
                return yailRound(obj);
            case R.styleable.Theme_colorControlHighlight /* 85 */:
                return randomSetSeed(obj);
            case R.styleable.Theme_alertDialogStyle /* 88 */:
                return lambda12(obj);
            case 90:
                return degrees$To$RadiansInternal(obj);
            case R.styleable.Theme_alertDialogTheme /* 91 */:
                return radians$To$DegreesInternal(obj);
            case R.styleable.Theme_textColorAlertDialogListItem /* 92 */:
                return degrees$To$Radians(obj);
            case R.styleable.Theme_buttonBarPositiveButtonStyle /* 93 */:
                return radians$To$Degrees(obj);
            case R.styleable.Theme_buttonBarNegativeButtonStyle /* 94 */:
                return Double.valueOf(sinDegrees(obj));
            case R.styleable.Theme_buttonBarNeutralButtonStyle /* 95 */:
                return Double.valueOf(cosDegrees(obj));
            case R.styleable.Theme_autoCompleteTextViewStyle /* 96 */:
                return Double.valueOf(tanDegrees(obj));
            case R.styleable.Theme_buttonStyle /* 97 */:
                return asinDegrees(obj);
            case R.styleable.Theme_buttonStyleSmall /* 98 */:
                return acosDegrees(obj);
            case R.styleable.Theme_checkboxStyle /* 99 */:
                return atanDegrees(obj);
            case 101:
                return stringToUpperCase(obj);
            case 102:
                return stringToLowerCase(obj);
            case 104:
                return isIsNumber(obj);
            case 105:
                return isIsBase10(obj) ? Boolean.TRUE : Boolean.FALSE;
            case 106:
                return isIsHexadecimal(obj) ? Boolean.TRUE : Boolean.FALSE;
            case 107:
                return isIsBinary(obj) ? Boolean.TRUE : Boolean.FALSE;
            case 108:
                return mathConvertDecHex(obj);
            case 109:
                return mathConvertHexDec(obj);
            case Constants.BILLING_ERROR_OTHER_ERROR /* 110 */:
                return mathConvertBinDec(obj);
            case Constants.BILLING_ERROR_CONSUME_FAILED /* 111 */:
                return mathConvertDecBin(obj);
            case 112:
                return patchedNumber$To$StringBinary(obj);
            case 113:
                return alternateNumber$To$StringBinary(obj);
            case 114:
                return internalBinaryConvert(obj);
            case 115:
                return isYailList(obj);
            case 116:
                return isYailListCandidate(obj);
            case 117:
                return yailListContents(obj);
            case 119:
                return insertYailListHeader(obj);
            case 120:
                return kawaList$To$YailList(obj);
            case 121:
                return yailList$To$KawaList(obj);
            case 122:
                return isYailListEmpty(obj);
            case 124:
                return yailListCopy(obj);
            case 125:
                return yailListToCsvTable(obj);
            case TransportMediator.KEYCODE_MEDIA_PLAY /* 126 */:
                return yailListToCsvRow(obj);
            case TransportMediator.KEYCODE_MEDIA_PAUSE /* 127 */:
                return convertToStringsForCsv(obj);
            case 128:
                return yailListFromCsvTable(obj);
            case 129:
                return yailListFromCsvRow(obj);
            case TransportMediator.KEYCODE_MEDIA_RECORD /* 130 */:
                return Integer.valueOf(yailListLength(obj));
            case 139:
                return yailListPickRandom(obj);
            case 145:
                return isPairOk(obj);
            case 146:
                return makeDisjunct(obj);
            case 147:
                return array$To$List(obj);
            case 154:
                return stringSplitAtSpaces(obj);
            case 156:
                return stringTrim(obj);
            case 158:
                return isStringEmpty(obj);
            case ComponentConstants.TEXTBOX_PREFERRED_WIDTH /* 160 */:
                return makeExactYailInteger(obj);
            case 161:
                return makeColor(obj);
            case 162:
                return splitColor(obj);
            case 165:
                openAnotherScreen(obj);
                return Values.empty;
            case 168:
                closeScreenWithValue(obj);
                return Values.empty;
            case 170:
                closeScreenWithPlainText(obj);
                return Values.empty;
            case 175:
                return setFormName(obj);
            case 176:
                return removeComponent(obj);
            case 180:
                return clarify(obj);
            case 181:
                return clarify1(obj);
        }
    }

    public static Object addToCurrentFormEnvironment(Symbol name, Object object) {
        return $Stthis$Mnform$St != null ? Invoke.invokeStatic.applyN(new Object[]{KawaEnvironment, Lit0, SlotGet.getSlotValue(false, $Stthis$Mnform$St, "form-environment", "form$Mnenvironment", "getFormEnvironment", "isFormEnvironment", Scheme.instance), name, object}) : Invoke.invokeStatic.applyN(new Object[]{KawaEnvironment, Lit0, $Sttest$Mnenvironment$St, name, object});
    }

    public static Object lookupInCurrentFormEnvironment(Symbol name, Object default$Mnvalue) throws Throwable {
        Object env = $Stthis$Mnform$St != null ? SlotGet.getSlotValue(false, $Stthis$Mnform$St, "form-environment", "form$Mnenvironment", "getFormEnvironment", "isFormEnvironment", Scheme.instance) : $Sttest$Mnenvironment$St;
        try {
            if (!((Environment) env).isBound(name)) {
                return default$Mnvalue;
            }
            Object default$Mnvalue2 = Invoke.invokeStatic.apply4(KawaEnvironment, Lit1, env, name);
            return default$Mnvalue2;
        } catch (ClassCastException e) {
            throw new WrongType(e, "gnu.mapping.Environment.isBound(gnu.mapping.Symbol)", 1, env);
        }
    }

    public static Object deleteFromCurrentFormEnvironment(Symbol name) {
        return $Stthis$Mnform$St != null ? Invoke.invokeStatic.apply4(KawaEnvironment, Lit3, SlotGet.getSlotValue(false, $Stthis$Mnform$St, "form-environment", "form$Mnenvironment", "getFormEnvironment", "isFormEnvironment", Scheme.instance), name) : Invoke.invokeStatic.apply4(KawaEnvironment, Lit3, $Sttest$Mnenvironment$St, name);
    }

    public static Object renameInCurrentFormEnvironment(Symbol old$Mnname, Symbol new$Mnname) throws Throwable {
        if (Scheme.isEqv.apply2(old$Mnname, new$Mnname) == Boolean.FALSE) {
            Object old$Mnvalue = lookupInCurrentFormEnvironment(old$Mnname);
            if ($Stthis$Mnform$St != null) {
                Invoke.invokeStatic.applyN(new Object[]{KawaEnvironment, Lit0, SlotGet.getSlotValue(false, $Stthis$Mnform$St, "form-environment", "form$Mnenvironment", "getFormEnvironment", "isFormEnvironment", Scheme.instance), new$Mnname, old$Mnvalue});
            } else {
                Invoke.invokeStatic.applyN(new Object[]{KawaEnvironment, Lit0, $Sttest$Mnenvironment$St, new$Mnname, old$Mnvalue});
            }
            return deleteFromCurrentFormEnvironment(old$Mnname);
        }
        return Values.empty;
    }

    public static Object addGlobalVarToCurrentFormEnvironment(Symbol name, Object object) throws Throwable {
        if ($Stthis$Mnform$St != null) {
            Invoke.invokeStatic.applyN(new Object[]{KawaEnvironment, Lit0, SlotGet.getSlotValue(false, $Stthis$Mnform$St, "global-var-environment", "global$Mnvar$Mnenvironment", "getGlobalVarEnvironment", "isGlobalVarEnvironment", Scheme.instance), name, object});
            return null;
        }
        Invoke.invokeStatic.applyN(new Object[]{KawaEnvironment, Lit0, $Sttest$Mnglobal$Mnvar$Mnenvironment$St, name, object});
        return null;
    }

    public static Object lookupGlobalVarInCurrentFormEnvironment(Symbol name, Object default$Mnvalue) throws Throwable {
        Object env = $Stthis$Mnform$St != null ? SlotGet.getSlotValue(false, $Stthis$Mnform$St, "global-var-environment", "global$Mnvar$Mnenvironment", "getGlobalVarEnvironment", "isGlobalVarEnvironment", Scheme.instance) : $Sttest$Mnglobal$Mnvar$Mnenvironment$St;
        try {
            if (!((Environment) env).isBound(name)) {
                return default$Mnvalue;
            }
            Object default$Mnvalue2 = Invoke.invokeStatic.apply4(KawaEnvironment, Lit1, env, name);
            return default$Mnvalue2;
        } catch (ClassCastException e) {
            throw new WrongType(e, "gnu.mapping.Environment.isBound(gnu.mapping.Symbol)", 1, env);
        }
    }

    public static void resetCurrentFormEnvironment() throws Throwable {
        if ($Stthis$Mnform$St != null) {
            Object form$Mnname = SlotGet.getSlotValue(false, $Stthis$Mnform$St, "form-name-symbol", "form$Mnname$Mnsymbol", "getFormNameSymbol", "isFormNameSymbol", Scheme.instance);
            try {
                SlotSet.set$Mnfield$Ex.apply3($Stthis$Mnform$St, "form-environment", Environment.make(((Symbol) form$Mnname).toString()));
                try {
                    addToCurrentFormEnvironment((Symbol) form$Mnname, $Stthis$Mnform$St);
                    SlotSet slotSet = SlotSet.set$Mnfield$Ex;
                    Object obj = $Stthis$Mnform$St;
                    Object[] objArr = new Object[2];
                    try {
                        objArr[0] = ((Symbol) form$Mnname).toString();
                        objArr[1] = "-global-vars";
                        FString fStringStringAppend = strings.stringAppend(objArr);
                        slotSet.apply3(obj, "global-var-environment", Environment.make(fStringStringAppend == null ? null : fStringStringAppend.toString()));
                        return;
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "symbol->string", 1, form$Mnname);
                    }
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "add-to-current-form-environment", 0, form$Mnname);
                }
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "symbol->string", 1, form$Mnname);
            }
        }
        $Sttest$Mnenvironment$St = Environment.make("test-env");
        Invoke.invoke.apply3(Environment.getCurrent(), "addParent", $Sttest$Mnenvironment$St);
        $Sttest$Mnglobal$Mnvar$Mnenvironment$St = Environment.make("test-global-var-env");
    }

    static Object lambda19(Object arg$Mnname, Object bodyform, Object list$Mnof$Mnargs) {
        return Quote.append$V(new Object[]{Lit104, Pair.make(Quote.append$V(new Object[]{Lit105, Pair.make(Lit106, Pair.make(Quote.append$V(new Object[]{Lit107, Pair.make(Pair.make(Quote.append$V(new Object[]{Lit108, Pair.make(Quote.append$V(new Object[]{Lit109, Pair.make(LList.consX(new Object[]{arg$Mnname, LList.Empty}), LList.consX(new Object[]{bodyform, LList.Empty}))}), LList.Empty)}), LList.Empty), Pair.make(Quote.append$V(new Object[]{Lit110, LList.consX(new Object[]{list$Mnof$Mnargs, LList.Empty})}), LList.Empty))}), LList.Empty))}), LList.Empty)});
    }

    public static Object $StYailBreak$St(Object ignore) {
        return signalRuntimeError("Break should be run only from within a loop", "Bad use of Break");
    }

    static Object lambda20(Object lambda$Mnarg$Mnname, Object body$Mnform, Object start, Object end, Object step) {
        return Quote.append$V(new Object[]{Lit113, Pair.make(Quote.append$V(new Object[]{Lit114, Pair.make(Lit115, Pair.make(Quote.append$V(new Object[]{Lit116, Pair.make(Quote.append$V(new Object[]{Lit117, Pair.make(LList.consX(new Object[]{lambda$Mnarg$Mnname, LList.Empty}), LList.consX(new Object[]{body$Mnform, LList.Empty}))}), LList.consX(new Object[]{start, LList.consX(new Object[]{end, LList.consX(new Object[]{step, LList.Empty})})}))}), LList.Empty))}), LList.Empty)});
    }

    static Object lambda21$V(Object condition, Object body, Object[] argsArray) {
        LList rest = LList.makeList(argsArray, 0);
        return Quote.append$V(new Object[]{Lit119, Pair.make(Quote.append$V(new Object[]{Lit120, Pair.make(Lit121, Pair.make(Quote.append$V(new Object[]{Lit122, Pair.make(Quote.append$V(new Object[]{Lit123, LList.consX(new Object[]{condition, Pair.make(Quote.append$V(new Object[]{Lit124, Pair.make(Quote.append$V(new Object[]{Lit125, LList.consX(new Object[]{body, rest})}), Lit126)}), Lit127)})}), LList.Empty)}), LList.Empty))}), LList.Empty)});
    }

    public static Object callComponentMethod(Object component$Mnname, Object method$Mnname, Object arglist, Object typelist) throws Throwable {
        Object result;
        Object coerced$Mnargs = coerceArgs(method$Mnname, arglist, typelist);
        if (isAllCoercible(coerced$Mnargs) != Boolean.FALSE) {
            Apply apply = Scheme.apply;
            Invoke invoke = Invoke.invoke;
            Object[] objArr = new Object[2];
            try {
                objArr[0] = lookupInCurrentFormEnvironment((Symbol) component$Mnname);
                objArr[1] = LList.consX(new Object[]{method$Mnname, Quote.append$V(new Object[]{coerced$Mnargs, LList.Empty})});
                result = apply.apply2(invoke, LList.consX(objArr));
            } catch (ClassCastException e) {
                throw new WrongType(e, "lookup-in-current-form-environment", 0, component$Mnname);
            }
        } else {
            result = generateRuntimeTypeError(method$Mnname, arglist);
        }
        return sanitizeComponentData(result);
    }

    public static Object callComponentTypeMethod(Object possible$Mncomponent, Object component$Mntype, Object method$Mnname, Object arglist, Object typelist) throws Throwable {
        Object result;
        Object coerced$Mnargs = coerceArgs(method$Mnname, arglist, lists.cdr.apply1(typelist));
        Object component$Mnvalue = coerceToComponentOfType(possible$Mncomponent, component$Mntype);
        if (!(component$Mnvalue instanceof Component)) {
            return generateRuntimeTypeError(method$Mnname, LList.list1(getDisplayRepresentation(possible$Mncomponent)));
        }
        if (isAllCoercible(coerced$Mnargs) != Boolean.FALSE) {
            result = Scheme.apply.apply2(Invoke.invoke, LList.consX(new Object[]{component$Mnvalue, LList.consX(new Object[]{method$Mnname, Quote.append$V(new Object[]{coerced$Mnargs, LList.Empty})})}));
        } else {
            result = generateRuntimeTypeError(method$Mnname, arglist);
        }
        return sanitizeComponentData(result);
    }

    public static Object callYailPrimitive(Object prim, Object arglist, Object typelist, Object codeblocks$Mnname) {
        Object coerced$Mnargs = coerceArgs(codeblocks$Mnname, arglist, typelist);
        return isAllCoercible(coerced$Mnargs) != Boolean.FALSE ? Scheme.apply.apply2(prim, coerced$Mnargs) : generateRuntimeTypeError(codeblocks$Mnname, arglist);
    }

    public static Object sanitizeComponentData(Object data) {
        if (!strings.isString(data) && isYailList(data) == Boolean.FALSE) {
            if (lists.isList(data)) {
                return kawaList$To$YailList(data);
            }
            if (data instanceof Collection) {
                try {
                    return javaCollection$To$YailList((Collection) data);
                } catch (ClassCastException e) {
                    throw new WrongType(e, "java-collection->yail-list", 0, data);
                }
            }
            return sanitizeAtomic(data);
        }
        return data;
    }

    public static Object javaCollection$To$YailList(Collection collection) {
        return kawaList$To$YailList(javaCollection$To$KawaList(collection));
    }

    public static Object javaCollection$To$KawaList(Collection collection) {
        Iterator iterator = collection.iterator();
        LList lListCons = LList.Empty;
        while (iterator.hasNext()) {
            lListCons = lists.cons(sanitizeComponentData(iterator.next()), lListCons);
        }
        try {
            return LList.reverseInPlace(lListCons);
        } catch (ClassCastException e) {
            throw new WrongType(e, "reverse!", 1, lListCons);
        }
    }

    public static Object sanitizeAtomic(Object arg) {
        if (arg == null || Values.empty == arg) {
            return null;
        }
        if (!numbers.isNumber(arg)) {
            return arg;
        }
        Numeric numericarg = Arithmetic.asNumeric(arg);
        return numericarg;
    }

    public static Object signalRuntimeError(Object message, Object error$Mntype) {
        throw new YailRuntimeError(message == null ? null : message.toString(), error$Mntype != null ? error$Mntype.toString() : null);
    }

    public static Object signalRuntimeFormError(Object function$Mnname, Object error$Mnnumber, Object message) {
        return Invoke.invoke.applyN(new Object[]{$Stthis$Mnform$St, "runtimeFormErrorOccurredEvent", function$Mnname, error$Mnnumber, message});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean yailNot(Object foo) {
        return ((foo != Boolean.FALSE ? 1 : 0) + 1) & 1;
    }

    public static Object callWithCoercedArgs(Object func, Object arglist, Object typelist, Object codeblocks$Mnname) {
        Object coerced$Mnargs = coerceArgs(codeblocks$Mnname, arglist, typelist);
        return isAllCoercible(coerced$Mnargs) != Boolean.FALSE ? Scheme.apply.apply2(func, coerced$Mnargs) : generateRuntimeTypeError(codeblocks$Mnname, arglist);
    }

    public static Object $PcSetAndCoerceProperty$Ex(Object comp, Object prop$Mnname, Object property$Mnvalue, Object property$Mntype) {
        androidLog(Format.formatToString(0, "coercing for setting property ~A -- value ~A to type ~A", prop$Mnname, property$Mnvalue, property$Mntype));
        Object coerced$Mnarg = coerceArg(property$Mnvalue, property$Mntype);
        androidLog(Format.formatToString(0, "coerced property value was: ~A ", coerced$Mnarg));
        return isAllCoercible(LList.list1(coerced$Mnarg)) != Boolean.FALSE ? Invoke.invoke.apply3(comp, prop$Mnname, coerced$Mnarg) : generateRuntimeTypeError(prop$Mnname, LList.list1(property$Mnvalue));
    }

    public static Object $PcSetSubformLayoutProperty$Ex(Object layout, Object prop$Mnname, Object value) {
        return Invoke.invoke.apply3(layout, prop$Mnname, value);
    }

    public static Object generateRuntimeTypeError(Object proc$Mnname, Object arglist) {
        androidLog(Format.formatToString(0, "arglist is: ~A ", arglist));
        Object string$Mnname = coerceToString(proc$Mnname);
        Object[] objArr = new Object[4];
        objArr[0] = "The operation ";
        objArr[1] = string$Mnname;
        Object[] objArr2 = new Object[2];
        objArr2[0] = " cannot accept the argument~P: ";
        try {
            objArr2[1] = Integer.valueOf(lists.length((LList) arglist));
            objArr[2] = Format.formatToString(0, objArr2);
            objArr[3] = showArglistNoParens(arglist);
            return signalRuntimeError(strings.stringAppend(objArr), strings.stringAppend("Bad arguments to ", string$Mnname));
        } catch (ClassCastException e) {
            throw new WrongType(e, "length", 1, arglist);
        }
    }

    public static Object showArglistNoParens(Object args) throws Throwable {
        Object objMake = LList.Empty;
        Object arg0 = args;
        while (arg0 != LList.Empty) {
            try {
                Pair arg02 = (Pair) arg0;
                Object arg03 = arg02.getCdr();
                objMake = Pair.make(getDisplayRepresentation(arg02.getCar()), objMake);
                arg0 = arg03;
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, arg0);
            }
        }
        LList elements = LList.reverseInPlace(objMake);
        Object objMake2 = LList.Empty;
        Object arg04 = elements;
        while (arg04 != LList.Empty) {
            try {
                Pair arg05 = (Pair) arg04;
                Object arg06 = arg05.getCdr();
                Object s = arg05.getCar();
                objMake2 = Pair.make(strings.stringAppend("[", s, "]"), objMake2);
                arg04 = arg06;
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "arg0", -2, arg04);
            }
        }
        Object objReverseInPlace = LList.reverseInPlace(objMake2);
        Object objStringAppend = "";
        while (!lists.isNull(objReverseInPlace)) {
            objStringAppend = strings.stringAppend(objStringAppend, ", ", lists.car.apply1(objReverseInPlace));
            Object rest$Mnelements = lists.cdr.apply1(objReverseInPlace);
            objReverseInPlace = rest$Mnelements;
        }
        return objStringAppend;
    }

    public static Object coerceArgs(Object procedure$Mnname, Object arglist, Object typelist) {
        if (lists.isNull(typelist)) {
            return lists.isNull(arglist) ? arglist : signalRuntimeError(strings.stringAppend("The procedure ", procedure$Mnname, " expects no arguments, but it was called with the arguments: ", showArglistNoParens(arglist)), strings.stringAppend("Wrong number of arguments for", procedure$Mnname));
        }
        try {
            try {
                if (lists.length((LList) arglist) != lists.length((LList) typelist)) {
                    return signalRuntimeError(strings.stringAppend("The arguments ", showArglistNoParens(arglist), " are the wrong number of arguments for ", getDisplayRepresentation(procedure$Mnname)), strings.stringAppend("Wrong number of arguments for", getDisplayRepresentation(procedure$Mnname)));
                }
                Object objMake = LList.Empty;
                Object arg0 = arglist;
                Object obj = typelist;
                while (arg0 != LList.Empty && obj != LList.Empty) {
                    try {
                        Pair arg02 = (Pair) arg0;
                        try {
                            Pair arg1 = (Pair) obj;
                            Object arg03 = arg02.getCdr();
                            Object arg12 = arg1.getCdr();
                            objMake = Pair.make(coerceArg(arg02.getCar(), arg1.getCar()), objMake);
                            obj = arg12;
                            arg0 = arg03;
                        } catch (ClassCastException e) {
                            throw new WrongType(e, "arg1", -2, obj);
                        }
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "arg0", -2, arg0);
                    }
                }
                return LList.reverseInPlace(objMake);
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "length", 1, typelist);
            }
        } catch (ClassCastException e4) {
            throw new WrongType(e4, "length", 1, arglist);
        }
    }

    public static Object coerceArg(Object arg, Object type) {
        Object arg2 = sanitizeAtomic(arg);
        if (IsEqual.apply(type, Lit4)) {
            return coerceToNumber(arg2);
        }
        if (IsEqual.apply(type, Lit5)) {
            return coerceToText(arg2);
        }
        if (IsEqual.apply(type, Lit6)) {
            return coerceToBoolean(arg2);
        }
        if (IsEqual.apply(type, Lit7)) {
            return coerceToYailList(arg2);
        }
        if (IsEqual.apply(type, Lit8)) {
            return coerceToInstant(arg2);
        }
        if (IsEqual.apply(type, Lit9)) {
            return coerceToComponent(arg2);
        }
        return !IsEqual.apply(type, Lit10) ? coerceToComponentOfType(arg2, type) : arg2;
    }

    public static Object coerceToText(Object arg) {
        return arg == null ? Lit2 : coerceToString(arg);
    }

    public static Object coerceToInstant(Object arg) {
        return arg instanceof Calendar ? arg : Lit2;
    }

    public static Object coerceToComponent(Object arg) {
        if (!strings.isString(arg)) {
            return arg instanceof Component ? arg : misc.isSymbol(arg) ? lookupComponent(arg) : Lit2;
        }
        if (strings.isString$Eq(arg, "")) {
            return null;
        }
        try {
            return lookupComponent(misc.string$To$Symbol((CharSequence) arg));
        } catch (ClassCastException e) {
            throw new WrongType(e, "string->symbol", 1, arg);
        }
    }

    public static Object coerceToComponentOfType(Object arg, Object type) {
        Object component = coerceToComponent(arg);
        return (component == Lit2 || Scheme.apply.apply2(Scheme.instanceOf, LList.list2(arg, type$To$Class(type))) == Boolean.FALSE) ? Lit2 : component;
    }

    public static Object type$To$Class(Object type$Mnname) {
        return type$Mnname == Lit11 ? Lit12 : type$Mnname;
    }

    public static Object coerceToNumber(Object arg) {
        if (!numbers.isNumber(arg)) {
            if (!strings.isString(arg)) {
                return Lit2;
            }
            Object x = paddedString$To$Number(arg);
            if (x == Boolean.FALSE) {
                x = Lit2;
            }
            return x;
        }
        return arg;
    }

    public static Object coerceToString(Object arg) {
        frame0 frame0Var = new frame0();
        frame0Var.arg = arg;
        if (frame0Var.arg == null) {
            return "*nothing*";
        }
        if (strings.isString(frame0Var.arg)) {
            return frame0Var.arg;
        }
        if (numbers.isNumber(frame0Var.arg)) {
            return appinventorNumber$To$String(frame0Var.arg);
        }
        if (misc.isBoolean(frame0Var.arg)) {
            return boolean$To$String(frame0Var.arg);
        }
        if (isYailList(frame0Var.arg) != Boolean.FALSE) {
            return coerceToString(yailList$To$KawaList(frame0Var.arg));
        }
        if (lists.isList(frame0Var.arg)) {
            if (Form.getActiveForm().ShowListsAsJson()) {
                Object arg0 = frame0Var.arg;
                Object objMake = LList.Empty;
                while (arg0 != LList.Empty) {
                    try {
                        Pair arg02 = (Pair) arg0;
                        Object arg03 = arg02.getCdr();
                        objMake = Pair.make(((Procedure) get$Mnjson$Mndisplay$Mnrepresentation).apply1(arg02.getCar()), objMake);
                        arg0 = arg03;
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "arg0", -2, arg0);
                    }
                }
                LList pieces = LList.reverseInPlace(objMake);
                return strings.stringAppend("[", joinStrings(pieces, ", "), "]");
            }
            Object arg04 = frame0Var.arg;
            Object objMake2 = LList.Empty;
            while (arg04 != LList.Empty) {
                try {
                    Pair arg05 = (Pair) arg04;
                    Object arg06 = arg05.getCdr();
                    objMake2 = Pair.make(coerceToString(arg05.getCar()), objMake2);
                    arg04 = arg06;
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "arg0", -2, arg04);
                }
            }
            frame0Var.pieces = LList.reverseInPlace(objMake2);
            return ports.callWithOutputString(frame0Var.lambda$Fn2);
        }
        return ports.callWithOutputString(frame0Var.lambda$Fn3);
    }

    /* JADX INFO: compiled from: runtime5596717543335049868.scm */
    public class frame0 extends ModuleBody {
        Object arg;
        final ModuleMethod lambda$Fn2;
        final ModuleMethod lambda$Fn3;
        LList pieces;

        public frame0() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 2, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:1286");
            this.lambda$Fn2 = moduleMethod;
            ModuleMethod moduleMethod2 = new ModuleMethod(this, 3, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod2.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:1287");
            this.lambda$Fn3 = moduleMethod2;
        }

        void lambda2(Object port) {
            ports.display(this.pieces, port);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 2:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 3:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                default:
                    return super.match1(moduleMethod, obj, callContext);
            }
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            switch (moduleMethod.selector) {
                case 2:
                    lambda2(obj);
                    return Values.empty;
                case 3:
                    lambda3(obj);
                    return Values.empty;
                default:
                    return super.apply1(moduleMethod, obj);
            }
        }

        void lambda3(Object port) {
            ports.display(this.arg, port);
        }
    }

    public static Object getDisplayRepresentation(Object arg) {
        return Form.getActiveForm().ShowListsAsJson() ? ((Procedure) get$Mnjson$Mndisplay$Mnrepresentation).apply1(arg) : ((Procedure) get$Mnoriginal$Mndisplay$Mnrepresentation).apply1(arg);
    }

    static Object lambda4(Object arg) {
        frame1 frame1Var = new frame1();
        frame1Var.arg = arg;
        if (Scheme.numEqu.apply2(frame1Var.arg, Lit13) != Boolean.FALSE) {
            return "+infinity";
        }
        if (Scheme.numEqu.apply2(frame1Var.arg, Lit14) != Boolean.FALSE) {
            return "-infinity";
        }
        if (frame1Var.arg == null) {
            return "*nothing*";
        }
        if (misc.isSymbol(frame1Var.arg)) {
            Object obj = frame1Var.arg;
            try {
                return ((Symbol) obj).toString();
            } catch (ClassCastException e) {
                throw new WrongType(e, "symbol->string", 1, obj);
            }
        }
        if (strings.isString(frame1Var.arg)) {
            if (strings.isString$Eq(frame1Var.arg, "")) {
                return "*empty-string*";
            }
            return frame1Var.arg;
        }
        if (numbers.isNumber(frame1Var.arg)) {
            return appinventorNumber$To$String(frame1Var.arg);
        }
        if (misc.isBoolean(frame1Var.arg)) {
            return boolean$To$String(frame1Var.arg);
        }
        if (isYailList(frame1Var.arg) != Boolean.FALSE) {
            return getDisplayRepresentation(yailList$To$KawaList(frame1Var.arg));
        }
        if (lists.isList(frame1Var.arg)) {
            Object arg0 = frame1Var.arg;
            Object objMake = LList.Empty;
            while (arg0 != LList.Empty) {
                try {
                    Pair arg02 = (Pair) arg0;
                    Object arg03 = arg02.getCdr();
                    objMake = Pair.make(getDisplayRepresentation(arg02.getCar()), objMake);
                    arg0 = arg03;
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "arg0", -2, arg0);
                }
            }
            frame1Var.pieces = LList.reverseInPlace(objMake);
            return ports.callWithOutputString(frame1Var.lambda$Fn5);
        }
        return ports.callWithOutputString(frame1Var.lambda$Fn6);
    }

    /* JADX INFO: compiled from: runtime5596717543335049868.scm */
    public class frame1 extends ModuleBody {
        Object arg;
        final ModuleMethod lambda$Fn5;
        final ModuleMethod lambda$Fn6;
        LList pieces;

        public frame1() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 4, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:1320");
            this.lambda$Fn5 = moduleMethod;
            ModuleMethod moduleMethod2 = new ModuleMethod(this, 5, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod2.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:1321");
            this.lambda$Fn6 = moduleMethod2;
        }

        void lambda5(Object port) {
            ports.display(this.pieces, port);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 4:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 5:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                default:
                    return super.match1(moduleMethod, obj, callContext);
            }
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            switch (moduleMethod.selector) {
                case 4:
                    lambda5(obj);
                    return Values.empty;
                case 5:
                    lambda6(obj);
                    return Values.empty;
                default:
                    return super.apply1(moduleMethod, obj);
            }
        }

        void lambda6(Object port) {
            ports.display(this.arg, port);
        }
    }

    static Object lambda7(Object arg) {
        frame2 frame2Var = new frame2();
        frame2Var.arg = arg;
        if (Scheme.numEqu.apply2(frame2Var.arg, Lit15) != Boolean.FALSE) {
            return "+infinity";
        }
        if (Scheme.numEqu.apply2(frame2Var.arg, Lit16) != Boolean.FALSE) {
            return "-infinity";
        }
        if (frame2Var.arg == null) {
            return "*nothing*";
        }
        if (misc.isSymbol(frame2Var.arg)) {
            Object obj = frame2Var.arg;
            try {
                return ((Symbol) obj).toString();
            } catch (ClassCastException e) {
                throw new WrongType(e, "symbol->string", 1, obj);
            }
        }
        if (strings.isString(frame2Var.arg)) {
            return strings.stringAppend("\"", frame2Var.arg, "\"");
        }
        if (numbers.isNumber(frame2Var.arg)) {
            return appinventorNumber$To$String(frame2Var.arg);
        }
        if (misc.isBoolean(frame2Var.arg)) {
            return boolean$To$String(frame2Var.arg);
        }
        if (isYailList(frame2Var.arg) != Boolean.FALSE) {
            return ((Procedure) get$Mnjson$Mndisplay$Mnrepresentation).apply1(yailList$To$KawaList(frame2Var.arg));
        }
        if (lists.isList(frame2Var.arg)) {
            Object arg0 = frame2Var.arg;
            Object objMake = LList.Empty;
            while (arg0 != LList.Empty) {
                try {
                    Pair arg02 = (Pair) arg0;
                    Object arg03 = arg02.getCdr();
                    objMake = Pair.make(((Procedure) get$Mnjson$Mndisplay$Mnrepresentation).apply1(arg02.getCar()), objMake);
                    arg0 = arg03;
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "arg0", -2, arg0);
                }
            }
            LList pieces = LList.reverseInPlace(objMake);
            return strings.stringAppend("[", joinStrings(pieces, ", "), "]");
        }
        return ports.callWithOutputString(frame2Var.lambda$Fn8);
    }

    /* JADX INFO: compiled from: runtime5596717543335049868.scm */
    public class frame2 extends ModuleBody {
        Object arg;
        final ModuleMethod lambda$Fn8;

        public frame2() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 6, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:1341");
            this.lambda$Fn8 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            if (moduleMethod.selector != 6) {
                return super.apply1(moduleMethod, obj);
            }
            lambda8(obj);
            return Values.empty;
        }

        void lambda8(Object port) {
            ports.display(this.arg, port);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 6) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
    }

    public static Object joinStrings(Object strings, Object separator) {
        frame3 frame3Var = new frame3();
        frame3Var.separator = separator;
        return lists.isNull(strings) ? "" : lists.isNull(lists.cdr.apply1(strings)) ? lists.car.apply1(strings) : Scheme.apply.apply2(strings.string$Mnappend, lists.cons(lists.car.apply1(strings), frame3Var.lambda9recur(lists.cdr.apply1(strings))));
    }

    /* JADX INFO: compiled from: runtime5596717543335049868.scm */
    public class frame3 extends ModuleBody {
        Object separator;

        public Object lambda9recur(Object strs) {
            return lists.isNull(strs) ? LList.Empty : lists.cons(this.separator, lists.cons(lists.car.apply1(strs), lambda9recur(lists.cdr.apply1(strs))));
        }
    }

    public static Object stringReplace(Object original, Object replacement$Mntable) {
        if (lists.isNull(replacement$Mntable)) {
            return original;
        }
        return strings.isString$Eq(original, lists.caar.apply1(replacement$Mntable)) ? lists.cadar.apply1(replacement$Mntable) : stringReplace(original, lists.cdr.apply1(replacement$Mntable));
    }

    public static Object coerceToYailList(Object arg) {
        return isYailList(arg) != Boolean.FALSE ? arg : Lit2;
    }

    public static Object coerceToBoolean(Object arg) {
        return misc.isBoolean(arg) ? arg : Lit2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean isIsCoercible(Object x) {
        return ((x == Lit2 ? 1 : 0) + 1) & 1;
    }

    public static Object isAllCoercible(Object args) {
        if (lists.isNull(args)) {
            return Boolean.TRUE;
        }
        boolean x = isIsCoercible(lists.car.apply1(args));
        if (x) {
            return isAllCoercible(lists.cdr.apply1(args));
        }
        return x ? Boolean.TRUE : Boolean.FALSE;
    }

    public static String boolean$To$String(Object b) {
        return b != Boolean.FALSE ? "true" : "false";
    }

    public static Object paddedString$To$Number(Object s) {
        return numbers.string$To$Number(s.toString().trim());
    }

    public static String $StFormatInexact$St(Object n) {
        try {
            return YailNumberToString.format(((Number) n).doubleValue());
        } catch (ClassCastException e) {
            throw new WrongType(e, "com.google.appinventor.components.runtime.util.YailNumberToString.format(double)", 1, n);
        }
    }

    /* JADX INFO: compiled from: runtime5596717543335049868.scm */
    public class frame4 extends ModuleBody {
        final ModuleMethod lambda$Fn10;
        final ModuleMethod lambda$Fn9;
        Object n;

        public frame4() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 7, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:1418");
            this.lambda$Fn9 = moduleMethod;
            ModuleMethod moduleMethod2 = new ModuleMethod(this, 8, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod2.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:1426");
            this.lambda$Fn10 = moduleMethod2;
        }

        void lambda10(Object port) {
            ports.display(this.n, port);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 7:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 8:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                default:
                    return super.match1(moduleMethod, obj, callContext);
            }
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            switch (moduleMethod.selector) {
                case 7:
                    lambda10(obj);
                    return Values.empty;
                case 8:
                    lambda11(obj);
                    return Values.empty;
                default:
                    return super.apply1(moduleMethod, obj);
            }
        }

        void lambda11(Object port) {
            Object obj = this.n;
            try {
                ports.display(numbers.exact((Number) obj), port);
            } catch (ClassCastException e) {
                throw new WrongType(e, "exact", 1, obj);
            }
        }
    }

    public static Object appinventorNumber$To$String(Object n) {
        frame4 frame4Var = new frame4();
        frame4Var.n = n;
        if (!numbers.isReal(frame4Var.n)) {
            return ports.callWithOutputString(frame4Var.lambda$Fn9);
        }
        if (numbers.isInteger(frame4Var.n)) {
            return ports.callWithOutputString(frame4Var.lambda$Fn10);
        }
        if (numbers.isExact(frame4Var.n)) {
            Object obj = frame4Var.n;
            try {
                return appinventorNumber$To$String(Arithmetic.toInexact((Number) obj));
            } catch (ClassCastException e) {
                throw new WrongType(e, "exact->inexact", 1, obj);
            }
        }
        return $StFormatInexact$St(frame4Var.n);
    }

    public static Object isYailEqual(Object obj, Object obj2) {
        boolean zIsNull = lists.isNull(obj);
        if (!zIsNull ? !zIsNull : !lists.isNull(obj2)) {
            return Boolean.TRUE;
        }
        boolean zIsNull2 = lists.isNull(obj);
        if (!zIsNull2 ? !lists.isNull(obj2) : !zIsNull2) {
            return Boolean.FALSE;
        }
        int i = ((lists.isPair(obj) ? 1 : 0) + 1) & 1;
        if (i == 0 ? i != 0 : !lists.isPair(obj2)) {
            return isYailAtomicEqual(obj, obj2);
        }
        int i2 = ((lists.isPair(obj) ? 1 : 0) + 1) & 1;
        if (i2 == 0 ? !lists.isPair(obj2) : i2 != 0) {
            return Boolean.FALSE;
        }
        Object objIsYailEqual = isYailEqual(lists.car.apply1(obj), lists.car.apply1(obj2));
        if (objIsYailEqual == Boolean.FALSE) {
            return objIsYailEqual;
        }
        return isYailEqual(lists.cdr.apply1(obj), lists.cdr.apply1(obj2));
    }

    public static Object isYailAtomicEqual(Object x1, Object x2) {
        if (IsEqual.apply(x1, x2)) {
            return Boolean.TRUE;
        }
        Object nx1 = asNumber(x1);
        if (nx1 == Boolean.FALSE) {
            return nx1;
        }
        Object nx2 = asNumber(x2);
        return nx2 != Boolean.FALSE ? Scheme.numEqu.apply2(nx1, nx2) : nx2;
    }

    public static Object asNumber(Object x) {
        Object nx = coerceToNumber(x);
        return nx == Lit2 ? Boolean.FALSE : nx;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean isYailNotEqual(Object x1, Object x2) {
        return ((isYailEqual(x1, x2) != Boolean.FALSE ? 1 : 0) + 1) & 1;
    }

    public static Object processAndDelayed$V(Object[] argsArray) throws Throwable {
        for (Object objMakeList = LList.makeList(argsArray, 0); !lists.isNull(objMakeList); objMakeList = lists.cdr.apply1(objMakeList)) {
            Object conjunct = Scheme.applyToArgs.apply1(lists.car.apply1(objMakeList));
            Object coerced$Mnconjunct = coerceToBoolean(conjunct);
            if (!isIsCoercible(coerced$Mnconjunct)) {
                return signalRuntimeError(strings.stringAppend("The AND operation cannot accept the argument ", getDisplayRepresentation(conjunct), " because it is neither true nor false"), strings.stringAppend("Bad argument to AND" instanceof Object[] ? (Object[]) "Bad argument to AND" : new Object[]{"Bad argument to AND"}));
            }
            if (coerced$Mnconjunct == Boolean.FALSE) {
                return coerced$Mnconjunct;
            }
        }
        return Boolean.TRUE;
    }

    public static Object processOrDelayed$V(Object[] argsArray) throws Throwable {
        for (Object objMakeList = LList.makeList(argsArray, 0); !lists.isNull(objMakeList); objMakeList = lists.cdr.apply1(objMakeList)) {
            Object disjunct = Scheme.applyToArgs.apply1(lists.car.apply1(objMakeList));
            Object coerced$Mndisjunct = coerceToBoolean(disjunct);
            if (!isIsCoercible(coerced$Mndisjunct)) {
                return signalRuntimeError(strings.stringAppend("The OR operation cannot accept the argument ", getDisplayRepresentation(disjunct), " because it is neither true nor false"), strings.stringAppend("Bad argument to OR" instanceof Object[] ? (Object[]) "Bad argument to OR" : new Object[]{"Bad argument to OR"}));
            }
            if (coerced$Mndisjunct != Boolean.FALSE) {
                return coerced$Mndisjunct;
            }
        }
        return Boolean.FALSE;
    }

    public static Number yailFloor(Object x) {
        try {
            return Arithmetic.toExact(numbers.floor(LangObjType.coerceRealNum(x)));
        } catch (ClassCastException e) {
            throw new WrongType(e, "floor", 1, x);
        }
    }

    public static Number yailCeiling(Object x) {
        try {
            return Arithmetic.toExact(numbers.ceiling(LangObjType.coerceRealNum(x)));
        } catch (ClassCastException e) {
            throw new WrongType(e, "ceiling", 1, x);
        }
    }

    public static Number yailRound(Object x) {
        try {
            return Arithmetic.toExact(numbers.round(LangObjType.coerceRealNum(x)));
        } catch (ClassCastException e) {
            throw new WrongType(e, "round", 1, x);
        }
    }

    public static Object randomSetSeed(Object seed) {
        if (numbers.isNumber(seed)) {
            try {
                $Strandom$Mnnumber$Mngenerator$St.setSeed(((Number) seed).longValue());
                return Values.empty;
            } catch (ClassCastException e) {
                throw new WrongType(e, "java.util.Random.setSeed(long)", 2, seed);
            }
        }
        if (strings.isString(seed)) {
            return randomSetSeed(paddedString$To$Number(seed));
        }
        if (lists.isList(seed)) {
            return randomSetSeed(lists.car.apply1(seed));
        }
        if (Boolean.TRUE == seed) {
            return randomSetSeed(Lit17);
        }
        if (Boolean.FALSE == seed) {
            return randomSetSeed(Lit18);
        }
        return randomSetSeed(Lit18);
    }

    public static double randomFraction() {
        return $Strandom$Mnnumber$Mngenerator$St.nextDouble();
    }

    public static Object randomInteger(Object low, Object high) throws Throwable {
        try {
            RealNum low2 = numbers.ceiling(LangObjType.coerceRealNum(low));
            try {
                RealNum low3 = numbers.floor(LangObjType.coerceRealNum(high));
                while (Scheme.numGrt.apply2(low2, low3) != Boolean.FALSE) {
                    RealNum high2 = low2;
                    low2 = low3;
                    low3 = high2;
                }
                Object clow = ((Procedure) clip$Mnto$Mnjava$Mnint$Mnrange).apply1(low2);
                Object chigh = ((Procedure) clip$Mnto$Mnjava$Mnint$Mnrange).apply1(low3);
                AddOp addOp = AddOp.$Pl;
                Random random = $Strandom$Mnnumber$Mngenerator$St;
                Object objApply2 = AddOp.$Pl.apply2(Lit17, AddOp.$Mn.apply2(chigh, clow));
                try {
                    Object objApply22 = addOp.apply2(Integer.valueOf(random.nextInt(((Number) objApply2).intValue())), clow);
                    try {
                        return Arithmetic.toExact((Number) objApply22);
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "inexact->exact", 1, objApply22);
                    }
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "java.util.Random.nextInt(int)", 2, objApply2);
                }
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "floor", 1, high);
            }
        } catch (ClassCastException e4) {
            throw new WrongType(e4, "ceiling", 1, low);
        }
    }

    static Object lambda12(Object x) {
        return numbers.max(lowest, numbers.min(x, highest));
    }

    public static Object yailDivide(Object n, Object d) throws Throwable {
        Object objApply2 = Scheme.numEqu.apply2(d, Lit18);
        try {
            boolean x = ((Boolean) objApply2).booleanValue();
            if (!x ? x : Scheme.numEqu.apply2(n, Lit18) != Boolean.FALSE) {
                signalRuntimeFormError("Division", ERROR_DIVISION_BY_ZERO, n);
                return n;
            }
            if (Scheme.numEqu.apply2(d, Lit18) != Boolean.FALSE) {
                signalRuntimeFormError("Division", ERROR_DIVISION_BY_ZERO, n);
                Object objApply22 = DivideOp.$Sl.apply2(n, d);
                try {
                    return Arithmetic.toInexact((Number) objApply22);
                } catch (ClassCastException e) {
                    throw new WrongType(e, "exact->inexact", 1, objApply22);
                }
            }
            Object objApply23 = DivideOp.$Sl.apply2(n, d);
            try {
                return Arithmetic.toInexact((Number) objApply23);
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "exact->inexact", 1, objApply23);
            }
        } catch (ClassCastException e3) {
            throw new WrongType(e3, "x", -2, objApply2);
        }
    }

    public static Object degrees$To$RadiansInternal(Object degrees) {
        return DivideOp.$Sl.apply2(MultiplyOp.$St.apply2(degrees, Lit21), Lit22);
    }

    public static Object radians$To$DegreesInternal(Object radians) {
        return DivideOp.$Sl.apply2(MultiplyOp.$St.apply2(radians, Lit22), Lit21);
    }

    public static Object degrees$To$Radians(Object degrees) throws Throwable {
        Object rads = DivideOp.modulo.apply2(degrees$To$RadiansInternal(degrees), Lit23);
        if (Scheme.numGEq.apply2(rads, Lit21) == Boolean.FALSE) {
            return rads;
        }
        return AddOp.$Mn.apply2(rads, Lit24);
    }

    public static Object radians$To$Degrees(Object radians) {
        return DivideOp.modulo.apply2(radians$To$DegreesInternal(radians), Lit25);
    }

    public static double sinDegrees(Object degrees) {
        Object objDegrees$To$RadiansInternal = degrees$To$RadiansInternal(degrees);
        try {
            return numbers.sin(((Number) objDegrees$To$RadiansInternal).doubleValue());
        } catch (ClassCastException e) {
            throw new WrongType(e, "sin", 1, objDegrees$To$RadiansInternal);
        }
    }

    public static double cosDegrees(Object degrees) {
        Object objDegrees$To$RadiansInternal = degrees$To$RadiansInternal(degrees);
        try {
            return numbers.cos(((Number) objDegrees$To$RadiansInternal).doubleValue());
        } catch (ClassCastException e) {
            throw new WrongType(e, "cos", 1, objDegrees$To$RadiansInternal);
        }
    }

    public static double tanDegrees(Object degrees) {
        Object objDegrees$To$RadiansInternal = degrees$To$RadiansInternal(degrees);
        try {
            return numbers.tan(((Number) objDegrees$To$RadiansInternal).doubleValue());
        } catch (ClassCastException e) {
            throw new WrongType(e, "tan", 1, objDegrees$To$RadiansInternal);
        }
    }

    public static Object asinDegrees(Object y) {
        try {
            return radians$To$DegreesInternal(Double.valueOf(numbers.asin(((Number) y).doubleValue())));
        } catch (ClassCastException e) {
            throw new WrongType(e, "asin", 1, y);
        }
    }

    public static Object acosDegrees(Object y) {
        try {
            return radians$To$DegreesInternal(Double.valueOf(numbers.acos(((Number) y).doubleValue())));
        } catch (ClassCastException e) {
            throw new WrongType(e, "acos", 1, y);
        }
    }

    public static Object atanDegrees(Object ratio) {
        return radians$To$DegreesInternal(numbers.atan.apply1(ratio));
    }

    public static Object atan2Degrees(Object y, Object x) {
        return radians$To$DegreesInternal(numbers.atan.apply2(y, x));
    }

    public static String stringToUpperCase(Object s) {
        return s.toString().toUpperCase();
    }

    public static String stringToLowerCase(Object s) {
        return s.toString().toLowerCase();
    }

    public static Object formatAsDecimal(Object number, Object places) {
        if (Scheme.numEqu.apply2(places, Lit18) != Boolean.FALSE) {
            return yailRound(number);
        }
        boolean x = numbers.isInteger(places);
        if (!x ? !x : Scheme.numGrt.apply2(places, Lit18) == Boolean.FALSE) {
            return Format.formatToString(0, strings.stringAppend("~,", appinventorNumber$To$String(places), "f"), number);
        }
        return signalRuntimeError(strings.stringAppend("format-as-decimal was called with ", getDisplayRepresentation(places), " as the number of decimal places.  This number must be a non-negative integer."), strings.stringAppend("Bad number of decimal places for format as decimal" instanceof Object[] ? (Object[]) "Bad number of decimal places for format as decimal" : new Object[]{"Bad number of decimal places for format as decimal"}));
    }

    public static Boolean isIsNumber(Object arg) {
        boolean x;
        boolean x2 = numbers.isNumber(arg);
        return (!x2 ? !(!(x = strings.isString(arg)) ? x : paddedString$To$Number(arg) != Boolean.FALSE) : x2) ? Boolean.FALSE : Boolean.TRUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean isIsBase10(Object arg) {
        try {
            boolean x = Pattern.matches("[0123456789]*", (CharSequence) arg);
            if (x) {
                return ((isStringEmpty(arg) != Boolean.FALSE ? 1 : 0) + 1) & 1;
            }
            return x;
        } catch (ClassCastException e) {
            throw new WrongType(e, "java.util.regex.Pattern.matches(java.lang.String,java.lang.CharSequence)", 2, arg);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean isIsHexadecimal(Object arg) {
        try {
            boolean x = Pattern.matches("[0-9a-fA-F]*", (CharSequence) arg);
            if (x) {
                return ((isStringEmpty(arg) != Boolean.FALSE ? 1 : 0) + 1) & 1;
            }
            return x;
        } catch (ClassCastException e) {
            throw new WrongType(e, "java.util.regex.Pattern.matches(java.lang.String,java.lang.CharSequence)", 2, arg);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean isIsBinary(Object arg) {
        try {
            boolean x = Pattern.matches("[01]*", (CharSequence) arg);
            if (x) {
                return ((isStringEmpty(arg) != Boolean.FALSE ? 1 : 0) + 1) & 1;
            }
            return x;
        } catch (ClassCastException e) {
            throw new WrongType(e, "java.util.regex.Pattern.matches(java.lang.String,java.lang.CharSequence)", 2, arg);
        }
    }

    public static Object mathConvertDecHex(Object x) {
        if (!isIsBase10(x)) {
            return signalRuntimeError(Format.formatToString(0, "Convert base 10 to hex: '~A' is not a positive integer", getDisplayRepresentation(x)), "Argument is not a positive integer");
        }
        try {
            Object objString$To$Number = numbers.string$To$Number((CharSequence) x);
            try {
                return stringToUpperCase(numbers.number$To$String((Number) objString$To$Number, 16));
            } catch (ClassCastException e) {
                throw new WrongType(e, "number->string", 1, objString$To$Number);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "string->number", 1, x);
        }
    }

    public static Object mathConvertHexDec(Object x) {
        return isIsHexadecimal(x) ? numbers.string$To$Number(stringToUpperCase(x), 16) : signalRuntimeError(Format.formatToString(0, "Convert hex to base 10: '~A' is not a hexadecimal number", getDisplayRepresentation(x)), "Invalid hexadecimal number");
    }

    public static Object mathConvertBinDec(Object x) {
        if (!isIsBinary(x)) {
            return signalRuntimeError(Format.formatToString(0, "Convert binary to base 10: '~A' is not a  binary number", getDisplayRepresentation(x)), "Invalid binary number");
        }
        try {
            return numbers.string$To$Number((CharSequence) x, 2);
        } catch (ClassCastException e) {
            throw new WrongType(e, "string->number", 1, x);
        }
    }

    public static Object mathConvertDecBin(Object x) {
        if (!isIsBase10(x)) {
            return signalRuntimeError(Format.formatToString(0, "Convert base 10 to binary: '~A' is not a positive integer", getDisplayRepresentation(x)), "Argument is not a positive integer");
        }
        try {
            return patchedNumber$To$StringBinary(numbers.string$To$Number((CharSequence) x));
        } catch (ClassCastException e) {
            throw new WrongType(e, "string->number", 1, x);
        }
    }

    public static Object patchedNumber$To$StringBinary(Object x) {
        try {
            if (Scheme.numLss.apply2(numbers.abs((Number) x), Lit26) == Boolean.FALSE) {
                return alternateNumber$To$StringBinary(x);
            }
            try {
                return numbers.number$To$String((Number) x, 2);
            } catch (ClassCastException e) {
                throw new WrongType(e, "number->string", 1, x);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "abs", 1, x);
        }
    }

    public static Object alternateNumber$To$StringBinary(Object x) {
        try {
            Number numberAbs = numbers.abs((Number) x);
            try {
                RealNum clean$Mnx = numbers.floor(LangObjType.coerceRealNum(numberAbs));
                Object converted$Mnclean$Mnx = internalBinaryConvert(clean$Mnx);
                return clean$Mnx.doubleValue() >= 0.0d ? converted$Mnclean$Mnx : strings.stringAppend("-", converted$Mnclean$Mnx);
            } catch (ClassCastException e) {
                throw new WrongType(e, "floor", 1, numberAbs);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "abs", 1, x);
        }
    }

    public static Object internalBinaryConvert(Object x) {
        return Scheme.numEqu.apply2(x, Lit18) != Boolean.FALSE ? "0" : Scheme.numEqu.apply2(x, Lit17) != Boolean.FALSE ? "1" : strings.stringAppend(internalBinaryConvert(DivideOp.quotient.apply2(x, Lit19)), internalBinaryConvert(DivideOp.remainder.apply2(x, Lit19)));
    }

    public static Object isYailList(Object x) {
        Object x2 = isYailListCandidate(x);
        return x2 != Boolean.FALSE ? x instanceof YailList ? Boolean.TRUE : Boolean.FALSE : x2;
    }

    public static Object isYailListCandidate(Object x) {
        boolean x2 = lists.isPair(x);
        return x2 ? IsEqual.apply(lists.car.apply1(x), Lit27) ? Boolean.TRUE : Boolean.FALSE : x2 ? Boolean.TRUE : Boolean.FALSE;
    }

    public static Object yailListContents(Object yail$Mnlist) {
        return lists.cdr.apply1(yail$Mnlist);
    }

    public static void setYailListContents$Ex(Object yail$Mnlist, Object contents) {
        try {
            ((Pair) yail$Mnlist).setCdr(contents);
        } catch (ClassCastException e) {
            throw new WrongType(e, "set-cdr!", 1, yail$Mnlist);
        }
    }

    public static Object insertYailListHeader(Object x) {
        return Invoke.invokeStatic.apply3(YailList, Lit28, x);
    }

    public static Object kawaList$To$YailList(Object x) {
        if (lists.isNull(x)) {
            return new YailList();
        }
        if (!lists.isPair(x)) {
            return sanitizeAtomic(x);
        }
        if (isYailList(x) == Boolean.FALSE) {
            Object objMake = LList.Empty;
            Object arg0 = x;
            while (arg0 != LList.Empty) {
                try {
                    Pair arg02 = (Pair) arg0;
                    Object arg03 = arg02.getCdr();
                    objMake = Pair.make(kawaList$To$YailList(arg02.getCar()), objMake);
                    arg0 = arg03;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "arg0", -2, arg0);
                }
            }
            return YailList.makeList((List) LList.reverseInPlace(objMake));
        }
        return x;
    }

    public static Object yailList$To$KawaList(Object data) {
        if (isYailList(data) == Boolean.FALSE) {
            return data;
        }
        Object arg0 = yailListContents(data);
        Object objMake = LList.Empty;
        while (arg0 != LList.Empty) {
            try {
                Pair arg02 = (Pair) arg0;
                Object arg03 = arg02.getCdr();
                objMake = Pair.make(yailList$To$KawaList(arg02.getCar()), objMake);
                arg0 = arg03;
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, arg0);
            }
        }
        return LList.reverseInPlace(objMake);
    }

    public static Object isYailListEmpty(Object x) {
        Object x2 = isYailList(x);
        return x2 != Boolean.FALSE ? lists.isNull(yailListContents(x)) ? Boolean.TRUE : Boolean.FALSE : x2;
    }

    public static YailList makeYailList$V(Object[] argsArray) {
        LList args = LList.makeList(argsArray, 0);
        return YailList.makeList((List) args);
    }

    public static Object yailListCopy(Object yl) {
        if (isYailListEmpty(yl) != Boolean.FALSE) {
            return new YailList();
        }
        if (lists.isPair(yl)) {
            Object arg0 = yailListContents(yl);
            Object objMake = LList.Empty;
            while (arg0 != LList.Empty) {
                try {
                    Pair arg02 = (Pair) arg0;
                    Object arg03 = arg02.getCdr();
                    objMake = Pair.make(yailListCopy(arg02.getCar()), objMake);
                    arg0 = arg03;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "arg0", -2, arg0);
                }
            }
            return YailList.makeList((List) LList.reverseInPlace(objMake));
        }
        return yl;
    }

    public static Object yailListToCsvTable(Object yl) throws Throwable {
        if (isYailList(yl) == Boolean.FALSE) {
            return signalRuntimeError("Argument value to \"list to csv table\" must be a list", "Expecting list");
        }
        Apply apply = Scheme.apply;
        ModuleMethod moduleMethod = make$Mnyail$Mnlist;
        Object arg0 = yailListContents(yl);
        Object objMake = LList.Empty;
        while (arg0 != LList.Empty) {
            try {
                Pair arg02 = (Pair) arg0;
                Object arg03 = arg02.getCdr();
                objMake = Pair.make(convertToStringsForCsv(arg02.getCar()), objMake);
                arg0 = arg03;
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, arg0);
            }
        }
        Object objApply2 = apply.apply2(moduleMethod, LList.reverseInPlace(objMake));
        try {
            return CsvUtil.toCsvTable((YailList) objApply2);
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "com.google.appinventor.components.runtime.util.CsvUtil.toCsvTable(com.google.appinventor.components.runtime.util.YailList)", 1, objApply2);
        }
    }

    public static Object yailListToCsvRow(Object yl) {
        if (isYailList(yl) == Boolean.FALSE) {
            return signalRuntimeError("Argument value to \"list to csv row\" must be a list", "Expecting list");
        }
        Object objConvertToStringsForCsv = convertToStringsForCsv(yl);
        try {
            return CsvUtil.toCsvRow((YailList) objConvertToStringsForCsv);
        } catch (ClassCastException e) {
            throw new WrongType(e, "com.google.appinventor.components.runtime.util.CsvUtil.toCsvRow(com.google.appinventor.components.runtime.util.YailList)", 1, objConvertToStringsForCsv);
        }
    }

    public static Object convertToStringsForCsv(Object yl) {
        if (isYailListEmpty(yl) == Boolean.FALSE) {
            if (isYailList(yl) == Boolean.FALSE) {
                return makeYailList$V(new Object[]{yl});
            }
            Apply apply = Scheme.apply;
            ModuleMethod moduleMethod = make$Mnyail$Mnlist;
            Object arg0 = yailListContents(yl);
            Object objMake = LList.Empty;
            while (arg0 != LList.Empty) {
                try {
                    Pair arg02 = (Pair) arg0;
                    Object arg03 = arg02.getCdr();
                    objMake = Pair.make(coerceToString(arg02.getCar()), objMake);
                    arg0 = arg03;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "arg0", -2, arg0);
                }
            }
            return apply.apply2(moduleMethod, LList.reverseInPlace(objMake));
        }
        return yl;
    }

    public static Object yailListFromCsvTable(Object str) {
        String string;
        if (str == null) {
            string = null;
        } else {
            try {
                string = str.toString();
            } catch (Exception exception) {
                return signalRuntimeError("Cannot parse text argument to \"list from csv table\" as a CSV-formatted table", exception.getMessage());
            }
        }
        return CsvUtil.fromCsvTable(string);
    }

    public static Object yailListFromCsvRow(Object str) {
        String string;
        if (str == null) {
            string = null;
        } else {
            try {
                string = str.toString();
            } catch (Exception exception) {
                return signalRuntimeError("Cannot parse text argument to \"list from csv row\" as CSV-formatted row", exception.getMessage());
            }
        }
        return CsvUtil.fromCsvRow(string);
    }

    public static int yailListLength(Object yail$Mnlist) {
        Object objYailListContents = yailListContents(yail$Mnlist);
        try {
            return lists.length((LList) objYailListContents);
        } catch (ClassCastException e) {
            throw new WrongType(e, "length", 1, objYailListContents);
        }
    }

    public static Object yailListIndex(Object object, Object yail$Mnlist) throws Throwable {
        Object objApply2 = Lit17;
        for (Object objYailListContents = yailListContents(yail$Mnlist); !lists.isNull(objYailListContents); objYailListContents = lists.cdr.apply1(objYailListContents)) {
            if (isYailEqual(object, lists.car.apply1(objYailListContents)) == Boolean.FALSE) {
                objApply2 = AddOp.$Pl.apply2(objApply2, Lit17);
            } else {
                return objApply2;
            }
        }
        return Lit18;
    }

    public static Object yailListGetItem(Object yail$Mnlist, Object index) throws Throwable {
        if (Scheme.numLss.apply2(index, Lit17) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Select list item: Attempt to get item number ~A, of the list ~A.  The minimum valid item number is 1.", index, getDisplayRepresentation(yail$Mnlist)), "List index smaller than 1");
        }
        int len = yailListLength(yail$Mnlist);
        if (Scheme.numGrt.apply2(index, Integer.valueOf(len)) != Boolean.FALSE) {
            return signalRuntimeError(Format.formatToString(0, "Select list item: Attempt to get item number ~A of a list of length ~A: ~A", index, Integer.valueOf(len), getDisplayRepresentation(yail$Mnlist)), "Select list item: List index too large");
        }
        Object objYailListContents = yailListContents(yail$Mnlist);
        Object objApply2 = AddOp.$Mn.apply2(index, Lit17);
        try {
            return lists.listRef(objYailListContents, ((Number) objApply2).intValue());
        } catch (ClassCastException e) {
            throw new WrongType(e, "list-ref", 2, objApply2);
        }
    }

    public static void yailListSetItem$Ex(Object yail$Mnlist, Object index, Object value) throws Throwable {
        if (Scheme.numLss.apply2(index, Lit17) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Replace list item: Attempt to replace item number ~A of the list ~A.  The minimum valid item number is 1.", index, getDisplayRepresentation(yail$Mnlist)), "List index smaller than 1");
        }
        int len = yailListLength(yail$Mnlist);
        if (Scheme.numGrt.apply2(index, Integer.valueOf(len)) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Replace list item: Attempt to replace item number ~A of a list of length ~A: ~A", index, Integer.valueOf(len), getDisplayRepresentation(yail$Mnlist)), "List index too large");
        }
        Object objYailListContents = yailListContents(yail$Mnlist);
        Object objApply2 = AddOp.$Mn.apply2(index, Lit17);
        try {
            Object objListTail = lists.listTail(objYailListContents, ((Number) objApply2).intValue());
            try {
                ((Pair) objListTail).setCar(value);
            } catch (ClassCastException e) {
                throw new WrongType(e, "set-car!", 1, objListTail);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "list-tail", 2, objApply2);
        }
    }

    public static void yailListRemoveItem$Ex(Object yail$Mnlist, Object index) throws Throwable {
        Object index2 = coerceToNumber(index);
        if (index2 == Lit2) {
            signalRuntimeError(Format.formatToString(0, "Remove list item: index -- ~A -- is not a number", getDisplayRepresentation(index)), "Bad list index");
        }
        if (isYailListEmpty(yail$Mnlist) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Remove list item: Attempt to remove item ~A of an empty list", getDisplayRepresentation(index)), "Invalid list operation");
        }
        if (Scheme.numLss.apply2(index2, Lit17) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Remove list item: Attempt to remove item ~A of the list ~A.  The minimum valid item number is 1.", index2, getDisplayRepresentation(yail$Mnlist)), "List index smaller than 1");
        }
        int len = yailListLength(yail$Mnlist);
        if (Scheme.numGrt.apply2(index2, Integer.valueOf(len)) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Remove list item: Attempt to remove item ~A of a list of length ~A: ~A", index2, Integer.valueOf(len), getDisplayRepresentation(yail$Mnlist)), "List index too large");
        }
        Object objApply2 = AddOp.$Mn.apply2(index2, Lit17);
        try {
            Object pair$Mnpointing$Mnto$Mndeletion = lists.listTail(yail$Mnlist, ((Number) objApply2).intValue());
            try {
                ((Pair) pair$Mnpointing$Mnto$Mndeletion).setCdr(lists.cddr.apply1(pair$Mnpointing$Mnto$Mndeletion));
            } catch (ClassCastException e) {
                throw new WrongType(e, "set-cdr!", 1, pair$Mnpointing$Mnto$Mndeletion);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "list-tail", 2, objApply2);
        }
    }

    public static void yailListInsertItem$Ex(Object yail$Mnlist, Object index, Object item) throws Throwable {
        Object index2 = coerceToNumber(index);
        if (index2 == Lit2) {
            signalRuntimeError(Format.formatToString(0, "Insert list item: index (~A) is not a number", getDisplayRepresentation(index)), "Bad list index");
        }
        if (Scheme.numLss.apply2(index2, Lit17) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Insert list item: Attempt to insert item ~A into the list ~A.  The minimum valid item number is 1.", index2, getDisplayRepresentation(yail$Mnlist)), "List index smaller than 1");
        }
        int len$Pl1 = yailListLength(yail$Mnlist) + 1;
        if (Scheme.numGrt.apply2(index2, Integer.valueOf(len$Pl1)) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Insert list item: Attempt to insert item ~A into the list ~A.  The maximum valid item number is ~A.", index2, getDisplayRepresentation(yail$Mnlist), Integer.valueOf(len$Pl1)), "List index too large");
        }
        Object contents = yailListContents(yail$Mnlist);
        if (Scheme.numEqu.apply2(index2, Lit17) != Boolean.FALSE) {
            setYailListContents$Ex(yail$Mnlist, lists.cons(item, contents));
            return;
        }
        Object objApply2 = AddOp.$Mn.apply2(index2, Lit19);
        try {
            Object at$Mnitem = lists.listTail(contents, ((Number) objApply2).intValue());
            try {
                ((Pair) at$Mnitem).setCdr(lists.cons(item, lists.cdr.apply1(at$Mnitem)));
            } catch (ClassCastException e) {
                throw new WrongType(e, "set-cdr!", 1, at$Mnitem);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "list-tail", 2, objApply2);
        }
    }

    public static void yailListAppend$Ex(Object yail$Mnlist$MnA, Object yail$Mnlist$MnB) {
        Object objYailListContents = yailListContents(yail$Mnlist$MnA);
        try {
            Object objListTail = lists.listTail(yail$Mnlist$MnA, lists.length((LList) objYailListContents));
            try {
                ((Pair) objListTail).setCdr(lambda13listCopy(yailListContents(yail$Mnlist$MnB)));
            } catch (ClassCastException e) {
                throw new WrongType(e, "set-cdr!", 1, objListTail);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "length", 1, objYailListContents);
        }
    }

    public static Object lambda13listCopy(Object l) {
        return lists.isNull(l) ? LList.Empty : lists.cons(lists.car.apply1(l), lambda13listCopy(lists.cdr.apply1(l)));
    }

    public static void yailListAddToList$Ex$V(Object yail$Mnlist, Object[] argsArray) {
        LList items = LList.makeList(argsArray, 0);
        yailListAppend$Ex(yail$Mnlist, Scheme.apply.apply2(make$Mnyail$Mnlist, items));
    }

    @Override // gnu.expr.ModuleBody
    public Object applyN(ModuleMethod moduleMethod, Object[] objArr) {
        switch (moduleMethod.selector) {
            case 13:
                return call$MnInitializeOfComponents$V(objArr);
            case 22:
                return setAndCoercePropertyAndCheck$Ex(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            case 23:
                return symbolAppend$V(objArr);
            case 37:
                return lambda20(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            case 38:
                Object obj = objArr[0];
                Object obj2 = objArr[1];
                int length = objArr.length - 2;
                Object[] objArr2 = new Object[length];
                while (true) {
                    length--;
                    if (length < 0) {
                        return lambda21$V(obj, obj2, objArr2);
                    }
                    objArr2[length] = objArr[length + 2];
                }
                break;
            case 40:
                return callComponentTypeMethod(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            case R.styleable.Theme_colorPrimary /* 80 */:
                return processAndDelayed$V(objArr);
            case R.styleable.Theme_colorPrimaryDark /* 81 */:
                return processOrDelayed$V(objArr);
            case 123:
                return makeYailList$V(objArr);
            case 137:
                Object obj3 = objArr[0];
                int length2 = objArr.length - 1;
                Object[] objArr3 = new Object[length2];
                while (true) {
                    length2--;
                    if (length2 < 0) {
                        yailListAddToList$Ex$V(obj3, objArr3);
                        return Values.empty;
                    }
                    objArr3[length2] = objArr[length2 + 1];
                }
                break;
            default:
                return super.applyN(moduleMethod, objArr);
        }
    }

    public static Boolean isYailListMember(Object object, Object yail$Mnlist) {
        Object result = lists.member(object, yailListContents(yail$Mnlist), yail$Mnequal$Qu);
        return result != Boolean.FALSE ? Boolean.TRUE : Boolean.FALSE;
    }

    public static Object yailListPickRandom(Object yail$Mnlist) {
        if (isYailListEmpty(yail$Mnlist) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Pick random item: Attempt to pick a random element from an empty list" instanceof Object[] ? (Object[]) "Pick random item: Attempt to pick a random element from an empty list" : new Object[]{"Pick random item: Attempt to pick a random element from an empty list"}), "Invalid list operation");
        }
        return yailListGetItem(yail$Mnlist, randomInteger(Lit17, Integer.valueOf(yailListLength(yail$Mnlist))));
    }

    public static Object yailForEach(Object proc, Object yail$Mnlist) throws Throwable {
        Object verified$Mnlist = coerceToYailList(yail$Mnlist);
        if (verified$Mnlist == Lit2) {
            return signalRuntimeError(Format.formatToString(0, "The second argument to foreach is not a list.  The second argument is: ~A", getDisplayRepresentation(yail$Mnlist)), "Bad list argument to foreach");
        }
        Object arg0 = yailListContents(verified$Mnlist);
        while (arg0 != LList.Empty) {
            try {
                Pair arg02 = (Pair) arg0;
                Scheme.applyToArgs.apply2(proc, arg02.getCar());
                arg0 = arg02.getCdr();
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, arg0);
            }
        }
        return null;
    }

    public static Object yailForRange(Object proc, Object start, Object end, Object step) {
        Object nstart = coerceToNumber(start);
        Object nend = coerceToNumber(end);
        Object nstep = coerceToNumber(step);
        if (nstart == Lit2) {
            signalRuntimeError(Format.formatToString(0, "For range: the start value -- ~A -- is not a number", getDisplayRepresentation(start)), "Bad start value");
        }
        if (nend == Lit2) {
            signalRuntimeError(Format.formatToString(0, "For range: the end value -- ~A -- is not a number", getDisplayRepresentation(end)), "Bad end value");
        }
        if (nstep == Lit2) {
            signalRuntimeError(Format.formatToString(0, "For range: the step value -- ~A -- is not a number", getDisplayRepresentation(step)), "Bad step value");
        }
        return yailForRangeWithNumericCheckedArgs(proc, nstart, nend, nstep);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        if (r3 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        if (r3 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:?, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b0 A[LOOP:0: B:29:0x0080->B:45:0x00b0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object yailForRangeWithNumericCheckedArgs(java.lang.Object r9, java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.youngandroid.runtime.yailForRangeWithNumericCheckedArgs(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // gnu.expr.ModuleBody
    public Object apply4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4) {
        switch (moduleMethod.selector) {
            case 12:
                return addComponentWithinRepl(obj, obj2, obj3, obj4);
            case 18:
                return setAndCoerceProperty$Ex(obj, obj2, obj3, obj4);
            case 39:
                return callComponentMethod(obj, obj2, obj3, obj4);
            case 41:
                return callYailPrimitive(obj, obj2, obj3, obj4);
            case R.styleable.Theme_actionButtonStyle /* 49 */:
                return callWithCoercedArgs(obj, obj2, obj3, obj4);
            case 50:
                return $PcSetAndCoerceProperty$Ex(obj, obj2, obj3, obj4);
            case 141:
                return yailForRange(obj, obj2, obj3, obj4);
            case 142:
                return yailForRangeWithNumericCheckedArgs(obj, obj2, obj3, obj4);
            default:
                return super.apply4(moduleMethod, obj, obj2, obj3, obj4);
        }
    }

    public static Object yailNumberRange(Object low, Object high) {
        try {
            try {
                return kawaList$To$YailList(lambda14loop(Arithmetic.toExact(numbers.ceiling(LangObjType.coerceRealNum(low))), Arithmetic.toExact(numbers.floor(LangObjType.coerceRealNum(high)))));
            } catch (ClassCastException e) {
                throw new WrongType(e, "floor", 1, high);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "ceiling", 1, low);
        }
    }

    public static Object lambda14loop(Object a, Object b) {
        return Scheme.numGrt.apply2(a, b) != Boolean.FALSE ? LList.Empty : lists.cons(a, lambda14loop(AddOp.$Pl.apply2(a, Lit17), b));
    }

    public static Object yailAlistLookup(Object key, Object yail$Mnlist$Mnof$Mnpairs, Object obj) throws Throwable {
        androidLog(Format.formatToString(0, "List alist lookup key is  ~A and table is ~A", key, yail$Mnlist$Mnof$Mnpairs));
        for (Object pairs$Mnto$Mncheck = yailListContents(yail$Mnlist$Mnof$Mnpairs); !lists.isNull(pairs$Mnto$Mncheck); pairs$Mnto$Mncheck = lists.cdr.apply1(pairs$Mnto$Mncheck)) {
            if (isPairOk(lists.car.apply1(pairs$Mnto$Mncheck)) == Boolean.FALSE) {
                return signalRuntimeError(Format.formatToString(0, "Lookup in pairs: the list ~A is not a well-formed list of pairs", getDisplayRepresentation(yail$Mnlist$Mnof$Mnpairs)), "Invalid list of pairs");
            }
            if (isYailEqual(key, lists.car.apply1(yailListContents(lists.car.apply1(pairs$Mnto$Mncheck)))) != Boolean.FALSE) {
                return lists.cadr.apply1(yailListContents(lists.car.apply1(pairs$Mnto$Mncheck)));
            }
        }
        return obj;
    }

    public static Object isPairOk(Object candidate$Mnpair) {
        Object x = isYailList(candidate$Mnpair);
        if (x == Boolean.FALSE) {
            return x;
        }
        Object objYailListContents = yailListContents(candidate$Mnpair);
        try {
            return lists.length((LList) objYailListContents) == 2 ? Boolean.TRUE : Boolean.FALSE;
        } catch (ClassCastException e) {
            throw new WrongType(e, "length", 1, objYailListContents);
        }
    }

    public static Object makeDisjunct(Object x) throws Throwable {
        if (lists.isNull(lists.cdr.apply1(x))) {
            Object objApply1 = lists.car.apply1(x);
            return Pattern.quote(objApply1 != null ? objApply1.toString() : null);
        }
        Object[] objArr = new Object[2];
        Object objApply12 = lists.car.apply1(x);
        objArr[0] = Pattern.quote(objApply12 != null ? objApply12.toString() : null);
        objArr[1] = strings.stringAppend("|", makeDisjunct(lists.cdr.apply1(x)));
        return strings.stringAppend(objArr);
    }

    public static Object array$To$List(Object arr) {
        try {
            return insertYailListHeader(LList.makeList((Object[]) arr, 0));
        } catch (ClassCastException e) {
            throw new WrongType(e, "gnu.lists.LList.makeList(java.lang.Object[],int)", 1, arr);
        }
    }

    public static int stringStartsAt(Object text, Object piece) {
        return text.toString().indexOf(piece.toString()) + 1;
    }

    public static Boolean stringContains(Object text, Object piece) {
        return stringStartsAt(text, piece) == 0 ? Boolean.FALSE : Boolean.TRUE;
    }

    public static Object stringSplitAtFirst(Object text, Object at) {
        return array$To$List(text.toString().split(Pattern.quote(at == null ? null : at.toString()), 2));
    }

    public static Object stringSplitAtFirstOfAny(Object text, Object at) throws Throwable {
        if (lists.isNull(yailListContents(at))) {
            return signalRuntimeError("split at first of any: The list of places to split at is empty.", "Invalid text operation");
        }
        String string = text.toString();
        Object objMakeDisjunct = makeDisjunct(yailListContents(at));
        return array$To$List(string.split(objMakeDisjunct == null ? null : objMakeDisjunct.toString(), 2));
    }

    public static Object stringSplit(Object text, Object at) {
        return array$To$List(text.toString().split(Pattern.quote(at == null ? null : at.toString())));
    }

    public static Object stringSplitAtAny(Object text, Object at) throws Throwable {
        if (lists.isNull(yailListContents(at))) {
            return signalRuntimeError("split at any: The list of places to split at is empty.", "Invalid text operation");
        }
        String string = text.toString();
        Object objMakeDisjunct = makeDisjunct(yailListContents(at));
        return array$To$List(string.split(objMakeDisjunct == null ? null : objMakeDisjunct.toString(), -1));
    }

    public static Object stringSplitAtSpaces(Object text) {
        return array$To$List(text.toString().trim().split("\\s+", -1));
    }

    public static Object stringSubstring(Object wholestring, Object start, Object length) throws Throwable {
        try {
            int len = strings.stringLength((CharSequence) wholestring);
            if (Scheme.numLss.apply2(start, Lit17) != Boolean.FALSE) {
                return signalRuntimeError(Format.formatToString(0, "Segment: Start is less than 1 (~A).", start), "Invalid text operation");
            }
            if (Scheme.numLss.apply2(length, Lit18) != Boolean.FALSE) {
                return signalRuntimeError(Format.formatToString(0, "Segment: Length is negative (~A).", length), "Invalid text operation");
            }
            if (Scheme.numGrt.apply2(AddOp.$Pl.apply2(AddOp.$Mn.apply2(start, Lit17), length), Integer.valueOf(len)) != Boolean.FALSE) {
                return signalRuntimeError(Format.formatToString(0, "Segment: Start (~A) + length (~A) - 1 exceeds text length (~A).", start, length, Integer.valueOf(len)), "Invalid text operation");
            }
            try {
                CharSequence charSequence = (CharSequence) wholestring;
                Object objApply2 = AddOp.$Mn.apply2(start, Lit17);
                try {
                    int iIntValue = ((Number) objApply2).intValue();
                    Object objApply22 = AddOp.$Pl.apply2(AddOp.$Mn.apply2(start, Lit17), length);
                    try {
                        return strings.substring(charSequence, iIntValue, ((Number) objApply22).intValue());
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "substring", 3, objApply22);
                    }
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "substring", 2, objApply2);
                }
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "substring", 1, wholestring);
            }
        } catch (ClassCastException e4) {
            throw new WrongType(e4, "string-length", 1, wholestring);
        }
    }

    public static String stringTrim(Object text) {
        return text.toString().trim();
    }

    public static String stringReplaceAll(Object text, Object substring, Object replacement) {
        return text.toString().replaceAll(Pattern.quote(substring.toString()), replacement.toString());
    }

    @Override // gnu.expr.ModuleBody
    public Object apply3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3) throws Throwable {
        switch (moduleMethod.selector) {
            case 21:
                return getPropertyAndCheck(obj, obj2, obj3);
            case 35:
                return lambda19(obj, obj2, obj3);
            case 47:
                return signalRuntimeFormError(obj, obj2, obj3);
            case R.styleable.Theme_buttonBarButtonStyle /* 51 */:
                return $PcSetSubformLayoutProperty$Ex(obj, obj2, obj3);
            case R.styleable.Theme_dividerVertical /* 54 */:
                return coerceArgs(obj, obj2, obj3);
            case 133:
                yailListSetItem$Ex(obj, obj2, obj3);
                return Values.empty;
            case 135:
                yailListInsertItem$Ex(obj, obj2, obj3);
                return Values.empty;
            case 144:
                return yailAlistLookup(obj, obj2, obj3);
            case 155:
                return stringSubstring(obj, obj2, obj3);
            case 157:
                return stringReplaceAll(obj, obj2, obj3);
            default:
                return super.apply3(moduleMethod, obj, obj2, obj3);
        }
    }

    public static Object isStringEmpty(Object text) {
        try {
            return strings.stringLength((CharSequence) text) == 0 ? Boolean.TRUE : Boolean.FALSE;
        } catch (ClassCastException e) {
            throw new WrongType(e, "string-length", 1, text);
        }
    }

    public static Object textDeobfuscate(Object text, Object confounder) throws Throwable {
        Object objStringAppend = confounder;
        while (strings.stringLength((CharSequence) objStringAppend) < strings.stringLength((CharSequence) text)) {
            try {
                try {
                    objStringAppend = strings.stringAppend(objStringAppend, objStringAppend);
                } catch (ClassCastException e) {
                    throw new WrongType(e, "string-length", 1, text);
                }
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "string-length", 1, objStringAppend);
            }
        }
        Object objApply2 = Lit18;
        LList lList = LList.Empty;
        try {
            Integer numValueOf = Integer.valueOf(strings.stringLength((CharSequence) text));
            while (Scheme.numGEq.apply2(objApply2, Integer.valueOf(strings.stringLength((CharSequence) text))) == Boolean.FALSE) {
                try {
                    try {
                        try {
                            int c = Char.make(strings.stringRef((CharSequence) text, ((Number) objApply2).intValue())).intValue();
                            Object b = BitwiseOp.and.apply2(BitwiseOp.xor.apply2(Integer.valueOf(c), AddOp.$Mn.apply2(numValueOf, objApply2)), Lit29);
                            Object b2 = BitwiseOp.and.apply2(BitwiseOp.xor.apply2(Integer.valueOf(c >> 8), objApply2), Lit29);
                            Object b3 = BitwiseOp.and.apply2(BitwiseOp.ior.apply2(BitwiseOp.ashiftl.apply2(b2, Lit30), b), Lit29);
                            try {
                                try {
                                    Object b4 = BitwiseOp.and.apply2(BitwiseOp.xor.apply2(b3, Integer.valueOf(Char.make(strings.stringRef((CharSequence) objStringAppend, ((Number) objApply2).intValue())).intValue())), Lit29);
                                    Pair acc = lists.cons(b4, lList);
                                    objApply2 = AddOp.$Pl.apply2(Lit17, objApply2);
                                    lList = acc;
                                } catch (ClassCastException e3) {
                                    throw new WrongType(e3, "string-ref", 2, objApply2);
                                }
                            } catch (ClassCastException e4) {
                                throw new WrongType(e4, "string-ref", 1, objStringAppend);
                            }
                        } catch (ClassCastException e5) {
                            throw new WrongType(e5, "string-ref", 2, objApply2);
                        }
                    } catch (ClassCastException e6) {
                        throw new WrongType(e6, "string-ref", 1, text);
                    }
                } catch (ClassCastException e7) {
                    throw new WrongType(e7, "string-length", 1, text);
                }
            }
            try {
                Object objReverse = lists.reverse(lList);
                Object objMake = LList.Empty;
                while (objReverse != LList.Empty) {
                    try {
                        Pair arg0 = (Pair) objReverse;
                        Object arg02 = arg0.getCdr();
                        Object car = arg0.getCar();
                        try {
                            objMake = Pair.make(Char.make(((Number) car).intValue()), objMake);
                            objReverse = arg02;
                        } catch (ClassCastException e8) {
                            throw new WrongType(e8, "integer->char", 1, car);
                        }
                    } catch (ClassCastException e9) {
                        throw new WrongType(e9, "arg0", -2, objReverse);
                    }
                }
                return strings.list$To$String(LList.reverseInPlace(objMake));
            } catch (ClassCastException e10) {
                throw new WrongType(e10, "reverse", 1, lList);
            }
        } catch (ClassCastException e11) {
            throw new WrongType(e11, "string-length", 1, text);
        }
    }

    public static Number makeExactYailInteger(Object x) {
        Object objCoerceToNumber = coerceToNumber(x);
        try {
            return numbers.exact(numbers.round(LangObjType.coerceRealNum(objCoerceToNumber)));
        } catch (ClassCastException e) {
            throw new WrongType(e, "round", 1, objCoerceToNumber);
        }
    }

    public static Object makeColor(Object color$Mncomponents) {
        Number alpha;
        Number red = makeExactYailInteger(yailListGetItem(color$Mncomponents, Lit17));
        Number green = makeExactYailInteger(yailListGetItem(color$Mncomponents, Lit19));
        Number blue = makeExactYailInteger(yailListGetItem(color$Mncomponents, Lit33));
        if (yailListLength(color$Mncomponents) <= 3) {
            Object obj = $Stalpha$Mnopaque$St;
            try {
                alpha = (Number) obj;
            } catch (ClassCastException e) {
                throw new WrongType(e, "alpha", -2, obj);
            }
        } else {
            alpha = makeExactYailInteger(yailListGetItem(color$Mncomponents, Lit34));
        }
        return BitwiseOp.ior.apply2(BitwiseOp.ior.apply2(BitwiseOp.ior.apply2(BitwiseOp.ashiftl.apply2(BitwiseOp.and.apply2(alpha, $Stmax$Mncolor$Mncomponent$St), $Stcolor$Mnalpha$Mnposition$St), BitwiseOp.ashiftl.apply2(BitwiseOp.and.apply2(red, $Stmax$Mncolor$Mncomponent$St), $Stcolor$Mnred$Mnposition$St)), BitwiseOp.ashiftl.apply2(BitwiseOp.and.apply2(green, $Stmax$Mncolor$Mncomponent$St), $Stcolor$Mngreen$Mnposition$St)), BitwiseOp.ashiftl.apply2(BitwiseOp.and.apply2(blue, $Stmax$Mncolor$Mncomponent$St), $Stcolor$Mnblue$Mnposition$St));
    }

    public static Object splitColor(Object color) {
        Number intcolor = makeExactYailInteger(color);
        return kawaList$To$YailList(LList.list4(BitwiseOp.and.apply2(BitwiseOp.ashiftr.apply2(intcolor, $Stcolor$Mnred$Mnposition$St), $Stmax$Mncolor$Mncomponent$St), BitwiseOp.and.apply2(BitwiseOp.ashiftr.apply2(intcolor, $Stcolor$Mngreen$Mnposition$St), $Stmax$Mncolor$Mncomponent$St), BitwiseOp.and.apply2(BitwiseOp.ashiftr.apply2(intcolor, $Stcolor$Mnblue$Mnposition$St), $Stmax$Mncolor$Mncomponent$St), BitwiseOp.and.apply2(BitwiseOp.ashiftr.apply2(intcolor, $Stcolor$Mnalpha$Mnposition$St), $Stmax$Mncolor$Mncomponent$St)));
    }

    public static void closeScreen() {
        Form.finishActivity();
    }

    public static void closeApplication() {
        Form.finishApplication();
    }

    public static void openAnotherScreen(Object screen$Mnname) {
        Object objCoerceToString = coerceToString(screen$Mnname);
        Form.switchForm(objCoerceToString == null ? null : objCoerceToString.toString());
    }

    public static void openAnotherScreenWithStartValue(Object screen$Mnname, Object start$Mnvalue) {
        Object objCoerceToString = coerceToString(screen$Mnname);
        Form.switchFormWithStartValue(objCoerceToString == null ? null : objCoerceToString.toString(), start$Mnvalue);
    }

    public static Object getStartValue() {
        return sanitizeComponentData(Form.getStartValue());
    }

    public static void closeScreenWithValue(Object result) {
        Form.finishActivityWithResult(result);
    }

    public static String getPlainStartText() {
        return Form.getStartText();
    }

    public static void closeScreenWithPlainText(Object string) {
        Form.finishActivityWithTextResult(string == null ? null : string.toString());
    }

    public static String getServerAddressFromWifi() {
        Object slotValue = SlotGet.getSlotValue(false, Scheme.applyToArgs.apply1(GetNamedPart.getNamedPart.apply2(((Context) $Stthis$Mnform$St).getSystemService(Context.WIFI_SERVICE), Lit36)), "ipAddress", "ipAddress", "getIpAddress", "isIpAddress", Scheme.instance);
        try {
            return Formatter.formatIpAddress(((Number) slotValue).intValue());
        } catch (ClassCastException e) {
            throw new WrongType(e, "android.text.format.Formatter.formatIpAddress(int)", 1, slotValue);
        }
    }

    public static Object inUi(Object blockid, Object promise) {
        frame5 frame5Var = new frame5();
        frame5Var.blockid = blockid;
        frame5Var.promise = promise;
        $Stthis$Mnis$Mnthe$Mnrepl$St = Boolean.TRUE;
        return Scheme.applyToArgs.apply2(GetNamedPart.getNamedPart.apply2($Stui$Mnhandler$St, Lit37), thread.runnable(frame5Var.lambda$Fn12));
    }

    /* JADX INFO: compiled from: runtime5596717543335049868.scm */
    public class frame5 extends ModuleBody {
        Object blockid;
        final ModuleMethod lambda$Fn12;
        Object promise;

        public frame5() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 9, null, 0);
            moduleMethod.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:2566");
            this.lambda$Fn12 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply0(ModuleMethod moduleMethod) {
            return moduleMethod.selector == 9 ? lambda15() : super.apply0(moduleMethod);
        }

        Object lambda15() {
            Pair pairList2;
            Object obj = this.blockid;
            try {
                try {
                    pairList2 = LList.list2("OK", runtime.getDisplayRepresentation(misc.force(this.promise)));
                } catch (YailRuntimeError exception) {
                    runtime.androidLog(exception.getMessage());
                    pairList2 = LList.list2("NOK", exception.getMessage());
                }
            } catch (Exception exception2) {
                runtime.androidLog(exception2.getMessage());
                exception2.printStackTrace();
                pairList2 = LList.list2("NOK", exception2.getMessage());
            }
            return runtime.sendToBlock(obj, pairList2);
        }

        @Override // gnu.expr.ModuleBody
        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            if (moduleMethod.selector != 9) {
                return super.match0(moduleMethod, callContext);
            }
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
    }

    public static Object sendToBlock(Object blockid, Object message) throws Throwable {
        Object good = lists.car.apply1(message);
        Object value = lists.cadr.apply1(message);
        RetValManager.appendReturnValue(blockid == null ? null : blockid.toString(), good == null ? null : good.toString(), value != null ? value.toString() : null);
        return Values.empty;
    }

    public static Object clearCurrentForm() throws Throwable {
        if ($Stthis$Mnform$St == null) {
            return Values.empty;
        }
        clearInitThunks();
        resetCurrentFormEnvironment();
        EventDispatcher.unregisterAllEventsForDelegation();
        return Invoke.invoke.apply2($Stthis$Mnform$St, "clear");
    }

    public static Object setFormName(Object form$Mnname) {
        return Invoke.invoke.apply3($Stthis$Mnform$St, "setFormName", form$Mnname);
    }

    public static Object removeComponent(Object component$Mnname) {
        try {
            SimpleSymbol component$Mnsymbol = misc.string$To$Symbol((CharSequence) component$Mnname);
            Object component$Mnobject = lookupInCurrentFormEnvironment(component$Mnsymbol);
            deleteFromCurrentFormEnvironment(component$Mnsymbol);
            return $Stthis$Mnform$St != null ? Invoke.invoke.apply3($Stthis$Mnform$St, "deleteComponent", component$Mnobject) : Values.empty;
        } catch (ClassCastException e) {
            throw new WrongType(e, "string->symbol", 1, component$Mnname);
        }
    }

    public static Object renameComponent(Object old$Mncomponent$Mnname, Object new$Mncomponent$Mnname) {
        try {
            try {
                return renameInCurrentFormEnvironment(misc.string$To$Symbol((CharSequence) old$Mncomponent$Mnname), misc.string$To$Symbol((CharSequence) new$Mncomponent$Mnname));
            } catch (ClassCastException e) {
                throw new WrongType(e, "string->symbol", 1, new$Mncomponent$Mnname);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "string->symbol", 1, old$Mncomponent$Mnname);
        }
    }

    @Override // gnu.expr.ModuleBody
    public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) throws Throwable {
        switch (moduleMethod.selector) {
            case 14:
                return addInitThunk(obj, obj2);
            case 19:
                return getProperty$1(obj, obj2);
            case 26:
                try {
                    return addToCurrentFormEnvironment((Symbol) obj, obj2);
                } catch (ClassCastException e) {
                    throw new WrongType(e, "add-to-current-form-environment", 1, obj);
                }
            case 27:
                try {
                    return lookupInCurrentFormEnvironment((Symbol) obj, obj2);
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "lookup-in-current-form-environment", 1, obj);
                }
            case 30:
                try {
                    try {
                        return renameInCurrentFormEnvironment((Symbol) obj, (Symbol) obj2);
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "rename-in-current-form-environment", 2, obj2);
                    }
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "rename-in-current-form-environment", 1, obj);
                }
            case 31:
                try {
                    return addGlobalVarToCurrentFormEnvironment((Symbol) obj, obj2);
                } catch (ClassCastException e5) {
                    throw new WrongType(e5, "add-global-var-to-current-form-environment", 1, obj);
                }
            case 32:
                try {
                    return lookupGlobalVarInCurrentFormEnvironment((Symbol) obj, obj2);
                } catch (ClassCastException e6) {
                    throw new WrongType(e6, "lookup-global-var-in-current-form-environment", 1, obj);
                }
            case 46:
                return signalRuntimeError(obj, obj2);
            case R.styleable.Theme_selectableItemBackground /* 52 */:
                return generateRuntimeTypeError(obj, obj2);
            case R.styleable.Theme_dividerHorizontal /* 55 */:
                return coerceArg(obj, obj2);
            case R.styleable.Theme_popupMenuStyle /* 59 */:
                return coerceToComponentOfType(obj, obj2);
            case R.styleable.Theme_searchViewStyle /* 66 */:
                return joinStrings(obj, obj2);
            case R.styleable.Theme_listPreferredItemHeight /* 67 */:
                return stringReplace(obj, obj2);
            case PrettyWriter.NEWLINE_LITERAL /* 76 */:
                return isYailEqual(obj, obj2);
            case 77:
                return isYailAtomicEqual(obj, obj2);
            case R.styleable.Theme_listChoiceBackgroundIndicator /* 79 */:
                return isYailNotEqual(obj, obj2) ? Boolean.TRUE : Boolean.FALSE;
            case R.styleable.Theme_colorSwitchThumbNormal /* 87 */:
                return randomInteger(obj, obj2);
            case R.styleable.Theme_alertDialogButtonGroupStyle /* 89 */:
                return yailDivide(obj, obj2);
            case 100:
                return atan2Degrees(obj, obj2);
            case 103:
                return formatAsDecimal(obj, obj2);
            case 118:
                setYailListContents$Ex(obj, obj2);
                return Values.empty;
            case 131:
                return yailListIndex(obj, obj2);
            case 132:
                return yailListGetItem(obj, obj2);
            case 134:
                yailListRemoveItem$Ex(obj, obj2);
                return Values.empty;
            case 136:
                yailListAppend$Ex(obj, obj2);
                return Values.empty;
            case 138:
                return isYailListMember(obj, obj2);
            case 140:
                return yailForEach(obj, obj2);
            case 143:
                return yailNumberRange(obj, obj2);
            case 148:
                return Integer.valueOf(stringStartsAt(obj, obj2));
            case 149:
                return stringContains(obj, obj2);
            case 150:
                return stringSplitAtFirst(obj, obj2);
            case 151:
                return stringSplitAtFirstOfAny(obj, obj2);
            case 152:
                return stringSplit(obj, obj2);
            case 153:
                return stringSplitAtAny(obj, obj2);
            case 159:
                return textDeobfuscate(obj, obj2);
            case 166:
                openAnotherScreenWithStartValue(obj, obj2);
                return Values.empty;
            case 172:
                return inUi(obj, obj2);
            case 173:
                return sendToBlock(obj, obj2);
            case 177:
                return renameComponent(obj, obj2);
            default:
                return super.apply2(moduleMethod, obj, obj2);
        }
    }

    public static void initRuntime() {
        setThisForm();
        $Stui$Mnhandler$St = new Handler();
    }

    public static void setThisForm() {
        $Stthis$Mnform$St = Form.getActiveForm();
    }

    @Override // gnu.expr.ModuleBody
    public Object apply0(ModuleMethod moduleMethod) throws Throwable {
        switch (moduleMethod.selector) {
            case 16:
                clearInitThunks();
                return Values.empty;
            case 34:
                resetCurrentFormEnvironment();
                return Values.empty;
            case R.styleable.Theme_colorButtonNormal /* 86 */:
                return Double.valueOf(randomFraction());
            case 163:
                closeScreen();
                return Values.empty;
            case 164:
                closeApplication();
                return Values.empty;
            case 167:
                return getStartValue();
            case YaVersion.YOUNG_ANDROID_VERSION /* 169 */:
                return getPlainStartText();
            case 171:
                return getServerAddressFromWifi();
            case 174:
                return clearCurrentForm();
            case 178:
                initRuntime();
                return Values.empty;
            case 179:
                setThisForm();
                return Values.empty;
            default:
                return super.apply0(moduleMethod);
        }
    }

    public static Object clarify(Object sl) {
        return clarify1(yailListContents(sl));
    }

    public static Object clarify1(Object sl) {
        String sp;
        if (lists.isNull(sl)) {
            return LList.Empty;
        }
        if (IsEqual.apply(lists.car.apply1(sl), "")) {
            sp = "<empty>";
        } else {
            sp = IsEqual.apply(lists.car.apply1(sl), " ") ? "<space>" : lists.car.apply1(sl);
        }
        return lists.cons(sp, clarify1(lists.cdr.apply1(sl)));
    }
}
