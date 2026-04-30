package com.bytedance.sdk.component.cHk.gb.gb;

import com.bytedance.sdk.component.cHk.gb.Ofk;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class pFY extends gb {
    private final Queue<String> ax;
    private final gq gb;
    private final ax pFY;

    @Override // com.bytedance.sdk.component.cHk.gb.gb.gq
    public synchronized void gb(com.bytedance.sdk.component.cHk.gb.gq.gb gbVar, int i) {
        gq gqVar;
        if (i != 5) {
            try {
                if (Ofk.Czi().YM().gb(Ofk.Czi().cHk()) && (gqVar = this.gb) != null && gbVar != null) {
                    gqVar.gb(gbVar, i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ax axVar = this.pFY;
        if (axVar != null && gbVar != null) {
            axVar.gb(gbVar, i);
        }
    }

    public pFY() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.ax = concurrentLinkedQueue;
        this.gb = new cHk(concurrentLinkedQueue);
        this.pFY = new ax();
    }

    @Override // com.bytedance.sdk.component.cHk.gb.gb.gq
    public synchronized void gb(int i, List<com.bytedance.sdk.component.cHk.gb.gq.gb> list) {
        try {
            Iterator<com.bytedance.sdk.component.cHk.gb.gq.gb> it = list.iterator();
            while (it.hasNext()) {
                this.ax.remove(it.next().ax());
            }
            gq gqVar = this.gb;
            if (gqVar != null) {
                gqVar.gb(i, list);
            }
            ax axVar = this.pFY;
            if (axVar != null) {
                axVar.gb(i, list);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0018 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000f, B:66:0x014b, B:69:0x0152, B:70:0x0156, B:72:0x015c, B:76:0x016e, B:11:0x0018, B:13:0x002b, B:15:0x0031, B:16:0x003d, B:18:0x0043, B:21:0x0054, B:22:0x005f, B:24:0x0065, B:25:0x006f, B:27:0x0075, B:29:0x0085, B:30:0x008d, B:31:0x0091, B:33:0x0097, B:34:0x00a5, B:35:0x00b0, B:37:0x00b6, B:38:0x00c4, B:39:0x00c9, B:41:0x00d2, B:43:0x00d8, B:44:0x00db, B:46:0x00e3, B:48:0x00e9, B:49:0x00f2, B:51:0x00f8, B:52:0x0106, B:54:0x010f, B:55:0x0113, B:57:0x0119, B:59:0x0125, B:60:0x0129, B:61:0x0134, B:63:0x013a), top: B:81:0x0001 }] */
    @Override // com.bytedance.sdk.component.cHk.gb.gb.gq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.bytedance.sdk.component.cHk.gb.gq.gb> gb(int r7, int r8, java.util.List<java.lang.String> r9) {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.cHk.gb.gb.pFY.gb(int, int, java.util.List):java.util.List");
    }

    @Override // com.bytedance.sdk.component.cHk.gb.gb.gq
    public synchronized boolean gb(int i, boolean z) {
        if (this.gb.gb(i, z)) {
            com.bytedance.sdk.component.cHk.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.gb.pFY.gq.gq.oD(), 1);
            return true;
        }
        if ((i != 1 && i != 2) || !this.pFY.gb(i, z)) {
            return false;
        }
        com.bytedance.sdk.component.cHk.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.gb.pFY.gq.gq.MW(), 1);
        return true;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.gb.gq
    public void gb(int i, long j) {
        this.pFY.gb(i, j);
        this.gb.gb(i, j);
    }
}
