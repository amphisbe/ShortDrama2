package com.google.ads.mediation.inmobi;

import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.WatermarkData;
import java.util.Map;

/* JADX INFO: renamed from: com.google.ads.mediation.inmobi.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Ll1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final InMobiInterstitial f25186IL1Iii;

    public void I1I(byte[] bArr) {
        this.f25186IL1Iii.load(bArr);
    }

    public Boolean IL1Iii() {
        return Boolean.valueOf(this.f25186IL1Iii.isReady());
    }

    public void ILil() {
        this.f25186IL1Iii.load();
    }

    public void Ilil(String str) {
        this.f25186IL1Iii.setKeywords(str);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m4506IL(Map map) {
        this.f25186IL1Iii.setExtras(map);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m4507iILLL1() {
        this.f25186IL1Iii.show();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m4508lLi1LL(WatermarkData watermarkData) {
        this.f25186IL1Iii.setWatermarkData(watermarkData);
    }

    public Ll1(InMobiInterstitial inMobiInterstitial) {
        this.f25186IL1Iii = inMobiInterstitial;
    }
}
