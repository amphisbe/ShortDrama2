package com.bytedance.sdk.openadsdk.mediation.Rct.Ofk;

import android.util.Pair;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class jK {
    private int gb = 0;
    private final ArrayList<ax> pFY = new ArrayList<>();

    public synchronized void ax() {
        try {
            int i = this.gb - 1;
            this.gb = i;
            if (i < 0) {
                this.gb = 0;
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, "decreaseNum mLinkNum : " + this.gb);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean gb() {
        return this.pFY.size() > this.gb;
    }

    public synchronized void pFY() {
        this.gb++;
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, "increaseNum mLinkNum : " + this.gb);
    }

    public synchronized Pair<ArrayList<ax>, ArrayList<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is>> gb(Is is, com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.ax axVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        try {
            gq gqVarBPf = is.BPf();
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), "deal result check cache");
            Iterator<ax> it = this.pFY.iterator();
            while (it.hasNext()) {
                ax next = it.next();
                if (!next.ax() || next.gb() || !next.Is().ZMn()) {
                    if (next.CJb()) {
                        if (next.Wm()) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), " ", next.jK().pFY(), " is won, don't add it");
                        } else {
                            arrayList.add(next);
                            if (next.ax()) {
                                arrayList2.add(next.Is());
                            }
                        }
                    }
                }
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), " ", next.jK().pFY(), " is expiration or not ready, remove it");
                it.remove();
            }
            int iTd = gqVarBPf.td();
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), " need add top ", Integer.valueOf(iTd));
            Object[] array = axVar.Ofk().toArray();
            Arrays.sort(array);
            for (int i = 0; i < array.length; i++) {
                ax axVar2 = (ax) array[i];
                if (i < iTd && !axVar2.bwT()) {
                    axVar2.jK(true);
                    com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), " add to global cache ", axVar2.jK().pFY());
                    this.pFY.add(axVar2);
                }
                arrayList.add(axVar2);
                if (axVar2.ax()) {
                    arrayList2.add(axVar2.Is());
                }
            }
            pFY(is);
            Collections.sort(this.pFY);
            Collections.sort(arrayList);
        } catch (Throwable th) {
            throw th;
        }
        return new Pair<>(arrayList, arrayList2);
    }

    private synchronized void pFY(Is is) {
        ax axVarRemove;
        try {
            int size = this.pFY.size() - (this.gb + is.BPf().ChH());
            if (size > 0) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), "need remove bottom num ", Integer.valueOf(size));
                Collections.sort(this.pFY);
                while (size > 0) {
                    int size2 = this.pFY.size() - 1;
                    if (size2 >= 0 && (axVarRemove = this.pFY.remove(size2)) != null) {
                        axVarRemove.jK(false);
                    }
                    size--;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized void pFY(ax axVar) {
        if (!axVar.bwT()) {
            axVar.jK(true);
            this.pFY.add(axVar);
            pFY(axVar.gq());
        }
    }

    public synchronized boolean gb(Is is) {
        return this.pFY.size() < this.gb + is.BPf().Bn();
    }

    public synchronized boolean gb(Is is, com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb gbVar) {
        try {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), "saveCacheByPreLoadResult");
            for (Object obj : gbVar.cHk().Ofk().toArray()) {
                ax axVar = (ax) obj;
                if (!axVar.bwT()) {
                    axVar.jK(true);
                    this.pFY.add(axVar);
                }
            }
            if (gb(is)) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), "need continue global preload");
                return true;
            }
            pFY(is);
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized ArrayList<ax> gb(com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.ax axVar) {
        ArrayList<ax> arrayList;
        try {
            arrayList = new ArrayList<>(this.pFY);
            Object[] array = axVar.Ofk().toArray();
            Arrays.sort(array);
            for (Object obj : array) {
                ax axVar2 = (ax) obj;
                if (!axVar2.bwT()) {
                    arrayList.add(axVar2);
                }
            }
            Collections.sort(arrayList);
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized void gb(ax axVar) {
        axVar.jK(false);
        this.pFY.remove(axVar);
    }
}
