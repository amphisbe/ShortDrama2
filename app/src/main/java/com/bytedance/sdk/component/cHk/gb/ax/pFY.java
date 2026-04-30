package com.bytedance.sdk.component.cHk.gb.ax;

import com.bytedance.sdk.component.cHk.gb.Ofk;
import com.bytedance.sdk.component.cHk.gb.jK;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY {
    public static void gb(AtomicLong atomicLong, int i) {
        jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM != null && jKVarYM.Czi() && atomicLong != null) {
            atomicLong.getAndAdd(i);
        }
    }
}
