package p116il1L;

import I1i.Ll1;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import lILi1lLl.iILLL1;
import p044LI1l.C1248ILl;
import p116il1L.C3394LLlI1;
import p2671.lLi1LL;
import p270I11.IiL;

/* JADX INFO: renamed from: il1L丨.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class llL1ii {

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final FilenameFilter f30380iIlLiL = new FilenameFilter() { // from class: il1L丨.LlLI1
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".ae");
        }
    };

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final C3392lIII f30381I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f30382IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final LLI.IL1Iii f30383ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final llI f30384ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public C3394LLlI1 f15740ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final CrashlyticsWorkers f30385Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final C1248ILl f15741IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final p116il1L.IL1Iii f15742IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final C3390ILl f15743Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final p044LI1l.lLi1LL f15744L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final IiL f15745iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final iI1iI f15746lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final iILLl f15749lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final lILi1lLl.IL1Iii f15750il;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public Ll1 f30386Lil = null;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final TaskCompletionSource f30387LlLI1 = new TaskCompletionSource();

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final TaskCompletionSource f15748llL1ii = new TaskCompletionSource();

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final TaskCompletionSource f15747lIlii = new TaskCompletionSource();

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public final AtomicBoolean f30388iIi1 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: il1L丨.ll丨L1ii$I1I */
    public class I1I implements SuccessContinuation {
        public I1I() {
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Task then(Void r1) {
            return Tasks.forResult(Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: il1L丨.ll丨L1ii$IL1Iii */
    public class IL1Iii implements C3394LLlI1.IL1Iii {
        public IL1Iii() {
        }

        @Override // p116il1L.C3394LLlI1.IL1Iii
        public void IL1Iii(Ll1 ll1, Thread thread, Throwable th) throws Throwable {
            llL1ii.this.llI(ll1, thread, th);
        }
    }

    /* JADX INFO: renamed from: il1L丨.ll丨L1ii$ILil */
    public class ILil implements Callable {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final /* synthetic */ boolean f15751IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ Thread f15752L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ Ll1 f15753LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ long f15754ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Throwable f15756;

        /* JADX INFO: renamed from: il1L丨.ll丨L1ii$ILil$IL1Iii */
        public class IL1Iii implements SuccessContinuation {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ String f30391IL1Iii;

            @Override // com.google.android.gms.tasks.SuccessContinuation
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public Task then(I1i.lLi1LL lli1ll) {
                if (lli1ll != null) {
                    return Tasks.whenAll((Task<?>[]) new Task[]{llL1ii.this.m10631LIll(), llL1ii.this.f15746lIiI.m10598l(llL1ii.this.f30385Ilil.common, ILil.this.f15751IIiI ? this.f30391IL1Iii : null)});
                }
                iILLL1.m12885lLi1LL().ILL("Received null app settings, cannot send reports at crash time.");
                return Tasks.forResult(null);
            }

            public IL1Iii(String str) {
                this.f30391IL1Iii = str;
            }
        }

        public ILil(long j, Throwable th, Thread thread, Ll1 ll1, boolean z) {
            this.f15754ill = j;
            this.f15756 = th;
            this.f15752L11 = thread;
            this.f15753LlIl = ll1;
            this.f15751IIiI = z;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Task call() {
            long jM10622LLlI1 = llL1ii.m10622LLlI1(this.f15754ill);
            String strM10633LlLLL = llL1ii.this.m10633LlLLL();
            if (strM10633LlLLL == null) {
                iILLL1.m12885lLi1LL().m12886IL("Tried to write a fatal exception while no session was open.");
                return Tasks.forResult(null);
            }
            llL1ii.this.f30381I1I.IL1Iii();
            llL1ii.this.f15746lIiI.iIlLiL(this.f15756, this.f15752L11, strM10633LlLLL, jM10622LLlI1);
            llL1ii.this.m10640lL(this.f15754ill);
            llL1ii.this.iIi1(this.f15753LlIl);
            llL1ii.this.I11li1(new L11I().I1I(), Boolean.valueOf(this.f15751IIiI));
            return !llL1ii.this.f30384ILil.m10605IL() ? Tasks.forResult(null) : this.f15753LlIl.ILil().onSuccessTask(llL1ii.this.f30385Ilil.common, new IL1Iii(strM10633LlLLL));
        }
    }

    /* JADX INFO: renamed from: il1L丨.ll丨L1ii$I丨L, reason: invalid class name */
    public class IL implements SuccessContinuation {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Task f30393IL1Iii;

        /* JADX INFO: renamed from: il1L丨.ll丨L1ii$I丨L$IL1Iii */
        public class IL1Iii implements SuccessContinuation {
            @Override // com.google.android.gms.tasks.SuccessContinuation
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public Task then(I1i.lLi1LL lli1ll) {
                if (lli1ll == null) {
                    iILLL1.m12885lLi1LL().ILL("Received null app settings at app startup. Cannot send cached reports");
                    return Tasks.forResult(null);
                }
                llL1ii.this.m10631LIll();
                llL1ii.this.f15746lIiI.llliI(llL1ii.this.f30385Ilil.common);
                llL1ii.this.f15747lIlii.trySetResult(null);
                return Tasks.forResult(null);
            }

            public IL1Iii() {
            }
        }

        public IL(Task task) {
            this.f30393IL1Iii = task;
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Task then(Boolean bool) {
            if (!bool.booleanValue()) {
                iILLL1.m12885lLi1LL().m12889L11I("Deleting cached crash reports...");
                llL1ii.m10619llL1ii(llL1ii.this.m10639iILLl());
                llL1ii.this.f15746lIiI.I11L();
                llL1ii.this.f15747lIlii.trySetResult(null);
                return Tasks.forResult(null);
            }
            iILLL1.m12885lLi1LL().ILil("Sending cached crash reports...");
            llL1ii.this.f30384ILil.I1I(bool.booleanValue());
            return this.f30393IL1Iii.onSuccessTask(llL1ii.this.f30385Ilil.common, new IL1Iii());
        }
    }

    /* JADX INFO: renamed from: il1L丨.ll丨L1ii$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements Callable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ long f15757ill;

        public lLi1LL(long j) {
            this.f15757ill = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Void call() {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong("timestamp", this.f15757ill);
            llL1ii.this.f30383ILL.IL1Iii("_ae", bundle);
            return null;
        }
    }

    public llL1ii(Context context, iILLl iilll, llI lli2, IiL iiL, C3392lIII c3392lIII, p116il1L.IL1Iii iL1Iii, C1248ILl c1248ILl, p044LI1l.lLi1LL lli1ll, iI1iI ii1ii, lILi1lLl.IL1Iii iL1Iii2, LLI.IL1Iii iL1Iii3, C3390ILl c3390ILl, CrashlyticsWorkers crashlyticsWorkers) {
        this.f30382IL1Iii = context;
        this.f15749lLi1LL = iilll;
        this.f30384ILil = lli2;
        this.f15745iILLL1 = iiL;
        this.f30381I1I = c3392lIII;
        this.f15742IiL = iL1Iii;
        this.f15741IL = c1248ILl;
        this.f15744L11I = lli1ll;
        this.f15750il = iL1Iii2;
        this.f30383ILL = iL1Iii3;
        this.f15743Ll1 = c3390ILl;
        this.f15746lIiI = ii1ii;
        this.f30385Ilil = crashlyticsWorkers;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static InterfaceC3391ill m10624(lILi1lLl.IiL iiL) {
        File fileI1I = iiL.I1I();
        return (fileI1I == null || !fileI1I.exists()) ? new IiL("minidump_file", "minidump", new byte[]{0}) : new L1l("minidump_file", "minidump", fileI1I);
    }

    public void iIi1(Ll1 ll1) {
        iIlLiL(false, ll1, false);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public synchronized void m10635l1IIi1(Ll1 ll1, Thread thread, Throwable th, boolean z) throws Throwable {
        try {
            try {
                iILLL1.m12885lLi1LL().ILil("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
                Task taskIlil = this.f30385Ilil.common.Ilil(new ILil(System.currentTimeMillis(), th, thread, ll1, z));
                if (!z) {
                    try {
                        try {
                            li11.ILil(taskIlil);
                        } catch (Exception e) {
                            iILLL1.m12885lLi1LL().Ilil("Error handling uncaught exception", e);
                        }
                    } catch (TimeoutException unused) {
                        iILLL1.m12885lLi1LL().m12886IL("Cannot send reports. Timed out while fetching settings.");
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    public void llI(Ll1 ll1, Thread thread, Throwable th) throws Throwable {
        m10635l1IIi1(ll1, thread, th, false);
    }

    public static List LL1IL(lILi1lLl.IiL iiL, String str, IiL iiL2, byte[] bArr) {
        File fileM17033llL1ii = iiL2.m17033llL1ii(str, "user-data");
        File fileM17033llL1ii2 = iiL2.m17033llL1ii(str, "keys");
        File fileM17033llL1ii3 = iiL2.m17033llL1ii(str, "rollouts-state");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IiL("logs_file", "logs", bArr));
        arrayList.add(new L1l("crash_meta_file", "metadata", iiL.mo12883iILLL1()));
        arrayList.add(new L1l("session_meta_file", "session", iiL.mo12884lLi1LL()));
        arrayList.add(new L1l("app_meta_file", "app", iiL.mo12882IL()));
        arrayList.add(new L1l("device_meta_file", DeviceRequestsHelper.DEVICE_INFO_DEVICE, iiL.IL1Iii()));
        arrayList.add(new L1l("os_meta_file", "os", iiL.Ilil()));
        arrayList.add(m10624(iiL));
        arrayList.add(new L1l("user_meta_file", "user", fileM17033llL1ii));
        arrayList.add(new L1l("keys_file", "keys", fileM17033llL1ii2));
        arrayList.add(new L1l("rollouts_file", "rollouts", fileM17033llL1ii3));
        return arrayList;
    }

    public static lLi1LL.ILil Lil(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return lLi1LL.ILil.I1I(AbstractC3393il.ILL(), Build.MODEL, Runtime.getRuntime().availableProcessors(), AbstractC3393il.ILil(context), ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize()), AbstractC3393il.I11L(), AbstractC3393il.m10656Ll1(), Build.MANUFACTURER, Build.PRODUCT);
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static byte[] m10612LlIl(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static lLi1LL.I1I LlLI1() {
        return lLi1LL.I1I.IL1Iii(Build.VERSION.RELEASE, Build.VERSION.CODENAME, AbstractC3393il.llliI());
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static boolean m10616ill(String str, File file, CrashlyticsReport.IL1Iii iL1Iii) {
        if (file == null || !file.exists()) {
            iILLL1.m12885lLi1LL().ILL("No minidump data found for session " + str);
        }
        if (iL1Iii == null) {
            iILLL1.m12885lLi1LL().m12890iILLL1("No Tombstones data found for session " + str);
        }
        return (file == null || !file.exists()) && iL1Iii == null;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static long m10622LLlI1(long j) {
        return j / 1000;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static boolean m106231() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public void I11L(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Ll1 ll1) {
        this.f30386Lil = ll1;
        m10629L11(str);
        C3394LLlI1 c3394LLlI1 = new C3394LLlI1(new IL1Iii(), ll1, uncaughtExceptionHandler, this.f15750il);
        this.f15740ILl = c3394LLlI1;
        Thread.setDefaultUncaughtExceptionHandler(c3394LLlI1);
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public void m10625I1L11L(Task task) {
        if (this.f15746lIiI.Lil()) {
            iILLL1.m12885lLi1LL().m12889L11I("Crash reports are available to be sent.");
            m10627ILLIi().onSuccessTask(this.f30385Ilil.common, new IL(task));
        } else {
            iILLL1.m12885lLi1LL().m12889L11I("No crash reports are available to be sent.");
            this.f30387LlLI1.trySetResult(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final Task m10627ILLIi() {
        if (this.f30384ILil.m10605IL()) {
            iILLL1.m12885lLi1LL().ILil("Automatic data collection is enabled. Allowing upload.");
            this.f30387LlLI1.trySetResult(Boolean.FALSE);
            return Tasks.forResult(Boolean.TRUE);
        }
        iILLL1.m12885lLi1LL().ILil("Automatic data collection is disabled.");
        iILLL1.m12885lLi1LL().m12889L11I("Notifying that unsent reports are available.");
        this.f30387LlLI1.trySetResult(Boolean.TRUE);
        Task taskOnSuccessTask = this.f30384ILil.m10606IiL().onSuccessTask(new I1I());
        iILLL1.m12885lLi1LL().ILil("Waiting for send/deleteUnsentReports to be called.");
        return com.google.firebase.crashlytics.internal.concurrency.ILil.ILil(taskOnSuccessTask, this.f15748llL1ii.getTask());
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public void m10629L11(final String str) {
        this.f30385Ilil.common.m6541IL(new Runnable() { // from class: il1L丨.Lil
            @Override // java.lang.Runnable
            public final void run() {
                this.f15705ill.I11li1(str, Boolean.FALSE);
            }
        });
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final Task m10631LIll() {
        ArrayList arrayList = new ArrayList();
        for (File file : m10639iILLl()) {
            try {
                arrayList.add(m10628IIi(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                iILLL1.m12885lLi1LL().ILL("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    public void LLL(Map map) {
        this.f15741IL.m1831Ll1(map);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public boolean m10632L1l() {
        C3394LLlI1 c3394LLlI1 = this.f15740ILl;
        return c3394LLlI1 != null && c3394LLlI1.IL1Iii();
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final String m10633LlLLL() {
        SortedSet sortedSetLlLI1 = this.f15746lIiI.LlLI1();
        if (sortedSetLlLI1.isEmpty()) {
            return null;
        }
        return (String) sortedSetLlLI1.first();
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public void m10634iI1iI(String str, String str2) {
        try {
            this.f15741IL.m1833lIiI(str, str2);
        } catch (IllegalArgumentException e) {
            Context context = this.f30382IL1Iii;
            if (context != null && AbstractC3393il.I11li1(context)) {
                throw e;
            }
            iILLL1.m12885lLi1LL().m12886IL("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void m10637lliiI1(String str, String str2) {
        try {
            this.f15741IL.ILL(str, str2);
        } catch (IllegalArgumentException e) {
            Context context = this.f30382IL1Iii;
            if (context != null && AbstractC3393il.I11li1(context)) {
                throw e;
            }
            iILLL1.m12885lLi1LL().m12886IL("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final void m10638li11(String str) {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            iILLL1.m12885lLi1LL().m12889L11I("ANR feature enabled, but device is API " + i);
            return;
        }
        List historicalProcessExitReasons = ((ActivityManager) this.f30382IL1Iii.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.f15746lIiI.m10597lL(str, historicalProcessExitReasons, new p044LI1l.lLi1LL(this.f15745iILLL1, str), C1248ILl.m1827L11I(str, this.f15745iILLL1, this.f30385Ilil));
        } else {
            iILLL1.m12885lLi1LL().m12889L11I("No ApplicationExitInfo available. Session: " + str);
        }
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public List m10639iILLl() {
        return this.f15745iILLL1.m17027IiL(f30380iIlLiL);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m10640lL(long j) {
        try {
            if (this.f15745iILLL1.m17030iILLL1(".ae" + j).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e) {
            iILLL1.m12885lLi1LL().m12888Ll1("Could not create app exception marker file.", e);
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public String m10642() {
        InputStream inputStreamM10630L111 = m10630L111("META-INF/version-control-info.textproto");
        if (inputStreamM10630L111 == null) {
            return null;
        }
        iILLL1.m12885lLi1LL().ILil("Read version control info");
        return Base64.encodeToString(m10612LlIl(inputStreamM10630L111), 0);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static lLi1LL.IL1Iii m10609ILl(iILLl iilll, p116il1L.IL1Iii iL1Iii) {
        return lLi1LL.IL1Iii.ILil(iilll.m10651lLi1LL(), iL1Iii.f15700lLi1LL, iL1Iii.f15699iILLL1, iilll.IL1Iii().I1I(), DeliveryMechanism.determineFrom(iL1Iii.f15697IL).getId(), iL1Iii.f15698IiL);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static long m10618lIII() {
        return m10622LLlI1(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static void m10619llL1ii(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public final void I11li1(String str, Boolean bool) {
        long jM10618lIII = m10618lIII();
        iILLL1.m12885lLi1LL().ILil("Opening a new session with ID " + str);
        this.f15750il.IL1Iii(str, String.format(Locale.US, "Crashlytics Android SDK/%s", LlLLL.m10574ILl()), jM10618lIII, p2671.lLi1LL.ILil(m10609ILl(this.f15749lLi1LL, this.f15742IiL), LlLI1(), Lil(this.f30382IL1Iii)));
        if (bool.booleanValue() && str != null) {
            this.f15741IL.m1829ILl(str);
        }
        this.f15744L11I.Ilil(str);
        this.f15743Ll1.ILil(str);
        this.f15746lIiI.m10594llL1ii(str, jM10618lIII);
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m10626IIiI() {
        try {
            String strM10642 = m10642();
            if (strM10642 != null) {
                m10634iI1iI("com.crashlytics.version-control-info", strM10642);
                iILLL1.m12885lLi1LL().m12890iILLL1("Saved version control info");
            }
        } catch (IOException e) {
            iILLL1.m12885lLi1LL().m12888Ll1("Unable to save version control info", e);
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final Task m10628IIi(long j) {
        if (m106231()) {
            iILLL1.m12885lLi1LL().ILL("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return Tasks.forResult(null);
        }
        iILLL1.m12885lLi1LL().ILil("Logging app exception event to Firebase Analytics");
        return Tasks.call(new ScheduledThreadPoolExecutor(1), new lLi1LL(j));
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final InputStream m10630L111(String str) {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader == null) {
            iILLL1.m12885lLi1LL().ILL("Couldn't get Class Loader");
            return null;
        }
        InputStream resourceAsStream = classLoader.getResourceAsStream(str);
        if (resourceAsStream == null) {
            iILLL1.m12885lLi1LL().m12890iILLL1("No version control information found");
            return null;
        }
        return resourceAsStream;
    }

    public void i1(long j, String str) {
        if (!m10632L1l()) {
            this.f15744L11I.m1868iILLL1(j, str);
        }
    }

    public void iIilII1(Thread thread, Throwable th) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!m10632L1l()) {
            long jM10622LLlI1 = m10622LLlI1(jCurrentTimeMillis);
            String strM10633LlLLL = m10633LlLLL();
            if (strM10633LlLLL == null) {
                iILLL1.m12885lLi1LL().ILL("Tried to write a non-fatal exception while no session was open.");
            } else {
                this.f15746lIiI.I11li1(th, thread, strM10633LlLLL, jM10622LLlI1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void iIlLiL(boolean z, Ll1 ll1, boolean z2) {
        String str;
        CrashlyticsWorkers.checkBackgroundThread();
        ArrayList arrayList = new ArrayList(this.f15746lIiI.LlLI1());
        if (arrayList.size() <= z) {
            iILLL1.m12885lLi1LL().m12889L11I("No open sessions to be closed.");
            return;
        }
        String str2 = (String) arrayList.get(z ? 1 : 0);
        if (z2 && ll1.IL1Iii().f21164ILil.f21168ILil) {
            m10638li11(str2);
        } else {
            iILLL1.m12885lLi1LL().m12889L11I("ANR feature disabled.");
        }
        if (z2 && this.f15750il.mo12880IL(str2)) {
            llliI(str2);
        }
        if (z != 0) {
            str = (String) arrayList.get(0);
        } else {
            this.f15743Ll1.ILil(null);
            str = null;
        }
        this.f15746lIiI.m10591Ll1(m10618lIII(), str);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m10636lIlii() {
        CrashlyticsWorkers.checkBackgroundThread();
        if (!this.f30381I1I.I1I()) {
            String strM10633LlLLL = m10633LlLLL();
            if (strM10633LlLLL != null && this.f15750il.mo12880IL(strM10633LlLLL)) {
                return true;
            }
            return false;
        }
        iILLL1.m12885lLi1LL().m12889L11I("Found previous crash marker.");
        this.f30381I1I.m10603IL();
        return true;
    }

    public final void llliI(String str) {
        iILLL1.m12885lLi1LL().m12889L11I("Finalizing native report for session " + str);
        lILi1lLl.IiL iiLILil = this.f15750il.ILil(str);
        File fileI1I = iiLILil.I1I();
        CrashlyticsReport.IL1Iii iL1IiiILil = iiLILil.ILil();
        if (m10616ill(str, fileI1I, iL1IiiILil)) {
            iILLL1.m12885lLi1LL().ILL("No native core present");
            return;
        }
        long jLastModified = fileI1I.lastModified();
        p044LI1l.lLi1LL lli1ll = new p044LI1l.lLi1LL(this.f15745iILLL1, str);
        File fileILL = this.f15745iILLL1.ILL(str);
        if (!fileILL.isDirectory()) {
            iILLL1.m12885lLi1LL().ILL("Couldn't create directory to store native session files, aborting.");
            return;
        }
        m10640lL(jLastModified);
        List listLL1IL = LL1IL(iiLILil, str, this.f15745iILLL1, lli1ll.ILil());
        AbstractC1061.ILil(fileILL, listLL1IL);
        iILLL1.m12885lLi1LL().ILil("CrashlyticsController#finalizePreviousNativeSession");
        this.f15746lIiI.ILL(str, listLL1IL, iL1IiiILil);
        lli1ll.IL1Iii();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public boolean m10641l(Ll1 ll1) {
        CrashlyticsWorkers.checkBackgroundThread();
        if (m10632L1l()) {
            iILLL1.m12885lLi1LL().ILL("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        iILLL1.m12885lLi1LL().m12889L11I("Finalizing previously open sessions.");
        try {
            iIlLiL(true, ll1, true);
            iILLL1.m12885lLi1LL().m12889L11I("Closed all previously open sessions.");
            return true;
        } catch (Exception e) {
            iILLL1.m12885lLi1LL().Ilil("Unable to finalize previously open sessions.", e);
            return false;
        }
    }
}
