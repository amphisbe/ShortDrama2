package com.bytedance.adsdk.pFY.ax.ax;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.LongSparseArray;
import com.bytedance.adsdk.pFY.ax.gb.Is;
import com.bytedance.adsdk.pFY.ax.pFY;
import com.bytedance.adsdk.pFY.ax.pFY.YM;
import com.bytedance.adsdk.pFY.gb.pFY.kf;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class id extends com.bytedance.adsdk.pFY.ax.ax.gb {
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> BPf;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> CJb;
    private final StringBuilder Czi;
    private final LongSparseArray<String> Db;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> ED;
    private final Paint Is;
    private final Paint LQ;
    private final RectF Ofk;
    private final Map<com.bytedance.adsdk.pFY.ax.gq, List<com.bytedance.adsdk.pFY.gb.gb.gq>> Rct;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> Wm;
    private final com.bytedance.adsdk.pFY.id YM;
    private final com.bytedance.adsdk.pFY.Czi ZMn;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> bwT;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> eo;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> fw;
    private final Matrix id;
    private final kf kf;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> lK;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> lw;
    private final List<gb> pn;
    private com.bytedance.adsdk.pFY.gb.pFY.gb<Typeface, Typeface> rpe;

    public static class gb {
        private String gb;
        private float pFY;

        private gb() {
            this.gb = "";
            this.pFY = 0.0f;
        }

        public void gb(String str, float f) {
            this.gb = str;
            this.pFY = f;
        }
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb, com.bytedance.adsdk.pFY.gb.gb.jK
    public void gb(RectF rectF, Matrix matrix, boolean z) {
        super.gb(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.ZMn.gq().width(), this.ZMn.gq().height());
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gb
    public void pFY(Canvas canvas, Matrix matrix, int i) {
        super.pFY(canvas, matrix, i);
        com.bytedance.adsdk.pFY.ax.pFY pfyCzi = this.kf.Czi();
        com.bytedance.adsdk.pFY.ax.ax axVar = this.ZMn.kf().get(pfyCzi.pFY);
        if (axVar == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        gb(pfyCzi, matrix);
        if (this.YM.lw()) {
            gb(pfyCzi, matrix, axVar, canvas);
        } else {
            gb(pfyCzi, axVar, canvas);
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.pFY.ax.ax.id$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] gb;

        static {
            int[] iArr = new int[pFY.gb.values().length];
            gb = iArr;
            try {
                iArr[pFY.gb.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                gb[pFY.gb.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                gb[pFY.gb.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public id(com.bytedance.adsdk.pFY.id idVar, jK jKVar) {
        com.bytedance.adsdk.pFY.ax.gb.pFY pfy;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfy2;
        com.bytedance.adsdk.pFY.ax.gb.gb gbVar;
        com.bytedance.adsdk.pFY.ax.gb.gb gbVar2;
        super(idVar, jKVar);
        this.Czi = new StringBuilder(2);
        this.Ofk = new RectF();
        this.id = new Matrix();
        int i = 1;
        this.LQ = new Paint(i) { // from class: com.bytedance.adsdk.pFY.ax.ax.id.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.Is = new Paint(i) { // from class: com.bytedance.adsdk.pFY.ax.ax.id.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.Rct = new HashMap();
        this.Db = new LongSparseArray<>();
        this.pn = new ArrayList();
        this.YM = idVar;
        this.ZMn = jKVar.gb();
        kf kfVarGb = jKVar.BPf().gb();
        this.kf = kfVarGb;
        kfVarGb.gb(this);
        gb(kfVarGb);
        Is isCJb = jKVar.CJb();
        if (isCJb != null && (gbVar2 = isCJb.gb) != null) {
            com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVarGb = gbVar2.gb();
            this.fw = gbVarGb;
            gbVarGb.gb(this);
            gb(this.fw);
        }
        if (isCJb != null && (gbVar = isCJb.pFY) != null) {
            com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVarGb2 = gbVar.gb();
            this.CJb = gbVarGb2;
            gbVarGb2.gb(this);
            gb(this.CJb);
        }
        if (isCJb != null && (pfy2 = isCJb.ax) != null) {
            com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVarGb3 = pfy2.gb();
            this.ED = gbVarGb3;
            gbVarGb3.gb(this);
            gb(this.ED);
        }
        if (isCJb != null && (pfy = isCJb.gq) != null) {
            com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVarGb4 = pfy.gb();
            this.Wm = gbVarGb4;
            gbVarGb4.gb(this);
            gb(this.Wm);
        }
    }

    private boolean ax(int i) {
        if (Character.getType(i) != 16 && Character.getType(i) != 27 && Character.getType(i) != 6 && Character.getType(i) != 28 && Character.getType(i) != 8 && Character.getType(i) != 19) {
            return false;
        }
        return true;
    }

    private void gb(com.bytedance.adsdk.pFY.ax.pFY pfy, Matrix matrix) {
        com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVar = this.BPf;
        if (gbVar != null) {
            this.LQ.setColor(gbVar.Czi().intValue());
        } else {
            com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVar2 = this.fw;
            if (gbVar2 != null) {
                this.LQ.setColor(gbVar2.Czi().intValue());
            } else {
                this.LQ.setColor(pfy.Ofk);
            }
        }
        com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVar3 = this.eo;
        if (gbVar3 != null) {
            this.Is.setColor(gbVar3.Czi().intValue());
        } else {
            com.bytedance.adsdk.pFY.gb.pFY.gb<Integer, Integer> gbVar4 = this.CJb;
            if (gbVar4 != null) {
                this.Is.setColor(gbVar4.Czi().intValue());
            } else {
                this.Is.setColor(pfy.id);
            }
        }
        int iIntValue = ((this.gq.gb() == null ? 100 : this.gq.gb().Czi().intValue()) * 255) / 100;
        this.LQ.setAlpha(iIntValue);
        this.Is.setAlpha(iIntValue);
        com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVar5 = this.bwT;
        if (gbVar5 != null) {
            this.Is.setStrokeWidth(gbVar5.Czi().floatValue());
            return;
        }
        com.bytedance.adsdk.pFY.gb.pFY.gb<Float, Float> gbVar6 = this.ED;
        if (gbVar6 != null) {
            this.Is.setStrokeWidth(gbVar6.Czi().floatValue());
        } else {
            this.Is.setStrokeWidth(pfy.LQ * com.bytedance.adsdk.pFY.cHk.cHk.gb());
        }
    }

    private gb pFY(int i) {
        for (int size = this.pn.size(); size < i; size++) {
            this.pn.add(new gb());
        }
        return this.pn.get(i - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void gb(com.bytedance.adsdk.pFY.ax.pFY r17, android.graphics.Matrix r18, com.bytedance.adsdk.pFY.ax.ax r19, android.graphics.Canvas r20) {
        /*
            r16 = this;
            r0 = r16
            r7 = r17
            com.bytedance.adsdk.pFY.gb.pFY.gb<java.lang.Float, java.lang.Float> r1 = r0.lK
            if (r1 == 0) goto L13
            java.lang.Object r1 = r1.Czi()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L15
        L13:
            float r1 = r7.ax
        L15:
            r2 = 1120403456(0x42c80000, float:100.0)
            float r4 = r1 / r2
            float r8 = com.bytedance.adsdk.pFY.cHk.cHk.gb(r18)
            java.lang.String r1 = r7.gb
            java.util.List r9 = r0.gb(r1)
            int r10 = r9.size()
            int r1 = r7.jK
            float r1 = (float) r1
            r2 = 1092616192(0x41200000, float:10.0)
            float r1 = r1 / r2
            com.bytedance.adsdk.pFY.gb.pFY.gb<java.lang.Float, java.lang.Float> r2 = r0.lw
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r2.Czi()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
        L3b:
            float r1 = r1 + r2
        L3c:
            r5 = r1
            goto L4d
        L3e:
            com.bytedance.adsdk.pFY.gb.pFY.gb<java.lang.Float, java.lang.Float> r2 = r0.Wm
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r2.Czi()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            goto L3b
        L4d:
            r11 = 0
            r1 = -1
            r12 = r1
            r13 = r11
        L51:
            if (r13 >= r10) goto La7
            java.lang.Object r1 = r9.get(r13)
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r2 = r7.Db
            if (r2 != 0) goto L5f
            r2 = 0
            goto L61
        L5f:
            float r2 = r2.x
        L61:
            r6 = 1
            r3 = r19
            java.util.List r14 = r0.gb(r1, r2, r3, r4, r5, r6)
            r15 = r11
        L69:
            int r1 = r14.size()
            if (r15 >= r1) goto L9d
            java.lang.Object r1 = r14.get(r15)
            com.bytedance.adsdk.pFY.ax.ax.id$gb r1 = (com.bytedance.adsdk.pFY.ax.ax.id.gb) r1
            int r12 = r12 + 1
            r20.save()
            float r2 = com.bytedance.adsdk.pFY.ax.ax.id.gb.gb(r1)
            r3 = r20
            r0.gb(r3, r7, r12, r2)
            java.lang.String r1 = com.bytedance.adsdk.pFY.ax.ax.id.gb.pFY(r1)
            r6 = r4
            r2 = r7
            r4 = r3
            r7 = r5
            r5 = r8
            r3 = r19
            r0.gb(r1, r2, r3, r4, r5, r6, r7)
            r4 = r6
            r20.restore()
            int r15 = r15 + 1
            r0 = r16
            r5 = r7
            r7 = r17
            goto L69
        L9d:
            r7 = r5
            r5 = r8
            int r13 = r13 + 1
            r0 = r16
            r5 = r7
            r7 = r17
            goto L51
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.pFY.ax.ax.id.gb(com.bytedance.adsdk.pFY.ax.pFY, android.graphics.Matrix, com.bytedance.adsdk.pFY.ax.ax, android.graphics.Canvas):void");
    }

    private void gb(String str, com.bytedance.adsdk.pFY.ax.pFY pfy, com.bytedance.adsdk.pFY.ax.ax axVar, Canvas canvas, float f, float f2, float f3) {
        for (int i = 0; i < str.length(); i++) {
            com.bytedance.adsdk.pFY.ax.gq gqVar = this.ZMn.pn().get(com.bytedance.adsdk.pFY.ax.gq.gb(str.charAt(i), axVar.gb(), axVar.ax()));
            if (gqVar != null) {
                gb(gqVar, f2, pfy, canvas);
                canvas.translate((((float) gqVar.pFY()) * f2 * com.bytedance.adsdk.pFY.cHk.cHk.gb()) + f3, 0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void gb(com.bytedance.adsdk.pFY.ax.pFY r13, com.bytedance.adsdk.pFY.ax.ax r14, android.graphics.Canvas r15) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.pFY.ax.ax.id.gb(com.bytedance.adsdk.pFY.ax.pFY, com.bytedance.adsdk.pFY.ax.ax, android.graphics.Canvas):void");
    }

    private void gb(Canvas canvas, com.bytedance.adsdk.pFY.ax.pFY pfy, int i, float f) {
        PointF pointF = pfy.Rct;
        PointF pointF2 = pfy.Db;
        float fGb = com.bytedance.adsdk.pFY.cHk.cHk.gb();
        float f2 = (i * pfy.cHk * fGb) + (pointF == null ? 0.0f : (pfy.cHk * 0.6f * fGb) + pointF.y);
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int i2 = AnonymousClass3.gb[pfy.gq.ordinal()];
        if (i2 == 1) {
            canvas.translate(f3, f2);
        } else if (i2 == 2) {
            canvas.translate((f3 + f4) - f, f2);
        } else {
            if (i2 != 3) {
                return;
            }
            canvas.translate((f3 + (f4 / 2.0f)) - (f / 2.0f), f2);
        }
    }

    private Typeface gb(com.bytedance.adsdk.pFY.ax.ax axVar) {
        Typeface typefaceCzi;
        com.bytedance.adsdk.pFY.gb.pFY.gb<Typeface, Typeface> gbVar = this.rpe;
        if (gbVar != null && (typefaceCzi = gbVar.Czi()) != null) {
            return typefaceCzi;
        }
        Typeface typefaceGb = this.YM.gb(axVar);
        return typefaceGb != null ? typefaceGb : axVar.gq();
    }

    private List<String> gb(String str) {
        return Arrays.asList(str.replaceAll(IOUtils.LINE_SEPARATOR_WINDOWS, "\r").replaceAll("\u0003", "\r").replaceAll(IOUtils.LINE_SEPARATOR_UNIX, "\r").split("\r"));
    }

    private void gb(String str, com.bytedance.adsdk.pFY.ax.pFY pfy, Canvas canvas, float f) {
        int length = 0;
        while (length < str.length()) {
            String strGb = gb(str, length);
            length += strGb.length();
            gb(strGb, pfy, canvas);
            canvas.translate(this.LQ.measureText(strGb) + f, 0.0f);
        }
    }

    private List<gb> gb(String str, float f, com.bytedance.adsdk.pFY.ax.ax axVar, float f2, float f3, boolean z) {
        float fMeasureText;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z) {
                com.bytedance.adsdk.pFY.ax.gq gqVar = this.ZMn.pn().get(com.bytedance.adsdk.pFY.ax.gq.gb(cCharAt, axVar.gb(), axVar.ax()));
                if (gqVar != null) {
                    fMeasureText = ((float) gqVar.pFY()) * f2 * com.bytedance.adsdk.pFY.cHk.cHk.gb();
                }
            } else {
                fMeasureText = this.LQ.measureText(str.substring(i4, i4 + 1));
            }
            float f7 = fMeasureText + f3;
            if (cCharAt == ' ') {
                z2 = true;
                f6 = f7;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f5 = f7;
            } else {
                f5 += f7;
            }
            f4 += f7;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                gb gbVarPFY = pFY(i);
                if (i3 == i2) {
                    gbVarPFY.gb(str.substring(i2, i4).trim(), (f4 - f7) - ((r9.length() - r7.length()) * f6));
                    i2 = i4;
                    i3 = i2;
                    f4 = f7;
                    f5 = f4;
                } else {
                    gbVarPFY.gb(str.substring(i2, i3 - 1).trim(), ((f4 - f5) - ((r7.length() - r13.length()) * f6)) - f6);
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            pFY(i).gb(str.substring(i2), f4);
        }
        return this.pn.subList(0, i);
    }

    private void gb(com.bytedance.adsdk.pFY.ax.gq gqVar, float f, com.bytedance.adsdk.pFY.ax.pFY pfy, Canvas canvas) {
        List<com.bytedance.adsdk.pFY.gb.gb.gq> listGb = gb(gqVar);
        for (int i = 0; i < listGb.size(); i++) {
            Path pathGq = listGb.get(i).gq();
            pathGq.computeBounds(this.Ofk, false);
            this.id.reset();
            this.id.preTranslate(0.0f, (-pfy.Czi) * com.bytedance.adsdk.pFY.cHk.cHk.gb());
            this.id.preScale(f, f);
            pathGq.transform(this.id);
            if (pfy.Is) {
                gb(pathGq, this.LQ, canvas);
                gb(pathGq, this.Is, canvas);
            } else {
                gb(pathGq, this.Is, canvas);
                gb(pathGq, this.LQ, canvas);
            }
        }
    }

    private void gb(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void gb(String str, com.bytedance.adsdk.pFY.ax.pFY pfy, Canvas canvas) {
        if (pfy.Is) {
            gb(str, this.LQ, canvas);
            gb(str, this.Is, canvas);
        } else {
            gb(str, this.Is, canvas);
            gb(str, this.LQ, canvas);
        }
    }

    private void gb(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private List<com.bytedance.adsdk.pFY.gb.gb.gq> gb(com.bytedance.adsdk.pFY.ax.gq gqVar) {
        if (this.Rct.containsKey(gqVar)) {
            return this.Rct.get(gqVar);
        }
        List<YM> listGb = gqVar.gb();
        int size = listGb.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new com.bytedance.adsdk.pFY.gb.gb.gq(this.YM, this, listGb.get(i), this.ZMn));
        }
        this.Rct.put(gqVar, arrayList);
        return arrayList;
    }

    private String gb(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!ax(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.Db.indexOfKey(j) >= 0) {
            return this.Db.get(j);
        }
        this.Czi.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.Czi.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.Czi.toString();
        this.Db.put(j, string);
        return string;
    }
}
