package p247il;

import android.graphics.PointF;
import iIlLiL.I1I;
import java.util.Collections;
import p247il.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Lil extends IL1Iii {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final IL1Iii f33621ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public I1I f19836ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final IL1Iii f19837Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final PointF f19838L11I;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public I1I f19839lIiI;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final PointF f19840il;

    @Override // p247il.IL1Iii
    /* JADX INFO: renamed from: LlLI1, reason: merged with bridge method [inline-methods] */
    public PointF mo16391IiL() {
        return mo16393L11I(null, 0.0f);
    }

    public Lil(IL1Iii iL1Iii, IL1Iii iL1Iii2) {
        super(Collections.EMPTY_LIST);
        this.f19838L11I = new PointF();
        this.f19840il = new PointF();
        this.f33621ILL = iL1Iii;
        this.f19837Ll1 = iL1Iii2;
        mo16395lIiI(m16396lLi1LL());
    }

    public void iIi1(I1I i1i) {
        I1I i1i2 = this.f19836ILl;
        if (i1i2 != null) {
            i1i2.I1I(null);
        }
        this.f19836ILl = i1i;
        if (i1i != null) {
            i1i.I1I(this);
        }
    }

    @Override // p247il.IL1Iii
    /* JADX INFO: renamed from: lIi丨I */
    public void mo16395lIiI(float f) {
        this.f33621ILL.mo16395lIiI(f);
        this.f19837Ll1.mo16395lIiI(f);
        this.f19838L11I.set(((Float) this.f33621ILL.mo16391IiL()).floatValue(), ((Float) this.f19837Ll1.mo16391IiL()).floatValue());
        for (int i = 0; i < this.f33611IL1Iii.size(); i++) {
            ((IL1Iii.ILil) this.f33611IL1Iii.get(i)).mo2393IL();
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m16405lIlii(I1I i1i) {
        I1I i1i2 = this.f19839lIiI;
        if (i1i2 != null) {
            i1i2.I1I(null);
        }
        this.f19839lIiI = i1i;
        if (i1i != null) {
            i1i.I1I(this);
        }
    }

    @Override // p247il.IL1Iii
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public PointF mo16393L11I(iIlLiL.IL1Iii iL1Iii, float f) {
        float f2;
        Float f3;
        iIlLiL.IL1Iii iL1IiiILil;
        iIlLiL.IL1Iii iL1IiiILil2;
        Float f4 = null;
        if (this.f19839lIiI == null || (iL1IiiILil2 = this.f33621ILL.ILil()) == null) {
            f2 = f;
            f3 = null;
        } else {
            float fM16390IL = this.f33621ILL.m16390IL();
            Float f5 = iL1IiiILil2.f15265IiL;
            I1I i1i = this.f19839lIiI;
            float f6 = iL1IiiILil2.f15268iILLL1;
            f2 = f;
            f3 = (Float) i1i.ILil(f6, f5 == null ? f6 : f5.floatValue(), (Float) iL1IiiILil2.f30010ILil, (Float) iL1IiiILil2.f30007I1I, f, f, fM16390IL);
        }
        if (this.f19836ILl != null && (iL1IiiILil = this.f19837Ll1.ILil()) != null) {
            float fM16390IL2 = this.f19837Ll1.m16390IL();
            Float f7 = iL1IiiILil.f15265IiL;
            I1I i1i2 = this.f19836ILl;
            float f8 = iL1IiiILil.f15268iILLL1;
            f4 = (Float) i1i2.ILil(f8, f7 == null ? f8 : f7.floatValue(), (Float) iL1IiiILil.f30010ILil, (Float) iL1IiiILil.f30007I1I, f2, f2, fM16390IL2);
        }
        if (f3 == null) {
            this.f19840il.set(this.f19838L11I.x, 0.0f);
        } else {
            this.f19840il.set(f3.floatValue(), 0.0f);
        }
        if (f4 == null) {
            PointF pointF = this.f19840il;
            pointF.set(pointF.x, this.f19838L11I.y);
        } else {
            PointF pointF2 = this.f19840il;
            pointF2.set(pointF2.x, f4.floatValue());
        }
        return this.f19840il;
    }
}
