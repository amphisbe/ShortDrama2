package com.bytedance.sdk.component.adexpress.gq;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gq {
    public static void gb(com.bytedance.sdk.component.Ofk.Ofk ofk, int i) {
        if (ofk == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.gb.gb.ax axVarAx = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax();
        ExecutorService executorServicePn = axVarAx != null ? axVarAx.pn() : null;
        if (executorServicePn == null) {
            com.bytedance.sdk.component.Ofk.cHk.gb(ofk, i);
        } else {
            ofk.setPriority(i);
            executorServicePn.execute(ofk);
        }
    }

    public static void pFY(com.bytedance.sdk.component.Ofk.Ofk ofk, int i) {
        if (ofk == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.gb.gb.ax axVarAx = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax();
        ExecutorService executorServiceDb = axVarAx != null ? axVarAx.Db() : null;
        if (executorServiceDb == null) {
            com.bytedance.sdk.component.Ofk.cHk.gb(ofk);
        } else {
            ofk.setPriority(i);
            executorServiceDb.execute(ofk);
        }
    }

    public static ScheduledFuture gb(Runnable runnable, long j, TimeUnit timeUnit) {
        return com.bytedance.sdk.component.Ofk.cHk.cHk().schedule(runnable, j, timeUnit);
    }
}
