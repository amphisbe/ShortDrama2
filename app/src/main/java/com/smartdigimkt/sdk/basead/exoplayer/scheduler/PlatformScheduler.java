package com.smartdigimkt.sdk.basead.exoplayer.scheduler;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import com.smartdigimkt.i4.a;
import com.smartdigimkt.i4.c;
import com.smartdigimkt.p4.f0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class PlatformScheduler implements c {
    private static final String e = "PlatformScheduler";
    private static final String f = "service_action";
    private static final String g = "service_package";
    private static final String h = "requirements";
    private final int b;
    private final ComponentName c;
    private final JobScheduler d;

    public static final class PlatformSchedulerService extends JobService {
        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            return false;
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            PlatformScheduler.b("PlatformSchedulerService started");
            PersistableBundle extras = jobParameters.getExtras();
            if (!new a(extras.getInt("requirements")).d(this)) {
                PlatformScheduler.b("Requirements are not met");
                jobFinished(jobParameters, true);
                return false;
            }
            PlatformScheduler.b("Requirements are met");
            String string = extras.getString(PlatformScheduler.f);
            String string2 = extras.getString(PlatformScheduler.g);
            Intent intent = new Intent(string).setPackage(string2);
            PlatformScheduler.b("Starting service action: " + string + " package: " + string2);
            f0.a((Context) this, intent);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str) {
    }

    @Override // com.smartdigimkt.i4.c
    public boolean a(a aVar, String str, String str2) {
        int iSchedule = this.d.schedule(a(this.b, this.c, aVar, str2, str));
        b("Scheduling job: " + this.b + " result: " + iSchedule);
        return iSchedule == 1;
    }

    @Override // com.smartdigimkt.i4.c
    public boolean cancel() {
        b("Canceling job: " + this.b);
        this.d.cancel(this.b);
        return true;
    }

    public PlatformScheduler(Context context, int i) {
        this.b = i;
        this.c = new ComponentName(context, (Class<?>) PlatformSchedulerService.class);
        this.d = (JobScheduler) context.getSystemService("jobscheduler");
    }

    private static JobInfo a(int i, ComponentName componentName, a aVar, String str, String str2) {
        int i2;
        JobInfo.Builder builder = new JobInfo.Builder(i, componentName);
        int iA = aVar.a();
        if (iA == 0) {
            i2 = 0;
        } else if (iA != 1) {
            i2 = 2;
            if (iA != 2) {
                i2 = 3;
                if (iA != 3) {
                    i2 = 4;
                    if (iA == 4) {
                        if (f0.a < 26) {
                            throw new UnsupportedOperationException();
                        }
                    } else {
                        throw new UnsupportedOperationException();
                    }
                } else if (f0.a < 24) {
                    throw new UnsupportedOperationException();
                }
            }
        } else {
            i2 = 1;
        }
        builder.setRequiredNetworkType(i2);
        builder.setRequiresDeviceIdle(aVar.d());
        builder.setRequiresCharging(aVar.c());
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(f, str);
        persistableBundle.putString(g, str2);
        persistableBundle.putInt("requirements", aVar.b());
        builder.setExtras(persistableBundle);
        return builder.build();
    }
}
