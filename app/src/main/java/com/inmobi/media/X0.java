package com.inmobi.media;

import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import p005IIiI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class X0 implements I4 {
    public final AnimatedImageDrawable a;

    @Override // com.inmobi.media.I4
    public final void a(K4 k4) {
    }

    @Override // com.inmobi.media.I4
    public final void d() {
    }

    public X0(String filePath) throws IOException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(new File(filePath)));
        Intrinsics.checkNotNull(drawableDecodeDrawable, "null cannot be cast to non-null type android.graphics.drawable.AnimatedImageDrawable");
        this.a = ILil.IL1Iii(drawableDecodeDrawable);
    }

    @Override // com.inmobi.media.I4
    public final void a(boolean z) {
    }

    @Override // com.inmobi.media.I4
    public final boolean b() {
        return this.a.isRunning();
    }

    @Override // com.inmobi.media.I4
    public final int c() {
        return this.a.getIntrinsicWidth();
    }

    public final void e() {
        this.a.start();
    }

    @Override // com.inmobi.media.I4
    public final void start() {
        this.a.registerAnimationCallback(new W0(this));
        this.a.start();
    }

    @Override // com.inmobi.media.I4
    public final int a() {
        return this.a.getIntrinsicHeight();
    }

    @Override // com.inmobi.media.I4
    public final void a(Canvas canvas, float f, float f2) {
        Intrinsics.checkNotNull(canvas);
        canvas.translate(f, f2);
        this.a.draw(canvas);
    }
}
