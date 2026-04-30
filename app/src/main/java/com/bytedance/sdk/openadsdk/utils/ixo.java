package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import p005IIiI.IL1Iii;
import p005IIiI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ixo implements com.bytedance.sdk.component.jK.YM {
    private final WeakReference<ImageView> gb;

    @Override // com.bytedance.sdk.component.jK.YM
    public void gb(com.bytedance.sdk.component.jK.Is is) {
        ImageView imageView = this.gb.get();
        if (imageView == null) {
            return;
        }
        try {
            Object objPFY = is.pFY();
            if (objPFY instanceof Bitmap) {
                imageView.setImageBitmap((Bitmap) objPFY);
                return;
            }
            if (!(objPFY instanceof Drawable)) {
                imageView.setVisibility(8);
                return;
            }
            if (Build.VERSION.SDK_INT >= 28 && IL1Iii.IL1Iii(objPFY)) {
                ILil.IL1Iii(objPFY).start();
            }
            imageView.setImageDrawable((Drawable) objPFY);
        } catch (Throwable unused) {
            imageView.setVisibility(8);
        }
    }

    public ixo(ImageView imageView) {
        this.gb = new WeakReference<>(imageView);
    }

    @Override // com.bytedance.sdk.component.jK.YM
    public void gb(int i, String str, @Nullable Throwable th) {
        ImageView imageView = this.gb.get();
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }
}
