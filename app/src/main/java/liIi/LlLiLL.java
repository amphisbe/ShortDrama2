package liIi;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: liIi.LlLiL丨L丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class LlLiLL {

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final long f17068L11I = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final l1IIi1 f31243I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f31244IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final LIll f31245ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final FirebaseMessaging f17069IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final LIl f17070IiL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ScheduledExecutorService f17072lLi1LL;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Map f31246Ilil = new ArrayMap();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f17071iILLL1 = false;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean ILL(liIi.ili11 r6) throws java.io.IOException {
        /*
            r5 = this;
            r0 = 0
            java.lang.String r1 = r6.ILil()     // Catch: java.io.IOException -> L1d
            int r2 = r1.hashCode()     // Catch: java.io.IOException -> L1d
            r3 = 83
            r4 = 1
            if (r2 == r3) goto L1f
            r3 = 85
            if (r2 == r3) goto L13
            goto L29
        L13:
            java.lang.String r2 = "U"
            boolean r1 = r1.equals(r2)     // Catch: java.io.IOException -> L1d
            if (r1 == 0) goto L29
            r1 = r4
            goto L2a
        L1d:
            r6 = move-exception
            goto L54
        L1f:
            java.lang.String r2 = "S"
            boolean r1 = r1.equals(r2)     // Catch: java.io.IOException -> L1d
            if (r1 == 0) goto L29
            r1 = r0
            goto L2a
        L29:
            r1 = -1
        L2a:
            if (r1 == 0) goto L43
            if (r1 == r4) goto L32
            m13114IiL()     // Catch: java.io.IOException -> L1d
            goto L53
        L32:
            java.lang.String r1 = r6.I1I()     // Catch: java.io.IOException -> L1d
            r5.Ilil(r1)     // Catch: java.io.IOException -> L1d
            boolean r1 = m13114IiL()     // Catch: java.io.IOException -> L1d
            if (r1 == 0) goto L53
            r6.I1I()     // Catch: java.io.IOException -> L1d
            goto L53
        L43:
            java.lang.String r1 = r6.I1I()     // Catch: java.io.IOException -> L1d
            r5.m13117IL(r1)     // Catch: java.io.IOException -> L1d
            boolean r1 = m13114IiL()     // Catch: java.io.IOException -> L1d
            if (r1 == 0) goto L53
            r6.I1I()     // Catch: java.io.IOException -> L1d
        L53:
            return r4
        L54:
            java.lang.String r1 = "SERVICE_NOT_AVAILABLE"
            java.lang.String r2 = r6.getMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L81
            java.lang.String r1 = "INTERNAL_SERVER_ERROR"
            java.lang.String r2 = r6.getMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L81
            java.lang.String r1 = "TOO_MANY_SUBSCRIBERS"
            java.lang.String r2 = r6.getMessage()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L79
            goto L81
        L79:
            java.lang.String r1 = r6.getMessage()
            if (r1 != 0) goto L80
            return r0
        L80:
            throw r6
        L81:
            r6.getMessage()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: liIi.LlLiLL.ILL(liIi.ili丨11):boolean");
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public synchronized void m13116ILl(boolean z) {
        this.f17071iILLL1 = z;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public synchronized boolean m13119L11I() {
        return this.f17071iILLL1;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m13122lIlii() {
        while (true) {
            synchronized (this) {
                try {
                    ili11 ili11VarI1I = this.f17070IiL.I1I();
                    if (ili11VarI1I == null) {
                        m13114IiL();
                        return true;
                    }
                    if (!ILL(ili11VarI1I)) {
                        return false;
                    }
                    this.f17070IiL.Ilil(ili11VarI1I);
                    m13124il(ili11VarI1I);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void I1I(Task task) throws IOException {
        try {
            Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e2);
            }
            throw ((RuntimeException) cause);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m13114IiL() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Task m13115lLi1LL(final FirebaseMessaging firebaseMessaging, final LIll lIll, final l1IIi1 l1iii1, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return Tasks.call(scheduledExecutorService, new Callable() { // from class: liIi.iI
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LlLiLL.IL1Iii(context, scheduledExecutorService, firebaseMessaging, lIll, l1iii1);
            }
        });
    }

    public final void ILil(ili11 ili11Var, TaskCompletionSource taskCompletionSource) {
        ArrayDeque arrayDeque;
        synchronized (this.f31246Ilil) {
            try {
                String strIlil = ili11Var.Ilil();
                if (this.f31246Ilil.containsKey(strIlil)) {
                    arrayDeque = (ArrayDeque) this.f31246Ilil.get(strIlil);
                } else {
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    this.f31246Ilil.put(strIlil, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(taskCompletionSource);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Ilil(String str) throws IOException {
        I1I(this.f31243I1I.m13144lIiI(this.f17069IL.m6775lIiI(), str));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m13117IL(String str) throws IOException {
        I1I(this.f31243I1I.m13141Ll1(this.f17069IL.m6775lIiI(), str));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m13118Ll1(Runnable runnable, long j) {
        this.f17072lLi1LL.schedule(runnable, j, TimeUnit.SECONDS);
    }

    public void iIi1(long j) {
        m13118Ll1(new I(this, this.f31244IL1Iii, this.f31245ILil, Math.min(Math.max(30L, 2 * j), f17068L11I)), j);
        m13116ILl(true);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m13120iILLL1() {
        return this.f17070IiL.I1I() != null;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Task m13121lIiI(ili11 ili11Var) {
        this.f17070IiL.IL1Iii(ili11Var);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ILil(ili11Var, taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m13124il(ili11 ili11Var) {
        synchronized (this.f31246Ilil) {
            try {
                String strIlil = ili11Var.Ilil();
                if (this.f31246Ilil.containsKey(strIlil)) {
                    ArrayDeque arrayDeque = (ArrayDeque) this.f31246Ilil.get(strIlil);
                    TaskCompletionSource taskCompletionSource = (TaskCompletionSource) arrayDeque.poll();
                    if (taskCompletionSource != null) {
                        taskCompletionSource.setResult(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.f31246Ilil.remove(strIlil);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public LlLiLL(FirebaseMessaging firebaseMessaging, LIll lIll, LIl lIl, l1IIi1 l1iii1, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f17069IL = firebaseMessaging;
        this.f31245ILil = lIll;
        this.f17070IiL = lIl;
        this.f31243I1I = l1iii1;
        this.f31244IL1Iii = context;
        this.f17072lLi1LL = scheduledExecutorService;
    }

    public static /* synthetic */ LlLiLL IL1Iii(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, LIll lIll, l1IIi1 l1iii1) {
        return new LlLiLL(firebaseMessaging, lIll, LIl.ILil(context, scheduledExecutorService), l1iii1, context, scheduledExecutorService);
    }

    public final void Lil() {
        if (!m13119L11I()) {
            iIi1(0L);
        }
    }

    public void LlLI1() {
        if (m13120iILLL1()) {
            Lil();
        }
    }

    public Task iIlLiL(String str) {
        Task taskM13121lIiI = m13121lIiI(ili11.m13137iILLL1(str));
        LlLI1();
        return taskM13121lIiI;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public Task m13123llL1ii(String str) {
        Task taskM13121lIiI = m13121lIiI(ili11.m13138lLi1LL(str));
        LlLI1();
        return taskM13121lIiI;
    }
}
