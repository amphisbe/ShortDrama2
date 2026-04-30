package com.bytedance.adsdk.pFY.gb.pFY;

import android.graphics.Path;
import com.bytedance.adsdk.pFY.gb.gb.BPf;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Db extends gb<com.bytedance.adsdk.pFY.ax.pFY.pn, Path> {
    private List<BPf> cHk;
    private final com.bytedance.adsdk.pFY.ax.pFY.pn gq;
    private final Path jK;

    public void gb(List<BPf> list) {
        this.cHk = list;
    }

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb
    /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
    public Path gb(com.bytedance.adsdk.pFY.Czi.gb<com.bytedance.adsdk.pFY.ax.pFY.pn> gbVar, float f) {
        this.gq.gb(gbVar.gb, gbVar.pFY, f);
        com.bytedance.adsdk.pFY.ax.pFY.pn pnVarGb = this.gq;
        List<BPf> list = this.cHk;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                pnVarGb = this.cHk.get(size).gb(pnVarGb);
            }
        }
        com.bytedance.adsdk.pFY.cHk.jK.gb(pnVarGb, this.jK);
        return this.jK;
    }

    public Db(List<com.bytedance.adsdk.pFY.Czi.gb<com.bytedance.adsdk.pFY.ax.pFY.pn>> list) {
        super(list);
        this.gq = new com.bytedance.adsdk.pFY.ax.pFY.pn();
        this.jK = new Path();
    }
}
