package io.adjoe.sdk.internal;

import android.content.Context;
import io.adjoe.core.net.x;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.R$plurals;
import io.adjoe.sdk.R$string;
import io.adjoe.sdk.internal.AbstractC3405LLlI1;
import io.adjoe.sdk.internal.I1I;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedSet;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p034Il.C12181;
import p034Il.Li1IL1;
import p034Il.LlIl;
import p034Il.iI1L1Ll;
import p034Il.iIlL1;
import p034Il.iliiL;
import p139il1Li.l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class I1I {

    public class IL1Iii extends iliiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f30571IL1Iii;

        public IL1Iii(Context context, String str) {
            this.f30571IL1Iii = context;
        }

        @Override // p034Il.iliiL
        /* JADX INFO: renamed from: I丨L */
        public final void mo1182IL(final JSONObject jSONObject) {
            final Context context = this.f30571IL1Iii;
            l.I1I(new Function0() { // from class: I丨l.IL丨丨l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return I1I.IL1Iii.m10850iILLL1(context, jSONObject);
                }
            });
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static /* synthetic */ Unit m10850iILLL1(Context context, JSONObject jSONObject) throws Throwable {
            I1I.m10849il(context, jSONObject);
            return null;
        }

        @Override // p034Il.iliiL
        public final void IL1Iii(x xVar) {
            super.IL1Iii(xVar);
            throw null;
        }
    }

    public static /* synthetic */ Unit Ilil(Li1IL1 li1IL1, p2 p2Var, Context context, long j, String str) {
        String str2;
        if (li1IL1 != null && (str2 = li1IL1.f815ill) != null && str2.equals(p2Var.f15989IL)) {
            p2Var.m10934IL(li1IL1.f816);
            iI1L1Ll.I1I(context, p2Var);
            return null;
        }
        if (!I11L.ill1LI1l(context)) {
            p2Var.f30652IL1Iii = str;
            C12181.I1I(context, p2Var);
            return null;
        }
        long j2 = j / 60;
        int i = j2 > 0 ? (int) j2 : 1;
        p2Var.m10934IL((j <= 0 || i >= 60) ? context.getResources().getString(R$string.fg_notification_2_text_more_general, p2Var.f30652IL1Iii) : j > 0 ? context.getResources().getQuantityString(R$plurals.fg_notification_2_text_with_time, i, p2Var.f30652IL1Iii, Integer.valueOf(i)) : "");
        iI1L1Ll.I1I(context, p2Var);
        return null;
    }

    public static String I1I(Context context) {
        Map mapLL1IL = C3403lIII.f30629ILil.IL1Iii(context).LL1IL();
        StringBuilder sb = new StringBuilder();
        Iterator it = mapLL1IL.keySet().iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(" ");
        }
        return sb.toString();
    }

    public static boolean ILL(Context context, AbstractC3405LLlI1.IL1Iii iL1Iii) {
        llI lliIL1Iii = llI.f30634ILil.IL1Iii(context);
        ((Long) lliIL1Iii.m10913IL("bh", Long.class, 0L)).getClass();
        DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
        lliIL1Iii.m10916lLi1LL("bh", Long.valueOf(System.currentTimeMillis()));
        iIlL1.I1I(Playtime.TAG, "App Tracker Semaphore Status: " + iL1Iii);
        if (iL1Iii == null) {
            m10843IiL(context, null, "Could not acquire Usage Sem");
        }
        return (iL1Iii == null || iL1Iii.m10974IL()) ? false : true;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m10841ILl(Context context, SortedSet sortedSet) {
        if (((Boolean) llI.f30634ILil.IL1Iii(context).m10913IL("w", Boolean.class, Boolean.FALSE)).booleanValue()) {
            return;
        }
        String string = UUID.randomUUID().toString();
        DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            C3403lIII.f30629ILil.IL1Iii(context).m10890ILl();
            Iterator it = sortedSet.iterator();
            while (it.hasNext()) {
                LlIl llIl2 = (LlIl) it.next();
                llIl2.m1213iILLL1(string);
                llIl2.m1217il(jCurrentTimeMillis);
            }
            m10845L11I(context, sortedSet);
        } catch (Exception e) {
            iIlL1.m1231il(Playtime.TAG, "Could not get/store unsent usage entries in DB (Not Aborting)", e);
            m10843IiL(context, e, "Could not get/store unsent usage entries in DB (Not Aborting)");
        }
        if (sortedSet.isEmpty()) {
            return;
        }
        C3402ILl.f30577IL1Iii.m10856IL().m10918ILl(context, sortedSet, new IL1Iii(context, string));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ Unit m10842IL(Li1IL1 li1IL1, p2 p2Var, Context context) {
        String str;
        if (li1IL1 == null || (str = li1IL1.f815ill) == null || !str.equals(p2Var.f15989IL)) {
            return null;
        }
        iI1L1Ll.I1I(context, p2Var);
        return null;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m10843IiL(Context context, Throwable th, String str) {
        try {
            if ("yes".equals(llI.f30634ILil.IL1Iii(context).m10913IL("VerboseUsageLogging", String.class, null))) {
                Intrinsics.checkNotNullParameter("usage-collection", "category");
                new iIi1("usage-collection", null).ILil(str).m10884iILLL1(th).m10883IiL();
            }
        } catch (Exception e) {
            iIlL1.m1231il(Playtime.TAG, "sendReport: Failed to send usage error report", e);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean m10844Ll1(Context context, String str) {
        return C3403lIII.f30629ILil.IL1Iii(context).llliI(str) != null;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m10846iILLL1(final Context context, final p2 p2Var, final String str, final long j, final Li1IL1 li1IL1) {
        l.Ilil(new Function0() { // from class: I丨l.Ll丨1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return I1I.Ilil(li1IL1, p2Var, context, j, str);
            }
        });
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static LlIl m10847lIiI(Context context) {
        return ((Boolean) llI.f30634ILil.IL1Iii(context).m10913IL("p", Boolean.class, Boolean.FALSE)).booleanValue() ? new LlIl((String) null, 0L, 0L) : C3403lIII.f30629ILil.IL1Iii(context).m10898lIII();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m10848lLi1LL(final Context context, final p2 p2Var, final Li1IL1 li1IL1) {
        l.Ilil(new Function0() { // from class: I丨l.lIi丨I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return I1I.m10842IL(li1IL1, p2Var, context);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0165 A[Catch: all -> 0x0034, Exception -> 0x0037, TryCatch #1 {all -> 0x0034, blocks: (B:3:0x000b, B:5:0x002d, B:15:0x0047, B:16:0x005a, B:18:0x0060, B:20:0x0070, B:21:0x00a7, B:24:0x00e1, B:26:0x00f3, B:28:0x00fd, B:33:0x012e, B:45:0x017c, B:47:0x01bd, B:55:0x01d7, B:73:0x022f, B:76:0x0238, B:78:0x023d, B:79:0x0246, B:83:0x02a2, B:44:0x0177, B:40:0x016c, B:37:0x0165, B:81:0x0288), top: B:88:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x016c A[Catch: all -> 0x0034, Exception -> 0x0037, TryCatch #1 {all -> 0x0034, blocks: (B:3:0x000b, B:5:0x002d, B:15:0x0047, B:16:0x005a, B:18:0x0060, B:20:0x0070, B:21:0x00a7, B:24:0x00e1, B:26:0x00f3, B:28:0x00fd, B:33:0x012e, B:45:0x017c, B:47:0x01bd, B:55:0x01d7, B:73:0x022f, B:76:0x0238, B:78:0x023d, B:79:0x0246, B:83:0x02a2, B:44:0x0177, B:40:0x016c, B:37:0x0165, B:81:0x0288), top: B:88:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0177 A[Catch: all -> 0x0034, Exception -> 0x0037, TryCatch #1 {all -> 0x0034, blocks: (B:3:0x000b, B:5:0x002d, B:15:0x0047, B:16:0x005a, B:18:0x0060, B:20:0x0070, B:21:0x00a7, B:24:0x00e1, B:26:0x00f3, B:28:0x00fd, B:33:0x012e, B:45:0x017c, B:47:0x01bd, B:55:0x01d7, B:73:0x022f, B:76:0x0238, B:78:0x023d, B:79:0x0246, B:83:0x02a2, B:44:0x0177, B:40:0x016c, B:37:0x0165, B:81:0x0288), top: B:88:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01bd A[Catch: all -> 0x0034, Exception -> 0x0037, TRY_LEAVE, TryCatch #1 {all -> 0x0034, blocks: (B:3:0x000b, B:5:0x002d, B:15:0x0047, B:16:0x005a, B:18:0x0060, B:20:0x0070, B:21:0x00a7, B:24:0x00e1, B:26:0x00f3, B:28:0x00fd, B:33:0x012e, B:45:0x017c, B:47:0x01bd, B:55:0x01d7, B:73:0x022f, B:76:0x0238, B:78:0x023d, B:79:0x0246, B:83:0x02a2, B:44:0x0177, B:40:0x016c, B:37:0x0165, B:81:0x0288), top: B:88:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0209 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x023d A[Catch: all -> 0x0034, Exception -> 0x0037, TryCatch #1 {all -> 0x0034, blocks: (B:3:0x000b, B:5:0x002d, B:15:0x0047, B:16:0x005a, B:18:0x0060, B:20:0x0070, B:21:0x00a7, B:24:0x00e1, B:26:0x00f3, B:28:0x00fd, B:33:0x012e, B:45:0x017c, B:47:0x01bd, B:55:0x01d7, B:73:0x022f, B:76:0x0238, B:78:0x023d, B:79:0x0246, B:83:0x02a2, B:44:0x0177, B:40:0x016c, B:37:0x0165, B:81:0x0288), top: B:88:0x000b }] */
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m10849il(android.content.Context r33, org.json.JSONObject r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 731
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.I1I.m10849il(android.content.Context, org.json.JSONObject):void");
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m10845L11I(Context context, SortedSet sortedSet) {
        Iterator it = sortedSet.iterator();
        long jLongValue = ((Long) llI.f30634ILil.IL1Iii(context).m10913IL("bg", Long.class, 0L)).longValue();
        LlIl llIl2 = null;
        while (it.hasNext()) {
            LlIl llIl3 = (LlIl) it.next();
            String strM1212L11I = llIl3.m1212L11I();
            if (llIl3.m1215llL1ii() && m10844Ll1(context, strM1212L11I) && I11L.m10831iILLl(context, strM1212L11I) && llIl3.ILL() > jLongValue && llIl3.m1211Ll1() > jLongValue) {
                llIl3.m1209IL(true);
                boolean zIlil = llIl3.Ilil(llIl2);
                if (zIlil) {
                    it.remove();
                }
                if (!zIlil) {
                    llIl2 = llIl3;
                }
            } else {
                it.remove();
            }
        }
    }
}
