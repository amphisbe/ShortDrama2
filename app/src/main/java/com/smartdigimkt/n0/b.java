package com.smartdigimkt.n0;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class b {
    private final int a;
    private final List<com.smartdigimkt.k0.c> b;
    private final InputStream c;

    public b(int i, List<com.smartdigimkt.k0.c> list) {
        this(i, list, null);
    }

    public b(int i, List<com.smartdigimkt.k0.c> list, InputStream inputStream) {
        this.a = i;
        this.b = list;
        this.c = inputStream;
    }

    public final InputStream a() {
        return this.c;
    }

    public final List<com.smartdigimkt.k0.c> b() {
        return Collections.unmodifiableList(this.b);
    }

    public final int c() {
        return this.a;
    }
}
