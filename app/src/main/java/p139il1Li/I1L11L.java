package p139il1Li;

import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: i丨l1Li.I1L丨11L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class I1L11L implements iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public LLL f30771I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public LIl f30772IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public L1iI1 f30773ILil;

    public I1L11L(li11 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f30772IL1Iii = new LIl(provider);
        this.f30773ILil = new L1iI1(provider);
        this.f30771I1I = new LLL(provider);
    }

    @Override // p139il1Li.iILLL1
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, this.f30772IL1Iii.a());
        jSONObject.put("os", this.f30773ILil.a());
        jSONObject.put("app", this.f30771I1I.a());
        return jSONObject;
    }
}
