package com.bytedance.sdk.openadsdk.mediation.adapter.util;

import com.bytedance.sdk.openadsdk.mediation.Is.Czi;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.jK.gb;
import com.bytedance.sdk.openadsdk.mediation.jK.pFY;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class PAGMObjectRefs {
    private static final ConcurrentHashMap<PAGMBaseAd, ObjectTimingTask> gb = new ConcurrentHashMap<>();
    private static long pFY = 20000;

    public static class ObjectTimingTask implements Runnable {
        private final PAGMBaseAd gb;

        @Override // java.lang.Runnable
        public void run() {
            PAGMObjectRefs.remove(this.gb);
        }

        public ObjectTimingTask(PAGMBaseAd pAGMBaseAd) {
            this.gb = pAGMBaseAd;
        }
    }

    public static void add(PAGMBaseAd pAGMBaseAd) {
        if (pAGMBaseAd != null) {
            ConcurrentHashMap<PAGMBaseAd, ObjectTimingTask> concurrentHashMap = gb;
            if (concurrentHashMap.containsKey(pAGMBaseAd)) {
                return;
            }
            ObjectTimingTask objectTimingTask = new ObjectTimingTask(pAGMBaseAd);
            concurrentHashMap.put(pAGMBaseAd, objectTimingTask);
            pFY pFY2 = gb.gb().pFY();
            if (pFY2 != null) {
                gb(pFY2.id());
            }
            long j = pFY;
            if (j > 0) {
                Czi.gb(objectTimingTask, j);
            }
        }
    }

    public static void remove(PAGMBaseAd pAGMBaseAd) {
        ObjectTimingTask objectTimingTaskRemove;
        if (pAGMBaseAd == null || (objectTimingTaskRemove = gb.remove(pAGMBaseAd)) == null) {
            return;
        }
        Czi.gb(objectTimingTaskRemove);
    }

    private static void gb(long j) {
        if (j >= 2147483647L) {
            return;
        }
        pFY = j;
    }
}
