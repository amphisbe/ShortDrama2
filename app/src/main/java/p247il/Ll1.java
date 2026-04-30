package p247il;

import android.graphics.PointF;
import iIlLiL.I1I;
import iIlLiL.IL1Iii;
import java.util.List;

/* JADX INFO: renamed from: 丨il.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Ll1 extends IiL {

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final PointF f19844L11I;

    @Override // p247il.IL1Iii
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public PointF mo16397il(IL1Iii iL1Iii, float f, float f2, float f3) {
        Object obj;
        PointF pointF;
        Object obj2 = iL1Iii.f30010ILil;
        if (obj2 == null || (obj = iL1Iii.f30007I1I) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF2 = (PointF) obj2;
        PointF pointF3 = (PointF) obj;
        I1I i1i = this.f33613Ilil;
        if (i1i != null && (pointF = (PointF) i1i.ILil(iL1Iii.f15268iILLL1, iL1Iii.f15265IiL.floatValue(), pointF2, pointF3, f, Ilil(), m16396lLi1LL())) != null) {
            return pointF;
        }
        PointF pointF4 = this.f19844L11I;
        float f4 = pointF2.x;
        float f5 = f4 + (f2 * (pointF3.x - f4));
        float f6 = pointF2.y;
        pointF4.set(f5, f6 + (f3 * (pointF3.y - f6)));
        return this.f19844L11I;
    }

    public Ll1(List list) {
        super(list);
        this.f19844L11I = new PointF();
    }

    @Override // p247il.IL1Iii
    /* JADX INFO: renamed from: LlLI1, reason: merged with bridge method [inline-methods] */
    public PointF mo16393L11I(IL1Iii iL1Iii, float f) {
        return mo16397il(iL1Iii, f, f, f);
    }
}
