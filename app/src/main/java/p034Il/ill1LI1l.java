package p034Il;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ill1LI1l extends AbstractC1212i {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final String f871IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final String f872L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final String f873LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f874ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final String f875lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f876;

    public final JSONObject IL1Iii() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ClickUUID", this.f874ill);
        jSONObject.put("AppID", this.f876);
        jSONObject.put("CampaignUUID", this.f872L11);
        jSONObject.put("Reason", this.f873LlIl);
        jSONObject.put("ResolvedURL", this.f871IIiI);
        jSONObject.put("TrackingLink", this.f875lliiI1);
        return jSONObject;
    }

    public ill1LI1l(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f874ill = str;
        this.f876 = str2;
        this.f872L11 = str3;
        this.f873LlIl = str4;
        this.f871IIiI = str5;
        this.f875lliiI1 = str6;
    }
}
