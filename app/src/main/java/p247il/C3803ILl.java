package p247il;

import android.graphics.Path;
import iIi1.AbstractC3359il;
import iIlLiL.IL1Iii;
import java.util.List;
import p014ILl.C1166il;
import p075L11I.iIlLiL;

/* JADX INFO: renamed from: 丨il.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C3803ILl extends IL1Iii {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public List f33620ILL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final C1166il f19834L11I;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final Path f19835il;

    @Override // p247il.IL1Iii
    /* JADX INFO: renamed from: LlLI1, reason: merged with bridge method [inline-methods] */
    public Path mo16393L11I(IL1Iii iL1Iii, float f) {
        this.f19834L11I.I1I((C1166il) iL1Iii.f30010ILil, (C1166il) iL1Iii.f30007I1I, f);
        C1166il c1166ilMo2764IiL = this.f19834L11I;
        List list = this.f33620ILL;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                c1166ilMo2764IiL = ((iIlLiL) this.f33620ILL.get(size)).mo2764IiL(c1166ilMo2764IiL);
            }
        }
        AbstractC3359il.m10140IiL(c1166ilMo2764IiL, this.f19835il);
        return this.f19835il;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m16402llL1ii(List list) {
        this.f33620ILL = list;
    }

    public C3803ILl(List list) {
        super(list);
        this.f19834L11I = new C1166il();
        this.f19835il = new Path();
    }
}
