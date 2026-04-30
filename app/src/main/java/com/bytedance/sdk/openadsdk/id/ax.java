package com.bytedance.sdk.openadsdk.id;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.jK.Is;
import com.bytedance.sdk.component.jK.YM;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.utils.UF;
import java.lang.ref.WeakReference;
import p005IIiI.IL1Iii;
import p005IIiI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ax implements YM {
    private YM ax;
    private final WeakReference<ImageView> gb;
    private final String pFY = "ImageLoaderToViewWrapper";

    private ax(ImageView imageView, YM ym) {
        this.gb = new WeakReference<>(imageView);
        this.ax = ym;
    }

    public static YM gb(bwT bwt, String str, ImageView imageView) {
        return new pFY(bwt, str, new ax(imageView));
    }

    public static YM gb(bwT bwt, String str, ImageView imageView, YM ym) {
        return new pFY(bwt, str, new ax(imageView, ym));
    }

    private ax(ImageView imageView) {
        this.gb = new WeakReference<>(imageView);
    }

    @Override // com.bytedance.sdk.component.jK.YM
    public void gb(Is is) {
        final ImageView imageView = this.gb.get();
        if (imageView != null) {
            final Object objPFY = is.pFY();
            if (objPFY instanceof Bitmap) {
                if (UF.cHk()) {
                    imageView.setImageBitmap((Bitmap) objPFY);
                } else {
                    pn.ax().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.id.ax.1
                        @Override // java.lang.Runnable
                        public void run() {
                            imageView.setImageBitmap((Bitmap) objPFY);
                        }
                    });
                }
                YM ym = this.ax;
                if (ym != null) {
                    ym.gb(is);
                    return;
                }
                return;
            }
            if (objPFY instanceof Drawable) {
                if (UF.cHk()) {
                    gb(objPFY, imageView);
                } else {
                    pn.ax().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.id.ax.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ax.this.gb(objPFY, imageView);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(Object obj, ImageView imageView) {
        if (Build.VERSION.SDK_INT >= 28 && IL1Iii.IL1Iii(obj)) {
            ILil.IL1Iii(obj).start();
        }
        imageView.setImageDrawable((Drawable) obj);
    }

    @Override // com.bytedance.sdk.component.jK.YM
    public void gb(int i, String str, @Nullable Throwable th) {
        YM ym = this.ax;
        if (ym != null) {
            ym.gb(i, str, th);
        }
    }
}
