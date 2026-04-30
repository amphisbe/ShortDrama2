package com.smartdigimkt.y3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.smartdigimkt.p4.f0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class d {
    private final Context a;
    private final c b;
    private final BroadcastReceiver c;
    com.smartdigimkt.y3.c d;

    public interface c {
        void a(com.smartdigimkt.y3.c cVar);
    }

    public final class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!isInitialStickyBroadcast()) {
                com.smartdigimkt.y3.c cVarA = com.smartdigimkt.y3.c.a(intent);
                if (!cVarA.equals(d.this.d)) {
                    d dVar = d.this;
                    dVar.d = cVarA;
                    dVar.b.a(cVarA);
                }
            }
        }
    }

    public com.smartdigimkt.y3.c a() {
        BroadcastReceiver broadcastReceiver = this.c;
        com.smartdigimkt.y3.c cVarA = com.smartdigimkt.y3.c.a(broadcastReceiver == null ? null : this.a.registerReceiver(broadcastReceiver, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
        this.d = cVarA;
        return cVarA;
    }

    public void b() {
        BroadcastReceiver broadcastReceiver = this.c;
        if (broadcastReceiver != null) {
            this.a.unregisterReceiver(broadcastReceiver);
        }
    }

    public d(Context context, c cVar) {
        this.a = (Context) com.smartdigimkt.p4.a.a(context);
        this.b = (c) com.smartdigimkt.p4.a.a(cVar);
        this.c = f0.a >= 21 ? new b() : null;
    }
}
