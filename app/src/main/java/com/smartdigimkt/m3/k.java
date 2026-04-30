package com.smartdigimkt.m3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.smartdigimkt.p6.c;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class k extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra;
        String stringExtra2;
        String action = intent.getAction();
        if (action != null) {
            stringExtra = intent.getStringExtra(c.C0835c.f);
            stringExtra2 = intent.getStringExtra(c.C0835c.g);
            switch (action) {
                case "at_offer_action_1":
                    l.a(context.getApplicationContext()).c(stringExtra, stringExtra2);
                    break;
                case "at_offer_action_2":
                    l.a(context.getApplicationContext()).b(stringExtra, stringExtra2);
                    break;
                case "at_offer_action_3":
                    l.a(context.getApplicationContext()).d(stringExtra, stringExtra2);
                    break;
                case "at_offer_action_4":
                    l.a(context.getApplicationContext()).e(stringExtra, stringExtra2);
                    break;
                case "at_offer_action_5":
                    l.a(context.getApplicationContext()).a(stringExtra, stringExtra2);
                    break;
            }
        }
    }
}
