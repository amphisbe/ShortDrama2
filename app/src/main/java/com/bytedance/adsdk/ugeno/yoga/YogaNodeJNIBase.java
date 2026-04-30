package com.bytedance.adsdk.ugeno.yoga;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@com.bytedance.adsdk.ugeno.yoga.gb.gb
public abstract class YogaNodeJNIBase extends LQ implements Cloneable {
    private boolean Czi;

    @com.bytedance.adsdk.ugeno.yoga.gb.gb
    private float[] arr;
    private List<YogaNodeJNIBase> ax;
    private Object cHk;
    protected long gb;
    private Czi gq;
    private pFY jK;

    @com.bytedance.adsdk.ugeno.yoga.gb.gb
    private int mLayoutDirection;
    private YogaNodeJNIBase pFY;

    private YogaNodeJNIBase(long j) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.Czi = true;
        if (j == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.gb = j;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void Czi(float f) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.gb, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    /* JADX INFO: renamed from: Is, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase pFY() {
        return this.pFY;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void LQ(float f) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.gb, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void Ofk(float f) {
        YogaNative.jni_YGNodeStyleSetMinWidthJNI(this.gb, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void Rct(float f) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.gb, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    /* JADX INFO: renamed from: ax, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase gb(int i) {
        List<YogaNodeJNIBase> list = this.ax;
        if (list != null) {
            return list.get(i);
        }
        throw new IllegalStateException("YogaNode does not have children");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void cHk(float f) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.gb, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    /* JADX INFO: renamed from: gq, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase pFY(int i) {
        List<YogaNodeJNIBase> list = this.ax;
        if (list == null) {
            throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
        }
        YogaNodeJNIBase yogaNodeJNIBaseRemove = list.remove(i);
        yogaNodeJNIBaseRemove.pFY = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.gb, yogaNodeJNIBaseRemove.gb);
        return yogaNodeJNIBaseRemove;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void id(float f) {
        YogaNative.jni_YGNodeStyleSetMinHeightJNI(this.gb, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void jK(float f) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.gb, f);
    }

    @com.bytedance.adsdk.ugeno.yoga.gb.gb
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i) {
        List<YogaNodeJNIBase> list = this.ax;
        if (list == null) {
            throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
        }
        list.remove(i);
        this.ax.add(i, yogaNodeJNIBase);
        yogaNodeJNIBase.pFY = this;
        return yogaNodeJNIBase.gb;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public float Czi() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void Is(float f) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.gb, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public Object LQ() {
        return this.cHk;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public float Ofk() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    public boolean Rct() {
        return this.gq != null;
    }

    @com.bytedance.adsdk.ugeno.yoga.gb.gb
    public final float baseline(float f, float f2) {
        return this.jK.gb(this, f, f2);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public float cHk() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public int gb() {
        List<YogaNodeJNIBase> list = this.ax;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public float id() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void jK() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.gb);
    }

    private void pFY(LQ lq) {
        LQ();
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void gb(LQ lq, int i) {
        if (lq instanceof YogaNodeJNIBase) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) lq;
            if (yogaNodeJNIBase.pFY == null) {
                if (this.ax == null) {
                    this.ax = new ArrayList(4);
                }
                this.ax.add(i, yogaNodeJNIBase);
                yogaNodeJNIBase.pFY = this;
                YogaNative.jni_YGNodeInsertChildJNI(this.gb, yogaNodeJNIBase.gb, i);
                return;
            }
            throw new IllegalStateException("Child already has a parent, it must be removed first.");
        }
    }

    @com.bytedance.adsdk.ugeno.yoga.gb.gb
    public final long measure(float f, int i, float f2, int i2) {
        if (Rct()) {
            return this.gq.gb(this, f, Ofk.gb(i), f2, Ofk.gb(i2));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void ax(gb gbVar) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.gb, gbVar.gb());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void pFY(gb gbVar) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.gb, gbVar.gb());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void ax(float f) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.gb, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void pFY(float f) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.gb, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void ax() {
        YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(this.gb);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void gq(float f) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.gb, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void pFY(gq gqVar, float f) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.gb, gqVar.gb(), f);
    }

    public YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void ax(gq gqVar, float f) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.gb, gqVar.gb(), f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void gq() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.gb);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public int gb(LQ lq) {
        List<YogaNodeJNIBase> list = this.ax;
        if (list == null) {
            return -1;
        }
        return list.indexOf(lq);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void gb(float f, float f2) {
        pFY((LQ) null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (int i = 0; i < arrayList.size(); i++) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) arrayList.get(i);
            List<YogaNodeJNIBase> list = yogaNodeJNIBase.ax;
            if (list != null) {
                for (YogaNodeJNIBase yogaNodeJNIBase2 : list) {
                    yogaNodeJNIBase2.pFY(yogaNodeJNIBase);
                    arrayList.add(yogaNodeJNIBase2);
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i2 = 0; i2 < yogaNodeJNIBaseArr.length; i2++) {
            jArr[i2] = yogaNodeJNIBaseArr[i2].gb;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.gb, f, f2, jArr, yogaNodeJNIBaseArr);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void gb(ax axVar) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.gb, axVar.gb());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void gb(jK jKVar) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.gb, jKVar.gb());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void gb(cHk chk) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.gb, chk.gb());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void gb(gb gbVar) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.gb, gbVar.gb());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void gb(Db db) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.gb, db.gb());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void gb(pn pnVar) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.gb, pnVar.gb());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void gb(float f) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.gb, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void gb(gq gqVar, float f) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.gb, gqVar.gb(), f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void gb(Czi czi) {
        this.gq = czi;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(this.gb, czi != null);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void gb(boolean z) {
        YogaNative.jni_YGNodeSetAlwaysFormsContainingBlockJNI(this.gb, z);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.LQ
    public void gb(Object obj) {
        this.cHk = obj;
    }
}
