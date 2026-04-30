package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.VideoEventListener;
import com.safedk.android.internal.special.SpecialsBridge;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final InMobiNative f25185IL1Iii;

    public String I1I() {
        return this.f25185IL1Iii.getAdDescription();
    }

    public void IL1Iii() {
        this.f25185IL1Iii.destroy();
    }

    public void ILL(byte[] bArr) {
        this.f25185IL1Iii.load(bArr);
    }

    public String ILil() {
        return this.f25185IL1Iii.getAdCtaText();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m4496ILl(Map map) {
        this.f25185IL1Iii.setExtras(map);
    }

    public String Ilil() {
        return this.f25185IL1Iii.getAdLandingPageUrl();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m4497IL() {
        return this.f25185IL1Iii.getAdIconUrl();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public View m4498IiL(Context context, View view, ViewGroup viewGroup, Integer num) {
        return this.f25185IL1Iii.getPrimaryViewOfWidth(context, view, viewGroup, num.intValue());
    }

    public void Lil(String str) {
        this.f25185IL1Iii.setKeywords(str);
    }

    public void LlLI1(VideoEventListener videoEventListener) {
        this.f25185IL1Iii.setVideoEventListener(videoEventListener);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m4499Ll1() {
        SpecialsBridge.nativeAdEventListenerOnAdClicked(this.f25185IL1Iii);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Boolean m4500L11I() {
        return this.f25185IL1Iii.isVideo();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public JSONObject m4501iILLL1() {
        return this.f25185IL1Iii.getCustomAdContent();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m4502lIiI() {
        this.f25185IL1Iii.resume();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String m4503lLi1LL() {
        return this.f25185IL1Iii.getAdTitle();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m4504il() {
        this.f25185IL1Iii.load();
    }

    public Lil(InMobiNative inMobiNative) {
        this.f25185IL1Iii = inMobiNative;
    }
}
