package p247il;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.L11I;
import iIi1.ILL;
import iIlLiL.IL1Iii;

/* JADX INFO: renamed from: 丨il.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class C3804il extends IL1Iii {

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final IL1Iii f19857lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public Path f19858llL1ii;

    public C3804il(L11I l11i, IL1Iii iL1Iii) {
        super(l11i, (PointF) iL1Iii.f30010ILil, (PointF) iL1Iii.f30007I1I, iL1Iii.f15264IL, iL1Iii.f30011Ilil, iL1Iii.f15270lLi1LL, iL1Iii.f15268iILLL1, iL1Iii.f15265IiL);
        this.f19857lIlii = iL1Iii;
        m16418L11I();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m16418L11I() {
        Object obj;
        Object obj2;
        Object obj3 = this.f30007I1I;
        boolean z = (obj3 == null || (obj2 = this.f30010ILil) == null || !((PointF) obj2).equals(((PointF) obj3).x, ((PointF) obj3).y)) ? false : true;
        Object obj4 = this.f30010ILil;
        if (obj4 == null || (obj = this.f30007I1I) == null || z) {
            return;
        }
        IL1Iii iL1Iii = this.f19857lIlii;
        this.f19858llL1ii = ILL.m10113IL((PointF) obj4, (PointF) obj, iL1Iii.f30012Lil, iL1Iii.f30013LlLI1);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Path m16419il() {
        return this.f19858llL1ii;
    }
}
