package com.jeremyliao.liveeventbus.ipc.receiver;

import ILIIiI.L11I;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p2691lIii.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class LebIpcReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("intent.action.ACTION_LEB_IPC".equals(intent.getAction())) {
            try {
                String stringExtra = intent.getStringExtra("leb_ipc_key");
                Object objIL1Iii = L11I.ILil().IL1Iii(intent);
                if (stringExtra != null && objIL1Iii != null) {
                    IL1Iii.IL1Iii(stringExtra).I1I(objIL1Iii);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
