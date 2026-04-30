package com.applovin.impl;

import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.b3;
import com.applovin.impl.d;
import com.applovin.impl.d3;
import com.applovin.impl.p2;
import com.applovin.mediation.MaxDebuggerMultiAdActivity;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class c3 extends k3 {
    private d3 a;
    private ListView b;

    public class a implements p2.a {
        final /* synthetic */ b3 a;

        /* JADX INFO: renamed from: com.applovin.impl.c3$a$a, reason: collision with other inner class name */
        public class C0146a implements d.b {
            public C0146a() {
            }

            @Override // com.applovin.impl.d.b
            public void a(MaxDebuggerMultiAdActivity maxDebuggerMultiAdActivity) {
                maxDebuggerMultiAdActivity.initialize(a.this.a);
            }
        }

        public a(b3 b3Var) {
            this.a = b3Var;
        }

        @Override // com.applovin.impl.p2.a
        public void a(i2 i2Var, o2 o2Var) {
            if (i2Var.b() == d3.a.TEST_ADS.ordinal()) {
                com.applovin.impl.sdk.k kVarO = this.a.o();
                b3.b bVarY = this.a.y();
                if (c3.this.a.a(i2Var)) {
                    if (b3.b.READY == bVarY) {
                        d.a(c3.this, MaxDebuggerMultiAdActivity.class, kVarO.e(), new C0146a());
                        return;
                    } else if (b3.b.DISABLED == bVarY) {
                        kVarO.t0().a();
                        k7.a(o2Var.c(), o2Var.b(), c3.this);
                        return;
                    } else {
                        k7.a(o2Var.c(), o2Var.b(), c3.this);
                        return;
                    }
                }
                k7.a(o2Var.c(), o2Var.b(), c3.this);
                return;
            }
            k7.a(o2Var.c(), o2Var.b(), c3.this);
        }
    }

    @Override // com.applovin.impl.k3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(com.safedk.android.utils.h.a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.k3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(R.id.listView);
        this.b = listView;
        listView.setAdapter((ListAdapter) this.a);
    }

    @Override // com.applovin.impl.k3
    public com.applovin.impl.sdk.k getSdk() {
        d3 d3Var = this.a;
        if (d3Var != null) {
            return d3Var.h().o();
        }
        return null;
    }

    public c3() {
        this.communicatorTopics.add("adapter_initialization_status");
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    public void initialize(b3 b3Var) {
        setTitle(b3Var.g());
        d3 d3Var = new d3(b3Var, this);
        this.a = d3Var;
        d3Var.a(new a(b3Var));
    }

    @Override // com.applovin.impl.k3, com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if (this.a.h().b().equals(appLovinCommunicatorMessage.getMessageData().getString("adapter_class", ""))) {
            this.a.k();
            this.a.c();
        }
    }
}
