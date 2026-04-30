package com.google.firebase.messaging;

import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.IL;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.firebase.messaging.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Executor f27200IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f27201ILil = new ArrayMap();

    /* JADX INFO: renamed from: com.google.firebase.messaging.I丨L$IL1Iii */
    public interface IL1Iii {
        Task<String> start();
    }

    public static /* synthetic */ Task IL1Iii(IL il2, String str, Task task) {
        synchronized (il2) {
            il2.f27201ILil.remove(str);
        }
        return task;
    }

    public synchronized Task ILil(final String str, IL1Iii iL1Iii) {
        Task task = (Task) this.f27201ILil.get(str);
        if (task != null) {
            Log.isLoggable("FirebaseMessaging", 3);
            return task;
        }
        Log.isLoggable("FirebaseMessaging", 3);
        Task<TContinuationResult> taskContinueWithTask = iL1Iii.start().continueWithTask(this.f27200IL1Iii, new Continuation() { // from class: liIi.I1L丨11L
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return IL.IL1Iii(this.f31206IL1Iii, str, task2);
            }
        });
        this.f27201ILil.put(str, taskContinueWithTask);
        return taskContinueWithTask;
    }

    public IL(Executor executor) {
        this.f27200IL1Iii = executor;
    }
}
