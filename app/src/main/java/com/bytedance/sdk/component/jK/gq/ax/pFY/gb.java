package com.bytedance.sdk.component.jK.gq.ax.pFY;

import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bytedance.sdk.component.jK.gq.ax.cHk;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.Czi;
import com.safedk.android.internal.partials.PangleFilesBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gb {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.jK.gq.ax.pFY.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0226gb {
        void gb();

        void gb(Drawable drawable);

        void gb(byte[] bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(byte[] bArr, cHk chk, InterfaceC0226gb interfaceC0226gb) {
        File fileGb;
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        FileOutputStream fileOutputStream = null;
        try {
            boolean zCzi = chk.Czi();
            fileGb = Czi.gb(chk.gb(), zCzi, zCzi ? "P_GIF_MUTIL_CACHE/" : "/P_GIF_CACHE/", "P_U_GIF_FILE");
            fileOutputStreamFileOutputStreamCtor = PangleFilesBridge.fileOutputStreamCtor(fileGb);
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStreamFileOutputStreamCtor.write(bArr, 0, bArr.length);
            if (Build.VERSION.SDK_INT >= 28) {
                Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileGb));
                if (interfaceC0226gb != null) {
                    interfaceC0226gb.gb(drawableDecodeDrawable);
                }
            } else if (interfaceC0226gb != null) {
                interfaceC0226gb.gb(bArr);
            }
            try {
                fileOutputStreamFileOutputStreamCtor.close();
            } catch (Throwable unused) {
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = fileOutputStreamFileOutputStreamCtor;
            try {
                CJb.gb("PAGGifDefaultDecoder", "Gif  getSourceByFile fail : ", th);
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused2) {
                    }
                }
                if (interfaceC0226gb != null) {
                    interfaceC0226gb.gb();
                }
            } catch (Throwable th3) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused3) {
                    }
                }
                throw th3;
            }
        }
    }

    public void gb(byte[] bArr, cHk chk, InterfaceC0226gb interfaceC0226gb) {
        if (Build.VERSION.SDK_INT <= 30) {
            gb(bArr, interfaceC0226gb, chk);
        } else {
            gb(bArr, interfaceC0226gb);
        }
    }

    public void gb(byte[] bArr, InterfaceC0226gb interfaceC0226gb) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT < 28) {
            if (interfaceC0226gb != null) {
                interfaceC0226gb.gb(bArr);
                return;
            }
            return;
        }
        try {
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
            if (interfaceC0226gb != null) {
                interfaceC0226gb.gb(drawableDecodeDrawable);
            }
        } catch (Throwable th) {
            CJb.ax("PAGGifDefaultDecoder", th.getMessage());
            if (interfaceC0226gb != null) {
                interfaceC0226gb.gb();
            }
        }
    }

    private void gb(final byte[] bArr, final InterfaceC0226gb interfaceC0226gb, final cHk chk) {
        try {
            chk.Ofk().submit(new Runnable() { // from class: com.bytedance.sdk.component.jK.gq.ax.pFY.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    gb.this.pFY(bArr, chk, interfaceC0226gb);
                }
            });
        } catch (Throwable th) {
            CJb.ax("PAGGifDefaultDecoder", th.getMessage());
            if (interfaceC0226gb != null) {
                interfaceC0226gb.gb();
            }
        }
    }
}
