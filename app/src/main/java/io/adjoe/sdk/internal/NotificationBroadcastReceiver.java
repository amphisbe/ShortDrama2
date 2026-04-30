package io.adjoe.sdk.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.safedk.android.utils.Logger;
import io.adjoe.core.net.k0;
import io.adjoe.sdk.Playtime;
import java.util.HashMap;
import p034Il.iIlL1;
import p034Il.l1IIi1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class NotificationBroadcastReceiver extends BroadcastReceiver {
    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public final void IL1Iii(Context context, Intent intent) {
        if (intent.hasExtra("adjoe_user_event")) {
            String stringExtra = intent.getStringExtra("adjoe_user_event");
            HashMap map = new HashMap();
            if (intent.hasExtra("app_id")) {
                map.put("app_id", intent.getStringExtra("app_id"));
            }
            try {
                C3402ILl.Ilil().ILil(context, new p139il1Li.LL1IL(stringExtra, k0.a, new HashMap(), map, null));
            } catch (Exception e) {
                iIlL1.m1231il(Playtime.TAG, "Error while posting user event", e);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            l1IIi1.IL1Iii();
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
        }
        try {
            if (intent.hasExtra("adjoe_action") && "open_app".equals(intent.getStringExtra("adjoe_action"))) {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, context.getPackageManager().getLaunchIntentForPackage(intent.getStringExtra("app_id")));
            }
            IL1Iii(context, intent);
        } catch (Exception e2) {
            iIlL1.m1230lLi1LL("Pokemon", e2);
        }
    }
}
