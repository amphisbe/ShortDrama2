package p075L11I;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;
import p247il.IL1Iii;

/* JADX INFO: renamed from: L丨1丨1丨I.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lL implements I1I, IL1Iii.ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final List f23433I1I = new ArrayList();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f23434IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final boolean f23435ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final IL1Iii f23436Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ShapeTrimPath.Type f2356IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final IL1Iii f2357iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final IL1Iii f2358lLi1LL;

    @Override // p075L11I.I1I
    public void Ilil(List list, List list2) {
    }

    @Override // 丨il.IL1Iii.ILil
    /* JADX INFO: renamed from: I丨L */
    public void mo2393IL() {
        for (int i = 0; i < this.f23433I1I.size(); i++) {
            ((IL1Iii.ILil) this.f23433I1I.get(i)).mo2393IL();
        }
    }

    public boolean ILL() {
        return this.f23435ILil;
    }

    public void ILil(IL1Iii.ILil iLil) {
        this.f23433I1I.add(iLil);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL1Iii m2773L11I() {
        return this.f23436Ilil;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public IL1Iii m2774iILLL1() {
        return this.f2357iILLL1;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IL1Iii m2775lLi1LL() {
        return this.f2358lLi1LL;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public ShapeTrimPath.Type m2776il() {
        return this.f2356IL;
    }

    public lL(com.airbnb.lottie.model.layer.IL1Iii iL1Iii, ShapeTrimPath shapeTrimPath) {
        this.f23434IL1Iii = shapeTrimPath.I1I();
        this.f23435ILil = shapeTrimPath.m3705iILLL1();
        this.f2356IL = shapeTrimPath.m3706lLi1LL();
        IL1Iii IL1Iii2 = shapeTrimPath.Ilil().IL1Iii();
        this.f23436Ilil = IL1Iii2;
        IL1Iii IL1Iii3 = shapeTrimPath.ILil().IL1Iii();
        this.f2358lLi1LL = IL1Iii3;
        IL1Iii IL1Iii4 = shapeTrimPath.m3704IL().IL1Iii();
        this.f2357iILLL1 = IL1Iii4;
        iL1Iii.m3713L11I(IL1Iii2);
        iL1Iii.m3713L11I(IL1Iii3);
        iL1Iii.m3713L11I(IL1Iii4);
        IL1Iii2.IL1Iii(this);
        IL1Iii3.IL1Iii(this);
        IL1Iii4.IL1Iii(this);
    }
}
