package com.bytedance.sdk.openadsdk.core.cHk.gb;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.adexpress.pFY.Is;
import com.bytedance.sdk.openadsdk.core.model.YM;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import com.bytedance.sdk.openadsdk.utils.Lb;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb extends ax implements com.bytedance.sdk.component.adexpress.dynamic.cHk.gb {
    private Is ax;
    protected WeakReference<View> gb;
    protected WeakReference<View> pFY;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.cHk.gb
    public void gb(Is is) {
        this.ax = is;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.cHk.gb
    public void gb(View view) {
        this.gb = new WeakReference<>(view);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.cHk.gb
    public void pFY(View view) {
        this.pFY = new WeakReference<>(view);
    }

    @Override // com.bytedance.sdk.openadsdk.core.pFY.ax
    public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, boolean z) {
        gb(view, ((Integer) view.getTag()).intValue(), f, f2, f3, f4, sparseArray);
    }

    private void gb(View view, int i, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray) {
        if (this.ax != null) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            WeakReference<View> weakReference = this.pFY;
            if (weakReference != null) {
                int[] iArrGb = Lb.gb(weakReference.get());
                if (iArrGb != null) {
                    iArr = iArrGb;
                }
                int[] iArrAx = Lb.ax(this.pFY.get());
                if (iArrAx != null) {
                    iArr2 = iArrAx;
                }
            }
            String strValueOf = "";
            try {
                int i2 = com.bytedance.sdk.component.adexpress.dynamic.gb.eo;
                if (view.getTag(i2) != null) {
                    strValueOf = String.valueOf(view.getTag(i2));
                }
            } catch (Exception unused) {
            }
            this.ax.gb(view, i, new YM.gb().gq(f).ax(f2).pFY(f3).gb(f4).pFY(this.lw).gb(this.lK).gq(iArr[0]).jK(iArr[1]).cHk(iArr2[0]).Czi(iArr2[1]).gb(sparseArray).gb(this.oD).gb(strValueOf).gb());
        }
    }
}
