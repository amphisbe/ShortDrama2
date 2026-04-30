package com.bytedance.sdk.component.adexpress.pFY;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.pFY.LQ;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Rct implements LQ.gb {
    private id ax;
    kf gb;
    private AtomicBoolean gq = new AtomicBoolean(false);

    @NonNull
    private List<LQ> pFY;

    @Override // com.bytedance.sdk.component.adexpress.pFY.LQ.gb
    public void gb() {
        this.ax.gq();
        Iterator<LQ> it = this.pFY.iterator();
        while (it.hasNext() && !it.next().gb(this)) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.LQ.gb
    public boolean pFY(LQ lq) {
        int iIndexOf = this.pFY.indexOf(lq);
        return iIndexOf < this.pFY.size() - 1 && iIndexOf >= 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.LQ.gb
    public boolean ax() {
        return this.gq.get();
    }

    public Rct(List<LQ> list, id idVar) {
        this.pFY = list;
        this.ax = idVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.LQ.gb
    public kf pFY() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.LQ.gb
    public void gb(LQ lq) {
        int iIndexOf = this.pFY.indexOf(lq);
        if (iIndexOf < 0) {
            return;
        }
        do {
            iIndexOf++;
            if (iIndexOf >= this.pFY.size()) {
                return;
            }
        } while (!this.pFY.get(iIndexOf).gb(this));
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.LQ.gb
    public void gb(kf kfVar) {
        this.gb = kfVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.LQ.gb
    public void gb(boolean z) {
        this.gq.getAndSet(z);
    }
}
