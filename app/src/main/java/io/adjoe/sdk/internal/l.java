package io.adjoe.sdk.internal;

import android.content.Context;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.internal.AbstractC3405LLlI1;
import io.adjoe.sdk.internal.llI;
import java.util.SortedSet;
import kotlin.jvm.internal.Intrinsics;
import p034Il.LlIl;
import p034Il.iILLl;
import p034Il.iIlL1;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class l extends I1I {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054 A[Catch: NullPointerException -> 0x018b, TRY_ENTER, TryCatch #2 {NullPointerException -> 0x018b, blocks: (B:3:0x000d, B:7:0x001a, B:16:0x0071, B:18:0x008f, B:20:0x0095, B:15:0x0054), top: B:89:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014d A[Catch: NullPointerException -> 0x017b, TryCatch #1 {NullPointerException -> 0x017b, blocks: (B:28:0x00d9, B:44:0x014d, B:46:0x0161, B:48:0x016b, B:50:0x0171, B:59:0x0185, B:39:0x0140, B:36:0x0138), top: B:87:0x00d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0185 A[Catch: NullPointerException -> 0x017b, TRY_LEAVE, TryCatch #1 {NullPointerException -> 0x017b, blocks: (B:28:0x00d9, B:44:0x014d, B:46:0x0161, B:48:0x016b, B:50:0x0171, B:59:0x0185, B:39:0x0140, B:36:0x0138), top: B:87:0x00d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.SortedSet Lil(android.content.Context r20, p034Il.LlIl r21, p034Il.LlIl r22) {
        /*
            Method dump skipped, instruction units count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.l.Lil(android.content.Context, I丨l.LlIl丨, I丨l.LlIl丨):java.util.SortedSet");
    }

    public final void LlLI1(Context context) {
        llI lliIL1Iii;
        if (context == null) {
            iIlL1.m1227Ll1(Playtime.TAG, "Null context passed to collectUsage");
            return;
        }
        if (!I11L.m10830i11LL(context)) {
            iIlL1.m1227Ll1(Playtime.TAG, "Not collecting usage, Permission not accepted");
            return;
        }
        iIlL1.m1227Ll1(Playtime.TAG, "collect method called");
        llI.IL1Iii iL1Iii = llI.f30634ILil;
        AbstractC3405LLlI1.IL1Iii IL1Iii2 = AbstractC3405LLlI1.f30670IL1Iii.IL1Iii(iL1Iii.IL1Iii(context));
        try {
            try {
            } catch (Exception e) {
                Intrinsics.checkNotNullParameter("usage-collection", "category");
                new iIi1("usage-collection", null).ILil("Unhandled Exception in Individual App Tracker").m10884iILLL1(e).m10883IiL();
                iIlL1.m1231il(Playtime.TAG, "Unhandled Exception in Usage Collection", e);
                if (IL1Iii2 == null) {
                    return;
                } else {
                    lliIL1Iii = llI.f30634ILil.IL1Iii(context);
                }
            }
            if (I1I.ILL(context, IL1Iii2)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strIL1Iii = iILLl.IL1Iii(context);
                if (strIL1Iii != null) {
                    LlIl llIl2 = new LlIl(strIL1Iii, jCurrentTimeMillis, jCurrentTimeMillis);
                    LlIl llIlM10847lIiI = I1I.m10847lIiI(context);
                    llIl2.m1209IL(I1I.m10844Ll1(context, strIL1Iii));
                    if (llIl2.Lil()) {
                        iIlL1.I1I(Playtime.TAG, "Active partner app " + strIL1Iii);
                    }
                    SortedSet sortedSetLil = Lil(context, llIlM10847lIiI, llIl2);
                    if (sortedSetLil != null) {
                        iIlL1.I1I(Playtime.TAG, "IndividualAppTracker: Sending usage for " + strIL1Iii);
                        I1I.m10841ILl(context, sortedSetLil);
                    }
                    iL1Iii.IL1Iii(context).m10916lLi1LL("p", Boolean.valueOf(!I11L.m10821lIIiIlL(context)));
                    if (IL1Iii2 != null) {
                        lliIL1Iii = iL1Iii.IL1Iii(context);
                        IL1Iii2.ILil(lliIL1Iii);
                        return;
                    }
                    return;
                }
                iIlL1.m1227Ll1(Playtime.TAG, "collectUsageIndividual: no current active package; screen might be off.");
                if (IL1Iii2 == null) {
                    return;
                }
            } else if (IL1Iii2 == null) {
                return;
            }
            IL1Iii2.ILil(iL1Iii.IL1Iii(context));
        } catch (Throwable th) {
            if (IL1Iii2 != null) {
                IL1Iii2.ILil(llI.f30634ILil.IL1Iii(context));
            }
            throw th;
        }
    }
}
