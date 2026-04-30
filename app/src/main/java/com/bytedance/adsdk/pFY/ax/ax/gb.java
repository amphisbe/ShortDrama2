package com.bytedance.adsdk.pFY.ax.ax;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.pFY.ax.ax.jK;
import com.bytedance.adsdk.pFY.ax.pFY.Ofk;
import com.bytedance.adsdk.pFY.ax.pFY.pn;
import com.bytedance.adsdk.pFY.gb.pFY.YM;
import com.bytedance.adsdk.pFY.gb.pFY.gb;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class gb implements com.bytedance.adsdk.pFY.gb.gb.jK, gb.InterfaceC0192gb {
    private final RectF BPf;
    private final String CJb;
    private final Paint Db;
    private com.bytedance.adsdk.pFY.gb.pFY.gq ED;
    private final Paint Is;
    private Paint OR;
    private final Paint Rct;
    private gb Wm;
    private final RectF YM;
    private final RectF ZMn;
    final jK ax;
    private gb bwT;
    BlurMaskFilter cHk;
    private com.bytedance.adsdk.pFY.gb.pFY.Ofk eo;
    private final RectF fw;
    final Matrix gb;
    final YM gq;
    private boolean ixo;
    float jK;
    private final RectF kf;
    private final List<com.bytedance.adsdk.pFY.gb.pFY.gb<?, ?>> lK;
    private List<gb> lw;
    private float oD;
    final com.bytedance.adsdk.pFY.id pFY;
    private final Paint pn;
    private final Matrix pst;
    private boolean rpe;
    private final Path Czi = new Path();
    private final Matrix Ofk = new Matrix();
    private final Matrix id = new Matrix();
    private final Paint LQ = new com.bytedance.adsdk.pFY.gb.gb(1);

    @Override // com.bytedance.adsdk.pFY.gb.gb.ax
    public void gb(List<com.bytedance.adsdk.pFY.gb.gb.ax> list, List<com.bytedance.adsdk.pFY.gb.gb.ax> list2) {
    }

    public Matrix gq() {
        return this.pst;
    }

    public String jK() {
        jK jKVar = this.ax;
        if (jKVar != null) {
            return jKVar.Czi();
        }
        return null;
    }

    public jK pFY() {
        return this.ax;
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.pFY.ax.ax.gb$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] gb;
        static final /* synthetic */ int[] pFY;

        static {
            int[] iArr = new int[Ofk.gb.values().length];
            pFY = iArr;
            try {
                iArr[Ofk.gb.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                pFY[Ofk.gb.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                pFY[Ofk.gb.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                pFY[Ofk.gb.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[jK.gb.values().length];
            gb = iArr2;
            try {
                iArr2[jK.gb.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                gb[jK.gb.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                gb[jK.gb.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                gb[jK.gb.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                gb[jK.gb.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                gb[jK.gb.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                gb[jK.gb.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    private void Db() {
        this.pFY.invalidateSelf();
    }

    private void Rct() {
        if (this.ax.gq().isEmpty()) {
            pFY(true);
            return;
        }
        com.bytedance.adsdk.pFY.gb.pFY.gq gqVar = new com.bytedance.adsdk.pFY.gb.pFY.gq(this.ax.gq());
        this.ED = gqVar;
        gqVar.gb();
        this.ED.gb(new gb.InterfaceC0192gb() { // from class: com.bytedance.adsdk.pFY.ax.ax.gb.1
            @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.InterfaceC0192gb
            public void gb() {
                gb gbVar = gb.this;
                gbVar.pFY(gbVar.ED.id() == 1.0f);
            }
        });
        pFY(this.ED.Czi().floatValue() == 1.0f);
        gb(this.ED);
    }

    private void gq(Canvas canvas, Matrix matrix, com.bytedance.adsdk.pFY.gb.pFY.gb<pn, Path> gbVar, com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVar2) {
        com.bytedance.adsdk.pFY.cHk.cHk.gb(canvas, this.kf, this.Is);
        this.Czi.set(gbVar.Czi());
        this.Czi.transform(matrix);
        this.LQ.setAlpha((int) (gbVar2.Czi().intValue() * 2.55f));
        canvas.drawPath(this.Czi, this.LQ);
        canvas.restore();
    }

    private void kf() {
        if (this.lw != null) {
            return;
        }
        if (this.Wm == null) {
            this.lw = Collections.EMPTY_LIST;
            return;
        }
        this.lw = new ArrayList();
        for (gb gbVar = this.Wm; gbVar != null; gbVar = gbVar.Wm) {
            this.lw.add(gbVar);
        }
    }

    private boolean pn() {
        if (this.eo.pFY().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.eo.gb().size(); i++) {
            if (this.eo.gb().get(i).gb() != Ofk.gb.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    public boolean Czi() {
        com.bytedance.adsdk.pFY.gb.pFY.Ofk ofk = this.eo;
        return (ofk == null || ofk.pFY().isEmpty()) ? false : true;
    }

    public com.bytedance.adsdk.pFY.jK.LQ Is() {
        return this.ax.Wm();
    }

    public com.bytedance.adsdk.pFY.ax.pFY.gb LQ() {
        return this.ax.bwT();
    }

    public boolean Ofk() {
        return this.rpe;
    }

    public boolean ax() {
        return this.bwT != null;
    }

    public float cHk() {
        return this.oD;
    }

    public String id() {
        return this.ax.cHk();
    }

    public void pFY(gb gbVar) {
        this.Wm = gbVar;
    }

    public gb(com.bytedance.adsdk.pFY.id idVar, jK jKVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.Is = new com.bytedance.adsdk.pFY.gb.gb(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.Rct = new com.bytedance.adsdk.pFY.gb.gb(1, mode2);
        com.bytedance.adsdk.pFY.gb.gb gbVar = new com.bytedance.adsdk.pFY.gb.gb(1);
        this.Db = gbVar;
        this.pn = new com.bytedance.adsdk.pFY.gb.gb(PorterDuff.Mode.CLEAR);
        this.kf = new RectF();
        this.YM = new RectF();
        this.ZMn = new RectF();
        this.fw = new RectF();
        this.BPf = new RectF();
        this.gb = new Matrix();
        this.lK = new ArrayList();
        this.rpe = true;
        this.jK = 0.0f;
        this.pst = new Matrix();
        this.oD = 1.0f;
        this.pFY = idVar;
        this.ax = jKVar;
        this.CJb = jKVar.cHk() + "#draw";
        if (jKVar.Rct() == jK.pFY.INVERT) {
            gbVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            gbVar.setXfermode(new PorterDuffXfermode(mode));
        }
        YM ymLQ = jKVar.kf().LQ();
        this.gq = ymLQ;
        ymLQ.gb((gb.InterfaceC0192gb) this);
        if (jKVar.LQ() != null && !jKVar.LQ().isEmpty()) {
            com.bytedance.adsdk.pFY.gb.pFY.Ofk ofk = new com.bytedance.adsdk.pFY.gb.pFY.Ofk(jKVar.LQ());
            this.eo = ofk;
            Iterator<com.bytedance.adsdk.pFY.gb.pFY.gb<pn, Path>> it = ofk.pFY().iterator();
            while (it.hasNext()) {
                it.next().gb(this);
            }
            for (com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVar2 : this.eo.ax()) {
                gb(gbVar2);
                gbVar2.gb(this);
            }
        }
        Rct();
    }

    private void ax(float f) {
        this.pFY.lK().ax().gb(this.ax.cHk(), f);
    }

    public static gb gb(pFY pfy, jK jKVar, com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, Context context) {
        switch (AnonymousClass2.gb[jKVar.Is().ordinal()]) {
            case 1:
                return new Czi(idVar, jKVar, pfy, czi);
            case 2:
                return new pFY(idVar, jKVar, czi.pFY(jKVar.Czi()), czi, context);
            case 3:
                return new Ofk(idVar, jKVar);
            case 4:
                if (gb(idVar, jKVar, "text:")) {
                    return new ax(idVar, jKVar, context);
                }
                if (gb(idVar, jKVar, "videoview:")) {
                    return new LQ(idVar, jKVar, context);
                }
                return new gq(idVar, jKVar);
            case 5:
                return new cHk(idVar, jKVar);
            case 6:
                return new id(idVar, jKVar);
            default:
                Objects.toString(jKVar.Is());
                return null;
        }
    }

    private void jK(Canvas canvas, Matrix matrix, com.bytedance.adsdk.pFY.gb.pFY.gb<pn, Path> gbVar, com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVar2) {
        com.bytedance.adsdk.pFY.cHk.cHk.gb(canvas, this.kf, this.Is);
        canvas.drawRect(this.kf, this.LQ);
        this.Rct.setAlpha((int) (gbVar2.Czi().intValue() * 2.55f));
        this.Czi.set(gbVar.Czi());
        this.Czi.transform(matrix);
        canvas.drawPath(this.Czi, this.Rct);
        canvas.restore();
    }

    private void pFY(RectF rectF, Matrix matrix) {
        if (ax() && this.ax.Rct() != jK.pFY.INVERT) {
            this.fw.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.bwT.gb(this.fw, matrix, true);
            if (rectF.intersect(this.fw)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void ax(Canvas canvas, Matrix matrix, com.bytedance.adsdk.pFY.gb.pFY.gb<pn, Path> gbVar, com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVar2) {
        com.bytedance.adsdk.pFY.cHk.cHk.gb(canvas, this.kf, this.Rct);
        canvas.drawRect(this.kf, this.LQ);
        this.Rct.setAlpha((int) (gbVar2.Czi().intValue() * 2.55f));
        this.Czi.set(gbVar.Czi());
        this.Czi.transform(matrix);
        canvas.drawPath(this.Czi, this.Rct);
        canvas.restore();
    }

    public void pFY(Canvas canvas, Matrix matrix, int i) {
        gb(i);
    }

    private void pFY(Canvas canvas, Matrix matrix, com.bytedance.adsdk.pFY.gb.pFY.gb<pn, Path> gbVar, com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVar2) {
        com.bytedance.adsdk.pFY.cHk.cHk.gb(canvas, this.kf, this.LQ);
        canvas.drawRect(this.kf, this.LQ);
        this.Czi.set(gbVar.Czi());
        this.Czi.transform(matrix);
        this.LQ.setAlpha((int) (gbVar2.Czi().intValue() * 2.55f));
        canvas.drawPath(this.Czi, this.Rct);
        canvas.restore();
    }

    private static boolean gb(com.bytedance.adsdk.pFY.id idVar, jK jKVar, String str) {
        com.bytedance.adsdk.pFY.LQ lqCHk;
        if (idVar == null || jKVar == null || str == null || (lqCHk = idVar.cHk(jKVar.Czi())) == null) {
            return false;
        }
        return str.equals(lqCHk.LQ());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(boolean z) {
        if (z != this.rpe) {
            this.rpe = z;
            Db();
        }
    }

    public void gb(boolean z) {
        if (z && this.OR == null) {
            this.OR = new com.bytedance.adsdk.pFY.gb.gb();
        }
        this.ixo = z;
    }

    @Override // com.bytedance.adsdk.pFY.gb.pFY.gb.InterfaceC0192gb
    public void gb() {
        Db();
    }

    public BlurMaskFilter pFY(float f) {
        if (this.jK == f) {
            return this.cHk;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.cHk = blurMaskFilter;
        this.jK = f;
        return blurMaskFilter;
    }

    public void gb(gb gbVar) {
        this.bwT = gbVar;
    }

    public void gb(com.bytedance.adsdk.pFY.gb.pFY.gb<?, ?> gbVar) {
        if (gbVar == null) {
            return;
        }
        this.lK.add(gbVar);
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(RectF rectF, Matrix matrix, boolean z) {
        this.kf.set(0.0f, 0.0f, 0.0f, 0.0f);
        kf();
        this.gb.set(matrix);
        if (z) {
            List<gb> list = this.lw;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.gb.preConcat(this.lw.get(size).gq.gq());
                }
            } else {
                gb gbVar = this.Wm;
                if (gbVar != null) {
                    this.gb.preConcat(gbVar.gq.gq());
                }
            }
        }
        this.gb.preConcat(this.gq.gq());
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(Canvas canvas, Matrix matrix, int i) {
        Paint paint;
        Integer numCzi;
        com.bytedance.adsdk.pFY.jK.gb(this.CJb);
        if (this.rpe && !this.ax.ED()) {
            kf();
            com.bytedance.adsdk.pFY.jK.gb("Layer#parentMatrix");
            this.pst.set(matrix);
            this.Ofk.reset();
            this.Ofk.set(matrix);
            for (int size = this.lw.size() - 1; size >= 0; size--) {
                this.Ofk.preConcat(this.lw.get(size).gq.gq());
            }
            com.bytedance.adsdk.pFY.jK.pFY("Layer#parentMatrix");
            com.bytedance.adsdk.pFY.gb.pFY.gb<?, Integer> gbVarGb = this.gq.gb();
            int iIntValue = (int) ((((i / 255.0f) * ((gbVarGb == null || (numCzi = gbVarGb.Czi()) == null) ? 100 : numCzi.intValue())) / 100.0f) * 255.0f);
            if (!ax() && !Czi()) {
                this.Ofk.preConcat(this.gq.gq());
                com.bytedance.adsdk.pFY.jK.gb("Layer#drawLayer");
                pFY(canvas, this.Ofk, iIntValue);
                com.bytedance.adsdk.pFY.jK.pFY("Layer#drawLayer");
                ax(com.bytedance.adsdk.pFY.jK.pFY(this.CJb));
                return;
            }
            com.bytedance.adsdk.pFY.jK.gb("Layer#computeBounds");
            gb(this.kf, this.Ofk, false);
            pFY(this.kf, matrix);
            this.Ofk.preConcat(this.gq.gq());
            gb(this.kf, this.Ofk);
            this.YM.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            canvas.getMatrix(this.id);
            if (!this.id.isIdentity()) {
                Matrix matrix2 = this.id;
                matrix2.invert(matrix2);
                this.id.mapRect(this.YM);
            }
            if (!this.kf.intersect(this.YM)) {
                this.kf.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
            com.bytedance.adsdk.pFY.jK.pFY("Layer#computeBounds");
            if (this.kf.width() >= 1.0f && this.kf.height() >= 1.0f) {
                com.bytedance.adsdk.pFY.jK.gb("Layer#saveLayer");
                this.LQ.setAlpha(255);
                com.bytedance.adsdk.pFY.cHk.cHk.gb(canvas, this.kf, this.LQ);
                com.bytedance.adsdk.pFY.jK.pFY("Layer#saveLayer");
                gb(canvas);
                com.bytedance.adsdk.pFY.jK.gb("Layer#drawLayer");
                pFY(canvas, this.Ofk, iIntValue);
                com.bytedance.adsdk.pFY.jK.pFY("Layer#drawLayer");
                if (Czi()) {
                    gb(canvas, this.Ofk);
                }
                if (ax()) {
                    com.bytedance.adsdk.pFY.jK.gb("Layer#drawMatte");
                    com.bytedance.adsdk.pFY.jK.gb("Layer#saveLayer");
                    com.bytedance.adsdk.pFY.cHk.cHk.gb(canvas, this.kf, this.Db, 19);
                    com.bytedance.adsdk.pFY.jK.pFY("Layer#saveLayer");
                    gb(canvas);
                    this.bwT.gb(canvas, matrix, iIntValue);
                    com.bytedance.adsdk.pFY.jK.gb("Layer#restoreLayer");
                    canvas.restore();
                    com.bytedance.adsdk.pFY.jK.pFY("Layer#restoreLayer");
                    com.bytedance.adsdk.pFY.jK.pFY("Layer#drawMatte");
                }
                com.bytedance.adsdk.pFY.jK.gb("Layer#restoreLayer");
                canvas.restore();
                com.bytedance.adsdk.pFY.jK.pFY("Layer#restoreLayer");
            }
            if (this.ixo && (paint = this.OR) != null) {
                paint.setStyle(Paint.Style.STROKE);
                this.OR.setColor(-251901);
                this.OR.setStrokeWidth(4.0f);
                canvas.drawRect(this.kf, this.OR);
                this.OR.setStyle(Paint.Style.FILL);
                this.OR.setColor(1357638635);
                canvas.drawRect(this.kf, this.OR);
            }
            ax(com.bytedance.adsdk.pFY.jK.pFY(this.CJb));
            return;
        }
        com.bytedance.adsdk.pFY.jK.pFY(this.CJb);
    }

    private void gb(Canvas canvas) {
        com.bytedance.adsdk.pFY.jK.gb("Layer#clearLayer");
        RectF rectF = this.kf;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.pn);
        com.bytedance.adsdk.pFY.jK.pFY("Layer#clearLayer");
    }

    private void gb(RectF rectF, Matrix matrix) {
        this.ZMn.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (Czi()) {
            int size = this.eo.gb().size();
            for (int i = 0; i < size; i++) {
                com.bytedance.adsdk.pFY.ax.pFY.Ofk ofk = this.eo.gb().get(i);
                Path pathCzi = this.eo.pFY().get(i).Czi();
                if (pathCzi != null) {
                    this.Czi.set(pathCzi);
                    this.Czi.transform(matrix);
                    int i2 = AnonymousClass2.pFY[ofk.gb().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        return;
                    }
                    if ((i2 == 3 || i2 == 4) && ofk.gq()) {
                        return;
                    }
                    this.Czi.computeBounds(this.BPf, false);
                    if (i == 0) {
                        this.ZMn.set(this.BPf);
                    } else {
                        RectF rectF2 = this.ZMn;
                        rectF2.set(Math.min(rectF2.left, this.BPf.left), Math.min(this.ZMn.top, this.BPf.top), Math.max(this.ZMn.right, this.BPf.right), Math.max(this.ZMn.bottom, this.BPf.bottom));
                    }
                }
            }
            if (rectF.intersect(this.ZMn)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public void gb(int i) {
        this.oD = ((this.gq.gb() != null ? this.gq.gb().Czi().intValue() : 100) / 100.0f) * (i / 255.0f);
    }

    private void gb(Canvas canvas, Matrix matrix) {
        com.bytedance.adsdk.pFY.jK.gb("Layer#saveLayer");
        com.bytedance.adsdk.pFY.cHk.cHk.gb(canvas, this.kf, this.Is, 19);
        if (Build.VERSION.SDK_INT < 28) {
            gb(canvas);
        }
        com.bytedance.adsdk.pFY.jK.pFY("Layer#saveLayer");
        for (int i = 0; i < this.eo.gb().size(); i++) {
            com.bytedance.adsdk.pFY.ax.pFY.Ofk ofk = this.eo.gb().get(i);
            com.bytedance.adsdk.pFY.gb.pFY.gb<pn, Path> gbVar = this.eo.pFY().get(i);
            com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVar2 = this.eo.ax().get(i);
            int i2 = AnonymousClass2.pFY[ofk.gb().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.LQ.setColor(ViewCompat.MEASURED_STATE_MASK);
                        this.LQ.setAlpha(255);
                        canvas.drawRect(this.kf, this.LQ);
                    }
                    if (ofk.gq()) {
                        ax(canvas, matrix, gbVar, gbVar2);
                    } else {
                        gb(canvas, matrix, gbVar);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (ofk.gq()) {
                            pFY(canvas, matrix, gbVar, gbVar2);
                        } else {
                            gb(canvas, matrix, gbVar, gbVar2);
                        }
                    }
                } else if (ofk.gq()) {
                    jK(canvas, matrix, gbVar, gbVar2);
                } else {
                    gq(canvas, matrix, gbVar, gbVar2);
                }
            } else if (pn()) {
                this.LQ.setAlpha(255);
                canvas.drawRect(this.kf, this.LQ);
            }
        }
        com.bytedance.adsdk.pFY.jK.gb("Layer#restoreLayer");
        canvas.restore();
        com.bytedance.adsdk.pFY.jK.pFY("Layer#restoreLayer");
    }

    private void gb(Canvas canvas, Matrix matrix, com.bytedance.adsdk.pFY.gb.pFY.gb<pn, Path> gbVar, com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVar2) {
        this.Czi.set(gbVar.Czi());
        this.Czi.transform(matrix);
        this.LQ.setAlpha((int) (gbVar2.Czi().intValue() * 2.55f));
        canvas.drawPath(this.Czi, this.LQ);
    }

    private void gb(Canvas canvas, Matrix matrix, com.bytedance.adsdk.pFY.gb.pFY.gb<pn, Path> gbVar) {
        this.Czi.set(gbVar.Czi());
        this.Czi.transform(matrix);
        canvas.drawPath(this.Czi, this.Rct);
    }

    public void gb(float f) {
        this.gq.gb(f);
        if (this.eo != null) {
            for (int i = 0; i < this.eo.pFY().size(); i++) {
                this.eo.pFY().get(i).gb(f);
            }
        }
        com.bytedance.adsdk.pFY.gb.pFY.gq gqVar = this.ED;
        if (gqVar != null) {
            gqVar.gb(f);
        }
        gb gbVar = this.bwT;
        if (gbVar != null) {
            gbVar.gb(f);
        }
        for (int i2 = 0; i2 < this.lK.size(); i2++) {
            this.lK.get(i2).gb(f);
        }
    }
}
