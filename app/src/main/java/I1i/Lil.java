package I1i;

import I1i.lLi1LL;
import com.smartdigimkt.o1.b;
import org.json.JSONObject;
import p116il1L.InterfaceC1060;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Lil implements ILL {
    public static lLi1LL.ILil I1I(JSONObject jSONObject) {
        return new lLi1LL.ILil(jSONObject.optInt("max_custom_exception_events", 8), 4);
    }

    public static lLi1LL.IL1Iii ILil(JSONObject jSONObject) {
        return new lLi1LL.IL1Iii(jSONObject.optBoolean("collect_reports", true), jSONObject.optBoolean("collect_anrs", false), jSONObject.optBoolean("collect_build_ids", false));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static long m185IL(InterfaceC1060 interfaceC1060, long j, JSONObject jSONObject) {
        return jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : interfaceC1060.IL1Iii() + (j * 1000);
    }

    @Override // I1i.ILL
    public lLi1LL IL1Iii(InterfaceC1060 interfaceC1060, JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("settings_version", 0);
        int iOptInt2 = jSONObject.optInt("cache_duration", b.l2);
        return new lLi1LL(m185IL(interfaceC1060, iOptInt2, jSONObject), jSONObject.has("session") ? I1I(jSONObject.getJSONObject("session")) : I1I(new JSONObject()), ILil(jSONObject.getJSONObject("features")), iOptInt, iOptInt2, jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d), jSONObject.optDouble("on_demand_backoff_base", 1.2d), jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60));
    }
}
