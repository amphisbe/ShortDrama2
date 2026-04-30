package com.inmobi.media;

import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class M3 implements Callable {
    public final /* synthetic */ S3 a;

    public M3(S3 s3) {
        this.a = s3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        synchronized (this.a) {
            try {
                S3 s3 = this.a;
                if (s3.j == null) {
                    return null;
                }
                while (s3.i > s3.f) {
                    s3.d((String) ((Map.Entry) s3.k.entrySet().iterator().next()).getKey());
                }
                if (this.a.a()) {
                    this.a.d();
                    this.a.l = 0;
                }
                return null;
            } finally {
            }
        }
    }
}
