package com.appybuilder.fgouin2014.DNK_09_BETA_C;

import android.support.v4.app.FragmentTransaction;
import android.support.v4.media.TransportMediator;
import android.support.v4.view.InputDeviceCompat;
import com.appybuilder.ListUtils.ListUtils;
import com.appybuilder.iab.v3.Constants;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.common.YaVersion;
import com.google.appinventor.components.runtime.ActivityStarter;
import com.google.appinventor.components.runtime.AdMob;
import com.google.appinventor.components.runtime.Button;
import com.google.appinventor.components.runtime.CheckBox;
import com.google.appinventor.components.runtime.Clock;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.File;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.HandlesEventDispatching;
import com.google.appinventor.components.runtime.HorizontalArrangement;
import com.google.appinventor.components.runtime.HorizontalScrollArrangement;
import com.google.appinventor.components.runtime.Label;
import com.google.appinventor.components.runtime.ListViewCustom;
import com.google.appinventor.components.runtime.Notifier;
import com.google.appinventor.components.runtime.Player;
import com.google.appinventor.components.runtime.Slider;
import com.google.appinventor.components.runtime.Sound;
import com.google.appinventor.components.runtime.Spacer;
import com.google.appinventor.components.runtime.Spinner;
import com.google.appinventor.components.runtime.TinyDB;
import com.google.appinventor.components.runtime.VerticalArrangement;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import com.google.appinventor.components.runtime.util.RetValManager;
import com.google.appinventor.components.runtime.util.RuntimeErrorAlert;
import com.google.youngandroid.runtime;
import com.puravidaapps.TaifunFile;
import com.puravidaapps.TaifunSettings;
import gnu.expr.Language;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleInfo;
import gnu.expr.ModuleMethod;
import gnu.kawa.functions.Apply;
import gnu.kawa.functions.Format;
import gnu.kawa.functions.GetNamedPart;
import gnu.kawa.functions.LispEscapeFormat;
import gnu.kawa.reflect.Invoke;
import gnu.kawa.reflect.SlotGet;
import gnu.kawa.reflect.SlotSet;
import gnu.kawa.servlet.HttpRequestContext;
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
import gnu.math.DFloNum;
import gnu.math.IntNum;
import gnu.text.PrettyWriter;
import kawa.Telnet;
import kawa.lang.Promise;
import kawa.lib.lists;
import kawa.lib.misc;
import kawa.lib.strings;
import kawa.standard.Scheme;

/* JADX INFO: compiled from: Screen2.yail */
/* JADX INFO: loaded from: classes.dex */
public class Screen2 extends Form implements Runnable {
    static final SimpleSymbol Lit0;
    static final SimpleSymbol Lit1;
    static final PairWithPosition Lit10;
    static final PairWithPosition Lit100;
    static final PairWithPosition Lit101;
    static final SimpleSymbol Lit102;
    static final SimpleSymbol Lit103;
    static final SimpleSymbol Lit104;
    static final SimpleSymbol Lit105;
    static final SimpleSymbol Lit106;
    static final SimpleSymbol Lit107;
    static final SimpleSymbol Lit108;
    static final PairWithPosition Lit109;
    static final PairWithPosition Lit11;
    static final SimpleSymbol Lit110;
    static final PairWithPosition Lit111;
    static final SimpleSymbol Lit112;
    static final PairWithPosition Lit113;
    static final SimpleSymbol Lit114;
    static final PairWithPosition Lit115;
    static final PairWithPosition Lit116;
    static final PairWithPosition Lit117;
    static final SimpleSymbol Lit118;
    static final SimpleSymbol Lit119;
    static final PairWithPosition Lit12;
    static final PairWithPosition Lit120;
    static final PairWithPosition Lit121;
    static final PairWithPosition Lit122;
    static final SimpleSymbol Lit123;
    static final SimpleSymbol Lit124;
    static final PairWithPosition Lit125;
    static final IntNum Lit126;
    static final PairWithPosition Lit127;
    static final PairWithPosition Lit128;
    static final PairWithPosition Lit129;
    static final PairWithPosition Lit13;
    static final PairWithPosition Lit130;
    static final PairWithPosition Lit131;
    static final PairWithPosition Lit132;
    static final PairWithPosition Lit133;
    static final SimpleSymbol Lit134;
    static final PairWithPosition Lit135;
    static final PairWithPosition Lit136;
    static final PairWithPosition Lit137;
    static final PairWithPosition Lit138;
    static final PairWithPosition Lit139;
    static final PairWithPosition Lit14;
    static final SimpleSymbol Lit140;
    static final SimpleSymbol Lit141;
    static final PairWithPosition Lit142;
    static final PairWithPosition Lit143;
    static final SimpleSymbol Lit144;
    static final SimpleSymbol Lit145;
    static final PairWithPosition Lit146;
    static final SimpleSymbol Lit147;
    static final PairWithPosition Lit148;
    static final PairWithPosition Lit149;
    static final PairWithPosition Lit15;
    static final PairWithPosition Lit150;
    static final SimpleSymbol Lit151;
    static final SimpleSymbol Lit152;
    static final SimpleSymbol Lit153;
    static final SimpleSymbol Lit154;
    static final PairWithPosition Lit155;
    static final SimpleSymbol Lit156;
    static final PairWithPosition Lit157;
    static final SimpleSymbol Lit158;
    static final SimpleSymbol Lit159;
    static final PairWithPosition Lit16;
    static final SimpleSymbol Lit160;
    static final SimpleSymbol Lit161;
    static final SimpleSymbol Lit162;
    static final SimpleSymbol Lit163;
    static final SimpleSymbol Lit164;
    static final SimpleSymbol Lit165;
    static final SimpleSymbol Lit166;
    static final SimpleSymbol Lit167;
    static final SimpleSymbol Lit168;
    static final SimpleSymbol Lit169;
    static final SimpleSymbol Lit17;
    static final SimpleSymbol Lit170;
    static final SimpleSymbol Lit171;
    static final PairWithPosition Lit172;
    static final SimpleSymbol Lit173;
    static final SimpleSymbol Lit174;
    static final SimpleSymbol Lit175;
    static final SimpleSymbol Lit176;
    static final FString Lit177;
    static final IntNum Lit178;
    static final FString Lit179;
    static final PairWithPosition Lit18;
    static final FString Lit180;
    static final SimpleSymbol Lit181;
    static final IntNum Lit182;
    static final FString Lit183;
    static final FString Lit184;
    static final SimpleSymbol Lit185;
    static final IntNum Lit186;
    static final SimpleSymbol Lit187;
    static final FString Lit188;
    static final FString Lit189;
    static final PairWithPosition Lit19;
    static final SimpleSymbol Lit190;
    static final IntNum Lit191;
    static final FString Lit192;
    static final FString Lit193;
    static final SimpleSymbol Lit194;
    static final FString Lit195;
    static final FString Lit196;
    static final SimpleSymbol Lit197;
    static final IntNum Lit198;
    static final FString Lit199;
    static final SimpleSymbol Lit2;
    static final PairWithPosition Lit20;
    static final SimpleSymbol Lit200;
    static final SimpleSymbol Lit201;
    static final IntNum Lit202;
    static final IntNum Lit203;
    static final SimpleSymbol Lit204;
    static final SimpleSymbol Lit205;
    static final FString Lit206;
    static final FString Lit207;
    static final IntNum Lit208;
    static final IntNum Lit209;
    static final PairWithPosition Lit21;
    static final PairWithPosition Lit210;
    static final PairWithPosition Lit211;
    static final PairWithPosition Lit212;
    static final PairWithPosition Lit213;
    static final SimpleSymbol Lit214;
    static final FString Lit215;
    static final SimpleSymbol Lit216;
    static final SimpleSymbol Lit217;
    static final SimpleSymbol Lit218;
    static final IntNum Lit219;
    static final PairWithPosition Lit22;
    static final SimpleSymbol Lit220;
    static final IntNum Lit221;
    static final FString Lit222;
    static final SimpleSymbol Lit223;
    static final FString Lit224;
    static final FString Lit225;
    static final FString Lit226;
    static final SimpleSymbol Lit227;
    static final FString Lit228;
    static final FString Lit229;
    static final PairWithPosition Lit23;
    static final FString Lit230;
    static final SimpleSymbol Lit231;
    static final SimpleSymbol Lit232;
    static final FString Lit233;
    static final SimpleSymbol Lit234;
    static final IntNum Lit235;
    static final FString Lit236;
    static final FString Lit237;
    static final FString Lit238;
    static final FString Lit239;
    static final PairWithPosition Lit24;
    static final FString Lit240;
    static final FString Lit241;
    static final SimpleSymbol Lit242;
    static final IntNum Lit243;
    static final FString Lit244;
    static final FString Lit245;
    static final SimpleSymbol Lit246;
    static final IntNum Lit247;
    static final SimpleSymbol Lit248;
    static final FString Lit249;
    static final PairWithPosition Lit25;
    static final SimpleSymbol Lit250;
    static final PairWithPosition Lit251;
    static final SimpleSymbol Lit252;
    static final PairWithPosition Lit253;
    static final SimpleSymbol Lit254;
    static final SimpleSymbol Lit255;
    static final FString Lit256;
    static final SimpleSymbol Lit257;
    static final IntNum Lit258;
    static final FString Lit259;
    static final PairWithPosition Lit26;
    static final FString Lit260;
    static final FString Lit261;
    static final FString Lit262;
    static final FString Lit263;
    static final FString Lit264;
    static final SimpleSymbol Lit265;
    static final IntNum Lit266;
    static final FString Lit267;
    static final FString Lit268;
    static final FString Lit269;
    static final PairWithPosition Lit27;
    static final PairWithPosition Lit270;
    static final PairWithPosition Lit271;
    static final SimpleSymbol Lit272;
    static final FString Lit273;
    static final SimpleSymbol Lit274;
    static final IntNum Lit275;
    static final FString Lit276;
    static final FString Lit277;
    static final FString Lit278;
    static final FString Lit279;
    static final SimpleSymbol Lit28;
    static final FString Lit280;
    static final FString Lit281;
    static final SimpleSymbol Lit282;
    static final IntNum Lit283;
    static final FString Lit284;
    static final FString Lit285;
    static final FString Lit286;
    static final PairWithPosition Lit287;
    static final PairWithPosition Lit288;
    static final SimpleSymbol Lit289;
    static final SimpleSymbol Lit29;
    static final FString Lit290;
    static final IntNum Lit291;
    static final FString Lit292;
    static final FString Lit293;
    static final SimpleSymbol Lit294;
    static final FString Lit295;
    static final FString Lit296;
    static final DFloNum Lit297;
    static final SimpleSymbol Lit298;
    static final FString Lit299;
    static final SimpleSymbol Lit3;
    static final PairWithPosition Lit30;
    static final FString Lit300;
    static final SimpleSymbol Lit301;
    static final FString Lit302;
    static final FString Lit303;
    static final FString Lit304;
    static final FString Lit305;
    static final SimpleSymbol Lit306;
    static final FString Lit307;
    static final FString Lit308;
    static final SimpleSymbol Lit309;
    static final SimpleSymbol Lit31;
    static final FString Lit310;
    static final FString Lit311;
    static final FString Lit312;
    static final FString Lit313;
    static final FString Lit314;
    static final FString Lit315;
    static final SimpleSymbol Lit316;
    static final FString Lit317;
    static final FString Lit318;
    static final FString Lit319;
    static final SimpleSymbol Lit32;
    static final FString Lit320;
    static final FString Lit321;
    static final FString Lit322;
    static final SimpleSymbol Lit323;
    static final FString Lit324;
    static final FString Lit325;
    static final SimpleSymbol Lit326;
    static final IntNum Lit327;
    static final FString Lit328;
    static final FString Lit329;
    static final SimpleSymbol Lit33;
    static final FString Lit330;
    static final FString Lit331;
    static final SimpleSymbol Lit332;
    static final FString Lit333;
    static final FString Lit334;
    static final FString Lit335;
    static final FString Lit336;
    static final SimpleSymbol Lit337;
    static final SimpleSymbol Lit338;
    static final FString Lit339;
    static final SimpleSymbol Lit34;
    static final PairWithPosition Lit340;
    static final SimpleSymbol Lit341;
    static final SimpleSymbol Lit342;
    static final FString Lit343;
    static final SimpleSymbol Lit344;
    static final IntNum Lit345;
    static final FString Lit346;
    static final FString Lit347;
    static final SimpleSymbol Lit348;
    static final IntNum Lit349;
    static final SimpleSymbol Lit35;
    static final IntNum Lit350;
    static final SimpleSymbol Lit351;
    static final SimpleSymbol Lit352;
    static final IntNum Lit353;
    static final FString Lit354;
    static final SimpleSymbol Lit355;
    static final PairWithPosition Lit356;
    static final SimpleSymbol Lit357;
    static final FString Lit358;
    static final SimpleSymbol Lit359;
    static final SimpleSymbol Lit36;
    static final FString Lit360;
    static final FString Lit361;
    static final SimpleSymbol Lit362;
    static final IntNum Lit363;
    static final IntNum Lit364;
    static final FString Lit365;
    static final SimpleSymbol Lit366;
    static final SimpleSymbol Lit367;
    static final FString Lit368;
    static final SimpleSymbol Lit369;
    static final SimpleSymbol Lit37;
    static final FString Lit370;
    static final FString Lit371;
    static final SimpleSymbol Lit372;
    static final FString Lit373;
    static final FString Lit374;
    static final SimpleSymbol Lit375;
    static final FString Lit376;
    static final FString Lit377;
    static final SimpleSymbol Lit378;
    static final FString Lit379;
    static final SimpleSymbol Lit38;
    static final SimpleSymbol Lit380;
    static final PairWithPosition Lit381;
    static final PairWithPosition Lit382;
    static final PairWithPosition Lit383;
    static final PairWithPosition Lit384;
    static final PairWithPosition Lit385;
    static final SimpleSymbol Lit386;
    static final FString Lit387;
    static final SimpleSymbol Lit388;
    static final FString Lit389;
    static final SimpleSymbol Lit39;
    static final SimpleSymbol Lit390;
    static final PairWithPosition Lit391;
    static final PairWithPosition Lit392;
    static final PairWithPosition Lit393;
    static final PairWithPosition Lit394;
    static final PairWithPosition Lit395;
    static final SimpleSymbol Lit396;
    static final FString Lit397;
    static final SimpleSymbol Lit398;
    static final IntNum Lit399;
    static final SimpleSymbol Lit4;
    static final SimpleSymbol Lit40;
    static final FString Lit400;
    static final PairWithPosition Lit401;
    static final SimpleSymbol Lit402;
    static final FString Lit403;
    static final SimpleSymbol Lit404;
    static final IntNum Lit405;
    static final FString Lit406;
    static final SimpleSymbol Lit407;
    static final FString Lit408;
    static final SimpleSymbol Lit409;
    static final SimpleSymbol Lit41;
    static final IntNum Lit410;
    static final IntNum Lit411;
    static final FString Lit412;
    static final FString Lit413;
    static final FString Lit414;
    static final FString Lit415;
    static final SimpleSymbol Lit416;
    static final IntNum Lit417;
    static final IntNum Lit418;
    static final SimpleSymbol Lit419;
    static final SimpleSymbol Lit42;
    static final IntNum Lit420;
    static final FString Lit421;
    static final SimpleSymbol Lit422;
    static final PairWithPosition Lit423;
    static final SimpleSymbol Lit424;
    static final SimpleSymbol Lit425;
    static final PairWithPosition Lit426;
    static final PairWithPosition Lit427;
    static final SimpleSymbol Lit428;
    static final SimpleSymbol Lit429;
    static final SimpleSymbol Lit43;
    static final SimpleSymbol Lit430;
    static final PairWithPosition Lit431;
    static final SimpleSymbol Lit432;
    static final SimpleSymbol Lit433;
    static final SimpleSymbol Lit434;
    static final FString Lit435;
    static final IntNum Lit436;
    static final FString Lit437;
    static final FString Lit438;
    static final SimpleSymbol Lit439;
    static final SimpleSymbol Lit44;
    static final IntNum Lit440;
    static final FString Lit441;
    static final FString Lit442;
    static final IntNum Lit443;
    static final FString Lit444;
    static final FString Lit445;
    static final SimpleSymbol Lit446;
    static final IntNum Lit447;
    static final FString Lit448;
    static final FString Lit449;
    static final SimpleSymbol Lit45;
    static final SimpleSymbol Lit450;
    static final IntNum Lit451;
    static final FString Lit452;
    static final FString Lit453;
    static final FString Lit454;
    static final FString Lit455;
    static final IntNum Lit456;
    static final FString Lit457;
    static final SimpleSymbol Lit458;
    static final PairWithPosition Lit459;
    static final PairWithPosition Lit46;
    static final PairWithPosition Lit460;
    static final SimpleSymbol Lit461;
    static final FString Lit462;
    static final IntNum Lit463;
    static final IntNum Lit464;
    static final FString Lit465;
    static final PairWithPosition Lit466;
    static final PairWithPosition Lit467;
    static final PairWithPosition Lit468;
    static final SimpleSymbol Lit469;
    static final PairWithPosition Lit47;
    static final SimpleSymbol Lit470;
    static final PairWithPosition Lit471;
    static final PairWithPosition Lit472;
    static final PairWithPosition Lit473;
    static final PairWithPosition Lit474;
    static final SimpleSymbol Lit475;
    static final PairWithPosition Lit476;
    static final PairWithPosition Lit477;
    static final PairWithPosition Lit478;
    static final PairWithPosition Lit479;
    static final PairWithPosition Lit48;
    static final PairWithPosition Lit480;
    static final SimpleSymbol Lit481;
    static final FString Lit482;
    static final SimpleSymbol Lit483;
    static final IntNum Lit484;
    static final IntNum Lit485;
    static final FString Lit486;
    static final PairWithPosition Lit487;
    static final PairWithPosition Lit488;
    static final PairWithPosition Lit489;
    static final SimpleSymbol Lit49;
    static final PairWithPosition Lit490;
    static final SimpleSymbol Lit491;
    static final FString Lit492;
    static final IntNum Lit493;
    static final FString Lit494;
    static final FString Lit495;
    static final FString Lit496;
    static final FString Lit497;
    static final SimpleSymbol Lit498;
    static final FString Lit499;
    static final SimpleSymbol Lit5;
    static final SimpleSymbol Lit50;
    static final FString Lit500;
    static final SimpleSymbol Lit501;
    static final FString Lit502;
    static final FString Lit503;
    static final SimpleSymbol Lit504;
    static final FString Lit505;
    static final FString Lit506;
    static final SimpleSymbol Lit507;
    static final IntNum Lit508;
    static final IntNum Lit509;
    static final PairWithPosition Lit51;
    static final FString Lit510;
    static final SimpleSymbol Lit511;
    static final SimpleSymbol Lit512;
    static final SimpleSymbol Lit513;
    static final FString Lit514;
    static final IntNum Lit515;
    static final IntNum Lit516;
    static final IntNum Lit517;
    static final FString Lit518;
    static final SimpleSymbol Lit519;
    static final PairWithPosition Lit52;
    static final IntNum Lit520;
    static final DFloNum Lit521;
    static final PairWithPosition Lit522;
    static final PairWithPosition Lit523;
    static final PairWithPosition Lit524;
    static final SimpleSymbol Lit525;
    static final FString Lit526;
    static final SimpleSymbol Lit527;
    static final FString Lit528;
    static final FString Lit529;
    static final PairWithPosition Lit53;
    static final IntNum Lit530;
    static final FString Lit531;
    static final FString Lit532;
    static final SimpleSymbol Lit533;
    static final FString Lit534;
    static final FString Lit535;
    static final SimpleSymbol Lit536;
    static final FString Lit537;
    static final FString Lit538;
    static final SimpleSymbol Lit539;
    static final PairWithPosition Lit54;
    static final IntNum Lit540;
    static final IntNum Lit541;
    static final IntNum Lit542;
    static final IntNum Lit543;
    static final FString Lit544;
    static final SimpleSymbol Lit545;
    static final SimpleSymbol Lit546;
    static final PairWithPosition Lit547;
    static final SimpleSymbol Lit548;
    static final PairWithPosition Lit549;
    static final SimpleSymbol Lit55;
    static final SimpleSymbol Lit550;
    static final FString Lit551;
    static final SimpleSymbol Lit552;
    static final FString Lit553;
    static final PairWithPosition Lit554;
    static final PairWithPosition Lit555;
    static final SimpleSymbol Lit556;
    static final FString Lit557;
    static final SimpleSymbol Lit558;
    static final SimpleSymbol Lit559;
    static final SimpleSymbol Lit56;
    static final FString Lit560;
    static final PairWithPosition Lit561;
    static final PairWithPosition Lit562;
    static final SimpleSymbol Lit563;
    static final FString Lit564;
    static final SimpleSymbol Lit565;
    static final FString Lit566;
    static final PairWithPosition Lit567;
    static final PairWithPosition Lit568;
    static final SimpleSymbol Lit569;
    static final SimpleSymbol Lit57;
    static final FString Lit570;
    static final SimpleSymbol Lit571;
    static final IntNum Lit572;
    static final IntNum Lit573;
    static final FString Lit574;
    static final PairWithPosition Lit575;
    static final PairWithPosition Lit576;
    static final SimpleSymbol Lit577;
    static final FString Lit578;
    static final SimpleSymbol Lit579;
    static final SimpleSymbol Lit58;
    static final SimpleSymbol Lit580;
    static final SimpleSymbol Lit581;
    static final FString Lit582;
    static final FString Lit583;
    static final FString Lit584;
    static final SimpleSymbol Lit585;
    static final PairWithPosition Lit586;
    static final PairWithPosition Lit587;
    static final SimpleSymbol Lit588;
    static final PairWithPosition Lit589;
    static final SimpleSymbol Lit59;
    static final PairWithPosition Lit590;
    static final PairWithPosition Lit591;
    static final PairWithPosition Lit592;
    static final PairWithPosition Lit593;
    static final SimpleSymbol Lit594;
    static final SimpleSymbol Lit595;
    static final PairWithPosition Lit596;
    static final PairWithPosition Lit597;
    static final PairWithPosition Lit598;
    static final PairWithPosition Lit599;
    static final SimpleSymbol Lit6;
    static final SimpleSymbol Lit60;
    static final SimpleSymbol Lit600;
    static final SimpleSymbol Lit601;
    static final FString Lit602;
    static final FString Lit603;
    static final PairWithPosition Lit604;
    static final PairWithPosition Lit605;
    static final SimpleSymbol Lit606;
    static final FString Lit607;
    static final SimpleSymbol Lit608;
    static final SimpleSymbol Lit609;
    static final SimpleSymbol Lit61;
    static final SimpleSymbol Lit610;
    static final IntNum Lit611;
    static final FString Lit612;
    static final FString Lit613;
    static final SimpleSymbol Lit614;
    static final FString Lit615;
    static final FString Lit616;
    static final FString Lit617;
    static final FString Lit618;
    static final SimpleSymbol Lit619;
    static final SimpleSymbol Lit62;
    static final FString Lit620;
    static final FString Lit621;
    static final SimpleSymbol Lit622;
    static final FString Lit623;
    static final FString Lit624;
    static final SimpleSymbol Lit625;
    static final FString Lit626;
    static final FString Lit627;
    static final SimpleSymbol Lit628;
    static final FString Lit629;
    static final PairWithPosition Lit63;
    static final FString Lit630;
    static final SimpleSymbol Lit631;
    static final FString Lit632;
    static final FString Lit633;
    static final SimpleSymbol Lit634;
    static final FString Lit635;
    static final FString Lit636;
    static final SimpleSymbol Lit637;
    static final FString Lit638;
    static final SimpleSymbol Lit639;
    static final PairWithPosition Lit64;
    static final PairWithPosition Lit640;
    static final PairWithPosition Lit641;
    static final PairWithPosition Lit642;
    static final SimpleSymbol Lit643;
    static final SimpleSymbol Lit644;
    static final PairWithPosition Lit645;
    static final PairWithPosition Lit646;
    static final PairWithPosition Lit647;
    static final IntNum Lit648;
    static final PairWithPosition Lit649;
    static final SimpleSymbol Lit65;
    static final PairWithPosition Lit650;
    static final SimpleSymbol Lit651;
    static final SimpleSymbol Lit652;
    static final FString Lit653;
    static final FString Lit654;
    static final FString Lit655;
    static final SimpleSymbol Lit656;
    static final FString Lit657;
    static final FString Lit658;
    static final FString Lit659;
    static final SimpleSymbol Lit66;
    static final SimpleSymbol Lit660;
    static final PairWithPosition Lit661;
    static final SimpleSymbol Lit662;
    static final SimpleSymbol Lit663;
    static final FString Lit664;
    static final FString Lit665;
    static final PairWithPosition Lit666;
    static final SimpleSymbol Lit667;
    static final PairWithPosition Lit668;
    static final PairWithPosition Lit669;
    static final SimpleSymbol Lit67;
    static final PairWithPosition Lit670;
    static final PairWithPosition Lit671;
    static final SimpleSymbol Lit672;
    static final FString Lit673;
    static final SimpleSymbol Lit674;
    static final SimpleSymbol Lit675;
    static final SimpleSymbol Lit676;
    static final FString Lit677;
    static final FString Lit678;
    static final FString Lit679;
    static final PairWithPosition Lit68;
    static final PairWithPosition Lit680;
    static final PairWithPosition Lit681;
    static final SimpleSymbol Lit682;
    static final FString Lit683;
    static final FString Lit684;
    static final PairWithPosition Lit685;
    static final PairWithPosition Lit686;
    static final SimpleSymbol Lit687;
    static final SimpleSymbol Lit688;
    static final FString Lit689;
    static final SimpleSymbol Lit69;
    static final FString Lit690;
    static final FString Lit691;
    static final FString Lit692;
    static final PairWithPosition Lit693;
    static final PairWithPosition Lit694;
    static final PairWithPosition Lit695;
    static final PairWithPosition Lit696;
    static final PairWithPosition Lit7;
    static final SimpleSymbol Lit70;
    static final SimpleSymbol Lit71;
    static final SimpleSymbol Lit72;
    static final IntNum Lit73;
    static final SimpleSymbol Lit74;
    static final IntNum Lit75;
    static final PairWithPosition Lit76;
    static final SimpleSymbol Lit77;
    static final SimpleSymbol Lit78;
    static final SimpleSymbol Lit79;
    static final PairWithPosition Lit8;
    static final SimpleSymbol Lit80;
    static final SimpleSymbol Lit81;
    static final SimpleSymbol Lit82;
    static final SimpleSymbol Lit83;
    static final SimpleSymbol Lit84;
    static final SimpleSymbol Lit85;
    static final SimpleSymbol Lit86;
    static final IntNum Lit87;
    static final SimpleSymbol Lit88;
    static final SimpleSymbol Lit89;
    static final PairWithPosition Lit9;
    static final SimpleSymbol Lit90;
    static final SimpleSymbol Lit91;
    static final IntNum Lit92;
    static final SimpleSymbol Lit93;
    static final SimpleSymbol Lit94;
    static final SimpleSymbol Lit95;
    static final SimpleSymbol Lit96;
    static final SimpleSymbol Lit97;
    static final SimpleSymbol Lit98;
    static final SimpleSymbol Lit99;
    public static Screen2 Screen2;
    static final ModuleMethod lambda$Fn1 = null;
    static final ModuleMethod lambda$Fn10 = null;
    static final ModuleMethod lambda$Fn100 = null;
    static final ModuleMethod lambda$Fn101 = null;
    static final ModuleMethod lambda$Fn102 = null;
    static final ModuleMethod lambda$Fn103 = null;
    static final ModuleMethod lambda$Fn104 = null;
    static final ModuleMethod lambda$Fn105 = null;
    static final ModuleMethod lambda$Fn106 = null;
    static final ModuleMethod lambda$Fn107 = null;
    static final ModuleMethod lambda$Fn108 = null;
    static final ModuleMethod lambda$Fn109 = null;
    static final ModuleMethod lambda$Fn11 = null;
    static final ModuleMethod lambda$Fn110 = null;
    static final ModuleMethod lambda$Fn111 = null;
    static final ModuleMethod lambda$Fn112 = null;
    static final ModuleMethod lambda$Fn113 = null;
    static final ModuleMethod lambda$Fn114 = null;
    static final ModuleMethod lambda$Fn115 = null;
    static final ModuleMethod lambda$Fn116 = null;
    static final ModuleMethod lambda$Fn117 = null;
    static final ModuleMethod lambda$Fn118 = null;
    static final ModuleMethod lambda$Fn119 = null;
    static final ModuleMethod lambda$Fn12 = null;
    static final ModuleMethod lambda$Fn120 = null;
    static final ModuleMethod lambda$Fn121 = null;
    static final ModuleMethod lambda$Fn122 = null;
    static final ModuleMethod lambda$Fn123 = null;
    static final ModuleMethod lambda$Fn124 = null;
    static final ModuleMethod lambda$Fn125 = null;
    static final ModuleMethod lambda$Fn126 = null;
    static final ModuleMethod lambda$Fn127 = null;
    static final ModuleMethod lambda$Fn128 = null;
    static final ModuleMethod lambda$Fn129 = null;
    static final ModuleMethod lambda$Fn13 = null;
    static final ModuleMethod lambda$Fn130 = null;
    static final ModuleMethod lambda$Fn131 = null;
    static final ModuleMethod lambda$Fn132 = null;
    static final ModuleMethod lambda$Fn133 = null;
    static final ModuleMethod lambda$Fn134 = null;
    static final ModuleMethod lambda$Fn135 = null;
    static final ModuleMethod lambda$Fn136 = null;
    static final ModuleMethod lambda$Fn137 = null;
    static final ModuleMethod lambda$Fn138 = null;
    static final ModuleMethod lambda$Fn139 = null;
    static final ModuleMethod lambda$Fn14 = null;
    static final ModuleMethod lambda$Fn140 = null;
    static final ModuleMethod lambda$Fn141 = null;
    static final ModuleMethod lambda$Fn142 = null;
    static final ModuleMethod lambda$Fn143 = null;
    static final ModuleMethod lambda$Fn144 = null;
    static final ModuleMethod lambda$Fn145 = null;
    static final ModuleMethod lambda$Fn146 = null;
    static final ModuleMethod lambda$Fn147 = null;
    static final ModuleMethod lambda$Fn148 = null;
    static final ModuleMethod lambda$Fn149 = null;
    static final ModuleMethod lambda$Fn15 = null;
    static final ModuleMethod lambda$Fn150 = null;
    static final ModuleMethod lambda$Fn151 = null;
    static final ModuleMethod lambda$Fn152 = null;
    static final ModuleMethod lambda$Fn153 = null;
    static final ModuleMethod lambda$Fn154 = null;
    static final ModuleMethod lambda$Fn155 = null;
    static final ModuleMethod lambda$Fn156 = null;
    static final ModuleMethod lambda$Fn157 = null;
    static final ModuleMethod lambda$Fn158 = null;
    static final ModuleMethod lambda$Fn159 = null;
    static final ModuleMethod lambda$Fn16 = null;
    static final ModuleMethod lambda$Fn160 = null;
    static final ModuleMethod lambda$Fn161 = null;
    static final ModuleMethod lambda$Fn162 = null;
    static final ModuleMethod lambda$Fn163 = null;
    static final ModuleMethod lambda$Fn164 = null;
    static final ModuleMethod lambda$Fn165 = null;
    static final ModuleMethod lambda$Fn166 = null;
    static final ModuleMethod lambda$Fn167 = null;
    static final ModuleMethod lambda$Fn168 = null;
    static final ModuleMethod lambda$Fn169 = null;
    static final ModuleMethod lambda$Fn17 = null;
    static final ModuleMethod lambda$Fn170 = null;
    static final ModuleMethod lambda$Fn171 = null;
    static final ModuleMethod lambda$Fn172 = null;
    static final ModuleMethod lambda$Fn173 = null;
    static final ModuleMethod lambda$Fn174 = null;
    static final ModuleMethod lambda$Fn175 = null;
    static final ModuleMethod lambda$Fn176 = null;
    static final ModuleMethod lambda$Fn177 = null;
    static final ModuleMethod lambda$Fn178 = null;
    static final ModuleMethod lambda$Fn179 = null;
    static final ModuleMethod lambda$Fn18 = null;
    static final ModuleMethod lambda$Fn180 = null;
    static final ModuleMethod lambda$Fn181 = null;
    static final ModuleMethod lambda$Fn182 = null;
    static final ModuleMethod lambda$Fn183 = null;
    static final ModuleMethod lambda$Fn184 = null;
    static final ModuleMethod lambda$Fn185 = null;
    static final ModuleMethod lambda$Fn186 = null;
    static final ModuleMethod lambda$Fn187 = null;
    static final ModuleMethod lambda$Fn188 = null;
    static final ModuleMethod lambda$Fn189 = null;
    static final ModuleMethod lambda$Fn19 = null;
    static final ModuleMethod lambda$Fn190 = null;
    static final ModuleMethod lambda$Fn191 = null;
    static final ModuleMethod lambda$Fn192 = null;
    static final ModuleMethod lambda$Fn193 = null;
    static final ModuleMethod lambda$Fn194 = null;
    static final ModuleMethod lambda$Fn195 = null;
    static final ModuleMethod lambda$Fn196 = null;
    static final ModuleMethod lambda$Fn197 = null;
    static final ModuleMethod lambda$Fn198 = null;
    static final ModuleMethod lambda$Fn199 = null;
    static final ModuleMethod lambda$Fn2 = null;
    static final ModuleMethod lambda$Fn20 = null;
    static final ModuleMethod lambda$Fn200 = null;
    static final ModuleMethod lambda$Fn201 = null;
    static final ModuleMethod lambda$Fn202 = null;
    static final ModuleMethod lambda$Fn203 = null;
    static final ModuleMethod lambda$Fn204 = null;
    static final ModuleMethod lambda$Fn205 = null;
    static final ModuleMethod lambda$Fn206 = null;
    static final ModuleMethod lambda$Fn207 = null;
    static final ModuleMethod lambda$Fn208 = null;
    static final ModuleMethod lambda$Fn209 = null;
    static final ModuleMethod lambda$Fn21 = null;
    static final ModuleMethod lambda$Fn210 = null;
    static final ModuleMethod lambda$Fn211 = null;
    static final ModuleMethod lambda$Fn212 = null;
    static final ModuleMethod lambda$Fn213 = null;
    static final ModuleMethod lambda$Fn214 = null;
    static final ModuleMethod lambda$Fn215 = null;
    static final ModuleMethod lambda$Fn216 = null;
    static final ModuleMethod lambda$Fn217 = null;
    static final ModuleMethod lambda$Fn218 = null;
    static final ModuleMethod lambda$Fn219 = null;
    static final ModuleMethod lambda$Fn22 = null;
    static final ModuleMethod lambda$Fn220 = null;
    static final ModuleMethod lambda$Fn221 = null;
    static final ModuleMethod lambda$Fn222 = null;
    static final ModuleMethod lambda$Fn223 = null;
    static final ModuleMethod lambda$Fn224 = null;
    static final ModuleMethod lambda$Fn225 = null;
    static final ModuleMethod lambda$Fn226 = null;
    static final ModuleMethod lambda$Fn227 = null;
    static final ModuleMethod lambda$Fn228 = null;
    static final ModuleMethod lambda$Fn229 = null;
    static final ModuleMethod lambda$Fn23 = null;
    static final ModuleMethod lambda$Fn230 = null;
    static final ModuleMethod lambda$Fn24 = null;
    static final ModuleMethod lambda$Fn25 = null;
    static final ModuleMethod lambda$Fn26 = null;
    static final ModuleMethod lambda$Fn27 = null;
    static final ModuleMethod lambda$Fn28 = null;
    static final ModuleMethod lambda$Fn29 = null;
    static final ModuleMethod lambda$Fn3 = null;
    static final ModuleMethod lambda$Fn30 = null;
    static final ModuleMethod lambda$Fn31 = null;
    static final ModuleMethod lambda$Fn32 = null;
    static final ModuleMethod lambda$Fn33 = null;
    static final ModuleMethod lambda$Fn34 = null;
    static final ModuleMethod lambda$Fn35 = null;
    static final ModuleMethod lambda$Fn36 = null;
    static final ModuleMethod lambda$Fn37 = null;
    static final ModuleMethod lambda$Fn38 = null;
    static final ModuleMethod lambda$Fn39 = null;
    static final ModuleMethod lambda$Fn4 = null;
    static final ModuleMethod lambda$Fn5 = null;
    static final ModuleMethod lambda$Fn50 = null;
    static final ModuleMethod lambda$Fn51 = null;
    static final ModuleMethod lambda$Fn52 = null;
    static final ModuleMethod lambda$Fn53 = null;
    static final ModuleMethod lambda$Fn54 = null;
    static final ModuleMethod lambda$Fn55 = null;
    static final ModuleMethod lambda$Fn56 = null;
    static final ModuleMethod lambda$Fn57 = null;
    static final ModuleMethod lambda$Fn58 = null;
    static final ModuleMethod lambda$Fn59 = null;
    static final ModuleMethod lambda$Fn6 = null;
    static final ModuleMethod lambda$Fn60 = null;
    static final ModuleMethod lambda$Fn61 = null;
    static final ModuleMethod lambda$Fn62 = null;
    static final ModuleMethod lambda$Fn63 = null;
    static final ModuleMethod lambda$Fn64 = null;
    static final ModuleMethod lambda$Fn65 = null;
    static final ModuleMethod lambda$Fn66 = null;
    static final ModuleMethod lambda$Fn67 = null;
    static final ModuleMethod lambda$Fn68 = null;
    static final ModuleMethod lambda$Fn69 = null;
    static final ModuleMethod lambda$Fn7 = null;
    static final ModuleMethod lambda$Fn70 = null;
    static final ModuleMethod lambda$Fn71 = null;
    static final ModuleMethod lambda$Fn72 = null;
    static final ModuleMethod lambda$Fn73 = null;
    static final ModuleMethod lambda$Fn74 = null;
    static final ModuleMethod lambda$Fn75 = null;
    static final ModuleMethod lambda$Fn76 = null;
    static final ModuleMethod lambda$Fn77 = null;
    static final ModuleMethod lambda$Fn78 = null;
    static final ModuleMethod lambda$Fn79 = null;
    static final ModuleMethod lambda$Fn8 = null;
    static final ModuleMethod lambda$Fn80 = null;
    static final ModuleMethod lambda$Fn81 = null;
    static final ModuleMethod lambda$Fn82 = null;
    static final ModuleMethod lambda$Fn83 = null;
    static final ModuleMethod lambda$Fn84 = null;
    static final ModuleMethod lambda$Fn85 = null;
    static final ModuleMethod lambda$Fn86 = null;
    static final ModuleMethod lambda$Fn87 = null;
    static final ModuleMethod lambda$Fn88 = null;
    static final ModuleMethod lambda$Fn89 = null;
    static final ModuleMethod lambda$Fn9 = null;
    static final ModuleMethod lambda$Fn90 = null;
    static final ModuleMethod lambda$Fn91 = null;
    static final ModuleMethod lambda$Fn92 = null;
    static final ModuleMethod lambda$Fn93 = null;
    static final ModuleMethod lambda$Fn94 = null;
    static final ModuleMethod lambda$Fn95 = null;
    static final ModuleMethod lambda$Fn96 = null;
    static final ModuleMethod lambda$Fn97 = null;
    static final ModuleMethod lambda$Fn98 = null;
    static final ModuleMethod lambda$Fn99 = null;
    public Boolean $Stdebug$Mnform$St;
    public final ModuleMethod $define;
    public ActivityStarter ActivityStarter1;
    public AdMob AdMob1;
    public Clock Clock1;
    public Clock Clock2;
    public Clock ClockTransparency3;
    public final ModuleMethod ClockTransparency3$Timer;
    public File File1;
    public final ModuleMethod File1$GotText;
    public File File2;
    public final ModuleMethod File2$GotText;
    public File File3;
    public File File4;
    public File File5;
    public File File6;
    public HorizontalArrangement HorizontalArrangement11;
    public HorizontalArrangement HorizontalArrangement14;
    public HorizontalArrangement HorizontalArrangement15;
    public HorizontalArrangement HorizontalArrangement16;
    public HorizontalArrangement HorizontalArrangement17;
    public HorizontalArrangement HorizontalArrangement18;
    public HorizontalArrangement HorizontalArrangement19;
    public HorizontalArrangement HorizontalArrangement20;
    public HorizontalArrangement HorizontalArrangement21;
    public HorizontalArrangement HorizontalArrangement22;
    public HorizontalArrangement HorizontalArrangement23;
    public HorizontalArrangement HorizontalArrangement24;
    public HorizontalArrangement HorizontalArrangement28;
    public HorizontalArrangement HorizontalArrangement29;
    public HorizontalArrangement HorizontalArrangement36;
    public HorizontalArrangement HorizontalArrangement37;
    public HorizontalArrangement HorizontalArrangement38;
    public HorizontalArrangement HorizontalArrangement39;
    public HorizontalArrangement HorizontalArrangement4;
    public HorizontalScrollArrangement HorizontalScrollArrangement1;
    public Label Label1;
    public Label Label16;
    public Label Label18;
    public Label Label2;
    public Label Label20;
    public Label Label24;
    public final ModuleMethod Label24$Click;
    public Label Label3;
    public Label Label31;
    public Label Label32;
    public Label Label33;
    public Label Label34;
    public Label Label35;
    public Label Label36;
    public Label Label37;
    public Label Label38;
    public Label Label39;
    public Label Label4;
    public Label LabelPlay;
    public final ModuleMethod LabelPlay$Click;
    public Label LabelRingtoneSettings;
    public final ModuleMethod LabelRingtoneSettings$Click;
    public Label LabelSoundControls;
    public final ModuleMethod LabelSoundControls$Click;
    public Label LabelStop;
    public final ModuleMethod LabelStop$Click;
    public Notifier LanguageNotifier;
    public final ModuleMethod LanguageNotifier$AfterChoosing;
    public ListUtils ListUtils1;
    public ListViewCustom ListViewCustom1;
    public final ModuleMethod ListViewCustom1$AfterPicking;
    public Notifier Notifier1;
    public Notifier NotifierAbout;
    public final ModuleMethod NotifierAbout$AfterChoosing;
    public Notifier NotifierApplyRingtone;
    public final ModuleMethod NotifierApplyRingtone$AfterChoosing;
    public Notifier NotifierQuit;
    public final ModuleMethod NotifierQuit$AfterChoosing;
    public Player Player1;
    public final ModuleMethod Screen2$BackPressed;
    public final ModuleMethod Screen2$Initialize;
    public final ModuleMethod Screen2$InitializeMenu;
    public final ModuleMethod Screen2$MenuItemSelected;
    public final ModuleMethod Screen2$ScreenOrientationChanged;
    public VerticalArrangement SetRingtoneMenu;
    public Slider SliderVolumeAlarm;
    public final ModuleMethod SliderVolumeAlarm$PositionChanged;
    public Slider SliderVolumeMedia;
    public final ModuleMethod SliderVolumeMedia$PositionChanged;
    public Slider SliderVolumeRing;
    public final ModuleMethod SliderVolumeRing$PositionChanged;
    public Sound Sound1;
    public VerticalArrangement SoundSettingsPage;
    public HorizontalArrangement SoundSettingsPageBackground;
    public VerticalArrangement SoundSettingsPanelRingtone;
    public VerticalArrangement SoundSettingsPanelUI;
    public Spacer Spacer1;
    public Spacer Spacer2;
    public Spacer Spacer3;
    public Spacer Spacer5;
    public Spacer Spacer6;
    public Spacer Spacer7;
    public Spacer Spacer8;
    public Spinner Spinner1;
    public final ModuleMethod Spinner1$AfterSelecting;
    public TaifunFile TaifunFile1;
    public final ModuleMethod TaifunFile1$Copied;
    public TaifunSettings TaifunSettings1;
    public TinyDB TinyDB1;
    public Spinner TypeSpinner;
    public final ModuleMethod TypeSpinner$AfterSelecting;
    public VerticalArrangement VerticalArrangement12;
    public VerticalArrangement VerticalArrangement14;
    public VerticalArrangement VerticalArrangement15;
    public VerticalArrangement VerticalArrangement5;
    public VerticalArrangement VerticalArrangement8;
    public VerticalArrangement VerticalArrangement9;
    public VerticalArrangement VerticalMenuPrincipale;
    public final ModuleMethod add$Mnto$Mncomponents;
    public final ModuleMethod add$Mnto$Mnevents;
    public final ModuleMethod add$Mnto$Mnform$Mndo$Mnafter$Mncreation;
    public final ModuleMethod add$Mnto$Mnform$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvar$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvars;
    public final ModuleMethod android$Mnlog$Mnform;
    public Button btnAll;
    public final ModuleMethod btnAll$Click;
    public Button btnBabes;
    public final ModuleMethod btnBabes$Click;
    public Button btnBackup;
    public final ModuleMethod btnBackup$Click;
    public Button btnDukes;
    public final ModuleMethod btnDukes$Click;
    public Button btnEnmy;
    public final ModuleMethod btnEnmy$Click;
    public Button btnPlayPreview;
    public final ModuleMethod btnPlayPreview$Click;
    public Button btnReset;
    public final ModuleMethod btnReset$Click;
    public Button btnRestore;
    public final ModuleMethod btnRestore$Click;
    public Button btnSet;
    public final ModuleMethod btnSet$Click;
    public Button btnSetRingtone;
    public final ModuleMethod btnSetRingtone$Click;
    public Button btnSndFx;
    public final ModuleMethod btnSndFx$Click;
    public Button btnSoundClose;
    public final ModuleMethod btnSoundClose$Click;
    public Button btnStopPreview;
    public final ModuleMethod btnStopPreview$Click;
    public CheckBox ckbShowUI;
    public final ModuleMethod ckbShowUI$Changed;
    public LList components$Mnto$Mncreate;
    public final ModuleMethod dispatchEvent;
    public LList events$Mnto$Mnregister;
    public LList form$Mndo$Mnafter$Mncreation;
    public Environment form$Mnenvironment;
    public Symbol form$Mnname$Mnsymbol;
    public Environment global$Mnvar$Mnenvironment;
    public LList global$Mnvars$Mnto$Mncreate;
    public final ModuleMethod is$Mnbound$Mnin$Mnform$Mnenvironment;
    public Label lblAlarmVolume;
    public Label lblMediaVolume;
    public Label lblRingVolume;
    public final ModuleMethod lookup$Mnhandler;
    public final ModuleMethod lookup$Mnin$Mnform$Mnenvironment;
    public final ModuleMethod process$Mnexception;
    public Player randomSoundProcedurePlayer;
    public final ModuleMethod randomSoundProcedurePlayer$Completed;
    public Clock randomSoundProcedurePlayerClock;
    public final ModuleMethod randomSoundProcedurePlayerClock$Timer;
    public final ModuleMethod send$Mnerror;
    static final SimpleSymbol Lit717 = (SimpleSymbol) new SimpleSymbol("any").readResolve();
    static final SimpleSymbol Lit716 = (SimpleSymbol) new SimpleSymbol("lookup-handler").readResolve();
    static final SimpleSymbol Lit715 = (SimpleSymbol) new SimpleSymbol("dispatchEvent").readResolve();
    static final SimpleSymbol Lit714 = (SimpleSymbol) new SimpleSymbol("send-error").readResolve();
    static final SimpleSymbol Lit713 = (SimpleSymbol) new SimpleSymbol("add-to-form-do-after-creation").readResolve();
    static final SimpleSymbol Lit712 = (SimpleSymbol) new SimpleSymbol("add-to-global-vars").readResolve();
    static final SimpleSymbol Lit711 = (SimpleSymbol) new SimpleSymbol("add-to-components").readResolve();
    static final SimpleSymbol Lit710 = (SimpleSymbol) new SimpleSymbol("add-to-events").readResolve();
    static final SimpleSymbol Lit709 = (SimpleSymbol) new SimpleSymbol("add-to-global-var-environment").readResolve();
    static final SimpleSymbol Lit708 = (SimpleSymbol) new SimpleSymbol("is-bound-in-form-environment").readResolve();
    static final SimpleSymbol Lit707 = (SimpleSymbol) new SimpleSymbol("lookup-in-form-environment").readResolve();
    static final SimpleSymbol Lit706 = (SimpleSymbol) new SimpleSymbol("add-to-form-environment").readResolve();
    static final SimpleSymbol Lit705 = (SimpleSymbol) new SimpleSymbol("android-log-form").readResolve();
    static final SimpleSymbol Lit704 = (SimpleSymbol) new SimpleSymbol("Completed").readResolve();
    static final SimpleSymbol Lit703 = (SimpleSymbol) new SimpleSymbol("randomSoundProcedurePlayer$Completed").readResolve();
    static final FString Lit702 = new FString("com.google.appinventor.components.runtime.Player");
    static final FString Lit701 = new FString("com.google.appinventor.components.runtime.Player");
    static final SimpleSymbol Lit700 = (SimpleSymbol) new SimpleSymbol("randomSoundProcedurePlayerClock$Timer").readResolve();
    static final FString Lit699 = new FString("com.google.appinventor.components.runtime.Clock");
    static final FString Lit698 = new FString("com.google.appinventor.components.runtime.Clock");
    static final SimpleSymbol Lit697 = (SimpleSymbol) new SimpleSymbol("LanguageNotifier$AfterChoosing").readResolve();

    static {
        SimpleSymbol simpleSymbol = (SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_TEXT).readResolve();
        Lit33 = simpleSymbol;
        Lit696 = PairWithPosition.make(simpleSymbol, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4669987), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4669981);
        Lit695 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4669877), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4669872);
        Lit694 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4669652), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4669646);
        Lit693 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4669543), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4669538);
        Lit692 = new FString("com.google.appinventor.components.runtime.Notifier");
        Lit691 = new FString("com.google.appinventor.components.runtime.Notifier");
        Lit690 = new FString("com.google.appinventor.components.runtime.TinyDB");
        Lit689 = new FString("com.google.appinventor.components.runtime.TinyDB");
        Lit688 = (SimpleSymbol) new SimpleSymbol("Timer").readResolve();
        Lit687 = (SimpleSymbol) new SimpleSymbol("ClockTransparency3$Timer").readResolve();
        SimpleSymbol simpleSymbol2 = (SimpleSymbol) new SimpleSymbol("list").readResolve();
        Lit595 = simpleSymbol2;
        Lit686 = PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4620494);
        Lit685 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4620471), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4620467), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4620462);
        Lit684 = new FString("com.google.appinventor.components.runtime.Clock");
        Lit683 = new FString("com.google.appinventor.components.runtime.Clock");
        Lit682 = (SimpleSymbol) new SimpleSymbol("NotifierAbout$AfterChoosing").readResolve();
        SimpleSymbol simpleSymbol3 = Lit33;
        SimpleSymbol simpleSymbol4 = Lit33;
        SimpleSymbol simpleSymbol5 = Lit33;
        SimpleSymbol simpleSymbol6 = (SimpleSymbol) new SimpleSymbol("number").readResolve();
        Lit74 = simpleSymbol6;
        Lit681 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol4, PairWithPosition.make(simpleSymbol5, PairWithPosition.make(simpleSymbol6, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4567342), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4567337), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4567332), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4567326);
        Lit680 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4567146), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4567141);
        Lit679 = new FString("com.google.appinventor.components.runtime.Notifier");
        Lit678 = new FString("com.google.appinventor.components.runtime.Notifier");
        Lit677 = new FString("com.google.appinventor.components.runtime.ActivityStarter");
        Lit676 = (SimpleSymbol) new SimpleSymbol("ActivityPackage").readResolve();
        Lit675 = (SimpleSymbol) new SimpleSymbol("ActivityClass").readResolve();
        Lit674 = (SimpleSymbol) new SimpleSymbol("Action").readResolve();
        Lit673 = new FString("com.google.appinventor.components.runtime.ActivityStarter");
        Lit672 = (SimpleSymbol) new SimpleSymbol("NotifierApplyRingtone$AfterChoosing").readResolve();
        Lit671 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4493842), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4493837);
        Lit670 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4493741), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4493735);
        Lit669 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4493718), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4493712);
        Lit668 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4493595), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4493589);
        Lit667 = (SimpleSymbol) new SimpleSymbol("CopyAsync").readResolve();
        Lit666 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4493411), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4493406);
        Lit665 = new FString("com.google.appinventor.components.runtime.Notifier");
        Lit664 = new FString("com.google.appinventor.components.runtime.Notifier");
        Lit663 = (SimpleSymbol) new SimpleSymbol("AfterChoosing").readResolve();
        Lit662 = (SimpleSymbol) new SimpleSymbol("NotifierQuit$AfterChoosing").readResolve();
        Lit661 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4464739), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4464734);
        Lit660 = (SimpleSymbol) new SimpleSymbol("$choice").readResolve();
        Lit659 = new FString("com.google.appinventor.components.runtime.Notifier");
        Lit658 = new FString("com.google.appinventor.components.runtime.Notifier");
        Lit657 = new FString("com.google.appinventor.components.runtime.Notifier");
        Lit656 = (SimpleSymbol) new SimpleSymbol("Linkify").readResolve();
        Lit655 = new FString("com.google.appinventor.components.runtime.Notifier");
        Lit654 = new FString("com.puravidaapps.TaifunSettings");
        Lit653 = new FString("com.puravidaapps.TaifunSettings");
        Lit652 = (SimpleSymbol) new SimpleSymbol("Copied").readResolve();
        Lit651 = (SimpleSymbol) new SimpleSymbol("TaifunFile1$Copied").readResolve();
        SimpleSymbol simpleSymbol7 = Lit33;
        SimpleSymbol simpleSymbol8 = (SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN).readResolve();
        Lit60 = simpleSymbol8;
        Lit650 = PairWithPosition.make(simpleSymbol7, PairWithPosition.make(simpleSymbol8, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387864), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387856), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387850);
        Lit649 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387742), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387737), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387732), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387726);
        Lit648 = IntNum.make(5);
        Lit647 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387684), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387678);
        Lit646 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387459), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387454);
        Lit645 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit60, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387347), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387339), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387333);
        Lit644 = (SimpleSymbol) new SimpleSymbol("$response").readResolve();
        Lit643 = (SimpleSymbol) new SimpleSymbol("ShowAlert").readResolve();
        Lit642 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387227), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387222), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387216);
        Lit641 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387199), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4387193);
        Lit640 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4386916), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4386911);
        Lit639 = (SimpleSymbol) new SimpleSymbol("$successful").readResolve();
        Lit638 = new FString("com.puravidaapps.TaifunFile");
        Lit637 = (SimpleSymbol) new SimpleSymbol("TaifunFile1").readResolve();
        Lit636 = new FString("com.puravidaapps.TaifunFile");
        Lit635 = new FString("com.appybuilder.ListUtils.ListUtils");
        Lit634 = (SimpleSymbol) new SimpleSymbol("ListUtils1").readResolve();
        Lit633 = new FString("com.appybuilder.ListUtils.ListUtils");
        Lit632 = new FString("com.google.appinventor.components.runtime.File");
        Lit631 = (SimpleSymbol) new SimpleSymbol("File6").readResolve();
        Lit630 = new FString("com.google.appinventor.components.runtime.File");
        Lit629 = new FString("com.google.appinventor.components.runtime.File");
        Lit628 = (SimpleSymbol) new SimpleSymbol("File5").readResolve();
        Lit627 = new FString("com.google.appinventor.components.runtime.File");
        Lit626 = new FString("com.google.appinventor.components.runtime.File");
        Lit625 = (SimpleSymbol) new SimpleSymbol("File4").readResolve();
        Lit624 = new FString("com.google.appinventor.components.runtime.File");
        Lit623 = new FString("com.google.appinventor.components.runtime.File");
        Lit622 = (SimpleSymbol) new SimpleSymbol("File3").readResolve();
        Lit621 = new FString("com.google.appinventor.components.runtime.File");
        Lit620 = new FString("com.google.appinventor.components.runtime.Sound");
        Lit619 = (SimpleSymbol) new SimpleSymbol("Sound1").readResolve();
        Lit618 = new FString("com.google.appinventor.components.runtime.Sound");
        Lit617 = new FString("com.google.appinventor.components.runtime.Player");
        Lit616 = new FString("com.google.appinventor.components.runtime.Player");
        Lit615 = new FString("com.google.appinventor.components.runtime.Clock");
        Lit614 = (SimpleSymbol) new SimpleSymbol("Clock2").readResolve();
        Lit613 = new FString("com.google.appinventor.components.runtime.Clock");
        Lit612 = new FString("com.google.appinventor.components.runtime.Clock");
        Lit611 = IntNum.make(500);
        Lit610 = (SimpleSymbol) new SimpleSymbol("TimerInterval").readResolve();
        Lit609 = (SimpleSymbol) new SimpleSymbol("TimerAlwaysFires").readResolve();
        Lit608 = (SimpleSymbol) new SimpleSymbol("Clock1").readResolve();
        Lit607 = new FString("com.google.appinventor.components.runtime.Clock");
        Lit606 = (SimpleSymbol) new SimpleSymbol("File2$GotText").readResolve();
        Lit605 = PairWithPosition.make(Lit595, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4124939);
        Lit604 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4124793);
        Lit603 = new FString("com.google.appinventor.components.runtime.File");
        Lit602 = new FString("com.google.appinventor.components.runtime.File");
        Lit601 = (SimpleSymbol) new SimpleSymbol("GotText").readResolve();
        Lit600 = (SimpleSymbol) new SimpleSymbol("File1$GotText").readResolve();
        Lit599 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4097612), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4097607), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4097601);
        Lit598 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4097421), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4097416);
        Lit597 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4097289), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4097284), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4097278);
        Lit596 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4097103), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4097098);
        Lit594 = (SimpleSymbol) new SimpleSymbol("Elements").readResolve();
        Lit593 = PairWithPosition.make(Lit595, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4096893);
        Lit592 = PairWithPosition.make(Lit595, PairWithPosition.make(Lit74, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4096780), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4096773), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4096767);
        Lit591 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4096744), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4096739), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4096733);
        Lit590 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4096703), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4096698), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4096692);
        Lit589 = PairWithPosition.make(Lit595, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4096655), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4096649);
        Lit588 = (SimpleSymbol) new SimpleSymbol("$number").readResolve();
        Lit587 = PairWithPosition.make(Lit595, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4096260);
        Lit586 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4096119);
        Lit585 = (SimpleSymbol) new SimpleSymbol("$text").readResolve();
        Lit584 = new FString("com.google.appinventor.components.runtime.File");
        Lit583 = new FString("com.google.appinventor.components.runtime.File");
        Lit582 = new FString("com.google.appinventor.components.runtime.AdMob");
        Lit581 = (SimpleSymbol) new SimpleSymbol("AdUnitID").readResolve();
        Lit580 = (SimpleSymbol) new SimpleSymbol("AdEnabled").readResolve();
        Lit579 = (SimpleSymbol) new SimpleSymbol("AdMob1").readResolve();
        Lit578 = new FString("com.google.appinventor.components.runtime.AdMob");
        Lit577 = (SimpleSymbol) new SimpleSymbol("btnAll$Click").readResolve();
        Lit576 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4022447);
        Lit575 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 4022357);
        Lit574 = new FString("com.google.appinventor.components.runtime.Button");
        Lit573 = IntNum.make(new int[]{-1, 0});
        Lit572 = IntNum.make(new int[]{-16777216, 0});
        Lit571 = (SimpleSymbol) new SimpleSymbol("btnAll").readResolve();
        Lit570 = new FString("com.google.appinventor.components.runtime.Button");
        Lit569 = (SimpleSymbol) new SimpleSymbol("btnEnmy$Click").readResolve();
        Lit568 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3920056);
        Lit567 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3919962);
        Lit566 = new FString("com.google.appinventor.components.runtime.Button");
        Lit565 = (SimpleSymbol) new SimpleSymbol("btnEnmy").readResolve();
        Lit564 = new FString("com.google.appinventor.components.runtime.Button");
        Lit563 = (SimpleSymbol) new SimpleSymbol("btnBabes$Click").readResolve();
        Lit562 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3825843);
        Lit561 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3825751);
        Lit560 = new FString("com.google.appinventor.components.runtime.Button");
        Lit559 = (SimpleSymbol) new SimpleSymbol("Shape").readResolve();
        Lit558 = (SimpleSymbol) new SimpleSymbol("btnBabes").readResolve();
        Lit557 = new FString("com.google.appinventor.components.runtime.Button");
        Lit556 = (SimpleSymbol) new SimpleSymbol("btnSndFx$Click").readResolve();
        Lit555 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3731635);
        Lit554 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3731543);
        Lit553 = new FString("com.google.appinventor.components.runtime.Button");
        Lit552 = (SimpleSymbol) new SimpleSymbol("btnSndFx").readResolve();
        Lit551 = new FString("com.google.appinventor.components.runtime.Button");
        Lit550 = (SimpleSymbol) new SimpleSymbol("btnDukes$Click").readResolve();
        Lit549 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3637452);
        Lit548 = (SimpleSymbol) new SimpleSymbol("File2").readResolve();
        Lit547 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3637360);
        Lit546 = (SimpleSymbol) new SimpleSymbol("ReadFrom").readResolve();
        Lit545 = (SimpleSymbol) new SimpleSymbol("File1").readResolve();
        Lit544 = new FString("com.google.appinventor.components.runtime.Button");
        Lit543 = IntNum.make(new int[]{-1, 0});
        Lit542 = IntNum.make(80);
        Lit541 = IntNum.make(18);
        Lit540 = IntNum.make(new int[]{-16777216, 0});
        Lit539 = (SimpleSymbol) new SimpleSymbol("btnDukes").readResolve();
        Lit538 = new FString("com.google.appinventor.components.runtime.Button");
        Lit537 = new FString("com.google.appinventor.components.runtime.HorizontalScrollArrangement");
        Lit536 = (SimpleSymbol) new SimpleSymbol("HorizontalScrollArrangement1").readResolve();
        Lit535 = new FString("com.google.appinventor.components.runtime.HorizontalScrollArrangement");
        Lit534 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit533 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement11").readResolve();
        Lit532 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit531 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit530 = IntNum.make(-1050);
        Lit529 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit528 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit527 = (SimpleSymbol) new SimpleSymbol("Spacer3").readResolve();
        Lit526 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit525 = (SimpleSymbol) new SimpleSymbol("btnSetRingtone$Click").readResolve();
        Lit524 = PairWithPosition.make(Lit60, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3404226);
        Lit523 = PairWithPosition.make(Lit595, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3404058);
        Lit522 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3404035), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3404031), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3404027), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3404022);
        Lit521 = DFloNum.make(0.5d);
        Lit520 = IntNum.make(255);
        Lit519 = (SimpleSymbol) new SimpleSymbol("ClockTransparency3").readResolve();
        Lit518 = new FString("com.google.appinventor.components.runtime.Button");
        Lit517 = IntNum.make(new int[]{-1, 0});
        Lit516 = IntNum.make(48);
        Lit515 = IntNum.make(new int[]{Component.COLOR_ORANGE, 0});
        Lit514 = new FString("com.google.appinventor.components.runtime.Button");
        Lit513 = (SimpleSymbol) new SimpleSymbol("Label24$Click").readResolve();
        Lit512 = (SimpleSymbol) new SimpleSymbol("PerformClick").readResolve();
        Lit511 = (SimpleSymbol) new SimpleSymbol("btnSetRingtone").readResolve();
        Lit510 = new FString("com.google.appinventor.components.runtime.Label");
        Lit509 = IntNum.make(new int[]{-1, 0});
        Lit508 = IntNum.make(16);
        Lit507 = (SimpleSymbol) new SimpleSymbol("Label24").readResolve();
        Lit506 = new FString("com.google.appinventor.components.runtime.Label");
        Lit505 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit504 = (SimpleSymbol) new SimpleSymbol("VerticalArrangement8").readResolve();
        Lit503 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit502 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit501 = (SimpleSymbol) new SimpleSymbol("Spacer2").readResolve();
        Lit500 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit499 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit498 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement23").readResolve();
        Lit497 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit496 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit495 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit494 = new FString("com.google.appinventor.components.runtime.Label");
        Lit493 = IntNum.make(new int[]{Component.COLOR_ORANGE, 0});
        Lit492 = new FString("com.google.appinventor.components.runtime.Label");
        Lit491 = (SimpleSymbol) new SimpleSymbol("btnReset$Click").readResolve();
        Lit490 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3040030), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3040025), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3040019);
        Lit489 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3039839), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3039834);
        Lit488 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3039707), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3039702), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3039696);
        Lit487 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3039521), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 3039516);
        Lit486 = new FString("com.google.appinventor.components.runtime.Button");
        Lit485 = IntNum.make(new int[]{-1, 0});
        Lit484 = IntNum.make(new int[]{Component.COLOR_ORANGE, 0});
        Lit483 = (SimpleSymbol) new SimpleSymbol("btnReset").readResolve();
        Lit482 = new FString("com.google.appinventor.components.runtime.Button");
        Lit481 = (SimpleSymbol) new SimpleSymbol("btnSet$Click").readResolve();
        Lit480 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit60, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979711), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979703), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979698), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979693), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979688), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979682);
        Lit479 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979632), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979627), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979622), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979617), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979611);
        Lit478 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979316), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979311);
        Lit477 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit60, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979197), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979189), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979184), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979179), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979174), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979168);
        Lit476 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979122), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979117), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979112), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979107), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2979101);
        Lit475 = (SimpleSymbol) new SimpleSymbol("NotifierApplyRingtone").readResolve();
        Lit474 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978829), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978824);
        Lit473 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978705), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978700), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978695), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978689);
        Lit472 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978483), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978478);
        Lit471 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978364), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978359), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978354), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978348);
        Lit470 = (SimpleSymbol) new SimpleSymbol("ShowMessageDialog").readResolve();
        Lit469 = (SimpleSymbol) new SimpleSymbol("Notifier1").readResolve();
        Lit468 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978156), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978151);
        Lit467 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978035), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2978030);
        Lit466 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2977919), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2977914);
        Lit465 = new FString("com.google.appinventor.components.runtime.Button");
        Lit464 = IntNum.make(new int[]{-1, 0});
        Lit463 = IntNum.make(new int[]{Component.COLOR_ORANGE, 0});
        Lit462 = new FString("com.google.appinventor.components.runtime.Button");
        Lit461 = (SimpleSymbol) new SimpleSymbol("TypeSpinner$AfterSelecting").readResolve();
        Lit460 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2916647), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2916642);
        Lit459 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2916531), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2916526);
        Lit458 = (SimpleSymbol) new SimpleSymbol("$selection").readResolve();
        Lit457 = new FString("com.google.appinventor.components.runtime.Spinner");
        Lit456 = IntNum.make(new int[]{-4287232, 0});
        Lit455 = new FString("com.google.appinventor.components.runtime.Spinner");
        Lit454 = new FString("com.google.appinventor.components.runtime.Label");
        Lit453 = new FString("com.google.appinventor.components.runtime.Label");
        Lit452 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit451 = IntNum.make(2147469312);
        Lit450 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement14").readResolve();
        Lit449 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit448 = new FString("com.google.appinventor.components.runtime.Label");
        Lit447 = IntNum.make(new int[]{-1, 0});
        Lit446 = (SimpleSymbol) new SimpleSymbol("TextAlignment").readResolve();
        Lit445 = new FString("com.google.appinventor.components.runtime.Label");
        Lit444 = new FString("com.google.appinventor.components.runtime.Label");
        Lit443 = IntNum.make(new int[]{-1, 0});
        Lit442 = new FString("com.google.appinventor.components.runtime.Label");
        Lit441 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit440 = IntNum.make(new int[]{-16777216, 0});
        Lit439 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement4").readResolve();
        Lit438 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit437 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit436 = IntNum.make(16777215);
        Lit435 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit434 = (SimpleSymbol) new SimpleSymbol("AfterPicking").readResolve();
        Lit433 = (SimpleSymbol) new SimpleSymbol("ListViewCustom1$AfterPicking").readResolve();
        Lit432 = (SimpleSymbol) new SimpleSymbol("Start").readResolve();
        Lit431 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2593582), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2593577);
        Lit430 = (SimpleSymbol) new SimpleSymbol("TypeSpinner").readResolve();
        Lit429 = (SimpleSymbol) new SimpleSymbol("Label2").readResolve();
        Lit428 = (SimpleSymbol) new SimpleSymbol("Label1").readResolve();
        Lit427 = PairWithPosition.make(Lit595, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2593321), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2593315);
        Lit426 = PairWithPosition.make(Lit595, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2593097), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2593091);
        Lit425 = (SimpleSymbol) new SimpleSymbol("$name").readResolve();
        Lit424 = (SimpleSymbol) new SimpleSymbol("Player1").readResolve();
        Lit423 = PairWithPosition.make(Lit595, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2592928), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2592922);
        Lit422 = (SimpleSymbol) new SimpleSymbol("SelectionIndex").readResolve();
        Lit421 = new FString("com.google.appinventor.components.runtime.ListViewCustom");
        Lit420 = IntNum.make(1053609164);
        Lit419 = (SimpleSymbol) new SimpleSymbol("SelectionColor").readResolve();
        Lit418 = IntNum.make(-1078);
        Lit417 = IntNum.make(754974720);
        Lit416 = (SimpleSymbol) new SimpleSymbol("ListViewCustom1").readResolve();
        Lit415 = new FString("com.google.appinventor.components.runtime.ListViewCustom");
        Lit414 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit413 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit412 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit411 = IntNum.make(24);
        Lit410 = IntNum.make(new int[]{Component.COLOR_GRAY, 0});
        Lit409 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement39").readResolve();
        Lit408 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit407 = (SimpleSymbol) new SimpleSymbol("btnStopPreview$Click").readResolve();
        Lit406 = new FString("com.google.appinventor.components.runtime.Button");
        Lit405 = IntNum.make(-1020);
        Lit404 = (SimpleSymbol) new SimpleSymbol("btnStopPreview").readResolve();
        Lit403 = new FString("com.google.appinventor.components.runtime.Button");
        Lit402 = (SimpleSymbol) new SimpleSymbol("btnPlayPreview$Click").readResolve();
        Lit401 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2396277);
        Lit400 = new FString("com.google.appinventor.components.runtime.Button");
        Lit399 = IntNum.make(-1020);
        Lit398 = (SimpleSymbol) new SimpleSymbol("btnPlayPreview").readResolve();
        Lit397 = new FString("com.google.appinventor.components.runtime.Button");
        Lit396 = (SimpleSymbol) new SimpleSymbol("btnBackup$Click").readResolve();
        Lit395 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2343565), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2343559);
        Lit394 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2343426), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2343420);
        Lit393 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2343280), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2343274);
        Lit392 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2343145), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2343139);
        Lit391 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2343129);
        Lit390 = (SimpleSymbol) new SimpleSymbol("StoreValue").readResolve();
        Lit389 = new FString("com.google.appinventor.components.runtime.Button");
        Lit388 = (SimpleSymbol) new SimpleSymbol("btnBackup").readResolve();
        Lit387 = new FString("com.google.appinventor.components.runtime.Button");
        Lit386 = (SimpleSymbol) new SimpleSymbol("btnRestore$Click").readResolve();
        Lit385 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2306694), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2306688);
        Lit384 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2306555), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2306549);
        Lit383 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2306409), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2306403);
        Lit382 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2306273), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2306268), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2306262);
        Lit381 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2306215), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2306209);
        Lit380 = (SimpleSymbol) new SimpleSymbol("RingtoneSet").readResolve();
        Lit379 = new FString("com.google.appinventor.components.runtime.Button");
        Lit378 = (SimpleSymbol) new SimpleSymbol("btnRestore").readResolve();
        Lit377 = new FString("com.google.appinventor.components.runtime.Button");
        Lit376 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit375 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement29").readResolve();
        Lit374 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit373 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit372 = (SimpleSymbol) new SimpleSymbol("VerticalArrangement12").readResolve();
        Lit371 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit370 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit369 = (SimpleSymbol) new SimpleSymbol("Spacer7").readResolve();
        Lit368 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit367 = (SimpleSymbol) new SimpleSymbol("LabelStop$Click").readResolve();
        Lit366 = (SimpleSymbol) new SimpleSymbol("RingtoneStop").readResolve();
        Lit365 = new FString("com.google.appinventor.components.runtime.Label");
        Lit364 = IntNum.make(new int[]{-65536, 0});
        Lit363 = IntNum.make(1358888960);
        Lit362 = (SimpleSymbol) new SimpleSymbol("LabelStop").readResolve();
        Lit361 = new FString("com.google.appinventor.components.runtime.Label");
        Lit360 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit359 = (SimpleSymbol) new SimpleSymbol("Spacer6").readResolve();
        Lit358 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit357 = (SimpleSymbol) new SimpleSymbol("LabelPlay$Click").readResolve();
        Lit356 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 2068597);
        Lit355 = (SimpleSymbol) new SimpleSymbol("RingtonePlay").readResolve();
        Lit354 = new FString("com.google.appinventor.components.runtime.Label");
        Lit353 = IntNum.make(new int[]{Component.COLOR_GREEN, 0});
        Lit352 = (SimpleSymbol) new SimpleSymbol("HTMLFormat").readResolve();
        Lit351 = (SimpleSymbol) new SimpleSymbol("FontTypefaceCustom").readResolve();
        Lit350 = IntNum.make(38);
        Lit349 = IntNum.make(1342242560);
        Lit348 = (SimpleSymbol) new SimpleSymbol("LabelPlay").readResolve();
        Lit347 = new FString("com.google.appinventor.components.runtime.Label");
        Lit346 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit345 = IntNum.make(10);
        Lit344 = (SimpleSymbol) new SimpleSymbol("Spacer5").readResolve();
        Lit343 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit342 = (SimpleSymbol) new SimpleSymbol("AfterSelecting").readResolve();
        Lit341 = (SimpleSymbol) new SimpleSymbol("Spinner1$AfterSelecting").readResolve();
        Lit340 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 1962141);
        Lit339 = new FString("com.google.appinventor.components.runtime.Spinner");
        Lit338 = (SimpleSymbol) new SimpleSymbol("Prompt").readResolve();
        Lit337 = (SimpleSymbol) new SimpleSymbol("ElementsFromString").readResolve();
        Lit336 = new FString("com.google.appinventor.components.runtime.Spinner");
        Lit335 = new FString("com.google.appinventor.components.runtime.Label");
        Lit334 = new FString("com.google.appinventor.components.runtime.Label");
        Lit333 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit332 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement28").readResolve();
        Lit331 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit330 = new FString("com.google.appinventor.components.runtime.Label");
        Lit329 = new FString("com.google.appinventor.components.runtime.Label");
        Lit328 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit327 = IntNum.make(new int[]{Component.COLOR_GRAY, 0});
        Lit326 = (SimpleSymbol) new SimpleSymbol("VerticalArrangement15").readResolve();
        Lit325 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit324 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit323 = (SimpleSymbol) new SimpleSymbol("Spacer8").readResolve();
        Lit322 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit321 = new FString("com.google.appinventor.components.runtime.Label");
        Lit320 = new FString("com.google.appinventor.components.runtime.Label");
        Lit319 = new FString("com.google.appinventor.components.runtime.Label");
        Lit318 = new FString("com.google.appinventor.components.runtime.Label");
        Lit317 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit316 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement38").readResolve();
        Lit315 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit314 = new FString("com.google.appinventor.components.runtime.Label");
        Lit313 = new FString("com.google.appinventor.components.runtime.Label");
        Lit312 = new FString("com.google.appinventor.components.runtime.Label");
        Lit311 = new FString("com.google.appinventor.components.runtime.Label");
        Lit310 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit309 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement37").readResolve();
        Lit308 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit307 = new FString("com.google.appinventor.components.runtime.Label");
        Lit306 = (SimpleSymbol) new SimpleSymbol("MarqueeEnabled").readResolve();
        Lit305 = new FString("com.google.appinventor.components.runtime.Label");
        Lit304 = new FString("com.google.appinventor.components.runtime.Label");
        Lit303 = new FString("com.google.appinventor.components.runtime.Label");
        Lit302 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit301 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement36").readResolve();
        Lit300 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit299 = new FString("com.google.appinventor.components.runtime.Label");
        Lit298 = (SimpleSymbol) new SimpleSymbol("HasMargins").readResolve();
        Lit297 = DFloNum.make(18);
        Lit296 = new FString("com.google.appinventor.components.runtime.Label");
        Lit295 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit294 = (SimpleSymbol) new SimpleSymbol("VerticalArrangement14").readResolve();
        Lit293 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit292 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit291 = IntNum.make(16777215);
        Lit290 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit289 = (SimpleSymbol) new SimpleSymbol("SliderVolumeAlarm$PositionChanged").readResolve();
        Lit288 = PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 1290697);
        Lit287 = PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 1290386);
        Lit286 = new FString("com.google.appinventor.components.runtime.Slider");
        Lit285 = new FString("com.google.appinventor.components.runtime.Slider");
        Lit284 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit283 = IntNum.make(-1090);
        Lit282 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement20").readResolve();
        Lit281 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit280 = new FString("com.google.appinventor.components.runtime.Label");
        Lit279 = new FString("com.google.appinventor.components.runtime.Label");
        Lit278 = new FString("com.google.appinventor.components.runtime.Label");
        Lit277 = new FString("com.google.appinventor.components.runtime.Label");
        Lit276 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit275 = IntNum.make(-1090);
        Lit274 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement19").readResolve();
        Lit273 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit272 = (SimpleSymbol) new SimpleSymbol("SliderVolumeMedia$PositionChanged").readResolve();
        Lit271 = PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 1106377);
        Lit270 = PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 1106066);
        Lit269 = new FString("com.google.appinventor.components.runtime.Slider");
        Lit268 = new FString("com.google.appinventor.components.runtime.Slider");
        Lit267 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit266 = IntNum.make(-1090);
        Lit265 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement18").readResolve();
        Lit264 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit263 = new FString("com.google.appinventor.components.runtime.Label");
        Lit262 = new FString("com.google.appinventor.components.runtime.Label");
        Lit261 = new FString("com.google.appinventor.components.runtime.Label");
        Lit260 = new FString("com.google.appinventor.components.runtime.Label");
        Lit259 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit258 = IntNum.make(-1090);
        Lit257 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement17").readResolve();
        Lit256 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit255 = (SimpleSymbol) new SimpleSymbol("PositionChanged").readResolve();
        Lit254 = (SimpleSymbol) new SimpleSymbol("SliderVolumeRing$PositionChanged").readResolve();
        Lit253 = PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 922054);
        Lit252 = (SimpleSymbol) new SimpleSymbol("Volume").readResolve();
        Lit251 = PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 921745);
        Lit250 = (SimpleSymbol) new SimpleSymbol("$thumbPosition").readResolve();
        Lit249 = new FString("com.google.appinventor.components.runtime.Slider");
        Lit248 = (SimpleSymbol) new SimpleSymbol("MinValue").readResolve();
        Lit247 = IntNum.make(100);
        Lit246 = (SimpleSymbol) new SimpleSymbol("MaxValue").readResolve();
        Lit245 = new FString("com.google.appinventor.components.runtime.Slider");
        Lit244 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit243 = IntNum.make(-1090);
        Lit242 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement16").readResolve();
        Lit241 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit240 = new FString("com.google.appinventor.components.runtime.Label");
        Lit239 = new FString("com.google.appinventor.components.runtime.Label");
        Lit238 = new FString("com.google.appinventor.components.runtime.Label");
        Lit237 = new FString("com.google.appinventor.components.runtime.Label");
        Lit236 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit235 = IntNum.make(-1090);
        Lit234 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement15").readResolve();
        Lit233 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit232 = (SimpleSymbol) new SimpleSymbol("Changed").readResolve();
        Lit231 = (SimpleSymbol) new SimpleSymbol("ckbShowUI$Changed").readResolve();
        Lit230 = new FString("com.google.appinventor.components.runtime.CheckBox");
        Lit229 = new FString("com.google.appinventor.components.runtime.CheckBox");
        Lit228 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit227 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement22").readResolve();
        Lit226 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit225 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit224 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit223 = (SimpleSymbol) new SimpleSymbol("btnSoundClose$Click").readResolve();
        Lit222 = new FString("com.google.appinventor.components.runtime.Button");
        Lit221 = IntNum.make(30);
        Lit220 = (SimpleSymbol) new SimpleSymbol("FontTypeface").readResolve();
        Lit219 = IntNum.make(9);
        Lit218 = (SimpleSymbol) new SimpleSymbol("FontSize").readResolve();
        Lit217 = (SimpleSymbol) new SimpleSymbol("FontBold").readResolve();
        Lit216 = (SimpleSymbol) new SimpleSymbol("btnSoundClose").readResolve();
        Lit215 = new FString("com.google.appinventor.components.runtime.Button");
        Lit214 = (SimpleSymbol) new SimpleSymbol("LabelRingtoneSettings$Click").readResolve();
        Lit213 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 541547);
        Lit212 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 541409);
        Lit211 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 541264);
        Lit210 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 541123);
        Lit209 = IntNum.make(Component.COLOR_ORANGE);
        Lit208 = IntNum.make(-16777216);
        Lit207 = new FString("com.google.appinventor.components.runtime.Label");
        Lit206 = new FString("com.google.appinventor.components.runtime.Label");
        Lit205 = (SimpleSymbol) new SimpleSymbol("Click").readResolve();
        Lit204 = (SimpleSymbol) new SimpleSymbol("LabelSoundControls$Click").readResolve();
        Lit203 = IntNum.make(-16777216);
        Lit202 = IntNum.make(Component.COLOR_ORANGE);
        Lit201 = (SimpleSymbol) new SimpleSymbol("SoundSettingsPanelRingtone").readResolve();
        Lit200 = (SimpleSymbol) new SimpleSymbol("SoundSettingsPanelUI").readResolve();
        Lit199 = new FString("com.google.appinventor.components.runtime.Label");
        Lit198 = IntNum.make(new int[]{Component.COLOR_ORANGE, 0});
        Lit197 = (SimpleSymbol) new SimpleSymbol("TextColor").readResolve();
        Lit196 = new FString("com.google.appinventor.components.runtime.Label");
        Lit195 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit194 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement24").readResolve();
        Lit193 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit192 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit191 = IntNum.make(new int[]{Component.COLOR_GRAY, 0});
        Lit190 = (SimpleSymbol) new SimpleSymbol("HorizontalArrangement21").readResolve();
        Lit189 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit188 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit187 = (SimpleSymbol) new SimpleSymbol("IsCard").readResolve();
        Lit186 = IntNum.make(new int[]{Component.COLOR_LTGRAY, 0});
        Lit185 = (SimpleSymbol) new SimpleSymbol("BackgroundColor").readResolve();
        Lit184 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit183 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit182 = IntNum.make(2);
        Lit181 = (SimpleSymbol) new SimpleSymbol("AlignHorizontal").readResolve();
        Lit180 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit179 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit178 = IntNum.make(-2);
        Lit177 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit176 = (SimpleSymbol) new SimpleSymbol("ScreenOrientationChanged").readResolve();
        Lit175 = (SimpleSymbol) new SimpleSymbol("Screen2$ScreenOrientationChanged").readResolve();
        Lit174 = (SimpleSymbol) new SimpleSymbol("Initialize").readResolve();
        Lit173 = (SimpleSymbol) new SimpleSymbol("Screen2$Initialize").readResolve();
        Lit172 = PairWithPosition.make(Lit74, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 185533), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 185525);
        Lit171 = (SimpleSymbol) new SimpleSymbol("lblAlarmVolume").readResolve();
        Lit170 = (SimpleSymbol) new SimpleSymbol("VolumeAlarm").readResolve();
        Lit169 = (SimpleSymbol) new SimpleSymbol("SliderVolumeAlarm").readResolve();
        Lit168 = (SimpleSymbol) new SimpleSymbol("lblRingVolume").readResolve();
        Lit167 = (SimpleSymbol) new SimpleSymbol("VolumeRing").readResolve();
        Lit166 = (SimpleSymbol) new SimpleSymbol("SliderVolumeRing").readResolve();
        Lit165 = (SimpleSymbol) new SimpleSymbol("lblMediaVolume").readResolve();
        Lit164 = (SimpleSymbol) new SimpleSymbol("VolumeMusic").readResolve();
        Lit163 = (SimpleSymbol) new SimpleSymbol("ThumbPosition").readResolve();
        Lit162 = (SimpleSymbol) new SimpleSymbol("SliderVolumeMedia").readResolve();
        Lit161 = (SimpleSymbol) new SimpleSymbol("Checked").readResolve();
        Lit160 = (SimpleSymbol) new SimpleSymbol("ShowUI").readResolve();
        Lit159 = (SimpleSymbol) new SimpleSymbol("Enabled").readResolve();
        Lit158 = (SimpleSymbol) new SimpleSymbol("btnSet").readResolve();
        Lit157 = PairWithPosition.make(Lit60, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 184550);
        Lit156 = (SimpleSymbol) new SimpleSymbol("MenuShow").readResolve();
        Lit155 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 184440), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 184434);
        Lit154 = (SimpleSymbol) new SimpleSymbol("GetValue").readResolve();
        Lit153 = (SimpleSymbol) new SimpleSymbol("TinyDB1").readResolve();
        Lit152 = (SimpleSymbol) new SimpleSymbol("BackPressed").readResolve();
        Lit151 = (SimpleSymbol) new SimpleSymbol("Screen2$BackPressed").readResolve();
        Lit150 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 176897), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 176892);
        Lit149 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 176552), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 176547);
        Lit148 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit60, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 176434), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 176426), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 176421), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 176416), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 176411), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 176405);
        Lit147 = (SimpleSymbol) new SimpleSymbol("NotifierQuit").readResolve();
        Lit146 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 176248), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 176243);
        Lit145 = (SimpleSymbol) new SimpleSymbol("InitializeMenu").readResolve();
        Lit144 = (SimpleSymbol) new SimpleSymbol("Screen2$InitializeMenu").readResolve();
        Lit143 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 168203), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 168198);
        Lit142 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 168042), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 168037);
        Lit141 = (SimpleSymbol) new SimpleSymbol("MenuItemSelected").readResolve();
        Lit140 = (SimpleSymbol) new SimpleSymbol("Screen2$MenuItemSelected").readResolve();
        Lit139 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 163455), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 163450);
        Lit138 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 163350), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 163345);
        Lit137 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit60, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 163216), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 163208), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 163203), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 163198), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 163193), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 163187);
        Lit136 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162996), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162991);
        Lit135 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit60, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162877), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162869), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162864), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162859), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162854), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162848);
        Lit134 = (SimpleSymbol) new SimpleSymbol("NotifierAbout").readResolve();
        Lit133 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162665), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162660);
        Lit132 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162544), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162539);
        Lit131 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162432), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162427);
        Lit130 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit60, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162301), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162293), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162288), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162283), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162278), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162272);
        Lit129 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162213), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162208), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 162202);
        Lit128 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161961), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161956);
        Lit127 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit60, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161842), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161834), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161829), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161824), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161819), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161813);
        Lit126 = IntNum.make(1);
        Lit125 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161754), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161749), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161743);
        Lit124 = (SimpleSymbol) new SimpleSymbol("ShowChooseDialog").readResolve();
        Lit123 = (SimpleSymbol) new SimpleSymbol("LanguageNotifier").readResolve();
        Lit122 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161513), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161508);
        Lit121 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161392), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161387);
        Lit120 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161287), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161282);
        Lit119 = (SimpleSymbol) new SimpleSymbol("StartActivity").readResolve();
        Lit118 = (SimpleSymbol) new SimpleSymbol("ActivityStarter1").readResolve();
        Lit117 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161064), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 161059);
        Lit116 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 160945), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 160940);
        Lit115 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 160796);
        Lit114 = (SimpleSymbol) new SimpleSymbol("Label39").readResolve();
        Lit113 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 160658);
        Lit112 = (SimpleSymbol) new SimpleSymbol("Label38").readResolve();
        Lit111 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 160513);
        Lit110 = (SimpleSymbol) new SimpleSymbol("Label37").readResolve();
        Lit109 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 160372);
        Lit108 = (SimpleSymbol) new SimpleSymbol("Selection").readResolve();
        Lit107 = (SimpleSymbol) new SimpleSymbol("Spinner1").readResolve();
        Lit106 = (SimpleSymbol) new SimpleSymbol("RingtoneGet").readResolve();
        Lit105 = (SimpleSymbol) new SimpleSymbol("TaifunSettings1").readResolve();
        Lit104 = (SimpleSymbol) new SimpleSymbol("Label35").readResolve();
        Lit103 = (SimpleSymbol) new SimpleSymbol("SoundSettingsPageBackground").readResolve();
        Lit102 = (SimpleSymbol) new SimpleSymbol("SoundSettingsPage").readResolve();
        Lit101 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 159987), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 159982);
        Lit100 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 159868), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 159863);
        Lit99 = (SimpleSymbol) new SimpleSymbol("$menuItem").readResolve();
        Lit98 = (SimpleSymbol) new SimpleSymbol("TitleVisible").readResolve();
        Lit97 = (SimpleSymbol) new SimpleSymbol("Title").readResolve();
        Lit96 = (SimpleSymbol) new SimpleSymbol("Sizing").readResolve();
        Lit95 = (SimpleSymbol) new SimpleSymbol("Scrollable").readResolve();
        Lit94 = (SimpleSymbol) new SimpleSymbol("ScreenOrientation").readResolve();
        Lit93 = (SimpleSymbol) new SimpleSymbol("AppName").readResolve();
        Lit92 = IntNum.make(3);
        Lit91 = (SimpleSymbol) new SimpleSymbol("AlignVertical").readResolve();
        Lit90 = (SimpleSymbol) new SimpleSymbol("g$selectedFilename").readResolve();
        Lit89 = (SimpleSymbol) new SimpleSymbol("g$listQuotes").readResolve();
        Lit88 = (SimpleSymbol) new SimpleSymbol("g$lengthOfFilenames").readResolve();
        Lit87 = IntNum.make(0);
        Lit86 = (SimpleSymbol) new SimpleSymbol("g$lengthOfQuotes").readResolve();
        Lit85 = (SimpleSymbol) new SimpleSymbol("g$selectedType").readResolve();
        Lit84 = (SimpleSymbol) new SimpleSymbol("g$listFileName").readResolve();
        Lit83 = (SimpleSymbol) new SimpleSymbol("g$activatedList").readResolve();
        Lit82 = (SimpleSymbol) new SimpleSymbol("g$selectedSound").readResolve();
        Lit81 = (SimpleSymbol) new SimpleSymbol("VerticalArrangement5").readResolve();
        Lit80 = (SimpleSymbol) new SimpleSymbol("VerticalMenuPrincipale").readResolve();
        Lit79 = (SimpleSymbol) new SimpleSymbol("Visible").readResolve();
        Lit78 = (SimpleSymbol) new SimpleSymbol("SetRingtoneMenu").readResolve();
        Lit77 = (SimpleSymbol) new SimpleSymbol("p$switchPage").readResolve();
        Lit76 = PairWithPosition.make(Lit74, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 61591), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 61583);
        Lit75 = IntNum.make(42);
        Lit73 = IntNum.make(50);
        Lit72 = (SimpleSymbol) new SimpleSymbol("HeightPercent").readResolve();
        Lit71 = (SimpleSymbol) new SimpleSymbol("Spacer1").readResolve();
        Lit70 = (SimpleSymbol) new SimpleSymbol("Image").readResolve();
        Lit69 = (SimpleSymbol) new SimpleSymbol("VerticalArrangement9").readResolve();
        Lit68 = PairWithPosition.make(Lit74, PairWithPosition.make(Lit74, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 61591), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 61583);
        Lit67 = (SimpleSymbol) new SimpleSymbol("Height").readResolve();
        Lit66 = (SimpleSymbol) new SimpleSymbol("Width").readResolve();
        Lit65 = (SimpleSymbol) new SimpleSymbol("p$backgroundSwitcher").readResolve();
        Lit64 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 57437);
        Lit63 = PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 57437);
        Lit62 = (SimpleSymbol) new SimpleSymbol("p$reload2").readResolve();
        Lit61 = (SimpleSymbol) new SimpleSymbol("p$reload").readResolve();
        Lit59 = (SimpleSymbol) new SimpleSymbol("TimerEnabled").readResolve();
        Lit58 = (SimpleSymbol) new SimpleSymbol("randomSoundProcedurePlayerClock").readResolve();
        Lit57 = (SimpleSymbol) new SimpleSymbol("Source").readResolve();
        Lit56 = (SimpleSymbol) new SimpleSymbol("randomSoundProcedurePlayer").readResolve();
        Lit55 = (SimpleSymbol) new SimpleSymbol("p$randomSoundProcedurePlay").readResolve();
        Lit54 = PairWithPosition.make(Lit595, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45372);
        Lit53 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45348), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45344), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45340), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45336), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45332), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45328), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45323);
        Lit52 = PairWithPosition.make(Lit595, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45372);
        Lit51 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45348), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45344), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45340), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45336), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45332), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45328), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 45323);
        Lit50 = (SimpleSymbol) new SimpleSymbol("g$randomSound").readResolve();
        Lit49 = (SimpleSymbol) new SimpleSymbol("p$randomSoundProcedure").readResolve();
        Lit48 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 42094), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 42089);
        Lit47 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 41096), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 41091);
        Lit46 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 42094), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 42089);
        Lit45 = (SimpleSymbol) new SimpleSymbol("Label36").readResolve();
        Lit44 = (SimpleSymbol) new SimpleSymbol("Label34").readResolve();
        Lit43 = (SimpleSymbol) new SimpleSymbol("Label33").readResolve();
        Lit42 = (SimpleSymbol) new SimpleSymbol("Label32").readResolve();
        Lit41 = (SimpleSymbol) new SimpleSymbol("Label31").readResolve();
        Lit40 = (SimpleSymbol) new SimpleSymbol("Label20").readResolve();
        Lit39 = (SimpleSymbol) new SimpleSymbol("Label18").readResolve();
        Lit38 = (SimpleSymbol) new SimpleSymbol("Label16").readResolve();
        Lit37 = (SimpleSymbol) new SimpleSymbol("ckbShowUI").readResolve();
        Lit36 = (SimpleSymbol) new SimpleSymbol("LabelRingtoneSettings").readResolve();
        Lit35 = (SimpleSymbol) new SimpleSymbol("LabelSoundControls").readResolve();
        Lit34 = (SimpleSymbol) new SimpleSymbol("Label4").readResolve();
        Lit32 = (SimpleSymbol) new SimpleSymbol("Text").readResolve();
        Lit31 = (SimpleSymbol) new SimpleSymbol("Label3").readResolve();
        Lit30 = PairWithPosition.make(Lit717, PairWithPosition.make(Lit717, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 41096), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 41091);
        Lit29 = (SimpleSymbol) new SimpleSymbol("g$languageGlobal").readResolve();
        Lit28 = (SimpleSymbol) new SimpleSymbol("p$LabelLanguageProcedure").readResolve();
        Lit27 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37522), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37516);
        Lit26 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37430), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37424);
        Lit25 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37331), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37325);
        Lit24 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37239), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37233);
        Lit23 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37133), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37127);
        Lit22 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37522), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37516);
        Lit21 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37430), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37424);
        Lit20 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37331), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37325);
        Lit19 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37239), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37233);
        Lit18 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37133), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 37127);
        Lit17 = (SimpleSymbol) new SimpleSymbol("p$createCustomMenu1").readResolve();
        Lit16 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33416), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33410);
        Lit15 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33322), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33316);
        Lit14 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33231), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33225);
        Lit13 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33137), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33131);
        Lit12 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33030), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33024);
        Lit11 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33416), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33410);
        Lit10 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33322), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33316);
        Lit9 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33231), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33225);
        Lit8 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33137), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33131);
        Lit7 = PairWithPosition.make(Lit33, PairWithPosition.make(Lit33, LList.Empty, "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33030), "/tmp/1522118758786_0.647953327152286-0/youngandroidproject/../src/com/appybuilder/fgouin2014/DNK_09_BETA_C/Screen2.yail", 33024);
        Lit6 = (SimpleSymbol) new SimpleSymbol("MenuItemAdd").readResolve();
        Lit5 = (SimpleSymbol) new SimpleSymbol("MenuClearAll").readResolve();
        Lit4 = (SimpleSymbol) new SimpleSymbol("MenuReset").readResolve();
        Lit3 = (SimpleSymbol) new SimpleSymbol("p$createCustomMenu").readResolve();
        Lit2 = (SimpleSymbol) new SimpleSymbol("*the-null-value*").readResolve();
        Lit1 = (SimpleSymbol) new SimpleSymbol("getMessage").readResolve();
        Lit0 = (SimpleSymbol) new SimpleSymbol("Screen2").readResolve();
    }

    public Screen2() {
        ModuleInfo.register(this);
        frame frameVar = new frame();
        frameVar.$main = this;
        this.android$Mnlog$Mnform = new ModuleMethod(frameVar, 11, Lit705, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnform$Mnenvironment = new ModuleMethod(frameVar, 12, Lit706, 8194);
        this.lookup$Mnin$Mnform$Mnenvironment = new ModuleMethod(frameVar, 13, Lit707, 8193);
        this.is$Mnbound$Mnin$Mnform$Mnenvironment = new ModuleMethod(frameVar, 15, Lit708, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnglobal$Mnvar$Mnenvironment = new ModuleMethod(frameVar, 16, Lit709, 8194);
        this.add$Mnto$Mnevents = new ModuleMethod(frameVar, 17, Lit710, 8194);
        this.add$Mnto$Mncomponents = new ModuleMethod(frameVar, 18, Lit711, 16388);
        this.add$Mnto$Mnglobal$Mnvars = new ModuleMethod(frameVar, 19, Lit712, 8194);
        this.add$Mnto$Mnform$Mndo$Mnafter$Mncreation = new ModuleMethod(frameVar, 20, Lit713, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.send$Mnerror = new ModuleMethod(frameVar, 21, Lit714, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.process$Mnexception = new ModuleMethod(frameVar, 22, "process-exception", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.dispatchEvent = new ModuleMethod(frameVar, 23, Lit715, 16388);
        this.lookup$Mnhandler = new ModuleMethod(frameVar, 24, Lit716, 8194);
        ModuleMethod moduleMethod = new ModuleMethod(frameVar, 25, null, 0);
        moduleMethod.setProperty("source-location", "/tmp/runtime5596717543335049868.scm:552");
        lambda$Fn1 = moduleMethod;
        this.$define = new ModuleMethod(frameVar, 26, "$define", 0);
        lambda$Fn2 = new ModuleMethod(frameVar, 27, null, 0);
        lambda$Fn4 = new ModuleMethod(frameVar, 28, null, 0);
        lambda$Fn3 = new ModuleMethod(frameVar, 29, null, 0);
        lambda$Fn5 = new ModuleMethod(frameVar, 30, null, 0);
        lambda$Fn7 = new ModuleMethod(frameVar, 31, null, 0);
        lambda$Fn6 = new ModuleMethod(frameVar, 32, null, 0);
        lambda$Fn8 = new ModuleMethod(frameVar, 33, null, 0);
        lambda$Fn10 = new ModuleMethod(frameVar, 34, null, 0);
        lambda$Fn9 = new ModuleMethod(frameVar, 35, null, 0);
        lambda$Fn11 = new ModuleMethod(frameVar, 36, null, 0);
        lambda$Fn13 = new ModuleMethod(frameVar, 37, null, 0);
        lambda$Fn12 = new ModuleMethod(frameVar, 38, null, 0);
        lambda$Fn14 = new ModuleMethod(frameVar, 39, null, 0);
        lambda$Fn16 = new ModuleMethod(frameVar, 40, null, 0);
        lambda$Fn15 = new ModuleMethod(frameVar, 41, null, 0);
        lambda$Fn17 = new ModuleMethod(frameVar, 42, null, 0);
        lambda$Fn19 = new ModuleMethod(frameVar, 43, null, 0);
        lambda$Fn18 = new ModuleMethod(frameVar, 44, null, 0);
        lambda$Fn20 = new ModuleMethod(frameVar, 45, null, 0);
        lambda$Fn22 = new ModuleMethod(frameVar, 46, null, 0);
        lambda$Fn21 = new ModuleMethod(frameVar, 47, null, 0);
        lambda$Fn23 = new ModuleMethod(frameVar, 48, null, 0);
        lambda$Fn25 = new ModuleMethod(frameVar, 49, null, 0);
        lambda$Fn24 = new ModuleMethod(frameVar, 50, null, 0);
        lambda$Fn26 = new ModuleMethod(frameVar, 51, null, 0);
        lambda$Fn28 = new ModuleMethod(frameVar, 52, null, 0);
        lambda$Fn27 = new ModuleMethod(frameVar, 53, null, 0);
        lambda$Fn29 = new ModuleMethod(frameVar, 54, null, 0);
        lambda$Fn30 = new ModuleMethod(frameVar, 55, null, 0);
        lambda$Fn31 = new ModuleMethod(frameVar, 56, null, 0);
        lambda$Fn32 = new ModuleMethod(frameVar, 57, null, 0);
        lambda$Fn33 = new ModuleMethod(frameVar, 58, null, 0);
        lambda$Fn34 = new ModuleMethod(frameVar, 59, null, 0);
        lambda$Fn35 = new ModuleMethod(frameVar, 60, null, 0);
        lambda$Fn36 = new ModuleMethod(frameVar, 61, null, 0);
        lambda$Fn37 = new ModuleMethod(frameVar, 62, null, 0);
        lambda$Fn38 = new ModuleMethod(frameVar, 63, null, 0);
        lambda$Fn39 = new ModuleMethod(frameVar, 64, null, 0);
        this.Screen2$MenuItemSelected = new ModuleMethod(frameVar, 65, Lit140, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.Screen2$InitializeMenu = new ModuleMethod(frameVar, 66, Lit144, 0);
        this.Screen2$BackPressed = new ModuleMethod(frameVar, 67, Lit151, 0);
        this.Screen2$Initialize = new ModuleMethod(frameVar, 68, Lit173, 0);
        this.Screen2$ScreenOrientationChanged = new ModuleMethod(frameVar, 69, Lit175, 0);
        lambda$Fn50 = new ModuleMethod(frameVar, 70, null, 0);
        lambda$Fn51 = new ModuleMethod(frameVar, 71, null, 0);
        lambda$Fn52 = new ModuleMethod(frameVar, 72, null, 0);
        lambda$Fn53 = new ModuleMethod(frameVar, 73, null, 0);
        lambda$Fn54 = new ModuleMethod(frameVar, 74, null, 0);
        lambda$Fn55 = new ModuleMethod(frameVar, 75, null, 0);
        lambda$Fn56 = new ModuleMethod(frameVar, 76, null, 0);
        lambda$Fn57 = new ModuleMethod(frameVar, 77, null, 0);
        lambda$Fn58 = new ModuleMethod(frameVar, 78, null, 0);
        lambda$Fn59 = new ModuleMethod(frameVar, 79, null, 0);
        lambda$Fn60 = new ModuleMethod(frameVar, 80, null, 0);
        lambda$Fn61 = new ModuleMethod(frameVar, 81, null, 0);
        this.LabelSoundControls$Click = new ModuleMethod(frameVar, 82, Lit204, 0);
        lambda$Fn62 = new ModuleMethod(frameVar, 83, null, 0);
        lambda$Fn63 = new ModuleMethod(frameVar, 84, null, 0);
        this.LabelRingtoneSettings$Click = new ModuleMethod(frameVar, 85, Lit214, 0);
        lambda$Fn64 = new ModuleMethod(frameVar, 86, null, 0);
        lambda$Fn65 = new ModuleMethod(frameVar, 87, null, 0);
        this.btnSoundClose$Click = new ModuleMethod(frameVar, 88, Lit223, 0);
        lambda$Fn66 = new ModuleMethod(frameVar, 89, null, 0);
        lambda$Fn67 = new ModuleMethod(frameVar, 90, null, 0);
        lambda$Fn68 = new ModuleMethod(frameVar, 91, null, 0);
        lambda$Fn69 = new ModuleMethod(frameVar, 92, null, 0);
        lambda$Fn70 = new ModuleMethod(frameVar, 93, null, 0);
        lambda$Fn71 = new ModuleMethod(frameVar, 94, null, 0);
        this.ckbShowUI$Changed = new ModuleMethod(frameVar, 95, Lit231, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn72 = new ModuleMethod(frameVar, 96, null, 0);
        lambda$Fn73 = new ModuleMethod(frameVar, 97, null, 0);
        lambda$Fn74 = new ModuleMethod(frameVar, 98, null, 0);
        lambda$Fn75 = new ModuleMethod(frameVar, 99, null, 0);
        lambda$Fn76 = new ModuleMethod(frameVar, 100, null, 0);
        lambda$Fn77 = new ModuleMethod(frameVar, 101, null, 0);
        lambda$Fn78 = new ModuleMethod(frameVar, 102, null, 0);
        lambda$Fn79 = new ModuleMethod(frameVar, 103, null, 0);
        lambda$Fn80 = new ModuleMethod(frameVar, 104, null, 0);
        lambda$Fn81 = new ModuleMethod(frameVar, 105, null, 0);
        this.SliderVolumeRing$PositionChanged = new ModuleMethod(frameVar, 106, Lit254, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn82 = new ModuleMethod(frameVar, 107, null, 0);
        lambda$Fn83 = new ModuleMethod(frameVar, 108, null, 0);
        lambda$Fn84 = new ModuleMethod(frameVar, 109, null, 0);
        lambda$Fn85 = new ModuleMethod(frameVar, Constants.BILLING_ERROR_OTHER_ERROR, null, 0);
        lambda$Fn86 = new ModuleMethod(frameVar, Constants.BILLING_ERROR_CONSUME_FAILED, null, 0);
        lambda$Fn87 = new ModuleMethod(frameVar, 112, null, 0);
        lambda$Fn88 = new ModuleMethod(frameVar, 113, null, 0);
        lambda$Fn89 = new ModuleMethod(frameVar, 114, null, 0);
        lambda$Fn90 = new ModuleMethod(frameVar, 115, null, 0);
        lambda$Fn91 = new ModuleMethod(frameVar, 116, null, 0);
        this.SliderVolumeMedia$PositionChanged = new ModuleMethod(frameVar, 117, Lit272, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn92 = new ModuleMethod(frameVar, 118, null, 0);
        lambda$Fn93 = new ModuleMethod(frameVar, 119, null, 0);
        lambda$Fn94 = new ModuleMethod(frameVar, 120, null, 0);
        lambda$Fn95 = new ModuleMethod(frameVar, 121, null, 0);
        lambda$Fn96 = new ModuleMethod(frameVar, 122, null, 0);
        lambda$Fn97 = new ModuleMethod(frameVar, 123, null, 0);
        lambda$Fn98 = new ModuleMethod(frameVar, 124, null, 0);
        lambda$Fn99 = new ModuleMethod(frameVar, 125, null, 0);
        lambda$Fn100 = new ModuleMethod(frameVar, TransportMediator.KEYCODE_MEDIA_PLAY, null, 0);
        lambda$Fn101 = new ModuleMethod(frameVar, TransportMediator.KEYCODE_MEDIA_PAUSE, null, 0);
        this.SliderVolumeAlarm$PositionChanged = new ModuleMethod(frameVar, 128, Lit289, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn102 = new ModuleMethod(frameVar, 129, null, 0);
        lambda$Fn103 = new ModuleMethod(frameVar, TransportMediator.KEYCODE_MEDIA_RECORD, null, 0);
        lambda$Fn104 = new ModuleMethod(frameVar, 131, null, 0);
        lambda$Fn105 = new ModuleMethod(frameVar, 132, null, 0);
        lambda$Fn106 = new ModuleMethod(frameVar, 133, null, 0);
        lambda$Fn107 = new ModuleMethod(frameVar, 134, null, 0);
        lambda$Fn108 = new ModuleMethod(frameVar, 135, null, 0);
        lambda$Fn109 = new ModuleMethod(frameVar, 136, null, 0);
        lambda$Fn110 = new ModuleMethod(frameVar, 137, null, 0);
        lambda$Fn111 = new ModuleMethod(frameVar, 138, null, 0);
        lambda$Fn112 = new ModuleMethod(frameVar, 139, null, 0);
        lambda$Fn113 = new ModuleMethod(frameVar, 140, null, 0);
        lambda$Fn114 = new ModuleMethod(frameVar, 141, null, 0);
        lambda$Fn115 = new ModuleMethod(frameVar, 142, null, 0);
        lambda$Fn116 = new ModuleMethod(frameVar, 143, null, 0);
        lambda$Fn117 = new ModuleMethod(frameVar, 144, null, 0);
        lambda$Fn118 = new ModuleMethod(frameVar, 145, null, 0);
        lambda$Fn119 = new ModuleMethod(frameVar, 146, null, 0);
        lambda$Fn120 = new ModuleMethod(frameVar, 147, null, 0);
        lambda$Fn121 = new ModuleMethod(frameVar, 148, null, 0);
        lambda$Fn122 = new ModuleMethod(frameVar, 149, null, 0);
        lambda$Fn123 = new ModuleMethod(frameVar, 150, null, 0);
        lambda$Fn124 = new ModuleMethod(frameVar, 151, null, 0);
        lambda$Fn125 = new ModuleMethod(frameVar, 152, null, 0);
        lambda$Fn126 = new ModuleMethod(frameVar, 153, null, 0);
        lambda$Fn127 = new ModuleMethod(frameVar, 154, null, 0);
        lambda$Fn128 = new ModuleMethod(frameVar, 155, null, 0);
        lambda$Fn129 = new ModuleMethod(frameVar, 156, null, 0);
        lambda$Fn130 = new ModuleMethod(frameVar, 157, null, 0);
        lambda$Fn131 = new ModuleMethod(frameVar, 158, null, 0);
        lambda$Fn132 = new ModuleMethod(frameVar, 159, null, 0);
        lambda$Fn133 = new ModuleMethod(frameVar, ComponentConstants.TEXTBOX_PREFERRED_WIDTH, null, 0);
        lambda$Fn134 = new ModuleMethod(frameVar, 161, null, 0);
        lambda$Fn135 = new ModuleMethod(frameVar, 162, null, 0);
        this.Spinner1$AfterSelecting = new ModuleMethod(frameVar, 163, Lit341, 8194);
        lambda$Fn136 = new ModuleMethod(frameVar, 164, null, 0);
        lambda$Fn137 = new ModuleMethod(frameVar, 165, null, 0);
        lambda$Fn138 = new ModuleMethod(frameVar, 166, null, 0);
        lambda$Fn139 = new ModuleMethod(frameVar, 167, null, 0);
        this.LabelPlay$Click = new ModuleMethod(frameVar, 168, Lit357, 0);
        lambda$Fn140 = new ModuleMethod(frameVar, YaVersion.YOUNG_ANDROID_VERSION, null, 0);
        lambda$Fn141 = new ModuleMethod(frameVar, 170, null, 0);
        lambda$Fn142 = new ModuleMethod(frameVar, 171, null, 0);
        lambda$Fn143 = new ModuleMethod(frameVar, 172, null, 0);
        this.LabelStop$Click = new ModuleMethod(frameVar, 173, Lit367, 0);
        lambda$Fn144 = new ModuleMethod(frameVar, 174, null, 0);
        lambda$Fn145 = new ModuleMethod(frameVar, 175, null, 0);
        lambda$Fn146 = new ModuleMethod(frameVar, 176, null, 0);
        lambda$Fn147 = new ModuleMethod(frameVar, 177, null, 0);
        lambda$Fn148 = new ModuleMethod(frameVar, 178, null, 0);
        lambda$Fn149 = new ModuleMethod(frameVar, 179, null, 0);
        lambda$Fn150 = new ModuleMethod(frameVar, 180, null, 0);
        lambda$Fn151 = new ModuleMethod(frameVar, 181, null, 0);
        this.btnRestore$Click = new ModuleMethod(frameVar, 182, Lit386, 0);
        lambda$Fn152 = new ModuleMethod(frameVar, 183, null, 0);
        lambda$Fn153 = new ModuleMethod(frameVar, 184, null, 0);
        this.btnBackup$Click = new ModuleMethod(frameVar, 185, Lit396, 0);
        lambda$Fn154 = new ModuleMethod(frameVar, 186, null, 0);
        lambda$Fn155 = new ModuleMethod(frameVar, 187, null, 0);
        this.btnPlayPreview$Click = new ModuleMethod(frameVar, 188, Lit402, 0);
        lambda$Fn156 = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG, null, 0);
        lambda$Fn157 = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SEEK, null, 0);
        this.btnStopPreview$Click = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PLAY, Lit407, 0);
        lambda$Fn158 = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE, null, 0);
        lambda$Fn159 = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP, null, 0);
        lambda$Fn160 = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SOURCE, null, 0);
        lambda$Fn161 = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN, null, 0);
        lambda$Fn162 = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_DURATION, null, 0);
        lambda$Fn163 = new ModuleMethod(frameVar, 197, null, 0);
        this.ListViewCustom1$AfterPicking = new ModuleMethod(frameVar, 198, Lit433, 0);
        lambda$Fn164 = new ModuleMethod(frameVar, 199, null, 0);
        lambda$Fn165 = new ModuleMethod(frameVar, HttpRequestContext.HTTP_OK, null, 0);
        lambda$Fn166 = new ModuleMethod(frameVar, ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED, null, 0);
        lambda$Fn167 = new ModuleMethod(frameVar, 202, null, 0);
        lambda$Fn168 = new ModuleMethod(frameVar, 203, null, 0);
        lambda$Fn169 = new ModuleMethod(frameVar, 204, null, 0);
        lambda$Fn170 = new ModuleMethod(frameVar, 205, null, 0);
        lambda$Fn171 = new ModuleMethod(frameVar, 206, null, 0);
        lambda$Fn172 = new ModuleMethod(frameVar, 207, null, 0);
        lambda$Fn173 = new ModuleMethod(frameVar, 208, null, 0);
        lambda$Fn174 = new ModuleMethod(frameVar, 209, null, 0);
        lambda$Fn175 = new ModuleMethod(frameVar, 210, null, 0);
        lambda$Fn176 = new ModuleMethod(frameVar, 211, null, 0);
        lambda$Fn177 = new ModuleMethod(frameVar, 212, null, 0);
        lambda$Fn178 = new ModuleMethod(frameVar, 213, null, 0);
        lambda$Fn179 = new ModuleMethod(frameVar, 214, null, 0);
        this.TypeSpinner$AfterSelecting = new ModuleMethod(frameVar, 215, Lit461, 8194);
        lambda$Fn180 = new ModuleMethod(frameVar, 216, null, 0);
        lambda$Fn181 = new ModuleMethod(frameVar, 217, null, 0);
        lambda$Fn182 = new ModuleMethod(frameVar, 218, null, 0);
        lambda$Fn183 = new ModuleMethod(frameVar, 219, null, 0);
        this.btnSet$Click = new ModuleMethod(frameVar, 220, Lit481, 0);
        lambda$Fn184 = new ModuleMethod(frameVar, 221, null, 0);
        lambda$Fn185 = new ModuleMethod(frameVar, 222, null, 0);
        this.btnReset$Click = new ModuleMethod(frameVar, 223, Lit491, 0);
        lambda$Fn186 = new ModuleMethod(frameVar, 224, null, 0);
        lambda$Fn187 = new ModuleMethod(frameVar, 225, null, 0);
        lambda$Fn188 = new ModuleMethod(frameVar, 226, null, 0);
        lambda$Fn189 = new ModuleMethod(frameVar, 227, null, 0);
        lambda$Fn190 = new ModuleMethod(frameVar, 228, null, 0);
        lambda$Fn191 = new ModuleMethod(frameVar, 229, null, 0);
        lambda$Fn192 = new ModuleMethod(frameVar, 230, null, 0);
        lambda$Fn193 = new ModuleMethod(frameVar, 231, null, 0);
        lambda$Fn194 = new ModuleMethod(frameVar, 232, null, 0);
        lambda$Fn195 = new ModuleMethod(frameVar, 233, null, 0);
        lambda$Fn196 = new ModuleMethod(frameVar, 234, null, 0);
        lambda$Fn197 = new ModuleMethod(frameVar, 235, null, 0);
        this.Label24$Click = new ModuleMethod(frameVar, 236, Lit513, 0);
        lambda$Fn198 = new ModuleMethod(frameVar, 237, null, 0);
        lambda$Fn199 = new ModuleMethod(frameVar, 238, null, 0);
        this.btnSetRingtone$Click = new ModuleMethod(frameVar, 239, Lit525, 0);
        lambda$Fn200 = new ModuleMethod(frameVar, 240, null, 0);
        lambda$Fn201 = new ModuleMethod(frameVar, LispEscapeFormat.ESCAPE_NORMAL, null, 0);
        lambda$Fn202 = new ModuleMethod(frameVar, LispEscapeFormat.ESCAPE_ALL, null, 0);
        lambda$Fn203 = new ModuleMethod(frameVar, 243, null, 0);
        lambda$Fn204 = new ModuleMethod(frameVar, 244, null, 0);
        lambda$Fn205 = new ModuleMethod(frameVar, 245, null, 0);
        lambda$Fn206 = new ModuleMethod(frameVar, 246, null, 0);
        lambda$Fn207 = new ModuleMethod(frameVar, 247, null, 0);
        this.btnDukes$Click = new ModuleMethod(frameVar, 248, Lit550, 0);
        lambda$Fn208 = new ModuleMethod(frameVar, 249, null, 0);
        lambda$Fn209 = new ModuleMethod(frameVar, 250, null, 0);
        this.btnSndFx$Click = new ModuleMethod(frameVar, Telnet.WILL, Lit556, 0);
        lambda$Fn210 = new ModuleMethod(frameVar, Telnet.WONT, null, 0);
        lambda$Fn211 = new ModuleMethod(frameVar, Telnet.DO, null, 0);
        this.btnBabes$Click = new ModuleMethod(frameVar, Telnet.DONT, Lit563, 0);
        lambda$Fn212 = new ModuleMethod(frameVar, 255, null, 0);
        lambda$Fn213 = new ModuleMethod(frameVar, 256, null, 0);
        this.btnEnmy$Click = new ModuleMethod(frameVar, InputDeviceCompat.SOURCE_KEYBOARD, Lit569, 0);
        lambda$Fn214 = new ModuleMethod(frameVar, 258, null, 0);
        lambda$Fn215 = new ModuleMethod(frameVar, 259, null, 0);
        this.btnAll$Click = new ModuleMethod(frameVar, 260, Lit577, 0);
        lambda$Fn216 = new ModuleMethod(frameVar, 261, null, 0);
        lambda$Fn217 = new ModuleMethod(frameVar, 262, null, 0);
        lambda$Fn218 = new ModuleMethod(frameVar, 263, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.File1$GotText = new ModuleMethod(frameVar, 264, Lit600, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.File2$GotText = new ModuleMethod(frameVar, 265, Lit606, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn219 = new ModuleMethod(frameVar, 266, null, 0);
        lambda$Fn220 = new ModuleMethod(frameVar, 267, null, 0);
        lambda$Fn221 = new ModuleMethod(frameVar, 268, null, 0);
        lambda$Fn222 = new ModuleMethod(frameVar, 269, null, 0);
        this.TaifunFile1$Copied = new ModuleMethod(frameVar, 270, Lit651, 8194);
        lambda$Fn223 = new ModuleMethod(frameVar, 271, null, 0);
        lambda$Fn224 = new ModuleMethod(frameVar, 272, null, 0);
        this.NotifierQuit$AfterChoosing = new ModuleMethod(frameVar, 273, Lit662, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.NotifierApplyRingtone$AfterChoosing = new ModuleMethod(frameVar, 274, Lit672, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn225 = new ModuleMethod(frameVar, 275, null, 0);
        lambda$Fn226 = new ModuleMethod(frameVar, 276, null, 0);
        this.NotifierAbout$AfterChoosing = new ModuleMethod(frameVar, 277, Lit682, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn227 = new ModuleMethod(frameVar, 278, null, 0);
        lambda$Fn228 = new ModuleMethod(frameVar, 279, null, 0);
        this.ClockTransparency3$Timer = new ModuleMethod(frameVar, 280, Lit687, 0);
        this.LanguageNotifier$AfterChoosing = new ModuleMethod(frameVar, 281, Lit697, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn229 = new ModuleMethod(frameVar, 282, null, 0);
        lambda$Fn230 = new ModuleMethod(frameVar, 283, null, 0);
        this.randomSoundProcedurePlayerClock$Timer = new ModuleMethod(frameVar, 284, Lit700, 0);
        this.randomSoundProcedurePlayer$Completed = new ModuleMethod(frameVar, 285, Lit703, 0);
    }

    static Boolean lambda32() {
        return Boolean.FALSE;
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
        runtime.$instance.run();
        this.$Stdebug$Mnform$St = Boolean.FALSE;
        this.form$Mnenvironment = Environment.make(Lit0.toString());
        FString fStringStringAppend = strings.stringAppend(Lit0.toString(), "-global-vars");
        this.global$Mnvar$Mnenvironment = Environment.make(fStringStringAppend == null ? null : fStringStringAppend.toString());
        Screen2 = null;
        this.form$Mnname$Mnsymbol = Lit0;
        this.events$Mnto$Mnregister = LList.Empty;
        this.components$Mnto$Mncreate = LList.Empty;
        this.global$Mnvars$Mnto$Mncreate = LList.Empty;
        this.form$Mndo$Mnafter$Mncreation = LList.Empty;
        runtime.$instance.run();
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit3, lambda$Fn2), $result);
        } else {
            addToGlobalVars(Lit3, lambda$Fn3);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit17, lambda$Fn5), $result);
        } else {
            addToGlobalVars(Lit17, lambda$Fn6);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit28, lambda$Fn8), $result);
        } else {
            addToGlobalVars(Lit28, lambda$Fn9);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit49, lambda$Fn11), $result);
        } else {
            addToGlobalVars(Lit49, lambda$Fn12);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit55, lambda$Fn14), $result);
        } else {
            addToGlobalVars(Lit55, lambda$Fn15);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit61, lambda$Fn17), $result);
        } else {
            addToGlobalVars(Lit61, lambda$Fn18);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit62, lambda$Fn20), $result);
        } else {
            addToGlobalVars(Lit62, lambda$Fn21);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit65, lambda$Fn23), $result);
        } else {
            addToGlobalVars(Lit65, lambda$Fn24);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit77, lambda$Fn26), $result);
        } else {
            addToGlobalVars(Lit77, lambda$Fn27);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit50, ""), $result);
        } else {
            addToGlobalVars(Lit50, lambda$Fn29);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit82, ""), $result);
        } else {
            addToGlobalVars(Lit82, lambda$Fn30);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit83, Boolean.FALSE), $result);
        } else {
            addToGlobalVars(Lit83, lambda$Fn31);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit84, runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list")), $result);
        } else {
            addToGlobalVars(Lit84, lambda$Fn32);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit85, ""), $result);
        } else {
            addToGlobalVars(Lit85, lambda$Fn33);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit86, Lit87), $result);
        } else {
            addToGlobalVars(Lit86, lambda$Fn34);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit88, Lit87), $result);
        } else {
            addToGlobalVars(Lit88, lambda$Fn35);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit89, runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list")), $result);
        } else {
            addToGlobalVars(Lit89, lambda$Fn36);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit29, "Francais"), $result);
        } else {
            addToGlobalVars(Lit29, lambda$Fn37);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit90, ""), $result);
        } else {
            addToGlobalVars(Lit90, lambda$Fn38);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit0, Lit91, Lit92, Lit74);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit93, "DNK_V2", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit94, "sensor", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit95, Boolean.TRUE, Lit60);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit96, "Responsive", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit97, "Sound", Lit33);
            Values.writeValues(runtime.setAndCoerceProperty$Ex(Lit0, Lit98, Boolean.FALSE, Lit60), $result);
        } else {
            addToFormDoAfterCreation(new Promise(lambda$Fn39));
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit140, this.Screen2$MenuItemSelected);
        } else {
            addToFormEnvironment(Lit140, this.Screen2$MenuItemSelected);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Screen2", "MenuItemSelected");
        } else {
            addToEvents(Lit0, Lit141);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit144, this.Screen2$InitializeMenu);
        } else {
            addToFormEnvironment(Lit144, this.Screen2$InitializeMenu);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Screen2", "InitializeMenu");
        } else {
            addToEvents(Lit0, Lit145);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit151, this.Screen2$BackPressed);
        } else {
            addToFormEnvironment(Lit151, this.Screen2$BackPressed);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Screen2", "BackPressed");
        } else {
            addToEvents(Lit0, Lit152);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit173, this.Screen2$Initialize);
        } else {
            addToFormEnvironment(Lit173, this.Screen2$Initialize);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Screen2", "Initialize");
        } else {
            addToEvents(Lit0, Lit174);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit175, this.Screen2$ScreenOrientationChanged);
        } else {
            addToFormEnvironment(Lit175, this.Screen2$ScreenOrientationChanged);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Screen2", "ScreenOrientationChanged");
        } else {
            addToEvents(Lit0, Lit176);
        }
        this.VerticalArrangement9 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit177, Lit69, lambda$Fn50), $result);
        } else {
            addToComponents(Lit0, Lit179, Lit69, lambda$Fn51);
        }
        this.SoundSettingsPageBackground = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit69, Lit180, Lit103, lambda$Fn52), $result);
        } else {
            addToComponents(Lit69, Lit183, Lit103, lambda$Fn53);
        }
        this.SoundSettingsPage = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit103, Lit184, Lit102, lambda$Fn54), $result);
        } else {
            addToComponents(Lit103, Lit188, Lit102, lambda$Fn55);
        }
        this.HorizontalArrangement21 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit102, Lit189, Lit190, lambda$Fn56), $result);
        } else {
            addToComponents(Lit102, Lit192, Lit190, lambda$Fn57);
        }
        this.HorizontalArrangement24 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit190, Lit193, Lit194, lambda$Fn58), $result);
        } else {
            addToComponents(Lit190, Lit195, Lit194, lambda$Fn59);
        }
        this.LabelSoundControls = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit194, Lit196, Lit35, lambda$Fn60), $result);
        } else {
            addToComponents(Lit194, Lit199, Lit35, lambda$Fn61);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit204, this.LabelSoundControls$Click);
        } else {
            addToFormEnvironment(Lit204, this.LabelSoundControls$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "LabelSoundControls", "Click");
        } else {
            addToEvents(Lit35, Lit205);
        }
        this.LabelRingtoneSettings = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit194, Lit206, Lit36, lambda$Fn62), $result);
        } else {
            addToComponents(Lit194, Lit207, Lit36, lambda$Fn63);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit214, this.LabelRingtoneSettings$Click);
        } else {
            addToFormEnvironment(Lit214, this.LabelRingtoneSettings$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "LabelRingtoneSettings", "Click");
        } else {
            addToEvents(Lit36, Lit205);
        }
        this.btnSoundClose = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit190, Lit215, Lit216, lambda$Fn64), $result);
        } else {
            addToComponents(Lit190, Lit222, Lit216, lambda$Fn65);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit223, this.btnSoundClose$Click);
        } else {
            addToFormEnvironment(Lit223, this.btnSoundClose$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnSoundClose", "Click");
        } else {
            addToEvents(Lit216, Lit205);
        }
        this.SoundSettingsPanelUI = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit102, Lit224, Lit200, lambda$Fn66), $result);
        } else {
            addToComponents(Lit102, Lit225, Lit200, lambda$Fn67);
        }
        this.HorizontalArrangement22 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit200, Lit226, Lit227, lambda$Fn68), $result);
        } else {
            addToComponents(Lit200, Lit228, Lit227, lambda$Fn69);
        }
        this.ckbShowUI = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit227, Lit229, Lit37, lambda$Fn70), $result);
        } else {
            addToComponents(Lit227, Lit230, Lit37, lambda$Fn71);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit231, this.ckbShowUI$Changed);
        } else {
            addToFormEnvironment(Lit231, this.ckbShowUI$Changed);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "ckbShowUI", "Changed");
        } else {
            addToEvents(Lit37, Lit232);
        }
        this.HorizontalArrangement15 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit200, Lit233, Lit234, lambda$Fn72), $result);
        } else {
            addToComponents(Lit200, Lit236, Lit234, lambda$Fn73);
        }
        this.Label16 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit234, Lit237, Lit38, lambda$Fn74), $result);
        } else {
            addToComponents(Lit234, Lit238, Lit38, lambda$Fn75);
        }
        this.lblRingVolume = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit234, Lit239, Lit168, lambda$Fn76), $result);
        } else {
            addToComponents(Lit234, Lit240, Lit168, lambda$Fn77);
        }
        this.HorizontalArrangement16 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit200, Lit241, Lit242, lambda$Fn78), $result);
        } else {
            addToComponents(Lit200, Lit244, Lit242, lambda$Fn79);
        }
        this.SliderVolumeRing = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit242, Lit245, Lit166, lambda$Fn80), $result);
        } else {
            addToComponents(Lit242, Lit249, Lit166, lambda$Fn81);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit254, this.SliderVolumeRing$PositionChanged);
        } else {
            addToFormEnvironment(Lit254, this.SliderVolumeRing$PositionChanged);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "SliderVolumeRing", "PositionChanged");
        } else {
            addToEvents(Lit166, Lit255);
        }
        this.HorizontalArrangement17 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit200, Lit256, Lit257, lambda$Fn82), $result);
        } else {
            addToComponents(Lit200, Lit259, Lit257, lambda$Fn83);
        }
        this.Label18 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit257, Lit260, Lit39, lambda$Fn84), $result);
        } else {
            addToComponents(Lit257, Lit261, Lit39, lambda$Fn85);
        }
        this.lblMediaVolume = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit257, Lit262, Lit165, lambda$Fn86), $result);
        } else {
            addToComponents(Lit257, Lit263, Lit165, lambda$Fn87);
        }
        this.HorizontalArrangement18 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit200, Lit264, Lit265, lambda$Fn88), $result);
        } else {
            addToComponents(Lit200, Lit267, Lit265, lambda$Fn89);
        }
        this.SliderVolumeMedia = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit265, Lit268, Lit162, lambda$Fn90), $result);
        } else {
            addToComponents(Lit265, Lit269, Lit162, lambda$Fn91);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit272, this.SliderVolumeMedia$PositionChanged);
        } else {
            addToFormEnvironment(Lit272, this.SliderVolumeMedia$PositionChanged);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "SliderVolumeMedia", "PositionChanged");
        } else {
            addToEvents(Lit162, Lit255);
        }
        this.HorizontalArrangement19 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit200, Lit273, Lit274, lambda$Fn92), $result);
        } else {
            addToComponents(Lit200, Lit276, Lit274, lambda$Fn93);
        }
        this.Label20 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit274, Lit277, Lit40, lambda$Fn94), $result);
        } else {
            addToComponents(Lit274, Lit278, Lit40, lambda$Fn95);
        }
        this.lblAlarmVolume = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit274, Lit279, Lit171, lambda$Fn96), $result);
        } else {
            addToComponents(Lit274, Lit280, Lit171, lambda$Fn97);
        }
        this.HorizontalArrangement20 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit200, Lit281, Lit282, lambda$Fn98), $result);
        } else {
            addToComponents(Lit200, Lit284, Lit282, lambda$Fn99);
        }
        this.SliderVolumeAlarm = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit282, Lit285, Lit169, lambda$Fn100), $result);
        } else {
            addToComponents(Lit282, Lit286, Lit169, lambda$Fn101);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit289, this.SliderVolumeAlarm$PositionChanged);
        } else {
            addToFormEnvironment(Lit289, this.SliderVolumeAlarm$PositionChanged);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "SliderVolumeAlarm", "PositionChanged");
        } else {
            addToEvents(Lit169, Lit255);
        }
        this.SoundSettingsPanelRingtone = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit102, Lit290, Lit201, lambda$Fn102), $result);
        } else {
            addToComponents(Lit102, Lit292, Lit201, lambda$Fn103);
        }
        this.VerticalArrangement14 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit201, Lit293, Lit294, lambda$Fn104), $result);
        } else {
            addToComponents(Lit201, Lit295, Lit294, lambda$Fn105);
        }
        this.Label31 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit294, Lit296, Lit41, lambda$Fn106), $result);
        } else {
            addToComponents(Lit294, Lit299, Lit41, lambda$Fn107);
        }
        this.HorizontalArrangement36 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit294, Lit300, Lit301, lambda$Fn108), $result);
        } else {
            addToComponents(Lit294, Lit302, Lit301, lambda$Fn109);
        }
        this.Label32 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit301, Lit303, Lit42, lambda$Fn110), $result);
        } else {
            addToComponents(Lit301, Lit304, Lit42, lambda$Fn111);
        }
        this.Label37 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit301, Lit305, Lit110, lambda$Fn112), $result);
        } else {
            addToComponents(Lit301, Lit307, Lit110, lambda$Fn113);
        }
        this.HorizontalArrangement37 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit294, Lit308, Lit309, lambda$Fn114), $result);
        } else {
            addToComponents(Lit294, Lit310, Lit309, lambda$Fn115);
        }
        this.Label33 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit309, Lit311, Lit43, lambda$Fn116), $result);
        } else {
            addToComponents(Lit309, Lit312, Lit43, lambda$Fn117);
        }
        this.Label38 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit309, Lit313, Lit112, lambda$Fn118), $result);
        } else {
            addToComponents(Lit309, Lit314, Lit112, lambda$Fn119);
        }
        this.HorizontalArrangement38 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit294, Lit315, Lit316, lambda$Fn120), $result);
        } else {
            addToComponents(Lit294, Lit317, Lit316, lambda$Fn121);
        }
        this.Label34 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit316, Lit318, Lit44, lambda$Fn122), $result);
        } else {
            addToComponents(Lit316, Lit319, Lit44, lambda$Fn123);
        }
        this.Label39 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit316, Lit320, Lit114, lambda$Fn124), $result);
        } else {
            addToComponents(Lit316, Lit321, Lit114, lambda$Fn125);
        }
        this.Spacer8 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit294, Lit322, Lit323, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit294, Lit324, Lit323, Boolean.FALSE);
        }
        this.VerticalArrangement15 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit294, Lit325, Lit326, lambda$Fn126), $result);
        } else {
            addToComponents(Lit294, Lit328, Lit326, lambda$Fn127);
        }
        this.Label35 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit326, Lit329, Lit104, lambda$Fn128), $result);
        } else {
            addToComponents(Lit326, Lit330, Lit104, lambda$Fn129);
        }
        this.HorizontalArrangement28 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit294, Lit331, Lit332, lambda$Fn130), $result);
        } else {
            addToComponents(Lit294, Lit333, Lit332, lambda$Fn131);
        }
        this.Label36 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit332, Lit334, Lit45, lambda$Fn132), $result);
        } else {
            addToComponents(Lit332, Lit335, Lit45, lambda$Fn133);
        }
        this.Spinner1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit332, Lit336, Lit107, lambda$Fn134), $result);
        } else {
            addToComponents(Lit332, Lit339, Lit107, lambda$Fn135);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit341, this.Spinner1$AfterSelecting);
        } else {
            addToFormEnvironment(Lit341, this.Spinner1$AfterSelecting);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Spinner1", "AfterSelecting");
        } else {
            addToEvents(Lit107, Lit342);
        }
        this.Spacer5 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit332, Lit343, Lit344, lambda$Fn136), $result);
        } else {
            addToComponents(Lit332, Lit346, Lit344, lambda$Fn137);
        }
        this.LabelPlay = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit332, Lit347, Lit348, lambda$Fn138), $result);
        } else {
            addToComponents(Lit332, Lit354, Lit348, lambda$Fn139);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit357, this.LabelPlay$Click);
        } else {
            addToFormEnvironment(Lit357, this.LabelPlay$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "LabelPlay", "Click");
        } else {
            addToEvents(Lit348, Lit205);
        }
        this.Spacer6 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit332, Lit358, Lit359, lambda$Fn140), $result);
        } else {
            addToComponents(Lit332, Lit360, Lit359, lambda$Fn141);
        }
        this.LabelStop = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit332, Lit361, Lit362, lambda$Fn142), $result);
        } else {
            addToComponents(Lit332, Lit365, Lit362, lambda$Fn143);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit367, this.LabelStop$Click);
        } else {
            addToFormEnvironment(Lit367, this.LabelStop$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "LabelStop", "Click");
        } else {
            addToEvents(Lit362, Lit205);
        }
        this.Spacer7 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit332, Lit368, Lit369, lambda$Fn144), $result);
        } else {
            addToComponents(Lit332, Lit370, Lit369, lambda$Fn145);
        }
        this.VerticalArrangement12 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit201, Lit371, Lit372, lambda$Fn146), $result);
        } else {
            addToComponents(Lit201, Lit373, Lit372, lambda$Fn147);
        }
        this.HorizontalArrangement29 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit372, Lit374, Lit375, lambda$Fn148), $result);
        } else {
            addToComponents(Lit372, Lit376, Lit375, lambda$Fn149);
        }
        this.btnRestore = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit375, Lit377, Lit378, lambda$Fn150), $result);
        } else {
            addToComponents(Lit375, Lit379, Lit378, lambda$Fn151);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit386, this.btnRestore$Click);
        } else {
            addToFormEnvironment(Lit386, this.btnRestore$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnRestore", "Click");
        } else {
            addToEvents(Lit378, Lit205);
        }
        this.btnBackup = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit375, Lit387, Lit388, lambda$Fn152), $result);
        } else {
            addToComponents(Lit375, Lit389, Lit388, lambda$Fn153);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit396, this.btnBackup$Click);
        } else {
            addToFormEnvironment(Lit396, this.btnBackup$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnBackup", "Click");
        } else {
            addToEvents(Lit388, Lit205);
        }
        this.btnPlayPreview = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit375, Lit397, Lit398, lambda$Fn154), $result);
        } else {
            addToComponents(Lit375, Lit400, Lit398, lambda$Fn155);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit402, this.btnPlayPreview$Click);
        } else {
            addToFormEnvironment(Lit402, this.btnPlayPreview$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnPlayPreview", "Click");
        } else {
            addToEvents(Lit398, Lit205);
        }
        this.btnStopPreview = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit375, Lit403, Lit404, lambda$Fn156), $result);
        } else {
            addToComponents(Lit375, Lit406, Lit404, lambda$Fn157);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit407, this.btnStopPreview$Click);
        } else {
            addToFormEnvironment(Lit407, this.btnStopPreview$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnStopPreview", "Click");
        } else {
            addToEvents(Lit404, Lit205);
        }
        this.HorizontalArrangement39 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit102, Lit408, Lit409, lambda$Fn158), $result);
        } else {
            addToComponents(Lit102, Lit412, Lit409, lambda$Fn159);
        }
        this.VerticalArrangement5 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit69, Lit413, Lit81, lambda$Fn160), $result);
        } else {
            addToComponents(Lit69, Lit414, Lit81, lambda$Fn161);
        }
        this.ListViewCustom1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit81, Lit415, Lit416, lambda$Fn162), $result);
        } else {
            addToComponents(Lit81, Lit421, Lit416, lambda$Fn163);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit433, this.ListViewCustom1$AfterPicking);
        } else {
            addToFormEnvironment(Lit433, this.ListViewCustom1$AfterPicking);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "ListViewCustom1", "AfterPicking");
        } else {
            addToEvents(Lit416, Lit434);
        }
        this.SetRingtoneMenu = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit69, Lit435, Lit78, lambda$Fn164), $result);
        } else {
            addToComponents(Lit69, Lit437, Lit78, lambda$Fn165);
        }
        this.HorizontalArrangement4 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit78, Lit438, Lit439, lambda$Fn166), $result);
        } else {
            addToComponents(Lit78, Lit441, Lit439, lambda$Fn167);
        }
        this.Label1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit439, Lit442, Lit428, lambda$Fn168), $result);
        } else {
            addToComponents(Lit439, Lit444, Lit428, lambda$Fn169);
        }
        this.Label2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit439, Lit445, Lit429, lambda$Fn170), $result);
        } else {
            addToComponents(Lit439, Lit448, Lit429, lambda$Fn171);
        }
        this.HorizontalArrangement14 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit78, Lit449, Lit450, lambda$Fn172), $result);
        } else {
            addToComponents(Lit78, Lit452, Lit450, lambda$Fn173);
        }
        this.Label3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit450, Lit453, Lit31, lambda$Fn174), $result);
        } else {
            addToComponents(Lit450, Lit454, Lit31, lambda$Fn175);
        }
        this.TypeSpinner = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit450, Lit455, Lit430, lambda$Fn176), $result);
        } else {
            addToComponents(Lit450, Lit457, Lit430, lambda$Fn177);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit461, this.TypeSpinner$AfterSelecting);
        } else {
            addToFormEnvironment(Lit461, this.TypeSpinner$AfterSelecting);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "TypeSpinner", "AfterSelecting");
        } else {
            addToEvents(Lit430, Lit342);
        }
        this.btnSet = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit450, Lit462, Lit158, lambda$Fn180), $result);
        } else {
            addToComponents(Lit450, Lit465, Lit158, lambda$Fn181);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit481, this.btnSet$Click);
        } else {
            addToFormEnvironment(Lit481, this.btnSet$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnSet", "Click");
        } else {
            addToEvents(Lit158, Lit205);
        }
        this.btnReset = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit450, Lit482, Lit483, lambda$Fn184), $result);
        } else {
            addToComponents(Lit450, Lit486, Lit483, lambda$Fn185);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit491, this.btnReset$Click);
        } else {
            addToFormEnvironment(Lit491, this.btnReset$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnReset", "Click");
        } else {
            addToEvents(Lit483, Lit205);
        }
        this.Label4 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit78, Lit492, Lit34, lambda$Fn186), $result);
        } else {
            addToComponents(Lit78, Lit494, Lit34, lambda$Fn187);
        }
        this.VerticalMenuPrincipale = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit69, Lit495, Lit80, lambda$Fn188), $result);
        } else {
            addToComponents(Lit69, Lit496, Lit80, lambda$Fn189);
        }
        this.HorizontalArrangement23 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit80, Lit497, Lit498, lambda$Fn190), $result);
        } else {
            addToComponents(Lit80, Lit499, Lit498, lambda$Fn191);
        }
        this.Spacer2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit498, Lit500, Lit501, lambda$Fn192), $result);
        } else {
            addToComponents(Lit498, Lit502, Lit501, lambda$Fn193);
        }
        this.VerticalArrangement8 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit498, Lit503, Lit504, lambda$Fn194), $result);
        } else {
            addToComponents(Lit498, Lit505, Lit504, lambda$Fn195);
        }
        this.Label24 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit504, Lit506, Lit507, lambda$Fn196), $result);
        } else {
            addToComponents(Lit504, Lit510, Lit507, lambda$Fn197);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit513, this.Label24$Click);
        } else {
            addToFormEnvironment(Lit513, this.Label24$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Label24", "Click");
        } else {
            addToEvents(Lit507, Lit205);
        }
        this.btnSetRingtone = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit504, Lit514, Lit511, lambda$Fn198), $result);
        } else {
            addToComponents(Lit504, Lit518, Lit511, lambda$Fn199);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit525, this.btnSetRingtone$Click);
        } else {
            addToFormEnvironment(Lit525, this.btnSetRingtone$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnSetRingtone", "Click");
        } else {
            addToEvents(Lit511, Lit205);
        }
        this.Spacer3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit498, Lit526, Lit527, lambda$Fn200), $result);
        } else {
            addToComponents(Lit498, Lit528, Lit527, lambda$Fn201);
        }
        this.Spacer1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit80, Lit529, Lit71, lambda$Fn202), $result);
        } else {
            addToComponents(Lit80, Lit531, Lit71, lambda$Fn203);
        }
        this.HorizontalArrangement11 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit80, Lit532, Lit533, lambda$Fn204), $result);
        } else {
            addToComponents(Lit80, Lit534, Lit533, lambda$Fn205);
        }
        this.HorizontalScrollArrangement1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit533, Lit535, Lit536, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit533, Lit537, Lit536, Boolean.FALSE);
        }
        this.btnDukes = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit536, Lit538, Lit539, lambda$Fn206), $result);
        } else {
            addToComponents(Lit536, Lit544, Lit539, lambda$Fn207);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit550, this.btnDukes$Click);
        } else {
            addToFormEnvironment(Lit550, this.btnDukes$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnDukes", "Click");
        } else {
            addToEvents(Lit539, Lit205);
        }
        this.btnSndFx = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit536, Lit551, Lit552, lambda$Fn208), $result);
        } else {
            addToComponents(Lit536, Lit553, Lit552, lambda$Fn209);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit556, this.btnSndFx$Click);
        } else {
            addToFormEnvironment(Lit556, this.btnSndFx$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnSndFx", "Click");
        } else {
            addToEvents(Lit552, Lit205);
        }
        this.btnBabes = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit536, Lit557, Lit558, lambda$Fn210), $result);
        } else {
            addToComponents(Lit536, Lit560, Lit558, lambda$Fn211);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit563, this.btnBabes$Click);
        } else {
            addToFormEnvironment(Lit563, this.btnBabes$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnBabes", "Click");
        } else {
            addToEvents(Lit558, Lit205);
        }
        this.btnEnmy = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit536, Lit564, Lit565, lambda$Fn212), $result);
        } else {
            addToComponents(Lit536, Lit566, Lit565, lambda$Fn213);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit569, this.btnEnmy$Click);
        } else {
            addToFormEnvironment(Lit569, this.btnEnmy$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnEnmy", "Click");
        } else {
            addToEvents(Lit565, Lit205);
        }
        this.btnAll = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit536, Lit570, Lit571, lambda$Fn214), $result);
        } else {
            addToComponents(Lit536, Lit574, Lit571, lambda$Fn215);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit577, this.btnAll$Click);
        } else {
            addToFormEnvironment(Lit577, this.btnAll$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnAll", "Click");
        } else {
            addToEvents(Lit571, Lit205);
        }
        this.AdMob1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit578, Lit579, lambda$Fn216), $result);
        } else {
            addToComponents(Lit0, Lit582, Lit579, lambda$Fn217);
        }
        this.File1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit583, Lit545, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit584, Lit545, Boolean.FALSE);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit600, this.File1$GotText);
        } else {
            addToFormEnvironment(Lit600, this.File1$GotText);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "File1", "GotText");
        } else {
            addToEvents(Lit545, Lit601);
        }
        this.File2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit602, Lit548, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit603, Lit548, Boolean.FALSE);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit606, this.File2$GotText);
        } else {
            addToFormEnvironment(Lit606, this.File2$GotText);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "File2", "GotText");
        } else {
            addToEvents(Lit548, Lit601);
        }
        this.Clock1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit607, Lit608, lambda$Fn219), $result);
        } else {
            addToComponents(Lit0, Lit612, Lit608, lambda$Fn220);
        }
        this.Clock2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit613, Lit614, lambda$Fn221), $result);
        } else {
            addToComponents(Lit0, Lit615, Lit614, lambda$Fn222);
        }
        this.Player1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit616, Lit424, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit617, Lit424, Boolean.FALSE);
        }
        this.Sound1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit618, Lit619, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit620, Lit619, Boolean.FALSE);
        }
        this.File3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit621, Lit622, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit623, Lit622, Boolean.FALSE);
        }
        this.File4 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit624, Lit625, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit626, Lit625, Boolean.FALSE);
        }
        this.File5 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit627, Lit628, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit629, Lit628, Boolean.FALSE);
        }
        this.File6 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit630, Lit631, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit632, Lit631, Boolean.FALSE);
        }
        this.ListUtils1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit633, Lit634, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit635, Lit634, Boolean.FALSE);
        }
        this.TaifunFile1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit636, Lit637, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit638, Lit637, Boolean.FALSE);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit651, this.TaifunFile1$Copied);
        } else {
            addToFormEnvironment(Lit651, this.TaifunFile1$Copied);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "TaifunFile1", "Copied");
        } else {
            addToEvents(Lit637, Lit652);
        }
        this.TaifunSettings1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit653, Lit105, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit654, Lit105, Boolean.FALSE);
        }
        this.Notifier1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit655, Lit469, lambda$Fn223), $result);
        } else {
            addToComponents(Lit0, Lit657, Lit469, lambda$Fn224);
        }
        this.NotifierQuit = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit658, Lit147, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit659, Lit147, Boolean.FALSE);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit662, this.NotifierQuit$AfterChoosing);
        } else {
            addToFormEnvironment(Lit662, this.NotifierQuit$AfterChoosing);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "NotifierQuit", "AfterChoosing");
        } else {
            addToEvents(Lit147, Lit663);
        }
        this.NotifierApplyRingtone = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit664, Lit475, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit665, Lit475, Boolean.FALSE);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit672, this.NotifierApplyRingtone$AfterChoosing);
        } else {
            addToFormEnvironment(Lit672, this.NotifierApplyRingtone$AfterChoosing);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "NotifierApplyRingtone", "AfterChoosing");
        } else {
            addToEvents(Lit475, Lit663);
        }
        this.ActivityStarter1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit673, Lit118, lambda$Fn225), $result);
        } else {
            addToComponents(Lit0, Lit677, Lit118, lambda$Fn226);
        }
        this.NotifierAbout = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit678, Lit134, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit679, Lit134, Boolean.FALSE);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit682, this.NotifierAbout$AfterChoosing);
        } else {
            addToFormEnvironment(Lit682, this.NotifierAbout$AfterChoosing);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "NotifierAbout", "AfterChoosing");
        } else {
            addToEvents(Lit134, Lit663);
        }
        this.ClockTransparency3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit683, Lit519, lambda$Fn227), $result);
        } else {
            addToComponents(Lit0, Lit684, Lit519, lambda$Fn228);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit687, this.ClockTransparency3$Timer);
        } else {
            addToFormEnvironment(Lit687, this.ClockTransparency3$Timer);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "ClockTransparency3", "Timer");
        } else {
            addToEvents(Lit519, Lit688);
        }
        this.TinyDB1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit689, Lit153, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit690, Lit153, Boolean.FALSE);
        }
        this.LanguageNotifier = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit691, Lit123, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit692, Lit123, Boolean.FALSE);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit697, this.LanguageNotifier$AfterChoosing);
        } else {
            addToFormEnvironment(Lit697, this.LanguageNotifier$AfterChoosing);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "LanguageNotifier", "AfterChoosing");
        } else {
            addToEvents(Lit123, Lit663);
        }
        this.randomSoundProcedurePlayerClock = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit698, Lit58, lambda$Fn229), $result);
        } else {
            addToComponents(Lit0, Lit699, Lit58, lambda$Fn230);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit700, this.randomSoundProcedurePlayerClock$Timer);
        } else {
            addToFormEnvironment(Lit700, this.randomSoundProcedurePlayerClock$Timer);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "randomSoundProcedurePlayerClock", "Timer");
        } else {
            addToEvents(Lit58, Lit688);
        }
        this.randomSoundProcedurePlayer = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit701, Lit56, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit0, Lit702, Lit56, Boolean.FALSE);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit703, this.randomSoundProcedurePlayer$Completed);
        } else {
            addToFormEnvironment(Lit703, this.randomSoundProcedurePlayer$Completed);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "randomSoundProcedurePlayer", "Completed");
        } else {
            addToEvents(Lit56, Lit704);
        }
        runtime.initRuntime();
    }

    static Object lambda3() throws Throwable {
        runtime.callComponentMethod(Lit0, Lit4, LList.Empty, LList.Empty);
        runtime.callComponentMethod(Lit0, Lit5, LList.Empty, LList.Empty);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("Sound Settings", ""), Lit7);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("System Sound Settings", ""), Lit8);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("Language", ""), Lit9);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("About", ""), Lit10);
        return runtime.callComponentMethod(Lit0, Lit6, LList.list2("Exit App", ""), Lit11);
    }

    static Procedure lambda4() {
        return lambda$Fn4;
    }

    static Object lambda5() throws Throwable {
        runtime.callComponentMethod(Lit0, Lit4, LList.Empty, LList.Empty);
        runtime.callComponentMethod(Lit0, Lit5, LList.Empty, LList.Empty);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("Sound Settings", ""), Lit12);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("System Sound Settings", ""), Lit13);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("Language", ""), Lit14);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("About", ""), Lit15);
        return runtime.callComponentMethod(Lit0, Lit6, LList.list2("Exit App", ""), Lit16);
    }

    static Object lambda6() throws Throwable {
        runtime.callComponentMethod(Lit0, Lit4, LList.Empty, LList.Empty);
        runtime.callComponentMethod(Lit0, Lit5, LList.Empty, LList.Empty);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("Controle des volumes", ""), Lit18);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("Sons et Notification", ""), Lit19);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("Langue", ""), Lit20);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("À Propos", ""), Lit21);
        return runtime.callComponentMethod(Lit0, Lit6, LList.list2("Sortir", ""), Lit22);
    }

    static Procedure lambda7() {
        return lambda$Fn7;
    }

    static Object lambda8() throws Throwable {
        runtime.callComponentMethod(Lit0, Lit4, LList.Empty, LList.Empty);
        runtime.callComponentMethod(Lit0, Lit5, LList.Empty, LList.Empty);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("Controle des volumes", ""), Lit23);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("Sons et Notification", ""), Lit24);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("Langue", ""), Lit25);
        runtime.callComponentMethod(Lit0, Lit6, LList.list2("À Propos", ""), Lit26);
        return runtime.callComponentMethod(Lit0, Lit6, LList.list2("Sortir", ""), Lit27);
    }

    static Procedure lambda10() {
        return lambda$Fn10;
    }

    static Object lambda11() {
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "English"), Lit47, "=") != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit31, Lit32, "Set As", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit34, Lit32, "Press \"Back\" to return.", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit35, Lit32, "Sound Controls | ", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit36, Lit32, "Ringtone Settings", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit37, Lit32, "Show Volume System UI", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit38, Lit32, "Ring Volume", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit39, Lit32, "Notification Volume", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit40, Lit32, "Alarm Volume", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit41, Lit32, "Current Settings : ", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit42, Lit32, "Ringtone : ", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit43, Lit32, "Notification : ", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit44, Lit32, "Alarm : ", Lit33);
            return runtime.setAndCoerceProperty$Ex(Lit45, Lit32, "Listen to : ", Lit33);
        }
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "Francais"), Lit48, "=") == Boolean.FALSE) {
            return Values.empty;
        }
        runtime.setAndCoerceProperty$Ex(Lit31, Lit32, "Set As", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit34, Lit32, "Appuyer sur \"Retour\" pour revenir en arrière.", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit35, Lit32, "Contrôle du son | ", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit36, Lit32, "Configuration de la sonnerie", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit37, Lit32, "Afficher les controles de volume", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit38, Lit32, "Volume de la sonnerie", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit39, Lit32, "Volume des Notifications", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit40, Lit32, "Volume des alarmes", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit41, Lit32, "Configuration Actuelle : ", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit42, Lit32, "Sonnerie : ", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit43, Lit32, "Notification : ", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit44, Lit32, "Alarme : ", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit45, Lit32, "Écouter : ", Lit33);
    }

    static Object lambda9() {
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "English"), Lit30, "=") != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit31, Lit32, "Set As", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit34, Lit32, "Press \"Back\" to return.", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit35, Lit32, "Sound Controls | ", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit36, Lit32, "Ringtone Settings", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit37, Lit32, "Show Volume System UI", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit38, Lit32, "Ring Volume", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit39, Lit32, "Notification Volume", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit40, Lit32, "Alarm Volume", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit41, Lit32, "Current Settings : ", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit42, Lit32, "Ringtone : ", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit43, Lit32, "Notification : ", Lit33);
            runtime.setAndCoerceProperty$Ex(Lit44, Lit32, "Alarm : ", Lit33);
            return runtime.setAndCoerceProperty$Ex(Lit45, Lit32, "Listen to : ", Lit33);
        }
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "Francais"), Lit46, "=") == Boolean.FALSE) {
            return Values.empty;
        }
        runtime.setAndCoerceProperty$Ex(Lit31, Lit32, "Set As", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit34, Lit32, "Appuyer sur \"Retour\" pour revenir en arrière.", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit35, Lit32, "Contrôle du son | ", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit36, Lit32, "Configuration de la sonnerie", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit37, Lit32, "Afficher les controles de volume", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit38, Lit32, "Volume de la sonnerie", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit39, Lit32, "Volume des Notifications", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit40, Lit32, "Volume des alarmes", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit41, Lit32, "Configuration Actuelle : ", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit42, Lit32, "Sonnerie : ", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit43, Lit32, "Notification : ", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit44, Lit32, "Alarme : ", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit45, Lit32, "Écouter : ", Lit33);
    }

    static Object lambda12() {
        SimpleSymbol simpleSymbol = Lit50;
        ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnpick$Mnrandom;
        ModuleMethod moduleMethod2 = runtime.make$Mnyail$Mnlist;
        Pair pairList1 = LList.list1("PAY.mp3");
        LList.chain1(LList.chain1(LList.chain4(pairList1, "GETSOM.mp3", "LOOKIN.mp3", "GMEOVR.mp3", "GROOVY.mp3"), "READY2A.mp3"), "SHAKE.mp3");
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(moduleMethod, LList.list1(runtime.callYailPrimitive(moduleMethod2, pairList1, Lit51, "make a list")), Lit52, "pick random item"));
    }

    static Procedure lambda13() {
        return lambda$Fn13;
    }

    static Object lambda14() {
        SimpleSymbol simpleSymbol = Lit50;
        ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnpick$Mnrandom;
        ModuleMethod moduleMethod2 = runtime.make$Mnyail$Mnlist;
        Pair pairList1 = LList.list1("PAY.mp3");
        LList.chain1(LList.chain1(LList.chain4(pairList1, "GETSOM.mp3", "LOOKIN.mp3", "GMEOVR.mp3", "GROOVY.mp3"), "READY2A.mp3"), "SHAKE.mp3");
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(moduleMethod, LList.list1(runtime.callYailPrimitive(moduleMethod2, pairList1, Lit53, "make a list")), Lit54, "pick random item"));
    }

    static Object lambda15() throws Throwable {
        Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit49, runtime.$Stthe$Mnnull$Mnvalue$St));
        runtime.setAndCoerceProperty$Ex(Lit56, Lit57, runtime.lookupGlobalVarInCurrentFormEnvironment(Lit50, runtime.$Stthe$Mnnull$Mnvalue$St), Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit58, Lit59, Boolean.TRUE, Lit60);
    }

    static Procedure lambda16() {
        return lambda$Fn16;
    }

    static Object lambda17() throws Throwable {
        Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit49, runtime.$Stthe$Mnnull$Mnvalue$St));
        runtime.setAndCoerceProperty$Ex(Lit56, Lit57, runtime.lookupGlobalVarInCurrentFormEnvironment(Lit50, runtime.$Stthe$Mnnull$Mnvalue$St), Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit58, Lit59, Boolean.TRUE, Lit60);
    }

    static Object lambda18() {
        return runtime.callYailPrimitive(runtime.close$Mnscreen, LList.Empty, LList.Empty, "close screen");
    }

    static Procedure lambda19() {
        return lambda$Fn19;
    }

    static Object lambda20() {
        return runtime.callYailPrimitive(runtime.close$Mnscreen, LList.Empty, LList.Empty, "close screen");
    }

    static Object lambda21() {
        return runtime.callYailPrimitive(runtime.open$Mnanother$Mnscreen, LList.list1("Screen2"), Lit63, "open another screen");
    }

    static Procedure lambda22() {
        return lambda$Fn22;
    }

    static Object lambda23() {
        return runtime.callYailPrimitive(runtime.open$Mnanother$Mnscreen, LList.list1("Screen2"), Lit64, "open another screen");
    }

    /* JADX INFO: compiled from: Screen2.yail */
    public class frame extends ModuleBody {
        Screen2 $main;

        @Override // gnu.expr.ModuleBody
        public Object apply0(ModuleMethod moduleMethod) throws Throwable {
            switch (moduleMethod.selector) {
                case 25:
                    return Screen2.lambda2();
                case 26:
                    this.$main.$define();
                    return Values.empty;
                case 27:
                    return Screen2.lambda3();
                case 28:
                    return Screen2.lambda5();
                case 29:
                    return Screen2.lambda4();
                case 30:
                    return Screen2.lambda6();
                case 31:
                    return Screen2.lambda8();
                case 32:
                    return Screen2.lambda7();
                case 33:
                    return Screen2.lambda9();
                case 34:
                    return Screen2.lambda11();
                case 35:
                    return Screen2.lambda10();
                case 36:
                    return Screen2.lambda12();
                case 37:
                    return Screen2.lambda14();
                case 38:
                    return Screen2.lambda13();
                case 39:
                    return Screen2.lambda15();
                case 40:
                    return Screen2.lambda17();
                case 41:
                    return Screen2.lambda16();
                case 42:
                    return Screen2.lambda18();
                case 43:
                    return Screen2.lambda20();
                case 44:
                    return Screen2.lambda19();
                case 45:
                    return Screen2.lambda21();
                case 46:
                    return Screen2.lambda23();
                case 47:
                    return Screen2.lambda22();
                case 48:
                    return Screen2.lambda24();
                case android.support.v7.appcompat.R.styleable.Theme_actionButtonStyle /* 49 */:
                    return Screen2.lambda26();
                case 50:
                    return Screen2.lambda25();
                case android.support.v7.appcompat.R.styleable.Theme_buttonBarButtonStyle /* 51 */:
                    return Screen2.lambda27();
                case android.support.v7.appcompat.R.styleable.Theme_selectableItemBackground /* 52 */:
                    return Screen2.lambda29();
                case android.support.v7.appcompat.R.styleable.Theme_selectableItemBackgroundBorderless /* 53 */:
                    return Screen2.lambda28();
                case android.support.v7.appcompat.R.styleable.Theme_dividerVertical /* 54 */:
                    return Screen2.lambda30();
                case android.support.v7.appcompat.R.styleable.Theme_dividerHorizontal /* 55 */:
                    return Screen2.lambda31();
                case android.support.v7.appcompat.R.styleable.Theme_activityChooserViewStyle /* 56 */:
                    return Screen2.lambda32();
                case android.support.v7.appcompat.R.styleable.Theme_toolbarStyle /* 57 */:
                    return Screen2.lambda33();
                case android.support.v7.appcompat.R.styleable.Theme_toolbarNavigationButtonStyle /* 58 */:
                    return Screen2.lambda34();
                case android.support.v7.appcompat.R.styleable.Theme_popupMenuStyle /* 59 */:
                    return Screen2.lambda35();
                case 60:
                    return Screen2.lambda36();
                case android.support.v7.appcompat.R.styleable.Theme_editTextColor /* 61 */:
                    return Screen2.lambda37();
                case android.support.v7.appcompat.R.styleable.Theme_editTextBackground /* 62 */:
                    return Screen2.lambda38();
                case android.support.v7.appcompat.R.styleable.Theme_textAppearanceSearchResultTitle /* 63 */:
                    return Screen2.lambda39();
                case 64:
                    return Screen2.lambda40();
                case android.support.v7.appcompat.R.styleable.Theme_textColorSearchUrl /* 65 */:
                case android.support.v7.appcompat.R.styleable.Theme_buttonBarNeutralButtonStyle /* 95 */:
                case 106:
                case 117:
                case 128:
                case 163:
                case 215:
                case 263:
                case 264:
                case 265:
                case 270:
                case 273:
                case 274:
                case 277:
                case 281:
                default:
                    return super.apply0(moduleMethod);
                case android.support.v7.appcompat.R.styleable.Theme_searchViewStyle /* 66 */:
                    return this.$main.Screen2$InitializeMenu();
                case android.support.v7.appcompat.R.styleable.Theme_listPreferredItemHeight /* 67 */:
                    return this.$main.Screen2$BackPressed();
                case android.support.v7.appcompat.R.styleable.Theme_listPreferredItemHeightSmall /* 68 */:
                    return this.$main.Screen2$Initialize();
                case android.support.v7.appcompat.R.styleable.Theme_listPreferredItemHeightLarge /* 69 */:
                    return this.$main.Screen2$ScreenOrientationChanged();
                case 70:
                    return Screen2.lambda51();
                case android.support.v7.appcompat.R.styleable.Theme_listPreferredItemPaddingRight /* 71 */:
                    return Screen2.lambda52();
                case android.support.v7.appcompat.R.styleable.Theme_dropDownListViewStyle /* 72 */:
                    return Screen2.lambda53();
                case android.support.v7.appcompat.R.styleable.Theme_listPopupWindowStyle /* 73 */:
                    return Screen2.lambda54();
                case android.support.v7.appcompat.R.styleable.Theme_textAppearanceListItem /* 74 */:
                    return Screen2.lambda55();
                case android.support.v7.appcompat.R.styleable.Theme_textAppearanceListItemSmall /* 75 */:
                    return Screen2.lambda56();
                case PrettyWriter.NEWLINE_LITERAL /* 76 */:
                    return Screen2.lambda57();
                case 77:
                    return Screen2.lambda58();
                case 78:
                    return Screen2.lambda59();
                case android.support.v7.appcompat.R.styleable.Theme_listChoiceBackgroundIndicator /* 79 */:
                    return Screen2.lambda60();
                case android.support.v7.appcompat.R.styleable.Theme_colorPrimary /* 80 */:
                    return Screen2.lambda61();
                case android.support.v7.appcompat.R.styleable.Theme_colorPrimaryDark /* 81 */:
                    return Screen2.lambda62();
                case 82:
                    return this.$main.LabelSoundControls$Click();
                case 83:
                    return Screen2.lambda63();
                case android.support.v7.appcompat.R.styleable.Theme_colorControlActivated /* 84 */:
                    return Screen2.lambda64();
                case android.support.v7.appcompat.R.styleable.Theme_colorControlHighlight /* 85 */:
                    return this.$main.LabelRingtoneSettings$Click();
                case android.support.v7.appcompat.R.styleable.Theme_colorButtonNormal /* 86 */:
                    return Screen2.lambda65();
                case android.support.v7.appcompat.R.styleable.Theme_colorSwitchThumbNormal /* 87 */:
                    return Screen2.lambda66();
                case android.support.v7.appcompat.R.styleable.Theme_alertDialogStyle /* 88 */:
                    return this.$main.btnSoundClose$Click();
                case android.support.v7.appcompat.R.styleable.Theme_alertDialogButtonGroupStyle /* 89 */:
                    return Screen2.lambda67();
                case 90:
                    return Screen2.lambda68();
                case android.support.v7.appcompat.R.styleable.Theme_alertDialogTheme /* 91 */:
                    return Screen2.lambda69();
                case android.support.v7.appcompat.R.styleable.Theme_textColorAlertDialogListItem /* 92 */:
                    return Screen2.lambda70();
                case android.support.v7.appcompat.R.styleable.Theme_buttonBarPositiveButtonStyle /* 93 */:
                    return Screen2.lambda71();
                case android.support.v7.appcompat.R.styleable.Theme_buttonBarNegativeButtonStyle /* 94 */:
                    return Screen2.lambda72();
                case android.support.v7.appcompat.R.styleable.Theme_autoCompleteTextViewStyle /* 96 */:
                    return Screen2.lambda73();
                case android.support.v7.appcompat.R.styleable.Theme_buttonStyle /* 97 */:
                    return Screen2.lambda74();
                case android.support.v7.appcompat.R.styleable.Theme_buttonStyleSmall /* 98 */:
                    return Screen2.lambda75();
                case android.support.v7.appcompat.R.styleable.Theme_checkboxStyle /* 99 */:
                    return Screen2.lambda76();
                case 100:
                    return Screen2.lambda77();
                case 101:
                    return Screen2.lambda78();
                case 102:
                    return Screen2.lambda79();
                case 103:
                    return Screen2.lambda80();
                case 104:
                    return Screen2.lambda81();
                case 105:
                    return Screen2.lambda82();
                case 107:
                    return Screen2.lambda83();
                case 108:
                    return Screen2.lambda84();
                case 109:
                    return Screen2.lambda85();
                case Constants.BILLING_ERROR_OTHER_ERROR /* 110 */:
                    return Screen2.lambda86();
                case Constants.BILLING_ERROR_CONSUME_FAILED /* 111 */:
                    return Screen2.lambda87();
                case 112:
                    return Screen2.lambda88();
                case 113:
                    return Screen2.lambda89();
                case 114:
                    return Screen2.lambda90();
                case 115:
                    return Screen2.lambda91();
                case 116:
                    return Screen2.lambda92();
                case 118:
                    return Screen2.lambda93();
                case 119:
                    return Screen2.lambda94();
                case 120:
                    return Screen2.lambda95();
                case 121:
                    return Screen2.lambda96();
                case 122:
                    return Screen2.lambda97();
                case 123:
                    return Screen2.lambda98();
                case 124:
                    return Screen2.lambda99();
                case 125:
                    return Screen2.lambda100();
                case TransportMediator.KEYCODE_MEDIA_PLAY /* 126 */:
                    return Screen2.lambda101();
                case TransportMediator.KEYCODE_MEDIA_PAUSE /* 127 */:
                    return Screen2.lambda102();
                case 129:
                    return Screen2.lambda103();
                case TransportMediator.KEYCODE_MEDIA_RECORD /* 130 */:
                    return Screen2.lambda104();
                case 131:
                    return Screen2.lambda105();
                case 132:
                    return Screen2.lambda106();
                case 133:
                    return Screen2.lambda107();
                case 134:
                    return Screen2.lambda108();
                case 135:
                    return Screen2.lambda109();
                case 136:
                    return Screen2.lambda110();
                case 137:
                    return Screen2.lambda111();
                case 138:
                    return Screen2.lambda112();
                case 139:
                    return Screen2.lambda113();
                case 140:
                    return Screen2.lambda114();
                case 141:
                    return Screen2.lambda115();
                case 142:
                    return Screen2.lambda116();
                case 143:
                    return Screen2.lambda117();
                case 144:
                    return Screen2.lambda118();
                case 145:
                    return Screen2.lambda119();
                case 146:
                    return Screen2.lambda120();
                case 147:
                    return Screen2.lambda121();
                case 148:
                    return Screen2.lambda122();
                case 149:
                    return Screen2.lambda123();
                case 150:
                    return Screen2.lambda124();
                case 151:
                    return Screen2.lambda125();
                case 152:
                    return Screen2.lambda126();
                case 153:
                    return Screen2.lambda127();
                case 154:
                    return Screen2.lambda128();
                case 155:
                    return Screen2.lambda129();
                case 156:
                    return Screen2.lambda130();
                case 157:
                    return Screen2.lambda131();
                case 158:
                    return Screen2.lambda132();
                case 159:
                    return Screen2.lambda133();
                case ComponentConstants.TEXTBOX_PREFERRED_WIDTH /* 160 */:
                    return Screen2.lambda134();
                case 161:
                    return Screen2.lambda135();
                case 162:
                    return Screen2.lambda136();
                case 164:
                    return Screen2.lambda137();
                case 165:
                    return Screen2.lambda138();
                case 166:
                    return Screen2.lambda139();
                case 167:
                    return Screen2.lambda140();
                case 168:
                    return this.$main.LabelPlay$Click();
                case YaVersion.YOUNG_ANDROID_VERSION /* 169 */:
                    return Screen2.lambda141();
                case 170:
                    return Screen2.lambda142();
                case 171:
                    return Screen2.lambda143();
                case 172:
                    return Screen2.lambda144();
                case 173:
                    return this.$main.LabelStop$Click();
                case 174:
                    return Screen2.lambda145();
                case 175:
                    return Screen2.lambda146();
                case 176:
                    return Screen2.lambda147();
                case 177:
                    return Screen2.lambda148();
                case 178:
                    return Screen2.lambda149();
                case 179:
                    return Screen2.lambda150();
                case 180:
                    return Screen2.lambda151();
                case 181:
                    return Screen2.lambda152();
                case 182:
                    return this.$main.btnRestore$Click();
                case 183:
                    return Screen2.lambda153();
                case 184:
                    return Screen2.lambda154();
                case 185:
                    return this.$main.btnBackup$Click();
                case 186:
                    return Screen2.lambda155();
                case 187:
                    return Screen2.lambda156();
                case 188:
                    return this.$main.btnPlayPreview$Click();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG /* 189 */:
                    return Screen2.lambda157();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SEEK /* 190 */:
                    return Screen2.lambda158();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PLAY /* 191 */:
                    return this.$main.btnStopPreview$Click();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE /* 192 */:
                    return Screen2.lambda159();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP /* 193 */:
                    return Screen2.lambda160();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SOURCE /* 194 */:
                    return Screen2.lambda161();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN /* 195 */:
                    return Screen2.lambda162();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_DURATION /* 196 */:
                    return Screen2.lambda163();
                case 197:
                    return Screen2.lambda164();
                case 198:
                    return this.$main.ListViewCustom1$AfterPicking();
                case 199:
                    return Screen2.lambda165();
                case HttpRequestContext.HTTP_OK /* 200 */:
                    return Screen2.lambda166();
                case ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED /* 201 */:
                    return Screen2.lambda167();
                case 202:
                    return Screen2.lambda168();
                case 203:
                    return Screen2.lambda169();
                case 204:
                    return Screen2.lambda170();
                case 205:
                    return Screen2.lambda171();
                case 206:
                    return Screen2.lambda172();
                case 207:
                    return Screen2.lambda173();
                case 208:
                    return Screen2.lambda174();
                case 209:
                    return Screen2.lambda175();
                case 210:
                    return Screen2.lambda176();
                case 211:
                    return Screen2.lambda177();
                case 212:
                    return Screen2.lambda178();
                case 213:
                    return Screen2.lambda179();
                case 214:
                    return Screen2.lambda180();
                case 216:
                    return Screen2.lambda181();
                case 217:
                    return Screen2.lambda182();
                case 218:
                    return Screen2.lambda183();
                case 219:
                    return Screen2.lambda184();
                case 220:
                    return this.$main.btnSet$Click();
                case 221:
                    return Screen2.lambda185();
                case 222:
                    return Screen2.lambda186();
                case 223:
                    return this.$main.btnReset$Click();
                case 224:
                    return Screen2.lambda187();
                case 225:
                    return Screen2.lambda188();
                case 226:
                    return Screen2.lambda189();
                case 227:
                    return Screen2.lambda190();
                case 228:
                    return Screen2.lambda191();
                case 229:
                    return Screen2.lambda192();
                case 230:
                    return Screen2.lambda193();
                case 231:
                    return Screen2.lambda194();
                case 232:
                    return Screen2.lambda195();
                case 233:
                    return Screen2.lambda196();
                case 234:
                    return Screen2.lambda197();
                case 235:
                    return Screen2.lambda198();
                case 236:
                    return this.$main.Label24$Click();
                case 237:
                    return Screen2.lambda199();
                case 238:
                    return Screen2.lambda200();
                case 239:
                    return this.$main.btnSetRingtone$Click();
                case 240:
                    return Screen2.lambda201();
                case LispEscapeFormat.ESCAPE_NORMAL /* 241 */:
                    return Screen2.lambda202();
                case LispEscapeFormat.ESCAPE_ALL /* 242 */:
                    return Screen2.lambda203();
                case 243:
                    return Screen2.lambda204();
                case 244:
                    return Screen2.lambda205();
                case 245:
                    return Screen2.lambda206();
                case 246:
                    return Screen2.lambda207();
                case 247:
                    return Screen2.lambda208();
                case 248:
                    return this.$main.btnDukes$Click();
                case 249:
                    return Screen2.lambda209();
                case 250:
                    return Screen2.lambda210();
                case Telnet.WILL /* 251 */:
                    return this.$main.btnSndFx$Click();
                case Telnet.WONT /* 252 */:
                    return Screen2.lambda211();
                case Telnet.DO /* 253 */:
                    return Screen2.lambda212();
                case Telnet.DONT /* 254 */:
                    return this.$main.btnBabes$Click();
                case 255:
                    return Screen2.lambda213();
                case 256:
                    return Screen2.lambda214();
                case InputDeviceCompat.SOURCE_KEYBOARD /* 257 */:
                    return this.$main.btnEnmy$Click();
                case 258:
                    return Screen2.lambda215();
                case 259:
                    return Screen2.lambda216();
                case 260:
                    return this.$main.btnAll$Click();
                case 261:
                    return Screen2.lambda217();
                case 262:
                    return Screen2.lambda218();
                case 266:
                    return Screen2.lambda220();
                case 267:
                    return Screen2.lambda221();
                case 268:
                    return Screen2.lambda222();
                case 269:
                    return Screen2.lambda223();
                case 271:
                    return Screen2.lambda224();
                case 272:
                    return Screen2.lambda225();
                case 275:
                    return Screen2.lambda226();
                case 276:
                    return Screen2.lambda227();
                case 278:
                    return Screen2.lambda228();
                case 279:
                    return Screen2.lambda229();
                case 280:
                    return this.$main.ClockTransparency3$Timer();
                case 282:
                    return Screen2.lambda230();
                case 283:
                    return Screen2.lambda231();
                case 284:
                    return this.$main.randomSoundProcedurePlayerClock$Timer();
                case 285:
                    return this.$main.randomSoundProcedurePlayer$Completed();
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 25:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 26:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 27:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 28:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 29:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 30:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 31:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 32:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 33:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 34:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 35:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 36:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 37:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 38:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 39:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 40:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 41:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 42:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 43:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 44:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 45:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 46:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 47:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 48:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_actionButtonStyle /* 49 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 50:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_buttonBarButtonStyle /* 51 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_selectableItemBackground /* 52 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_selectableItemBackgroundBorderless /* 53 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_dividerVertical /* 54 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_dividerHorizontal /* 55 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_activityChooserViewStyle /* 56 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_toolbarStyle /* 57 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_toolbarNavigationButtonStyle /* 58 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_popupMenuStyle /* 59 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 60:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_editTextColor /* 61 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_editTextBackground /* 62 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_textAppearanceSearchResultTitle /* 63 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 64:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_textColorSearchUrl /* 65 */:
                case android.support.v7.appcompat.R.styleable.Theme_buttonBarNeutralButtonStyle /* 95 */:
                case 106:
                case 117:
                case 128:
                case 163:
                case 215:
                case 263:
                case 264:
                case 265:
                case 270:
                case 273:
                case 274:
                case 277:
                case 281:
                default:
                    return super.match0(moduleMethod, callContext);
                case android.support.v7.appcompat.R.styleable.Theme_searchViewStyle /* 66 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_listPreferredItemHeight /* 67 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_listPreferredItemHeightSmall /* 68 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_listPreferredItemHeightLarge /* 69 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 70:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_listPreferredItemPaddingRight /* 71 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_dropDownListViewStyle /* 72 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_listPopupWindowStyle /* 73 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_textAppearanceListItem /* 74 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_textAppearanceListItemSmall /* 75 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case PrettyWriter.NEWLINE_LITERAL /* 76 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 77:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 78:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_listChoiceBackgroundIndicator /* 79 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_colorPrimary /* 80 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_colorPrimaryDark /* 81 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 82:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 83:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_colorControlActivated /* 84 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_colorControlHighlight /* 85 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_colorButtonNormal /* 86 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_colorSwitchThumbNormal /* 87 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_alertDialogStyle /* 88 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_alertDialogButtonGroupStyle /* 89 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 90:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_alertDialogTheme /* 91 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_textColorAlertDialogListItem /* 92 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_buttonBarPositiveButtonStyle /* 93 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_buttonBarNegativeButtonStyle /* 94 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_autoCompleteTextViewStyle /* 96 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_buttonStyle /* 97 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_buttonStyleSmall /* 98 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_checkboxStyle /* 99 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 100:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 101:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 102:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 103:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 104:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 105:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 107:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 108:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 109:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case Constants.BILLING_ERROR_OTHER_ERROR /* 110 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case Constants.BILLING_ERROR_CONSUME_FAILED /* 111 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 112:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 113:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 114:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 115:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 116:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 118:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 119:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 120:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 121:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 122:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 123:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 124:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 125:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case TransportMediator.KEYCODE_MEDIA_PLAY /* 126 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case TransportMediator.KEYCODE_MEDIA_PAUSE /* 127 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 129:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case TransportMediator.KEYCODE_MEDIA_RECORD /* 130 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 131:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 132:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 133:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 134:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 135:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 136:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 137:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 138:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 139:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 140:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 141:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 142:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 143:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 144:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 145:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 146:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 147:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 148:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 149:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 150:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 151:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 152:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 153:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 154:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 155:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 156:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 157:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 158:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 159:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case ComponentConstants.TEXTBOX_PREFERRED_WIDTH /* 160 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 161:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 162:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 164:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 165:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 166:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 167:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 168:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case YaVersion.YOUNG_ANDROID_VERSION /* 169 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 170:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 171:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 172:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 173:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 174:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 175:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 176:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 177:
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
                case 180:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 181:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 182:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 183:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 184:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 185:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 186:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 187:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 188:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG /* 189 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SEEK /* 190 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PLAY /* 191 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE /* 192 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP /* 193 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SOURCE /* 194 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN /* 195 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_DURATION /* 196 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 197:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 198:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 199:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case HttpRequestContext.HTTP_OK /* 200 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED /* 201 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 202:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 203:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 204:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 205:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 206:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 207:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 208:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 209:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 210:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 211:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 212:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 213:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 214:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 216:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 217:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 218:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 219:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 220:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 221:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 222:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 223:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 224:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 225:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 226:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 227:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 228:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 229:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 230:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 231:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 232:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 233:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 234:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 235:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 236:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 237:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 238:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 239:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 240:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case LispEscapeFormat.ESCAPE_NORMAL /* 241 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case LispEscapeFormat.ESCAPE_ALL /* 242 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 243:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 244:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 245:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 246:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 247:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 248:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 249:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 250:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case Telnet.WILL /* 251 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case Telnet.WONT /* 252 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case Telnet.DO /* 253 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case Telnet.DONT /* 254 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 255:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 256:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case InputDeviceCompat.SOURCE_KEYBOARD /* 257 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 258:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 259:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 260:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 261:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 262:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 266:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 267:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 268:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 269:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 271:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 272:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 275:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 276:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 278:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 279:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 280:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 282:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 283:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 284:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 285:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 11:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 13:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 15:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 20:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 21:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 22:
                    if (!(obj instanceof Screen2)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_textColorSearchUrl /* 65 */:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case android.support.v7.appcompat.R.styleable.Theme_buttonBarNeutralButtonStyle /* 95 */:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 106:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 117:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 128:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 263:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 264:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 265:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 273:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 274:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 277:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 281:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                default:
                    return super.match1(moduleMethod, obj, callContext);
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 12:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 13:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 16:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 17:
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
                case 24:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 163:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 215:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 270:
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
        public int match4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 18:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.value3 = obj3;
                    callContext.value4 = obj4;
                    callContext.proc = moduleMethod;
                    callContext.pc = 4;
                    return 0;
                case 23:
                    if (!(obj instanceof Screen2)) {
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
                case 11:
                    this.$main.androidLogForm(obj);
                    return Values.empty;
                case 13:
                    try {
                        return this.$main.lookupInFormEnvironment((Symbol) obj);
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "lookup-in-form-environment", 1, obj);
                    }
                case 15:
                    try {
                        return this.$main.isBoundInFormEnvironment((Symbol) obj) ? Boolean.TRUE : Boolean.FALSE;
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "is-bound-in-form-environment", 1, obj);
                    }
                case 20:
                    this.$main.addToFormDoAfterCreation(obj);
                    return Values.empty;
                case 21:
                    this.$main.sendError(obj);
                    return Values.empty;
                case 22:
                    this.$main.processException(obj);
                    return Values.empty;
                case android.support.v7.appcompat.R.styleable.Theme_textColorSearchUrl /* 65 */:
                    return this.$main.Screen2$MenuItemSelected(obj);
                case android.support.v7.appcompat.R.styleable.Theme_buttonBarNeutralButtonStyle /* 95 */:
                    return this.$main.ckbShowUI$Changed(obj);
                case 106:
                    return this.$main.SliderVolumeRing$PositionChanged(obj);
                case 117:
                    return this.$main.SliderVolumeMedia$PositionChanged(obj);
                case 128:
                    return this.$main.SliderVolumeAlarm$PositionChanged(obj);
                case 263:
                    return Screen2.lambda219(obj);
                case 264:
                    return this.$main.File1$GotText(obj);
                case 265:
                    return this.$main.File2$GotText(obj);
                case 273:
                    return this.$main.NotifierQuit$AfterChoosing(obj);
                case 274:
                    return this.$main.NotifierApplyRingtone$AfterChoosing(obj);
                case 277:
                    return this.$main.NotifierAbout$AfterChoosing(obj);
                case 281:
                    return this.$main.LanguageNotifier$AfterChoosing(obj);
                default:
                    return super.apply1(moduleMethod, obj);
            }
        }

        @Override // gnu.expr.ModuleBody
        public Object apply4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4) {
            switch (moduleMethod.selector) {
                case 18:
                    this.$main.addToComponents(obj, obj2, obj3, obj4);
                    return Values.empty;
                case 23:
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
                case 12:
                    try {
                        this.$main.addToFormEnvironment((Symbol) obj, obj2);
                        return Values.empty;
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "add-to-form-environment", 1, obj);
                    }
                case 13:
                    try {
                        return this.$main.lookupInFormEnvironment((Symbol) obj, obj2);
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "lookup-in-form-environment", 1, obj);
                    }
                case 16:
                    try {
                        this.$main.addToGlobalVarEnvironment((Symbol) obj, obj2);
                        return Values.empty;
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "add-to-global-var-environment", 1, obj);
                    }
                case 17:
                    this.$main.addToEvents(obj, obj2);
                    return Values.empty;
                case 19:
                    this.$main.addToGlobalVars(obj, obj2);
                    return Values.empty;
                case 24:
                    return this.$main.lookupHandler(obj, obj2);
                case 163:
                    return this.$main.Spinner1$AfterSelecting(obj, obj2);
                case 215:
                    return this.$main.TypeSpinner$AfterSelecting(obj, obj2);
                case 270:
                    return this.$main.TaifunFile1$Copied(obj, obj2);
                default:
                    return super.apply2(moduleMethod, obj, obj2);
            }
        }
    }

    static Object lambda24() {
        if (runtime.callYailPrimitive(Scheme.numGrt, LList.list2(runtime.get$Mnproperty.apply2(Lit0, Lit66), runtime.get$Mnproperty.apply2(Lit0, Lit67)), Lit68, ">") != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit69, Lit70, "Duke-Nukem-3D-Fond-d-ecranP2.jpg", Lit33);
            return runtime.setAndCoerceProperty$Ex(Lit71, Lit72, Lit73, Lit74);
        }
        runtime.setAndCoerceProperty$Ex(Lit69, Lit70, "Duke-Nukem-3D-Fond-d-ecran_1920x1080.jpg", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit71, Lit72, Lit75, Lit74);
    }

    static Procedure lambda25() {
        return lambda$Fn25;
    }

    static Object lambda26() {
        if (runtime.callYailPrimitive(Scheme.numGrt, LList.list2(runtime.get$Mnproperty.apply2(Lit0, Lit66), runtime.get$Mnproperty.apply2(Lit0, Lit67)), Lit76, ">") != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit69, Lit70, "Duke-Nukem-3D-Fond-d-ecranP2.jpg", Lit33);
            return runtime.setAndCoerceProperty$Ex(Lit71, Lit72, Lit73, Lit74);
        }
        runtime.setAndCoerceProperty$Ex(Lit69, Lit70, "Duke-Nukem-3D-Fond-d-ecran_1920x1080.jpg", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit71, Lit72, Lit75, Lit74);
    }

    static Object lambda27() {
        runtime.setAndCoerceProperty$Ex(Lit78, Lit79, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit80, Lit79, Boolean.FALSE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit81, Lit79, Boolean.TRUE, Lit60);
    }

    static Procedure lambda28() {
        return lambda$Fn28;
    }

    static Object lambda29() {
        runtime.setAndCoerceProperty$Ex(Lit78, Lit79, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit80, Lit79, Boolean.FALSE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit81, Lit79, Boolean.TRUE, Lit60);
    }

    static String lambda30() {
        return "";
    }

    static String lambda31() {
        return "";
    }

    static Object lambda33() {
        return runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
    }

    static String lambda34() {
        return "";
    }

    static IntNum lambda35() {
        return Lit87;
    }

    static IntNum lambda36() {
        return Lit87;
    }

    static Object lambda37() {
        return runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
    }

    static String lambda38() {
        return "Francais";
    }

    static String lambda39() {
        return "";
    }

    static Object lambda40() {
        runtime.setAndCoerceProperty$Ex(Lit0, Lit91, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit93, "DNK_V2", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit94, "sensor", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit95, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit96, "Responsive", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit97, "Sound", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit0, Lit98, Boolean.FALSE, Lit60);
    }

    /* JADX INFO: compiled from: Screen2.yail */
    public class frame0 extends ModuleBody {
        Object $menuItem;
        final ModuleMethod lambda$Fn40 = new ModuleMethod(this, 1, null, 0);
        final ModuleMethod lambda$Fn41 = new ModuleMethod(this, 2, null, 0);
        final ModuleMethod lambda$Fn42 = new ModuleMethod(this, 3, null, 0);
        final ModuleMethod lambda$Fn43 = new ModuleMethod(this, 4, null, 0);
        final ModuleMethod lambda$Fn44 = new ModuleMethod(this, 5, null, 0);
        final ModuleMethod lambda$Fn45 = new ModuleMethod(this, 6, null, 0);
        final ModuleMethod lambda$Fn46 = new ModuleMethod(this, 7, null, 0);
        final ModuleMethod lambda$Fn47 = new ModuleMethod(this, 8, null, 0);
        final ModuleMethod lambda$Fn48 = new ModuleMethod(this, 9, null, 0);
        final ModuleMethod lambda$Fn49 = new ModuleMethod(this, 10, null, 0);

        @Override // gnu.expr.ModuleBody
        public Object apply0(ModuleMethod moduleMethod) {
            switch (moduleMethod.selector) {
                case 1:
                    return lambda41();
                case 2:
                    return lambda42();
                case 3:
                    return lambda43();
                case 4:
                    return lambda44();
                case 5:
                    return lambda45();
                case 6:
                    return lambda46();
                case 7:
                    return lambda47();
                case 8:
                    return lambda48();
                case 9:
                    return lambda49();
                case 10:
                    return lambda50();
                default:
                    return super.apply0(moduleMethod);
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 1:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 2:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 3:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 4:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 5:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 6:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 7:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 8:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 9:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 10:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                default:
                    return super.match0(moduleMethod, callContext);
            }
        }

        Object lambda41() {
            return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(this.$menuItem instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Screen2.Lit99), " is not bound in the current context"), "Unbound Variable") : this.$menuItem, "Sound Settings"), Screen2.Lit100, "=");
        }

        Object lambda42() {
            return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(this.$menuItem instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Screen2.Lit99), " is not bound in the current context"), "Unbound Variable") : this.$menuItem, "Controle des volumes"), Screen2.Lit101, "=");
        }

        Object lambda43() {
            return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(this.$menuItem instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Screen2.Lit99), " is not bound in the current context"), "Unbound Variable") : this.$menuItem, "System Sound Settings"), Screen2.Lit116, "=");
        }

        Object lambda44() {
            return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(this.$menuItem instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Screen2.Lit99), " is not bound in the current context"), "Unbound Variable") : this.$menuItem, "Sons et Notification"), Screen2.Lit117, "=");
        }

        Object lambda45() {
            return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(this.$menuItem instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Screen2.Lit99), " is not bound in the current context"), "Unbound Variable") : this.$menuItem, "Language"), Screen2.Lit120, "=");
        }

        Object lambda46() {
            return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(this.$menuItem instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Screen2.Lit99), " is not bound in the current context"), "Unbound Variable") : this.$menuItem, "Langue"), Screen2.Lit121, "=");
        }

        Object lambda47() {
            return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(this.$menuItem instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Screen2.Lit99), " is not bound in the current context"), "Unbound Variable") : this.$menuItem, "About"), Screen2.Lit131, "=");
        }

        Object lambda48() {
            return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(this.$menuItem instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Screen2.Lit99), " is not bound in the current context"), "Unbound Variable") : this.$menuItem, "À Propos"), Screen2.Lit132, "=");
        }

        Object lambda49() {
            return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(this.$menuItem instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Screen2.Lit99), " is not bound in the current context"), "Unbound Variable") : this.$menuItem, "Exit App"), Screen2.Lit138, "=");
        }

        Object lambda50() {
            return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(this.$menuItem instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Screen2.Lit99), " is not bound in the current context"), "Unbound Variable") : this.$menuItem, "Sortir"), Screen2.Lit139, "=");
        }
    }

    public Object Screen2$MenuItemSelected(Object $menuItem) {
        frame0 frame0Var = new frame0();
        frame0Var.$menuItem = runtime.sanitizeComponentData($menuItem);
        runtime.setThisForm();
        if (runtime.processOrDelayed$V(new Object[]{frame0Var.lambda$Fn40, frame0Var.lambda$Fn41}) != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit102, Lit79, Boolean.TRUE, Lit60);
            runtime.setAndCoerceProperty$Ex(Lit80, Lit79, Boolean.FALSE, Lit60);
            runtime.setAndCoerceProperty$Ex(Lit103, Lit79, Boolean.TRUE, Lit60);
            runtime.setAndCoerceProperty$Ex(Lit104, Lit32, runtime.callComponentMethod(Lit105, Lit106, LList.list1(runtime.get$Mnproperty.apply2(Lit107, Lit108)), Lit109), Lit33);
            runtime.setAndCoerceProperty$Ex(Lit110, Lit32, runtime.callComponentMethod(Lit105, Lit106, LList.list1("RINGTONE"), Lit111), Lit33);
            runtime.setAndCoerceProperty$Ex(Lit112, Lit32, runtime.callComponentMethod(Lit105, Lit106, LList.list1("NOTIFICATION"), Lit113), Lit33);
            return runtime.setAndCoerceProperty$Ex(Lit114, Lit32, runtime.callComponentMethod(Lit105, Lit106, LList.list1("ALARM"), Lit115), Lit33);
        }
        if (runtime.processOrDelayed$V(new Object[]{frame0Var.lambda$Fn42, frame0Var.lambda$Fn43}) != Boolean.FALSE) {
            return runtime.callComponentMethod(Lit118, Lit119, LList.Empty, LList.Empty);
        }
        if (runtime.processOrDelayed$V(new Object[]{frame0Var.lambda$Fn44, frame0Var.lambda$Fn45}) != Boolean.FALSE) {
            if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "English"), Lit122, "=") != Boolean.FALSE) {
                SimpleSymbol simpleSymbol = Lit123;
                SimpleSymbol simpleSymbol2 = Lit124;
                Pair pairList1 = LList.list1(runtime.callYailPrimitive(strings.string$Mnappend, LList.list3("Currently : <b>", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "</b><br>Choose a language."), Lit125, "join"));
                LList.chain1(LList.chain4(pairList1, "Language", "Francais", "English", Boolean.TRUE), Lit126);
                return runtime.callComponentMethod(simpleSymbol, simpleSymbol2, pairList1, Lit127);
            }
            if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "Francais"), Lit128, "=") == Boolean.FALSE) {
                return Values.empty;
            }
            SimpleSymbol simpleSymbol3 = Lit123;
            SimpleSymbol simpleSymbol4 = Lit124;
            Pair pairList12 = LList.list1(runtime.callYailPrimitive(strings.string$Mnappend, LList.list3("Présentement : <b>", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "</b><br>Chosissez une langue."), Lit129, "join"));
            LList.chain1(LList.chain4(pairList12, "Language", "Francais", "English", Boolean.TRUE), Lit126);
            return runtime.callComponentMethod(simpleSymbol3, simpleSymbol4, pairList12, Lit130);
        }
        if (runtime.processOrDelayed$V(new Object[]{frame0Var.lambda$Fn46, frame0Var.lambda$Fn47}) == Boolean.FALSE) {
            return runtime.processOrDelayed$V(new Object[]{frame0Var.lambda$Fn48, frame0Var.lambda$Fn49}) != Boolean.FALSE ? runtime.callYailPrimitive(runtime.close$Mnapplication, LList.Empty, LList.Empty, "close application") : Values.empty;
        }
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "English"), Lit133, "=") != Boolean.FALSE) {
            SimpleSymbol simpleSymbol5 = Lit134;
            SimpleSymbol simpleSymbol6 = Lit124;
            Pair pairList13 = LList.list1("Created by Dr. Reaper <br> http:// tr3iz3(.)com");
            LList.chain1(LList.chain4(pairList13, "About", "Donate :-)", "OK", Boolean.TRUE), Lit126);
            return runtime.callComponentMethod(simpleSymbol5, simpleSymbol6, pairList13, Lit135);
        }
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "Francais"), Lit136, "=") == Boolean.FALSE) {
            return Values.empty;
        }
        SimpleSymbol simpleSymbol7 = Lit134;
        SimpleSymbol simpleSymbol8 = Lit124;
        Pair pairList14 = LList.list1("Créé par Dr. Reaper <br> http:// tr3iz3(.)com");
        LList.chain1(LList.chain4(pairList14, "About", "Donner :-)", "OK", Boolean.TRUE), Lit126);
        return runtime.callComponentMethod(simpleSymbol7, simpleSymbol8, pairList14, Lit137);
    }

    public Object Screen2$InitializeMenu() {
        runtime.setThisForm();
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "English"), Lit142, "=") != Boolean.FALSE) {
            return Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit3, runtime.$Stthe$Mnnull$Mnvalue$St));
        }
        return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "Francais"), Lit143, "=") != Boolean.FALSE ? Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit17, runtime.$Stthe$Mnnull$Mnvalue$St)) : Values.empty;
    }

    public Object Screen2$BackPressed() throws Throwable {
        runtime.setThisForm();
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit80, Lit79), Boolean.TRUE), Lit146, "=") != Boolean.FALSE) {
            SimpleSymbol simpleSymbol = Lit147;
            SimpleSymbol simpleSymbol2 = Lit124;
            Pair pairList1 = LList.list1("Are you sure you want to quit?");
            LList.chain1(LList.chain4(pairList1, "Quit", "Yes", "No", Boolean.TRUE), Lit126);
            runtime.callComponentMethod(simpleSymbol, simpleSymbol2, pairList1, Lit148);
        }
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit78, Lit79), Boolean.TRUE), Lit149, "=") != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit78, Lit79, Boolean.FALSE, Lit60);
            runtime.setAndCoerceProperty$Ex(Lit80, Lit79, Boolean.TRUE, Lit60);
            runtime.setAndCoerceProperty$Ex(Lit81, Lit79, Boolean.FALSE, Lit60);
        }
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit103, Lit79), Boolean.TRUE), Lit150, "=") == Boolean.FALSE) {
            return Values.empty;
        }
        runtime.setAndCoerceProperty$Ex(Lit103, Lit79, Boolean.FALSE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit80, Lit79, Boolean.TRUE, Lit60);
    }

    public Object Screen2$Initialize() throws Throwable {
        runtime.setThisForm();
        runtime.addGlobalVarToCurrentFormEnvironment(Lit29, runtime.callComponentMethod(Lit153, Lit154, LList.list2("Lang", "English"), Lit155));
        Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit28, runtime.$Stthe$Mnnull$Mnvalue$St));
        runtime.callComponentMethod(Lit0, Lit156, LList.list1(Boolean.FALSE), Lit157);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit95, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit158, Lit159, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit105, Lit160, runtime.get$Mnproperty.apply2(Lit37, Lit161), Lit60);
        runtime.setAndCoerceProperty$Ex(Lit162, Lit163, runtime.get$Mnproperty.apply2(Lit105, Lit164), Lit74);
        runtime.setAndCoerceProperty$Ex(Lit165, Lit32, runtime.get$Mnproperty.apply2(Lit162, Lit163), Lit33);
        runtime.setAndCoerceProperty$Ex(Lit166, Lit163, runtime.get$Mnproperty.apply2(Lit105, Lit167), Lit74);
        runtime.setAndCoerceProperty$Ex(Lit168, Lit32, runtime.get$Mnproperty.apply2(Lit166, Lit163), Lit33);
        runtime.setAndCoerceProperty$Ex(Lit169, Lit163, runtime.get$Mnproperty.apply2(Lit105, Lit170), Lit74);
        runtime.setAndCoerceProperty$Ex(Lit171, Lit32, runtime.get$Mnproperty.apply2(Lit169, Lit163), Lit33);
        if (runtime.callYailPrimitive(Scheme.numLss, LList.list2(runtime.get$Mnproperty.apply2(Lit0, Lit66), runtime.get$Mnproperty.apply2(Lit0, Lit67)), Lit172, "<") != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit71, Lit72, Lit73, Lit74);
            runtime.setAndCoerceProperty$Ex(Lit69, Lit70, "Duke-Nukem-3D-Fond-d-ecranP2.jpg", Lit33);
        } else {
            runtime.setAndCoerceProperty$Ex(Lit71, Lit72, Lit75, Lit74);
            runtime.setAndCoerceProperty$Ex(Lit69, Lit70, "Duke-Nukem-3D-Fond-d-ecran_1920x1080.jpg", Lit33);
        }
        return Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit55, runtime.$Stthe$Mnnull$Mnvalue$St));
    }

    public Object Screen2$ScreenOrientationChanged() {
        runtime.setThisForm();
        return Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit65, runtime.$Stthe$Mnnull$Mnvalue$St));
    }

    static Object lambda51() {
        runtime.setAndCoerceProperty$Ex(Lit69, Lit67, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit69, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit69, Lit70, "Duke-Nukem-3D-Fond-d-ecranP2.jpg", Lit33);
    }

    static Object lambda52() {
        runtime.setAndCoerceProperty$Ex(Lit69, Lit67, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit69, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit69, Lit70, "Duke-Nukem-3D-Fond-d-ecranP2.jpg", Lit33);
    }

    static Object lambda53() {
        runtime.setAndCoerceProperty$Ex(Lit103, Lit181, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit103, Lit91, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit103, Lit67, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit103, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit103, Lit79, Boolean.FALSE, Lit60);
    }

    static Object lambda54() {
        runtime.setAndCoerceProperty$Ex(Lit103, Lit181, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit103, Lit91, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit103, Lit67, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit103, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit103, Lit79, Boolean.FALSE, Lit60);
    }

    static Object lambda55() {
        runtime.setAndCoerceProperty$Ex(Lit102, Lit181, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit102, Lit91, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit102, Lit185, Lit186, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit102, Lit66, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit102, Lit187, Boolean.TRUE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit102, Lit79, Boolean.FALSE, Lit60);
    }

    static Object lambda56() {
        runtime.setAndCoerceProperty$Ex(Lit102, Lit181, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit102, Lit91, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit102, Lit185, Lit186, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit102, Lit66, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit102, Lit187, Boolean.TRUE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit102, Lit79, Boolean.FALSE, Lit60);
    }

    static Object lambda57() {
        runtime.setAndCoerceProperty$Ex(Lit190, Lit181, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit91, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit185, Lit191, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit190, Lit66, Lit178, Lit74);
    }

    static Object lambda58() {
        runtime.setAndCoerceProperty$Ex(Lit190, Lit181, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit91, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit185, Lit191, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit190, Lit66, Lit178, Lit74);
    }

    static Object lambda59() {
        runtime.setAndCoerceProperty$Ex(Lit194, Lit91, Lit182, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit194, Lit66, Lit178, Lit74);
    }

    static Object lambda60() {
        runtime.setAndCoerceProperty$Ex(Lit194, Lit91, Lit182, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit194, Lit66, Lit178, Lit74);
    }

    static Object lambda61() {
        runtime.setAndCoerceProperty$Ex(Lit35, Lit32, "Sound Controls |", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit35, Lit197, Lit198, Lit74);
    }

    static Object lambda62() {
        runtime.setAndCoerceProperty$Ex(Lit35, Lit32, "Sound Controls |", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit35, Lit197, Lit198, Lit74);
    }

    public Object LabelSoundControls$Click() {
        runtime.setThisForm();
        runtime.setAndCoerceProperty$Ex(Lit200, Lit79, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit201, Lit79, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit35, Lit197, Lit202, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit36, Lit197, Lit203, Lit74);
    }

    static Object lambda63() {
        return runtime.setAndCoerceProperty$Ex(Lit36, Lit32, "Ringtone Settings", Lit33);
    }

    static Object lambda64() {
        return runtime.setAndCoerceProperty$Ex(Lit36, Lit32, "Ringtone Settings", Lit33);
    }

    public Object LabelRingtoneSettings$Click() {
        runtime.setThisForm();
        runtime.setAndCoerceProperty$Ex(Lit200, Lit79, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit201, Lit79, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit35, Lit197, Lit208, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit36, Lit197, Lit209, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit104, Lit32, runtime.callComponentMethod(Lit105, Lit106, LList.list1(runtime.get$Mnproperty.apply2(Lit107, Lit108)), Lit210), Lit33);
        runtime.setAndCoerceProperty$Ex(Lit110, Lit32, runtime.callComponentMethod(Lit105, Lit106, LList.list1("RINGTONE"), Lit211), Lit33);
        runtime.setAndCoerceProperty$Ex(Lit112, Lit32, runtime.callComponentMethod(Lit105, Lit106, LList.list1("NOTIFICATION"), Lit212), Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit114, Lit32, runtime.callComponentMethod(Lit105, Lit106, LList.list1("ALARM"), Lit213), Lit33);
    }

    static Object lambda65() {
        runtime.setAndCoerceProperty$Ex(Lit216, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit216, Lit218, Lit219, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit216, Lit220, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit216, Lit67, Lit221, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit216, Lit66, Lit221, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit216, Lit32, "X", Lit33);
    }

    static Object lambda66() {
        runtime.setAndCoerceProperty$Ex(Lit216, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit216, Lit218, Lit219, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit216, Lit220, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit216, Lit67, Lit221, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit216, Lit66, Lit221, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit216, Lit32, "X", Lit33);
    }

    public Object btnSoundClose$Click() {
        runtime.setThisForm();
        runtime.setAndCoerceProperty$Ex(Lit103, Lit79, Boolean.FALSE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit80, Lit79, Boolean.TRUE, Lit60);
    }

    static Object lambda67() {
        runtime.setAndCoerceProperty$Ex(Lit200, Lit181, Lit92, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit200, Lit66, Lit178, Lit74);
    }

    static Object lambda68() {
        runtime.setAndCoerceProperty$Ex(Lit200, Lit181, Lit92, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit200, Lit66, Lit178, Lit74);
    }

    static Object lambda69() {
        runtime.setAndCoerceProperty$Ex(Lit227, Lit91, Lit182, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit227, Lit66, Lit178, Lit74);
    }

    static Object lambda70() {
        runtime.setAndCoerceProperty$Ex(Lit227, Lit91, Lit182, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit227, Lit66, Lit178, Lit74);
    }

    static Object lambda71() {
        runtime.setAndCoerceProperty$Ex(Lit37, Lit161, Boolean.TRUE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit37, Lit32, "Show Volume System UI", Lit33);
    }

    static Object lambda72() {
        runtime.setAndCoerceProperty$Ex(Lit37, Lit161, Boolean.TRUE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit37, Lit32, "Show Volume System UI", Lit33);
    }

    public Object ckbShowUI$Changed(Object $isChecked) {
        runtime.sanitizeComponentData($isChecked);
        runtime.setThisForm();
        return runtime.setAndCoerceProperty$Ex(Lit105, Lit160, runtime.get$Mnproperty.apply2(Lit37, Lit161), Lit60);
    }

    static Object lambda73() {
        runtime.setAndCoerceProperty$Ex(Lit234, Lit181, Lit92, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit234, Lit66, Lit235, Lit74);
    }

    static Object lambda74() {
        runtime.setAndCoerceProperty$Ex(Lit234, Lit181, Lit92, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit234, Lit66, Lit235, Lit74);
    }

    static Object lambda75() {
        return runtime.setAndCoerceProperty$Ex(Lit38, Lit32, "Ring Volume", Lit33);
    }

    static Object lambda76() {
        return runtime.setAndCoerceProperty$Ex(Lit38, Lit32, "Ring Volume", Lit33);
    }

    static Object lambda77() {
        return runtime.setAndCoerceProperty$Ex(Lit168, Lit32, "0", Lit33);
    }

    static Object lambda78() {
        return runtime.setAndCoerceProperty$Ex(Lit168, Lit32, "0", Lit33);
    }

    static Object lambda79() {
        return runtime.setAndCoerceProperty$Ex(Lit242, Lit66, Lit243, Lit74);
    }

    static Object lambda80() {
        return runtime.setAndCoerceProperty$Ex(Lit242, Lit66, Lit243, Lit74);
    }

    static Object lambda81() {
        runtime.setAndCoerceProperty$Ex(Lit166, Lit66, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit166, Lit246, Lit247, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit166, Lit248, Lit87, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit166, Lit163, Lit87, Lit74);
    }

    static Object lambda82() {
        runtime.setAndCoerceProperty$Ex(Lit166, Lit66, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit166, Lit246, Lit247, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit166, Lit248, Lit87, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit166, Lit163, Lit87, Lit74);
    }

    public Object SliderVolumeRing$PositionChanged(Object $thumbPosition) throws Throwable {
        Object $thumbPosition2 = runtime.sanitizeComponentData($thumbPosition);
        runtime.setThisForm();
        runtime.setAndCoerceProperty$Ex(Lit105, Lit167, runtime.callYailPrimitive(runtime.yail$Mnfloor, LList.list1($thumbPosition2 instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit250), " is not bound in the current context"), "Unbound Variable") : $thumbPosition2), Lit251, "floor"), Lit74);
        runtime.setAndCoerceProperty$Ex(Lit168, Lit32, runtime.get$Mnproperty.apply2(Lit105, Lit167), Lit33);
        Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit55, runtime.$Stthe$Mnnull$Mnvalue$St));
        SimpleSymbol simpleSymbol = Lit56;
        SimpleSymbol simpleSymbol2 = Lit252;
        ModuleMethod moduleMethod = runtime.yail$Mnfloor;
        if ($thumbPosition2 instanceof Package) {
            $thumbPosition2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit250), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, runtime.callYailPrimitive(moduleMethod, LList.list1($thumbPosition2), Lit253, "floor"), Lit74);
    }

    static Object lambda83() {
        runtime.setAndCoerceProperty$Ex(Lit257, Lit181, Lit92, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit257, Lit66, Lit258, Lit74);
    }

    static Object lambda84() {
        runtime.setAndCoerceProperty$Ex(Lit257, Lit181, Lit92, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit257, Lit66, Lit258, Lit74);
    }

    static Object lambda85() {
        return runtime.setAndCoerceProperty$Ex(Lit39, Lit32, "Media Volume", Lit33);
    }

    static Object lambda86() {
        return runtime.setAndCoerceProperty$Ex(Lit39, Lit32, "Media Volume", Lit33);
    }

    static Object lambda87() {
        return runtime.setAndCoerceProperty$Ex(Lit165, Lit32, "0", Lit33);
    }

    static Object lambda88() {
        return runtime.setAndCoerceProperty$Ex(Lit165, Lit32, "0", Lit33);
    }

    static Object lambda89() {
        return runtime.setAndCoerceProperty$Ex(Lit265, Lit66, Lit266, Lit74);
    }

    static Object lambda90() {
        return runtime.setAndCoerceProperty$Ex(Lit265, Lit66, Lit266, Lit74);
    }

    static Object lambda91() {
        runtime.setAndCoerceProperty$Ex(Lit162, Lit66, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit162, Lit246, Lit247, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit162, Lit248, Lit87, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit162, Lit163, Lit87, Lit74);
    }

    static Object lambda92() {
        runtime.setAndCoerceProperty$Ex(Lit162, Lit66, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit162, Lit246, Lit247, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit162, Lit248, Lit87, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit162, Lit163, Lit87, Lit74);
    }

    public Object SliderVolumeMedia$PositionChanged(Object $thumbPosition) throws Throwable {
        Object $thumbPosition2 = runtime.sanitizeComponentData($thumbPosition);
        runtime.setThisForm();
        runtime.setAndCoerceProperty$Ex(Lit105, Lit164, runtime.callYailPrimitive(runtime.yail$Mnfloor, LList.list1($thumbPosition2 instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit250), " is not bound in the current context"), "Unbound Variable") : $thumbPosition2), Lit270, "floor"), Lit74);
        runtime.setAndCoerceProperty$Ex(Lit165, Lit32, runtime.get$Mnproperty.apply2(Lit105, Lit164), Lit33);
        Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit55, runtime.$Stthe$Mnnull$Mnvalue$St));
        SimpleSymbol simpleSymbol = Lit56;
        SimpleSymbol simpleSymbol2 = Lit252;
        ModuleMethod moduleMethod = runtime.yail$Mnfloor;
        if ($thumbPosition2 instanceof Package) {
            $thumbPosition2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit250), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, runtime.callYailPrimitive(moduleMethod, LList.list1($thumbPosition2), Lit271, "floor"), Lit74);
    }

    static Object lambda93() {
        runtime.setAndCoerceProperty$Ex(Lit274, Lit181, Lit92, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit274, Lit66, Lit275, Lit74);
    }

    static Object lambda94() {
        runtime.setAndCoerceProperty$Ex(Lit274, Lit181, Lit92, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit274, Lit66, Lit275, Lit74);
    }

    static Object lambda95() {
        return runtime.setAndCoerceProperty$Ex(Lit40, Lit32, "Alarm Volume", Lit33);
    }

    static Object lambda96() {
        return runtime.setAndCoerceProperty$Ex(Lit40, Lit32, "Alarm Volume", Lit33);
    }

    static Object lambda97() {
        return runtime.setAndCoerceProperty$Ex(Lit171, Lit32, "0", Lit33);
    }

    static Object lambda98() {
        return runtime.setAndCoerceProperty$Ex(Lit171, Lit32, "0", Lit33);
    }

    static Object lambda100() {
        return runtime.setAndCoerceProperty$Ex(Lit282, Lit66, Lit283, Lit74);
    }

    static Object lambda99() {
        return runtime.setAndCoerceProperty$Ex(Lit282, Lit66, Lit283, Lit74);
    }

    static Object lambda101() {
        runtime.setAndCoerceProperty$Ex(Lit169, Lit66, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit169, Lit246, Lit247, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit169, Lit248, Lit87, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit169, Lit163, Lit87, Lit74);
    }

    static Object lambda102() {
        runtime.setAndCoerceProperty$Ex(Lit169, Lit66, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit169, Lit246, Lit247, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit169, Lit248, Lit87, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit169, Lit163, Lit87, Lit74);
    }

    public Object SliderVolumeAlarm$PositionChanged(Object $thumbPosition) throws Throwable {
        Object $thumbPosition2 = runtime.sanitizeComponentData($thumbPosition);
        runtime.setThisForm();
        runtime.setAndCoerceProperty$Ex(Lit105, Lit170, runtime.callYailPrimitive(runtime.yail$Mnfloor, LList.list1($thumbPosition2 instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit250), " is not bound in the current context"), "Unbound Variable") : $thumbPosition2), Lit287, "floor"), Lit74);
        runtime.setAndCoerceProperty$Ex(Lit171, Lit32, runtime.get$Mnproperty.apply2(Lit105, Lit170), Lit33);
        Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit55, runtime.$Stthe$Mnnull$Mnvalue$St));
        SimpleSymbol simpleSymbol = Lit56;
        SimpleSymbol simpleSymbol2 = Lit252;
        ModuleMethod moduleMethod = runtime.yail$Mnfloor;
        if ($thumbPosition2 instanceof Package) {
            $thumbPosition2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit250), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, runtime.callYailPrimitive(moduleMethod, LList.list1($thumbPosition2), Lit288, "floor"), Lit74);
    }

    static Object lambda103() {
        runtime.setAndCoerceProperty$Ex(Lit201, Lit185, Lit291, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit201, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit201, Lit79, Boolean.FALSE, Lit60);
    }

    static Object lambda104() {
        runtime.setAndCoerceProperty$Ex(Lit201, Lit185, Lit291, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit201, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit201, Lit79, Boolean.FALSE, Lit60);
    }

    static Object lambda105() {
        return runtime.setAndCoerceProperty$Ex(Lit294, Lit66, Lit178, Lit74);
    }

    static Object lambda106() {
        return runtime.setAndCoerceProperty$Ex(Lit294, Lit66, Lit178, Lit74);
    }

    static Object lambda107() {
        runtime.setAndCoerceProperty$Ex(Lit41, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit41, Lit218, Lit297, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit41, Lit298, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit41, Lit67, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit41, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit41, Lit32, "Current Setting :", Lit33);
    }

    static Object lambda108() {
        runtime.setAndCoerceProperty$Ex(Lit41, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit41, Lit218, Lit297, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit41, Lit298, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit41, Lit67, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit41, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit41, Lit32, "Current Setting :", Lit33);
    }

    static Object lambda109() {
        return runtime.setAndCoerceProperty$Ex(Lit301, Lit66, Lit178, Lit74);
    }

    static Object lambda110() {
        return runtime.setAndCoerceProperty$Ex(Lit301, Lit66, Lit178, Lit74);
    }

    static Object lambda111() {
        return runtime.setAndCoerceProperty$Ex(Lit42, Lit32, "Ringtone :", Lit33);
    }

    static Object lambda112() {
        return runtime.setAndCoerceProperty$Ex(Lit42, Lit32, "Ringtone :", Lit33);
    }

    static Object lambda113() {
        runtime.setAndCoerceProperty$Ex(Lit110, Lit66, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit110, Lit306, Boolean.TRUE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit110, Lit32, "None", Lit33);
    }

    static Object lambda114() {
        runtime.setAndCoerceProperty$Ex(Lit110, Lit66, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit110, Lit306, Boolean.TRUE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit110, Lit32, "None", Lit33);
    }

    static Object lambda115() {
        return runtime.setAndCoerceProperty$Ex(Lit309, Lit66, Lit178, Lit74);
    }

    static Object lambda116() {
        return runtime.setAndCoerceProperty$Ex(Lit309, Lit66, Lit178, Lit74);
    }

    static Object lambda117() {
        return runtime.setAndCoerceProperty$Ex(Lit43, Lit32, "Notification :", Lit33);
    }

    static Object lambda118() {
        return runtime.setAndCoerceProperty$Ex(Lit43, Lit32, "Notification :", Lit33);
    }

    static Object lambda119() {
        runtime.setAndCoerceProperty$Ex(Lit112, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit112, Lit32, "None", Lit33);
    }

    static Object lambda120() {
        runtime.setAndCoerceProperty$Ex(Lit112, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit112, Lit32, "None", Lit33);
    }

    static Object lambda121() {
        return runtime.setAndCoerceProperty$Ex(Lit316, Lit66, Lit178, Lit74);
    }

    static Object lambda122() {
        return runtime.setAndCoerceProperty$Ex(Lit316, Lit66, Lit178, Lit74);
    }

    static Object lambda123() {
        return runtime.setAndCoerceProperty$Ex(Lit44, Lit32, "Alarm :", Lit33);
    }

    static Object lambda124() {
        return runtime.setAndCoerceProperty$Ex(Lit44, Lit32, "Alarm :", Lit33);
    }

    static Object lambda125() {
        runtime.setAndCoerceProperty$Ex(Lit114, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit114, Lit32, "None", Lit33);
    }

    static Object lambda126() {
        runtime.setAndCoerceProperty$Ex(Lit114, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit114, Lit32, "None", Lit33);
    }

    static Object lambda127() {
        runtime.setAndCoerceProperty$Ex(Lit326, Lit91, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit326, Lit185, Lit327, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit326, Lit66, Lit178, Lit74);
    }

    static Object lambda128() {
        runtime.setAndCoerceProperty$Ex(Lit326, Lit91, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit326, Lit185, Lit327, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit326, Lit66, Lit178, Lit74);
    }

    static Object lambda129() {
        runtime.setAndCoerceProperty$Ex(Lit104, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit104, Lit306, Boolean.TRUE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit104, Lit32, "Current Ringtone Title", Lit33);
    }

    static Object lambda130() {
        runtime.setAndCoerceProperty$Ex(Lit104, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit104, Lit306, Boolean.TRUE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit104, Lit32, "Current Ringtone Title", Lit33);
    }

    static Object lambda131() {
        runtime.setAndCoerceProperty$Ex(Lit332, Lit91, Lit182, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit332, Lit66, Lit178, Lit74);
    }

    static Object lambda132() {
        runtime.setAndCoerceProperty$Ex(Lit332, Lit91, Lit182, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit332, Lit66, Lit178, Lit74);
    }

    static Object lambda133() {
        return runtime.setAndCoerceProperty$Ex(Lit45, Lit32, "Listen :", Lit33);
    }

    static Object lambda134() {
        return runtime.setAndCoerceProperty$Ex(Lit45, Lit32, "Listen :", Lit33);
    }

    static Object lambda135() {
        runtime.setAndCoerceProperty$Ex(Lit107, Lit337, "RINGTONE,NOTIFICATION,ALARM", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit107, Lit66, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit107, Lit338, "Pick a type", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit107, Lit108, "RINGTONE", Lit33);
    }

    static Object lambda136() {
        runtime.setAndCoerceProperty$Ex(Lit107, Lit337, "RINGTONE,NOTIFICATION,ALARM", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit107, Lit66, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit107, Lit338, "Pick a type", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit107, Lit108, "RINGTONE", Lit33);
    }

    public Object Spinner1$AfterSelecting(Object $selection, Object $selectionIndex) {
        runtime.sanitizeComponentData($selection);
        runtime.sanitizeComponentData($selectionIndex);
        runtime.setThisForm();
        return runtime.setAndCoerceProperty$Ex(Lit104, Lit32, runtime.callComponentMethod(Lit105, Lit106, LList.list1(runtime.get$Mnproperty.apply2(Lit107, Lit108)), Lit340), Lit33);
    }

    static Object lambda137() {
        return runtime.setAndCoerceProperty$Ex(Lit344, Lit66, Lit345, Lit74);
    }

    static Object lambda138() {
        return runtime.setAndCoerceProperty$Ex(Lit344, Lit66, Lit345, Lit74);
    }

    static Object lambda139() {
        runtime.setAndCoerceProperty$Ex(Lit348, Lit185, Lit349, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit348, Lit218, Lit350, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit348, Lit351, "MaterialIcons-Regular.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit348, Lit352, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit348, Lit32, "&#xE037;", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit348, Lit197, Lit353, Lit74);
    }

    static Object lambda140() {
        runtime.setAndCoerceProperty$Ex(Lit348, Lit185, Lit349, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit348, Lit218, Lit350, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit348, Lit351, "MaterialIcons-Regular.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit348, Lit352, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit348, Lit32, "&#xE037;", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit348, Lit197, Lit353, Lit74);
    }

    public Object LabelPlay$Click() {
        runtime.setThisForm();
        return runtime.callComponentMethod(Lit105, Lit355, LList.list1(runtime.get$Mnproperty.apply2(Lit107, Lit108)), Lit356);
    }

    static Object lambda141() {
        return runtime.setAndCoerceProperty$Ex(Lit359, Lit66, Lit345, Lit74);
    }

    static Object lambda142() {
        return runtime.setAndCoerceProperty$Ex(Lit359, Lit66, Lit345, Lit74);
    }

    static Object lambda143() {
        runtime.setAndCoerceProperty$Ex(Lit362, Lit185, Lit363, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit362, Lit218, Lit350, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit362, Lit351, "MaterialIcons-Regular.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit362, Lit352, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit362, Lit32, "&#xE047;", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit362, Lit197, Lit364, Lit74);
    }

    static Object lambda144() {
        runtime.setAndCoerceProperty$Ex(Lit362, Lit185, Lit363, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit362, Lit218, Lit350, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit362, Lit351, "MaterialIcons-Regular.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit362, Lit352, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit362, Lit32, "&#xE047;", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit362, Lit197, Lit364, Lit74);
    }

    public Object LabelStop$Click() {
        runtime.setThisForm();
        return runtime.callComponentMethod(Lit105, Lit366, LList.Empty, LList.Empty);
    }

    static Object lambda145() {
        return runtime.setAndCoerceProperty$Ex(Lit369, Lit66, Lit345, Lit74);
    }

    static Object lambda146() {
        return runtime.setAndCoerceProperty$Ex(Lit369, Lit66, Lit345, Lit74);
    }

    static Object lambda147() {
        return runtime.setAndCoerceProperty$Ex(Lit372, Lit66, Lit178, Lit74);
    }

    static Object lambda148() {
        return runtime.setAndCoerceProperty$Ex(Lit372, Lit66, Lit178, Lit74);
    }

    static Object lambda149() {
        runtime.setAndCoerceProperty$Ex(Lit375, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit375, Lit79, Boolean.FALSE, Lit60);
    }

    static Object lambda150() {
        runtime.setAndCoerceProperty$Ex(Lit375, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit375, Lit79, Boolean.FALSE, Lit60);
    }

    static Object lambda151() {
        return runtime.setAndCoerceProperty$Ex(Lit378, Lit32, "Restore", Lit33);
    }

    static Object lambda152() {
        return runtime.setAndCoerceProperty$Ex(Lit378, Lit32, "Restore", Lit33);
    }

    public Object btnRestore$Click() throws Throwable {
        runtime.setThisForm();
        runtime.callComponentMethod(Lit105, Lit380, LList.list2(runtime.callComponentMethod(Lit153, Lit154, LList.list2("RINGTONE", "None"), Lit381), runtime.get$Mnproperty.apply2(Lit107, Lit108)), Lit382);
        runtime.setAndCoerceProperty$Ex(Lit110, Lit32, runtime.callComponentMethod(Lit153, Lit154, LList.list2("RINGTONE", "None"), Lit383), Lit33);
        runtime.setAndCoerceProperty$Ex(Lit112, Lit32, runtime.callComponentMethod(Lit153, Lit154, LList.list2("NOTIFICATION", "None"), Lit384), Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit114, Lit32, runtime.callComponentMethod(Lit153, Lit154, LList.list2("ALARM", "None"), Lit385), Lit33);
    }

    static Object lambda153() {
        return runtime.setAndCoerceProperty$Ex(Lit388, Lit32, "Backup", Lit33);
    }

    static Object lambda154() {
        return runtime.setAndCoerceProperty$Ex(Lit388, Lit32, "Backup", Lit33);
    }

    public Object btnBackup$Click() throws Throwable {
        runtime.setThisForm();
        runtime.callComponentMethod(Lit153, Lit390, LList.list2(runtime.get$Mnproperty.apply2(Lit107, Lit108), runtime.callComponentMethod(Lit105, Lit106, LList.list1(runtime.get$Mnproperty.apply2(Lit107, Lit108)), Lit391)), Lit392);
        runtime.setAndCoerceProperty$Ex(Lit110, Lit32, runtime.callComponentMethod(Lit153, Lit154, LList.list2("RINGTONE", "None"), Lit393), Lit33);
        runtime.setAndCoerceProperty$Ex(Lit112, Lit32, runtime.callComponentMethod(Lit153, Lit154, LList.list2("NOTIFICATION", "None"), Lit394), Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit114, Lit32, runtime.callComponentMethod(Lit153, Lit154, LList.list2("ALARM", "None"), Lit395), Lit33);
    }

    static Object lambda155() {
        runtime.setAndCoerceProperty$Ex(Lit398, Lit351, "MaterialIcons-Regular.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit398, Lit66, Lit399, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit398, Lit32, "Play", Lit33);
    }

    static Object lambda156() {
        runtime.setAndCoerceProperty$Ex(Lit398, Lit351, "MaterialIcons-Regular.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit398, Lit66, Lit399, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit398, Lit32, "Play", Lit33);
    }

    public Object btnPlayPreview$Click() {
        runtime.setThisForm();
        return runtime.callComponentMethod(Lit105, Lit355, LList.list1(runtime.get$Mnproperty.apply2(Lit107, Lit108)), Lit401);
    }

    static Object lambda157() {
        runtime.setAndCoerceProperty$Ex(Lit404, Lit66, Lit405, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit404, Lit32, "Stop", Lit33);
    }

    static Object lambda158() {
        runtime.setAndCoerceProperty$Ex(Lit404, Lit66, Lit405, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit404, Lit32, "Stop", Lit33);
    }

    public Object btnStopPreview$Click() {
        runtime.setThisForm();
        return runtime.callComponentMethod(Lit105, Lit366, LList.Empty, LList.Empty);
    }

    static Object lambda159() {
        runtime.setAndCoerceProperty$Ex(Lit409, Lit185, Lit410, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit409, Lit67, Lit411, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit409, Lit66, Lit178, Lit74);
    }

    static Object lambda160() {
        runtime.setAndCoerceProperty$Ex(Lit409, Lit185, Lit410, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit409, Lit67, Lit411, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit409, Lit66, Lit178, Lit74);
    }

    static Object lambda161() {
        runtime.setAndCoerceProperty$Ex(Lit81, Lit67, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit81, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit81, Lit79, Boolean.FALSE, Lit60);
    }

    static Object lambda162() {
        runtime.setAndCoerceProperty$Ex(Lit81, Lit67, Lit178, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit81, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit81, Lit79, Boolean.FALSE, Lit60);
    }

    static Object lambda163() {
        runtime.setAndCoerceProperty$Ex(Lit416, Lit185, Lit417, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit416, Lit67, Lit418, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit416, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit416, Lit419, Lit420, Lit74);
    }

    static Object lambda164() {
        runtime.setAndCoerceProperty$Ex(Lit416, Lit185, Lit417, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit416, Lit67, Lit418, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit416, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit416, Lit419, Lit420, Lit74);
    }

    public Object ListViewCustom1$AfterPicking() throws Throwable {
        runtime.setThisForm();
        Object $name = runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit84, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.get$Mnproperty.apply2(Lit416, Lit422)), Lit423, "select list item");
        runtime.setAndCoerceProperty$Ex(Lit424, Lit57, runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2($name instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit425), " is not bound in the current context"), "Unbound Variable") : $name, Lit126), Lit426, "select list item"), Lit33);
        runtime.addGlobalVarToCurrentFormEnvironment(Lit82, runtime.get$Mnproperty.apply2(Lit416, Lit108));
        SimpleSymbol simpleSymbol = Lit90;
        ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnget$Mnitem;
        if ($name instanceof Package) {
            $name = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit425), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(moduleMethod, LList.list2($name, Lit126), Lit427, "select list item"));
        runtime.setAndCoerceProperty$Ex(Lit428, Lit32, runtime.lookupGlobalVarInCurrentFormEnvironment(Lit82, runtime.$Stthe$Mnnull$Mnvalue$St), Lit33);
        runtime.setAndCoerceProperty$Ex(Lit429, Lit32, "", Lit33);
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit430, Lit108), "None"), Lit431, "=") != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit158, Lit159, Boolean.FALSE, Lit60);
        } else {
            runtime.setAndCoerceProperty$Ex(Lit158, Lit159, Boolean.TRUE, Lit60);
        }
        return runtime.callComponentMethod(Lit424, Lit432, LList.Empty, LList.Empty);
    }

    static Object lambda165() {
        runtime.setAndCoerceProperty$Ex(Lit78, Lit91, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit78, Lit185, Lit436, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit78, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit78, Lit79, Boolean.FALSE, Lit60);
    }

    static Object lambda166() {
        runtime.setAndCoerceProperty$Ex(Lit78, Lit91, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit78, Lit185, Lit436, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit78, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit78, Lit79, Boolean.FALSE, Lit60);
    }

    static Object lambda167() {
        runtime.setAndCoerceProperty$Ex(Lit439, Lit185, Lit440, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit439, Lit66, Lit178, Lit74);
    }

    static Object lambda168() {
        runtime.setAndCoerceProperty$Ex(Lit439, Lit185, Lit440, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit439, Lit66, Lit178, Lit74);
    }

    static Object lambda169() {
        runtime.setAndCoerceProperty$Ex(Lit428, Lit32, "Text for Label1", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit428, Lit197, Lit443, Lit74);
    }

    static Object lambda170() {
        runtime.setAndCoerceProperty$Ex(Lit428, Lit32, "Text for Label1", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit428, Lit197, Lit443, Lit74);
    }

    static Object lambda171() {
        runtime.setAndCoerceProperty$Ex(Lit429, Lit32, "Text for Label2", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit429, Lit446, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit429, Lit197, Lit447, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit429, Lit79, Boolean.FALSE, Lit60);
    }

    static Object lambda172() {
        runtime.setAndCoerceProperty$Ex(Lit429, Lit32, "Text for Label2", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit429, Lit446, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit429, Lit197, Lit447, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit429, Lit79, Boolean.FALSE, Lit60);
    }

    static Object lambda173() {
        runtime.setAndCoerceProperty$Ex(Lit450, Lit181, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit450, Lit91, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit450, Lit185, Lit451, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit450, Lit66, Lit178, Lit74);
    }

    static Object lambda174() {
        runtime.setAndCoerceProperty$Ex(Lit450, Lit181, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit450, Lit91, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit450, Lit185, Lit451, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit450, Lit66, Lit178, Lit74);
    }

    static Object lambda175() {
        return runtime.setAndCoerceProperty$Ex(Lit31, Lit32, "Set as", Lit33);
    }

    static Object lambda176() {
        return runtime.setAndCoerceProperty$Ex(Lit31, Lit32, "Set as", Lit33);
    }

    static Object lambda177() {
        runtime.setAndCoerceProperty$Ex(Lit430, Lit185, Lit456, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit430, Lit337, "None,Ringtone,Alarm,Notification", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit430, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit430, Lit338, "Hello", Lit33);
    }

    static Object lambda178() {
        runtime.setAndCoerceProperty$Ex(Lit430, Lit185, Lit456, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit430, Lit337, "None,Ringtone,Alarm,Notification", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit430, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit430, Lit338, "Hello", Lit33);
    }

    public Object TypeSpinner$AfterSelecting(Object $selection, Object $selectionIndex) throws Throwable {
        Object $selection2 = runtime.sanitizeComponentData($selection);
        runtime.sanitizeComponentData($selectionIndex);
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit85;
        if ($selection2 instanceof Package) {
            $selection2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit458), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, $selection2);
        return runtime.processOrDelayed$V(new Object[]{lambda$Fn178, lambda$Fn179}) != Boolean.FALSE ? runtime.setAndCoerceProperty$Ex(Lit158, Lit159, Boolean.FALSE, Lit60) : runtime.setAndCoerceProperty$Ex(Lit158, Lit159, Boolean.TRUE, Lit60);
    }

    static Object lambda179() {
        return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit430, Lit108), "None"), Lit459, "=");
    }

    static Object lambda180() {
        return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit416, Lit108), ""), Lit460, "=");
    }

    static Object lambda181() {
        runtime.setAndCoerceProperty$Ex(Lit158, Lit185, Lit463, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit158, Lit351, "Roboto-Medium.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit158, Lit32, "Set", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit158, Lit197, Lit464, Lit74);
    }

    static Object lambda182() {
        runtime.setAndCoerceProperty$Ex(Lit158, Lit185, Lit463, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit158, Lit351, "Roboto-Medium.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit158, Lit32, "Set", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit158, Lit197, Lit464, Lit74);
    }

    public Object btnSet$Click() {
        runtime.setThisForm();
        if (runtime.processOrDelayed$V(new Object[]{lambda$Fn182, lambda$Fn183}) != Boolean.FALSE) {
            return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "English"), Lit468, "=") != Boolean.FALSE ? runtime.callComponentMethod(Lit469, Lit470, LList.list4("<i align=\"center\">You must choose a ringtone<br>and/or<br>a ring type</i>", "Warning", "Ok", Lit126), Lit471) : runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "Francais"), Lit472, "=") != Boolean.FALSE ? runtime.callComponentMethod(Lit469, Lit470, LList.list4("<i align=\"center\">Vous devez choisir une sonnerie<br>et/ou<br>un type de sonnerie</i>", "Attention", "Ok", Lit126), Lit473) : Values.empty;
        }
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "English"), Lit474, "=") != Boolean.FALSE) {
            SimpleSymbol simpleSymbol = Lit475;
            SimpleSymbol simpleSymbol2 = Lit124;
            ModuleMethod moduleMethod = strings.string$Mnappend;
            Pair pairList1 = LList.list1("Are you sure you want to apply <br><b>\"");
            LList.chain4(pairList1, runtime.lookupGlobalVarInCurrentFormEnvironment(Lit82, runtime.$Stthe$Mnnull$Mnvalue$St), "\"</b> as ", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit85, runtime.$Stthe$Mnnull$Mnvalue$St), "?");
            Pair pairList12 = LList.list1(runtime.callYailPrimitive(moduleMethod, pairList1, Lit476, "join"));
            LList.chain1(LList.chain4(pairList12, "Apply", "Yes", "No", Boolean.TRUE), Lit126);
            return runtime.callComponentMethod(simpleSymbol, simpleSymbol2, pairList12, Lit477);
        }
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "Francais"), Lit478, "=") == Boolean.FALSE) {
            return Values.empty;
        }
        SimpleSymbol simpleSymbol3 = Lit475;
        SimpleSymbol simpleSymbol4 = Lit124;
        ModuleMethod moduleMethod2 = strings.string$Mnappend;
        Pair pairList13 = LList.list1("Êtes-vous sûr de vouloir appliquer <br><b>\"");
        LList.chain4(pairList13, runtime.lookupGlobalVarInCurrentFormEnvironment(Lit82, runtime.$Stthe$Mnnull$Mnvalue$St), "\"</b> en tant que ", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit85, runtime.$Stthe$Mnnull$Mnvalue$St), "?");
        Pair pairList14 = LList.list1(runtime.callYailPrimitive(moduleMethod2, pairList13, Lit479, "join"));
        LList.chain1(LList.chain4(pairList14, "Appliquer", "Yes", "No", Boolean.TRUE), Lit126);
        return runtime.callComponentMethod(simpleSymbol3, simpleSymbol4, pairList14, Lit480);
    }

    static Object lambda183() {
        return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit430, Lit108), "None"), Lit466, "=");
    }

    static Object lambda184() {
        return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit416, Lit108), ""), Lit467, "=");
    }

    static Object lambda185() {
        runtime.setAndCoerceProperty$Ex(Lit483, Lit185, Lit484, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit483, Lit351, "Roboto-Medium.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit483, Lit32, "Reset", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit483, Lit197, Lit485, Lit74);
    }

    static Object lambda186() {
        runtime.setAndCoerceProperty$Ex(Lit483, Lit185, Lit484, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit483, Lit351, "Roboto-Medium.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit483, Lit32, "Reset", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit483, Lit197, Lit485, Lit74);
    }

    public Object btnReset$Click() {
        runtime.setThisForm();
        runtime.setAndCoerceProperty$Ex(Lit158, Lit159, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit416, Lit108, "", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit430, Lit422, Lit126, Lit74);
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "English"), Lit487, "=") != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit428, Lit32, runtime.callYailPrimitive(strings.string$Mnappend, LList.list3("There are ", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit86, runtime.$Stthe$Mnnull$Mnvalue$St), " quotes loaded."), Lit488, "join"), Lit33);
        } else if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "Francais"), Lit489, "=") != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit428, Lit32, runtime.callYailPrimitive(strings.string$Mnappend, LList.list3("Il y a ", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit86, runtime.$Stthe$Mnnull$Mnvalue$St), " citations chargé."), Lit490, "join"), Lit33);
        }
        return runtime.setAndCoerceProperty$Ex(Lit429, Lit32, "", Lit33);
    }

    static Object lambda187() {
        runtime.setAndCoerceProperty$Ex(Lit34, Lit185, Lit493, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit34, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit34, Lit352, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit34, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit34, Lit32, "Press \"Back\" to return.", Lit33);
    }

    static Object lambda188() {
        runtime.setAndCoerceProperty$Ex(Lit34, Lit185, Lit493, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit34, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit34, Lit352, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit34, Lit66, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit34, Lit32, "Press \"Back\" to return.", Lit33);
    }

    static Object lambda189() {
        runtime.setAndCoerceProperty$Ex(Lit80, Lit181, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit80, Lit91, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit80, Lit67, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit80, Lit66, Lit178, Lit74);
    }

    static Object lambda190() {
        runtime.setAndCoerceProperty$Ex(Lit80, Lit181, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit80, Lit91, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit80, Lit67, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit80, Lit66, Lit178, Lit74);
    }

    static Object lambda191() {
        runtime.setAndCoerceProperty$Ex(Lit498, Lit181, Lit92, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit498, Lit66, Lit178, Lit74);
    }

    static Object lambda192() {
        runtime.setAndCoerceProperty$Ex(Lit498, Lit181, Lit92, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit498, Lit66, Lit178, Lit74);
    }

    static Object lambda193() {
        runtime.setAndCoerceProperty$Ex(Lit501, Lit67, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit501, Lit66, Lit178, Lit74);
    }

    static Object lambda194() {
        runtime.setAndCoerceProperty$Ex(Lit501, Lit67, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit501, Lit66, Lit178, Lit74);
    }

    static Object lambda195() {
        runtime.setAndCoerceProperty$Ex(Lit504, Lit181, Lit92, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit504, Lit91, Lit182, Lit74);
    }

    static Object lambda196() {
        runtime.setAndCoerceProperty$Ex(Lit504, Lit181, Lit92, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit504, Lit91, Lit182, Lit74);
    }

    static Object lambda197() {
        runtime.setAndCoerceProperty$Ex(Lit507, Lit218, Lit508, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit507, Lit32, "Menu", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit507, Lit446, Lit126, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit507, Lit197, Lit509, Lit74);
    }

    static Object lambda198() {
        runtime.setAndCoerceProperty$Ex(Lit507, Lit218, Lit508, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit507, Lit32, "Menu", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit507, Lit446, Lit126, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit507, Lit197, Lit509, Lit74);
    }

    public Object Label24$Click() {
        runtime.setThisForm();
        return runtime.callComponentMethod(Lit511, Lit512, LList.Empty, LList.Empty);
    }

    static Object lambda199() {
        runtime.setAndCoerceProperty$Ex(Lit511, Lit185, Lit515, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit511, Lit67, Lit516, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit511, Lit66, Lit516, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit511, Lit70, "dukeIcon.png", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit511, Lit446, Lit87, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit511, Lit197, Lit517, Lit74);
    }

    static Object lambda200() {
        runtime.setAndCoerceProperty$Ex(Lit511, Lit185, Lit515, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit511, Lit67, Lit516, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit511, Lit66, Lit516, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit511, Lit70, "dukeIcon.png", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit511, Lit446, Lit87, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit511, Lit197, Lit517, Lit74);
    }

    public Object btnSetRingtone$Click() {
        runtime.setThisForm();
        runtime.setAndCoerceProperty$Ex(Lit519, Lit59, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit507, Lit197, runtime.callYailPrimitive(runtime.make$Mncolor, LList.list1(runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list4(Lit520, Lit87, Lit87, Lit521), Lit522, "make a list")), Lit523, "make-color"), Lit74);
        runtime.setAndCoerceProperty$Ex(Lit519, Lit59, Boolean.TRUE, Lit60);
        return runtime.callComponentMethod(Lit0, Lit156, LList.list1(Boolean.TRUE), Lit524);
    }

    static Object lambda201() {
        return runtime.setAndCoerceProperty$Ex(Lit527, Lit66, Lit345, Lit74);
    }

    static Object lambda202() {
        return runtime.setAndCoerceProperty$Ex(Lit527, Lit66, Lit345, Lit74);
    }

    static Object lambda203() {
        return runtime.setAndCoerceProperty$Ex(Lit71, Lit67, Lit530, Lit74);
    }

    static Object lambda204() {
        return runtime.setAndCoerceProperty$Ex(Lit71, Lit67, Lit530, Lit74);
    }

    static Object lambda205() {
        runtime.setAndCoerceProperty$Ex(Lit533, Lit181, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit533, Lit91, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit533, Lit67, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit533, Lit66, Lit178, Lit74);
    }

    static Object lambda206() {
        runtime.setAndCoerceProperty$Ex(Lit533, Lit181, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit533, Lit91, Lit182, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit533, Lit67, Lit178, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit533, Lit66, Lit178, Lit74);
    }

    static Object lambda207() {
        runtime.setAndCoerceProperty$Ex(Lit539, Lit185, Lit540, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit539, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit539, Lit218, Lit541, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit539, Lit351, "Roboto-Medium.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit539, Lit67, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit539, Lit66, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit539, Lit70, "dukeIcon.png", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit539, Lit32, "Duke's", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit539, Lit197, Lit543, Lit74);
    }

    static Object lambda208() {
        runtime.setAndCoerceProperty$Ex(Lit539, Lit185, Lit540, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit539, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit539, Lit218, Lit541, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit539, Lit351, "Roboto-Medium.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit539, Lit67, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit539, Lit66, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit539, Lit70, "dukeIcon.png", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit539, Lit32, "Duke's", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit539, Lit197, Lit543, Lit74);
    }

    public Object btnDukes$Click() throws Throwable {
        runtime.setThisForm();
        Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit77, runtime.$Stthe$Mnnull$Mnvalue$St));
        runtime.callComponentMethod(Lit545, Lit546, LList.list1("//dukesquotes.csv"), Lit547);
        return runtime.callComponentMethod(Lit548, Lit546, LList.list1("//dukesfilenames.csv"), Lit549);
    }

    static Object lambda209() {
        runtime.setAndCoerceProperty$Ex(Lit552, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit552, Lit218, Lit541, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit552, Lit220, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit552, Lit351, "Roboto-Medium.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit552, Lit67, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit552, Lit66, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit552, Lit70, "dukeIcon.png", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit552, Lit32, "SndFx", Lit33);
    }

    static Object lambda210() {
        runtime.setAndCoerceProperty$Ex(Lit552, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit552, Lit218, Lit541, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit552, Lit220, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit552, Lit351, "Roboto-Medium.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit552, Lit67, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit552, Lit66, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit552, Lit70, "dukeIcon.png", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit552, Lit32, "SndFx", Lit33);
    }

    public Object btnSndFx$Click() throws Throwable {
        runtime.setThisForm();
        runtime.callComponentMethod(Lit545, Lit546, LList.list1("//sndfxquotes.csv"), Lit554);
        runtime.callComponentMethod(Lit548, Lit546, LList.list1("//sndfxfilenames.csv"), Lit555);
        return Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit77, runtime.$Stthe$Mnnull$Mnvalue$St));
    }

    static Object lambda211() {
        runtime.setAndCoerceProperty$Ex(Lit558, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit558, Lit218, Lit541, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit558, Lit351, "Roboto-Medium.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit558, Lit67, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit558, Lit66, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit558, Lit70, "dukeIcon.png", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit558, Lit559, Lit126, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit558, Lit32, "Babe's", Lit33);
    }

    static Object lambda212() {
        runtime.setAndCoerceProperty$Ex(Lit558, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit558, Lit218, Lit541, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit558, Lit351, "Roboto-Medium.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit558, Lit67, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit558, Lit66, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit558, Lit70, "dukeIcon.png", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit558, Lit559, Lit126, Lit74);
        return runtime.setAndCoerceProperty$Ex(Lit558, Lit32, "Babe's", Lit33);
    }

    public Object btnBabes$Click() throws Throwable {
        runtime.setThisForm();
        runtime.callComponentMethod(Lit545, Lit546, LList.list1("//babesquotes.csv"), Lit561);
        runtime.callComponentMethod(Lit548, Lit546, LList.list1("//babesfilenames.csv"), Lit562);
        return Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit77, runtime.$Stthe$Mnnull$Mnvalue$St));
    }

    static Object lambda213() {
        runtime.setAndCoerceProperty$Ex(Lit565, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit565, Lit218, Lit541, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit565, Lit220, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit565, Lit351, "Roboto-Medium.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit565, Lit67, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit565, Lit66, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit565, Lit70, "dukeIcon.png", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit565, Lit32, "Enemy", Lit33);
    }

    static Object lambda214() {
        runtime.setAndCoerceProperty$Ex(Lit565, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit565, Lit218, Lit541, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit565, Lit220, Lit92, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit565, Lit351, "Roboto-Medium.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit565, Lit67, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit565, Lit66, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit565, Lit70, "dukeIcon.png", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit565, Lit32, "Enemy", Lit33);
    }

    public Object btnEnmy$Click() throws Throwable {
        runtime.setThisForm();
        runtime.callComponentMethod(Lit545, Lit546, LList.list1("//monstersquotes.csv"), Lit567);
        runtime.callComponentMethod(Lit548, Lit546, LList.list1("//montersfilenames.csv"), Lit568);
        return Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit77, runtime.$Stthe$Mnnull$Mnvalue$St));
    }

    static Object lambda215() {
        runtime.setAndCoerceProperty$Ex(Lit571, Lit185, Lit572, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit571, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit571, Lit218, Lit541, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit571, Lit351, "Roboto-Medium.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit571, Lit67, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit571, Lit66, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit571, Lit70, "dukeIcon.png", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit571, Lit32, "All", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit571, Lit197, Lit573, Lit74);
    }

    static Object lambda216() {
        runtime.setAndCoerceProperty$Ex(Lit571, Lit185, Lit572, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit571, Lit217, Boolean.TRUE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit571, Lit218, Lit541, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit571, Lit351, "Roboto-Medium.ttf", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit571, Lit67, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit571, Lit66, Lit542, Lit74);
        runtime.setAndCoerceProperty$Ex(Lit571, Lit70, "dukeIcon.png", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit571, Lit32, "All", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit571, Lit197, Lit573, Lit74);
    }

    public Object btnAll$Click() throws Throwable {
        runtime.setThisForm();
        runtime.callComponentMethod(Lit545, Lit546, LList.list1("//allquotes.csv"), Lit575);
        runtime.callComponentMethod(Lit548, Lit546, LList.list1("//allfilenames.csv"), Lit576);
        return Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit77, runtime.$Stthe$Mnnull$Mnvalue$St));
    }

    static Object lambda217() {
        runtime.setAndCoerceProperty$Ex(Lit579, Lit580, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit579, Lit581, " ca-app-pub-8627921106026325~8729071640", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit579, Lit66, Lit178, Lit74);
    }

    static Object lambda218() {
        runtime.setAndCoerceProperty$Ex(Lit579, Lit580, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit579, Lit581, " ca-app-pub-8627921106026325~8729071640", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit579, Lit66, Lit178, Lit74);
    }

    public Object File1$GotText(Object $text) throws Throwable {
        Object $text2 = runtime.sanitizeComponentData($text);
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit89;
        ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnfrom$Mncsv$Mntable;
        if ($text2 instanceof Package) {
            $text2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit585), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(moduleMethod, LList.list1($text2), Lit586, "list from csv table"));
        runtime.addGlobalVarToCurrentFormEnvironment(Lit86, runtime.callYailPrimitive(runtime.yail$Mnlist$Mnlength, LList.list1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit89, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit587, "length of list"));
        runtime.yailForRange(lambda$Fn218, Lit126, runtime.callYailPrimitive(runtime.yail$Mnlist$Mnlength, LList.list1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit89, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit593, "length of list"), Lit126);
        runtime.setAndCoerceProperty$Ex(Lit416, Lit594, runtime.lookupGlobalVarInCurrentFormEnvironment(Lit89, runtime.$Stthe$Mnnull$Mnvalue$St), Lit595);
        return runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "English"), Lit596, "=") != Boolean.FALSE ? runtime.setAndCoerceProperty$Ex(Lit428, Lit32, runtime.callYailPrimitive(strings.string$Mnappend, LList.list3("There are ", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit86, runtime.$Stthe$Mnnull$Mnvalue$St), " quotes loaded."), Lit597, "join"), Lit33) : runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit29, runtime.$Stthe$Mnnull$Mnvalue$St), "Francais"), Lit598, "=") != Boolean.FALSE ? runtime.setAndCoerceProperty$Ex(Lit428, Lit32, runtime.callYailPrimitive(strings.string$Mnappend, LList.list3("Il y a ", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit86, runtime.$Stthe$Mnnull$Mnvalue$St), " citations chargé."), Lit599, "join"), Lit33) : Values.empty;
    }

    static Object lambda219(Object $number) throws Throwable {
        ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnset$Mnitem$Ex;
        Object objLookupGlobalVarInCurrentFormEnvironment = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit89, runtime.$Stthe$Mnnull$Mnvalue$St);
        Object objSignalRuntimeError = $number instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit588), " is not bound in the current context"), "Unbound Variable") : $number;
        ModuleMethod moduleMethod2 = runtime.string$Mnreplace$Mnall;
        ModuleMethod moduleMethod3 = runtime.string$Mnreplace$Mnall;
        ModuleMethod moduleMethod4 = runtime.yail$Mnlist$Mnget$Mnitem;
        Object objLookupGlobalVarInCurrentFormEnvironment2 = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit89, runtime.$Stthe$Mnnull$Mnvalue$St);
        if ($number instanceof Package) {
            $number = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit588), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod, LList.list3(objLookupGlobalVarInCurrentFormEnvironment, objSignalRuntimeError, runtime.callYailPrimitive(moduleMethod2, LList.list3(runtime.callYailPrimitive(moduleMethod3, LList.list3(runtime.callYailPrimitive(moduleMethod4, LList.list2(objLookupGlobalVarInCurrentFormEnvironment2, $number), Lit589, "select list item"), "(", ""), Lit590, "replace all"), ")", ""), Lit591, "replace all")), Lit592, "replace list item");
    }

    public Object File2$GotText(Object $text) throws Throwable {
        Object $text2 = runtime.sanitizeComponentData($text);
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit84;
        ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnfrom$Mncsv$Mntable;
        if ($text2 instanceof Package) {
            $text2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit585), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(moduleMethod, LList.list1($text2), Lit604, "list from csv table"));
        return runtime.addGlobalVarToCurrentFormEnvironment(Lit88, runtime.callYailPrimitive(runtime.yail$Mnlist$Mnlength, LList.list1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit84, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit605, "length of list"));
    }

    static Object lambda220() {
        runtime.setAndCoerceProperty$Ex(Lit608, Lit609, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit608, Lit59, Boolean.FALSE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit608, Lit610, Lit611, Lit74);
    }

    static Object lambda221() {
        runtime.setAndCoerceProperty$Ex(Lit608, Lit609, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit608, Lit59, Boolean.FALSE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit608, Lit610, Lit611, Lit74);
    }

    static Object lambda222() {
        runtime.setAndCoerceProperty$Ex(Lit614, Lit609, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit614, Lit59, Boolean.FALSE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit614, Lit610, Lit611, Lit74);
    }

    static Object lambda223() {
        runtime.setAndCoerceProperty$Ex(Lit614, Lit609, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit614, Lit59, Boolean.FALSE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit614, Lit610, Lit611, Lit74);
    }

    public Object TaifunFile1$Copied(Object $successful, Object $response) throws Throwable {
        Object $successful2 = runtime.sanitizeComponentData($successful);
        Object $response2 = runtime.sanitizeComponentData($response);
        runtime.setThisForm();
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2($successful2 instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit639), " is not bound in the current context"), "Unbound Variable") : $successful2, Boolean.TRUE), Lit640, "=") != Boolean.FALSE) {
            runtime.callComponentMethod(Lit105, Lit380, LList.list3(runtime.get$Mnproperty.apply2(Lit416, Lit108), runtime.get$Mnproperty.apply2(Lit430, Lit108), runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("/Ringtones/", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit90, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit641, "join")), Lit642);
            SimpleSymbol simpleSymbol = Lit469;
            SimpleSymbol simpleSymbol2 = Lit643;
            if ($response2 instanceof Package) {
                $response2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit644), " is not bound in the current context"), "Unbound Variable");
            }
            return runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list3($response2, Boolean.TRUE, Lit126), Lit645);
        }
        ModuleMethod moduleMethod = runtime.yail$Mnequal$Qu;
        if ($successful2 instanceof Package) {
            $successful2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit639), " is not bound in the current context"), "Unbound Variable");
        }
        if (runtime.callYailPrimitive(moduleMethod, LList.list2($successful2, Boolean.FALSE), Lit646, "=") == Boolean.FALSE) {
            return Values.empty;
        }
        runtime.callComponentMethod(Lit469, Lit470, LList.list4(runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("Une ereur est survenu.<br>Érreur : ", $response2 instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit644), " is not bound in the current context"), "Unbound Variable") : $response2), Lit647, "join"), "Erreur!", "Compris", Lit648), Lit649);
        SimpleSymbol simpleSymbol3 = Lit469;
        SimpleSymbol simpleSymbol4 = Lit643;
        if ($response2 instanceof Package) {
            $response2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit644), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callComponentMethod(simpleSymbol3, simpleSymbol4, LList.list3($response2, Boolean.TRUE, Lit92), Lit650);
    }

    static Object lambda224() {
        return runtime.setAndCoerceProperty$Ex(Lit469, Lit656, Boolean.FALSE, Lit60);
    }

    static Object lambda225() {
        return runtime.setAndCoerceProperty$Ex(Lit469, Lit656, Boolean.FALSE, Lit60);
    }

    public Object NotifierQuit$AfterChoosing(Object $choice) {
        Object $choice2 = runtime.sanitizeComponentData($choice);
        runtime.setThisForm();
        ModuleMethod moduleMethod = runtime.yail$Mnequal$Qu;
        if ($choice2 instanceof Package) {
            $choice2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit660), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod, LList.list2($choice2, "Yes"), Lit661, "=") != Boolean.FALSE ? runtime.callYailPrimitive(runtime.close$Mnapplication, LList.Empty, LList.Empty, "close application") : Values.empty;
    }

    public Object NotifierApplyRingtone$AfterChoosing(Object $choice) throws Throwable {
        Object $choice2 = runtime.sanitizeComponentData($choice);
        runtime.setThisForm();
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2($choice2 instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit660), " is not bound in the current context"), "Unbound Variable") : $choice2, "Yes"), Lit666, "=") != Boolean.FALSE) {
            runtime.callComponentMethod(Lit637, Lit667, LList.list2(runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("//", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit90, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit668, "join"), runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("/Ringtones/", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit90, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit669, "join")), Lit670);
        }
        ModuleMethod moduleMethod = runtime.yail$Mnequal$Qu;
        if ($choice2 instanceof Package) {
            $choice2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit660), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod, LList.list2($choice2, "No"), Lit671, "=") != Boolean.FALSE ? Boolean.FALSE : Values.empty;
    }

    static Object lambda226() {
        runtime.setAndCoerceProperty$Ex(Lit118, Lit674, "android.intent.action.MAIN", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit675, "com.android.settings.SoundSettings", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit118, Lit676, "com.android.settings", Lit33);
    }

    static Object lambda227() {
        runtime.setAndCoerceProperty$Ex(Lit118, Lit674, "android.intent.action.MAIN", Lit33);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit675, "com.android.settings.SoundSettings", Lit33);
        return runtime.setAndCoerceProperty$Ex(Lit118, Lit676, "com.android.settings", Lit33);
    }

    public Object NotifierAbout$AfterChoosing(Object $choice) {
        Object $choice2 = runtime.sanitizeComponentData($choice);
        runtime.setThisForm();
        ModuleMethod moduleMethod = runtime.yail$Mnequal$Qu;
        if ($choice2 instanceof Package) {
            $choice2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit660), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod, LList.list2($choice2, "Donner :-)"), Lit680, "=") != Boolean.FALSE ? runtime.callComponentMethod(Lit134, Lit470, LList.list4("Indisponile pour l'instant.<br>Veuillez essayer plustard...", "Donnez", ":-(", Lit126), Lit681) : Boolean.FALSE;
    }

    static Object lambda228() {
        runtime.setAndCoerceProperty$Ex(Lit519, Lit609, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit519, Lit59, Boolean.FALSE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit519, Lit610, Lit73, Lit74);
    }

    static Object lambda229() {
        runtime.setAndCoerceProperty$Ex(Lit519, Lit609, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit519, Lit59, Boolean.FALSE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit519, Lit610, Lit73, Lit74);
    }

    public Object ClockTransparency3$Timer() {
        runtime.setThisForm();
        return runtime.setAndCoerceProperty$Ex(Lit507, Lit197, runtime.callYailPrimitive(runtime.make$Mncolor, LList.list1(runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list3(Lit520, Lit520, Lit520), Lit685, "make a list")), Lit686, "make-color"), Lit74);
    }

    public Object LanguageNotifier$AfterChoosing(Object $choice) throws Throwable {
        Object $choice2 = runtime.sanitizeComponentData($choice);
        runtime.setThisForm();
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2($choice2 instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit660), " is not bound in the current context"), "Unbound Variable") : $choice2, "English"), Lit693, "=") != Boolean.FALSE) {
            runtime.callComponentMethod(Lit153, Lit390, LList.list2("Lang", "English"), Lit694);
            runtime.addGlobalVarToCurrentFormEnvironment(Lit29, "English");
            runtime.callYailPrimitive(runtime.close$Mnscreen, LList.Empty, LList.Empty, "close screen");
        } else {
            ModuleMethod moduleMethod = runtime.yail$Mnequal$Qu;
            if ($choice2 instanceof Package) {
                $choice2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit660), " is not bound in the current context"), "Unbound Variable");
            }
            if (runtime.callYailPrimitive(moduleMethod, LList.list2($choice2, "Francais"), Lit695, "=") != Boolean.FALSE) {
                runtime.callComponentMethod(Lit153, Lit390, LList.list2("Lang", "Francais"), Lit696);
                runtime.addGlobalVarToCurrentFormEnvironment(Lit29, "Francais");
                runtime.callYailPrimitive(runtime.close$Mnscreen, LList.Empty, LList.Empty, "close screen");
            }
        }
        return Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit62, runtime.$Stthe$Mnnull$Mnvalue$St));
    }

    static Object lambda230() {
        runtime.setAndCoerceProperty$Ex(Lit58, Lit609, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit58, Lit59, Boolean.FALSE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit58, Lit610, Lit611, Lit74);
    }

    static Object lambda231() {
        runtime.setAndCoerceProperty$Ex(Lit58, Lit609, Boolean.FALSE, Lit60);
        runtime.setAndCoerceProperty$Ex(Lit58, Lit59, Boolean.FALSE, Lit60);
        return runtime.setAndCoerceProperty$Ex(Lit58, Lit610, Lit611, Lit74);
    }

    public Object randomSoundProcedurePlayerClock$Timer() {
        runtime.setThisForm();
        return runtime.callComponentMethod(Lit56, Lit432, LList.Empty, LList.Empty);
    }

    public Object randomSoundProcedurePlayer$Completed() {
        runtime.setThisForm();
        return runtime.setAndCoerceProperty$Ex(Lit58, Lit59, Boolean.FALSE, Lit60);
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
        Screen2 = this;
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
