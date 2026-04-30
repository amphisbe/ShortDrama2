package com.google.firebase.firestore;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class LlLI1 implements Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public long f27107IL1Iii;

    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public long f27108IL1Iii;

        public ILil() {
            this.f27108IL1Iii = 104857600L;
        }

        public LlLI1 IL1Iii() {
            return new LlLI1(this.f27108IL1Iii);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && LlLI1.class == obj.getClass() && this.f27107IL1Iii == ((LlLI1) obj).f27107IL1Iii;
    }

    public LlLI1(long j) {
        this.f27107IL1Iii = j;
    }

    public static ILil ILil() {
        return new ILil();
    }

    public long IL1Iii() {
        return this.f27107IL1Iii;
    }

    public int hashCode() {
        long j = this.f27107IL1Iii;
        return (int) (j ^ (j >>> 32));
    }

    public String toString() {
        return "MemoryLruGcSettings{cacheSize=" + IL1Iii() + "}";
    }
}
