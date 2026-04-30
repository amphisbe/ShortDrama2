package com.google.ads.mediation.inmobi;

import android.view.ViewGroup;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.listeners.BannerAdEventListener;
import java.util.Map;

/* JADX INFO: renamed from: com.google.ads.mediation.inmobi.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final InMobiBanner f25195IL1Iii;

    public void I1I(byte[] bArr) {
        this.f25195IL1Iii.load(bArr);
    }

    public InMobiBanner IL1Iii() {
        return this.f25195IL1Iii;
    }

    public void ILil() {
        this.f25195IL1Iii.load();
    }

    public void Ilil(Boolean bool) {
        this.f25195IL1Iii.setEnableAutoRefresh(bool.booleanValue());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m4511IL(InMobiBanner.AnimationType animationType) {
        this.f25195IL1Iii.setAnimationType(animationType);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m4512IiL(ViewGroup.LayoutParams layoutParams) {
        this.f25195IL1Iii.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m4513L11I(BannerAdEventListener bannerAdEventListener) {
        this.f25195IL1Iii.setListener(bannerAdEventListener);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m4514iILLL1(String str) {
        this.f25195IL1Iii.setKeywords(str);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m4515lLi1LL(Map map) {
        this.f25195IL1Iii.setExtras(map);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m4516il(WatermarkData watermarkData) {
        this.f25195IL1Iii.setWatermarkData(watermarkData);
    }

    public lLi1LL(InMobiBanner inMobiBanner) {
        this.f25195IL1Iii = inMobiBanner;
    }
}
