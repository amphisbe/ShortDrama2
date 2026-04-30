package com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax;

import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax {
    private final Is gb;
    private final PriorityBlockingQueue<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax> pFY = new PriorityBlockingQueue<>();
    private ArrayList<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is> ax = null;

    public synchronized ArrayList<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is> cHk() {
        return this.ax;
    }

    public Is gb() {
        return this.gb;
    }

    public com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax pFY() {
        return this.pFY.peek();
    }

    public boolean Czi() {
        while (!this.pFY.isEmpty()) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVarPFY = pFY();
            if (axVarPFY.CJb()) {
                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(axVarPFY, this.gb);
                return true;
            }
            this.pFY.remove(axVarPFY);
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb((com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null, this.gb);
        return false;
    }

    public PriorityBlockingQueue<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax> Ofk() {
        return this.pFY;
    }

    public com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax ax() {
        return this.pFY.poll();
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        this.pFY.add(axVar);
    }

    public int gq() {
        return this.pFY.size();
    }

    public com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax jK() {
        if (this.pFY.size() < 2) {
            return null;
        }
        Object[] array = this.pFY.toArray();
        Arrays.sort(array);
        return (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) array[1];
    }

    public void pFY(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        this.pFY.remove(axVar);
    }

    public ax(Is is) {
        this.gb = is;
    }

    public void gb(ArrayList<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is> arrayList) {
        this.ax = arrayList;
    }
}
