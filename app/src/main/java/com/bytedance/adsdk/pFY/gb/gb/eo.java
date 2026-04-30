package com.bytedance.adsdk.pFY.gb.gb;

import com.bytedance.adsdk.pFY.ax.pFY.BPf;
import com.bytedance.adsdk.pFY.gb.pFY.gb;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class eo implements ax, gb.InterfaceC0192gb {
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<?, Float> Czi;
    private final List<gb.InterfaceC0192gb> ax = new ArrayList();
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<?, Float> cHk;
    private final String gb;
    private final BPf.gb gq;
    private final com.bytedance.adsdk.pFY.gb.pFY.gb<?, Float> jK;
    private final boolean pFY;

    @Override // com.bytedance.adsdk.pFY.gb.gb.ax
    public void gb(List<ax> list, List<ax> list2) {
    }

    public com.bytedance.adsdk.pFY.gb.pFY.gb<?, Float> ax() {
        return this.jK;
    }

    public boolean cHk() {
        return this.pFY;
    }

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.InterfaceC0192gb
    public void gb() {
        for (int i = 0; i < this.ax.size(); i++) {
            this.ax.get(i).gb();
        }
    }

    public com.bytedance.adsdk.pFY.gb.pFY.gb<?, Float> gq() {
        return this.cHk;
    }

    public com.bytedance.adsdk.pFY.gb.pFY.gb<?, Float> jK() {
        return this.Czi;
    }

    public BPf.gb pFY() {
        return this.gq;
    }

    public eo(com.bytedance.adsdk.pFY.ax.ax.gb gbVar, com.bytedance.adsdk.pFY.ax.pFY.BPf bPf) {
        this.gb = bPf.gb();
        this.pFY = bPf.cHk();
        this.gq = bPf.pFY();
        com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVarGb = bPf.gq().gb();
        this.jK = gbVarGb;
        com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVarGb2 = bPf.ax().gb();
        this.cHk = gbVarGb2;
        com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVarGb3 = bPf.jK().gb();
        this.Czi = gbVarGb3;
        gbVar.gb(gbVarGb);
        gbVar.gb(gbVarGb2);
        gbVar.gb(gbVarGb3);
        gbVarGb.gb(this);
        gbVarGb2.gb(this);
        gbVarGb3.gb(this);
    }

    public void gb(gb.InterfaceC0192gb interfaceC0192gb) {
        this.ax.add(interfaceC0192gb);
    }
}
