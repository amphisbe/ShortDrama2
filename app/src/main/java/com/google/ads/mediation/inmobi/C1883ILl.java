package com.google.ads.mediation.inmobi;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.ads.formats.NativeAd;

/* JADX INFO: renamed from: com.google.ads.mediation.inmobi.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C1883ILl extends NativeAd.Image {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final double f25179I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Drawable f25180IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Uri f25181ILil;

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public Drawable getDrawable() {
        return this.f25180IL1Iii;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public double getScale() {
        return this.f25179I1I;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public Uri getUri() {
        return this.f25181ILil;
    }

    public C1883ILl(Drawable drawable, Uri uri, double d) {
        this.f25180IL1Iii = drawable;
        this.f25181ILil = uri;
        this.f25179I1I = d;
    }
}
