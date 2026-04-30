package com.google.firebase.firestore;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: com.google.firebase.firestore.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class llL1ii implements Ll1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f27118IL1Iii;

    /* JADX INFO: renamed from: com.google.firebase.firestore.ll丨L1ii$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public long f27119IL1Iii;

        public ILil() {
            this.f27119IL1Iii = 104857600L;
        }

        public llL1ii IL1Iii() {
            return new llL1ii(this.f27119IL1Iii);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && llL1ii.class == obj.getClass() && this.f27118IL1Iii == ((llL1ii) obj).f27118IL1Iii;
    }

    public llL1ii(long j) {
        this.f27118IL1Iii = j;
    }

    public static ILil IL1Iii() {
        return new ILil();
    }

    public int hashCode() {
        long j = this.f27118IL1Iii;
        return (int) (j ^ (j >>> 32));
    }

    public String toString() {
        return "PersistentCacheSettings{sizeBytes=" + this.f27118IL1Iii + AbstractJsonLexerKt.END_OBJ;
    }
}
