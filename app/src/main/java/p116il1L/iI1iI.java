package p116il1L;

import I1i.Ll1;
import android.app.ApplicationExitInfo;
import android.content.Context;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.common.FirebaseInstallationId;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;
import lILi1lLl.iILLL1;
import p044LI1l.C1248ILl;
import p047LII1.ILil;
import p170llL1.IL;
import p270I11.IiL;
import p270I11.lLi1LL;

/* JADX INFO: renamed from: il1L丨.iI1i丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class iI1iI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ILil f30362I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final LL1IL f30363IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lLi1LL f30364ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final C1248ILl f30365Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final p044LI1l.lLi1LL f15717IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final CrashlyticsWorkers f15718iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final iILLl f15719lLi1LL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static iI1iI m10588L11I(Context context, iILLl iilll, IiL iiL, IL1Iii iL1Iii, p044LI1l.lLi1LL lli1ll, C1248ILl c1248ILl, IL il2, Ll1 ll1, L11 l112, C3390ILl c3390ILl, CrashlyticsWorkers crashlyticsWorkers) {
        return new iI1iI(new LL1IL(context, iilll, iL1Iii, il2, ll1), new lLi1LL(iiL, ll1, c3390ILl), ILil.ILil(context, ll1, l112), lli1ll, c1248ILl, iilll, crashlyticsWorkers);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static CrashlyticsReport.IL1Iii m10589iILLL1(ApplicationExitInfo applicationExitInfo) {
        String strM10587IiL = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strM10587IiL = m10587IiL(traceInputStream);
            }
        } catch (IOException e) {
            iILLL1.m12885lLi1LL().ILL("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e);
        }
        return CrashlyticsReport.IL1Iii.IL1Iii().I1I(applicationExitInfo.getImportance()).Ilil(applicationExitInfo.getProcessName()).mo6565iILLL1(applicationExitInfo.getReason()).mo6564L11I(applicationExitInfo.getTimestamp()).mo6562IL(applicationExitInfo.getPid()).mo6566lLi1LL(applicationExitInfo.getPss()).mo6563IiL(applicationExitInfo.getRss()).mo6567il(strM10587IiL).IL1Iii();
    }

    public Task llliI(Executor executor) {
        return m10598l(executor, null);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static List m10586ILl(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(CrashlyticsReport.I1I.IL1Iii().ILil((String) entry.getKey()).I1I((String) entry.getValue()).IL1Iii());
        }
        Collections.sort(arrayList, new Comparator() { // from class: il1L丨.LLL
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((CrashlyticsReport.I1I) obj).ILil().compareTo(((CrashlyticsReport.I1I) obj2).ILil());
            }
        });
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m10587IiL(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public void I11L() {
        this.f30364ILil.m17046L11I();
    }

    public final CrashlyticsReport.lLi1LL.IL Ilil(CrashlyticsReport.lLi1LL.IL il2) {
        return m10595lLi1LL(m10590IL(il2, this.f15717IL, this.f30365Ilil), this.f30365Ilil);
    }

    public boolean Lil() {
        return this.f30364ILil.m17050lIlii();
    }

    public SortedSet LlLI1() {
        return this.f30364ILil.LlLI1();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m10591Ll1(long j, String str) {
        this.f30364ILil.ILL(str, j);
    }

    public final void iIi1(Throwable th, Thread thread, final String str, String str2, long j, boolean z) {
        final boolean zEquals = str2.equals(AppMeasurement.CRASH_ORIGIN);
        final CrashlyticsReport.lLi1LL.IL ilIlil = Ilil(this.f30363IL1Iii.m10560IL(th, thread, str2, j, 4, 8, z));
        if (z) {
            this.f30364ILil.I11L(ilIlil, str, zEquals);
        } else {
            this.f15718iILLL1.diskWrite.m6541IL(new Runnable() { // from class: il1L丨.l丨liiI1
                @Override // java.lang.Runnable
                public final void run() {
                    iI1iI.IL1Iii(this.f15761ill, ilIlil, str, zEquals);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final ApplicationExitInfo m10592lIiI(String str, List list) {
        long jM17051llL1ii = this.f30364ILil.m17051llL1ii(str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoIL1Iii = androidx.work.impl.utils.ILil.IL1Iii(it.next());
            if (applicationExitInfoIL1Iii.getTimestamp() < jM17051llL1ii) {
                return null;
            }
            if (applicationExitInfoIL1Iii.getReason() == 6) {
                return applicationExitInfoIL1Iii;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m10594llL1ii(String str, long j) {
        this.f30364ILil.llliI(this.f30363IL1Iii.Ilil(str, j));
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public Task m10598l(Executor executor, String str) {
        List<L111> listI11li1 = this.f30364ILil.I11li1();
        ArrayList arrayList = new ArrayList();
        for (L111 l111 : listI11li1) {
            if (str == null || str.equals(l111.mo10555IL())) {
                arrayList.add(this.f30362I1I.I1I(m10596il(l111), str != null).continueWith(executor, new Continuation() { // from class: il1L丨.IIi丨丨I
                    @Override // com.google.android.gms.tasks.Continuation
                    public final Object then(Task task) {
                        return Boolean.valueOf(this.f30328IL1Iii.m10593lIlii(task));
                    }
                }));
            }
        }
        return Tasks.whenAll(arrayList);
    }

    public iI1iI(LL1IL ll1il, lLi1LL lli1ll, ILil iLil, p044LI1l.lLi1LL lli1ll2, C1248ILl c1248ILl, iILLl iilll, CrashlyticsWorkers crashlyticsWorkers) {
        this.f30363IL1Iii = ll1il;
        this.f30364ILil = lli1ll;
        this.f30362I1I = iLil;
        this.f15717IL = lli1ll2;
        this.f30365Ilil = c1248ILl;
        this.f15719lLi1LL = iilll;
        this.f15718iILLL1 = crashlyticsWorkers;
    }

    public static /* synthetic */ void IL1Iii(iI1iI ii1ii, CrashlyticsReport.lLi1LL.IL il2, String str, boolean z) {
        ii1ii.getClass();
        iILLL1.m12885lLi1LL().ILil("disk worker: log non-fatal event to persistence");
        ii1ii.f30364ILil.I11L(il2, str, z);
    }

    public void I11li1(Throwable th, Thread thread, String str, long j) {
        iILLL1.m12885lLi1LL().m12889L11I("Persisting non-fatal event for session " + str);
        iIi1(th, thread, str, "error", j, false);
    }

    public void ILL(String str, List list, CrashlyticsReport.IL1Iii iL1Iii) {
        iILLL1.m12885lLi1LL().ILil("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CrashlyticsReport.IL.ILil ILil2 = ((InterfaceC3391ill) it.next()).ILil();
            if (ILil2 != null) {
                arrayList.add(ILil2);
            }
        }
        this.f30364ILil.m17045Ll1(str, CrashlyticsReport.IL.IL1Iii().ILil(Collections.unmodifiableList(arrayList)).IL1Iii(), iL1Iii);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.IL m10590IL(CrashlyticsReport.lLi1LL.IL il2, p044LI1l.lLi1LL lli1ll, C1248ILl c1248ILl) {
        CrashlyticsReport.lLi1LL.IL.ILil iLilMo6616IiL = il2.mo6616IiL();
        String strI1I = lli1ll.I1I();
        if (strI1I != null) {
            iLilMo6616IiL.mo6656IL(CrashlyticsReport.lLi1LL.IL.AbstractC0444IL.IL1Iii().ILil(strI1I).IL1Iii());
        } else {
            iILLL1.m12885lLi1LL().m12889L11I("No log data to include with this event.");
        }
        List listM10586ILl = m10586ILl(c1248ILl.Ilil());
        List listM10586ILl2 = m10586ILl(c1248ILl.m1834lLi1LL());
        if (!listM10586ILl.isEmpty() || !listM10586ILl2.isEmpty()) {
            iLilMo6616IiL.ILil(il2.ILil().mo6627L11I().Ilil(listM10586ILl).mo6634iILLL1(listM10586ILl2).IL1Iii());
        }
        return iLilMo6616IiL.IL1Iii();
    }

    public void iIlLiL(Throwable th, Thread thread, String str, long j) {
        iILLL1.m12885lLi1LL().m12889L11I("Persisting fatal event for session " + str);
        iIi1(th, thread, str, AppMeasurement.CRASH_ORIGIN, j, true);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final boolean m10593lIlii(Task task) {
        if (task.isSuccessful()) {
            L111 l111 = (L111) task.getResult();
            iILLL1.m12885lLi1LL().ILil("Crashlytics report successfully enqueued to DataTransport: " + l111.mo10555IL());
            File fileI1I = l111.I1I();
            if (fileI1I.delete()) {
                iILLL1.m12885lLi1LL().ILil("Deleted report file: " + fileI1I.getPath());
                return true;
            }
            iILLL1.m12885lLi1LL().ILL("Crashlytics could not delete report file: " + fileI1I.getPath());
            return true;
        }
        iILLL1.m12885lLi1LL().m12888Ll1("Crashlytics report could not be enqueued to DataTransport", task.getException());
        return false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.IL m10595lLi1LL(CrashlyticsReport.lLi1LL.IL il2, C1248ILl c1248ILl) {
        List listM1832iILLL1 = c1248ILl.m1832iILLL1();
        if (listM1832iILLL1.isEmpty()) {
            return il2;
        }
        CrashlyticsReport.lLi1LL.IL.ILil iLilMo6616IiL = il2.mo6616IiL();
        iLilMo6616IiL.Ilil(CrashlyticsReport.lLi1LL.IL.iILLL1.IL1Iii().ILil(listM1832iILLL1).IL1Iii());
        return iLilMo6616IiL.IL1Iii();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final L111 m10596il(L111 l111) {
        if (l111.ILil().mo6544IiL() != null && l111.ILil().mo6547iILLL1() != null) {
            return l111;
        }
        FirebaseInstallationId firebaseInstallationIdM10645IL = this.f15719lLi1LL.m10645IL(true);
        return L111.IL1Iii(l111.ILil().iIlLiL(firebaseInstallationIdM10645IL.getFid()).iIi1(firebaseInstallationIdM10645IL.getAuthToken()), l111.mo10555IL(), l111.I1I());
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m10597lL(String str, List list, p044LI1l.lLi1LL lli1ll, C1248ILl c1248ILl) {
        ApplicationExitInfo applicationExitInfoM10592lIiI = m10592lIiI(str, list);
        if (applicationExitInfoM10592lIiI == null) {
            iILLL1.m12885lLi1LL().m12889L11I("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        CrashlyticsReport.lLi1LL.IL ilI1I = this.f30363IL1Iii.I1I(m10589iILLL1(applicationExitInfoM10592lIiI));
        iILLL1.m12885lLi1LL().ILil("Persisting anr for session " + str);
        this.f30364ILil.I11L(m10595lLi1LL(m10590IL(ilI1I, lli1ll, c1248ILl), c1248ILl), str, true);
    }
}
