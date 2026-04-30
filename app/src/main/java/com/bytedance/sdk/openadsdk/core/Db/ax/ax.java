package com.bytedance.sdk.openadsdk.core.Db.ax;

import com.bytedance.sdk.component.utils.Czi;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax extends com.bytedance.sdk.openadsdk.pFY.pFY {
    public ax(int i, int i2) {
        super(i, i2);
    }

    public ax(int i, int i2, boolean z) {
        super(i, i2);
        this.gb = z;
    }

    @Override // com.bytedance.sdk.openadsdk.pFY.pFY, com.bytedance.sdk.openadsdk.pFY.gb
    public void gb(List<File> list) {
        int size = list.size();
        if (!gb(0L, size)) {
            for (File file : list) {
                Czi.ax(file);
                size--;
                if (gb(file, 0L, size)) {
                    return;
                }
            }
        }
    }
}
