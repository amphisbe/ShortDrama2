package com.bytedance.sdk.openadsdk.core.pFY;

import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class Czi extends ax {
    private ax ax;
    private final String gb;
    private final com.bytedance.sdk.openadsdk.core.Rct.gb pFY;

    public Czi(String str, com.bytedance.sdk.openadsdk.core.Rct.gb gbVar) {
        this(str, gbVar, null);
    }

    public void gb(ax axVar) {
        this.ax = axVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.pFY.ax, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/pFY/Czi;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        CreativeInfoManager.onViewTouched(h.u, view, motionEvent);
        return safedk_Czi_onTouch_df92f44ad14fd50e3bf64d6615882b1e(view, motionEvent);
    }

    public Czi(String str, com.bytedance.sdk.openadsdk.core.Rct.gb gbVar, ax axVar) {
        this.gb = str;
        this.pFY = gbVar;
        this.ax = axVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.pFY.ax
    public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, boolean z) {
        com.bytedance.sdk.openadsdk.core.Rct.gb gbVar = this.pFY;
        if (gbVar != null) {
            gbVar.jK(this.gb);
        }
        if (view != null) {
            if (view.getId() == YM.ax) {
                view.setTag(570425345, "VAST_TITLE");
            } else if (view.getId() == YM.Czi) {
                view.setTag(570425345, "VAST_DESCRIPTION");
            } else {
                view.setTag(570425345, this.gb);
            }
        }
        ax axVar = this.ax;
        if (axVar != null) {
            axVar.lw = this.lw;
            axVar.lK = this.lK;
            axVar.rpe = this.rpe;
            int i = this.rpe;
            axVar.ixo = i;
            axVar.OR = i;
            axVar.gb(view, f, f2, f3, f4, sparseArray, z);
        }
    }

    public boolean safedk_Czi_onTouch_df92f44ad14fd50e3bf64d6615882b1e(View p0, MotionEvent p1) {
        return super.onTouch(p0, p1);
    }
}
