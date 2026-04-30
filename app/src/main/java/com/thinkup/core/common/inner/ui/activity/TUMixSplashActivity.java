package com.thinkup.core.common.inner.ui.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.safedk.android.utils.Logger;
import com.thinkup.core.basead.m.o;
import com.thinkup.core.common.inner.ui.BaseATActivity;
import com.thinkup.core.common.mn.om.o.o;
import com.thinkup.core.common.n.o0n;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class TUMixSplashActivity extends BaseATActivity {
    private String n0;
    private FrameLayout no;

    public static void m(Activity activity, o oVar) {
        if (oVar == null) {
            return;
        }
        Context contextOn = o0n.m().on();
        if (activity != null && !activity.isFinishing()) {
            contextOn = activity;
        }
        Intent intent = new Intent(contextOn, (Class<?>) TUMixSplashActivity.class);
        intent.putExtra("extra_event_id", oVar.o0);
        if (!(contextOn instanceof Activity)) {
            intent.addFlags(268435456);
        }
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(contextOn, intent);
        if (activity == null || activity.isFinishing()) {
            return;
        }
        activity.overridePendingTransition(0, 0);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.thinkup.core.common.inner.ui.BaseATActivity
    public final void o(Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(this);
        this.no = frameLayout;
        setContentView(frameLayout);
        try {
            this.n0 = getIntent().getStringExtra("extra_event_id");
            o.InterfaceC0934o interfaceC0934oN = com.thinkup.core.common.inner.mixad.o.o().n(this.n0);
            if (interfaceC0934oN != null) {
                interfaceC0934oN.o(this, this.no);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.core.common.inner.ui.BaseATActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    private void o() {
        this.n0 = getIntent().getStringExtra("extra_event_id");
    }

    private void m() {
        o.InterfaceC0934o interfaceC0934oN = com.thinkup.core.common.inner.mixad.o.o().n(this.n0);
        if (interfaceC0934oN != null) {
            interfaceC0934oN.o(this, this.no);
        }
    }
}
