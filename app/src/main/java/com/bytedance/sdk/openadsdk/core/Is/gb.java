package com.bytedance.sdk.openadsdk.core.Is;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bytedance.adsdk.ugeno.gb;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.jK.Is;
import com.bytedance.sdk.component.jK.LQ;
import com.bytedance.sdk.component.jK.YM;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.Czi;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.safedk.android.internal.partials.PangleFilesBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Map;
import p005IIiI.IL1Iii;
import p005IIiI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gb implements com.bytedance.adsdk.ugeno.gb {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Is.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0254gb {
        void gb(Drawable drawable);
    }

    public static class pFY implements YM {
        private final int ax;
        private final WeakReference<ImageView> gb;
        private final int gq;
        private final gb pFY;

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(int i, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(Is is) {
            try {
                final ImageView imageView = this.gb.get();
                if (imageView == null) {
                    return;
                }
                final Object objPFY = is.pFY();
                if (objPFY instanceof Drawable) {
                    UF.gb((Runnable) new Ofk("load_draw_img") { // from class: com.bytedance.sdk.openadsdk.core.Is.gb.pFY.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28 && IL1Iii.IL1Iii(objPFY)) {
                                ILil.IL1Iii(objPFY).start();
                            }
                            imageView.setImageDrawable((Drawable) objPFY);
                        }
                    });
                    return;
                }
                if (!(objPFY instanceof byte[])) {
                    if (objPFY instanceof Bitmap) {
                        UF.gb((Runnable) new Ofk("ug_load_bitmap") { // from class: com.bytedance.sdk.openadsdk.core.Is.gb.pFY.3
                            @Override // java.lang.Runnable
                            public void run() {
                                imageView.setImageBitmap((Bitmap) objPFY);
                            }
                        });
                    }
                } else {
                    if (is.jK()) {
                        if (Build.VERSION.SDK_INT <= 30) {
                            this.pFY.gb((byte[]) objPFY, imageView);
                            return;
                        } else {
                            this.pFY.gb(imageView, (byte[]) objPFY, this.ax, this.gq);
                            return;
                        }
                    }
                    if (this.pFY.gb((byte[]) objPFY)) {
                        this.pFY.gb(imageView, (byte[]) objPFY, this.ax, this.gq);
                        return;
                    }
                    final Bitmap bitmapGb = new com.bytedance.sdk.component.jK.gq.ax.pFY.pFY(this.ax, this.gq, imageView.getScaleType(), Bitmap.Config.RGB_565, this.ax, this.gq).gb((byte[]) objPFY);
                    if (bitmapGb != null) {
                        UF.gb((Runnable) new Ofk("load_static_img") { // from class: com.bytedance.sdk.openadsdk.core.Is.gb.pFY.2
                            @Override // java.lang.Runnable
                            public void run() {
                                imageView.setImageBitmap(bitmapGb);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                CJb.ax("ImageLoaderProvider", th.getMessage());
            }
        }

        public pFY(ImageView imageView, gb gbVar, int i, int i2) {
            this.gb = new WeakReference<>(imageView);
            this.pFY = gbVar;
            this.ax = i;
            this.gq = i2;
        }
    }

    private void pFY(final ImageView imageView, byte[] bArr, int i, int i2) {
        final Bitmap bitmapGb = new com.bytedance.sdk.component.jK.gq.ax.pFY.pFY(i, i2, imageView.getScaleType(), Bitmap.Config.ARGB_4444, i, i2).gb(bArr);
        if (bitmapGb != null) {
            UF.gb((Runnable) new Ofk("loadStaticImage") { // from class: com.bytedance.sdk.openadsdk.core.Is.gb.2
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(bitmapGb);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable pFY(byte[] bArr) {
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        File fileGb;
        try {
            boolean zAx = com.bytedance.sdk.openadsdk.multipro.pFY.ax();
            fileGb = Czi.gb(ZMn.gb(), zAx, zAx ? "UGEN_GIF_AD_CACHE/" : "/UGEN_GIF_CACHE/", "TT_UGEN_GIF_FILE");
            fileOutputStreamFileOutputStreamCtor = PangleFilesBridge.fileOutputStreamCtor(fileGb);
        } catch (Throwable th) {
            th = th;
            fileOutputStreamFileOutputStreamCtor = null;
        }
        try {
            fileOutputStreamFileOutputStreamCtor.write(bArr, 0, bArr.length);
            if (Build.VERSION.SDK_INT >= 28) {
                Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileGb));
                try {
                    fileOutputStreamFileOutputStreamCtor.close();
                } catch (Throwable unused) {
                }
                return drawableDecodeDrawable;
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(ZMn.gb().getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            try {
                fileOutputStreamFileOutputStreamCtor.close();
            } catch (Throwable unused2) {
            }
            return bitmapDrawable;
        } catch (Throwable th2) {
            th = th2;
            try {
                CJb.gb("ImageLoaderProvider", "GifView  getSourceByFile fail : ", th);
                if (fileOutputStreamFileOutputStreamCtor != null) {
                    try {
                        fileOutputStreamFileOutputStreamCtor.close();
                    } catch (Throwable unused3) {
                    }
                }
                return null;
            } catch (Throwable th3) {
                if (fileOutputStreamFileOutputStreamCtor != null) {
                    try {
                        fileOutputStreamFileOutputStreamCtor.close();
                    } catch (Throwable unused4) {
                    }
                }
                throw th3;
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.gb
    public void gb(com.bytedance.adsdk.ugeno.core.Is is, String str, ImageView imageView, int i, int i2, gb.InterfaceC0198gb interfaceC0198gb) {
        String strGb = ax.gb(str);
        LQ lqAx = com.bytedance.sdk.openadsdk.id.gq.gb(strGb).ax(1);
        gb(is, lqAx, strGb);
        lqAx.gb(new pFY(imageView, this, i, i2), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final ImageView imageView, byte[] bArr, int i, int i2) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                final Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
                if (drawableDecodeDrawable != null) {
                    UF.gb((Runnable) new Ofk("loadAnimatedDrawable") { // from class: com.bytedance.sdk.openadsdk.core.Is.gb.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (IL1Iii.IL1Iii(drawableDecodeDrawable)) {
                                ILil.IL1Iii(drawableDecodeDrawable).start();
                            }
                            imageView.setImageDrawable(drawableDecodeDrawable);
                        }
                    });
                    return;
                }
                return;
            } catch (IOException e) {
                CJb.ax("ImageLoaderProvider", e.getMessage());
                return;
            }
        }
        pFY(imageView, bArr, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(byte[] bArr, final ImageView imageView) {
        try {
            gb(bArr, new InterfaceC0254gb() { // from class: com.bytedance.sdk.openadsdk.core.Is.gb.3
                @Override // com.bytedance.sdk.openadsdk.core.Is.gb.InterfaceC0254gb
                public void gb(final Drawable drawable) {
                    UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Is.gb.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28 && IL1Iii.IL1Iii(drawable)) {
                                ILil.IL1Iii(drawable).start();
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            });
        } catch (Exception e) {
            CJb.ax("ImageLoaderProvider", e.getMessage());
        }
    }

    private void gb(final byte[] bArr, final InterfaceC0254gb interfaceC0254gb) {
        UF.pFY(new Ofk("pag_animation_drawable") { // from class: com.bytedance.sdk.openadsdk.core.Is.gb.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawablePFY = gb.this.pFY(bArr);
                InterfaceC0254gb interfaceC0254gb2 = interfaceC0254gb;
                if (interfaceC0254gb2 != null) {
                    interfaceC0254gb2.gb(drawablePFY);
                }
            }
        });
    }

    public boolean gb(byte[] bArr) {
        return com.bytedance.sdk.component.utils.Is.gb(bArr, 0);
    }

    public void pFY(com.bytedance.adsdk.ugeno.core.Is is, String str, final gb.InterfaceC0198gb interfaceC0198gb) {
        LQ lqAx = com.bytedance.sdk.openadsdk.id.gq.gb(str).ax(2);
        gb(is, lqAx, str);
        lqAx.gb(new YM() { // from class: com.bytedance.sdk.openadsdk.core.Is.gb.5
            @Override // com.bytedance.sdk.component.jK.YM
            public void gb(Is is2) {
                if (is2 == null) {
                    interfaceC0198gb.gb(null);
                    return;
                }
                if (interfaceC0198gb != null) {
                    Object objPFY = is2.pFY();
                    if (objPFY instanceof Bitmap) {
                        interfaceC0198gb.gb((Bitmap) objPFY);
                        return;
                    }
                    if (is2.pFY() instanceof byte[]) {
                        try {
                            interfaceC0198gb.gb(BitmapFactory.decodeByteArray((byte[]) is2.pFY(), 0, ((byte[]) is2.pFY()).length));
                            return;
                        } catch (Throwable unused) {
                        }
                    }
                    interfaceC0198gb.gb(null);
                }
            }

            @Override // com.bytedance.sdk.component.jK.YM
            public void gb(int i, String str2, Throwable th) {
                gb.InterfaceC0198gb interfaceC0198gb2 = interfaceC0198gb;
                if (interfaceC0198gb2 != null) {
                    interfaceC0198gb2.gb(null);
                }
            }
        }, 4);
    }

    @Override // com.bytedance.adsdk.ugeno.gb
    public void gb(com.bytedance.adsdk.ugeno.core.Is is, String str, gb.InterfaceC0198gb interfaceC0198gb) {
        pFY(is, ax.gb(str), interfaceC0198gb);
    }

    private void gb(com.bytedance.adsdk.ugeno.core.Is is, @NonNull LQ lq, String str) {
        Map<String, Object> mapPFY;
        if (is == null || (mapPFY = is.pFY()) == null) {
            return;
        }
        Object obj = mapPFY.get("image_info");
        if (obj instanceof Map) {
            lq.gb((String) ((Map) obj).get(str));
        }
        String str2 = (String) mapPFY.get("cache_dir");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        lq.pFY(str2);
    }
}
