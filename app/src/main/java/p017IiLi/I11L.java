package p017IiLi;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p086firebaseauthapi.zzadg;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class I11L extends BroadcastReceiver {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ iIlLiL f21450I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final WeakReference f21451IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final TaskCompletionSource f21452ILil;

    public I11L(iIlLiL iillil, Activity activity, TaskCompletionSource taskCompletionSource) {
        this.f21450I1I = iillil;
        this.f21451IL1Iii = new WeakReference(activity);
        this.f21452ILil = taskCompletionSource;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (((Activity) this.f21451IL1Iii.get()) == null) {
            this.f21452ILil.setException(zzadg.zza(new Status(17499, "Activity that started the web operation is no longer alive; see logcat for details")));
            iIlLiL.m465IL(context);
            return;
        }
        if (intent.hasExtra("com.google.firebase.auth.internal.OPERATION")) {
            String stringExtra = intent.getStringExtra("com.google.firebase.auth.internal.OPERATION");
            if ("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA".equals(stringExtra)) {
                iIlLiL.ILil(this.f21450I1I, intent, this.f21452ILil, context);
                return;
            }
            this.f21452ILil.setException(zzadg.zza(AbstractC1170Lil.IL1Iii("WEB_CONTEXT_CANCELED:Unknown operation received (" + stringExtra + ")")));
            return;
        }
        if (lliiI1.m467IL(intent)) {
            this.f21452ILil.setException(zzadg.zza(lliiI1.IL1Iii(intent)));
            iIlLiL.m465IL(context);
        } else if (intent.hasExtra("com.google.firebase.auth.internal.EXTRA_CANCELED")) {
            this.f21452ILil.setException(zzadg.zza(AbstractC1170Lil.IL1Iii("WEB_CONTEXT_CANCELED")));
            iIlLiL.m465IL(context);
        }
    }
}
