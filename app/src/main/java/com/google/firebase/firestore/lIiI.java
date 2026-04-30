package com.google.firebase.firestore;

/* JADX INFO: renamed from: com.google.firebase.firestore.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class lIiI implements Ll1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Lil f27116IL1Iii;

    /* JADX INFO: renamed from: com.google.firebase.firestore.lIi丨I$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Lil f27117IL1Iii;

        public ILil() {
            this.f27117IL1Iii = C2065ILl.IL1Iii().IL1Iii();
        }

        public lIiI IL1Iii() {
            return new lIiI(this.f27117IL1Iii);
        }
    }

    public lIiI(Lil lil) {
        this.f27116IL1Iii = lil;
    }

    public static ILil ILil() {
        return new ILil();
    }

    public Lil IL1Iii() {
        return this.f27116IL1Iii;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lIiI.class != obj.getClass()) {
            return false;
        }
        return IL1Iii().equals(((lIiI) obj).IL1Iii());
    }

    public int hashCode() {
        return this.f27116IL1Iii.hashCode();
    }

    public String toString() {
        return "MemoryCacheSettings{gcSettings=" + IL1Iii() + "}";
    }
}
