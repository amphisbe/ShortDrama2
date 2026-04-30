package p034Il;

import android.content.Context;
import androidx.work.BackoffPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.internal.C1069;
import io.adjoe.sdk.internal.IdleDeviceWorker;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I丨l.i丨1I1I1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class i1I1I1l {
    public static final void ILil(Context context, ExistingWorkPolicy existingWorkPolicy) {
        if (!IIiI.ILil()) {
            iIlL1.I1I(Playtime.TAG, "WorkManager can only be triggered on main process");
            return;
        }
        try {
            OneTimeWorkRequest.Builder builder = new OneTimeWorkRequest.Builder(IdleDeviceWorker.class);
            builder.setInitialDelay(1L, TimeUnit.MINUTES);
            builder.addTag("IdleDeviceWorker");
            builder.setBackoffCriteria(BackoffPolicy.LINEAR, 30L, TimeUnit.SECONDS);
            OneTimeWorkRequest oneTimeWorkRequestBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(oneTimeWorkRequestBuild, "build(...)");
            Intrinsics.checkNotNull(context);
            WorkManager workManager = WorkManager.getInstance(context);
            Intrinsics.checkNotNull(existingWorkPolicy);
            workManager.enqueueUniqueWork("IdleDeviceWorker", existingWorkPolicy, oneTimeWorkRequestBuild);
        } catch (Exception e) {
            iIlL1.m1226IiL(Playtime.TAG, "Unable to startIdleDeviceWorker", e);
        }
    }

    public static final void IL1Iii(Context context) {
        if (!IIiI.ILil()) {
            iIlL1.I1I(Playtime.TAG, "WorkManager can only be triggered on main process");
            return;
        }
        try {
            if (C1069.f30665IL1Iii.m10960iILLL1()) {
                Intrinsics.checkNotNull(context);
                WorkManager.getInstance(context).pruneWork();
            }
            iIlL1.m1228L11I(Playtime.TAG, "WorkManager clean-up done");
        } catch (Exception e) {
            iIlL1.m1226IiL(Playtime.TAG, "Unable to clean up", e);
        }
    }
}
