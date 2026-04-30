package p139il1Li;

import com.applovin.sdk.AppLovinEventParameters;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: i丨l1Li.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IiL implements iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final HashMap f30790I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30791IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f30792ILil;

    public IiL(li11 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f30791IL1Iii = provider.s();
        this.f30792ILil = provider.h();
        this.f30790I1I = new HashMap();
    }

    @Override // p139il1Li.iILLL1
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("id", this.f30791IL1Iii).put(AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER, this.f30792ILil);
        for (Map.Entry entry : this.f30790I1I.entrySet()) {
            jSONObjectPut.put((String) entry.getKey(), (String) entry.getValue());
        }
        Intrinsics.checkNotNull(jSONObjectPut);
        return jSONObjectPut;
    }
}
