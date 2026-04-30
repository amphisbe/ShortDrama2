package p270I11;

import I1i.Ll1;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.safedk.android.analytics.events.CrashEvent;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import lILi1lLl.iILLL1;
import p044LI1l.C1248ILl;
import p116il1L.C3390ILl;
import p116il1L.L111;
import p218L1l.ILL;

/* JADX INFO: renamed from: 丨丨I11.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Ll1 f33993I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final AtomicInteger f33994IL1Iii = new AtomicInteger(0);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IiL f33995ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final C3390ILl f20352IL;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final Charset f33992Ilil = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final int f20351lLi1LL = 15;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final ILL f20350iILLL1 = new ILL();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final Comparator f20348IiL = new Comparator() { // from class: 丨丨I11.IL1Iii
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((File) obj2).getName().compareTo(((File) obj).getName());
        }
    };

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final FilenameFilter f20349L11I = new FilenameFilter() { // from class: 丨丨I11.ILil
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("event");
        }
    };

    public static String Lil(String str) {
        return str.substring(0, f20351lLi1LL);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static long m17037IiL(long j) {
        return j * 1000;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static void m17038L111(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f33992Ilil);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static boolean iIi1(String str) {
        return str.startsWith("event") && str.endsWith("_");
    }

    public static boolean iIlLiL(File file, String str) {
        return str.startsWith("event") && !str.endsWith("_");
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static String m17039lIiI(int i, boolean z) {
        return "event" + String.format(Locale.US, "%010d", Integer.valueOf(i)) + (z ? "_" : "");
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static String m17042l(File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f33992Ilil);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static void m17043LLlI1(File file, String str, long j) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f33992Ilil);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(m17037IiL(j));
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void I11L(CrashlyticsReport.lLi1LL.IL il2, String str, boolean z) {
        int i = this.f33993I1I.IL1Iii().f21163IL1Iii.f21169IL1Iii;
        try {
            m17038L111(this.f33995ILil.m17033llL1ii(str, m17039lIiI(this.f33994IL1Iii.getAndIncrement(), z)), f20350iILLL1.ILL(il2));
        } catch (IOException e) {
            iILLL1.m12885lLi1LL().m12888Ll1("Could not persist event for session " + str, e);
        }
        LL1IL(str, i);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final List m17044ILl() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f33995ILil.m17031lIiI());
        arrayList.addAll(this.f33995ILil.m17035il());
        Comparator comparator = f20348IiL;
        Collections.sort(arrayList, comparator);
        List listLil = this.f33995ILil.Lil();
        Collections.sort(listLil, comparator);
        arrayList.addAll(listLil);
        return arrayList;
    }

    public final SortedSet Ilil(String str) {
        this.f33995ILil.m17026IL();
        SortedSet sortedSetLlLI1 = LlLI1();
        if (str != null) {
            sortedSetLlLI1.remove(str);
        }
        if (sortedSetLlLI1.size() > 8) {
            while (sortedSetLlLI1.size() > 8) {
                String str2 = (String) sortedSetLlLI1.last();
                iILLL1.m12885lLi1LL().ILil("Removing session over cap: " + str2);
                this.f33995ILil.Ilil(str2);
                sortedSetLlLI1.remove(str2);
            }
        }
        return sortedSetLlLI1;
    }

    public final int LL1IL(String str, int i) {
        List listM17032lIlii = this.f33995ILil.m17032lIlii(str, new FilenameFilter() { // from class: 丨丨I11.I1I
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return lLi1LL.iIlLiL(file, str2);
            }
        });
        Collections.sort(listM17032lIlii, new Comparator() { // from class: 丨丨I11.I丨L
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return lLi1LL.m17041lL((File) obj, (File) obj2);
            }
        });
        return m17040lLi1LL(listM17032lIlii, i);
    }

    public SortedSet LlLI1() {
        return new TreeSet(this.f33995ILil.m17034lLi1LL()).descendingSet();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m17045Ll1(String str, CrashlyticsReport.IL il2, CrashlyticsReport.IL1Iii iL1Iii) {
        File fileM17033llL1ii = this.f33995ILil.m17033llL1ii(str, CrashEvent.e);
        iILLL1.m12885lLi1LL().ILil("Writing native session report for " + str + " to file: " + fileM17033llL1ii);
        m170531(fileM17033llL1ii, il2, str, iL1Iii);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m17046L11I() {
        m17052il(this.f33995ILil.Lil());
        m17052il(this.f33995ILil.m17031lIiI());
        m17052il(this.f33995ILil.m17035il());
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m17047LlLLL(String str, long j) {
        boolean z;
        List<File> listM17032lIlii = this.f33995ILil.m17032lIlii(str, f20349L11I);
        if (listM17032lIlii.isEmpty()) {
            iILLL1.m12885lLi1LL().m12889L11I("Session " + str + " has no events.");
            return;
        }
        Collections.sort(listM17032lIlii);
        ArrayList arrayList = new ArrayList();
        loop0: while (true) {
            z = false;
            for (File file : listM17032lIlii) {
                try {
                    arrayList.add(f20350iILLL1.m15801il(m17042l(file)));
                } catch (IOException e) {
                    iILLL1.m12885lLi1LL().m12888Ll1("Could not add event to report for " + file, e);
                }
                if (z || iIi1(file.getName())) {
                    z = true;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            m17049lIII(this.f33995ILil.m17033llL1ii(str, CrashEvent.e), arrayList, j, z, C1248ILl.m1828il(str, this.f33995ILil), this.f20352IL.IL1Iii(str));
        } else {
            iILLL1.m12885lLi1LL().ILL("Could not parse event files for session " + str);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m17048iILLL1() {
        int i = this.f33993I1I.IL1Iii().f21163IL1Iii.f21170ILil;
        List listM17044ILl = m17044ILl();
        int size = listM17044ILl.size();
        if (size <= i) {
            return;
        }
        Iterator it = listM17044ILl.subList(i, size).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m17049lIII(File file, List list, long j, boolean z, String str, String str2) {
        try {
            ILL ill = f20350iILLL1;
            CrashlyticsReport crashlyticsReportM6549lIlii = ill.m15799LIll(m17042l(file)).m6553lL(j, z, str).LlLI1(str2).m6549lIlii(list);
            CrashlyticsReport.lLi1LL lli1llMo6542ILl = crashlyticsReportM6549lIlii.mo6542ILl();
            if (lli1llMo6542ILl == null) {
                return;
            }
            iILLL1.m12885lLi1LL().ILil("appQualitySessionId: " + str2);
            m17038L111(z ? this.f33995ILil.m17028Ll1(lli1llMo6542ILl.mo6580L11I()) : this.f33995ILil.m17025ILl(lli1llMo6542ILl.mo6580L11I()), ill.m15800ill(crashlyticsReportM6549lIlii));
        } catch (IOException e) {
            iILLL1.m12885lLi1LL().m12888Ll1("Could not synthesize final report file for " + file, e);
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m17050lIlii() {
        return (this.f33995ILil.Lil().isEmpty() && this.f33995ILil.m17031lIiI().isEmpty() && this.f33995ILil.m17035il().isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public long m17051llL1ii(String str) {
        return this.f33995ILil.m17033llL1ii(str, "start-time").lastModified();
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m170531(File file, CrashlyticsReport.IL il2, String str, CrashlyticsReport.IL1Iii iL1Iii) {
        String strIL1Iii = this.f20352IL.IL1Iii(str);
        try {
            ILL ill = f20350iILLL1;
            m17038L111(this.f33995ILil.m17029L11I(str), ill.m15800ill(ill.m15799LIll(m17042l(file)).I11li1(il2).m6550llL1ii(iL1Iii).LlLI1(strIL1Iii)));
        } catch (IOException e) {
            iILLL1.m12885lLi1LL().m12888Ll1("Could not synthesize final native report file for " + file, e);
        }
    }

    public lLi1LL(IiL iiL, Ll1 ll1, C3390ILl c3390ILl) {
        this.f33995ILil = iiL;
        this.f33993I1I = ll1;
        this.f20352IL = c3390ILl;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m17040lLi1LL(List list, int i) {
        int size = list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (size <= i) {
                break;
            }
            IiL.I11li1(file);
            size--;
        }
        return size;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static int m17041lL(File file, File file2) {
        return Lil(file.getName()).compareTo(Lil(file2.getName()));
    }

    public List I11li1() {
        List<File> listM17044ILl = m17044ILl();
        ArrayList arrayList = new ArrayList();
        for (File file : listM17044ILl) {
            try {
                arrayList.add(L111.IL1Iii(f20350iILLL1.m15799LIll(m17042l(file)), file.getName(), file));
            } catch (IOException e) {
                iILLL1.m12885lLi1LL().m12888Ll1("Could not load report file " + file + "; deleting", e);
                file.delete();
            }
        }
        return arrayList;
    }

    public void ILL(String str, long j) {
        for (String str2 : Ilil(str)) {
            iILLL1.m12885lLi1LL().m12889L11I("Finalizing report for session " + str2);
            m17047LlLLL(str2, j);
            this.f33995ILil.Ilil(str2);
        }
        m17048iILLL1();
    }

    public void llliI(CrashlyticsReport crashlyticsReport) {
        CrashlyticsReport.lLi1LL lli1llMo6542ILl = crashlyticsReport.mo6542ILl();
        if (lli1llMo6542ILl == null) {
            iILLL1.m12885lLi1LL().ILil("Could not get session for report");
            return;
        }
        String strMo6580L11I = lli1llMo6542ILl.mo6580L11I();
        try {
            m17038L111(this.f33995ILil.m17033llL1ii(strMo6580L11I, CrashEvent.e), f20350iILLL1.m15800ill(crashlyticsReport));
            m17043LLlI1(this.f33995ILil.m17033llL1ii(strMo6580L11I, "start-time"), "", lli1llMo6542ILl.mo6579Ll1());
        } catch (IOException e) {
            iILLL1.m12885lLi1LL().I1I("Could not persist report for session " + strMo6580L11I, e);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m17052il(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }
}
