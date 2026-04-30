package com.bytedance.sdk.component.cHk.pFY.gb.ax;

import com.bytedance.sdk.component.cHk.pFY.gb.Ofk;
import com.bytedance.sdk.component.cHk.pFY.gb.jK;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class pFY {
    public static void gb(AtomicLong atomicLong, int i) {
        jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM != null && jKVarYM.Czi() && atomicLong != null) {
            atomicLong.getAndAdd(i);
        }
    }
}
