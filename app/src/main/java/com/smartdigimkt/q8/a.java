package com.smartdigimkt.q8;

import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class a implements d {
    private static final String b = "a";
    private com.smartdigimkt.y4.c a;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.smartdigimkt.q8.d r3, java.lang.String r4, java.lang.String r5, com.smartdigimkt.sdk.api.AdError r6) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.q8.a.a(com.smartdigimkt.q8.d, java.lang.String, java.lang.String, com.smartdigimkt.sdk.api.AdError):void");
    }

    @Override // com.smartdigimkt.q8.d
    public void onAdLoadFail(AdError adError) {
    }

    @Override // com.smartdigimkt.q8.d
    public void onAdLoadTimeout() {
    }

    @Override // com.smartdigimkt.q8.d
    public void onAdPlayFailed(AdError adError) {
    }

    @Override // com.smartdigimkt.q8.d
    public void onAdClick() {
        a("onAdClick");
    }

    @Override // com.smartdigimkt.q8.d
    public void onAdClose() {
        a("onAdClose");
    }

    @Override // com.smartdigimkt.q8.d
    public void onAdLoaded() {
        a("onAdLoaded");
    }

    @Override // com.smartdigimkt.q8.d
    public void onAdPlayEnd() {
        a("onAdPlayEnd");
    }

    @Override // com.smartdigimkt.q8.d
    public void onAdPlayStart() {
        a("onAdPlayStart");
    }

    @Override // com.smartdigimkt.q8.d
    public void onAdReward() {
        a("onAdReward");
    }

    @Override // com.smartdigimkt.q8.d
    public void onAdShow() {
        a("onAdShow");
    }

    @Override // com.smartdigimkt.q8.d
    public void onDeeplinkCallback(boolean z) {
        a("onDeeplinkCallback");
    }

    @Override // com.smartdigimkt.q8.d
    public void a(com.smartdigimkt.y4.c cVar) {
        this.a = cVar;
    }

    @Override // com.smartdigimkt.q8.d
    public void a(AdError adError) {
        com.smartdigimkt.i7.d.a(this.a, adError);
    }

    private void a(String str) {
        com.smartdigimkt.n8.d.a(this.a, str);
    }
}
