package com.bytedance.adsdk.ugeno.id.gb;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Czi.Ofk;
import com.bytedance.adsdk.ugeno.Czi.gb;
import com.bytedance.adsdk.ugeno.Czi.gq;
import com.bytedance.adsdk.ugeno.gb;
import com.bytedance.adsdk.ugeno.id.cHk.pFY;
import com.bytedance.adsdk.ugeno.jK;
import com.bytedance.adsdk.ugeno.pFY.ax;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb extends pFY {
    private boolean BbD;
    private int Bt;
    private boolean Id;
    private int Kq;
    private String eE;
    private String hZZ;
    private gb.C0193gb rQe;
    private String xw;
    private String xz;

    @Override // com.bytedance.adsdk.ugeno.id.cHk.pFY, com.bytedance.adsdk.ugeno.pFY.ax
    public void pFY() {
        super.pFY();
        gq();
        ((com.bytedance.adsdk.ugeno.id.cHk.gb) this.jK).setGravity(17);
    }

    private void gq() {
        if (TextUtils.isEmpty(this.xw)) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.id.cHk.gb) this.jK).setCompoundDrawables(null, null, null, null);
        if (!this.xw.startsWith("local://")) {
            jK.gb().pFY().gb(this.id, this.xw, new gb.InterfaceC0198gb() { // from class: com.bytedance.adsdk.ugeno.id.gb.gb.1
                @Override // com.bytedance.adsdk.ugeno.gb.InterfaceC0198gb
                public void gb(final Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    Ofk.gb(new Runnable() { // from class: com.bytedance.adsdk.ugeno.id.gb.gb.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            gb.this.pFY(new BitmapDrawable(((ax) gb.this).pFY.getResources(), bitmap));
                        }
                    });
                }
            });
            return;
        }
        try {
            String strReplace = this.xw.replace("local://", "");
            Context context = this.pFY;
            pFY(Ofk.gb(context, gq.pFY(context, strReplace)));
        } catch (Throwable unused) {
        }
    }

    public gb(Context context) {
        super(context);
        this.eE = "row";
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void HzY() {
        super.HzY();
        if (this.BbD) {
            ((com.bytedance.adsdk.ugeno.id.cHk.gb) this.jK).setTextColor(this.Kq);
        }
        if (this.Id) {
            if (this.SJ) {
                gb(this.rQe);
            } else {
                gq(this.Bt);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.id.cHk.pFY, com.bytedance.adsdk.ugeno.pFY.ax
    public void gb(String str, String str2) {
        super.gb(str, str2);
        str.getClass();
        switch (str) {
            case "direction":
                this.eE = str2;
                break;
            case "highlightTextColor":
            case "highlightedTextColor":
                this.Kq = com.bytedance.adsdk.ugeno.Czi.gb.gb(str2);
                this.BbD = true;
                break;
            case "image":
                this.xw = str2;
                break;
            case "highlightImage":
                this.xz = str2;
                break;
            case "highlightBackgroundColor":
                if (com.bytedance.adsdk.ugeno.Czi.gb.ax(str2)) {
                    this.SJ = true;
                    this.rQe = com.bytedance.adsdk.ugeno.Czi.gb.pFY(str2);
                } else {
                    this.Bt = com.bytedance.adsdk.ugeno.Czi.gb.gb(str2);
                    this.SJ = false;
                }
                this.Id = true;
                break;
            case "highlightBackgroundImage":
                this.hZZ = str2;
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void jnv() {
        super.jnv();
        if (this.BbD) {
            ((com.bytedance.adsdk.ugeno.id.cHk.gb) this.jK).setTextColor(((pFY) this).Irz);
        }
        if (this.Id) {
            if (this.SJ) {
                gb(this.PeT);
            } else {
                gq(this.Xia);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void pFY(android.graphics.drawable.Drawable r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            java.lang.String r0 = r4.eE
            int r1 = r0.hashCode()
            r2 = 2
            r3 = 1
            switch(r1) {
                case -1781065991: goto L2d;
                case -1354837162: goto L23;
                case -207799939: goto L19;
                case 113114: goto Lf;
                default: goto Le;
            }
        Le:
            goto L37
        Lf:
            java.lang.String r1 = "row"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L37
            r0 = 3
            goto L38
        L19:
            java.lang.String r1 = "row_reverse"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L37
            r0 = 0
            goto L38
        L23:
            java.lang.String r1 = "column"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L37
            r0 = r3
            goto L38
        L2d:
            java.lang.String r1 = "column_reverse"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L37
            r0 = r2
            goto L38
        L37:
            r0 = -1
        L38:
            r1 = 0
            if (r0 == 0) goto L57
            if (r0 == r3) goto L4f
            if (r0 == r2) goto L47
            T extends android.view.View r0 = r4.jK
            com.bytedance.adsdk.ugeno.id.cHk.gb r0 = (com.bytedance.adsdk.ugeno.id.cHk.gb) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r5, r1, r1, r1)
            return
        L47:
            T extends android.view.View r0 = r4.jK
            com.bytedance.adsdk.ugeno.id.cHk.gb r0 = (com.bytedance.adsdk.ugeno.id.cHk.gb) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r1, r1, r1, r5)
            return
        L4f:
            T extends android.view.View r0 = r4.jK
            com.bytedance.adsdk.ugeno.id.cHk.gb r0 = (com.bytedance.adsdk.ugeno.id.cHk.gb) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r1, r5, r1, r1)
            return
        L57:
            T extends android.view.View r0 = r4.jK
            com.bytedance.adsdk.ugeno.id.cHk.gb r0 = (com.bytedance.adsdk.ugeno.id.cHk.gb) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r1, r1, r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.id.gb.gb.pFY(android.graphics.drawable.Drawable):void");
    }
}
