package p201IL1iLI;

import L1li1.llL1ii;
import java.util.Iterator;
import java.util.concurrent.Executor;
import lI11lLL.IL1Iii;
import p256li1Ii1i.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iIlLiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final lL f33078I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Executor f33079IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL f33080ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IL1Iii f19235IL;

    public static /* synthetic */ Object IL1Iii(iIlLiL iillil) {
        Iterator<llL1ii> it = iillil.f33080ILil.mo16459lL().iterator();
        while (it.hasNext()) {
            iillil.f33078I1I.ILil(it.next(), 1);
        }
        return null;
    }

    public void I1I() {
        this.f33079IL1Iii.execute(new Runnable() { // from class: 丨IL1i丨LI.lI丨lii
            @Override // java.lang.Runnable
            public final void run() {
                iIlLiL iillil = this.f19236ill;
                iillil.f19235IL.Ilil(new IL1Iii.InterfaceC1092IL1Iii() { // from class: 丨IL1i丨LI.iIi1
                    @Override // lI11lLL.IL1Iii.InterfaceC1092IL1Iii
                    public final Object execute() {
                        return iIlLiL.IL1Iii(this.f33077IL1Iii);
                    }
                });
            }
        });
    }

    public iIlLiL(Executor executor, IL il2, lL lLVar, IL1Iii iL1Iii) {
        this.f33079IL1Iii = executor;
        this.f33080ILil = il2;
        this.f33078I1I = lLVar;
        this.f19235IL = iL1Iii;
    }
}
