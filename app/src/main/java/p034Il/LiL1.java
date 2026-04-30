package p034Il;

import android.content.Context;
import android.os.Build;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.PlaytimeExtensions;
import io.adjoe.sdk.internal.I11L;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class LiL1 extends AbstractC1212i {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public String f21946I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public boolean f21947I1IILIIL;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final String f819ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final boolean f820I;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public int f21948L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final String f822LIl;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final String f823LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final String f824LlLiLL;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final boolean f21951iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final String f21952iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public String f826iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public String f827iiIIi11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f829ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public String f21954l1Lll;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public boolean f21955lL;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final String f832li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public String f833i11i;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public boolean f21953ill1LI1l = false;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public boolean f830lIIiIlL = false;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public PlaytimeExtensions f834i11LL = null;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final int f835 = Playtime.getVersion();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final String f821L11 = Playtime.getVersionName();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final String f818IIiI = Build.PRODUCT;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final String f831lliiI1 = Build.DEVICE;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final boolean f21949LLL = I11L.m10805LIl();

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final String f825iI1iI = System.getProperty("os.version");

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final int f817I1L11L = Build.VERSION.SDK_INT;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final String f21950i1 = Locale.getDefault().toString();

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final String f828ili11 = "android";

    public final void I1I(String str, String str2) {
        this.f21953ill1LI1l = true;
        this.f827iiIIi11 = str;
        this.f826iILilI = str2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m1207IL(String str, String str2, int i, String str3, boolean z) {
        this.f830lIIiIlL = true;
        this.f21946I1 = str;
        this.f833i11i = str2;
        this.f21948L1iI1 = i;
        this.f21955lL = true;
        this.f21954l1Lll = str3;
        this.f21947I1IILIIL = z;
    }

    public final JSONObject IL1Iii() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("SDKHash", this.f829ill);
        jSONObject.put("SDKVersion", this.f835);
        jSONObject.put("SDKVersionName", this.f821L11);
        jSONObject.put("AppID", this.f823LlIl);
        jSONObject.put("ProductName", this.f818IIiI);
        jSONObject.put("DeviceName", this.f831lliiI1);
        jSONObject.put("IsRooted", this.f21949LLL);
        jSONObject.put("OsVersion", this.f825iI1iI);
        jSONObject.put("ApiLevel", this.f817I1L11L);
        jSONObject.put("DeviceType", this.f819ILLIi);
        jSONObject.put("DisplayResolution", this.f832li11);
        jSONObject.put("Country", this.f21952iIilII1);
        jSONObject.put("LocaleCode", this.f21950i1);
        jSONObject.put("Platform", this.f828ili11);
        jSONObject.put("DeviceIDHash", this.f822LIl);
        jSONObject.put("UsageAllowed", this.f21951iI);
        jSONObject.put("DeviceID", this.f21946I1);
        jSONObject.put("ExternalUserID", this.f824LlLiLL);
        jSONObject.put("Timezone", I11L.i1());
        jSONObject.put("Language", I11L.m10795I1L11L());
        if (this.f21953ill1LI1l) {
            jSONObject.put("ProvidedGender", this.f827iiIIi11);
            jSONObject.put("ProvidedDayOfBirth", this.f826iILilI);
        }
        if (this.f830lIIiIlL) {
            jSONObject.put("AcceptanceDate", this.f833i11i);
            jSONObject.put("AcceptanceVersion", this.f21948L1iI1);
            jSONObject.put("Accepted", this.f21955lL);
            if (this.f820I && !AbstractC1215lL.I1I(this.f21954l1Lll)) {
                jSONObject.put("Apps", this.f21954l1Lll);
            }
            jSONObject.put("FullAppList", this.f21947I1IILIIL);
        }
        PlaytimeExtensions playtimeExtensions = this.f834i11LL;
        if (playtimeExtensions != null) {
            jSONObject.put("Extension", playtimeExtensions.toJson());
        }
        return jSONObject;
    }

    public final void ILil(PlaytimeExtensions playtimeExtensions) {
        this.f834i11LL = playtimeExtensions;
    }

    public LiL1(Context context, String str, String str2, String str3, String str4, String str5, boolean z) {
        this.f829ill = str;
        this.f823LlIl = context.getPackageName();
        this.f819ILLIi = I11L.m10797ILLIi(context);
        this.f832li11 = str2;
        this.f21952iIilII1 = I11L.m10803L11(context);
        this.f822LIl = str3;
        this.f21951iI = I11L.m10830i11LL(context);
        this.f21946I1 = str4;
        this.f824LlLiLL = AbstractC1215lL.ILil(str5, null);
        this.f820I = z;
    }
}
