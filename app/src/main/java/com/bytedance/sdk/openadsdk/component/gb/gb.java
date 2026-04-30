package com.bytedance.sdk.openadsdk.component.gb;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.Wm.pFY.jK;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb extends com.bytedance.sdk.openadsdk.core.pFY.gb {
    private final com.bytedance.sdk.openadsdk.component.Ofk.gb gb;

    public gb(@NonNull Context context, @NonNull bwT bwt, @NonNull String str, int i, com.bytedance.sdk.openadsdk.component.Ofk.gb gbVar) {
        super(context, bwt, str, i);
        this.gb = gbVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.pFY.gb, com.bytedance.sdk.openadsdk.core.pFY.pFY, com.bytedance.sdk.openadsdk.core.pFY.ax
    public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, boolean z) {
        if (view.getTag() == "open_ad_click_button_tag") {
            gb("click_bar");
        } else {
            gb("click_material");
        }
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(this.gb.ax()));
        gb(map);
        super.gb(view, f, f2, f3, f4, sparseArray, z);
        jK.gb(((com.bytedance.sdk.openadsdk.core.pFY.pFY) this).cHk, 9);
    }
}
