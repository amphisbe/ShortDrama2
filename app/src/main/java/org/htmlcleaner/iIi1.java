package org.htmlcleaner;

import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.appevents.UserDataStore;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.safedk.android.analytics.brandsafety.m;
import com.smartdigimkt.k6.b;
import com.smartdigimkt.sdk.basead.ui.BaseATView;
import com.smartdigimkt.u3.b;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class iIi1 {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final iIi1 f18952lLi1LL = new IL1Iii(true, true);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f32888I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Map f32889IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Map f32890ILil = new HashMap();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f32891Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f18953IL;

    public static class IL1Iii extends iIi1 {
        public IL1Iii(boolean z, boolean z2) {
            super(z, z2);
        }
    }

    public final void IL1Iii(iIlLiL iillil) {
        iIlLiL iillil2 = (iIlLiL) this.f32889IL1Iii.put(iillil.m15414iILLL1(), iillil);
        if (iillil2 != null) {
            throw new HtmlCleanerException("replaced " + iillil2 + " with " + iillil);
        }
        iIlLiL iillil3 = (iIlLiL) this.f32890ILil.put(Integer.valueOf(iillil.m15412IiL()), iillil);
        if (iillil3 == null) {
            this.f32891Ilil = Math.max(this.f32891Ilil, iillil.m15414iILLL1().length());
            return;
        }
        throw new HtmlCleanerException("replaced " + iillil3 + " with " + iillil);
    }

    public int ILil() {
        return this.f32891Ilil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public iIlLiL m15410IL(int i) {
        return (iIlLiL) this.f32890ILil.get(Integer.valueOf(i));
    }

    public iIi1(boolean z, boolean z2) {
        this.f32888I1I = z;
        this.f18953IL = z2;
        IL1Iii(new iIlLiL(AbstractJsonLexerKt.NULL, 0, "", true));
        IL1Iii(new iIlLiL("nbsp", 160, null, true));
        IL1Iii(new iIlLiL("iexcl", 161, null, true));
        IL1Iii(new iIlLiL("cent", 162, null, true));
        IL1Iii(new iIlLiL("pound", 163, null, true));
        IL1Iii(new iIlLiL("curren", 164, null, true));
        IL1Iii(new iIlLiL("yen", 165, null, true));
        IL1Iii(new iIlLiL("brvbar", 166, null, true));
        IL1Iii(new iIlLiL("sect", 167, null, true));
        IL1Iii(new iIlLiL("uml", 168, null, true));
        IL1Iii(new iIlLiL("copy", 169, null, true));
        IL1Iii(new iIlLiL("ordf", 170, null, true));
        IL1Iii(new iIlLiL("laquo", 171, null, true));
        IL1Iii(new iIlLiL("not", 172, null, true));
        IL1Iii(new iIlLiL("shy", 173, null, true));
        IL1Iii(new iIlLiL("reg", 174, null, true));
        IL1Iii(new iIlLiL("macr", 175, null, true));
        IL1Iii(new iIlLiL("deg", 176, null, true));
        IL1Iii(new iIlLiL("plusmn", 177, null, true));
        IL1Iii(new iIlLiL("sup2", 178, null, true));
        IL1Iii(new iIlLiL("sup3", 179, null, true));
        IL1Iii(new iIlLiL("acute", SubsamplingScaleImageView.ORIENTATION_180, null, true));
        IL1Iii(new iIlLiL("micro", 181, null, true));
        IL1Iii(new iIlLiL("para", 182, null, true));
        IL1Iii(new iIlLiL("middot", 183, null, true));
        IL1Iii(new iIlLiL("cedil", 184, null, true));
        IL1Iii(new iIlLiL("sup1", 185, null, true));
        IL1Iii(new iIlLiL("ordm", 186, null, true));
        IL1Iii(new iIlLiL("raquo", 187, null, true));
        IL1Iii(new iIlLiL("frac14", 188, null, true));
        IL1Iii(new iIlLiL("frac12", 189, null, true));
        IL1Iii(new iIlLiL("frac34", FacebookRequestErrorClassification.EC_INVALID_TOKEN, null, true));
        IL1Iii(new iIlLiL("iquest", 191, null, true));
        IL1Iii(new iIlLiL("Agrave", 192, null, true));
        IL1Iii(new iIlLiL("Aacute", 193, null, true));
        IL1Iii(new iIlLiL("Acirc", 194, null, true));
        IL1Iii(new iIlLiL("Atilde", 195, null, true));
        IL1Iii(new iIlLiL("Auml", 196, null, true));
        IL1Iii(new iIlLiL("Aring", 197, null, true));
        IL1Iii(new iIlLiL("AElig", 198, null, true));
        IL1Iii(new iIlLiL("Ccedil", 199, null, true));
        IL1Iii(new iIlLiL("Egrave", 200, null, true));
        IL1Iii(new iIlLiL("Eacute", 201, null, true));
        IL1Iii(new iIlLiL("Ecirc", 202, null, true));
        IL1Iii(new iIlLiL("Euml", 203, null, true));
        IL1Iii(new iIlLiL("Igrave", 204, null, true));
        IL1Iii(new iIlLiL("Iacute", 205, null, true));
        IL1Iii(new iIlLiL("Icirc", 206, null, true));
        IL1Iii(new iIlLiL("Iuml", 207, null, true));
        IL1Iii(new iIlLiL("ETH", 208, null, true));
        IL1Iii(new iIlLiL("Ntilde", 209, null, true));
        IL1Iii(new iIlLiL("Ograve", 210, null, true));
        IL1Iii(new iIlLiL("Oacute", BaseATView.g.J, null, true));
        IL1Iii(new iIlLiL("Ocirc", 212, null, true));
        IL1Iii(new iIlLiL("Otilde", Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, null, true));
        IL1Iii(new iIlLiL("Ouml", Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, null, true));
        IL1Iii(new iIlLiL("times", Sdk.SDKError.Reason.AD_RESPONSE_EMPTY_VALUE, null, true));
        IL1Iii(new iIlLiL("Oslash", Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, null, true));
        IL1Iii(new iIlLiL("Ugrave", Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, null, true));
        IL1Iii(new iIlLiL("Uacute", Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, null, true));
        IL1Iii(new iIlLiL("Ucirc", Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, null, true));
        IL1Iii(new iIlLiL("Uuml", Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, null, true));
        IL1Iii(new iIlLiL("Yacute", Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE, null, true));
        IL1Iii(new iIlLiL("THORN", Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, null, true));
        IL1Iii(new iIlLiL("szlig", Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, null, true));
        IL1Iii(new iIlLiL("agrave", 224, null, true));
        IL1Iii(new iIlLiL("aacute", Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE, null, true));
        IL1Iii(new iIlLiL("acirc", Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, null, true));
        IL1Iii(new iIlLiL("atilde", 227, null, true));
        IL1Iii(new iIlLiL("auml", 228, null, true));
        IL1Iii(new iIlLiL("aring", 229, null, true));
        IL1Iii(new iIlLiL("aelig", 230, null, true));
        IL1Iii(new iIlLiL("ccedil", 231, null, true));
        IL1Iii(new iIlLiL("egrave", 232, null, true));
        IL1Iii(new iIlLiL("eacute", 233, null, true));
        IL1Iii(new iIlLiL("ecirc", 234, null, true));
        IL1Iii(new iIlLiL("euml", 235, null, true));
        IL1Iii(new iIlLiL("igrave", 236, null, true));
        IL1Iii(new iIlLiL("iacute", 237, null, true));
        IL1Iii(new iIlLiL("icirc", 238, null, true));
        IL1Iii(new iIlLiL("iuml", 239, null, true));
        IL1Iii(new iIlLiL("eth", 240, null, true));
        IL1Iii(new iIlLiL("ntilde", 241, null, true));
        IL1Iii(new iIlLiL("ograve", 242, null, true));
        IL1Iii(new iIlLiL("oacute", 243, null, true));
        IL1Iii(new iIlLiL("ocirc", 244, null, true));
        IL1Iii(new iIlLiL("otilde", 245, null, true));
        IL1Iii(new iIlLiL("ouml", 246, null, true));
        IL1Iii(new iIlLiL("divide", 247, null, true));
        IL1Iii(new iIlLiL("oslash", 248, null, true));
        IL1Iii(new iIlLiL("ugrave", 249, null, true));
        IL1Iii(new iIlLiL("uacute", ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, null, true));
        IL1Iii(new iIlLiL("ucirc", 251, null, true));
        IL1Iii(new iIlLiL("uuml", 252, null, true));
        IL1Iii(new iIlLiL("yacute", 253, null, true));
        IL1Iii(new iIlLiL("thorn", 254, null, true));
        IL1Iii(new iIlLiL("yuml", 255, null, true));
        IL1Iii(new iIlLiL("OElig", 338, null, true));
        IL1Iii(new iIlLiL("oelig", 339, null, true));
        IL1Iii(new iIlLiL("Scaron", 352, null, true));
        IL1Iii(new iIlLiL("scaron", 353, null, true));
        IL1Iii(new iIlLiL("Yuml", 376, null, true));
        IL1Iii(new iIlLiL("fnof", 402, null, true));
        IL1Iii(new iIlLiL("circ", 710, null, true));
        IL1Iii(new iIlLiL("tilde", 732, null, true));
        if (this.f32888I1I) {
            IL1Iii(new iIlLiL("Alpha", 913, null, true));
            IL1Iii(new iIlLiL("Beta", 914, null, true));
            IL1Iii(new iIlLiL(ExifInterface.TAG_GAMMA, 915, null, true));
            IL1Iii(new iIlLiL("Delta", 916, null, true));
            IL1Iii(new iIlLiL("Epsilon", 917, null, true));
            IL1Iii(new iIlLiL("Zeta", 918, null, true));
            IL1Iii(new iIlLiL("Eta", 919, null, true));
            IL1Iii(new iIlLiL("Theta", 920, null, true));
            IL1Iii(new iIlLiL("Iota", 921, null, true));
            IL1Iii(new iIlLiL("Kappa", 922, null, true));
            IL1Iii(new iIlLiL("Lambda", 923, null, true));
            IL1Iii(new iIlLiL("Mu", 924, null, true));
            IL1Iii(new iIlLiL("Nu", 925, null, true));
            IL1Iii(new iIlLiL("Xi", 926, null, true));
            IL1Iii(new iIlLiL("Omicron", 927, null, true));
            IL1Iii(new iIlLiL("Pi", 928, null, true));
            IL1Iii(new iIlLiL("Rho", 929, null, true));
            IL1Iii(new iIlLiL("Sigma", 931, null, true));
            IL1Iii(new iIlLiL("Tau", 932, null, true));
            IL1Iii(new iIlLiL("Upsilon", 933, null, true));
            IL1Iii(new iIlLiL("Phi", 934, null, true));
            IL1Iii(new iIlLiL("Chi", 935, null, true));
            IL1Iii(new iIlLiL("Psi", 936, null, true));
            IL1Iii(new iIlLiL("Omega", 937, null, true));
            IL1Iii(new iIlLiL("alpha", 945, null, true));
            IL1Iii(new iIlLiL("beta", 946, null, true));
            IL1Iii(new iIlLiL("gamma", 947, null, true));
            IL1Iii(new iIlLiL("delta", 948, null, true));
            IL1Iii(new iIlLiL("epsilon", 949, null, true));
            IL1Iii(new iIlLiL("zeta", 950, null, true));
            IL1Iii(new iIlLiL("eta", 951, null, true));
            IL1Iii(new iIlLiL("theta", 952, null, true));
            IL1Iii(new iIlLiL("iota", 953, null, true));
            IL1Iii(new iIlLiL("kappa", 954, null, true));
            IL1Iii(new iIlLiL("lambda", 955, null, true));
            IL1Iii(new iIlLiL("mu", 956, null, true));
            IL1Iii(new iIlLiL("nu", 957, null, true));
            IL1Iii(new iIlLiL("xi", 958, null, true));
            IL1Iii(new iIlLiL("omicron", 959, null, true));
            IL1Iii(new iIlLiL("pi", 960, null, true));
            IL1Iii(new iIlLiL("rho", 961, null, true));
            IL1Iii(new iIlLiL("sigmaf", 962, null, true));
            IL1Iii(new iIlLiL("sigma", 963, null, true));
            IL1Iii(new iIlLiL("tau", 964, null, true));
            IL1Iii(new iIlLiL("upsilon", 965, null, true));
            IL1Iii(new iIlLiL("phi", 966, null, true));
            IL1Iii(new iIlLiL("chi", 967, null, true));
            IL1Iii(new iIlLiL("psi", 968, null, true));
            IL1Iii(new iIlLiL("omega", 969, null, true));
            IL1Iii(new iIlLiL("thetasym", 977, null, true));
            IL1Iii(new iIlLiL("upsih", 978, null, true));
            IL1Iii(new iIlLiL("piv", 982, null, true));
        }
        IL1Iii(new iIlLiL("ensp", 8194, null, true));
        IL1Iii(new iIlLiL("emsp", 8195, null, true));
        IL1Iii(new iIlLiL("thinsp", 8201, null, true));
        IL1Iii(new iIlLiL("zwnj", 8204, null, true));
        IL1Iii(new iIlLiL("zwj", 8205, null, true));
        IL1Iii(new iIlLiL("lrm", 8206, null, true));
        IL1Iii(new iIlLiL("rlm", 8207, null, true));
        IL1Iii(new iIlLiL("ndash", 8211, null, true));
        IL1Iii(new iIlLiL("mdash", 8212, null, true));
        IL1Iii(new iIlLiL("lsquo", 8216, null, true));
        IL1Iii(new iIlLiL("rsquo", 8217, null, true));
        IL1Iii(new iIlLiL("sbquo", 8218, null, true));
        IL1Iii(new iIlLiL("ldquo", 8220, null, true));
        IL1Iii(new iIlLiL("rdquo", 8221, null, true));
        IL1Iii(new iIlLiL("bdquo", 8222, null, true));
        IL1Iii(new iIlLiL("dagger", 8224, null, true));
        IL1Iii(new iIlLiL("Dagger", 8225, null, true));
        IL1Iii(new iIlLiL("bull", 8226, null, true));
        IL1Iii(new iIlLiL("hellip", 8230, null, true));
        IL1Iii(new iIlLiL("permil", 8240, null, true));
        IL1Iii(new iIlLiL("prime", 8242, null, true));
        IL1Iii(new iIlLiL("Prime", 8243, null, true));
        IL1Iii(new iIlLiL("lsaquo", 8249, null, true));
        IL1Iii(new iIlLiL("rsaquo", 8250, null, true));
        IL1Iii(new iIlLiL("oline", 8254, null, true));
        IL1Iii(new iIlLiL("frasl", 8260, null, true));
        IL1Iii(new iIlLiL("euro", 8364, null, true));
        IL1Iii(new iIlLiL("image", 8465, null, true));
        IL1Iii(new iIlLiL("weierp", 8472, null, true));
        IL1Iii(new iIlLiL("real", 8476, null, true));
        IL1Iii(new iIlLiL("trade", 8482, null, true));
        IL1Iii(new iIlLiL("alefsym", 8501, null, true));
        IL1Iii(new iIlLiL("larr", 8592, null, true));
        IL1Iii(new iIlLiL("uarr", 8593, null, true));
        IL1Iii(new iIlLiL("rarr", 8594, null, true));
        IL1Iii(new iIlLiL("darr", 8595, null, true));
        IL1Iii(new iIlLiL("harr", 8596, null, true));
        IL1Iii(new iIlLiL("crarr", 8629, null, true));
        IL1Iii(new iIlLiL("lArr", 8656, null, true));
        IL1Iii(new iIlLiL("uArr", 8657, null, true));
        IL1Iii(new iIlLiL("rArr", 8658, null, true));
        IL1Iii(new iIlLiL("dArr", 8659, null, true));
        IL1Iii(new iIlLiL("hArr", 8660, null, true));
        if (this.f18953IL) {
            IL1Iii(new iIlLiL("forall", 8704, null, true));
            IL1Iii(new iIlLiL("part", 8706, null, true));
            IL1Iii(new iIlLiL("exist", 8707, null, true));
            IL1Iii(new iIlLiL("empty", 8709, null, true));
            IL1Iii(new iIlLiL("nabla", 8711, null, true));
            IL1Iii(new iIlLiL("isin", 8712, null, true));
            IL1Iii(new iIlLiL("notin", 8713, null, true));
            IL1Iii(new iIlLiL("ni", 8715, null, true));
            IL1Iii(new iIlLiL("prod", 8719, null, true));
            IL1Iii(new iIlLiL("sum", 8721, null, true));
            IL1Iii(new iIlLiL("minus", 8722, null, true));
            IL1Iii(new iIlLiL("lowast", 8727, null, true));
            IL1Iii(new iIlLiL("radic", 8730, null, true));
            IL1Iii(new iIlLiL("prop", 8733, null, true));
            IL1Iii(new iIlLiL("infin", 8734, null, true));
            IL1Iii(new iIlLiL("ang", 8736, null, true));
            IL1Iii(new iIlLiL("and", 8743, null, true));
            IL1Iii(new iIlLiL("or", 8744, null, true));
            IL1Iii(new iIlLiL(b.a.B, 8745, null, true));
            IL1Iii(new iIlLiL("cup", 8746, null, true));
            IL1Iii(new iIlLiL(m.w, 8747, null, true));
            IL1Iii(new iIlLiL("there4", 8756, null, true));
            IL1Iii(new iIlLiL("sim", 8764, null, true));
            IL1Iii(new iIlLiL("cong", 8773, null, true));
            IL1Iii(new iIlLiL("asymp", 8776, null, true));
            IL1Iii(new iIlLiL("ne", 8800, null, true));
            IL1Iii(new iIlLiL("equiv", 8801, null, true));
            IL1Iii(new iIlLiL("le", 8804, null, true));
            IL1Iii(new iIlLiL(UserDataStore.GENDER, 8805, null, true));
            IL1Iii(new iIlLiL(AuthenticationTokenClaims.JSON_KEY_SUB, 8834, null, true));
            IL1Iii(new iIlLiL("sup", 8835, null, true));
            IL1Iii(new iIlLiL("nsub", 8836, null, true));
            IL1Iii(new iIlLiL("sube", 8838, null, true));
            IL1Iii(new iIlLiL("supe", 8839, null, true));
            IL1Iii(new iIlLiL("oplus", 8853, null, true));
            IL1Iii(new iIlLiL("otimes", 8855, null, true));
            IL1Iii(new iIlLiL("perp", 8869, null, true));
            IL1Iii(new iIlLiL("sdot", 8901, null, true));
            IL1Iii(new iIlLiL("lceil", 8968, null, true));
            IL1Iii(new iIlLiL("rceil", 8969, null, true));
            IL1Iii(new iIlLiL("lfloor", 8970, null, true));
            IL1Iii(new iIlLiL("rfloor", 8971, null, true));
            IL1Iii(new iIlLiL(b.c.j, 9001, null, true));
            IL1Iii(new iIlLiL("rang", 9002, null, true));
            IL1Iii(new iIlLiL("loz", 9674, null, true));
            IL1Iii(new iIlLiL("spades", 9824, null, true));
            IL1Iii(new iIlLiL("clubs", 9827, null, true));
            IL1Iii(new iIlLiL("hearts", 9829, null, true));
            IL1Iii(new iIlLiL("diams", 9830, null, true));
        }
        IL1Iii(new iIlLiL("amp", 38, null, false));
        IL1Iii(new iIlLiL("lt", 60, null, false));
        IL1Iii(new iIlLiL("gt", 62, null, false));
        IL1Iii(new iIlLiL("quot", 34, null, false));
        IL1Iii(new iIlLiL("apos", 39, "'", false));
    }

    public iIlLiL I1I(String str) {
        String strSubstring;
        if (str.length() == 0) {
            return null;
        }
        int i = 0;
        if (str.charAt(0) == '&') {
            i = 1;
        }
        int iIndexOf = str.indexOf(59);
        if (iIndexOf < 0) {
            strSubstring = str.substring(i);
        } else {
            strSubstring = str.substring(i, iIndexOf);
        }
        return (iIlLiL) this.f32889IL1Iii.get(strSubstring);
    }
}
