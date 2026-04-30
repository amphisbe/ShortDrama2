package com.google.firebase.messaging;

import LLL1.IL;
import LLL1.IL1Iii;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.lLi1LL;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.IL;
import com.google.firebase.messaging.lLi1LL;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import lLi.lIlii;
import liIi.IIiI;
import liIi.LIll;
import liIi.LLL;
import liIi.LlLI1;
import liIi.LlLiLL;
import liIi.i1;
import liIi.iIi1;
import liIi.l1IIi1;
import liIi.llL1ii;
import p104iLiliI.IiL;
import p123iliiL.InterfaceC3397il;
import p145l1iII.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static ScheduledExecutorService f27187Lil;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static lLi1LL f7554lIiI;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final l1IIi1 f27188I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f27189IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final Application.ActivityLifecycleCallbacks f27190ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Context f27191ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final IL1Iii f27192Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IL f7555IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Task f7556IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final LIll f7557L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Executor f7558iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Executor f7559lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f7560il;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final long f7553Ll1 = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static Ilii.I1I f7552ILl = new Ilii.I1I() { // from class: liIi.iIlLiL
        @Override // Ilii.I1I
        public final Object get() {
            return FirebaseMessaging.Ilil();
        }
    };

    public class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public LLL1.ILil f27193I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final IL f27194IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public boolean f27195ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Boolean f7561IL;

        public synchronized boolean I1I() {
            Boolean bool;
            try {
                ILil();
                bool = this.f7561IL;
            } catch (Throwable th) {
                throw th;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.f27189IL1Iii.m6757lL();
        }

        public synchronized void ILil() {
            try {
                if (this.f27195ILil) {
                    return;
                }
                Boolean boolM6783IL = m6783IL();
                this.f7561IL = boolM6783IL;
                if (boolM6783IL == null) {
                    LLL1.ILil iLil = new LLL1.ILil() { // from class: liIi.丨丨LLlI1
                        @Override // LLL1.ILil
                        public final void IL1Iii(IL1Iii iL1Iii) {
                            FirebaseMessaging.IL1Iii.IL1Iii(this.f31284IL1Iii, iL1Iii);
                        }
                    };
                    this.f27193I1I = iLil;
                    this.f27194IL1Iii.I1I(com.google.firebase.ILil.class, iLil);
                }
                this.f27195ILil = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void Ilil(boolean z) {
            try {
                ILil();
                LLL1.ILil iLil = this.f27193I1I;
                if (iLil != null) {
                    this.f27194IL1Iii.ILil(com.google.firebase.ILil.class, iLil);
                    this.f27193I1I = null;
                }
                SharedPreferences.Editor editorEdit = FirebaseMessaging.this.f27189IL1Iii.m6751Ll1().getSharedPreferences("com.google.firebase.messaging", 0).edit();
                editorEdit.putBoolean("auto_init", z);
                editorEdit.apply();
                if (z) {
                    FirebaseMessaging.this.m6781LLlI1();
                }
                this.f7561IL = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }

        public IL1Iii(IL il2) {
            this.f27194IL1Iii = il2;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final Boolean m6783IL() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextM6751Ll1 = FirebaseMessaging.this.f27189IL1Iii.m6751Ll1();
            SharedPreferences sharedPreferences = contextM6751Ll1.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextM6751Ll1.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextM6751Ll1.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        public static /* synthetic */ void IL1Iii(IL1Iii iL1Iii, LLL1.IL1Iii iL1Iii2) {
            if (iL1Iii.I1I()) {
                FirebaseMessaging.this.m6781LLlI1();
            }
        }
    }

    public FirebaseMessaging(lLi1LL lli1ll, p145l1iII.IL1Iii iL1Iii, Ilii.I1I i1i, Ilii.I1I i1i2, IiL iiL, Ilii.I1I i1i3, IL il2) {
        this(lli1ll, iL1Iii, i1i, i1i2, iiL, i1i3, il2, new LIll(lli1ll.m6751Ll1()));
    }

    public static /* synthetic */ InterfaceC3397il Ilil() {
        return null;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final synchronized void m6771L111() {
        if (!this.f7560il) {
            llI(0L);
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public synchronized void m6776lIII(boolean z) {
        this.f7560il = z;
    }

    public synchronized void llI(long j) {
        m6770ILl(new i1(this, Math.min(Math.max(30L, 2 * j), f7553Ll1)), j);
        this.f7560il = true;
    }

    public static InterfaceC3397il I11li1() {
        return (InterfaceC3397il) f7552ILl.get();
    }

    public static /* synthetic */ Task IL1Iii(FirebaseMessaging firebaseMessaging, String str, lLi1LL.IL1Iii iL1Iii, String str2) {
        m6767llL1ii(firebaseMessaging.f27191ILil).m6824lLi1LL(firebaseMessaging.m6777lIlii(), str, str2, firebaseMessaging.f7557L11I.IL1Iii());
        if (iL1Iii == null || !str2.equals(iL1Iii.f27208IL1Iii)) {
            firebaseMessaging.llliI(str2);
        }
        return Tasks.forResult(str2);
    }

    public static synchronized FirebaseMessaging LlLI1() {
        return getInstance(com.google.firebase.lLi1LL.m6748lIiI());
    }

    @NonNull
    @Keep
    public static synchronized FirebaseMessaging getInstance(@NonNull com.google.firebase.lLi1LL lli1ll) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) lli1ll.m6756il(FirebaseMessaging.class);
        Preconditions.checkNotNull(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static synchronized lLi1LL m6767llL1ii(Context context) {
        try {
            if (f7554lIiI == null) {
                f7554lIiI = new lLi1LL(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7554lIiI;
    }

    public final void I11L() {
        IIiI.I1I(this.f27191ILil);
        LLL.m13109lLi1LL(this.f27191ILil, this.f27188I1I, LL1IL());
        if (LL1IL()) {
            m6778lL();
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m6770ILl(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f27187Lil == null) {
                    f27187Lil = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("TAG"));
                }
                f27187Lil.schedule(runnable, j, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean LL1IL() {
        IIiI.I1I(this.f27191ILil);
        if (!IIiI.m13081IL(this.f27191ILil)) {
            return false;
        }
        if (this.f27189IL1Iii.m6756il(lIlii.class) != null) {
            return true;
        }
        return ILil.IL1Iii() && f7552ILl != null;
    }

    public Context Lil() {
        return this.f27191ILil;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public Task m6772L1l(final String str) {
        return this.f7556IiL.onSuccessTask(new SuccessContinuation() { // from class: liIi.L11丨丨丨1
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return ((LlLiLL) obj).iIlLiL(str);
            }
        });
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m6773LlLLL(boolean z) {
        this.f27192Ilil.Ilil(z);
    }

    public Task iIi1() {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f7559lLi1LL.execute(new Runnable() { // from class: liIi.丨丨丨1丨
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.I1I(this.f17101ill, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    public lLi1LL.IL1Iii iIlLiL() {
        return m6767llL1ii(this.f27191ILil).m6823IL(m6777lIlii(), LIll.I1I(this.f27189IL1Iii));
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public boolean m6774l1IIi1(lLi1LL.IL1Iii iL1Iii) {
        return iL1Iii == null || iL1Iii.ILil(this.f7557L11I.IL1Iii());
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final String m6777lIlii() {
        return "[DEFAULT]".equals(this.f27189IL1Iii.Lil()) ? "" : this.f27189IL1Iii.m6755llL1ii();
    }

    public final void llliI(String str) {
        if ("[DEFAULT]".equals(this.f27189IL1Iii.Lil())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                this.f27189IL1Iii.Lil();
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra(BidResponsed.KEY_TOKEN, str);
            new LlLI1(this.f27191ILil).m13113iILLL1(intent);
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m6778lL() {
        this.f27188I1I.Ilil().addOnSuccessListener(this.f7559lLi1LL, new OnSuccessListener() { // from class: liIi.L丨lLLL
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                FirebaseMessaging.m6766iILLL1(this.f31250IL1Iii, (CloudMessage) obj);
            }
        });
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public boolean m6779l() {
        return this.f27192Ilil.I1I();
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public Task m6780(final String str) {
        return this.f7556IiL.onSuccessTask(new SuccessContinuation() { // from class: liIi.LL1IL
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return ((LlLiLL) obj).m13123llL1ii(str);
            }
        });
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean m67821() {
        return this.f7557L11I.m13105iILLL1();
    }

    public static /* synthetic */ void I1I(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource) {
        firebaseMessaging.getClass();
        try {
            taskCompletionSource.setResult(firebaseMessaging.m6775lIiI());
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    public static /* synthetic */ void ILil(FirebaseMessaging firebaseMessaging) {
        if (firebaseMessaging.m6779l()) {
            firebaseMessaging.m6781LLlI1();
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static /* synthetic */ void m6765L11I(FirebaseMessaging firebaseMessaging, LlLiLL llLiLL) {
        if (firebaseMessaging.m6779l()) {
            llLiLL.LlLI1();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ void m6766iILLL1(FirebaseMessaging firebaseMessaging, CloudMessage cloudMessage) {
        firebaseMessaging.getClass();
        if (cloudMessage != null) {
            ILil.m6818l(cloudMessage.getIntent());
            firebaseMessaging.m6778lL();
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public String m6775lIiI() throws IOException {
        final lLi1LL.IL1Iii iL1IiiIIlLiL = iIlLiL();
        if (!m6774l1IIi1(iL1IiiIIlLiL)) {
            return iL1IiiIIlLiL.f27208IL1Iii;
        }
        final String strI1I = LIll.I1I(this.f27189IL1Iii);
        try {
            return (String) Tasks.await(this.f7555IL.ILil(strI1I, new IL.IL1Iii() { // from class: liIi.lI丨II
                @Override // com.google.firebase.messaging.IL.IL1Iii
                public final Task start() {
                    FirebaseMessaging firebaseMessaging = this.f31272IL1Iii;
                    return firebaseMessaging.f27188I1I.m13145lLi1LL().onSuccessTask(firebaseMessaging.f7558iILLL1, new SuccessContinuation() { // from class: liIi.I11li1
                        @Override // com.google.android.gms.tasks.SuccessContinuation
                        public final Task then(Object obj) {
                            return FirebaseMessaging.IL1Iii(this.f31204IL1Iii, str, iL1Iii, (String) obj);
                        }
                    });
                }
            }));
        } catch (InterruptedException | ExecutionException e) {
            throw new IOException(e);
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m6781LLlI1() {
        if (m6774l1IIi1(iIlLiL())) {
            m6771L111();
        }
    }

    public FirebaseMessaging(com.google.firebase.lLi1LL lli1ll, p145l1iII.IL1Iii iL1Iii, Ilii.I1I i1i, Ilii.I1I i1i2, IiL iiL, Ilii.I1I i1i3, LLL1.IL il2, LIll lIll) {
        this(lli1ll, iL1Iii, i1i3, il2, lIll, new l1IIi1(lli1ll, lIll, i1i, i1i2, iiL), llL1ii.m13149lLi1LL(), llL1ii.I1I(), llL1ii.ILil());
    }

    public FirebaseMessaging(com.google.firebase.lLi1LL lli1ll, p145l1iII.IL1Iii iL1Iii, Ilii.I1I i1i, LLL1.IL il2, LIll lIll, l1IIi1 l1iii1, Executor executor, Executor executor2, Executor executor3) {
        this.f7560il = false;
        f7552ILl = i1i;
        this.f27189IL1Iii = lli1ll;
        this.f27192Ilil = new IL1Iii(il2);
        Context contextM6751Ll1 = lli1ll.m6751Ll1();
        this.f27191ILil = contextM6751Ll1;
        iIi1 iii1 = new iIi1();
        this.f27190ILL = iii1;
        this.f7557L11I = lIll;
        this.f27188I1I = l1iii1;
        this.f7555IL = new IL(executor);
        this.f7559lLi1LL = executor2;
        this.f7558iILLL1 = executor3;
        Context contextM6751Ll12 = lli1ll.m6751Ll1();
        if (contextM6751Ll12 instanceof Application) {
            ((Application) contextM6751Ll12).registerActivityLifecycleCallbacks(iii1);
        } else {
            Objects.toString(contextM6751Ll12);
        }
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(new IL1Iii.InterfaceC1091IL1Iii() { // from class: liIi.丨lL
            });
        }
        executor2.execute(new Runnable() { // from class: liIi.I11L
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.ILil(this.f17040ill);
            }
        });
        Task taskM13115lLi1LL = LlLiLL.m13115lLi1LL(this, lIll, l1iii1, contextM6751Ll1, llL1ii.m13148iILLL1());
        this.f7556IiL = taskM13115lLi1LL;
        taskM13115lLi1LL.addOnSuccessListener(executor2, new OnSuccessListener() { // from class: liIi.llliI
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                FirebaseMessaging.m6765L11I(this.f31276IL1Iii, (LlLiLL) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: liIi.丨l丨
            @Override // java.lang.Runnable
            public final void run() {
                this.f17100ill.I11L();
            }
        });
    }
}
