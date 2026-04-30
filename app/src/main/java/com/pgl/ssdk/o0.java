package com.pgl.ssdk;

import android.content.Context;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class o0 implements Runnable {
    private Context a;
    private int b;
    private Object[] c;

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.b == 222) {
                k0.a(this.a).a();
            }
            byte[] bArr = (byte[]) com.pgl.ssdk.ces.a.meta(this.b, this.a, this.c);
            if (bArr == null || bArr.length <= 0) {
                return;
            }
            new p0(this.a, this.b).a(1, 2, bArr);
        } catch (Throwable unused) {
        }
    }

    public o0(Context context, int i, Object[] objArr) {
        this.a = context;
        this.b = i;
        this.c = objArr;
    }
}
