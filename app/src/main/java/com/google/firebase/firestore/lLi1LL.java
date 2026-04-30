package com.google.firebase.firestore;

import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: com.google.firebase.firestore.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f27120I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f27121IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final boolean f27122ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Ll1 f27123Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f7507IL;

    /* JADX INFO: renamed from: com.google.firebase.firestore.l丨Li1LL$ILil */
    public static final class ILil {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public Ll1 f27127Ilil;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f7509lLi1LL = false;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f27125IL1Iii = "firestore.googleapis.com";

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public boolean f27126ILil = true;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f27124I1I = true;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public long f7508IL = 104857600;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public lLi1LL m6691lLi1LL() {
            if (this.f27126ILil || !this.f27125IL1Iii.equals("firestore.googleapis.com")) {
                return new lLi1LL(this);
            }
            throw new IllegalStateException("You can't set the 'sslEnabled' setting unless you also set a non-default 'host'.");
        }
    }

    public lLi1LL(ILil iLil) {
        this.f27121IL1Iii = iLil.f27125IL1Iii;
        this.f27122ILil = iLil.f27126ILil;
        this.f27120I1I = iLil.f27124I1I;
        this.f7507IL = iLil.f7508IL;
        this.f27123Ilil = iLil.f27127Ilil;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lLi1LL.class != obj.getClass()) {
            return false;
        }
        lLi1LL lli1ll = (lLi1LL) obj;
        if (this.f27122ILil == lli1ll.f27122ILil && this.f27120I1I == lli1ll.f27120I1I && this.f7507IL == lli1ll.f7507IL && this.f27121IL1Iii.equals(lli1ll.f27121IL1Iii)) {
            return Objects.equals(this.f27123Ilil, lli1ll.f27123Ilil);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((this.f27121IL1Iii.hashCode() * 31) + (this.f27122ILil ? 1 : 0)) * 31) + (this.f27120I1I ? 1 : 0)) * 31;
        long j = this.f7507IL;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Ll1 ll1 = this.f27123Ilil;
        return i + (ll1 != null ? ll1.hashCode() : 0);
    }

    public String toString() {
        if (("FirebaseFirestoreSettings{host=" + this.f27121IL1Iii + ", sslEnabled=" + this.f27122ILil + ", persistenceEnabled=" + this.f27120I1I + ", cacheSizeBytes=" + this.f7507IL + ", cacheSettings=" + this.f27123Ilil) == null) {
            return AbstractJsonLexerKt.NULL;
        }
        return this.f27123Ilil.toString() + "}";
    }
}
