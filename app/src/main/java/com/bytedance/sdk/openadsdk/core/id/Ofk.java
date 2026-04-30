package com.bytedance.sdk.openadsdk.core.id;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.Rct;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import com.bytedance.sdk.openadsdk.utils.Lb;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Ofk extends com.bytedance.sdk.openadsdk.core.pFY.gb {
    @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY
    public com.bytedance.sdk.openadsdk.core.model.Rct gb(float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, long j, long j2, View view, View view2, String str, float f5, int i, float f6, int i2, JSONObject jSONObject, JSONObject jSONObject2) {
        float fPFY;
        float fPFY2;
        float fPFY3;
        float fPFY4;
        int i3;
        int i4;
        int i5;
        long j3;
        long j4;
        int iPFY;
        int iPFY2;
        int[] iArrGb = Lb.gb(view);
        int i6 = 0;
        if (iArrGb == null || iArrGb.length != 2) {
            fPFY = f;
            fPFY2 = f2;
            fPFY3 = f3;
            fPFY4 = f4;
            i3 = 0;
            i4 = 0;
        } else {
            i3 = iArrGb[0];
            i4 = iArrGb[1];
            if (this.CJb == 0) {
                fPFY4 = (Lb.pFY(this.gq, f4) + i4) - 0.5f;
                fPFY3 = (Lb.pFY(this.gq, f3) + i3) - 0.5f;
                fPFY = (Lb.pFY(this.gq, f) + i3) - 0.5f;
                fPFY2 = (Lb.pFY(this.gq, f2) + i4) - 0.5f;
            } else {
                fPFY = f;
                fPFY2 = f2;
                fPFY3 = f3;
                fPFY4 = f4;
            }
        }
        int[] iArrGb2 = new int[2];
        int[] iArrAx = new int[2];
        com.bytedance.sdk.openadsdk.core.model.YM ym = this.jK;
        if (ym != null) {
            j3 = ym.jK;
            i5 = 1;
            j4 = ym.cHk;
            if (this.CJb == 0) {
                iArrGb2[0] = Lb.pFY(this.gq, ym.Czi) + i3;
                iArrGb2[1] = Lb.pFY(this.gq, this.jK.Ofk) + i4;
                iPFY = Lb.pFY(this.gq, this.jK.id);
                iPFY2 = Lb.pFY(this.gq, this.jK.LQ);
            } else {
                iArrGb2[0] = ym.Czi;
                iArrGb2[1] = ym.Ofk;
                iPFY = ym.id;
                iPFY2 = ym.LQ;
            }
            iArrAx[0] = iPFY;
            iArrAx[1] = iPFY2;
            if (iPFY == 0 && iPFY2 == 0 && view2 != null) {
                iArrGb2 = Lb.gb(view2);
                iArrAx = Lb.ax(view2);
            }
            i6 = 0;
        } else {
            i5 = 1;
            j3 = j;
            j4 = j2;
        }
        this.CJb = i6;
        return new Rct.gb().cHk(fPFY).jK(fPFY2).gq(fPFY3).ax(fPFY4).pFY(j3).gb(j4).pFY(iArrGb).gb(iArrGb2).ax(Lb.ax(view)).gq(iArrAx).gq(this.rpe).jK(this.ixo).cHk(this.OR).pFY(com.bytedance.sdk.openadsdk.core.id.pFY().gb() ? i5 : 2).gb(sparseArray).gb(str).gb(f5).ax(i).pFY(f6).gb(i2).gb(jSONObject).pFY(jSONObject2).gb();
    }

    public Ofk(@NonNull Context context, @NonNull com.bytedance.sdk.openadsdk.core.model.bwT bwt, @NonNull String str, int i) {
        super(context, bwt, str, i);
    }

    public void gb(com.bytedance.sdk.openadsdk.core.model.YM ym) {
        this.jK = ym;
    }
}
