package p139il1Li;

import android.os.Build;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class L1iI1 implements iILLL1 {

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final IL1Iii f16561iILLL1 = new IL1Iii(null);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f30794I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30795IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f30796ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Boolean f30797Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f16562IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f16563lLi1LL;

    public static final class IL1Iii {
        public IL1Iii() {
        }

        public /* synthetic */ IL1Iii(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final String IL1Iii() {
            try {
                return System.getProperty("os.version");
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public L1iI1(li11 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f30795IL1Iii = "Android";
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        this.f30796ILil = RELEASE;
        String ID = Build.ID;
        Intrinsics.checkNotNullExpressionValue(ID, "ID");
        this.f30794I1I = ID;
        this.f16562IL = IL1Iii.IL1Iii();
        this.f30797Ilil = provider.i();
        provider.E();
        this.f16563lLi1LL = null;
    }

    @Override // p139il1Li.iILLL1
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.f30795IL1Iii;
        if (str != null && str.length() != 0) {
            jSONObject.put("name", this.f30795IL1Iii);
        }
        String str2 = this.f30796ILil;
        if (str2 != null && str2.length() != 0) {
            jSONObject.put("version", this.f30796ILil);
        }
        String str3 = this.f30794I1I;
        if (str3 != null && str3.length() != 0) {
            jSONObject.put(InAppPurchaseConstants.METHOD_BUILD, this.f30794I1I);
        }
        String str4 = this.f16562IL;
        if (str4 != null && str4.length() != 0) {
            jSONObject.put("kernel_version", this.f16562IL);
        }
        Boolean bool = this.f30797Ilil;
        if (bool != null) {
            jSONObject.put("rooted", bool.booleanValue());
        }
        String str5 = this.f16563lLi1LL;
        if (str5 != null) {
            jSONObject.put("theme", str5);
        }
        return jSONObject;
    }
}
