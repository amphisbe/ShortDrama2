package io.adjoe.sdk.internal;

import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import io.adjoe.sdk.internal.AbstractC3405LLlI1;
import io.adjoe.sdk.internal.llI;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p034Il.LlIl;
import p034Il.iILLl;
import p034Il.iIlL1;
import p139il1Li.L111;
import p139il1Li.lliiI1;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class Ll1 extends I1I {

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.Ll丨1$ILil */
    public static final class ILil implements Comparable {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final String f15917IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final int f15918L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final String f15919LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final long f15920ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final String f15921;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && ILil.class == obj.getClass()) {
                ILil iLil = (ILil) obj;
                if (this.f15920ill == iLil.f15920ill && this.f15921.equals(iLil.f15921) && this.f15918L11 == iLil.f15918L11) {
                    return true;
                }
            }
            return false;
        }

        public ILil(String str, long j, int i, String str2, String str3) {
            this.f15921 = str;
            this.f15920ill = j;
            this.f15918L11 = i;
            this.f15919LlIl = str2;
            this.f15917IIiI = str3;
        }

        public final boolean ILil(LlIl llIl2) {
            return I11L.LL1IL(this.f15921, llIl2.m1212L11I()) && I11L.LL1IL(this.f15917IIiI, llIl2.IL1Iii());
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            ILil iLil = (ILil) obj;
            long j = this.f15920ill;
            long j2 = iLil.f15920ill;
            if (j != j2) {
                return I11L.m10811L11I(j, j2);
            }
            if (p139il1Li.LlIl.IL1Iii(this.f15918L11) != p139il1Li.LlIl.IL1Iii(iLil.f15918L11)) {
                return I11L.m10802IiL(p139il1Li.LlIl.IL1Iii(this.f15918L11), p139il1Li.LlIl.IL1Iii(iLil.f15918L11));
            }
            if (!this.f15921.equals(iLil.f15921)) {
                return this.f15921.compareTo(iLil.f15921);
            }
            String str = this.f15917IIiI;
            String str2 = iLil.f15917IIiI;
            DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
            if (str != null && str2 != null) {
                return str.compareTo(str2);
            }
            if (str == null && str2 == null) {
                return 0;
            }
            return str == null ? -1 : 1;
        }

        public final int hashCode() {
            long j = this.f15920ill;
            return lliiI1.IL1Iii(this.f15918L11) + ((this.f15921.hashCode() + (((int) (j ^ (j >>> 32))) * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sbIL1Iii = L111.IL1Iii("AppHistoryEvent{packageName='");
            sbIL1Iii.append(this.f15921);
            sbIL1Iii.append('\'');
            sbIL1Iii.append(", eventType=");
            sbIL1Iii.append(p139il1Li.LlIl.m11092IL(this.f15918L11));
            sbIL1Iii.append(", eventTimestampMillis=");
            sbIL1Iii.append(I11L.m10822lIiI(this.f15920ill));
            sbIL1Iii.append(", activityName=");
            sbIL1Iii.append(this.f15917IIiI);
            sbIL1Iii.append(", eventName='");
            sbIL1Iii.append(this.f15919LlIl);
            sbIL1Iii.append('\'');
            sbIL1Iii.append(AbstractJsonLexerKt.END_OBJ);
            return sbIL1Iii.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.SortedSet Lil(android.app.usage.UsageEvents r12) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.Ll1.Lil(android.app.usage.UsageEvents):java.util.SortedSet");
    }

    public static SortedSet LlLI1(Context context, SortedSet sortedSet) {
        TreeSet treeSet = new TreeSet();
        if (!sortedSet.isEmpty()) {
            Iterator it = sortedSet.iterator();
            loop0: while (true) {
                LlIl llIl2 = null;
                while (it.hasNext()) {
                    ILil iLil = (ILil) it.next();
                    int i = iLil.f15918L11;
                    if (!p139il1Li.LlIl.ILil(i) && i != 2 && i != 3) {
                        StringBuilder sbIL1Iii = L111.IL1Iii("Found Expected Event Type '");
                        sbIL1Iii.append(p139il1Li.LlIl.I1I(iLil.f15918L11));
                        sbIL1Iii.append("' while Aggregating Usage Intervals");
                        iIlL1.m1227Ll1("AdjoeCAT", sbIL1Iii.toString());
                    } else if (llIl2 == null && p139il1Li.LlIl.ILil(iLil.f15918L11)) {
                        llIl2 = new LlIl(iLil.f15921, iLil.f15917IIiI, iLil.f15920ill);
                    } else if (llIl2 != null && iLil.f15918L11 == 5) {
                        if (llIl2.m1215llL1ii()) {
                            treeSet.add(llIl2);
                        } else if (llIl2.ILL() > llIl2.m1211Ll1()) {
                            I1I.m10843IiL(context, null, "Skipped Usage Entry with Stop < Start");
                        }
                        llIl2 = new LlIl(iLil.f15921, iLil.f15917IIiI, iLil.f15920ill);
                    } else if (llIl2 != null && iLil.f15918L11 == 4) {
                        llIl2.m1216lLi1LL(iLil.f15920ill);
                        if (!iLil.f15921.equals(llIl2.m1212L11I())) {
                            if (llIl2.m1215llL1ii()) {
                                treeSet.add(llIl2);
                            } else if (llIl2.ILL() > llIl2.m1211Ll1()) {
                                I1I.m10843IiL(context, null, "Skipped Usage Entry with Stop < Start");
                            }
                            llIl2 = new LlIl(iLil.f15921, iLil.f15917IIiI, iLil.f15920ill);
                        }
                    } else if (llIl2 != null && (iLil.f15918L11 == 2 || iLil.ILil(llIl2))) {
                        llIl2.m1216lLi1LL(iLil.f15920ill);
                        if (llIl2.m1215llL1ii()) {
                            treeSet.add(llIl2);
                        } else if (llIl2.ILL() > llIl2.m1211Ll1()) {
                            I1I.m10843IiL(context, null, "Skipped Usage Entry with Stop < Start");
                        }
                    }
                }
                break loop0;
            }
        }
        return treeSet;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static UsageEvents m10864lIlii(Context context) {
        try {
            UsageStatsManager usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats");
            if (usageStatsManager == null) {
                iIlL1.m1227Ll1("AdjoeCAT", "Context#getSystemService(Context.USAGE_STATS_SERVICE) returned null");
                return null;
            }
            DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = ((Long) llI.f30634ILil.IL1Iii(context).m10913IL("bg", Long.class, 0L)).longValue();
            if (jLongValue == 0) {
                iIlL1.m1229iILLL1("AdjoeCAT", "Tracking Start Time is 0, returning null");
                return null;
            }
            iIlL1.I1I("AdjoeCAT", "retrieveSystemUsageEvents: Usage Tracking Start time: " + I11L.m10822lIiI(jLongValue));
            return usageStatsManager.queryEvents(jLongValue, jCurrentTimeMillis);
        } catch (Exception e) {
            iIlL1.m1226IiL("AdjoeCAT", "Caught Exception When Retrieving Usage Events", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m10865llL1ii(Context context) {
        llI lliIL1Iii;
        if (context == null) {
            iIlL1.m1227Ll1("AdjoeCAT", "Null context passed to collectUsage");
            return;
        }
        if (!I11L.m10830i11LL(context)) {
            iIlL1.m1227Ll1("AdjoeCAT", "Not collecting usage, Permission not accepted");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        llI.IL1Iii iL1Iii = llI.f30634ILil;
        AbstractC3405LLlI1.IL1Iii IL1Iii2 = AbstractC3405LLlI1.f30670IL1Iii.IL1Iii(iL1Iii.IL1Iii(applicationContext));
        try {
            try {
            } catch (Exception e) {
                iIlL1.m1231il("AdjoeCAT", "Caught Unhandled Exception During Usage Collection", e);
                Intrinsics.checkNotNullParameter("usage-collection", "category");
                new iIi1("usage-collection", null).ILil("Exception in Cumulative App Tracker").m10884iILLL1(e).m10883IiL();
                if (IL1Iii2 == null) {
                    return;
                } else {
                    lliIL1Iii = llI.f30634ILil.IL1Iii(applicationContext);
                }
            }
            if (I1I.ILL(applicationContext, IL1Iii2)) {
                iIlL1.I1I("AdjoeCAT", "Checking Installed Apps before Usage Collection");
                f.Ilil(applicationContext);
                UsageEvents usageEventsM10864lIlii = m10864lIlii(applicationContext);
                if (usageEventsM10864lIlii != null && usageEventsM10864lIlii.hasNextEvent()) {
                    SortedSet sortedSetLil = Lil(usageEventsM10864lIlii);
                    TreeSet treeSet = (TreeSet) sortedSetLil;
                    if (!treeSet.isEmpty()) {
                        ILil iLil = (ILil) treeSet.last();
                        String strIL1Iii = iILLl.IL1Iii(applicationContext);
                        if (strIL1Iii != null && I1I.m10844Ll1(applicationContext, strIL1Iii)) {
                            zM10844Ll1 = true;
                        } else if (p139il1Li.LlIl.ILil(iLil.f15918L11)) {
                            zM10844Ll1 = I1I.m10844Ll1(applicationContext, iLil.f15921);
                        }
                        if (zM10844Ll1) {
                            if (IL1Iii2 == null) {
                                return;
                            }
                        }
                    }
                    I1I.m10841ILl(applicationContext, LlLI1(applicationContext, sortedSetLil));
                    if (IL1Iii2 != null) {
                        lliIL1Iii = iL1Iii.IL1Iii(applicationContext);
                        IL1Iii2.ILil(lliIL1Iii);
                        return;
                    }
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("USM#queryEvents is null or usage manager returned no events. events == null: ");
                sb.append(usageEventsM10864lIlii == null);
                iIlL1.m1227Ll1("AdjoeCAT", sb.toString());
                if (IL1Iii2 == null) {
                    return;
                }
            } else if (IL1Iii2 == null) {
                return;
            }
            IL1Iii2.ILil(iL1Iii.IL1Iii(applicationContext));
        } catch (Throwable th) {
            if (IL1Iii2 != null) {
                IL1Iii2.ILil(llI.f30634ILil.IL1Iii(applicationContext));
            }
            throw th;
        }
    }
}
