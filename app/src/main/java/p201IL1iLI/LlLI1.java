package p201IL1iLI;

import L1li1.AbstractC1233il;
import L1li1.L11I;
import L1li1.llL1ii;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import lI11lLL.IL1Iii;
import p009IL11L.Ll1;
import p009IL11L.lLi1LL;
import p133iLI.IL1Iii;
import p256li1Ii1i.I1I;
import p256li1Ii1i.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LlLI1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL f33069I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f33070IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final p009IL11L.IL f33071ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Executor f33072Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final lL f19230IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final IL1Iii f19231IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final I1I f19232L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final IL1Iii f19233iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final lI11lLL.IL1Iii f19234lLi1LL;

    public static /* synthetic */ Object I1I(LlLI1 llLI1) {
        llLI1.f19232L11I.ILil();
        return null;
    }

    public static /* synthetic */ Object ILil(LlLI1 llLI1, Iterable iterable, llL1ii lll1ii, long j) {
        llLI1.f33069I1I.mo16457iILLl(iterable);
        llLI1.f33069I1I.mo16453iI1iI(lll1ii, llLI1.f19233iILLL1.IL1Iii() + j);
        return null;
    }

    public static /* synthetic */ Object Ilil(LlLI1 llLI1, Iterable iterable) {
        llLI1.f33069I1I.mo16456llL1ii(iterable);
        return null;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ Object m15618iILLL1(LlLI1 llLI1, llL1ii lll1ii, long j) {
        llLI1.f33069I1I.mo16453iI1iI(lll1ii, llLI1.f19233iILLL1.IL1Iii() + j);
        return null;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ Object m15619lLi1LL(LlLI1 llLI1, llL1ii lll1ii, int i) {
        llLI1.f19230IL.ILil(lll1ii, i + 1);
        return null;
    }

    public boolean ILL() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f33070IL1Iii.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public BackendResponse m15620Ll1(final llL1ii lll1ii, int i) {
        BackendResponse backendResponseILil;
        Ll1 ll1 = this.f33071ILil.get(lll1ii.ILil());
        BackendResponse backendResponseIlil = BackendResponse.Ilil(0L);
        final long j = 0;
        while (((Boolean) this.f19234lLi1LL.Ilil(new IL1Iii.InterfaceC1092IL1Iii() { // from class: 丨IL1i丨LI.L丨1丨1丨I
            @Override // lI11lLL.IL1Iii.InterfaceC1092IL1Iii
            public final Object execute() {
                return Boolean.valueOf(this.f33075IL1Iii.f33069I1I.mo16452L11I(lll1ii));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f19234lLi1LL.Ilil(new IL1Iii.InterfaceC1092IL1Iii() { // from class: 丨IL1i丨LI.丨il
                @Override // lI11lLL.IL1Iii.InterfaceC1092IL1Iii
                public final Object execute() {
                    return this.f33088IL1Iii.f33069I1I.mo16455lIiI(lll1ii);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return backendResponseIlil;
            }
            if (ll1 == null) {
                p260llI11I.IL1Iii.ILil("Uploader", "Unknown backend for %s, deleting event batch for it...", lll1ii);
                backendResponseILil = BackendResponse.IL1Iii();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((p256li1Ii1i.Ll1) it.next()).ILil());
                }
                if (lll1ii.Ilil()) {
                    arrayList.add(m15622il(ll1));
                }
                backendResponseILil = ll1.ILil(lLi1LL.IL1Iii().ILil(arrayList).I1I(lll1ii.I1I()).IL1Iii());
            }
            backendResponseIlil = backendResponseILil;
            if (backendResponseIlil.I1I() == BackendResponse.Status.TRANSIENT_ERROR) {
                final llL1ii lll1ii2 = lll1ii;
                this.f19234lLi1LL.Ilil(new IL1Iii.InterfaceC1092IL1Iii() { // from class: 丨IL1i丨LI.ILL
                    @Override // lI11lLL.IL1Iii.InterfaceC1092IL1Iii
                    public final Object execute() {
                        return LlLI1.ILil(this.f33056IL1Iii, iterable, lll1ii2, j);
                    }
                });
                this.f19230IL.IL1Iii(lll1ii2, i + 1, true);
                return backendResponseIlil;
            }
            llL1ii lll1ii3 = lll1ii;
            this.f19234lLi1LL.Ilil(new IL1Iii.InterfaceC1092IL1Iii() { // from class: 丨IL1i丨LI.Ll丨1
                @Override // lI11lLL.IL1Iii.InterfaceC1092IL1Iii
                public final Object execute() {
                    return LlLI1.Ilil(this.f33073IL1Iii, iterable);
                }
            });
            if (backendResponseIlil.I1I() == BackendResponse.Status.OK) {
                long jMax = Math.max(j, backendResponseIlil.ILil());
                if (lll1ii3.Ilil()) {
                    this.f19234lLi1LL.Ilil(new IL1Iii.InterfaceC1092IL1Iii() { // from class: 丨IL1i丨LI.lIi丨I
                        @Override // lI11lLL.IL1Iii.InterfaceC1092IL1Iii
                        public final Object execute() {
                            return LlLI1.I1I(this.f33082IL1Iii);
                        }
                    });
                }
                j = jMax;
            } else if (backendResponseIlil.I1I() == BackendResponse.Status.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strMo1650ILl = ((p256li1Ii1i.Ll1) it2.next()).ILil().mo1650ILl();
                    if (map.containsKey(strMo1650ILl)) {
                        map.put(strMo1650ILl, Integer.valueOf(((Integer) map.get(strMo1650ILl)).intValue() + 1));
                    } else {
                        map.put(strMo1650ILl, 1);
                    }
                }
                this.f19234lLi1LL.Ilil(new IL1Iii.InterfaceC1092IL1Iii() { // from class: 丨IL1i丨LI.IL丨丨l
                    @Override // lI11lLL.IL1Iii.InterfaceC1092IL1Iii
                    public final Object execute() {
                        return LlLI1.m15616IiL(this.f33061IL1Iii, map);
                    }
                });
            }
            lll1ii = lll1ii3;
        }
        final llL1ii lll1ii4 = lll1ii;
        this.f19234lLi1LL.Ilil(new IL1Iii.InterfaceC1092IL1Iii() { // from class: 丨IL1i丨LI.Lil
            @Override // lI11lLL.IL1Iii.InterfaceC1092IL1Iii
            public final Object execute() {
                return LlLI1.m15618iILLL1(this.f33067IL1Iii, lll1ii4, j);
            }
        });
        return backendResponseIlil;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m15621lIiI(final llL1ii lll1ii, final int i, final Runnable runnable) {
        this.f33072Ilil.execute(new Runnable() { // from class: 丨IL1i丨LI.I丨L
            @Override // java.lang.Runnable
            public final void run() {
                LlLI1.m15617L11I(this.f19228ill, lll1ii, i, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public AbstractC1233il m15622il(Ll1 ll1) {
        lI11lLL.IL1Iii iL1Iii = this.f19234lLi1LL;
        final I1I i1i = this.f19232L11I;
        Objects.requireNonNull(i1i);
        return ll1.IL1Iii(AbstractC1233il.IL1Iii().mo1661L11I(this.f19233iILLL1.IL1Iii()).Lil(this.f19231IiL.IL1Iii()).mo1657ILl("GDT_CLIENT_METRICS").mo1659IiL(new L11I(p123iliiL.I1I.ILil("proto"), ((Li1l.IL1Iii) iL1Iii.Ilil(new IL1Iii.InterfaceC1092IL1Iii() { // from class: 丨IL1i丨LI.l丨Li1LL
            @Override // lI11lLL.IL1Iii.InterfaceC1092IL1Iii
            public final Object execute() {
                return i1i.I1I();
            }
        })).m2299lLi1LL())).mo1658IL());
    }

    public LlLI1(Context context, p009IL11L.IL il2, IL il3, lL lLVar, Executor executor, lI11lLL.IL1Iii iL1Iii, p133iLI.IL1Iii iL1Iii2, p133iLI.IL1Iii iL1Iii3, I1I i1i) {
        this.f33070IL1Iii = context;
        this.f33071ILil = il2;
        this.f33069I1I = il3;
        this.f19230IL = lLVar;
        this.f33072Ilil = executor;
        this.f19234lLi1LL = iL1Iii;
        this.f19233iILLL1 = iL1Iii2;
        this.f19231IiL = iL1Iii3;
        this.f19232L11I = i1i;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static /* synthetic */ Object m15616IiL(LlLI1 llLI1, Map map) {
        llLI1.getClass();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            llLI1.f19232L11I.mo16446IL(((Integer) r0.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
        }
        return null;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static /* synthetic */ void m15617L11I(final LlLI1 llLI1, final llL1ii lll1ii, final int i, Runnable runnable) {
        llLI1.getClass();
        try {
            try {
                lI11lLL.IL1Iii iL1Iii = llLI1.f19234lLi1LL;
                final IL il2 = llLI1.f33069I1I;
                Objects.requireNonNull(il2);
                iL1Iii.Ilil(new IL1Iii.InterfaceC1092IL1Iii() { // from class: 丨IL1i丨LI.iI丨LLL1
                    @Override // lI11lLL.IL1Iii.InterfaceC1092IL1Iii
                    public final Object execute() {
                        return Integer.valueOf(il2.IL1Iii());
                    }
                });
                if (!llLI1.ILL()) {
                    llLI1.f19234lLi1LL.Ilil(new IL1Iii.InterfaceC1092IL1Iii() { // from class: 丨IL1i丨LI.I丨iL
                        @Override // lI11lLL.IL1Iii.InterfaceC1092IL1Iii
                        public final Object execute() {
                            return LlLI1.m15619lLi1LL(this.f33064IL1Iii, lll1ii, i);
                        }
                    });
                } else {
                    llLI1.m15620Ll1(lll1ii, i);
                }
                runnable.run();
            } catch (SynchronizationException unused) {
                llLI1.f19230IL.ILil(lll1ii, i + 1);
                runnable.run();
            }
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }
}
