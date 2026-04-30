package com.google.android.play.core.integrity;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import com.safedk.android.utils.Logger;
import p019IlILil.AbstractBinderC1197ill;
import p019IlILil.L11;
import p019IlILil.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class ax extends AbstractBinderC1197ill {

    @VisibleForTesting
    final TaskCompletionSource a;

    @VisibleForTesting
    final iILLL1 b;
    private final L11 c = new L11("RequestDialogCallbackImpl");
    private final String d;
    private final t e;
    private final Activity f;

    public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    @Override // p019IlILil.InterfaceC0021
    public final void b(Bundle bundle) {
        iILLL1 iilll1 = this.b;
        TaskCompletionSource taskCompletionSource = this.a;
        iilll1.m1010lL(taskCompletionSource);
        String str = this.d;
        L11 l112 = this.c;
        l112.m994IL("onRequestDialog(%s)", str);
        ApiException apiExceptionA = this.e.a(bundle);
        if (apiExceptionA != null) {
            taskCompletionSource.trySetException(apiExceptionA);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("dialog.intent");
        if (pendingIntent == null) {
            l112.ILil("onRequestDialog(%s): got null dialog intent", str);
            taskCompletionSource.trySetResult(0);
            return;
        }
        Activity activity = this.f;
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", pendingIntent);
        intent.setFlags(536870912);
        intent.putExtra("result_receiver", new aw(this, iilll1.I1I()));
        l112.IL1Iii("Starting dialog intent...", new Object[0]);
        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, intent, 0);
    }

    public ax(Context context, t tVar, Activity activity, TaskCompletionSource taskCompletionSource, iILLL1 iilll1) {
        this.d = context.getPackageName();
        this.e = tVar;
        this.a = taskCompletionSource;
        this.f = activity;
        this.b = iilll1;
    }
}
