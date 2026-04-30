package com.smartdigimkt.h0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class l<T> {
    public T a;
    public com.smartdigimkt.i0.a b;
    public com.smartdigimkt.n0.c c;

    private l(T t, com.smartdigimkt.n0.c cVar) {
        this.b = null;
        this.a = t;
        this.c = cVar;
    }

    public boolean a() {
        return this.b == null;
    }

    public static <T> l<T> a(T t, com.smartdigimkt.n0.c cVar) {
        return new l<>(t, cVar);
    }

    public static <T> l<T> a(com.smartdigimkt.i0.a aVar) {
        return new l<>(aVar);
    }

    private l(com.smartdigimkt.i0.a aVar) {
        this.a = null;
        this.c = null;
        this.b = aVar;
    }
}
