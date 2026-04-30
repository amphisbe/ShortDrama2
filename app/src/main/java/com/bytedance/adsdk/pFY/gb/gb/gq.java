package com.bytedance.adsdk.pFY.gb.gb;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.pFY.gb.pFY.gb;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gq implements Db, jK, gb.InterfaceC0192gb {
    private final boolean Czi;
    private com.bytedance.adsdk.pFY.gb.pFY.YM Is;
    private List<Db> LQ;
    private final List<ax> Ofk;
    private final Matrix ax;
    private final String cHk;
    private final Paint gb;
    private final Path gq;
    private final com.bytedance.adsdk.pFY.id id;
    private final RectF jK;
    private final RectF pFY;

    public gq(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.ax.ax.gb gbVar, com.bytedance.adsdk.pFY.ax.pFY.YM ym, com.bytedance.adsdk.pFY.Czi czi) {
        this(idVar, gbVar, ym.gb(), ym.ax(), gb(idVar, czi, gbVar, ym.pFY()), gb(ym.pFY()));
    }

    private static List<ax> gb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.ax.ax.gb gbVar, List<com.bytedance.adsdk.pFY.ax.pFY.ax> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            ax axVarGb = list.get(i).gb(idVar, czi, gbVar);
            if (axVarGb != null) {
                arrayList.add(axVarGb);
            }
        }
        return arrayList;
    }

    private boolean jK() {
        int i = 0;
        for (int i2 = 0; i2 < this.Ofk.size(); i2++) {
            if ((this.Ofk.get(i2) instanceof jK) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public Matrix ax() {
        com.bytedance.adsdk.pFY.gb.pFY.YM ym = this.Is;
        if (ym != null) {
            return ym.gq();
        }
        this.ax.reset();
        return this.ax;
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.Db
    public Path gq() {
        this.ax.reset();
        com.bytedance.adsdk.pFY.gb.pFY.YM ym = this.Is;
        if (ym != null) {
            this.ax.set(ym.gq());
        }
        this.gq.reset();
        if (this.Czi) {
            return this.gq;
        }
        for (int size = this.Ofk.size() - 1; size >= 0; size--) {
            ax axVar = this.Ofk.get(size);
            if (axVar instanceof Db) {
                this.gq.addPath(((Db) axVar).gq(), this.ax);
            }
        }
        return this.gq;
    }

    public List<Db> pFY() {
        if (this.LQ == null) {
            this.LQ = new ArrayList();
            for (int i = 0; i < this.Ofk.size(); i++) {
                ax axVar = this.Ofk.get(i);
                if (axVar instanceof Db) {
                    this.LQ.add((Db) axVar);
                }
            }
        }
        return this.LQ;
    }

    public gq(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.ax.ax.gb gbVar, String str, boolean z, List<ax> list, com.bytedance.adsdk.pFY.ax.gb.Rct rct) {
        this.gb = new com.bytedance.adsdk.pFY.gb.gb();
        this.pFY = new RectF();
        this.ax = new Matrix();
        this.gq = new Path();
        this.jK = new RectF();
        this.cHk = str;
        this.id = idVar;
        this.Czi = z;
        this.Ofk = list;
        if (rct != null) {
            com.bytedance.adsdk.pFY.gb.pFY.YM ymLQ = rct.LQ();
            this.Is = ymLQ;
            ymLQ.gb(gbVar);
            this.Is.gb(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            ax axVar = list.get(size);
            if (axVar instanceof LQ) {
                arrayList.add((LQ) axVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((LQ) arrayList.get(size2)).gb(list.listIterator(list.size()));
        }
    }

    public static com.bytedance.adsdk.pFY.ax.gb.Rct gb(List<com.bytedance.adsdk.pFY.ax.pFY.ax> list) {
        for (int i = 0; i < list.size(); i++) {
            com.bytedance.adsdk.pFY.ax.pFY.ax axVar = list.get(i);
            if (axVar instanceof com.bytedance.adsdk.pFY.ax.gb.Rct) {
                return (com.bytedance.adsdk.pFY.ax.gb.Rct) axVar;
            }
        }
        return null;
    }

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.InterfaceC0192gb
    public void gb() {
        this.id.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.ax
    public void gb(List<ax> list, List<ax> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.Ofk.size());
        arrayList.addAll(list);
        for (int size = this.Ofk.size() - 1; size >= 0; size--) {
            ax axVar = this.Ofk.get(size);
            axVar.gb(arrayList, this.Ofk.subList(0, size));
            arrayList.add(axVar);
        }
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(Canvas canvas, Matrix matrix, int i) {
        if (this.Czi) {
            return;
        }
        this.ax.set(matrix);
        com.bytedance.adsdk.pFY.gb.pFY.YM ym = this.Is;
        if (ym != null) {
            this.ax.preConcat(ym.gq());
            i = (int) (((((this.Is.gb() == null ? 100 : this.Is.gb().Czi().intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z = this.id.id() && jK() && i != 255;
        if (z) {
            this.pFY.set(0.0f, 0.0f, 0.0f, 0.0f);
            gb(this.pFY, this.ax, true);
            this.gb.setAlpha(i);
            com.bytedance.adsdk.pFY.cHk.cHk.gb(canvas, this.pFY, this.gb);
        }
        if (z) {
            i = 255;
        }
        for (int size = this.Ofk.size() - 1; size >= 0; size--) {
            ax axVar = this.Ofk.get(size);
            if (axVar instanceof jK) {
                ((jK) axVar).gb(canvas, this.ax, i);
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(RectF rectF, Matrix matrix, boolean z) {
        this.ax.set(matrix);
        com.bytedance.adsdk.pFY.gb.pFY.YM ym = this.Is;
        if (ym != null) {
            this.ax.preConcat(ym.gq());
        }
        this.jK.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.Ofk.size() - 1; size >= 0; size--) {
            ax axVar = this.Ofk.get(size);
            if (axVar instanceof jK) {
                ((jK) axVar).gb(this.jK, this.ax, z);
                rectF.union(this.jK);
            }
        }
    }
}
