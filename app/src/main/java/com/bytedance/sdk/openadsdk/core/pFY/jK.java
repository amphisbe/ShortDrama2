package com.bytedance.sdk.openadsdk.core.pFY;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pFY.ax;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class jK extends gb {
    public abstract void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, int i, int i2, int i3, boolean z);

    @Override // com.bytedance.sdk.openadsdk.core.pFY.gb, com.bytedance.sdk.openadsdk.core.pFY.pFY, com.bytedance.sdk.openadsdk.core.pFY.ax
    public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, boolean z) {
        if (gb(view, z)) {
            gb(view, f, f2, f3, f4, sparseArray, this.OR, this.rpe, this.ixo, z);
        }
        super.gb(view, f, f2, f3, f4, sparseArray, z);
    }

    public jK(@NonNull Context context, @NonNull bwT bwt, @NonNull String str, int i) {
        super(context, bwt, str, i);
    }
}
