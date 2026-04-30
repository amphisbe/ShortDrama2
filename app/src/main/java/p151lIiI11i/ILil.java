package p151lIiI11i;

import ll.C1;
import ll.lL;
import p233L1.iILLL1;
import p2841.AbstractC3824IiL;
import p2841.L1l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public IL1Iii f31076I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public AbstractC3824IiL f31077IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public L1l f31078ILil;

    public void I1I(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2, iILLL1 iilll1) {
        if (abstractC3824IiL == null || abstractC3824IiL2 == null) {
            throw new IllegalArgumentException();
        }
        int iM13389iILLL1 = IL1Iii().m13389iILLL1(abstractC3824IiL2, 3);
        if (iM13389iILLL1 == -1) {
            throw new IllegalArgumentException("Node does not exist");
        }
        Ilil(abstractC3824IiL, iM13389iILLL1 + 1, true, iilll1);
    }

    public final C1 ILil() {
        return this.f31076I1I.m12898iILLL1();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m12902IL(AbstractC3824IiL abstractC3824IiL, iILLL1 iilll1) {
        if (abstractC3824IiL == null) {
            throw new IllegalArgumentException();
        }
        Ilil(abstractC3824IiL, -1, true, iilll1);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m12903iILLL1(AbstractC3824IiL abstractC3824IiL) {
        if (C1.f17302IiL && !this.f31078ILil.m17426lLi1LL().isAssignableFrom(abstractC3824IiL.getClass())) {
            throw new IllegalArgumentException(abstractC3824IiL.getClass().getName() + " is not a valid type for " + this.f31078ILil.ILil().getName() + " property '" + this.f31078ILil.IL1Iii() + "'. Must be " + this.f31078ILil.m17426lLi1LL().getName());
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m12904lLi1LL(AbstractC3824IiL abstractC3824IiL, iILLL1 iilll1) {
        if (abstractC3824IiL == null) {
            throw new IllegalArgumentException();
        }
        IL1Iii().m13388L11I(abstractC3824IiL);
    }

    public ILil(IL1Iii iL1Iii, AbstractC3824IiL abstractC3824IiL, L1l l1l) {
        this.f31076I1I = iL1Iii;
        this.f31077IL1Iii = abstractC3824IiL;
        this.f31078ILil = l1l;
    }

    public final lL IL1Iii() {
        return ILil().m13397iILLL1(this.f31077IL1Iii, this.f31078ILil, true);
    }

    public final void Ilil(AbstractC3824IiL abstractC3824IiL, int i, boolean z, iILLL1 iilll1) {
        m12903iILLL1(abstractC3824IiL);
        IL1Iii().m13387IiL(abstractC3824IiL, i);
        if (z) {
            ILil().m13403lL(abstractC3824IiL);
        }
    }
}
