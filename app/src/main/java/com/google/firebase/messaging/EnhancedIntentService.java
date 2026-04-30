package com.google.firebase.messaging;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.CallSuper;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.EnhancedIntentService;
import com.google.firebase.messaging.iILLL1;
import java.util.concurrent.ExecutorService;
import liIi.iILilI;
import liIi.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class EnhancedIntentService extends Service {

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f7549LlIl;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Binder f7551;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExecutorService f7550ill = llL1ii.m13147IL();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Object f7548L11 = new Object();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f7547IIiI = 0;

    public class IL1Iii implements iILLL1.IL1Iii {
        public IL1Iii() {
        }

        @Override // com.google.firebase.messaging.iILLL1.IL1Iii
        public Task IL1Iii(Intent intent) {
            return EnhancedIntentService.this.m6761lLi1LL(intent);
        }
    }

    public Intent Ilil(Intent intent) {
        return intent;
    }

    public abstract void handleIntent(Intent intent);

    public boolean handleIntentOnMainThread(Intent intent) {
        return false;
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            Log.isLoggable("EnhancedIntentService", 3);
            if (this.f7551 == null) {
                this.f7551 = new iILLL1(new IL1Iii());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f7551;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m6759IL(Intent intent) {
        if (intent != null) {
            iILilI.I1I(intent);
        }
        synchronized (this.f7548L11) {
            try {
                int i = this.f7547IIiI - 1;
                this.f7547IIiI = i;
                if (i == 0) {
                    m6760iILLL1(this.f7549LlIl);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Service
    @CallSuper
    public void onDestroy() {
        this.f7550ill.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i, int i2) {
        synchronized (this.f7548L11) {
            this.f7549LlIl = i2;
            this.f7547IIiI++;
        }
        Intent intentIlil = Ilil(intent);
        if (intentIlil == null) {
            m6759IL(intent);
            return 2;
        }
        Task taskM6761lLi1LL = m6761lLi1LL(intentIlil);
        if (taskM6761lLi1LL.isComplete()) {
            m6759IL(intent);
            return 2;
        }
        taskM6761lLi1LL.addOnCompleteListener(new androidx.credentials.IL1Iii(), new OnCompleteListener() { // from class: liIi.丨il
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f31280IL1Iii.m6759IL(intent);
            }
        });
        return 3;
    }

    public static /* synthetic */ void IL1Iii(EnhancedIntentService enhancedIntentService, Intent intent, TaskCompletionSource taskCompletionSource) {
        enhancedIntentService.getClass();
        try {
            enhancedIntentService.handleIntent(intent);
        } finally {
            taskCompletionSource.setResult(null);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m6760iILLL1(int i) {
        return stopSelfResult(i);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Task m6761lLi1LL(final Intent intent) {
        if (handleIntentOnMainThread(intent)) {
            return Tasks.forResult(null);
        }
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f7550ill.execute(new Runnable() { // from class: liIi.ILL
            @Override // java.lang.Runnable
            public final void run() {
                EnhancedIntentService.IL1Iii(this.f17042ill, intent, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }
}
