package p247il;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import iIlLiL.I1I;
import iIlLiL.IL1Iii;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ILL extends IiL {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final PathMeasure f33619ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public C3804il f19831Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final PointF f19832L11I;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final float[] f19833il;

    @Override // p247il.IL1Iii
    /* JADX INFO: renamed from: LlLI1, reason: merged with bridge method [inline-methods] */
    public PointF mo16393L11I(IL1Iii iL1Iii, float f) {
        float f2;
        C3804il c3804il = (C3804il) iL1Iii;
        Path pathM16419il = c3804il.m16419il();
        if (pathM16419il == null) {
            return (PointF) iL1Iii.f30010ILil;
        }
        I1I i1i = this.f33613Ilil;
        if (i1i != null) {
            f2 = f;
            PointF pointF = (PointF) i1i.ILil(c3804il.f15268iILLL1, c3804il.f15265IiL.floatValue(), (PointF) c3804il.f30010ILil, (PointF) c3804il.f30007I1I, Ilil(), f2, m16396lLi1LL());
            if (pointF != null) {
                return pointF;
            }
        } else {
            f2 = f;
        }
        if (this.f19831Ll1 != c3804il) {
            this.f33619ILL.setPath(pathM16419il, false);
            this.f19831Ll1 = c3804il;
        }
        PathMeasure pathMeasure = this.f33619ILL;
        pathMeasure.getPosTan(pathMeasure.getLength() * f2, this.f19833il, null);
        PointF pointF2 = this.f19832L11I;
        float[] fArr = this.f19833il;
        pointF2.set(fArr[0], fArr[1]);
        return this.f19832L11I;
    }

    public ILL(List list) {
        super(list);
        this.f19832L11I = new PointF();
        this.f19833il = new float[2];
        this.f33619ILL = new PathMeasure();
    }
}
