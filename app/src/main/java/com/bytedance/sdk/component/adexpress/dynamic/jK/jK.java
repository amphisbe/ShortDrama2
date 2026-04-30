package com.bytedance.sdk.component.adexpress.dynamic.jK;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.jK.pFY;
import com.bytedance.sdk.component.adexpress.pFY.Db;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class jK {
    private com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ax;
    public com.bytedance.sdk.component.adexpress.dynamic.gq.pFY gb;
    private gb gq;
    protected pFY pFY;

    public static class gb {
        float ax;
        float gb;
        float pFY;
    }

    public void gb(gb gbVar) {
        this.gq = gbVar;
    }

    public void gb() {
        this.pFY.gb();
    }

    public jK(double d, int i, double d2, String str, Db db) {
        this.pFY = new pFY(d, i, d2, str, db);
    }

    public void gb(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk, float f, float f2) {
        if (ofk != null) {
            this.ax = ofk;
        }
        com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk2 = this.ax;
        float fOfk = ofk2.Ofk();
        float fId = ofk2.id();
        float f3 = TextUtils.equals(ofk2.LQ().jK().rpe(), "fixed") ? fId : 65536.0f;
        this.pFY.gb();
        this.pFY.ax(ofk2, fOfk, f3);
        pFY.ax axVarGb = this.pFY.gb(ofk2);
        com.bytedance.sdk.component.adexpress.dynamic.gq.pFY pfy = new com.bytedance.sdk.component.adexpress.dynamic.gq.pFY();
        pfy.gb = f;
        pfy.pFY = f2;
        if (axVarGb != null) {
            fOfk = axVarGb.gb;
        }
        pfy.ax = fOfk;
        if (axVarGb != null) {
            fId = axVarGb.pFY;
        }
        pfy.gq = fId;
        pfy.jK = "root";
        pfy.id = 1280.0f;
        pfy.cHk = ofk2;
        ofk2.ax(f);
        pfy.cHk.gq(pfy.pFY);
        pfy.cHk.jK(pfy.ax);
        pfy.cHk.cHk(pfy.gq);
        com.bytedance.sdk.component.adexpress.dynamic.gq.pFY pfyGb = gb(pfy, 0.0f);
        this.gb = pfyGb;
        gb(pfyGb);
    }

    public void gb(com.bytedance.sdk.component.adexpress.dynamic.gq.pFY pfy) {
        if (pfy == null) {
            return;
        }
        pfy.cHk.LQ().pFY();
        List<List<com.bytedance.sdk.component.adexpress.dynamic.gq.pFY>> list = pfy.Czi;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (List<com.bytedance.sdk.component.adexpress.dynamic.gq.pFY> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.gq.pFY> it = list2.iterator();
                while (it.hasNext()) {
                    gb(it.next());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bytedance.sdk.component.adexpress.dynamic.gq.pFY gb(com.bytedance.sdk.component.adexpress.dynamic.gq.pFY r37, float r38) {
        /*
            Method dump skipped, instruction units count: 1004
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.jK.jK.gb(com.bytedance.sdk.component.adexpress.dynamic.gq.pFY, float):com.bytedance.sdk.component.adexpress.dynamic.gq.pFY");
    }

    private com.bytedance.sdk.component.adexpress.dynamic.gq.id gb(com.bytedance.sdk.component.adexpress.dynamic.gq.cHk chk, pFY.ax axVar, pFY.ax axVar2) {
        float fFOT = chk.fOT();
        float fGX = chk.gX();
        float fYF = chk.yF();
        float fJCb = chk.JCb();
        boolean zAh = chk.Ah();
        boolean zSF = chk.sF();
        boolean zCp = chk.Cp();
        boolean zTXb = chk.TXb();
        if (!zAh) {
            if (zSF) {
                float f = this.gq.gb;
                fFOT = ((f != 0.0f ? Math.min(f, axVar.gb) : axVar.gb) - fYF) - axVar2.gb;
            } else {
                fFOT = 0.0f;
            }
        }
        if (!zCp) {
            if (zTXb) {
                float f2 = this.gq.pFY;
                if (f2 == 0.0f) {
                    f2 = axVar.pFY;
                }
                fGX = (f2 - fJCb) - axVar2.pFY;
            } else {
                fGX = 0.0f;
            }
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.gq.id(fFOT, fGX);
    }

    private com.bytedance.sdk.component.adexpress.dynamic.gq.id gb(com.bytedance.sdk.component.adexpress.dynamic.gq.pFY pfy, com.bytedance.sdk.component.adexpress.dynamic.gq.cHk chk, float f, float f2) {
        float f3;
        float f4;
        float f5 = pfy.gb;
        float f6 = pfy.pFY;
        float fFOT = chk.fOT();
        float fGX = chk.gX();
        float fYF = chk.yF();
        float fJCb = chk.JCb();
        boolean zAh = chk.Ah();
        boolean zSF = chk.sF();
        boolean zCp = chk.Cp();
        boolean zTXb = chk.TXb();
        String strSNp = chk.sNp();
        float f7 = pfy.ax;
        float f8 = pfy.gq;
        if (TextUtils.equals(strSNp, "0")) {
            if (zAh) {
                f5 = pfy.gb + fFOT;
            } else if (zSF) {
                f5 = ((pfy.gb + f7) - fYF) - f;
            }
            if (zCp) {
                f4 = pfy.pFY;
                f6 = f4 + fGX;
            } else if (zTXb) {
                f3 = pfy.pFY;
                f6 = ((f3 + f8) - fJCb) - f2;
            }
        } else if (TextUtils.equals(strSNp, "1")) {
            f5 = pfy.gb + ((f7 - f) / 2.0f);
            if (zCp) {
                f4 = pfy.pFY;
                f6 = f4 + fGX;
            } else if (zTXb) {
                f3 = pfy.pFY;
                f6 = ((f3 + f8) - fJCb) - f2;
            }
        } else if (TextUtils.equals(strSNp, "2")) {
            f6 = pfy.pFY + ((f8 - f2) / 2.0f);
            if (zAh) {
                f5 = pfy.gb + fFOT;
            } else if (zSF) {
                f5 = ((pfy.gb + f7) - fYF) - f;
            }
        } else if (TextUtils.equals(strSNp, "3")) {
            f5 = pfy.gb + ((f7 - f) / 2.0f);
            f6 = pfy.pFY + ((f8 - f2) / 2.0f);
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.gq.id(f5, f6);
    }
}
