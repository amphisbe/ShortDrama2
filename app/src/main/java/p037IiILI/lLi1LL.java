package p037IiILI;

import LI1.InterfaceC1247il;
import LI1.Ll1;
import android.content.Context;
import java.util.List;
import java.util.concurrent.Executor;
import p092iIL.I11li1;
import p092iIL.IL1Iii;
import p092iIL.iILLL1;

/* JADX INFO: renamed from: I丨丨iILI.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class lLi1LL implements Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IiL f22007I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f22008IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final iILLL1 f22009ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final I11li1 f22010Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Executor f935IL;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m1271IL(lLi1LL lli1ll, InterfaceC1247il interfaceC1247il) {
        try {
            if (IL1Iii.m10092IL(AbstractC1223LLlI1.IL1Iii(lli1ll.f22008IL1Iii))) {
                interfaceC1247il.zza();
            } else {
                interfaceC1247il.zzb(-12);
            }
        } catch (Exception unused) {
            interfaceC1247il.zzb(-12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Integer Ilil(java.util.List r12) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p037IiILI.lLi1LL.Ilil(java.util.List):java.lang.Integer");
    }

    public lLi1LL(Context context, Executor executor, IiL iiL, iILLL1 iilll1, I11li1 i11li1) {
        this.f22008IL1Iii = context;
        this.f22009ILil = iilll1;
        this.f22007I1I = iiL;
        this.f935IL = executor;
        this.f22010Ilil = i11li1;
    }

    public static /* bridge */ /* synthetic */ void I1I(lLi1LL lli1ll, List list, InterfaceC1247il interfaceC1247il) {
        Integer numIlil = lli1ll.Ilil(list);
        if (numIlil == null) {
            return;
        }
        if (numIlil.intValue() == 0) {
            interfaceC1247il.zzc();
        } else {
            interfaceC1247il.zzb(numIlil.intValue());
        }
    }

    @Override // LI1.Ll1
    public final void IL1Iii(List list, InterfaceC1247il interfaceC1247il) {
        if (IL1Iii.Ilil()) {
            this.f935IL.execute(new IL(this, list, interfaceC1247il));
            return;
        }
        throw new IllegalStateException("Ingestion should only be called in SplitCompat mode.");
    }
}
