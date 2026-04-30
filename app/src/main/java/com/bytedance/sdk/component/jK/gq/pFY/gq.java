package com.bytedance.sdk.component.jK.gq.pFY;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.sdk.component.jK.BPf;
import com.bytedance.sdk.component.jK.gq.ax.pFY.gb;
import com.bytedance.sdk.component.utils.Is;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gq<T> implements cHk {
    @Override // com.bytedance.sdk.component.jK.gq.pFY.cHk
    public boolean gb(com.bytedance.sdk.component.jK.gq.ax.ax axVar, BPf bPf, com.bytedance.sdk.component.jK.gq.ax.gb gbVar) {
        byte[] bArrPn = axVar.pn();
        if (bArrPn == null) {
            gbVar.gb(2000, "imageData is empty", new Exception("imageData is empty"));
            return false;
        }
        int iRct = axVar.Rct();
        axVar.gb(bArrPn.length);
        if (iRct == 2) {
            boolean z = (com.bytedance.sdk.component.utils.cHk.pFY(bArrPn) || Is.gb(bArrPn, 0)) ? false : true;
            if (com.bytedance.sdk.component.utils.cHk.gb(bArrPn)) {
                gb(axVar, bArrPn, z, gbVar);
            } else {
                gbVar.gb(1001, "result type is bit but data not image", new Exception("not image format"));
            }
        } else if (iRct == 3) {
            gbVar.gb(new com.bytedance.sdk.component.jK.gq.ax.gq().gb(axVar, bArrPn, null, com.bytedance.sdk.component.utils.cHk.pFY(bArrPn)));
        } else if (com.bytedance.sdk.component.utils.cHk.pFY(bArrPn)) {
            pFY(axVar, bArrPn, gbVar);
        } else if (Is.gb(bArrPn, 0)) {
            gb(axVar, bArrPn, gbVar);
        } else if (com.bytedance.sdk.component.utils.cHk.gb(bArrPn)) {
            gb(axVar, bArrPn, true, gbVar);
        } else {
            gbVar.gb(1001, "is not supprot image type", new Exception("not supprot image type"));
        }
        return false;
    }

    private void pFY(final com.bytedance.sdk.component.jK.gq.ax.ax axVar, final byte[] bArr, final com.bytedance.sdk.component.jK.gq.ax.gb gbVar) {
        try {
            new com.bytedance.sdk.component.jK.gq.ax.pFY.gb().gb(bArr, axVar.ZMn(), new gb.InterfaceC0226gb() { // from class: com.bytedance.sdk.component.jK.gq.pFY.gq.2
                @Override // com.bytedance.sdk.component.jK.gq.ax.pFY.gb.InterfaceC0226gb
                public void gb(Drawable drawable) {
                    gbVar.gb(new com.bytedance.sdk.component.jK.gq.ax.gq().gb(axVar, drawable, null, true));
                }

                @Override // com.bytedance.sdk.component.jK.gq.ax.pFY.gb.InterfaceC0226gb
                public void gb() {
                    gbVar.gb(1002, "decode gif fail", new Exception("decode gif fail"));
                }

                @Override // com.bytedance.sdk.component.jK.gq.ax.pFY.gb.InterfaceC0226gb
                public void gb(byte[] bArr2) {
                    if (com.bytedance.sdk.component.utils.cHk.gb(bArr)) {
                        gq.this.gb(axVar, bArr, true, gbVar);
                    } else {
                        gbVar.gb(1001, "result type is gif but data not image", new Exception("gif not image format"));
                    }
                }
            });
        } catch (Throwable th) {
            gbVar.gb(2000, "decode gif error", th);
        }
    }

    private void gb(final com.bytedance.sdk.component.jK.gq.ax.ax axVar, final byte[] bArr, final com.bytedance.sdk.component.jK.gq.ax.gb gbVar) {
        try {
            new com.bytedance.sdk.component.jK.gq.ax.pFY.gb().gb(bArr, new gb.InterfaceC0226gb() { // from class: com.bytedance.sdk.component.jK.gq.pFY.gq.1
                @Override // com.bytedance.sdk.component.jK.gq.ax.pFY.gb.InterfaceC0226gb
                public void gb(Drawable drawable) {
                    gbVar.gb(new com.bytedance.sdk.component.jK.gq.ax.gq().gb(axVar, drawable, null, false));
                }

                @Override // com.bytedance.sdk.component.jK.gq.ax.pFY.gb.InterfaceC0226gb
                public void gb() {
                    gbVar.gb(1002, "decode webp animate fail", new Exception("decode webp animate fail"));
                }

                @Override // com.bytedance.sdk.component.jK.gq.ax.pFY.gb.InterfaceC0226gb
                public void gb(byte[] bArr2) {
                    if (com.bytedance.sdk.component.utils.cHk.gb(bArr)) {
                        gq.this.gb(axVar, bArr, true, gbVar);
                    } else {
                        gbVar.gb(1001, "result type is webp animated but data not image", new Exception("webp animated not image format"));
                    }
                }
            });
        } catch (Throwable th) {
            gbVar.gb(2000, "decode webp animation error", th);
        }
    }

    @Override // com.bytedance.sdk.component.jK.gq.pFY.cHk
    public String gb() {
        return "decode";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.component.jK.gq.ax.ax axVar, byte[] bArr, boolean z, com.bytedance.sdk.component.jK.gq.ax.gb gbVar) {
        try {
            com.bytedance.sdk.component.jK.gq.ax.cHk chkZMn = axVar.ZMn();
            Bitmap bitmapGb = chkZMn.gb(axVar).gb(bArr);
            if (bitmapGb != null) {
                axVar.LQ();
                axVar.gb();
                bitmapGb.getWidth();
                bitmapGb.getHeight();
                bitmapGb.getByteCount();
                gbVar.gb(new com.bytedance.sdk.component.jK.gq.ax.gq().gb(axVar, bitmapGb, null, false));
                if (z) {
                    gb(axVar.fw(), chkZMn, axVar.LQ(), bitmapGb);
                    return;
                }
                return;
            }
            axVar.LQ();
            axVar.gb();
            gbVar.gb(1002, "decode failed bitmap null", new Exception("decode failed bitmap null"));
        } catch (Throwable th) {
            axVar.LQ();
            axVar.gb();
            gbVar.gb(1002, "decode failed:" + th.getMessage(), th);
        }
    }

    private void gb(com.bytedance.sdk.component.jK.pFY pfy, com.bytedance.sdk.component.jK.gq.ax.cHk chk, String str, Bitmap bitmap) {
        if (pfy == null || chk == null || !pfy.jK()) {
            return;
        }
        chk.gb(pfy).gb(str, bitmap);
    }
}
