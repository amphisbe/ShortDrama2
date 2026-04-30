package com.google.firebase.crashlytics.internal.concurrency;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.concurrency.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class lLi1LL implements Executor {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExecutorService f7332ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Object f7333 = new Object();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Task f7331L11 = Tasks.forResult(null);

    public ExecutorService I1I() {
        return this.f7332ill;
    }

    public Task Ilil(final Callable callable) {
        Task taskContinueWithTask;
        synchronized (this.f7333) {
            taskContinueWithTask = this.f7331L11.continueWithTask(this.f7332ill, new Continuation() { // from class: com.google.firebase.crashlytics.internal.concurrency.I1I
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return lLi1LL.ILil(callable, task);
                }
            });
            this.f7331L11 = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Task m6541IL(final Runnable runnable) {
        Task taskContinueWithTask;
        synchronized (this.f7333) {
            taskContinueWithTask = this.f7331L11.continueWithTask(this.f7332ill, new Continuation() { // from class: com.google.firebase.crashlytics.internal.concurrency.I丨L
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return lLi1LL.IL1Iii(runnable, task);
                }
            });
            this.f7331L11 = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f7332ill.execute(runnable);
    }

    public lLi1LL(ExecutorService executorService) {
        this.f7332ill = executorService;
    }

    public static /* synthetic */ Task IL1Iii(Runnable runnable, Task task) {
        runnable.run();
        return Tasks.forResult(null);
    }

    public static /* synthetic */ Task ILil(Callable callable, Task task) {
        return (Task) callable.call();
    }
}
