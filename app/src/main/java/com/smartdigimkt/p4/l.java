package com.smartdigimkt.p4;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class l {
    private String[] a;
    private boolean b;
    private boolean c;

    public synchronized void a(String... strArr) {
        a.b(!this.b, "Cannot set libraries after loading");
        this.a = strArr;
    }

    public l(String... strArr) {
        this.a = strArr;
    }

    public synchronized boolean a() {
        if (this.b) {
            return this.c;
        }
        this.b = true;
        try {
            for (String str : this.a) {
                System.loadLibrary(str);
            }
            this.c = true;
        } catch (UnsatisfiedLinkError unused) {
        }
        return this.c;
    }
}
