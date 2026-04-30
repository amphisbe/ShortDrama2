package p034Il;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: I丨l.丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class C1 extends AbstractC1212i {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final String f897I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final boolean f898IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final String f899ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final boolean f900L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public boolean f901LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final JSONArray f21971LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final boolean f902LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final ArrayList f903LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final boolean f21972i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final JSONObject f21973iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final boolean f904iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final JSONArray f21974iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final String f905ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f906ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final boolean f907lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final String f908li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f909;

    public C1(JSONObject jSONObject) {
        boolean z;
        this.f906ill = jSONObject.optString("ExternalUserID", null);
        this.f909 = jSONObject.optString("UserUUID", null);
        this.f900L11 = jSONObject.optBoolean("IntervalRewardEnabled", false);
        this.f902LlIl = jSONObject.optBoolean("HasCampaigns", false);
        this.f898IIiI = jSONObject.optBoolean("HasPIRCampaigns", false);
        this.f907lliiI1 = jSONObject.optBoolean("IsNewUser", false);
        this.f21971LLL = jSONObject.optJSONArray("Configs");
        this.f904iI1iI = jSONObject.optBoolean("DownloadBundles", true);
        this.f897I1L11L = jSONObject.optString("Gender", null);
        this.f899ILLIi = jSONObject.optString("DayOfBirth", null);
        String strOptString = jSONObject.optString("SDKFeatures", "");
        this.f908li11 = jSONObject.optString("HostedBundleUrl", "");
        if (!strOptString.contains("PostInstallRewards") && !jSONObject.optBoolean("PIREnabled")) {
            z = false;
        } else {
            z = true;
        }
        this.f21972i1 = z;
        this.f905ili11 = jSONObject.optString("SentryLogLevel", "error");
        this.f901LIl = jSONObject.optBoolean("GetUsageCampaigns", true);
        this.f21973iI = jSONObject.optJSONObject("Permission");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Bundles");
        this.f903LlLiLL = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    this.f903LlLiLL.add(new C1210lIII(jSONArrayOptJSONArray.getJSONObject(i)));
                } catch (JSONException e) {
                    iIlL1.m1231il("AdjoeBackend", "Could not read bundles from SDK init Response", e);
                }
            }
        }
        this.f21974iIilII1 = jSONObject.optJSONArray("BundleConfigs");
    }
}
