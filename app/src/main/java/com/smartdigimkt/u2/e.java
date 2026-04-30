package com.smartdigimkt.u2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class e implements com.smartdigimkt.f0.c {
    protected static final String d = "ImageLoaderListener";
    protected WeakReference<ImageView> a;
    private com.smartdigimkt.x.d b;
    private String c;

    public e(ImageView imageView) {
        this.a = new WeakReference<>(imageView);
    }

    @Override // com.smartdigimkt.f0.c
    public void a(String str, String str2) {
    }

    @Override // com.smartdigimkt.f0.c
    public void a(Bitmap bitmap, String str) {
        if (bitmap == null) {
            return;
        }
        try {
            WeakReference<ImageView> weakReference = this.a;
            if (weakReference == null || weakReference.get() == null || bitmap.isRecycled()) {
                return;
            }
            this.a.get().setImageBitmap(bitmap);
            this.a.get().setVisibility(0);
        } catch (Throwable th) {
            if (com.smartdigimkt.b.b.a) {
                th.printStackTrace();
            }
        }
    }

    public e(ImageView imageView, com.smartdigimkt.x.d dVar, String str) {
        this.a = new WeakReference<>(imageView);
        this.b = dVar;
        this.c = str;
    }
}
