package com.smartdigimkt.p5;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.Random;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class a {
    private Bitmap a;
    private int b;
    private int c;
    private float d;
    private float e;
    public float f;
    public float g;

    public Bitmap a() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public float c() {
        return this.e;
    }

    public float d() {
        return this.d;
    }

    public int e() {
        return this.b;
    }

    public void f() {
        Bitmap bitmap = this.a;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.a.recycle();
        this.a = null;
    }

    public a(Context context, Bitmap bitmap, float f, double d, double d2, int i) {
        i = i == 0 ? Math.min(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels) : i;
        double dNextInt = (((double) new Random().nextInt(6)) + (d * 100.0d)) / 100.0d;
        if (dNextInt >= d && dNextInt <= d2) {
            d2 = dNextInt;
        }
        int i2 = (int) (((double) i) * d2);
        this.b = i2;
        int height = (i2 * bitmap.getHeight()) / bitmap.getWidth();
        this.c = height;
        try {
            this.a = Bitmap.createScaledBitmap(bitmap, this.b, height, true);
        } catch (Exception e) {
            e.getMessage();
        }
        this.d = f;
        this.e = (new Random().nextFloat() * 30.0f) - 15.0f;
    }
}
