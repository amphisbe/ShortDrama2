package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.IiL;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.firebase.messaging.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class IiL implements ServiceConnection {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public iILLL1 f7563IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ScheduledExecutorService f7564L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final Queue f7565LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Context f7566ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f7567lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Intent f7568;

    /* JADX INFO: renamed from: com.google.firebase.messaging.I丨iL$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Intent f27202IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final TaskCompletionSource f27203ILil = new TaskCompletionSource();

        public static /* synthetic */ void ILil(IL1Iii iL1Iii) {
            iL1Iii.f27202IL1Iii.getAction();
            iL1Iii.m6822IL();
        }

        public void I1I(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: liIi.L1iI1
                @Override // java.lang.Runnable
                public final void run() {
                    IiL.IL1Iii.ILil(this.f17061ill);
                }
            }, 20L, TimeUnit.SECONDS);
            Ilil().addOnCompleteListener(scheduledExecutorService, new OnCompleteListener() { // from class: liIi.lL
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    scheduledFutureSchedule.cancel(false);
                }
            });
        }

        public Task Ilil() {
            return this.f27203ILil.getTask();
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m6822IL() {
            this.f27203ILil.trySetResult(null);
        }

        public IL1Iii(Intent intent) {
            this.f27202IL1Iii = intent;
        }
    }

    public IiL(Context context, String str) {
        this(context, str, IL1Iii());
    }

    public final synchronized void I1I() {
        try {
            Log.isLoggable("FirebaseMessaging", 3);
            while (!this.f7565LlIl.isEmpty()) {
                Log.isLoggable("FirebaseMessaging", 3);
                iILLL1 iilll1 = this.f7563IIiI;
                if (iilll1 == null || !iilll1.isBinderAlive()) {
                    Ilil();
                    return;
                } else {
                    Log.isLoggable("FirebaseMessaging", 3);
                    this.f7563IIiI.ILil((IL1Iii) this.f7565LlIl.poll());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized Task m6821IL(Intent intent) {
        IL1Iii iL1Iii;
        Log.isLoggable("FirebaseMessaging", 3);
        iL1Iii = new IL1Iii(intent);
        iL1Iii.I1I(this.f7564L11);
        this.f7565LlIl.add(iL1Iii);
        I1I();
        return iL1Iii.Ilil();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Objects.toString(componentName);
            }
            this.f7567lliiI1 = false;
            if (iBinder instanceof iILLL1) {
                this.f7563IIiI = (iILLL1) iBinder;
                I1I();
            } else {
                Objects.toString(iBinder);
                ILil();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public IiL(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f7565LlIl = new ArrayDeque();
        this.f7567lliiI1 = false;
        Context applicationContext = context.getApplicationContext();
        this.f7566ill = applicationContext;
        this.f7568 = new Intent(str).setPackage(applicationContext.getPackageName());
        this.f7564L11 = scheduledExecutorService;
    }

    public static ScheduledThreadPoolExecutor IL1Iii() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        return scheduledThreadPoolExecutor;
    }

    public final void ILil() {
        while (!this.f7565LlIl.isEmpty()) {
            ((IL1Iii) this.f7565LlIl.poll()).m6822IL();
        }
    }

    public final void Ilil() {
        Log.isLoggable("FirebaseMessaging", 3);
        if (this.f7567lliiI1) {
            return;
        }
        this.f7567lliiI1 = true;
        try {
            if (ConnectionTracker.getInstance().bindService(this.f7566ill, this.f7568, this, 65)) {
                return;
            }
        } catch (SecurityException unused) {
        }
        this.f7567lliiI1 = false;
        ILil();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Objects.toString(componentName);
        }
        I1I();
    }
}
