package com.smartdigimkt.v5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class a {
    protected Context a;

    public abstract Paint a();

    public abstract Path a(int i);

    public abstract com.smartdigimkt.sdk.basead.ui.guidetoclickv2.picverify.a a(int i, int i2, int i3);

    public void a(Context context, Canvas canvas, Path path) {
    }

    public abstract Paint b();

    public com.smartdigimkt.sdk.basead.ui.guidetoclickv2.picverify.a b(int i, int i2, int i3) {
        return a(i, i2, i3);
    }

    public Context c() {
        return this.a;
    }

    public a(Context context) {
        this.a = context;
    }
}
