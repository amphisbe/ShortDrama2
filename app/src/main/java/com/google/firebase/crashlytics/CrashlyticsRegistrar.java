package com.google.firebase.crashlytics;

import I1LilL.LL1IL;
import I1LilL.iIi1;
import I1LilL.lLi1LL;
import L11LlL.L11I;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import com.google.firebase.sessions.api.SessionSubscriber;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import lLi.lIlii;
import p062Lii1ii.I1I;
import p062Lii1ii.ILil;
import p064LiI1.iILLL1;
import p104iLiliI.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final LL1IL f26812IL1Iii = LL1IL.IL1Iii(p062Lii1ii.IL1Iii.class, ExecutorService.class);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final LL1IL f26813ILil = LL1IL.IL1Iii(ILil.class, ExecutorService.class);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final LL1IL f26811I1I = LL1IL.IL1Iii(I1I.class, ExecutorService.class);

    public final L11I ILil(lLi1LL lli1ll) {
        CrashlyticsWorkers.setEnforcement(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        L11I l11iI1I = L11I.I1I((com.google.firebase.lLi1LL) lli1ll.IL1Iii(com.google.firebase.lLi1LL.class), (IiL) lli1ll.IL1Iii(IiL.class), lli1ll.mo153L11I(lILi1lLl.IL1Iii.class), lli1ll.mo153L11I(lIlii.class), lli1ll.mo153L11I(iILLL1.class), (ExecutorService) lli1ll.I1I(this.f26812IL1Iii), (ExecutorService) lli1ll.I1I(this.f26813ILil), (ExecutorService) lli1ll.I1I(this.f26811I1I));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 16) {
            lILi1lLl.iILLL1.m12885lLi1LL().ILil("Initializing Crashlytics blocked main for " + jCurrentTimeMillis2 + " ms");
        }
        return l11iI1I;
    }

    static {
        FirebaseSessionsDependencies.addDependency(SessionSubscriber.Name.CRASHLYTICS);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(I1LilL.I1I.Ilil(L11I.class).m143IiL("fire-cls").ILil(iIi1.m169Ll1(com.google.firebase.lLi1LL.class)).ILil(iIi1.m169Ll1(IiL.class)).ILil(iIi1.ILL(this.f26812IL1Iii)).ILil(iIi1.ILL(this.f26813ILil)).ILil(iIi1.ILL(this.f26811I1I)).ILil(iIi1.IL1Iii(lILi1lLl.IL1Iii.class)).ILil(iIi1.IL1Iii(lIlii.class)).ILil(iIi1.IL1Iii(iILLL1.class)).m146lLi1LL(new I1LilL.L11I() { // from class: L11LlL.iI丨LLL1
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return this.f22022IL1Iii.ILil(lli1ll);
            }
        }).Ilil().m142IL(), p163li.L11I.ILil("fire-cls", "19.3.0"));
    }
}
