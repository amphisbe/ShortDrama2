package com.bytedance.adsdk.pFY.ax.ax;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.LongSparseArray;
import com.bytedance.adsdk.pFY.ax.ax.jK;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class pFY extends gb {
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> Czi;
    private final Paint Is;
    private final RectF LQ;
    private final List<gb> Ofk;
    private boolean Rct;
    private final RectF id;

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb
    public void gb(boolean z) {
        super.gb(z);
        Iterator<gb> it = this.Ofk.iterator();
        while (it.hasNext()) {
            it.next().gb(z);
        }
    }

    public void pFY(boolean z) {
        this.Rct = z;
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.pFY.ax.ax.pFY$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] gb;

        static {
            int[] iArr = new int[jK.pFY.values().length];
            gb = iArr;
            try {
                iArr[jK.pFY.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                gb[jK.pFY.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public List<gb> Rct() {
        return this.Ofk;
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb
    public void pFY(Canvas canvas, Matrix matrix, int i) {
        super.pFY(canvas, matrix, i);
        com.bytedance.adsdk.pFY.jK.gb("CompositionLayer#draw");
        this.LQ.set(0.0f, 0.0f, this.ax.Ofk(), this.ax.id());
        matrix.mapRect(this.LQ);
        boolean z = this.pFY.id() && this.Ofk.size() > 1 && i != 255;
        if (z) {
            this.Is.setAlpha(i);
            com.bytedance.adsdk.pFY.cHk.cHk.gb(canvas, this.LQ, this.Is);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.Ofk.size() - 1; size >= 0; size--) {
            if (((this.Rct || !"__container".equals(this.ax.cHk())) && !this.LQ.isEmpty()) ? canvas.clipRect(this.LQ) : true) {
                this.Ofk.get(size).gb(canvas, matrix, i);
            }
        }
        canvas.restore();
        com.bytedance.adsdk.pFY.jK.pFY("CompositionLayer#draw");
    }

    public pFY(com.bytedance.adsdk.pFY.id idVar, jK jKVar, List<jK> list, com.bytedance.adsdk.pFY.Czi czi, Context context) {
        int i;
        gb gbVar;
        jK.pFY pfyRct;
        int i2;
        super(idVar, jKVar);
        this.Ofk = new ArrayList();
        this.id = new RectF();
        this.LQ = new RectF();
        this.Is = new Paint();
        this.Rct = true;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyEo = jKVar.eo();
        if (pfyEo != null) {
            com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVarGb = pfyEo.gb();
            this.Czi = gbVarGb;
            gb(gbVarGb);
            this.Czi.gb(this);
        } else {
            this.Czi = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(czi.Db().size());
        int size = list.size() - 1;
        gb gbVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            jK jKVar2 = list.get(size);
            gb gbVarGb2 = gb.gb(this, jKVar2, idVar, czi, context);
            if (gbVarGb2 != null) {
                longSparseArray.put(gbVarGb2.pFY().jK(), gbVarGb2);
                if (gbVar2 != null) {
                    gbVar2.gb(gbVarGb2);
                    gbVar2 = null;
                } else {
                    this.Ofk.add(0, gbVarGb2);
                    if (jKVar2 != null && (pfyRct = jKVar2.Rct()) != null && ((i2 = AnonymousClass1.gb[pfyRct.ordinal()]) == 1 || i2 == 2)) {
                        gbVar2 = gbVarGb2;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            gb gbVar3 = (gb) longSparseArray.get(longSparseArray.keyAt(i));
            if (gbVar3 != null && (gbVar = (gb) longSparseArray.get(gbVar3.pFY().Db())) != null) {
                gbVar3.pFY(gbVar);
            }
        }
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb, com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(RectF rectF, Matrix matrix, boolean z) {
        super.gb(rectF, matrix, z);
        for (int size = this.Ofk.size() - 1; size >= 0; size--) {
            this.id.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.Ofk.get(size).gb(this.id, this.gb, true);
            rectF.union(this.id);
        }
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb
    public void gb(float f) {
        super.gb(f);
        if (this.Czi != null) {
            f = ((this.Czi.Czi().floatValue() * this.ax.gb().Rct()) - this.ax.gb().cHk()) / (this.pFY.lK().ZMn() + 0.01f);
        }
        if (this.Czi == null) {
            f -= this.ax.ax();
        }
        if (this.ax.pFY() != 0.0f && !"__container".equals(this.ax.cHk())) {
            f /= this.ax.pFY();
        }
        for (int size = this.Ofk.size() - 1; size >= 0; size--) {
            this.Ofk.get(size).gb(f);
        }
    }
}
