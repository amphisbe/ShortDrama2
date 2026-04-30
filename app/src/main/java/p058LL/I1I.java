package p058LL;

import L1li1.AbstractC1233il;
import L1li1.lL;
import L1li1.llL1ii;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import lI11lLL.IL1Iii;
import p009IL11L.IL;
import p009IL11L.Ll1;
import p123iliiL.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class I1I implements lLi1LL {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Logger f1686lLi1LL = Logger.getLogger(lL.class.getName());

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL f22853I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final p201IL1iLI.lL f22854IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Executor f22855ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final IL1Iii f22856Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final p256li1Ii1i.IL f1687IL;

    public static /* synthetic */ Object ILil(I1I i1i, llL1ii lll1ii, AbstractC1233il abstractC1233il) {
        i1i.f1687IL.mo16454l1IIi1(lll1ii, abstractC1233il);
        i1i.f22854IL1Iii.ILil(lll1ii, 1);
        return null;
    }

    @Override // p058LL.lLi1LL
    public void IL1Iii(final llL1ii lll1ii, final AbstractC1233il abstractC1233il, final ILL ill) {
        this.f22855ILil.execute(new Runnable() { // from class: LL丨.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                I1I.I1I(this.f1690ill, lll1ii, ill, abstractC1233il);
            }
        });
    }

    public I1I(Executor executor, IL il2, p201IL1iLI.lL lLVar, p256li1Ii1i.IL il3, IL1Iii iL1Iii) {
        this.f22855ILil = executor;
        this.f22853I1I = il2;
        this.f22854IL1Iii = lLVar;
        this.f1687IL = il3;
        this.f22856Ilil = iL1Iii;
    }

    public static /* synthetic */ void I1I(final I1I i1i, final llL1ii lll1ii, ILL ill, AbstractC1233il abstractC1233il) {
        i1i.getClass();
        try {
            Ll1 ll1 = i1i.f22853I1I.get(lll1ii.ILil());
            if (ll1 == null) {
                String str = String.format("Transport backend '%s' is not registered", lll1ii.ILil());
                f1686lLi1LL.warning(str);
                ill.IL1Iii(new IllegalArgumentException(str));
            } else {
                final AbstractC1233il abstractC1233ilIL1Iii = ll1.IL1Iii(abstractC1233il);
                i1i.f22856Ilil.Ilil(new IL1Iii.InterfaceC1092IL1Iii() { // from class: LL丨.ILil
                    @Override // lI11lLL.IL1Iii.InterfaceC1092IL1Iii
                    public final Object execute() {
                        return I1I.ILil(this.f22858IL1Iii, lll1ii, abstractC1233ilIL1Iii);
                    }
                });
                ill.IL1Iii(null);
            }
        } catch (Exception e) {
            f1686lLi1LL.warning("Error scheduling event " + e.getMessage());
            ill.IL1Iii(e);
        }
    }
}
