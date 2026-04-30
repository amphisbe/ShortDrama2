package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityDialogRequest;
import java.util.ArrayList;
import p019IlILil.AbstractC1199il;
import p019IlILil.C1;
import p019IlILil.ILLIi;
import p019IlILil.L11;
import p019IlILil.L1l;
import p019IlILil.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class ar {

    @Nullable
    @VisibleForTesting
    final iILLL1 a;
    private final L11 b;
    private final String c;
    private final Context d;
    private final ay e;
    private final t f;

    @VisibleForTesting
    public final Task b(Activity activity, Bundle bundle) {
        iILLL1 iilll1 = this.a;
        if (iilll1 == null) {
            return Tasks.forException(new IntegrityServiceException(-2, false, null));
        }
        int i = bundle.getInt("dialog.intent.type");
        this.b.m994IL("requestAndShowDialog(%s, %s)", this.c, Integer.valueOf(i));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        iilll1.I11li1(new ao(this, taskCompletionSource, bundle, activity, taskCompletionSource, i), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task d(IntegrityDialogRequest integrityDialogRequest) {
        if (!integrityDialogRequest.integrityResponse().c(integrityDialogRequest.typeCode())) {
            return Tasks.forResult(0);
        }
        integrityDialogRequest.integrityResponse().b(true);
        this.b.IL1Iii("checkAndShowDialog(%s)", Integer.valueOf(integrityDialogRequest.typeCode()));
        Activity activity = integrityDialogRequest.activity();
        Bundle bundle = new Bundle();
        bundle.putInt("dialog.intent.type", integrityDialogRequest.typeCode());
        bundle.putString("package.name", this.c);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 6);
        bundle.putInt("playcore.integrity.version.patch", 0);
        IntegrityDialogRequest.IntegrityResponse integrityResponse = integrityDialogRequest.integrityResponse();
        if (integrityResponse instanceof IntegrityDialogRequest.IntegrityResponse.TokenResponse) {
            IntegrityTokenResponse integrityTokenResponseA = ((IntegrityDialogRequest.IntegrityResponse.TokenResponse) integrityResponse).a();
            if (integrityTokenResponseA instanceof av) {
                bundle.putLong("request.token.sid", ((av) integrityTokenResponseA).a());
            }
        }
        IntegrityDialogRequest.IntegrityResponse integrityResponse2 = integrityDialogRequest.integrityResponse();
        if (integrityResponse2 instanceof IntegrityDialogRequest.IntegrityResponse.ExceptionDetails) {
            bundle.putInt("error.to.remediate", ((IntegrityDialogRequest.IntegrityResponse.ExceptionDetails) integrityResponse2).a().getErrorCode());
        }
        return b(activity, bundle);
    }

    public static /* bridge */ /* synthetic */ Bundle a(ar arVar, byte[] bArr, Long l) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", arVar.c);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 6);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l != null) {
            bundle.putLong("cloud.prj", l.longValue());
        }
        ArrayList arrayList = new ArrayList();
        C1.ILil(3, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(C1.IL1Iii(arrayList)));
        return bundle;
    }

    public final Task c(IntegrityTokenRequest integrityTokenRequest) {
        if (this.a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, false, null));
        }
        if (AbstractC1199il.IL1Iii(this.d) < 82380000) {
            return Tasks.forException(new IntegrityServiceException(-14, false, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(integrityTokenRequest.nonce(), 10);
            Long lCloudProjectNumber = integrityTokenRequest.cloudProjectNumber();
            this.b.m994IL("requestIntegrityToken(%s)", integrityTokenRequest);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.a.I11li1(new an(this, taskCompletionSource, bArrDecode, lCloudProjectNumber, taskCompletionSource, integrityTokenRequest), taskCompletionSource);
            return taskCompletionSource.getTask();
        } catch (IllegalArgumentException e) {
            return Tasks.forException(new IntegrityServiceException(-13, false, e));
        }
    }

    public ar(Context context, L11 l112, ay ayVar, t tVar) {
        this.c = context.getPackageName();
        this.b = l112;
        this.e = ayVar;
        this.f = tVar;
        this.d = context;
        if (!AbstractC1199il.ILil(context)) {
            l112.ILil("Phonesky is not installed.", new Object[0]);
            this.a = null;
        } else {
            this.a = new iILLL1(context, l112, "IntegrityService", as.a, new ILLIi() { // from class: com.google.android.play.core.integrity.am
                @Override // p019IlILil.ILLIi
                public final Object a(IBinder iBinder) {
                    return L1l.m998Ll1(iBinder);
                }
            }, null);
        }
    }
}
