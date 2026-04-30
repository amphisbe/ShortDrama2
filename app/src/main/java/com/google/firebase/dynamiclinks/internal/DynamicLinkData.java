package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@SafeParcelable.Class(creator = "DynamicLinkDataCreator")
public class DynamicLinkData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DynamicLinkData> CREATOR = new p008II1LL.IL1Iii();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Bundle f7481IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f7482L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public long f7483LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f7484ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public Uri f7485lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f7486;

    public Uri I1() {
        return this.f7485lliiI1;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public Bundle m6671I() {
        Bundle bundle = this.f7481IIiI;
        return bundle == null ? new Bundle() : bundle;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public String m6672LlLiLL() {
        return this.f7484ill;
    }

    public String iI() {
        return this.f7486;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public int m6673iiIIi11() {
        return this.f7482L11;
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public long m6674ili11() {
        return this.f7483LlIl;
    }

    public void lL(long j) {
        this.f7483LlIl = j;
    }

    public DynamicLinkData(String str, String str2, int i, long j, Bundle bundle, Uri uri) {
        this.f7484ill = str;
        this.f7486 = str2;
        this.f7482L11 = i;
        this.f7483LlIl = j;
        this.f7481IIiI = bundle;
        this.f7485lliiI1 = uri;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p008II1LL.IL1Iii.I1I(this, parcel, i);
    }
}
