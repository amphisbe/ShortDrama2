package com.bytedance.sdk.openadsdk.core.Czi;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.settings.cHk;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class gb {
    private static volatile long ax;
    private static volatile gb gb;
    private static volatile boolean pFY;
    private Handler jK;
    private final Queue<C0245gb> gq = new LinkedList();
    private final cHk cHk = ZMn.gq();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Czi.gb$gb, reason: collision with other inner class name */
    public static class C0245gb {
        private final long gb;
        private final String pFY;

        private C0245gb(long j, String str) {
            this.gb = j;
            this.pFY = str;
        }
    }

    private synchronized boolean pFY(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iEo = this.cHk.eo();
        long jCJb = this.cHk.CJb();
        if (this.gq.size() <= 0 || this.gq.size() < iEo) {
            this.gq.offer(new C0245gb(jCurrentTimeMillis, str));
        } else {
            long jAbs = Math.abs(jCurrentTimeMillis - this.gq.peek().gb);
            if (jAbs <= jCJb) {
                pFY(jCJb - jAbs);
                return true;
            }
            this.gq.poll();
            this.gq.offer(new C0245gb(jCurrentTimeMillis, str));
        }
        return false;
    }

    public synchronized String ax() {
        String str;
        try {
            HashMap map = new HashMap();
            for (C0245gb c0245gb : this.gq) {
                if (map.containsKey(c0245gb.pFY)) {
                    map.put(c0245gb.pFY, Integer.valueOf(((Integer) map.get(c0245gb.pFY)).intValue() + 1));
                } else {
                    map.put(c0245gb.pFY, 1);
                }
            }
            str = "";
            int i = Integer.MIN_VALUE;
            for (String str2 : map.keySet()) {
                int iIntValue = ((Integer) map.get(str2)).intValue();
                if (i < iIntValue) {
                    str = str2;
                    i = iIntValue;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }

    public static gb gb() {
        if (gb == null) {
            synchronized (gb.class) {
                try {
                    if (gb == null) {
                        gb = new gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private gb() {
    }

    public synchronized boolean gb(String str) {
        try {
            if (pFY(str)) {
                gb(true);
                gb(ax);
            } else {
                gb(false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return pFY;
    }

    private synchronized void gb(long j) {
        try {
            if (this.jK == null) {
                this.jK = new Handler(Looper.getMainLooper());
            }
            this.jK.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Czi.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    gb.this.gb(false);
                }
            }, j);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean pFY() {
        return pFY;
    }

    private synchronized void pFY(long j) {
        ax = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void gb(boolean z) {
        pFY = z;
    }
}
