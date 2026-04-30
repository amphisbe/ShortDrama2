package p034Il;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.internal.I11L;
import java.util.Map;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class LLL extends AbstractC1212i {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final String f805I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final String f806IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Map f807ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final String f808L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final String f21944LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final String f809LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final String f810iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public Map f21945iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f811ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final String f812lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final String f813li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f814;

    public LLL(String message, String channel, String sessionID, String countryCode, String packageName) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.f811ill = message;
        this.f814 = channel;
        this.f808L11 = sessionID;
        this.f809LlIl = countryCode;
        this.f806IIiI = packageName;
        this.f812lliiI1 = "android";
        this.f21944LLL = "MonetizeSDK";
        this.f810iI1iI = I11L.m10827lliiI1();
        String id = TimeZone.getDefault().getID();
        Intrinsics.checkNotNullExpressionValue(id, "getID(...)");
        this.f805I1L11L = id;
        this.f813li11 = String.valueOf(Playtime.getVersion());
    }

    public final void I1I(Map map) {
        this.f21945iIilII1 = map;
    }

    public final JSONObject IL1Iii() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Platform", this.f812lliiI1);
        jSONObject.put("EventSource", this.f21944LLL);
        jSONObject.put("Message", this.f811ill);
        jSONObject.put(RtspHeaders.TIMESTAMP, this.f810iI1iI);
        jSONObject.put("Timezone", this.f805I1L11L);
        jSONObject.put("Country", this.f809LlIl);
        jSONObject.put("Channel", this.f814);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("AppId", this.f806IIiI);
        jSONObject2.put("CampaignUUID", -1);
        Map map = this.f807ILLIi;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
        }
        jSONObject.put("Context", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("SDKVersion", this.f813li11);
        jSONObject3.put("SessionID", this.f808L11);
        Map map2 = this.f21945iIilII1;
        if (map2 != null) {
            for (Map.Entry entry2 : map2.entrySet()) {
                jSONObject3.put((String) entry2.getKey(), entry2.getValue());
            }
        }
        jSONObject.put("Extra", jSONObject3);
        return jSONObject;
    }

    public final void ILil(Map map) {
        this.f807ILLIi = map;
    }
}
