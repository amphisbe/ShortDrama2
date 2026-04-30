package p139il1Li;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class LLL implements iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f30816I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30817IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f30818ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f30819Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f16586IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String f16587iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f16588lLi1LL;

    public LLL(li11 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        provider.v();
        this.f30817IL1Iii = null;
        this.f30818ILil = provider.mo10962ILl();
        this.f30816I1I = provider.a();
        this.f16586IL = provider.g();
        this.f30819Ilil = provider.k();
        this.f16588lLi1LL = provider.mo10968lIiI();
        provider.ILil();
        this.f16587iILLL1 = "production";
    }

    @Override // p139il1Li.iILLL1
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.f30817IL1Iii;
        if (str != null) {
            jSONObject.put("app_start_time", str);
        }
        String str2 = this.f30818ILil;
        if (str2 != null) {
            jSONObject.put("device_app_hash", str2);
        }
        String str3 = this.f30816I1I;
        if (str3 != null) {
            jSONObject.put("build_type", str3);
        }
        String str4 = this.f16586IL;
        if (str4 != null) {
            jSONObject.put("app_identifier", str4);
        }
        String str5 = this.f30819Ilil;
        if (str5 != null) {
            jSONObject.put("app_name", str5);
        }
        String str6 = this.f16588lLi1LL;
        if (str6 != null) {
            jSONObject.put("app_version", str6);
        }
        String str7 = this.f16587iILLL1;
        if (str7 != null) {
            jSONObject.put("app_build", str7);
        }
        return jSONObject;
    }
}
