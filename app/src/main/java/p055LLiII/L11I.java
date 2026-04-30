package p055LLiII;

import LlIII.llI;
import p135ii1LI1.C3407ILl;
import p135ii1LI1.lIlii;
import p165lil.InterfaceC1101;
import p165lil.LlIl;
import p172ll1lLI.LlLI1;
import p274Il1.I1I;
import p274Il1.ILil;
import p274Il1.iILLL1;
import p274Il1.lLi1LL;

/* JADX INFO: renamed from: LLi丨II.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class L11I extends lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ThreadLocal f22737IL1Iii = new ThreadLocal();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public lIlii f22738ILil;

    public p167liiLIL.lLi1LL[] I1I(iILLL1 iilll1, ILil iLil) {
        iILLL1 iilll12 = (iILLL1) this.f22737IL1Iii.get();
        if (iilll12 == null) {
            iilll12 = new iILLL1(iLil, iilll1);
            this.f22737IL1Iii.set(iilll12);
        }
        return iilll12.ILil();
    }

    @Override // p274Il1.lLi1LL
    public InterfaceC1101[] ILil(iILLL1 iilll1, ILil iLil) {
        iILLL1 iilll12 = (iILLL1) this.f22737IL1Iii.get();
        if (iilll12 == null) {
            iilll12 = new iILLL1(iLil, iilll1);
            this.f22737IL1Iii.set(iilll12);
        }
        p167liiLIL.lLi1LL[] lli1llArrILil = iilll12.ILil();
        InterfaceC1101[] interfaceC1101Arr = new InterfaceC1101[lli1llArrILil.length];
        for (int i = 0; i < lli1llArrILil.length; i++) {
            interfaceC1101Arr[i] = new LlIl(lli1llArrILil[i].mo13259IiL().getPath());
        }
        return interfaceC1101Arr;
    }

    @Override // p274Il1.lLi1LL
    public void IL1Iii(I1I i1i, InterfaceC1101 interfaceC1101) {
        i1i.m17118iILLL1();
        String strM17119lLi1LL = i1i.m17119lLi1LL();
        if (LlLI1.m13642LlLLL(strM17119lLi1LL)) {
            lIlii lilii = new lIlii(i1i);
            this.f22738ILil = lilii;
            lilii.m110341();
        } else if (llI.m2516lIlii(strM17119lLi1LL)) {
            new p135ii1LI1.iILLL1(i1i).m11020LlIl();
        } else if (strM17119lLi1LL.endsWith("Automatic-Module-Name")) {
            new C3407ILl(i1i).m109951();
        }
    }
}
