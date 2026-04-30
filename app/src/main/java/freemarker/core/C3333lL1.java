package freemarker.core;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.mediarouter.media.MediaRouter;
import androidx.webkit.ProxyConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.gms.cast.MediaError;
import com.novelah.page.video.LandscapeVideoActivity;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.l;
import com.safedk.android.analytics.brandsafety.m;
import com.smartdigimkt.b0.a;
import com.smartdigimkt.sdk.basead.ui.BaseATView;
import com.tapjoy.TJAdUnitConstants;
import com.thinkup.core.common.n.mo;
import com.vungle.ads.internal.protos.Sdk;
import freemarker.template.IIiI;
import java.io.IOException;
import java.io.PrintStream;
import java.util.StringTokenizer;
import kotlin.time.DurationKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import li1.IIi;
import org.apache.commons.io.FileUtils;

/* JADX INFO: renamed from: freemarker.core.丨l丨L1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C3333lL1 implements LIL1li {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f29745I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f14974I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f14975IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f14976ILLIi;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public int f29747L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public int f29748LI11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int f14979LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f29749LLL;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public int f29750LiL1;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f14980LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int f14981LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f29751i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public ll1111i f29752iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f14982iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public boolean f29753iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public int f14983iIl1il;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f14986ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f14987ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public I1iIi f29755l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public final StringBuilder f14988lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public int f29756lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f14989lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f14990li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public int f14991i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public StringBuilder f14992i11LL;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public C3285iLiiI f14993;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public static final long[] f29740Liil1L1l = {-2, -1, -1, -1};

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public static final long[] f29738LL = {0, 0, -1, -1};

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public static final long[] f14964i1I1I1l = {-4503595332403202L, -8193, -17386027614209L, 1585267068842803199L};

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public static final long[] f14960iI1LI = {0, 0, 297241973452963840L, -36028797027352577L};

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public static final long[] f149671 = {0, -9222809086901354496L, 536805376, 0};

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public static final long[] f14965iILiiLl = {-864764451093480316L, 17376, 24, 0};

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public static final long[] f29733ILI1Ll = {-140737488355329L, -2147483649L, -1, 3509778554814463L};

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public static final long[] f14966l = {-245465970900993L, 141836999983103L, 9187201948305063935L, 2139062143};

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public static final long[] f149681iIl = {140737488355328L, 0, 0, 0};

    /* JADX INFO: renamed from: LII, reason: collision with root package name */
    public static final long[] f29736LII = {1746833705466331232L, -1, -1, -1};

    /* JADX INFO: renamed from: LIlLi, reason: collision with root package name */
    public static final long[] f29737LIlLi = {-1, -1, 576460748008521727L, -281474976710656L};

    /* JADX INFO: renamed from: lI1I1, reason: collision with root package name */
    public static final long[] f29742lI1I1 = {-1, -1, 0, 0};

    /* JADX INFO: renamed from: li, reason: collision with root package name */
    public static final long[] f29744li = {-1, -1, 18014398509481983L, 0};

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public static final long[] f14970IillIi = {-1, -1, 8191, 4611686018427322368L};

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public static final long[] f14962iil1 = {17592185987071L, -9223231299366420481L, -4278190081L, 274877906943L};

    /* JADX INFO: renamed from: iIlL1, reason: collision with root package name */
    public static final long[] f29741iIlL1 = {-12893290496L, -1, 8791799069183L, -72057594037927936L};

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public static final long[] f14969ILI = {34359736251L, 4503599627370495L, 4503599627370492L, 647392446501552128L};

    /* JADX INFO: renamed from: lLIL1, reason: collision with root package name */
    public static final long[] f29743lLIL1 = {-281200098803713L, 2305843004918726783L, 2251799813685232L, 67076096};

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public static final long[] f14959iI1L1Ll = {2199023255551L, 324259168942755831L, 4495436853045886975L, 7890092085477381L};

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public static final long[] f14961iLiLI = {140183445864062L, 0, 0, 287948935534739455L};

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public static final long[] f14972ili = {-1, -1, -281406257233921L, 1152921504606845055L};

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public static final long[] f14958Li1IL1 = {6881498030004502655L, -37, 1125899906842623L, -524288};

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public static final long[] f14963iliiL = {DurationKt.MAX_MILLIS, -65536, -196609, 1152640029630136575L};

    /* JADX INFO: renamed from: IIi1II, reason: collision with root package name */
    public static final long[] f29732IIi1II = {0, -9288674231451648L, -1, 2305843009213693951L};

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public static final long[] f14971i = {576460743780532224L, -274743689218L, Long.MAX_VALUE, 486341884};

    /* JADX INFO: renamed from: L1li1, reason: collision with root package name */
    public static final int[] f29735L1li1 = {10, 12, 4, 5, 3, 4, 5, 697, 712, 369, 370, 371, 372, 373, 374, 375, 376, 377, 378, 379, 380, 381, 382, 383, RendererCapabilities.DECODER_SUPPORT_MASK, 385, 386, 387, 388, 389, 390, 391, 392, 393, 394, 395, 396, 397, 398, 404, TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE, TTAdConstant.VIDEO_INFO_CODE, TTAdConstant.VIDEO_URL_CODE, 423, TypedValues.CycleType.TYPE_WAVE_OFFSET, MediaError.DetailedErrorCode.SMOOTH_MANIFEST, 432, 443, 444, 455, 456, 467, 468, 477, 478, 488, 489, 499, 500, 512, 513, 522, 523, 539, 540, 551, 552, 570, 571, 583, 584, 597, 598, TypedValues.MotionType.TYPE_DRAW_PATH, TypedValues.MotionType.TYPE_POLAR_RELATIVETO, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_TYPE, TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_ID, 613, 614, 615, 616, 617, 618, 619, 620, 621, 622, 623, 624, 625, 626, 636, 637, 638, 650, 651, 656, 662, 663, 665, 12, 21, 24, 31, 36, 45, 50, 58, 65, 70, 77, 84, 90, 98, 105, 114, 120, 130, 136, 141, 148, 153, 161, 174, 183, 199, 209, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, 227, 234, 242, 253, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_SELECTED, 269, 277, a.W0, 286, 291, 296, 305, 314, MediaError.DetailedErrorCode.DASH_NETWORK, MediaError.DetailedErrorCode.SMOOTH_NETWORK, 339, 350, 357, 367, 5, 6, 14, 15, 38, 41, 47, 48, 178, 179, 187, 188, 201, 202, BaseATView.g.J, 212, Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 229, 230, 231, 236, 237, 238, 244, 245, 246, 255, 256, 257, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_ANOTHER_SELECTED, 265, 266, 271, 272, 273, a.X0, 280, 281, 283, 284, 285, a.a1, 289, 290, 293, 294, l.h, a.b1, 299, 307, 308, 309, 323, 324, 325, FacebookRequestErrorClassification.EC_TOO_MANY_USER_ACTION_CALLS, 342, 343, 361, 362, 400, 401, TTAdConstant.DOWNLOAD_APP_INFO_CODE, TTAdConstant.DOWNLOAD_URL_CODE, 416, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 426, 427, 434, 435, 446, 447, 460, 461, 470, 471, 480, 481, 491, 492, 502, 503, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_PROVIDER_CHANGED, 516, 527, 528, 544, 545, 556, 557, 573, 574, 586, 587, 600, 601, 628, 629, 642, 643, 700, TypedValues.TransitionType.TYPE_FROM, 703, 708, 709, 704, 710, 703, TypedValues.TransitionType.TYPE_INTERPOLATOR, TypedValues.TransitionType.TYPE_STAGGERED, 708, 709, 369, 370, 371, 372, 373, 374, 375, 376, 377, 378, 379, 380, 381, 382, 383, RendererCapabilities.DECODER_SUPPORT_MASK, 385, 386, 387, 388, 389, 390, 391, 392, 393, 394, 395, 396, 397, 667, 668, 669, 670, 671, 672, 673, 674, 675, 676, 677, 678, 679, 680, 681, 682, 683, 684, TypedValues.MotionType.TYPE_POLAR_RELATIVETO, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_TYPE, TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_ID, 613, 614, 615, 616, 617, 618, 619, 620, 621, 622, 623, 624, 625, 685, 637, 686, 651, 689, 692, 663, 693, 193, 198, TTAdConstant.STYLE_SIZE_RADIO_9_16, 567, 658, 659, 699, 711, 708, 709, 58, 59, 60, 81, 84, 87, 91, 92, 101, 54, 56, 47, 51, 44, 45, 13, 14, 17, 6, 7, 10, 67, 69, 71, 74, 77, 20, 23, 8, 11, 15, 18, 21, 22, 24, 25, 55, 56, 57, 78, 81, 84, 88, 89, 98, 51, 53, 44, 48, 64, 66, 68, 71, 74, 3, 5, 54, 55, 56, 77, 80, 83, 87, 88, 97, 50, 52, 43, 47, 40, 41, 8, 9, 12, 1, 2, 5, 63, 65, 67, 70, 73, 3, 6, 10, 13, 16, 17, 19, 20, 60, 61, 62, 83, 86, 89, 93, 94, 103, 56, 58, 49, 53, 46, 47, 69, 71, 73, 76, 79};

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public static final String[] f14957IL11L = {"", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "${", "#{", "[=", null, null, null, null, null, null, null, null, null, null, TJAdUnitConstants.String.FALSE, "true", null, null, mo.ono, "..", null, "..*", "?", "??", m.ae, "==", "!=", "+=", "-=", "*=", "/=", "%=", "++", "--", null, null, null, null, null, "+", "-", ProxyConfig.MATCH_ALL_SCHEMES, "**", "...", "/", "%", null, null, "!", ",", ";", ":", "[", "]", "(", ")", "{", "}", "in", "as", "using", null, null, null, null, null, null, ">", null, ">", ">=", null, null, null, null, null, null};

    /* JADX INFO: renamed from: L1ii1, reason: collision with root package name */
    public static final String[] f29734L1ii1 = {"DEFAULT", "NO_DIRECTIVE", "FM_EXPRESSION", "IN_PAREN", "NAMED_PARAMETER_EXPRESSION", "EXPRESSION_COMMENT", "NO_SPACE_EXPRESSION", "NO_PARSE"};

    /* JADX INFO: renamed from: Li1l, reason: collision with root package name */
    public static final int[] f29739Li1l = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 5, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 2, 2, -1, -1, -1, -1};

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public static final long[] f14973llI11I = {-63, -534773761, 1072758783};

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public static final long[] f14956I11IIi = {0, 266338304, 0};

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f14978L11 = -1;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public PrintStream f14977I = System.out;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public int f14985iiIIi11 = 0;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public int f14984iILilI = 0;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public final int[] f29746I1IILIIL = new int[713];

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public final int[] f29754ill1LI1l = new int[1426];

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final boolean m9844lIlii(int i, int i2, int i3, long j, long j2) {
        if (i == 0) {
            return (f14960iI1LI[i3] & j2) != 0;
        }
        if (i == 51) {
            return (f29742lI1I1[i3] & j2) != 0;
        }
        if (i == 77) {
            return (f29744li[i3] & j2) != 0;
        }
        if (i == 164) {
            return (f14970IillIi[i3] & j2) != 0;
        }
        if (i == 215) {
            return (f14972ili[i3] & j2) != 0;
        }
        if (i == 251) {
            return (f14958Li1IL1[i3] & j2) != 0;
        }
        if (i == 32) {
            return (f149671[i3] & j2) != 0;
        }
        if (i == 33) {
            return (f14965iILiiLl[i3] & j2) != 0;
        }
        if (i == 48) {
            return (f29736LII[i3] & j2) != 0;
        }
        if (i == 49) {
            return (f29737LIlLi[i3] & j2) != 0;
        }
        switch (i) {
            case 44:
                return (f29733ILI1Ll[i3] & j2) != 0;
            case 45:
                return (f14966l[i3] & j2) != 0;
            case 46:
                return (f149681iIl[i3] & j2) != 0;
            default:
                switch (i) {
                    case 166:
                        return (f14962iil1[i3] & j2) != 0;
                    case 167:
                        return (f29741iIlL1[i3] & j2) != 0;
                    case 168:
                        return (f14969ILI[i3] & j2) != 0;
                    case 169:
                        return (f29743lLIL1[i3] & j2) != 0;
                    case 170:
                        return (f14959iI1L1Ll[i3] & j2) != 0;
                    case 171:
                        return (f14961iLiLI[i3] & j2) != 0;
                    default:
                        switch (i) {
                            case 253:
                                return (f14963iliiL[i3] & j2) != 0;
                            case 254:
                                return (f29732IIi1II[i3] & j2) != 0;
                            case 255:
                                return (f14971i[i3] & j2) != 0;
                            default:
                                return (f14964i1I1I1l[i2] & j) != 0;
                        }
                }
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final boolean m9845llL1ii(int i, int i2, int i3, long j, long j2) {
        return i != 0 ? (f29740Liil1L1l[i2] & j) != 0 : (f29738LL[i3] & j2) != 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:1209:0x1075  */
    /* JADX WARN: Removed duplicated region for block: B:1267:0x1138 A[PHI: r4
  0x1138: PHI (r4v7 int) = 
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v35 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v6 int)
  (r4v37 int)
  (r4v6 int)
  (r4v6 int)
 binds: [B:1259:0x1129, B:1606:0x17a6, B:1604:0x1798, B:1600:0x1784, B:1601:0x1786, B:1597:0x1774, B:1598:0x1776, B:1594:0x1764, B:1595:0x1766, B:1591:0x1752, B:1592:0x1754, B:1588:0x1742, B:1589:0x1744, B:1585:0x172e, B:1586:0x1730, B:1580:0x1722, B:1582:0x1726, B:1577:0x1712, B:1578:0x1714, B:1574:0x1702, B:1575:0x1704, B:1572:0x16f2, B:1568:0x16de, B:1569:0x16e0, B:1565:0x16cc, B:1566:0x16ce, B:1562:0x16ba, B:1563:0x16bc, B:1559:0x16aa, B:1560:0x16ac, B:1556:0x169a, B:1557:0x169c, B:1553:0x1688, B:1554:0x168a, B:1550:0x1676, B:1551:0x1678, B:1547:0x1664, B:1548:0x1666, B:1544:0x1650, B:1545:0x1652, B:1539:0x1644, B:1541:0x1648, B:1536:0x1634, B:1537:0x1636, B:1533:0x1624, B:1534:0x1626, B:1530:0x1614, B:1531:0x1616, B:1527:0x1602, B:1528:0x1604, B:1524:0x15f5, B:1525:0x15f7, B:1522:0x15ea, B:1518:0x15d9, B:1519:0x15db, B:1513:0x15cd, B:1515:0x15d1, B:1510:0x15bd, B:1511:0x15bf, B:1507:0x15ad, B:1508:0x15af, B:1504:0x159b, B:1505:0x159d, B:1501:0x158b, B:1502:0x158d, B:1498:0x1579, B:1499:0x157b, B:1495:0x156e, B:1496:0x1570, B:1492:0x155c, B:1493:0x155e, B:1489:0x154a, B:1490:0x154c, B:1486:0x153a, B:1487:0x153c, B:1483:0x1528, B:1484:0x152a, B:1480:0x1516, B:1481:0x1518, B:1477:0x1509, B:1478:0x150b, B:1472:0x14fd, B:1474:0x1501, B:1469:0x14ed, B:1470:0x14ef, B:1467:0x14df, B:1464:0x14cd, B:1460:0x14b9, B:1461:0x14bb, B:1457:0x14a9, B:1458:0x14ab, B:1454:0x1497, B:1455:0x1499, B:1451:0x1485, B:1452:0x1487, B:1448:0x1478, B:1449:0x147a, B:1443:0x146a, B:1445:0x146e, B:1441:0x145c, B:1437:0x1448, B:1438:0x144a, B:1434:0x1436, B:1435:0x1438, B:1431:0x1426, B:1432:0x1428, B:1428:0x1416, B:1429:0x1418, B:1425:0x1406, B:1426:0x1408, B:1422:0x13f3, B:1418:0x13df, B:1419:0x13e1, B:1415:0x13d2, B:1416:0x13d4, B:1410:0x13c4, B:1412:0x13c8, B:1407:0x13b4, B:1408:0x13b6, B:1404:0x13a4, B:1405:0x13a6, B:1400:0x138f, B:1396:0x137b, B:1397:0x137d, B:1393:0x1369, B:1394:0x136b, B:1391:0x135e, B:1385:0x134e, B:1387:0x1352, B:1382:0x133e, B:1383:0x1340, B:1379:0x132e, B:1380:0x1330, B:1376:0x131e, B:1377:0x1320, B:1373:0x130e, B:1374:0x1310, B:1370:0x12fe, B:1366:0x12ea, B:1367:0x12ec, B:1363:0x12d8, B:1364:0x12da, B:1358:0x12bd, B:1352:0x12ad, B:1354:0x12b1, B:1349:0x129d, B:1350:0x129f, B:1346:0x128d, B:1347:0x128f, B:1343:0x127d, B:1344:0x127f, B:1340:0x126d, B:1341:0x126f, B:1337:0x125d, B:1338:0x125f, B:1332:0x1251, B:1334:0x1255, B:1329:0x123f, B:1330:0x1241, B:1326:0x1234, B:1327:0x1236, B:1323:0x1224, B:1324:0x1226, B:1320:0x1217, B:1321:0x1219, B:1315:0x120b, B:1317:0x120f, B:1312:0x1200, B:1313:0x1202, B:1309:0x11f0, B:1310:0x11f2, B:1302:0x11d8, B:1307:0x11e2, B:1299:0x11c4, B:1300:0x11c6, B:1296:0x11b2, B:1297:0x11b4, B:1293:0x11a3, B:1294:0x11a5, B:1290:0x1198, B:1291:0x119a, B:1287:0x118a, B:1288:0x118c, B:1284:0x117c, B:1285:0x117e, B:1281:0x116b, B:1282:0x116d, B:1278:0x115d, B:1279:0x115f, B:1275:0x114c, B:1276:0x114e, B:1266:0x1137, B:1262:0x112f, B:1264:0x1133] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2885:0x34c9  */
    /* JADX WARN: Removed duplicated region for block: B:2893:0x34db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2895:0x34e5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int I11L(int r30, int r31) {
        /*
            Method dump skipped, instruction units count: 16012
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3333lL1.I11L(int, int):int");
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final int m9847IIiI(long j, long j2) {
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 != '*') {
                if (cM9461Ll1 != '+') {
                    if (cM9461Ll1 != '-') {
                        if (cM9461Ll1 == '.') {
                            if ((68719476736L & j) != 0) {
                                this.f29756lL = 100;
                                this.f29747L1iI1 = 1;
                            }
                            return m9846I1L11L(j, 1152921779484753920L, j2, 0L);
                        }
                        if (cM9461Ll1 != '=') {
                            if (cM9461Ll1 != '?') {
                                if (cM9461Ll1 == 'a') {
                                    return m9846I1L11L(j, 2147483648L, j2, 0L);
                                }
                                if (cM9461Ll1 != 'n') {
                                    if (cM9461Ll1 == 'r') {
                                        return m9846I1L11L(j, 4294967296L, j2, 0L);
                                    }
                                    if (cM9461Ll1 == 's') {
                                        return (4096 & j2) != 0 ? I1(1, 140, 106) : m9846I1L11L(j, 0L, j2, 8192L);
                                    }
                                } else if ((2048 & j2) != 0) {
                                    return I1(1, TsExtractor.TS_STREAM_TYPE_DTS_UHD, 106);
                                }
                            } else if ((FileUtils.ONE_TB & j) != 0) {
                                return m9864iIl1il(1, 104);
                            }
                        } else {
                            if ((4398046511104L & j) != 0) {
                                return m9864iIl1il(1, 106);
                            }
                            if ((8796093022208L & j) != 0) {
                                return m9864iIl1il(1, 107);
                            }
                            if ((17592186044416L & j) != 0) {
                                return m9864iIl1il(1, 108);
                            }
                            if ((35184372088832L & j) != 0) {
                                return m9864iIl1il(1, 109);
                            }
                            if ((70368744177664L & j) != 0) {
                                return m9864iIl1il(1, 110);
                            }
                            if ((140737488355328L & j) != 0) {
                                return m9864iIl1il(1, 111);
                            }
                            if ((281474976710656L & j) != 0) {
                                return m9864iIl1il(1, 112);
                            }
                        }
                    } else if ((FileUtils.ONE_PB & j) != 0) {
                        return m9864iIl1il(1, 114);
                    }
                } else if ((562949953421312L & j) != 0) {
                    return m9864iIl1il(1, 113);
                }
            } else if ((576460752303423488L & j) != 0) {
                return m9864iIl1il(1, 123);
            }
            return m9874lIIiIlL(0, 0L, j, j2);
        } catch (IOException unused) {
            m9871i1I1I1l(0, 0L, j, j2);
            return 1;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m9852IL(ll1111i ll1111iVar) {
        String str;
        int i = this.f29756lL;
        if (i == 142) {
            StringBuilder sb = this.f14992i11LL;
            I1iIi i1iIi = this.f29755l1Lll;
            int i2 = this.f14983iIl1il;
            int i3 = this.f29747L1iI1 + 1;
            this.f29748LI11 = i3;
            sb.append(i1iIi.Ilil(i2 + i3));
            String str2 = ll1111iVar.f14876lliiI1;
            if (str2.indexOf(92) != -1) {
                int length = str2.length();
                char[] cArr = new char[length - 1];
                int i4 = 0;
                for (int i5 = 0; i5 < length; i5++) {
                    char cCharAt = str2.charAt(i5);
                    if (cCharAt != '\\') {
                        cArr[i4] = cCharAt;
                        i4++;
                    }
                }
                ll1111iVar.f14876lliiI1 = new String(cArr, 0, i4);
                return;
            }
            return;
        }
        char c = AbstractJsonLexerKt.END_LIST;
        if (i == 143) {
            StringBuilder sb2 = this.f14992i11LL;
            I1iIi i1iIi2 = this.f29755l1Lll;
            int i6 = this.f14983iIl1il;
            int i7 = this.f29747L1iI1 + 1;
            this.f29748LI11 = i7;
            sb2.append(i1iIi2.Ilil(i6 + i7));
            if (ll1111iVar.f14876lliiI1.charAt(0) != '[') {
                c = AbstractJsonLexerKt.END_OBJ;
            }
            throw new TokenMgrError("You can't use " + ll1111iVar.f14876lliiI1 + "..." + c + " (an interpolation) here as you are already in FreeMarker-expression-mode. Thus, instead of " + ll1111iVar.f14876lliiI1 + "myExpression" + c + ", just write myExpression. (" + ll1111iVar.f14876lliiI1 + "..." + c + " is only used where otherwise static text is expected, i.e., outside FreeMarker tags and interpolations, or inside string literals.)", 0, ll1111iVar.f14877, ll1111iVar.f14873L11, ll1111iVar.f14874LlIl, ll1111iVar.f14872IIiI);
        }
        if (i == 148) {
            StringBuilder sb3 = this.f14992i11LL;
            String[] strArr = f14957IL11L;
            sb3.append(strArr[148]);
            this.f29748LI11 = strArr[148].length();
            if (this.f29749LLL) {
                m9866iILLL1();
                this.f29749LLL = false;
            }
            if (this.f14974I1L11L || this.f14978L11 != -1) {
                ll1111iVar.f14875ill = 150;
                return;
            } else {
                I1I(0);
                return;
            }
        }
        if (i == 149) {
            StringBuilder sb4 = this.f14992i11LL;
            I1iIi i1iIi3 = this.f29755l1Lll;
            int i8 = this.f14983iIl1il;
            int i9 = this.f29747L1iI1 + 1;
            this.f29748LI11 = i9;
            sb4.append(i1iIi3.Ilil(i8 + i9));
            if (this.f14990li11 && (this.f14981LlLiLL >= IIiI.f29786ILL || this.f29751i1 == 22)) {
                String str3 = ll1111iVar.f14876lliiI1;
                char cCharAt2 = str3.charAt(str3.length() - 1);
                boolean z = this.f14974I1L11L;
                if ((!z && cCharAt2 != '>') || (z && cCharAt2 != ']')) {
                    throw new TokenMgrError("The tag shouldn't end with \"" + cCharAt2 + "\".", 0, ll1111iVar.f14877, ll1111iVar.f14873L11, ll1111iVar.f14874LlIl, ll1111iVar.f14872IIiI);
                }
            }
            if (this.f29749LLL) {
                m9866iILLL1();
                this.f29749LLL = false;
            }
            I1I(0);
            return;
        }
        if (i == 154) {
            StringBuilder sb5 = this.f14992i11LL;
            I1iIi i1iIi4 = this.f29755l1Lll;
            int i10 = this.f14983iIl1il;
            int i11 = this.f29747L1iI1 + 1;
            this.f29748LI11 = i11;
            sb5.append(i1iIi4.Ilil(i10 + i11));
            if (this.f14987ill.equals("-->")) {
                boolean zEndsWith = ll1111iVar.f14876lliiI1.endsWith("]");
                boolean z2 = this.f14974I1L11L;
                if (!(z2 && zEndsWith) && (z2 || zEndsWith)) {
                    return;
                }
                ll1111iVar.f14876lliiI1 += ";";
                I1I(0);
                return;
            }
            return;
        }
        if (i == 155) {
            StringBuilder sb6 = this.f14992i11LL;
            I1iIi i1iIi5 = this.f29755l1Lll;
            int i12 = this.f14983iIl1il;
            int i13 = this.f29747L1iI1 + 1;
            this.f29748LI11 = i13;
            sb6.append(i1iIi5.Ilil(i12 + i13));
            if (new StringTokenizer(this.f14992i11LL.toString(), " \t\n\r<>[]/#", false).nextToken().equals(this.f14987ill)) {
                ll1111iVar.f14876lliiI1 += ";";
                I1I(0);
                return;
            }
            return;
        }
        switch (i) {
            case 6:
                StringBuilder sb7 = this.f14992i11LL;
                I1iIi i1iIi6 = this.f29755l1Lll;
                int i14 = this.f14983iIl1il;
                int i15 = this.f29747L1iI1 + 1;
                this.f29748LI11 = i15;
                sb7.append(i1iIi6.Ilil(i14 + i15));
                m9875lIiI(ll1111iVar, 0);
                return;
            case 7:
                StringBuilder sb8 = this.f14992i11LL;
                I1iIi i1iIi7 = this.f29755l1Lll;
                int i16 = this.f14983iIl1il;
                int i17 = this.f29747L1iI1 + 1;
                this.f29748LI11 = i17;
                sb8.append(i1iIi7.Ilil(i16 + i17));
                m9875lIiI(ll1111iVar, 0);
                return;
            case 8:
                StringBuilder sb9 = this.f14992i11LL;
                I1iIi i1iIi8 = this.f29755l1Lll;
                int i18 = this.f14983iIl1il;
                int i19 = this.f29747L1iI1 + 1;
                this.f29748LI11 = i19;
                sb9.append(i1iIi8.Ilil(i18 + i19));
                m9875lIiI(ll1111iVar, 2);
                return;
            case 9:
                StringBuilder sb10 = this.f14992i11LL;
                I1iIi i1iIi9 = this.f29755l1Lll;
                int i20 = this.f14983iIl1il;
                int i21 = this.f29747L1iI1 + 1;
                this.f29748LI11 = i21;
                sb10.append(i1iIi9.Ilil(i20 + i21));
                m9849ILl(ll1111iVar, m9843Ll1(ll1111iVar, 4), 2);
                return;
            case 10:
                StringBuilder sb11 = this.f14992i11LL;
                I1iIi i1iIi10 = this.f29755l1Lll;
                int i22 = this.f14983iIl1il;
                int i23 = this.f29747L1iI1 + 1;
                this.f29748LI11 = i23;
                sb11.append(i1iIi10.Ilil(i22 + i23));
                m9875lIiI(ll1111iVar, 2);
                return;
            case 11:
                StringBuilder sb12 = this.f14992i11LL;
                I1iIi i1iIi11 = this.f29755l1Lll;
                int i24 = this.f14983iIl1il;
                int i25 = this.f29747L1iI1 + 1;
                this.f29748LI11 = i25;
                sb12.append(i1iIi11.Ilil(i24 + i25));
                m9875lIiI(ll1111iVar, 2);
                return;
            default:
                switch (i) {
                    case 13:
                        StringBuilder sb13 = this.f14992i11LL;
                        I1iIi i1iIi12 = this.f29755l1Lll;
                        int i26 = this.f14983iIl1il;
                        int i27 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i27;
                        sb13.append(i1iIi12.Ilil(i26 + i27));
                        m9849ILl(ll1111iVar, m9843Ll1(ll1111iVar, 3), 2);
                        return;
                    case 14:
                        StringBuilder sb14 = this.f14992i11LL;
                        I1iIi i1iIi13 = this.f29755l1Lll;
                        int i28 = this.f14983iIl1il;
                        int i29 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i29;
                        sb14.append(i1iIi13.Ilil(i28 + i29));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 15:
                        StringBuilder sb15 = this.f14992i11LL;
                        I1iIi i1iIi14 = this.f29755l1Lll;
                        int i30 = this.f14983iIl1il;
                        int i31 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i31;
                        sb15.append(i1iIi14.Ilil(i30 + i31));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 16:
                        StringBuilder sb16 = this.f14992i11LL;
                        I1iIi i1iIi15 = this.f29755l1Lll;
                        int i32 = this.f14983iIl1il;
                        int i33 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i33;
                        sb16.append(i1iIi15.Ilil(i32 + i33));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 17:
                        StringBuilder sb17 = this.f14992i11LL;
                        I1iIi i1iIi16 = this.f29755l1Lll;
                        int i34 = this.f14983iIl1il;
                        int i35 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i35;
                        sb17.append(i1iIi16.Ilil(i34 + i35));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 18:
                        StringBuilder sb18 = this.f14992i11LL;
                        I1iIi i1iIi17 = this.f29755l1Lll;
                        int i36 = this.f14983iIl1il;
                        int i37 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i37;
                        sb18.append(i1iIi17.Ilil(i36 + i37));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 19:
                        StringBuilder sb19 = this.f14992i11LL;
                        I1iIi i1iIi18 = this.f29755l1Lll;
                        int i38 = this.f14983iIl1il;
                        int i39 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i39;
                        sb19.append(i1iIi18.Ilil(i38 + i39));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 20:
                        StringBuilder sb20 = this.f14992i11LL;
                        I1iIi i1iIi19 = this.f29755l1Lll;
                        int i40 = this.f14983iIl1il;
                        int i41 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i41;
                        sb20.append(i1iIi19.Ilil(i40 + i41));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 21:
                        StringBuilder sb21 = this.f14992i11LL;
                        I1iIi i1iIi20 = this.f29755l1Lll;
                        int i42 = this.f14983iIl1il;
                        int i43 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i43;
                        sb21.append(i1iIi20.Ilil(i42 + i43));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 22:
                        StringBuilder sb22 = this.f14992i11LL;
                        I1iIi i1iIi21 = this.f29755l1Lll;
                        int i44 = this.f14983iIl1il;
                        int i45 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i45;
                        sb22.append(i1iIi21.Ilil(i44 + i45));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 23:
                        StringBuilder sb23 = this.f14992i11LL;
                        I1iIi i1iIi22 = this.f29755l1Lll;
                        int i46 = this.f14983iIl1il;
                        int i47 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i47;
                        sb23.append(i1iIi22.Ilil(i46 + i47));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 24:
                        StringBuilder sb24 = this.f14992i11LL;
                        I1iIi i1iIi23 = this.f29755l1Lll;
                        int i48 = this.f14983iIl1il;
                        int i49 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i49;
                        sb24.append(i1iIi23.Ilil(i48 + i49));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 25:
                        StringBuilder sb25 = this.f14992i11LL;
                        I1iIi i1iIi24 = this.f29755l1Lll;
                        int i50 = this.f14983iIl1il;
                        int i51 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i51;
                        sb25.append(i1iIi24.Ilil(i50 + i51));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 26:
                        StringBuilder sb26 = this.f14992i11LL;
                        I1iIi i1iIi25 = this.f29755l1Lll;
                        int i52 = this.f14983iIl1il;
                        int i53 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i53;
                        sb26.append(i1iIi25.Ilil(i52 + i53));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 27:
                        StringBuilder sb27 = this.f14992i11LL;
                        I1iIi i1iIi26 = this.f29755l1Lll;
                        int i54 = this.f14983iIl1il;
                        int i55 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i55;
                        sb27.append(i1iIi26.Ilil(i54 + i55));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 28:
                        StringBuilder sb28 = this.f14992i11LL;
                        I1iIi i1iIi27 = this.f29755l1Lll;
                        int i56 = this.f14983iIl1il;
                        int i57 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i57;
                        sb28.append(i1iIi27.Ilil(i56 + i57));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 29:
                        StringBuilder sb29 = this.f14992i11LL;
                        I1iIi i1iIi28 = this.f29755l1Lll;
                        int i58 = this.f14983iIl1il;
                        int i59 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i59;
                        sb29.append(i1iIi28.Ilil(i58 + i59));
                        m9849ILl(ll1111iVar, m9843Ll1(ll1111iVar, 6), 2);
                        return;
                    case 30:
                        StringBuilder sb30 = this.f14992i11LL;
                        I1iIi i1iIi29 = this.f29755l1Lll;
                        int i60 = this.f14983iIl1il;
                        int i61 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i61;
                        sb30.append(i1iIi29.Ilil(i60 + i61));
                        m9849ILl(ll1111iVar, m9843Ll1(ll1111iVar, 4), 0);
                        return;
                    case 31:
                        StringBuilder sb31 = this.f14992i11LL;
                        I1iIi i1iIi30 = this.f29755l1Lll;
                        int i62 = this.f14983iIl1il;
                        int i63 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i63;
                        sb31.append(i1iIi30.Ilil(i62 + i63));
                        m9849ILl(ll1111iVar, m9843Ll1(ll1111iVar, 2), 0);
                        return;
                    case 32:
                        StringBuilder sb32 = this.f14992i11LL;
                        I1iIi i1iIi31 = this.f29755l1Lll;
                        int i64 = this.f14983iIl1il;
                        int i65 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i65;
                        sb32.append(i1iIi31.Ilil(i64 + i65));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 33:
                        StringBuilder sb33 = this.f14992i11LL;
                        I1iIi i1iIi32 = this.f29755l1Lll;
                        int i66 = this.f14983iIl1il;
                        int i67 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i67;
                        sb33.append(i1iIi32.Ilil(i66 + i67));
                        m9875lIiI(ll1111iVar, 7);
                        this.f14987ill = "comment";
                        return;
                    case 34:
                        StringBuilder sb34 = this.f14992i11LL;
                        I1iIi i1iIi33 = this.f29755l1Lll;
                        int i68 = this.f14983iIl1il;
                        int i69 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i69;
                        sb34.append(i1iIi33.Ilil(i68 + i69));
                        this.f14987ill = "-->";
                        m9875lIiI(ll1111iVar, 7);
                        return;
                    case 35:
                        StringBuilder sb35 = this.f14992i11LL;
                        I1iIi i1iIi34 = this.f29755l1Lll;
                        int i70 = this.f14983iIl1il;
                        int i71 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i71;
                        sb35.append(i1iIi34.Ilil(i70 + i71));
                        int iM9843Ll1 = m9843Ll1(ll1111iVar, 2);
                        m9849ILl(ll1111iVar, iM9843Ll1, 7);
                        this.f14987ill = iM9843Ll1 == 12 ? "noParse" : "noparse";
                        return;
                    case 36:
                        StringBuilder sb36 = this.f14992i11LL;
                        I1iIi i1iIi35 = this.f29755l1Lll;
                        int i72 = this.f14983iIl1il;
                        int i73 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i73;
                        sb36.append(i1iIi35.Ilil(i72 + i73));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 37:
                        StringBuilder sb37 = this.f14992i11LL;
                        I1iIi i1iIi36 = this.f29755l1Lll;
                        int i74 = this.f14983iIl1il;
                        int i75 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i75;
                        sb37.append(i1iIi36.Ilil(i74 + i75));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 38:
                        StringBuilder sb38 = this.f14992i11LL;
                        I1iIi i1iIi37 = this.f29755l1Lll;
                        int i76 = this.f14983iIl1il;
                        int i77 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i77;
                        sb38.append(i1iIi37.Ilil(i76 + i77));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 39:
                        StringBuilder sb39 = this.f14992i11LL;
                        I1iIi i1iIi38 = this.f29755l1Lll;
                        int i78 = this.f14983iIl1il;
                        int i79 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i79;
                        sb39.append(i1iIi38.Ilil(i78 + i79));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 40:
                        StringBuilder sb40 = this.f14992i11LL;
                        I1iIi i1iIi39 = this.f29755l1Lll;
                        int i80 = this.f14983iIl1il;
                        int i81 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i81;
                        sb40.append(i1iIi39.Ilil(i80 + i81));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 41:
                        StringBuilder sb41 = this.f14992i11LL;
                        I1iIi i1iIi40 = this.f29755l1Lll;
                        int i82 = this.f14983iIl1il;
                        int i83 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i83;
                        sb41.append(i1iIi40.Ilil(i82 + i83));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 42:
                        StringBuilder sb42 = this.f14992i11LL;
                        I1iIi i1iIi41 = this.f29755l1Lll;
                        int i84 = this.f14983iIl1il;
                        int i85 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i85;
                        sb42.append(i1iIi41.Ilil(i84 + i85));
                        m9849ILl(ll1111iVar, m9843Ll1(ll1111iVar, 3), 0);
                        return;
                    case 43:
                        StringBuilder sb43 = this.f14992i11LL;
                        I1iIi i1iIi42 = this.f29755l1Lll;
                        int i86 = this.f14983iIl1il;
                        int i87 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i87;
                        sb43.append(i1iIi42.Ilil(i86 + i87));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 44:
                        StringBuilder sb44 = this.f14992i11LL;
                        I1iIi i1iIi43 = this.f29755l1Lll;
                        int i88 = this.f14983iIl1il;
                        int i89 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i89;
                        sb44.append(i1iIi43.Ilil(i88 + i89));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 45:
                        StringBuilder sb45 = this.f14992i11LL;
                        I1iIi i1iIi44 = this.f29755l1Lll;
                        int i90 = this.f14983iIl1il;
                        int i91 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i91;
                        sb45.append(i1iIi44.Ilil(i90 + i91));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 46:
                        StringBuilder sb46 = this.f14992i11LL;
                        I1iIi i1iIi45 = this.f29755l1Lll;
                        int i92 = this.f14983iIl1il;
                        int i93 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i93;
                        sb46.append(i1iIi45.Ilil(i92 + i93));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 47:
                        StringBuilder sb47 = this.f14992i11LL;
                        I1iIi i1iIi46 = this.f29755l1Lll;
                        int i94 = this.f14983iIl1il;
                        int i95 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i95;
                        sb47.append(i1iIi46.Ilil(i94 + i95));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 48:
                        StringBuilder sb48 = this.f14992i11LL;
                        I1iIi i1iIi47 = this.f29755l1Lll;
                        int i96 = this.f14983iIl1il;
                        int i97 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i97;
                        sb48.append(i1iIi47.Ilil(i96 + i97));
                        m9849ILl(ll1111iVar, m9843Ll1(ll1111iVar, 6), 0);
                        return;
                    case 49:
                        StringBuilder sb49 = this.f14992i11LL;
                        I1iIi i1iIi48 = this.f29755l1Lll;
                        int i98 = this.f14983iIl1il;
                        int i99 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i99;
                        sb49.append(i1iIi48.Ilil(i98 + i99));
                        m9849ILl(ll1111iVar, m9843Ll1(ll1111iVar, 4), 0);
                        return;
                    case 50:
                        StringBuilder sb50 = this.f14992i11LL;
                        I1iIi i1iIi49 = this.f29755l1Lll;
                        int i100 = this.f14983iIl1il;
                        int i101 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i101;
                        sb50.append(i1iIi49.Ilil(i100 + i101));
                        m9849ILl(ll1111iVar, m9843Ll1(ll1111iVar, 2), 0);
                        return;
                    case 51:
                        StringBuilder sb51 = this.f14992i11LL;
                        I1iIi i1iIi50 = this.f29755l1Lll;
                        int i102 = this.f14983iIl1il;
                        int i103 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i103;
                        sb51.append(i1iIi50.Ilil(i102 + i103));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 52:
                        StringBuilder sb52 = this.f14992i11LL;
                        I1iIi i1iIi51 = this.f29755l1Lll;
                        int i104 = this.f14983iIl1il;
                        int i105 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i105;
                        sb52.append(i1iIi51.Ilil(i104 + i105));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 53:
                        StringBuilder sb53 = this.f14992i11LL;
                        I1iIi i1iIi52 = this.f29755l1Lll;
                        int i106 = this.f14983iIl1il;
                        int i107 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i107;
                        sb53.append(i1iIi52.Ilil(i106 + i107));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 54:
                        StringBuilder sb54 = this.f14992i11LL;
                        I1iIi i1iIi53 = this.f29755l1Lll;
                        int i108 = this.f14983iIl1il;
                        int i109 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i109;
                        sb54.append(i1iIi53.Ilil(i108 + i109));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 55:
                        StringBuilder sb55 = this.f14992i11LL;
                        I1iIi i1iIi54 = this.f29755l1Lll;
                        int i110 = this.f14983iIl1il;
                        int i111 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i111;
                        sb55.append(i1iIi54.Ilil(i110 + i111));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 56:
                        StringBuilder sb56 = this.f14992i11LL;
                        I1iIi i1iIi55 = this.f29755l1Lll;
                        int i112 = this.f14983iIl1il;
                        int i113 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i113;
                        sb56.append(i1iIi55.Ilil(i112 + i113));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 57:
                        StringBuilder sb57 = this.f14992i11LL;
                        I1iIi i1iIi56 = this.f29755l1Lll;
                        int i114 = this.f14983iIl1il;
                        int i115 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i115;
                        sb57.append(i1iIi56.Ilil(i114 + i115));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 58:
                        StringBuilder sb58 = this.f14992i11LL;
                        I1iIi i1iIi57 = this.f29755l1Lll;
                        int i116 = this.f14983iIl1il;
                        int i117 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i117;
                        sb58.append(i1iIi57.Ilil(i116 + i117));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 59:
                        StringBuilder sb59 = this.f14992i11LL;
                        I1iIi i1iIi58 = this.f29755l1Lll;
                        int i118 = this.f14983iIl1il;
                        int i119 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i119;
                        sb59.append(i1iIi58.Ilil(i118 + i119));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 60:
                        StringBuilder sb60 = this.f14992i11LL;
                        I1iIi i1iIi59 = this.f29755l1Lll;
                        int i120 = this.f14983iIl1il;
                        int i121 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i121;
                        sb60.append(i1iIi59.Ilil(i120 + i121));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 61:
                        StringBuilder sb61 = this.f14992i11LL;
                        I1iIi i1iIi60 = this.f29755l1Lll;
                        int i122 = this.f14983iIl1il;
                        int i123 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i123;
                        sb61.append(i1iIi60.Ilil(i122 + i123));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 62:
                        StringBuilder sb62 = this.f14992i11LL;
                        I1iIi i1iIi61 = this.f29755l1Lll;
                        int i124 = this.f14983iIl1il;
                        int i125 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i125;
                        sb62.append(i1iIi61.Ilil(i124 + i125));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 63:
                        StringBuilder sb63 = this.f14992i11LL;
                        I1iIi i1iIi62 = this.f29755l1Lll;
                        int i126 = this.f14983iIl1il;
                        int i127 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i127;
                        sb63.append(i1iIi62.Ilil(i126 + i127));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 64:
                        StringBuilder sb64 = this.f14992i11LL;
                        I1iIi i1iIi63 = this.f29755l1Lll;
                        int i128 = this.f14983iIl1il;
                        int i129 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i129;
                        sb64.append(i1iIi63.Ilil(i128 + i129));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 65:
                        StringBuilder sb65 = this.f14992i11LL;
                        I1iIi i1iIi64 = this.f29755l1Lll;
                        int i130 = this.f14983iIl1il;
                        int i131 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i131;
                        sb65.append(i1iIi64.Ilil(i130 + i131));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 66:
                        StringBuilder sb66 = this.f14992i11LL;
                        I1iIi i1iIi65 = this.f29755l1Lll;
                        int i132 = this.f14983iIl1il;
                        int i133 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i133;
                        sb66.append(i1iIi65.Ilil(i132 + i133));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 67:
                        StringBuilder sb67 = this.f14992i11LL;
                        I1iIi i1iIi66 = this.f29755l1Lll;
                        int i134 = this.f14983iIl1il;
                        int i135 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i135;
                        sb67.append(i1iIi66.Ilil(i134 + i135));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 68:
                        StringBuilder sb68 = this.f14992i11LL;
                        I1iIi i1iIi67 = this.f29755l1Lll;
                        int i136 = this.f14983iIl1il;
                        int i137 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i137;
                        sb68.append(i1iIi67.Ilil(i136 + i137));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 69:
                        StringBuilder sb69 = this.f14992i11LL;
                        I1iIi i1iIi68 = this.f29755l1Lll;
                        int i138 = this.f14983iIl1il;
                        int i139 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i139;
                        sb69.append(i1iIi68.Ilil(i138 + i139));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 70:
                        StringBuilder sb70 = this.f14992i11LL;
                        I1iIi i1iIi69 = this.f29755l1Lll;
                        int i140 = this.f14983iIl1il;
                        int i141 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i141;
                        sb70.append(i1iIi69.Ilil(i140 + i141));
                        m9875lIiI(ll1111iVar, 2);
                        return;
                    case 71:
                        StringBuilder sb71 = this.f14992i11LL;
                        I1iIi i1iIi70 = this.f29755l1Lll;
                        int i142 = this.f14983iIl1il;
                        int i143 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i143;
                        sb71.append(i1iIi70.Ilil(i142 + i143));
                        m9875lIiI(ll1111iVar, 0);
                        return;
                    case 72:
                        StringBuilder sb72 = this.f14992i11LL;
                        I1iIi i1iIi71 = this.f29755l1Lll;
                        int i144 = this.f14983iIl1il;
                        int i145 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i145;
                        sb72.append(i1iIi71.Ilil(i144 + i145));
                        m9849ILl(ll1111iVar, m9843Ll1(ll1111iVar, 2), 0);
                        return;
                    case 73:
                        StringBuilder sb73 = this.f14992i11LL;
                        I1iIi i1iIi72 = this.f29755l1Lll;
                        int i146 = this.f14983iIl1il;
                        int i147 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i147;
                        sb73.append(i1iIi72.Ilil(i146 + i147));
                        m9849ILl(ll1111iVar, m9843Ll1(ll1111iVar, 2), 0);
                        return;
                    case 74:
                        StringBuilder sb74 = this.f14992i11LL;
                        I1iIi i1iIi73 = this.f29755l1Lll;
                        int i148 = this.f14983iIl1il;
                        int i149 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i149;
                        sb74.append(i1iIi73.Ilil(i148 + i149));
                        m98821iIl(ll1111iVar);
                        return;
                    case 75:
                        StringBuilder sb75 = this.f14992i11LL;
                        I1iIi i1iIi74 = this.f29755l1Lll;
                        int i150 = this.f14983iIl1il;
                        int i151 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i151;
                        sb75.append(i1iIi74.Ilil(i150 + i151));
                        LII(ll1111iVar);
                        return;
                    case 76:
                        StringBuilder sb76 = this.f14992i11LL;
                        I1iIi i1iIi75 = this.f29755l1Lll;
                        int i152 = this.f14983iIl1il;
                        int i153 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i153;
                        sb76.append(i1iIi75.Ilil(i152 + i153));
                        m9861L11I(ll1111iVar);
                        return;
                    case 77:
                        StringBuilder sb77 = this.f14992i11LL;
                        I1iIi i1iIi76 = this.f29755l1Lll;
                        int i154 = this.f14983iIl1il;
                        int i155 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i155;
                        sb77.append(i1iIi76.Ilil(i154 + i155));
                        m9861L11I(ll1111iVar);
                        return;
                    case 78:
                        StringBuilder sb78 = this.f14992i11LL;
                        I1iIi i1iIi77 = this.f29755l1Lll;
                        int i156 = this.f14983iIl1il;
                        int i157 = this.f29747L1iI1 + 1;
                        this.f29748LI11 = i157;
                        sb78.append(i1iIi77.Ilil(i156 + i157));
                        if (!this.f14990li11 && this.f14981LlLiLL < IIiI.f29787ILil) {
                            ll1111iVar.f14875ill = 80;
                            return;
                        }
                        char cCharAt3 = ll1111iVar.f14876lliiI1.charAt(0);
                        if (!this.f14990li11 && this.f14976ILLIi) {
                            this.f14974I1L11L = cCharAt3 == '[';
                            this.f14990li11 = true;
                        }
                        if (cCharAt3 == '<' && this.f14974I1L11L) {
                            ll1111iVar.f14875ill = 80;
                            return;
                        }
                        if (cCharAt3 == '[' && !this.f14974I1L11L) {
                            ll1111iVar.f14875ill = 80;
                            return;
                        }
                        if (this.f14982iI1iI) {
                            String str4 = ll1111iVar.f14876lliiI1;
                            String strSubstring = str4.substring(str4.indexOf(35) + 1);
                            if (iLLlI.f29580IL1Iii.contains(strSubstring)) {
                                throw new TokenMgrError("#" + strSubstring + " is an existing directive, but the tag is malformed.  (See FreeMarker Manual / Directive Reference.)", 0, ll1111iVar.f14877, ll1111iVar.f14873L11 + 1, ll1111iVar.f14874LlIl, ll1111iVar.f14872IIiI);
                            }
                            if (strSubstring.equals("set") || strSubstring.equals("var")) {
                                str = "Use #assign or #local or #global, depending on the intented scope (#assign is template-scope). (If you have seen this directive in use elsewhere, this was a planned directive, so maybe you need to upgrade FreeMarker.)";
                            } else if (strSubstring.equals("else_if") || strSubstring.equals("elif")) {
                                str = "Use #elseif.";
                            } else if (strSubstring.equals("no_escape")) {
                                str = "Use #noescape instead.";
                            } else if (strSubstring.equals(TJAdUnitConstants.String.METHOD)) {
                                str = "Use #function instead.";
                            } else if (strSubstring.equals("head") || strSubstring.equals("template") || strSubstring.equals("fm")) {
                                str = "You may meant #ftl.";
                            } else if (strSubstring.equals("try") || strSubstring.equals("atempt")) {
                                str = "You may meant #attempt.";
                            } else if (strSubstring.equals("for") || strSubstring.equals("each") || strSubstring.equals("iterate") || strSubstring.equals("iterator")) {
                                str = "You may meant #list (http://freemarker.org/docs/ref_directive_list.html).";
                            } else if (strSubstring.equals("prefix")) {
                                str = "You may meant #import. (If you have seen this directive in use elsewhere, this was a planned directive, so maybe you need to upgrade FreeMarker.)";
                            } else if (strSubstring.equals(LandscapeVideoActivity.EXTRA_ITEM) || strSubstring.equals("row") || strSubstring.equals("rows")) {
                                str = "You may meant #items.";
                            } else if (strSubstring.equals("separator") || strSubstring.equals("separate") || strSubstring.equals("separ")) {
                                str = "You may meant #sep.";
                            } else {
                                str = "Help (latest version): http://freemarker.org/docs/ref_directive_alphaidx.html; you're using FreeMarker " + freemarker.template.I1I.m9904il1L() + mo.ono;
                            }
                            StringBuilder sb79 = new StringBuilder();
                            sb79.append("Unknown directive: #");
                            sb79.append(strSubstring);
                            sb79.append(str != null ? ". " + str : "");
                            throw new TokenMgrError(sb79.toString(), 0, ll1111iVar.f14877, ll1111iVar.f14873L11 + 1, ll1111iVar.f14874LlIl, ll1111iVar.f14872IIiI);
                        }
                        return;
                    default:
                        switch (i) {
                            case 82:
                                StringBuilder sb80 = this.f14992i11LL;
                                String[] strArr2 = f14957IL11L;
                                sb80.append(strArr2[82]);
                                this.f29748LI11 = strArr2[82].length();
                                m9877l(ll1111iVar);
                                return;
                            case 83:
                                StringBuilder sb81 = this.f14992i11LL;
                                String[] strArr3 = f14957IL11L;
                                sb81.append(strArr3[83]);
                                this.f29748LI11 = strArr3[83].length();
                                m9877l(ll1111iVar);
                                return;
                            case 84:
                                StringBuilder sb82 = this.f14992i11LL;
                                String[] strArr4 = f14957IL11L;
                                sb82.append(strArr4[84]);
                                this.f29748LI11 = strArr4[84].length();
                                m9877l(ll1111iVar);
                                return;
                            default:
                                switch (i) {
                                    case OMSDK_JS_WRITE_FAILED_VALUE:
                                        StringBuilder sb83 = this.f14992i11LL;
                                        String[] strArr5 = f14957IL11L;
                                        sb83.append(strArr5[133]);
                                        this.f29748LI11 = strArr5[133].length();
                                        this.f14989lliiI1++;
                                        return;
                                    case 134:
                                        StringBuilder sb84 = this.f14992i11LL;
                                        String[] strArr6 = f14957IL11L;
                                        sb84.append(strArr6[134]);
                                        this.f29748LI11 = strArr6[134].length();
                                        int i158 = this.f14989lliiI1;
                                        if (i158 > 0) {
                                            this.f14989lliiI1 = i158 - 1;
                                            return;
                                        }
                                        int i159 = this.f29751i1;
                                        if (i159 == 22 && this.f14978L11 != -1) {
                                            m9853IiL(ll1111iVar);
                                            return;
                                        }
                                        if ((!this.f14974I1L11L && (this.f14981LlLiLL >= IIiI.f29786ILL || i159 == 22)) || this.f14978L11 != -1) {
                                            throw m9872iILiiLl(ll1111iVar);
                                        }
                                        ll1111iVar.f14875ill = 148;
                                        if (this.f29749LLL) {
                                            m9866iILLL1();
                                            this.f29749LLL = false;
                                        }
                                        I1I(0);
                                        return;
                                    case 135:
                                        StringBuilder sb85 = this.f14992i11LL;
                                        String[] strArr7 = f14957IL11L;
                                        sb85.append(strArr7[135]);
                                        this.f29748LI11 = strArr7[135].length();
                                        int i160 = this.f14975IIiI + 1;
                                        this.f14975IIiI = i160;
                                        if (i160 == 1) {
                                            I1I(3);
                                            return;
                                        }
                                        return;
                                    case 136:
                                        StringBuilder sb86 = this.f14992i11LL;
                                        String[] strArr8 = f14957IL11L;
                                        sb86.append(strArr8[136]);
                                        this.f29748LI11 = strArr8[136].length();
                                        int i161 = this.f14975IIiI - 1;
                                        this.f14975IIiI = i161;
                                        if (i161 == 0) {
                                            if (this.f29753iIilII1) {
                                                I1I(4);
                                                return;
                                            } else {
                                                I1I(2);
                                                return;
                                            }
                                        }
                                        return;
                                    case TPAT_RETRY_FAILED_VALUE:
                                        StringBuilder sb87 = this.f14992i11LL;
                                        String[] strArr9 = f14957IL11L;
                                        sb87.append(strArr9[137]);
                                        this.f29748LI11 = strArr9[137].length();
                                        this.f14980LlIl++;
                                        return;
                                    case 138:
                                        StringBuilder sb88 = this.f14992i11LL;
                                        String[] strArr10 = f14957IL11L;
                                        sb88.append(strArr10[138]);
                                        this.f29748LI11 = strArr10[138].length();
                                        int i162 = this.f14980LlIl;
                                        if (i162 > 0) {
                                            this.f14980LlIl = i162 - 1;
                                            return;
                                        } else {
                                            if (this.f29751i1 == 22 || this.f14978L11 == -1) {
                                                throw m9872iILiiLl(ll1111iVar);
                                            }
                                            m9853IiL(ll1111iVar);
                                            return;
                                        }
                                    default:
                                        return;
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final int m9854L11(long j, long j2) {
        long j3;
        long j4;
        C3333lL1 c3333lL1;
        long j5;
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 == '*') {
                j3 = j;
                j4 = j2;
                c3333lL1 = this;
                if ((576460752303423488L & j3) != 0) {
                    return m9864iIl1il(1, 123);
                }
            } else if (cM9461Ll1 == '+') {
                j3 = j;
                j4 = j2;
                c3333lL1 = this;
                if ((562949953421312L & j3) != 0) {
                    return m9864iIl1il(1, 113);
                }
            } else if (cM9461Ll1 == '-') {
                j3 = j;
                j4 = j2;
                c3333lL1 = this;
                if ((FileUtils.ONE_PB & j3) != 0) {
                    return m9864iIl1il(1, 114);
                }
            } else {
                if (cM9461Ll1 == '.') {
                    if ((68719476736L & j) != 0) {
                        this.f29756lL = 100;
                        this.f29747L1iI1 = 1;
                    }
                    return LLL(j, 1152921779484753920L, j2, 0L);
                }
                if (cM9461Ll1 == '=') {
                    j3 = j;
                    j4 = j2;
                    c3333lL1 = this;
                    if ((4398046511104L & j3) != 0) {
                        return m9864iIl1il(1, 106);
                    }
                    if ((8796093022208L & j3) != 0) {
                        return m9864iIl1il(1, 107);
                    }
                    if ((17592186044416L & j3) != 0) {
                        return m9864iIl1il(1, 108);
                    }
                    if ((35184372088832L & j3) != 0) {
                        return m9864iIl1il(1, 109);
                    }
                    if ((70368744177664L & j3) != 0) {
                        return m9864iIl1il(1, 110);
                    }
                    if ((140737488355328L & j3) != 0) {
                        return m9864iIl1il(1, 111);
                    }
                    if ((281474976710656L & j3) != 0) {
                        return m9864iIl1il(1, 112);
                    }
                } else {
                    if (cM9461Ll1 != '?') {
                        if (cM9461Ll1 == 'a') {
                            return LLL(j, 2147483648L, j2, 0L);
                        }
                        if (cM9461Ll1 == 'n') {
                            j5 = j;
                            j4 = j2;
                            if ((2048 & j4) != 0) {
                                return m9868iiIIi11(1, TsExtractor.TS_STREAM_TYPE_DTS_UHD, 104);
                            }
                            c3333lL1 = this;
                        } else {
                            if (cM9461Ll1 == 'r') {
                                return LLL(j, 4294967296L, j2, 0L);
                            }
                            if (cM9461Ll1 == 's') {
                                return (4096 & j2) != 0 ? m9868iiIIi11(1, 140, 104) : LLL(j, 0L, j2, 8192L);
                            }
                            c3333lL1 = this;
                            j5 = j;
                            j4 = j2;
                        }
                        return c3333lL1.I1IILIIL(0, 0L, j5, j4);
                    }
                    j3 = j;
                    j4 = j2;
                    c3333lL1 = this;
                    if ((FileUtils.ONE_TB & j3) != 0) {
                        return m9864iIl1il(1, 104);
                    }
                }
            }
            j5 = j3;
            return c3333lL1.I1IILIIL(0, 0L, j5, j4);
        } catch (IOException unused) {
            Liil1L1l(0, 0L, j, j2);
            return 1;
        }
    }

    public final int LI11(int i, long j, long j2) {
        if (i != 0) {
            return -1;
        }
        if ((1048576 & j2) != 0) {
            this.f29756lL = 81;
            return 697;
        }
        if ((j2 & 786432) != 0) {
            this.f29756lL = 81;
        }
        return -1;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final int m9857LIll() {
        return m9855L111(0, 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x025d, code lost:
    
        if (r4 > 94) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x025f, code lost:
    
        r2 = 94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x028e, code lost:
    
        if (r4 > 94) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0079, code lost:
    
        if (r4 > 119) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007b, code lost:
    
        r2 = 119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0094, code lost:
    
        if (r4 > 119) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x043c A[LOOP:1: B:9:0x003c->B:298:0x043c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:587:0x09cb  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x09de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:597:0x09e9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0439 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int LL1IL(int r36, int r37) {
        /*
            Method dump skipped, instruction units count: 2908
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3333lL1.LL1IL(int, int):int");
    }

    public final int LiL1(int i, long j, long j2) {
        if (i == 0 && (j2 & 1835008) != 0) {
            this.f29756lL = 81;
        }
        return -1;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final int m9858LlIl(long j, long j2) {
        long j3;
        long j4;
        C3333lL1 c3333lL1;
        long j5;
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 == '*') {
                j3 = j;
                j4 = j2;
                c3333lL1 = this;
                if ((576460752303423488L & j3) != 0) {
                    return m9864iIl1il(1, 123);
                }
            } else if (cM9461Ll1 == '+') {
                j3 = j;
                j4 = j2;
                c3333lL1 = this;
                if ((562949953421312L & j3) != 0) {
                    return m9864iIl1il(1, 113);
                }
            } else if (cM9461Ll1 == '-') {
                j3 = j;
                j4 = j2;
                c3333lL1 = this;
                if ((FileUtils.ONE_PB & j3) != 0) {
                    return m9864iIl1il(1, 114);
                }
            } else {
                if (cM9461Ll1 == '.') {
                    if ((68719476736L & j) != 0) {
                        this.f29756lL = 100;
                        this.f29747L1iI1 = 1;
                    }
                    return m9863iI1iI(j, 1152921779484753920L, j2, 0L);
                }
                if (cM9461Ll1 == '=') {
                    j3 = j;
                    j4 = j2;
                    c3333lL1 = this;
                    if ((4398046511104L & j3) != 0) {
                        return m9864iIl1il(1, 106);
                    }
                    if ((8796093022208L & j3) != 0) {
                        return m9864iIl1il(1, 107);
                    }
                    if ((17592186044416L & j3) != 0) {
                        return m9864iIl1il(1, 108);
                    }
                    if ((35184372088832L & j3) != 0) {
                        return m9864iIl1il(1, 109);
                    }
                    if ((70368744177664L & j3) != 0) {
                        return m9864iIl1il(1, 110);
                    }
                    if ((140737488355328L & j3) != 0) {
                        return m9864iIl1il(1, 111);
                    }
                    if ((281474976710656L & j3) != 0) {
                        return m9864iIl1il(1, 112);
                    }
                    if ((8388608 & j4) != 0) {
                        return m9864iIl1il(1, 151);
                    }
                } else {
                    if (cM9461Ll1 != '?') {
                        if (cM9461Ll1 == 'a') {
                            return m9863iI1iI(j, 2147483648L, j2, 0L);
                        }
                        if (cM9461Ll1 == 'n') {
                            j5 = j;
                            j4 = j2;
                            if ((2048 & j4) != 0) {
                                return m9867iILilI(1, TsExtractor.TS_STREAM_TYPE_DTS_UHD, 101);
                            }
                            c3333lL1 = this;
                        } else {
                            if (cM9461Ll1 == 'r') {
                                return m9863iI1iI(j, 4294967296L, j2, 0L);
                            }
                            if (cM9461Ll1 == 's') {
                                return (4096 & j2) != 0 ? m9867iILilI(1, 140, 101) : m9863iI1iI(j, 0L, j2, 8192L);
                            }
                            c3333lL1 = this;
                            j5 = j;
                            j4 = j2;
                        }
                        return c3333lL1.ill1LI1l(0, 0L, j5, j4);
                    }
                    j3 = j;
                    j4 = j2;
                    c3333lL1 = this;
                    if ((FileUtils.ONE_TB & j3) != 0) {
                        return m9864iIl1il(1, 104);
                    }
                }
            }
            j5 = j3;
            return c3333lL1.ill1LI1l(0, 0L, j5, j4);
        } catch (IOException unused) {
            LL(0, 0L, j, j2);
            return 1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x06ce A[PHI: r4 r13
  0x06ce: PHI (r4v29 int) = 
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v13 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v14 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v17 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v18 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
  (r4v8 int)
 binds: [B:506:0x084e, B:507:0x0850, B:503:0x083a, B:504:0x083c, B:500:0x0828, B:501:0x082a, B:497:0x081b, B:498:0x081d, B:494:0x0801, B:495:0x0803, B:491:0x07eb, B:492:0x07ed, B:488:0x07d7, B:489:0x07d9, B:485:0x07c5, B:486:0x07c7, B:482:0x07b8, B:483:0x07ba, B:479:0x079e, B:480:0x07a0, B:476:0x0788, B:477:0x078a, B:474:0x0777, B:473:0x076c, B:469:0x0762, B:471:0x0766, B:472:0x0768, B:466:0x074e, B:467:0x0750, B:460:0x073d, B:464:0x0744, B:451:0x0716, B:448:0x0705, B:449:0x0707, B:445:0x06f7, B:446:0x06f9, B:440:0x06ea, B:442:0x06ee, B:443:0x06f0, B:437:0x06d7, B:438:0x06d9, B:431:0x06c6, B:433:0x06ca, B:434:0x06cc, B:428:0x06b3, B:429:0x06b5, B:418:0x0689, B:413:0x067a, B:414:0x067c, B:410:0x066e, B:411:0x0670, B:396:0x0634, B:385:0x0610, B:369:0x05c1, B:363:0x059d, B:357:0x0579, B:351:0x0557, B:315:0x04b0] A[DONT_GENERATE, DONT_INLINE]
  0x06ce: PHI (r13v78 char) = 
  (r13v3 char)
  (r13v3 char)
  (r13v4 char)
  (r13v4 char)
  (r13v5 char)
  (r13v5 char)
  (r13v6 char)
  (r13v6 char)
  (r13v7 char)
  (r13v7 char)
  (r13v8 char)
  (r13v8 char)
  (r13v9 char)
  (r13v9 char)
  (r13v10 char)
  (r13v10 char)
  (r13v11 char)
  (r13v11 char)
  (r13v12 char)
  (r13v12 char)
  (r13v13 char)
  (r13v13 char)
  (r13v14 char)
  (r13v15 char)
  (r13v16 char)
  (r13v16 char)
  (r13v16 char)
  (r13v17 char)
  (r13v17 char)
  (r13v18 char)
  (r13v18 char)
  (r13v19 char)
  (r13v20 char)
  (r13v20 char)
  (r13v21 char)
  (r13v21 char)
  (r13v22 char)
  (r13v22 char)
  (r13v22 char)
  (r13v23 char)
  (r13v23 char)
  (r13v24 char)
  (r13v24 char)
  (r13v24 char)
  (r13v25 char)
  (r13v25 char)
  (r13v28 char)
  (r13v29 char)
  (r13v29 char)
  (r13v30 char)
  (r13v30 char)
  (r13v34 char)
  (r13v35 char)
  (r13v43 char)
  (r13v49 char)
  (r13v55 char)
  (r13v60 char)
  (r13v79 char)
 binds: [B:506:0x084e, B:507:0x0850, B:503:0x083a, B:504:0x083c, B:500:0x0828, B:501:0x082a, B:497:0x081b, B:498:0x081d, B:494:0x0801, B:495:0x0803, B:491:0x07eb, B:492:0x07ed, B:488:0x07d7, B:489:0x07d9, B:485:0x07c5, B:486:0x07c7, B:482:0x07b8, B:483:0x07ba, B:479:0x079e, B:480:0x07a0, B:476:0x0788, B:477:0x078a, B:474:0x0777, B:473:0x076c, B:469:0x0762, B:471:0x0766, B:472:0x0768, B:466:0x074e, B:467:0x0750, B:460:0x073d, B:464:0x0744, B:451:0x0716, B:448:0x0705, B:449:0x0707, B:445:0x06f7, B:446:0x06f9, B:440:0x06ea, B:442:0x06ee, B:443:0x06f0, B:437:0x06d7, B:438:0x06d9, B:431:0x06c6, B:433:0x06ca, B:434:0x06cc, B:428:0x06b3, B:429:0x06b5, B:418:0x0689, B:413:0x067a, B:414:0x067c, B:410:0x066e, B:411:0x0670, B:396:0x0634, B:385:0x0610, B:369:0x05c1, B:363:0x059d, B:357:0x0579, B:351:0x0557, B:315:0x04b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:591:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x09c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:601:0x09cc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:724:0x0495 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017e  */
    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m9862LlLLL(int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 2944
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3333lL1.m9862LlLLL(int, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
    
        r0 = r0 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
    
        if (r5.f29755l1Lll.m9461Ll1() == '\n') goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        r5.f29755l1Lll.m9463iILLL1(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0030, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m9866iILLL1() {
        /*
            r5 = this;
            r0 = 0
        L1:
            freemarker.core.I1iIi r1 = r5.f29755l1Lll     // Catch: java.io.IOException -> L33
            char r1 = r1.m9461Ll1()     // Catch: java.io.IOException -> L33
            int r2 = r0 + 1
            boolean r3 = java.lang.Character.isWhitespace(r1)     // Catch: java.io.IOException -> L15
            if (r3 != 0) goto L17
            freemarker.core.I1iIi r0 = r5.f29755l1Lll     // Catch: java.io.IOException -> L15
            r0.m9463iILLL1(r2)     // Catch: java.io.IOException -> L15
            return
        L15:
            r0 = r2
            goto L33
        L17:
            r3 = 13
            r4 = 10
            if (r1 != r3) goto L2e
            freemarker.core.I1iIi r1 = r5.f29755l1Lll     // Catch: java.io.IOException -> L15
            char r1 = r1.m9461Ll1()     // Catch: java.io.IOException -> L15
            int r0 = r0 + 2
            if (r1 == r4) goto L30
            freemarker.core.I1iIi r1 = r5.f29755l1Lll     // Catch: java.io.IOException -> L33
            r2 = 1
            r1.m9463iILLL1(r2)     // Catch: java.io.IOException -> L33
            return
        L2e:
            if (r1 != r4) goto L31
        L30:
            return
        L31:
            r0 = r2
            goto L1
        L33:
            freemarker.core.I1iIi r1 = r5.f29755l1Lll
            r1.m9463iILLL1(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3333lL1.m9866iILLL1():void");
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int m9870ill(long j) {
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 != '=') {
                if (cM9461Ll1 == '{') {
                    if ((262144 & j) != 0) {
                        return m9864iIl1il(1, 82);
                    }
                    if ((524288 & j) != 0) {
                        return m9864iIl1il(1, 83);
                    }
                }
            } else if ((1048576 & j) != 0) {
                return m9864iIl1il(1, 84);
            }
            return lL(0, 0L, j);
        } catch (IOException unused) {
            LI11(0, 0L, j);
            return 1;
        }
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final int m9879lliiI1(long j, long j2) {
        long j3;
        long j4;
        C3333lL1 c3333lL1;
        long j5;
        long j6;
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 == '*') {
                j3 = j;
                j4 = j2;
                c3333lL1 = this;
                if ((576460752303423488L & j3) != 0) {
                    return m9864iIl1il(1, 123);
                }
            } else if (cM9461Ll1 == '+') {
                j3 = j;
                j4 = j2;
                c3333lL1 = this;
                if ((562949953421312L & j3) != 0) {
                    return m9864iIl1il(1, 113);
                }
            } else if (cM9461Ll1 == '-') {
                j3 = j;
                j4 = j2;
                c3333lL1 = this;
                if ((FileUtils.ONE_PB & j3) != 0) {
                    return m9864iIl1il(1, 114);
                }
            } else {
                if (cM9461Ll1 == '.') {
                    if ((68719476736L & j) != 0) {
                        this.f29756lL = 100;
                        this.f29747L1iI1 = 1;
                    }
                    return m9848ILLIi(j, 1152921779484753920L, j2, 0L);
                }
                if (cM9461Ll1 == '=') {
                    j3 = j;
                    j6 = j2;
                    c3333lL1 = this;
                    if ((4398046511104L & j3) != 0) {
                        return m9864iIl1il(1, 106);
                    }
                    if ((8796093022208L & j3) != 0) {
                        return m9864iIl1il(1, 107);
                    }
                    if ((17592186044416L & j3) != 0) {
                        return m9864iIl1il(1, 108);
                    }
                    if ((35184372088832L & j3) != 0) {
                        return m9864iIl1il(1, 109);
                    }
                    if ((70368744177664L & j3) != 0) {
                        return m9864iIl1il(1, 110);
                    }
                    if ((140737488355328L & j3) != 0) {
                        return m9864iIl1il(1, 111);
                    }
                    if ((281474976710656L & j3) != 0) {
                        return m9864iIl1il(1, 112);
                    }
                } else if (cM9461Ll1 == '?') {
                    j3 = j;
                    j6 = j2;
                    c3333lL1 = this;
                    if ((FileUtils.ONE_TB & j3) != 0) {
                        return m9864iIl1il(1, 104);
                    }
                } else {
                    if (cM9461Ll1 == 'a') {
                        return m9848ILLIi(j, 2147483648L, j2, 0L);
                    }
                    if (cM9461Ll1 != 'n') {
                        if (cM9461Ll1 == 'r') {
                            return m9848ILLIi(j, 4294967296L, j2, 0L);
                        }
                        if (cM9461Ll1 == 's') {
                            return (4096 & j2) != 0 ? L1iI1(1, 140, 100) : m9848ILLIi(j, 0L, j2, 8192L);
                        }
                        c3333lL1 = this;
                        j5 = j;
                        j4 = j2;
                        return c3333lL1.m9884i11LL(0, 0L, j5, j4);
                    }
                    j3 = j;
                    j4 = j2;
                    c3333lL1 = this;
                    if ((2048 & j4) != 0) {
                        return L1iI1(1, TsExtractor.TS_STREAM_TYPE_DTS_UHD, 100);
                    }
                }
                j4 = j6;
            }
            j5 = j3;
            return c3333lL1.m9884i11LL(0, 0L, j5, j4);
        } catch (IOException unused) {
            m9865iI1LI(0, 0L, j, j2);
            return 1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0170, code lost:
    
        if (r5 > 101) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0172, code lost:
    
        r5 = 101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x01dc, code lost:
    
        if (r5 > 127) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0203, code lost:
    
        if (r5 > 115) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0205, code lost:
    
        r5 = 115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0211, code lost:
    
        if (r5 > 94) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0213, code lost:
    
        r5 = 94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0242, code lost:
    
        if (r5 > 94) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0284, code lost:
    
        if (r5 > 93) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0286, code lost:
    
        r5 = 93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02d8, code lost:
    
        if (r5 > 93) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x034d, code lost:
    
        if (r5 > 143) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0436, code lost:
    
        if (r5 > 115) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007d, code lost:
    
        if (r5 > 119) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007f, code lost:
    
        r5 = 119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0098, code lost:
    
        if (r5 > 119) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b1, code lost:
    
        if (r5 > 143) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b3, code lost:
    
        r5 = 143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e9, code lost:
    
        if (r5 > 127) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00eb, code lost:
    
        r5 = 127;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x006e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x09b5  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x09c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:603:0x09d3 A[SYNTHETIC] */
    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m98911(int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 2886
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3333lL1.m98911(int, int):int");
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final int m9892(long j) {
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 != '=') {
                if (cM9461Ll1 == '{') {
                    if ((262144 & j) != 0) {
                        return m9864iIl1il(1, 82);
                    }
                    if ((524288 & j) != 0) {
                        return m9864iIl1il(1, 83);
                    }
                }
            } else if ((1048576 & j) != 0) {
                return m9864iIl1il(1, 84);
            }
            return l1Lll(0, 0L, j);
        } catch (IOException unused) {
            LiL1(0, 0L, j);
            return 1;
        }
    }

    public static char ILL(ll1111i ll1111iVar, int i) {
        String str = ll1111iVar.f14876lliiI1;
        int i2 = 0;
        while (true) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '<' && cCharAt != '[' && cCharAt != '/' && cCharAt != '#') {
                return str.charAt(i2 + i);
            }
            i2++;
        }
    }

    public final int I1(int i, int i2, int i3) {
        this.f29756lL = i2;
        this.f29747L1iI1 = i;
        try {
            this.f29750LiL1 = this.f29755l1Lll.m9461Ll1();
            return m9862LlLLL(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    public void I1I(int i) {
        if (i < 8 && i >= 0) {
            this.f14985iiIIi11 = i;
            return;
        }
        throw new TokenMgrError("Error: Ignoring invalid lexical state : " + i + ". State unchanged.", 2);
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final int m9846I1L11L(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return m9874lIIiIlL(0, 0L, j, j3);
        }
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 != '*') {
                if (cM9461Ll1 != '.') {
                    if (cM9461Ll1 == 'i') {
                        return i1(j5, 0L, j6, 8192L);
                    }
                    if (cM9461Ll1 == 'l') {
                        return i1(j5, 2147483648L, j6, 0L);
                    }
                    if (cM9461Ll1 == 'u') {
                        return i1(j5, 4294967296L, j6, 0L);
                    }
                } else if ((1152921504606846976L & j5) != 0) {
                    return m9864iIl1il(2, 124);
                }
            } else if ((274877906944L & j5) != 0) {
                return m9864iIl1il(2, 102);
            }
            return m9874lIIiIlL(1, 0L, j5, j6);
        } catch (IOException unused) {
            m9871i1I1I1l(1, 0L, j5, j6);
            return 2;
        }
    }

    public void ILI1Ll(C3285iLiiI c3285iLiiI) {
        this.f14993 = c3285iLiiI;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final int m9848ILLIi(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return m9884i11LL(0, 0L, j, j3);
        }
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 != '*') {
                if (cM9461Ll1 != '.') {
                    if (cM9461Ll1 == 'i') {
                        return m9869ili11(j5, 0L, j6, 8192L);
                    }
                    if (cM9461Ll1 == 'l') {
                        return m9869ili11(j5, 2147483648L, j6, 0L);
                    }
                    if (cM9461Ll1 == 'u') {
                        return m9869ili11(j5, 4294967296L, j6, 0L);
                    }
                } else if ((1152921504606846976L & j5) != 0) {
                    return m9864iIl1il(2, 124);
                }
            } else if ((274877906944L & j5) != 0) {
                return m9864iIl1il(2, 102);
            }
            return m9884i11LL(1, 0L, j5, j6);
        } catch (IOException unused) {
            m9865iI1LI(1, 0L, j5, j6);
            return 2;
        }
    }

    public void ILil(ll1111i ll1111iVar) {
        if (this.f29756lL != 91) {
            return;
        }
        StringBuilder sb = this.f14992i11LL;
        I1iIi i1iIi = this.f29755l1Lll;
        int i = this.f14983iIl1il;
        int i2 = this.f29747L1iI1 + 1;
        this.f29748LI11 = i2;
        sb.append(i1iIi.Ilil(i + i2));
        if (this.f14975IIiI > 0) {
            I1I(3);
        } else if (this.f29753iIilII1) {
            I1I(4);
        } else {
            I1I(2);
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m9849ILl(ll1111i ll1111iVar, int i, int i2) {
        char cCharAt;
        boolean z;
        String str = ll1111iVar.f14876lliiI1;
        if (!this.f14982iI1iI && i == 12 && !Lil(str)) {
            ll1111iVar.f14875ill = 80;
            return;
        }
        char cCharAt2 = str.charAt(0);
        if (this.f14976ILLIi && !this.f14990li11) {
            this.f14974I1L11L = cCharAt2 == '[';
        }
        if ((cCharAt2 == '[' && !this.f14974I1L11L) || (cCharAt2 == '<' && this.f14974I1L11L)) {
            ll1111iVar.f14875ill = 80;
            return;
        }
        if (!this.f14982iI1iI) {
            m9878lLi1LL(ll1111iVar, i);
            I1I(i2);
            return;
        }
        if (!this.f14974I1L11L && !Lil(str)) {
            ll1111iVar.f14875ill = 80;
            return;
        }
        this.f14990li11 = true;
        if ((this.f14981LlLiLL < IIiI.f29786ILL && this.f29751i1 != 22) || (((cCharAt = str.charAt(str.length() - 1)) != ']' && cCharAt != '>') || (((z = this.f14974I1L11L) || cCharAt == '>') && (!z || cCharAt == ']')))) {
            m9878lLi1LL(ll1111iVar, i);
            I1I(i2);
        } else {
            throw new TokenMgrError("The tag shouldn't end with \"" + cCharAt + "\".", 0, ll1111iVar.f14877, ll1111iVar.f14873L11, ll1111iVar.f14874LlIl, ll1111iVar.f14872IIiI);
        }
    }

    public void Ilil(ll1111i ll1111iVar) {
        m9878lLi1LL(ll1111iVar, IILLi.ILil(ll1111iVar.f14876lliiI1));
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final int m9850I(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return m9884i11LL(2, 0L, j, j3);
        }
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 != 'e') {
                if (cM9461Ll1 == 'g' && (8192 & j6) != 0) {
                    return L1iI1(4, 141, 100);
                }
            } else if ((2147483648L & j5) != 0) {
                return L1iI1(4, 95, 100);
            }
            return m9884i11LL(3, 0L, j5, j6);
        } catch (IOException unused) {
            m9865iI1LI(3, 0L, j5, j6);
            return 4;
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final int m9851IIi() {
        int i = this.f29750LiL1;
        if (i == 33) {
            this.f29756lL = 129;
            return m9879lliiI1(8796093022208L, 0L);
        }
        if (i == 37) {
            this.f29756lL = 126;
            return m9879lliiI1(281474976710656L, 0L);
        }
        if (i == 91) {
            return L1iI1(0, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 36);
        }
        if (i == 93) {
            return m9864iIl1il(0, 134);
        }
        if (i == 97) {
            return m9879lliiI1(0L, 4096L);
        }
        if (i == 102) {
            return m9879lliiI1(2147483648L, 0L);
        }
        if (i == 105) {
            return m9879lliiI1(0L, 2048L);
        }
        if (i == 123) {
            return m9864iIl1il(0, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE);
        }
        if (i == 125) {
            return m9864iIl1il(0, 138);
        }
        if (i == 58) {
            return m9864iIl1il(0, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE);
        }
        if (i == 59) {
            return m9864iIl1il(0, 131);
        }
        if (i == 116) {
            return m9879lliiI1(4294967296L, 0L);
        }
        if (i == 117) {
            return m9879lliiI1(0L, 8192L);
        }
        switch (i) {
            case 40:
                return m9864iIl1il(0, 135);
            case 41:
                return m9864iIl1il(0, 136);
            case 42:
                this.f29756lL = 122;
                return m9879lliiI1(576531121047601152L, 0L);
            case 43:
                this.f29756lL = 120;
                return m9879lliiI1(580542139465728L, 0L);
            case 44:
                return m9864iIl1il(0, 130);
            case 45:
                this.f29756lL = 121;
                return m9879lliiI1(1161084278931456L, 0L);
            case 46:
                this.f29756lL = 99;
                return m9879lliiI1(1152921848204230656L, 0L);
            case 47:
                this.f29756lL = 125;
                return m9879lliiI1(140737488355328L, 0L);
            default:
                switch (i) {
                    case 61:
                        this.f29756lL = 105;
                        return m9879lliiI1(4398046511104L, 0L);
                    case 62:
                        return m9864iIl1il(0, 148);
                    case 63:
                        this.f29756lL = 103;
                        return m9879lliiI1(FileUtils.ONE_TB, 0L);
                    default:
                        return LL1IL(0, 0);
                }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m9853IiL(ll1111i ll1111iVar) {
        I1I(this.f14978L11);
        this.f14978L11 = -1;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final int m9855L111(int i, int i2) {
        int i3;
        this.f29745I1 = 13;
        int i4 = 0;
        this.f29754ill1LI1l[0] = i;
        int i5 = 1;
        int i6 = Integer.MAX_VALUE;
        int i7 = i2;
        int i8 = 1;
        int i9 = 0;
        int i10 = Integer.MAX_VALUE;
        while (true) {
            int i11 = this.f14991i11i + i5;
            this.f14991i11i = i11;
            if (i11 == i6) {
                IL1Iii();
            }
            int i12 = this.f29750LiL1;
            if (i12 < 64) {
                long j = 1 << i12;
                do {
                    int[] iArr = this.f29754ill1LI1l;
                    i8--;
                    switch (iArr[i8]) {
                        case 0:
                            if ((j & (-1152956688978935809L)) != 0) {
                                if (i10 > 156) {
                                    i10 = 156;
                                }
                                iIi1(6);
                            } else if ((j & 1152956688978935808L) != 0 && i10 > 157) {
                                i10 = 157;
                            }
                            int i13 = this.f29750LiL1;
                            if (i13 == 45) {
                                LlLI1(i4, i5);
                            } else if (i13 == 60) {
                                int[] iArr2 = this.f29754ill1LI1l;
                                int i14 = this.f29745I1;
                                this.f29745I1 = i14 + 1;
                                iArr2[i14] = i5;
                            }
                            break;
                        case 1:
                            if (this.f29750LiL1 == 47) {
                                I11li1(2, 3);
                            }
                            break;
                        case 2:
                            if (this.f29750LiL1 == 35) {
                                iIi1(3);
                            }
                            break;
                        case 4:
                            if ((j & 4294977024L) != 0) {
                                LlLI1(2, 3);
                            }
                            break;
                        case 5:
                            if (this.f29750LiL1 == 62 && i10 > 155) {
                                i10 = 155;
                            }
                            break;
                        case 6:
                            if ((j & (-1152956688978935809L)) != 0) {
                                if (i10 > 156) {
                                    i10 = 156;
                                }
                                iIi1(6);
                            }
                            break;
                        case 7:
                            if ((j & 1152956688978935808L) != 0 && i10 > 157) {
                                i10 = 157;
                            }
                            break;
                        case 8:
                            if (this.f29750LiL1 == 45) {
                                LlLI1(i4, i5);
                            }
                            break;
                        case 9:
                            if (this.f29750LiL1 == 62 && i10 > 154) {
                                i10 = 154;
                            }
                            break;
                        case 10:
                            if (this.f29750LiL1 == 45) {
                                int i15 = this.f29745I1;
                                this.f29745I1 = i15 + 1;
                                iArr[i15] = 9;
                            }
                            break;
                        case 12:
                            if (this.f29750LiL1 == 45) {
                                int i16 = this.f29745I1;
                                this.f29745I1 = i16 + 1;
                                iArr[i16] = 11;
                            }
                            break;
                    }
                } while (i8 != i9);
                i3 = i5;
            } else {
                int i17 = 11;
                if (i12 < 128) {
                    long j2 = 1 << (i12 & 63);
                    while (true) {
                        i8--;
                        int i18 = this.f29754ill1LI1l[i8];
                        if (i18 != 0) {
                            i3 = i5;
                            if (i18 != 3) {
                                if (i18 != i17) {
                                    if (i18 != 5) {
                                        if (i18 != 6) {
                                            if (i18 == 7 && this.f29750LiL1 == 91 && i10 > 157) {
                                                i10 = 157;
                                            }
                                        } else if (((-134217729) & j2) != 0) {
                                            if (i10 > 156) {
                                                i10 = 156;
                                            }
                                            iIi1(6);
                                        }
                                    } else if (this.f29750LiL1 == 93 && i10 > 155) {
                                        i10 = 155;
                                    }
                                } else if (this.f29750LiL1 == 93 && i10 > 154) {
                                    i10 = 154;
                                }
                            } else if ((576460743847706622L & j2) != 0) {
                                LlLI1(4, 6);
                            }
                        } else {
                            i3 = i5;
                            if (((-134217729) & j2) != 0) {
                                if (i10 > 156) {
                                    i10 = 156;
                                }
                                iIi1(6);
                            } else if (this.f29750LiL1 == 91 && i10 > 157) {
                                i10 = 157;
                            }
                            if (this.f29750LiL1 == 91) {
                                int[] iArr3 = this.f29754ill1LI1l;
                                int i19 = this.f29745I1;
                                this.f29745I1 = i19 + 1;
                                iArr3[i19] = i3;
                            }
                        }
                        if (i8 != i9) {
                            i5 = i3;
                            i17 = 11;
                        }
                    }
                } else {
                    i3 = i5;
                    int i20 = i12 >> 8;
                    int i21 = i12 >> 14;
                    long j3 = 1 << (i20 & 63);
                    int i22 = (i12 & 255) >> 6;
                    long j4 = 1 << (i12 & 63);
                    do {
                        i8--;
                        int i23 = this.f29754ill1LI1l[i8];
                        if ((i23 == 0 || i23 == 6) && m9845llL1ii(i20, i21, i22, j3, j4)) {
                            if (i10 > 156) {
                                i10 = 156;
                            }
                            iIi1(6);
                        }
                    } while (i8 != i9);
                }
            }
            if (i10 != Integer.MAX_VALUE) {
                this.f29756lL = i10;
                this.f29747L1iI1 = i7;
                i10 = Integer.MAX_VALUE;
            }
            i7++;
            i8 = this.f29745I1;
            this.f29745I1 = i9;
            i9 = 13 - i9;
            if (i8 != i9) {
                try {
                    this.f29750LiL1 = this.f29755l1Lll.m9461Ll1();
                    i6 = Integer.MAX_VALUE;
                    i5 = i3;
                    i4 = 0;
                } catch (IOException unused) {
                }
            }
            return i7;
        }
    }

    public final int L1iI1(int i, int i2, int i3) {
        this.f29756lL = i2;
        this.f29747L1iI1 = i;
        try {
            this.f29750LiL1 = this.f29755l1Lll.m9461Ll1();
            return LL1IL(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    public final void LII(ll1111i ll1111iVar) {
        char cCharAt = ll1111iVar.f14876lliiI1.charAt(0);
        boolean z = this.f14974I1L11L;
        if (z && cCharAt == '<') {
            ll1111iVar.f14875ill = 80;
        } else {
            if (z || cCharAt != '[') {
                return;
            }
            ll1111iVar.f14875ill = 80;
        }
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final int m9856LIl(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return I1IILIIL(2, 0L, j, j3);
        }
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 != 'e') {
                if (cM9461Ll1 == 'g' && (8192 & j6) != 0) {
                    return m9868iiIIi11(4, 141, 104);
                }
            } else if ((2147483648L & j5) != 0) {
                return m9868iiIIi11(4, 95, 104);
            }
            return I1IILIIL(3, 0L, j5, j6);
        } catch (IOException unused) {
            Liil1L1l(3, 0L, j5, j6);
            return 4;
        }
    }

    public final int LLL(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return I1IILIIL(0, 0L, j, j3);
        }
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 != '*') {
                if (cM9461Ll1 != '.') {
                    if (cM9461Ll1 == 'i') {
                        return m9880li11(j5, 0L, j6, 8192L);
                    }
                    if (cM9461Ll1 == 'l') {
                        return m9880li11(j5, 2147483648L, j6, 0L);
                    }
                    if (cM9461Ll1 == 'u') {
                        return m9880li11(j5, 4294967296L, j6, 0L);
                    }
                } else if ((1152921504606846976L & j5) != 0) {
                    return m9864iIl1il(2, 124);
                }
            } else if ((274877906944L & j5) != 0) {
                return m9864iIl1il(2, 102);
            }
            return I1IILIIL(1, 0L, j5, j6);
        } catch (IOException unused) {
            Liil1L1l(1, 0L, j5, j6);
            return 2;
        }
    }

    public final void LlLI1(int i, int i2) {
        while (true) {
            int[] iArr = this.f29754ill1LI1l;
            int i3 = this.f29745I1;
            this.f29745I1 = i3 + 1;
            iArr[i3] = f29735L1li1[i];
            int i4 = i + 1;
            if (i == i2) {
                return;
            } else {
                i = i4;
            }
        }
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final int m9859LlLiLL(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return m9874lIIiIlL(2, 0L, j, j3);
        }
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 != 'e') {
                if (cM9461Ll1 == 'g' && (8192 & j6) != 0) {
                    return I1(4, 141, 106);
                }
            } else if ((2147483648L & j5) != 0) {
                return I1(4, 95, 106);
            }
            return m9874lIIiIlL(3, 0L, j5, j6);
        } catch (IOException unused) {
            m9871i1I1I1l(3, 0L, j5, j6);
            return 4;
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final int m9860L1l() {
        int i = this.f29750LiL1;
        if (i == 33) {
            this.f29756lL = 129;
            return m9847IIiI(8796093022208L, 0L);
        }
        if (i == 37) {
            this.f29756lL = 126;
            return m9847IIiI(281474976710656L, 0L);
        }
        if (i == 91) {
            return I1(0, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 2);
        }
        if (i == 93) {
            return m9864iIl1il(0, 134);
        }
        if (i == 97) {
            return m9847IIiI(0L, 4096L);
        }
        if (i == 102) {
            return m9847IIiI(2147483648L, 0L);
        }
        if (i == 105) {
            return m9847IIiI(0L, 2048L);
        }
        if (i == 123) {
            return m9864iIl1il(0, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE);
        }
        if (i == 125) {
            return m9864iIl1il(0, 138);
        }
        if (i == 58) {
            return m9864iIl1il(0, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE);
        }
        if (i == 59) {
            return m9864iIl1il(0, 131);
        }
        if (i == 116) {
            return m9847IIiI(4294967296L, 0L);
        }
        if (i == 117) {
            return m9847IIiI(0L, 8192L);
        }
        switch (i) {
            case 40:
                return m9864iIl1il(0, 135);
            case 41:
                return m9864iIl1il(0, 136);
            case 42:
                this.f29756lL = 122;
                return m9847IIiI(576531121047601152L, 0L);
            case 43:
                this.f29756lL = 120;
                return m9847IIiI(580542139465728L, 0L);
            case 44:
                return m9864iIl1il(0, 130);
            case 45:
                this.f29756lL = 121;
                return m9847IIiI(1161084278931456L, 0L);
            case 46:
                this.f29756lL = 99;
                return m9847IIiI(1152921848204230656L, 0L);
            case 47:
                this.f29756lL = 125;
                return m9847IIiI(140737488355328L, 0L);
            default:
                switch (i) {
                    case 61:
                        this.f29756lL = 105;
                        return m9847IIiI(4398046511104L, 0L);
                    case 62:
                        return m9864iIl1il(0, 148);
                    case 63:
                        this.f29756lL = 103;
                        return m9847IIiI(FileUtils.ONE_TB, 0L);
                    default:
                        return m9862LlLLL(1, 0);
                }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m9861L11I(ll1111i ll1111iVar) {
        if (!this.f14990li11) {
            this.f14974I1L11L = ll1111iVar.f14876lliiI1.charAt(0) == '[';
            this.f14990li11 = true;
            this.f14976ILLIi = false;
        }
        String str = ll1111iVar.f14876lliiI1;
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(str.length() - 1);
        if ((cCharAt == '[' && !this.f14974I1L11L) || (cCharAt == '<' && this.f14974I1L11L)) {
            ll1111iVar.f14875ill = 80;
        }
        if (ll1111iVar.f14875ill != 80) {
            if (cCharAt2 == '>' || cCharAt2 == ']') {
                m9866iILLL1();
            } else {
                I1I(2);
                this.f29749LLL = true;
            }
        }
    }

    public final int i1(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return m9874lIIiIlL(1, 0L, j, j3);
        }
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 != 'e') {
                if (cM9461Ll1 == 'n') {
                    return m9859LlLiLL(j5, 0L, j6, 8192L);
                }
                if (cM9461Ll1 == 's') {
                    return m9859LlLiLL(j5, 2147483648L, j6, 0L);
                }
            } else if ((4294967296L & j5) != 0) {
                return I1(3, 96, 106);
            }
            return m9874lIIiIlL(2, 0L, j5, j6);
        } catch (IOException unused) {
            m9871i1I1I1l(2, 0L, j5, j6);
            return 3;
        }
    }

    public final int iI(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return ill1LI1l(2, 0L, j, j3);
        }
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 != 'e') {
                if (cM9461Ll1 == 'g' && (8192 & j6) != 0) {
                    return m9867iILilI(4, 141, 101);
                }
            } else if ((2147483648L & j5) != 0) {
                return m9867iILilI(4, 95, 101);
            }
            return ill1LI1l(3, 0L, j5, j6);
        } catch (IOException unused) {
            LL(3, 0L, j5, j6);
            return 4;
        }
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final int m9863iI1iI(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return ill1LI1l(0, 0L, j, j3);
        }
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 != '*') {
                if (cM9461Ll1 != '.') {
                    if (cM9461Ll1 == 'i') {
                        return iIilII1(j5, 0L, j6, 8192L);
                    }
                    if (cM9461Ll1 == 'l') {
                        return iIilII1(j5, 2147483648L, j6, 0L);
                    }
                    if (cM9461Ll1 == 'u') {
                        return iIilII1(j5, 4294967296L, j6, 0L);
                    }
                } else if ((1152921504606846976L & j5) != 0) {
                    return m9864iIl1il(2, 124);
                }
            } else if ((274877906944L & j5) != 0) {
                return m9864iIl1il(2, 102);
            }
            return ill1LI1l(1, 0L, j5, j6);
        } catch (IOException unused) {
            LL(1, 0L, j5, j6);
            return 2;
        }
    }

    public final void iIi1(int i) {
        int[] iArr = this.f29746I1IILIIL;
        int i2 = iArr[i];
        int i3 = this.f14991i11i;
        if (i2 != i3) {
            int[] iArr2 = this.f29754ill1LI1l;
            int i4 = this.f29745I1;
            this.f29745I1 = i4 + 1;
            iArr2[i4] = i;
            iArr[i] = i3;
        }
    }

    public final int iIilII1(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return ill1LI1l(1, 0L, j, j3);
        }
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 != 'e') {
                if (cM9461Ll1 == 'n') {
                    return iI(j5, 0L, j6, 8192L);
                }
                if (cM9461Ll1 == 's') {
                    return iI(j5, 2147483648L, j6, 0L);
                }
            } else if ((4294967296L & j5) != 0) {
                return m9867iILilI(3, 96, 101);
            }
            return ill1LI1l(2, 0L, j5, j6);
        } catch (IOException unused) {
            LL(2, 0L, j5, j6);
            return 3;
        }
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public final int m9864iIl1il(int i, int i2) {
        this.f29756lL = i2;
        this.f29747L1iI1 = i;
        return i + 1;
    }

    public final void iIlLiL(int i, int i2) {
        while (true) {
            iIi1(f29735L1li1[i]);
            int i3 = i + 1;
            if (i == i2) {
                return;
            } else {
                i = i3;
            }
        }
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final int m9867iILilI(int i, int i2, int i3) {
        this.f29756lL = i2;
        this.f29747L1iI1 = i;
        try {
            this.f29750LiL1 = this.f29755l1Lll.m9461Ll1();
            return m98911(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final int m9868iiIIi11(int i, int i2, int i3) {
        this.f29756lL = i2;
        this.f29747L1iI1 = i;
        try {
            this.f29750LiL1 = this.f29755l1Lll.m9461Ll1();
            return m9888l(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final int m9869ili11(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return m9884i11LL(1, 0L, j, j3);
        }
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 != 'e') {
                if (cM9461Ll1 == 'n') {
                    return m9850I(j5, 0L, j6, 8192L);
                }
                if (cM9461Ll1 == 's') {
                    return m9850I(j5, 2147483648L, j6, 0L);
                }
            } else if ((4294967296L & j5) != 0) {
                return L1iI1(3, 96, 100);
            }
            return m9884i11LL(2, 0L, j5, j6);
        } catch (IOException unused) {
            m9865iI1LI(2, 0L, j5, j6);
            return 3;
        }
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public final TokenMgrError m9872iILiiLl(ll1111i ll1111iVar) {
        return new TokenMgrError("You can't have an \"" + ll1111iVar.f14876lliiI1 + "\" here, as there's nothing open that it could close.", 0, ll1111iVar.f14877, ll1111iVar.f14873L11, ll1111iVar.f14874LlIl, ll1111iVar.f14872IIiI);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final int m9873l1IIi1() {
        int i = this.f29750LiL1;
        if (i == 33) {
            this.f29756lL = 129;
            return m9858LlIl(8796093022208L, 0L);
        }
        if (i == 37) {
            this.f29756lL = 126;
            return m9858LlIl(281474976710656L, 0L);
        }
        if (i == 91) {
            return m9867iILilI(0, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 2);
        }
        if (i == 93) {
            return m9864iIl1il(0, 134);
        }
        if (i == 97) {
            return m9858LlIl(0L, 4096L);
        }
        if (i == 102) {
            return m9858LlIl(2147483648L, 0L);
        }
        if (i == 105) {
            return m9858LlIl(0L, 2048L);
        }
        if (i == 123) {
            return m9864iIl1il(0, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE);
        }
        if (i == 125) {
            return m9864iIl1il(0, 138);
        }
        if (i == 58) {
            return m9864iIl1il(0, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE);
        }
        if (i == 59) {
            return m9864iIl1il(0, 131);
        }
        if (i == 116) {
            return m9858LlIl(4294967296L, 0L);
        }
        if (i == 117) {
            return m9858LlIl(0L, 8192L);
        }
        switch (i) {
            case 40:
                return m9864iIl1il(0, 135);
            case 41:
                return m9864iIl1il(0, 136);
            case 42:
                this.f29756lL = 122;
                return m9858LlIl(576531121047601152L, 0L);
            case 43:
                this.f29756lL = 120;
                return m9858LlIl(580542139465728L, 0L);
            case 44:
                return m9864iIl1il(0, 130);
            case 45:
                this.f29756lL = 121;
                return m9858LlIl(1161084278931456L, 0L);
            case 46:
                this.f29756lL = 99;
                return m9858LlIl(1152921848204230656L, 0L);
            case 47:
                this.f29756lL = 125;
                return m9858LlIl(140737488355328L, 0L);
            default:
                switch (i) {
                    case 61:
                        this.f29756lL = 105;
                        return m9858LlIl(4398046511104L, 0L);
                    case 62:
                        this.f29756lL = 150;
                        return m9858LlIl(0L, 8388608L);
                    case 63:
                        this.f29756lL = 103;
                        return m9858LlIl(FileUtils.ONE_TB, 0L);
                    default:
                        return m98911(1, 0);
                }
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m9875lIiI(ll1111i ll1111iVar, int i) {
        m9849ILl(ll1111iVar, 10, i);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final int m9876lIII(int i, int i2) {
        char c = 6;
        this.f29745I1 = 6;
        this.f29754ill1LI1l[0] = i;
        int i3 = i2;
        int i4 = 1;
        int i5 = 0;
        int i6 = Integer.MAX_VALUE;
        while (true) {
            int i7 = this.f14991i11i + 1;
            this.f14991i11i = i7;
            if (i7 == Integer.MAX_VALUE) {
                IL1Iii();
            }
            int i8 = this.f29750LiL1;
            char c2 = c;
            if (i8 < 64) {
                long j = 1 << i8;
                do {
                    int[] iArr = this.f29754ill1LI1l;
                    i4--;
                    int i9 = iArr[i4];
                    if (i9 != 0) {
                        if (i9 != 1) {
                            if (i9 != 2) {
                                if (i9 == 3) {
                                    int i10 = this.f29750LiL1;
                                    if (i10 == 45) {
                                        int i11 = this.f29745I1;
                                        this.f29745I1 = i11 + 1;
                                        iArr[i11] = 4;
                                    }
                                    if (i10 == 45) {
                                        int i12 = this.f29745I1;
                                        this.f29745I1 = i12 + 1;
                                        iArr[i12] = 2;
                                    }
                                } else if (i9 == 5 && this.f29750LiL1 == 45) {
                                    int i13 = this.f29745I1;
                                    this.f29745I1 = i13 + 1;
                                    iArr[i13] = 4;
                                }
                            } else if (this.f29750LiL1 == 62) {
                                i6 = 91;
                            }
                        } else if ((j & (-4611721202799476737L)) != 0) {
                            if (i6 > 87) {
                                i6 = 87;
                            }
                            iIi1(0);
                        } else if (this.f29750LiL1 == 45) {
                            LlLI1(397, 398);
                        }
                    } else if ((j & (-4611721202799476737L)) != 0) {
                        iIi1(0);
                        i6 = 87;
                    }
                } while (i4 != i5);
            } else if (i8 < 128) {
                long j2 = 1 << (i8 & 63);
                do {
                    i4--;
                    int i14 = this.f29754ill1LI1l[i4];
                    if (i14 == 0 || i14 == 1) {
                        if (((-536870913) & j2) != 0) {
                            iIi1(0);
                            i6 = 87;
                        }
                    } else if (i14 == 4 && this.f29750LiL1 == 93) {
                        i6 = 91;
                    }
                } while (i4 != i5);
            } else {
                int i15 = i8 >> 8;
                int i16 = i8 >> 14;
                long j3 = 1 << (i15 & 63);
                int i17 = (i8 & 255) >> 6;
                long j4 = 1 << (i8 & 63);
                do {
                    i4--;
                    int i18 = this.f29754ill1LI1l[i4];
                    if ((i18 == 0 || i18 == 1) && m9845llL1ii(i15, i16, i17, j3, j4)) {
                        if (i6 > 87) {
                            i6 = 87;
                        }
                        iIi1(0);
                    }
                } while (i4 != i5);
            }
            if (i6 != Integer.MAX_VALUE) {
                this.f29756lL = i6;
                this.f29747L1iI1 = i3;
                i6 = Integer.MAX_VALUE;
            }
            i3++;
            i4 = this.f29745I1;
            this.f29745I1 = i5;
            i5 = 6 - i5;
            if (i4 == i5) {
                break;
            }
            try {
                this.f29750LiL1 = this.f29755l1Lll.m9461Ll1();
                c = c2;
            } catch (IOException unused) {
            }
        }
        return i3;
    }

    public final int llI() {
        int i = this.f29750LiL1;
        if (i == 33) {
            this.f29756lL = 129;
            return m9854L11(8796093022208L, 0L);
        }
        if (i == 37) {
            this.f29756lL = 126;
            return m9854L11(281474976710656L, 0L);
        }
        if (i == 91) {
            return m9868iiIIi11(0, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 2);
        }
        if (i == 93) {
            return m9864iIl1il(0, 134);
        }
        if (i == 97) {
            return m9854L11(0L, 4096L);
        }
        if (i == 102) {
            return m9854L11(2147483648L, 0L);
        }
        if (i == 105) {
            return m9854L11(0L, 2048L);
        }
        if (i == 123) {
            return m9864iIl1il(0, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE);
        }
        if (i == 125) {
            return m9864iIl1il(0, 138);
        }
        if (i == 58) {
            return m9864iIl1il(0, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE);
        }
        if (i == 59) {
            return m9864iIl1il(0, 131);
        }
        if (i == 116) {
            return m9854L11(4294967296L, 0L);
        }
        if (i == 117) {
            return m9854L11(0L, 8192L);
        }
        switch (i) {
            case 40:
                return m9864iIl1il(0, 135);
            case 41:
                return m9864iIl1il(0, 136);
            case 42:
                this.f29756lL = 122;
                return m9854L11(576531121047601152L, 0L);
            case 43:
                this.f29756lL = 120;
                return m9854L11(580542139465728L, 0L);
            case 44:
                return m9864iIl1il(0, 130);
            case 45:
                this.f29756lL = 121;
                return m9854L11(1161084278931456L, 0L);
            case 46:
                this.f29756lL = 99;
                return m9854L11(1152921848204230656L, 0L);
            case 47:
                this.f29756lL = 125;
                return m9854L11(140737488355328L, 0L);
            default:
                switch (i) {
                    case 61:
                        this.f29756lL = 105;
                        return m9854L11(4398046511104L, 0L);
                    case 62:
                        return m9864iIl1il(0, 148);
                    case 63:
                        this.f29756lL = 103;
                        return m9854L11(FileUtils.ONE_TB, 0L);
                    default:
                        return m9888l(1, 0);
                }
        }
    }

    public final int llliI(int i, int i2) {
        this.f29745I1 = 3;
        this.f29754ill1LI1l[0] = i;
        int i3 = i2;
        int i4 = 1;
        int i5 = 0;
        int i6 = Integer.MAX_VALUE;
        while (true) {
            int i7 = this.f14991i11i + 1;
            this.f14991i11i = i7;
            if (i7 == Integer.MAX_VALUE) {
                IL1Iii();
            }
            int i8 = this.f29750LiL1;
            if (i8 < 64) {
                long j = 1 << i8;
                do {
                    i4--;
                    int i9 = this.f29754ill1LI1l[i4];
                    if (i9 != 0) {
                        if (i9 != 1) {
                            if (i9 == 2) {
                                if ((j & (-1152921611981039105L)) != 0) {
                                    if (i6 > 80) {
                                        i6 = 80;
                                    }
                                    iIi1(1);
                                } else if ((j & 4294977024L) != 0) {
                                    if (i6 > 79) {
                                        i6 = 79;
                                    }
                                    iIi1(0);
                                } else if ((j & 1152921607686062080L) != 0 && i6 > 81) {
                                    i6 = 81;
                                }
                            }
                        } else if ((j & (-1152921611981039105L)) != 0) {
                            iIi1(1);
                            i6 = 80;
                        }
                    } else if ((j & 4294977024L) != 0) {
                        iIi1(0);
                        i6 = 79;
                    }
                } while (i4 != i5);
            } else if (i8 < 128) {
                long j2 = 1 << (i8 & 63);
                do {
                    i4--;
                    int i10 = this.f29754ill1LI1l[i4];
                    if (i10 != 1) {
                        if (i10 == 2) {
                            if ((j2 & (-576460752437641217L)) != 0) {
                                if (i6 > 80) {
                                    i6 = 80;
                                }
                                iIi1(1);
                            } else if ((j2 & 576460752437641216L) != 0 && i6 > 81) {
                                i6 = 81;
                            }
                        }
                    } else if ((j2 & (-576460752437641217L)) != 0) {
                        iIi1(1);
                        i6 = 80;
                    }
                } while (i4 != i5);
            } else {
                int i11 = i8 >> 8;
                int i12 = i8 >> 14;
                long j3 = 1 << (i11 & 63);
                int i13 = (i8 & 255) >> 6;
                long j4 = 1 << (i8 & 63);
                do {
                    i4--;
                    int i14 = this.f29754ill1LI1l[i4];
                    if ((i14 == 1 || i14 == 2) && m9845llL1ii(i11, i12, i13, j3, j4)) {
                        if (i6 > 80) {
                            i6 = 80;
                        }
                        iIi1(1);
                    }
                } while (i4 != i5);
            }
            if (i6 != Integer.MAX_VALUE) {
                this.f29756lL = i6;
                this.f29747L1iI1 = i3;
                i6 = Integer.MAX_VALUE;
            }
            i3++;
            i4 = this.f29745I1;
            this.f29745I1 = i5;
            i5 = 3 - i5;
            if (i4 == i5) {
                break;
            }
            try {
                this.f29750LiL1 = this.f29755l1Lll.m9461Ll1();
            } catch (IOException unused) {
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public final void m9877l(ll1111i ll1111iVar) {
        int i = this.f29751i1;
        if ((i == 20 && ll1111iVar.f14875ill == 84) || ((i == 21 && ll1111iVar.f14875ill != 82) || (i == 22 && ll1111iVar.f14875ill != 84))) {
            ll1111iVar.f14875ill = 80;
            return;
        }
        if (this.f14978L11 == -1) {
            this.f14978L11 = this.f14985iiIIi11;
            I1I(2);
            return;
        }
        ll1111iVar.f14876lliiI1.charAt(0);
        StringBuilder sb = new StringBuilder();
        sb.append("You can't start an interpolation (");
        sb.append(ll1111iVar.f14876lliiI1);
        sb.append("...");
        sb.append(this.f29751i1 == 22 ? "]" : "}");
        sb.append(") here as you are inside another interpolation.)");
        throw new TokenMgrError(sb.toString(), 0, ll1111iVar.f14877, ll1111iVar.f14873L11, ll1111iVar.f14874LlIl, ll1111iVar.f14872IIiI);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m9878lLi1LL(ll1111i ll1111iVar, int i) {
        if (i != 10) {
            int i2 = this.f14979LIl;
            if (i2 == 10) {
                this.f14979LIl = i;
                this.f29752iI = ll1111iVar;
            } else if (i2 != i) {
                throw m98811(ll1111iVar);
            }
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final int m9880li11(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return I1IILIIL(1, 0L, j, j3);
        }
        try {
            char cM9461Ll1 = this.f29755l1Lll.m9461Ll1();
            this.f29750LiL1 = cM9461Ll1;
            if (cM9461Ll1 != 'e') {
                if (cM9461Ll1 == 'n') {
                    return m9856LIl(j5, 0L, j6, 8192L);
                }
                if (cM9461Ll1 == 's') {
                    return m9856LIl(j5, 2147483648L, j6, 0L);
                }
            } else if ((4294967296L & j5) != 0) {
                return m9868iiIIi11(3, 96, 104);
            }
            return I1IILIIL(2, 0L, j5, j6);
        } catch (IOException unused) {
            Liil1L1l(2, 0L, j5, j6);
            return 3;
        }
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public final TokenMgrError m98811(ll1111i ll1111iVar) {
        String string;
        StringBuilder sb = new StringBuilder();
        sb.append("Naming convention mismatch. Identifiers that are part of the template language (not the user specified ones) ");
        sb.append(this.f14986ili11 == 10 ? "must consistently use the same naming convention within the same template. This template uses " : "must use the configured naming convention, which is the ");
        int i = this.f14979LIl;
        sb.append(i == 12 ? "camel case naming convention (like: exampleName) " : i == 11 ? "legacy naming convention (directive (tag) names are like examplename, everything else is like example_name) " : "??? (internal error)");
        if (this.f29752iI != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("estabilished by auto-detection at ");
            ll1111i ll1111iVar2 = this.f29752iI;
            sb2.append(AbstractC3317LI.m9816IiL(ll1111iVar2.f14877, ll1111iVar2.f14873L11));
            sb2.append(" by token ");
            sb2.append(IIi.llI(this.f29752iI.f14876lliiI1.trim()));
            string = sb2.toString();
        } else {
            string = "";
        }
        sb.append(string);
        sb.append(", but the problematic token, ");
        sb.append(IIi.llI(ll1111iVar.f14876lliiI1.trim()));
        sb.append(", uses a different convention.");
        return new TokenMgrError(sb.toString(), 0, ll1111iVar.f14877, ll1111iVar.f14873L11, ll1111iVar.f14874LlIl, ll1111iVar.f14872IIiI);
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public final void m98821iIl(ll1111i ll1111iVar) {
        char cCharAt = ll1111iVar.f14876lliiI1.charAt(0);
        if (this.f14976ILLIi && !this.f14990li11) {
            this.f14974I1L11L = cCharAt == '[';
        }
        boolean z = this.f14974I1L11L;
        if (z && cCharAt == '<') {
            ll1111iVar.f14875ill = 80;
        } else if (!z && cCharAt == '[') {
            ll1111iVar.f14875ill = 80;
        } else {
            this.f14990li11 = true;
            I1I(6);
        }
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final int m9883i11i(int i, int i2, int i3) {
        this.f29756lL = i2;
        this.f29747L1iI1 = i;
        try {
            this.f29750LiL1 = this.f29755l1Lll.m9461Ll1();
            return m9876lIII(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final int m9885iILLl() {
        return this.f29750LiL1 != 45 ? m9876lIII(1, 0) : m9883i11i(0, 90, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e0 A[SYNTHETIC] */
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public freemarker.core.ll1111i m9886il() {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3333lL1.m9886il():freemarker.core.ll1丨111i");
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public ll1111i m9887lL() {
        String strM9459IL = f14957IL11L[this.f29756lL];
        if (strM9459IL == null) {
            strM9459IL = this.f29755l1Lll.m9459IL();
        }
        int iM9462L11I = this.f29755l1Lll.m9462L11I();
        int iM9460IiL = this.f29755l1Lll.m9460IiL();
        int iILL = this.f29755l1Lll.ILL();
        int iM9466il = this.f29755l1Lll.m9466il();
        ll1111i ll1111iVarIL1Iii = ll1111i.IL1Iii(this.f29756lL, strM9459IL);
        ll1111iVarIL1Iii.f14877 = iM9462L11I;
        ll1111iVarIL1Iii.f14874LlIl = iILL;
        ll1111iVarIL1Iii.f14873L11 = iM9460IiL;
        ll1111iVarIL1Iii.f14872IIiI = iM9466il;
        return ll1111iVarIL1Iii;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x097b  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x098e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0999 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:711:0x0460 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0126  */
    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m9888l(int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 2884
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3333lL1.m9888l(int, int):int");
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final int m9889() {
        int i = this.f29750LiL1;
        return i != 35 ? i != 36 ? i != 91 ? llliI(2, 0) : m9892(1048576L) : m9892(262144L) : m9892(524288L);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final int m9890LLlI1() {
        int i = this.f29750LiL1;
        return i != 35 ? i != 36 ? i != 91 ? I11L(2, 0) : m9870ill(1048576L) : m9870ill(262144L) : m9870ill(524288L);
    }

    public C3333lL1(I1iIi i1iIi) {
        StringBuilder sb = new StringBuilder();
        this.f14988lIIiIlL = sb;
        this.f14992i11LL = sb;
        this.f29755l1Lll = i1iIi;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static int m9843Ll1(ll1111i ll1111iVar, int i) {
        if (IILLi.I1I(ILL(ll1111iVar, i))) {
            return 12;
        }
        return 11;
    }

    public final void I11li1(int i, int i2) {
        iIi1(i);
        iIi1(i2);
    }

    public final int I1IILIIL(int i, long j, long j2, long j3) {
        return m9888l(Liil1L1l(i, j, j2, j3), i + 1);
    }

    public final void IL1Iii() {
        this.f14991i11i = C.RATE_UNSET_INT;
        int i = 713;
        while (true) {
            int i2 = i - 1;
            if (i > 0) {
                this.f29746I1IILIIL[i2] = Integer.MIN_VALUE;
                i = i2;
            } else {
                return;
            }
        }
    }

    public final boolean Lil(String str) {
        if (str.length() > 2) {
            if (str.charAt(1) == '#' || str.charAt(2) == '#') {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int ill1LI1l(int i, long j, long j2, long j3) {
        return m98911(LL(i, j, j2, j3), i + 1);
    }

    public final int l1Lll(int i, long j, long j2) {
        return llliI(LiL1(i, j, j2), i + 1);
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public final int m9874lIIiIlL(int i, long j, long j2, long j3) {
        return m9862LlLLL(m9871i1I1I1l(i, j, j2, j3), i + 1);
    }

    public final int lL(int i, long j, long j2) {
        return I11L(LI11(i, j, j2), i + 1);
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public final int m9884i11LL(int i, long j, long j2, long j3) {
        return LL1IL(m9865iI1LI(i, j, j2, j3), i + 1);
    }

    public final int LL(int i, long j, long j2, long j3) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return -1;
                    }
                    if ((j2 & 4294967296L) != 0) {
                        return 101;
                    }
                    if ((j2 & 2147483648L) == 0 && (j3 & 8192) == 0) {
                        return -1;
                    }
                    this.f29756lL = 142;
                    this.f29747L1iI1 = 3;
                    return 101;
                }
                if ((j2 & 6442450944L) == 0 && (j3 & 8192) == 0) {
                    return -1;
                }
                this.f29756lL = 142;
                this.f29747L1iI1 = 2;
                return 101;
            }
            if ((j3 & 6144) != 0) {
                return 101;
            }
            if ((j2 & 1152921848204230656L) != 0) {
                return 50;
            }
            if ((j2 & 6442450944L) == 0 && (j3 & 8192) == 0) {
                return -1;
            }
            if (this.f29747L1iI1 != 1) {
                this.f29756lL = 142;
                this.f29747L1iI1 = 1;
            }
            return 101;
        }
        if ((j3 & 32) != 0) {
            return 2;
        }
        if ((j2 & 6442450944L) == 0 && (j3 & 14336) == 0) {
            if ((j2 & 1152921882563969024L) != 0) {
                return 51;
            }
            if ((j2 & 145276272354787328L) == 0) {
                return -1;
            }
            return 44;
        }
        this.f29756lL = 142;
        return 101;
    }

    public final int Liil1L1l(int i, long j, long j2, long j3) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return -1;
                    }
                    if ((j2 & 4294967296L) != 0) {
                        return 104;
                    }
                    if ((j2 & 2147483648L) == 0 && (j3 & 8192) == 0) {
                        return -1;
                    }
                    this.f29756lL = 142;
                    this.f29747L1iI1 = 3;
                    return 104;
                }
                if ((j2 & 6442450944L) == 0 && (j3 & 8192) == 0) {
                    return -1;
                }
                this.f29756lL = 142;
                this.f29747L1iI1 = 2;
                return 104;
            }
            if ((j3 & 6144) != 0) {
                return 104;
            }
            if ((j2 & 1152921848204230656L) != 0) {
                return 53;
            }
            if ((j2 & 6442450944L) == 0 && (j3 & 8192) == 0) {
                return -1;
            }
            if (this.f29747L1iI1 != 1) {
                this.f29756lL = 142;
                this.f29747L1iI1 = 1;
            }
            return 104;
        }
        if ((j3 & 32) != 0) {
            return 2;
        }
        if ((j2 & 6442450944L) == 0 && (j3 & 14336) == 0) {
            if ((j2 & 2305983746702049280L) != 0) {
                return 44;
            }
            if ((j2 & 1152921882563969024L) != 0) {
                return 54;
            }
            if ((j2 & 145276272354787328L) == 0) {
                return -1;
            }
            return 47;
        }
        this.f29756lL = 142;
        return 104;
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public final int m9865iI1LI(int i, long j, long j2, long j3) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return -1;
                    }
                    if ((j2 & 4294967296L) != 0) {
                        return 100;
                    }
                    if ((j2 & 2147483648L) == 0 && (j3 & 8192) == 0) {
                        return -1;
                    }
                    this.f29756lL = 142;
                    this.f29747L1iI1 = 3;
                    return 100;
                }
                if ((j2 & 6442450944L) == 0 && (j3 & 8192) == 0) {
                    return -1;
                }
                this.f29756lL = 142;
                this.f29747L1iI1 = 2;
                return 100;
            }
            if ((j3 & 6144) != 0) {
                return 100;
            }
            if ((j2 & 1152921848204230656L) != 0) {
                return 49;
            }
            if ((j2 & 6442450944L) == 0 && (j3 & 8192) == 0) {
                return -1;
            }
            if (this.f29747L1iI1 != 1) {
                this.f29756lL = 142;
                this.f29747L1iI1 = 1;
            }
            return 100;
        }
        if ((j3 & 32) != 0) {
            return 36;
        }
        if ((j2 & 2305983746702049280L) != 0) {
            return 40;
        }
        if ((j2 & 145276272354787328L) != 0) {
            return 43;
        }
        if ((j2 & 1152921882563969024L) != 0) {
            return 50;
        }
        if ((j2 & 6442450944L) == 0 && (j3 & 14336) == 0) {
            return -1;
        }
        this.f29756lL = 142;
        return 100;
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public final int m9871i1I1I1l(int i, long j, long j2, long j3) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return -1;
                    }
                    if ((j2 & 4294967296L) != 0) {
                        return 106;
                    }
                    if ((j2 & 2147483648L) == 0 && (j3 & 8192) == 0) {
                        return -1;
                    }
                    this.f29756lL = 142;
                    this.f29747L1iI1 = 3;
                    return 106;
                }
                if ((j2 & 6442450944L) == 0 && (j3 & 8192) == 0) {
                    return -1;
                }
                this.f29756lL = 142;
                this.f29747L1iI1 = 2;
                return 106;
            }
            if ((j3 & 6144) != 0) {
                return 106;
            }
            if ((j2 & 1152921848204230656L) != 0) {
                return 55;
            }
            if ((j2 & 6442450944L) == 0 && (j3 & 8192) == 0) {
                return -1;
            }
            if (this.f29747L1iI1 != 1) {
                this.f29756lL = 142;
                this.f29747L1iI1 = 1;
            }
            return 106;
        }
        if ((j3 & 32) != 0) {
            return 2;
        }
        if ((j2 & 6442450944L) == 0 && (j3 & 14336) == 0) {
            if ((j2 & 2305983746702049280L) != 0) {
                return 46;
            }
            if ((j2 & 1152921882563969024L) != 0) {
                return 56;
            }
            if ((j2 & 145276272354787328L) != 0) {
                return 49;
            }
            if ((j2 & 8796093022208L) == 0 && (j3 & 2) == 0) {
                return -1;
            }
            return 44;
        }
        this.f29756lL = 142;
        return 106;
    }
}
