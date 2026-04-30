package p246ii111i;

import Ilii.I1I;
import Ilii.ILil;
import p017IiLi.IL1Iii;
import p228LillIL.ILil;

/* JADX INFO: renamed from: 丨ii丨111i.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IiL extends IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f33600I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f33601IL1Iii = new IL1Iii() { // from class: 丨ii丨111i.l丨Li1LL
        @Override // p017IiLi.IL1Iii
        public final void IL1Iii(ILil iLil) {
            this.f33604IL1Iii.I1I();
        }
    };

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public p017IiLi.ILil f33602ILil;

    public static /* synthetic */ void IL1Iii(IiL iiL, I1I i1i) {
        synchronized (iiL) {
            iiL.f33602ILil = (p017IiLi.ILil) i1i.get();
            iiL.I1I();
            iiL.f33602ILil.IL1Iii(iiL.f33601IL1Iii);
        }
    }

    public final synchronized void I1I() {
        this.f33600I1I++;
    }

    public IiL(Ilii.ILil iLil) {
        iLil.IL1Iii(new ILil.IL1Iii() { // from class: 丨ii丨111i.iI丨LLL1
            @Override // Ilii.ILil.IL1Iii
            public final void IL1Iii(I1I i1i) {
                IiL.IL1Iii(this.f33603IL1Iii, i1i);
            }
        });
    }
}
