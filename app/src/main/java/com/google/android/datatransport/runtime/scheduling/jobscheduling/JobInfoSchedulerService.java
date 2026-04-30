package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import L1li1.lL;
import L1li1.llL1ii;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import com.facebook.bolts.AppLinks;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@RequiresApi(api = 21)
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString(AppLinks.KEY_NAME_EXTRAS);
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        lL.m1675lLi1LL(getApplicationContext());
        llL1ii.IL1Iii iL1IiiMo1667IL = llL1ii.IL1Iii().ILil(string).mo1667IL(p069LllI11.IL1Iii.ILil(i));
        if (string2 != null) {
            iL1IiiMo1667IL.I1I(Base64.decode(string2, 0));
        }
        lL.I1I().Ilil().m15621lIiI(iL1IiiMo1667IL.IL1Iii(), i2, new Runnable() { // from class: 丨IL1i丨LI.I1I
            @Override // java.lang.Runnable
            public final void run() {
                this.f19223ill.jobFinished(jobParameters, false);
            }
        });
        return true;
    }
}
