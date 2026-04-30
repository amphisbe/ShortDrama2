package p139il1Li;

import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class i1 implements iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final L11 f30830IL1Iii = new L11();

    @Override // p139il1Li.iILLL1
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("sdk_name", "android");
        jSONObject2.put("version_major", this.f30830IL1Iii.IL1Iii());
        jSONObject2.put("version_minor", this.f30830IL1Iii.ILil());
        jSONObject2.put("version_patchlevel", this.f30830IL1Iii.I1I());
        Unit unit = Unit.INSTANCE;
        jSONObject.put("sdk_info", jSONObject2);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(new JSONObject().put("uuid", "80c6ef9d-2609-30b3-9c41-2b650e98bb9b").put("type", "proguard"));
        jSONObject.put("images", jSONArray);
        return jSONObject;
    }
}
