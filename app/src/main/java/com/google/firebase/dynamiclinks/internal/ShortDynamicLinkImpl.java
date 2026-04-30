package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class ShortDynamicLinkImpl extends AbstractSafeParcelable implements p166lilI1.ILil {
    public static final Parcelable.Creator<ShortDynamicLinkImpl> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final List f7487L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Uri f7488ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Uri f7489;

    public static class WarningImpl extends AbstractSafeParcelable {
        public static final Parcelable.Creator<WarningImpl> CREATOR = new ILil();

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f7490ill;

        /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
        public String m6676ili11() {
            return this.f7490ill;
        }

        public WarningImpl(String str) {
            this.f7490ill = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            ILil.I1I(this, parcel, i);
        }
    }

    @Override // p166lilI1.ILil
    public Uri I1I() {
        return this.f7489;
    }

    @Override // p166lilI1.ILil
    public Uri Ilil() {
        return this.f7488ill;
    }

    @Override // p166lilI1.ILil
    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public List mo6675() {
        return this.f7487L11;
    }

    public ShortDynamicLinkImpl(Uri uri, Uri uri2, List list) {
        this.f7488ill = uri;
        this.f7489 = uri2;
        this.f7487L11 = list == null ? new ArrayList() : list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        IL1Iii.I1I(this, parcel, i);
    }
}
