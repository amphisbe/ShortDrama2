package com.bytedance.sdk.openadsdk.mediation.Rct.Ofk;

import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Db {
    private final String gb;
    private List<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is> pFY = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public void gb() {
        List<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is> listGb = com.bytedance.sdk.openadsdk.mediation.Ofk.gb.pn.pFY().gb(this.gb);
        synchronized (this) {
            try {
                if (this.pFY.isEmpty()) {
                    this.pFY = listGb;
                } else {
                    this.pFY.addAll(listGb);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Db(String str) {
        this.gb = str;
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new com.bytedance.sdk.component.Ofk.ax.pFY(7, "pagm_sb_disk_init") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Db.1
            @Override // java.lang.Runnable
            public void run() {
                Db.this.gb();
            }
        });
    }

    public synchronized void gb(com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is is, String str) {
        if (is != null && str != null) {
            if (is.BPf()) {
                this.pFY.add(is);
                com.bytedance.sdk.openadsdk.mediation.Ofk.gb.pn.pFY().gb(is, str, is.CJb(), this.gb);
                return;
            }
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.ax(PAGMUserInfoForSegment.TAG, "addServerBiddingWinner param is invalid");
    }

    public synchronized void gb(com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is is) {
        if (is != null) {
            if (is.BPf()) {
                this.pFY.remove(is);
                com.bytedance.sdk.openadsdk.mediation.Ofk.gb.pn.pFY().pFY(is.pn());
                return;
            }
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.ax(PAGMUserInfoForSegment.TAG, "removeServerBiddingWinner param is invalid");
    }

    public synchronized void gb(int i) {
        if (this.pFY.isEmpty()) {
            return;
        }
        int size = this.pFY.size() - i;
        if (size <= 0) {
            return;
        }
        Collections.sort(this.pFY);
        for (int i2 = 0; i2 < size; i2++) {
            int size2 = this.pFY.size() - 1;
            if (size2 >= 0) {
                gb(this.pFY.get(size2));
            }
        }
    }

    public synchronized ArrayList<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is> gb(ArrayList<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is> arrayList, int i) {
        if (arrayList == null) {
            try {
                arrayList = new ArrayList<>();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.pFY.isEmpty()) {
            Collections.sort(arrayList);
            return arrayList;
        }
        Iterator<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is> it = this.pFY.iterator();
        while (it.hasNext()) {
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is next = it.next();
            if (!arrayList.contains(next)) {
                if (next.ZMn()) {
                    it.remove();
                    com.bytedance.sdk.openadsdk.mediation.Ofk.gb.pn.pFY().pFY(next.pn());
                } else {
                    arrayList.add(next);
                }
            }
        }
        Collections.sort(arrayList);
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is is = arrayList.get(0);
        if (is.BPf()) {
            gb(is);
        }
        gb(i);
        return arrayList;
    }
}
