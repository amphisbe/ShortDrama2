package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;
import com.safedk.android.utils.h;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@AdNetworkIdentifier(packageName = h.f)
public class IronSourceCreativeInfo extends CreativeInfo {
    private static final String Y = "playableAd";
    private static final String Z = "creativeURL&quot;:&quot;";
    private static final String a = "cpvi";
    private static final long serialVersionUID = 0;
    private String aa;
    private String ab;
    private String ac;

    public IronSourceCreativeInfo() {
    }

    public IronSourceCreativeInfo(String id, String creativeId, String clickUrl, String videoUrl, String sdkAdType, String playableAd, BrandSafetyEvent.AdFormatType adFormat, String placementId, String endCardUrl, String sdkVersion, String buyerID) {
        super(BrandSafetyUtils.AdType.INTERSTITIAL, h.f, id, creativeId, clickUrl, videoUrl, sdkAdType, sdkVersion);
        this.aa = playableAd;
        y(playableAd);
        a(adFormat);
        this.K = placementId;
        this.ab = sdkAdType;
        this.ar = buyerID;
        this.W = !TextUtils.isEmpty(playableAd);
        this.at = endCardUrl;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() {
        /*
            r7 = this;
            java.lang.String r0 = r7.N()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L19
            java.lang.String r0 = r7.M()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L17
            goto L19
        L17:
            r0 = 0
            goto L1a
        L19:
            r0 = 1
        L1a:
            if (r0 != 0) goto L54
            java.lang.String r3 = r7.ab
            r4 = -1
            int r5 = r3.hashCode()
            r6 = 3060704(0x2eb3e0, float:4.28896E-39)
            if (r5 == r6) goto L38
            r1 = 1967260497(0x75420351, float:2.4594064E32)
            if (r5 == r1) goto L2e
        L2d:
            goto L41
        L2e:
            java.lang.String r1 = "playableAd"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L2d
            r1 = 1
            goto L42
        L38:
            java.lang.String r5 = "cpvi"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L2d
            goto L42
        L41:
            r1 = -1
        L42:
            if (r1 == 0) goto L4e
            if (r1 == r2) goto L47
            goto L54
        L47:
            java.lang.String r0 = r7.aa
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            goto L54
        L4e:
            java.lang.String r0 = r7.J
            boolean r0 = android.text.TextUtils.isEmpty(r0)
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.infos.IronSourceCreativeInfo.a():boolean");
    }

    public String as() {
        return this.ac;
    }

    public String at() {
        return this.ab;
    }

    public String au() {
        return this.aa;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    public void F(String str) {
        super.F(str);
        if (str != null && str.indexOf(Z) > -1) {
            this.ac = str.split(Z)[1].split("&quot;,&quot;")[0];
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.f
    public JSONObject i() throws JSONException {
        JSONObject jSONObjectI = super.i();
        if (!TextUtils.isEmpty(this.aa)) {
            jSONObjectI.put("playableUrl", this.aa);
        }
        if (!TextUtils.isEmpty(this.ab)) {
            jSONObjectI.put("sdkAdType", this.ab);
        }
        if (!TextUtils.isEmpty(this.ac)) {
            jSONObjectI.put("creativeUrl", this.ac);
        }
        return jSONObjectI;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.f
    public void a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.a(jSONObject);
            this.aa = jSONObject.optString("playableUrl", "");
            this.ab = jSONObject.optString("sdkAdType", "");
            this.ac = jSONObject.optString("creativeUrl", "");
        }
    }
}
