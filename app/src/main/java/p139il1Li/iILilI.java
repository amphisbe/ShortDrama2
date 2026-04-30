package p139il1Li;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: i丨l1Li.iI丨Li丨lI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class iILilI implements iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30840IL1Iii;

    public iILilI(String formatted) {
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        this.f30840IL1Iii = formatted;
    }

    @Override // p139il1Li.iILLL1
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("formatted", this.f30840IL1Iii);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
