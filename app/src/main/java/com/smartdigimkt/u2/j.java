package com.smartdigimkt.u2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.v0.q;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class j extends e {
    private int e;

    @Override // com.smartdigimkt.u2.e, com.smartdigimkt.f0.c
    public void a(Bitmap bitmap, String str) {
        Bitmap bitmapA;
        if (bitmap == null) {
            return;
        }
        try {
            WeakReference<ImageView> weakReference = this.a;
            if (weakReference == null || weakReference.get() == null || bitmap.isRecycled() || (bitmapA = q.a(bitmap, 1, this.e)) == null) {
                return;
            }
            this.a.get().setImageBitmap(bitmapA);
        } catch (Throwable th) {
            if (com.smartdigimkt.b.b.a) {
                th.printStackTrace();
            }
        }
    }

    public j(ImageView imageView, int i) {
        super(imageView);
        this.e = i;
    }
}
