package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import java.util.ArrayList;
import p019IlILil.C1;
import p019IlILil.ILLIi;
import p019IlILil.L11;
import p019IlILil.L111;
import p019IlILil.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class bs {

    @VisibleForTesting
    final iILLL1 a;
    private final L11 b;
    private final String c;
    private final TaskCompletionSource d;
    private final ay e;
    private final t f;

    public static /* bridge */ /* synthetic */ Bundle a(bs bsVar, StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest, long j, long j2, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", bsVar.c);
        bundle.putLong("cloud.prj", j);
        bundle.putString("nonce", standardIntegrityTokenRequest.requestHash());
        bundle.putLong("warm.up.sid", j2);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 6);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", i);
        bundle.putIntegerArrayList("request.verdict.opt.out", new ArrayList<>(standardIntegrityTokenRequest.verdictOptOut()));
        ArrayList arrayList = new ArrayList();
        C1.ILil(5, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(C1.IL1Iii(arrayList)));
        return bundle;
    }

    public static /* bridge */ /* synthetic */ Bundle b(bs bsVar, long j, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", bsVar.c);
        bundle.putLong("cloud.prj", j);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 6);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", i);
        ArrayList arrayList = new ArrayList();
        C1.ILil(4, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(C1.IL1Iii(arrayList)));
        return bundle;
    }

    public static /* bridge */ /* synthetic */ boolean l(bs bsVar, int i) {
        TaskCompletionSource taskCompletionSource = bsVar.d;
        if (taskCompletionSource.getTask().isSuccessful()) {
            return ((Integer) taskCompletionSource.getTask().getResult()).intValue() < (i == 0 ? 83420000 : 83830000);
        }
        return false;
    }

    public static /* bridge */ /* synthetic */ boolean m(bs bsVar) {
        TaskCompletionSource taskCompletionSource = bsVar.d;
        return taskCompletionSource.getTask().isSuccessful() && ((Integer) taskCompletionSource.getTask().getResult()).intValue() == 0;
    }

    @VisibleForTesting
    public final Task c(Activity activity, Bundle bundle) {
        int i = bundle.getInt("dialog.intent.type");
        this.b.m994IL("requestAndShowDialog(%s)", Integer.valueOf(i));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.a.I11li1(new bm(this, taskCompletionSource, bundle, activity, taskCompletionSource, i), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public bs(Context context, L11 l112, ay ayVar, t tVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d = taskCompletionSource;
        this.c = context.getPackageName();
        this.b = l112;
        this.e = ayVar;
        this.f = tVar;
        iILLL1 iilll1 = new iILLL1(context, l112, "ExpressIntegrityService", bt.a, new ILLIi() { // from class: com.google.android.play.core.integrity.bi
            @Override // p019IlILil.ILLIi
            public final Object a(IBinder iBinder) {
                return L111.m995Ll1(iBinder);
            }
        }, null);
        this.a = iilll1;
        iilll1.I1I().post(new bj(this, taskCompletionSource, context));
    }

    public final Task d(StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest, long j, long j2, int i) {
        this.b.m994IL("requestExpressIntegrityToken(%s)", Long.valueOf(j2));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.a.I11li1(new bl(this, taskCompletionSource, i, standardIntegrityTokenRequest, j, j2, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task e(StandardIntegrityManager.StandardIntegrityDialogRequest standardIntegrityDialogRequest) {
        if (!standardIntegrityDialogRequest.standardIntegrityResponse().b(standardIntegrityDialogRequest.typeCode())) {
            return Tasks.forResult(0);
        }
        standardIntegrityDialogRequest.standardIntegrityResponse().a(true);
        Activity activity = standardIntegrityDialogRequest.activity();
        Bundle bundle = new Bundle();
        bundle.putInt("dialog.intent.type", standardIntegrityDialogRequest.typeCode());
        bundle.putString("package.name", this.c);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 6);
        bundle.putInt("playcore.integrity.version.patch", 0);
        StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse standardIntegrityResponse = standardIntegrityDialogRequest.standardIntegrityResponse();
        if (standardIntegrityResponse instanceof StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse.TokenResponse) {
            StandardIntegrityManager.StandardIntegrityToken token = ((StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse.TokenResponse) standardIntegrityResponse).getToken();
            if (token instanceof bw) {
                bundle.putLong("request.token.sid", ((bw) token).a());
            }
        }
        StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse standardIntegrityResponse2 = standardIntegrityDialogRequest.standardIntegrityResponse();
        if (standardIntegrityResponse2 instanceof StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse.ExceptionDetails) {
            bundle.putInt("error.to.remediate", ((StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse.ExceptionDetails) standardIntegrityResponse2).getException().getErrorCode());
        }
        return c(activity, bundle);
    }

    public final Task f(long j, int i) {
        this.b.m994IL("warmUpIntegrityToken(%s)", Long.valueOf(j));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.a.I11li1(new bk(this, taskCompletionSource, i, j, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
