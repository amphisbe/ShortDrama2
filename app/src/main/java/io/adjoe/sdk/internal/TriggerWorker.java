package io.adjoe.sdk.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.work.BackoffPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import io.adjoe.sdk.Playtime;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import p034Il.IIiI;
import p034Il.i1I1I1l;
import p034Il.iIlL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class TriggerWorker extends Worker {
    public TriggerWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public final ListenableWorker.Result doWork() {
        boolean z;
        Context applicationContext = getApplicationContext();
        boolean zM10821lIIiIlL = I11L.m10821lIIiIlL(applicationContext);
        llI lliIL1Iii = llI.f30634ILil.IL1Iii(applicationContext);
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) lliIL1Iii.m10913IL("i", Boolean.class, bool)).booleanValue();
        boolean zM10830i11LL = I11L.m10830i11LL(applicationContext);
        if (((Boolean) lliIL1Iii.m10913IL(CmcdConfiguration.KEY_BUFFER_LENGTH, Boolean.class, bool)).booleanValue() && !C3403lIII.f30629ILil.IL1Iii(applicationContext).m109051().isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (zM10821lIIiIlL && zBooleanValue && (zM10830i11LL || z)) {
            if (!IIiI.ILil()) {
                iIlL1.I1I(Playtime.TAG, "WorkManager can only be triggered on main process");
            } else {
                try {
                    OneTimeWorkRequest.Builder builder = new OneTimeWorkRequest.Builder(ReadUploadWorker.class);
                    builder.setInitialDelay(20L, TimeUnit.SECONDS);
                    builder.setBackoffCriteria(BackoffPolicy.LINEAR, 10000L, TimeUnit.MILLISECONDS);
                    builder.addTag("ReadUploadWorker");
                    OneTimeWorkRequest oneTimeWorkRequestBuild = builder.build();
                    Intrinsics.checkNotNullExpressionValue(oneTimeWorkRequestBuild, "build(...)");
                    Intrinsics.checkNotNull(applicationContext);
                    WorkManager.getInstance(applicationContext).enqueue(oneTimeWorkRequestBuild);
                } catch (Exception e) {
                    iIlL1.m1226IiL(Playtime.TAG, "Unable to startRewardUsageWorker", e);
                }
            }
        }
        if (!zM10821lIIiIlL && zBooleanValue && (zM10830i11LL || z)) {
            i1I1I1l.ILil(applicationContext, ExistingWorkPolicy.KEEP);
        }
        return ListenableWorker.Result.success();
    }
}
