package com.inmobi.media;

import com.thinkup.core.common.n.mo;
import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Q3 {
    public final String a;
    public final long[] b;
    public boolean c;
    public P3 d;
    public final /* synthetic */ S3 e;

    public Q3(S3 s3, String str) {
        this.e = s3;
        this.a = str;
        this.b = new long[s3.h];
    }

    public final File a(int i) {
        return new File(this.e.a, this.a + mo.ono + i);
    }

    public final File b(int i) {
        return new File(this.e.a, this.a + mo.ono + i + ".tmp");
    }
}
