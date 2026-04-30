package com.bytedance.sdk.component.cHk.pFY.gb.gb;

import com.bytedance.sdk.component.cHk.pFY.gb.Ofk;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY extends gb {
    private final Queue<String> ax;
    private final gq gb;
    private final ax pFY;

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gq
    public synchronized void gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar, int i) {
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

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gq
    public synchronized void gb(int i, List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list) {
        try {
            Iterator<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> it = list.iterator();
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
    /* JADX WARN: Removed duplicated region for block: B:11:0x002a A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000f, B:66:0x018b, B:69:0x0192, B:70:0x0196, B:72:0x019c, B:76:0x01ae, B:11:0x002a, B:13:0x003d, B:15:0x0043, B:16:0x0061, B:18:0x0067, B:21:0x0078, B:22:0x0083, B:24:0x0089, B:25:0x0093, B:27:0x0099, B:29:0x00a9, B:30:0x00b6, B:31:0x00ba, B:33:0x00c0, B:34:0x00ce, B:35:0x00d9, B:37:0x00df, B:38:0x00ed, B:39:0x00f2, B:41:0x00fb, B:43:0x0101, B:44:0x0104, B:46:0x010c, B:48:0x0112, B:49:0x011b, B:51:0x0121, B:52:0x012f, B:54:0x014a, B:55:0x014e, B:57:0x0154, B:59:0x0160, B:60:0x0169, B:61:0x0174, B:63:0x017a), top: B:81:0x0001 }] */
    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> gb(int r7, int r8, java.util.List<java.lang.String> r9) {
        /*
            Method dump skipped, instruction units count: 439
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY.gb(int, int, java.util.List):java.util.List");
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gq
    public synchronized boolean gb(int i, boolean z) {
        if (this.gb.gb(i, z)) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.ax("memory meet");
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.oD(), 1);
            return true;
        }
        if ((i != 1 && i != 2) || !this.pFY.gb(i, z)) {
            return false;
        }
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.ax("db meet");
        com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.MW(), 1);
        return true;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gq
    public void gb(int i, long j) {
        this.pFY.gb(i, j);
        this.gb.gb(i, j);
    }
}
