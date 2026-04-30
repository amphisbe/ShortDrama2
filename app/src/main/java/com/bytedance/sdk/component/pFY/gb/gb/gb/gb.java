package com.bytedance.sdk.component.pFY.gb.gb.gb;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb extends com.bytedance.sdk.component.pFY.gb.gq {
    public static volatile LQ gb;
    private ExecutorService gq;
    private List<com.bytedance.sdk.component.pFY.gb.pFY> pFY = new CopyOnWriteArrayList();
    private List<com.bytedance.sdk.component.pFY.gb.pFY> ax = new CopyOnWriteArrayList();

    @Override // com.bytedance.sdk.component.pFY.gb.gq
    public int gb() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.gq
    public List<com.bytedance.sdk.component.pFY.gb.pFY> ax() {
        return this.pFY;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.gq
    public void gb(int i) {
    }

    @Override // com.bytedance.sdk.component.pFY.gb.gq
    public List<com.bytedance.sdk.component.pFY.gb.pFY> gq() {
        return this.ax;
    }

    public boolean jK() {
        return (gb == null || gb.gb() == null) ? false : true;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.gq
    public ExecutorService pFY() {
        ExecutorService executorServiceGb = gb != null ? gb.gb() : null;
        return executorServiceGb != null ? executorServiceGb : this.gq;
    }

    public gb(ExecutorService executorService) {
        this.gq = executorService;
    }

    public static void gb(LQ lq) {
        gb = lq;
    }
}
