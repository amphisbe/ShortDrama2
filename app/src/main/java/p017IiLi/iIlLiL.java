package p017IiLi;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class iIlLiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static iIlLiL f21497I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public boolean f21498IL1Iii = false;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public BroadcastReceiver f21499ILil;

    public static iIlLiL IL1Iii() {
        if (f21497I1I == null) {
            f21497I1I = new iIlLiL();
        }
        return f21497I1I;
    }

    public static /* synthetic */ void ILil(iIlLiL iillil, Intent intent, TaskCompletionSource taskCompletionSource, Context context) {
        taskCompletionSource.setResult(intent.getStringExtra("com.google.firebase.auth.internal.RECAPTCHA_TOKEN"));
        m465IL(context);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m465IL(Context context) {
        iIlLiL iillil = f21497I1I;
        iillil.f21498IL1Iii = false;
        if (iillil.f21499ILil != null) {
            LocalBroadcastManager.getInstance(context).unregisterReceiver(f21497I1I.f21499ILil);
        }
        f21497I1I.f21499ILil = null;
    }

    public final void I1I(Activity activity, BroadcastReceiver broadcastReceiver) {
        this.f21499ILil = broadcastReceiver;
        LocalBroadcastManager.getInstance(activity).registerReceiver(broadcastReceiver, new IntentFilter("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT"));
    }

    public final boolean Ilil(Activity activity, TaskCompletionSource taskCompletionSource) {
        if (this.f21498IL1Iii) {
            return false;
        }
        I1I(activity, new I11L(this, activity, taskCompletionSource));
        this.f21498IL1Iii = true;
        return true;
    }
}
