package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import L1li1.lL;
import L1li1.llL1ii;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.facebook.bolts.AppLinks;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static /* synthetic */ void IL1Iii() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter(AppLinks.KEY_NAME_EXTRAS);
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        lL.m1675lLi1LL(context);
        llL1ii.IL1Iii iL1IiiMo1667IL = llL1ii.IL1Iii().ILil(queryParameter).mo1667IL(p069LllI11.IL1Iii.ILil(iIntValue));
        if (queryParameter2 != null) {
            iL1IiiMo1667IL.I1I(Base64.decode(queryParameter2, 0));
        }
        lL.I1I().Ilil().m15621lIiI(iL1IiiMo1667IL.IL1Iii(), i, new Runnable() { // from class: 丨IL1i丨LI.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                AlarmManagerSchedulerBroadcastReceiver.IL1Iii();
            }
        });
    }
}
