package p201IL1iLI;

import L1li1.llL1ii;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.facebook.bolts.AppLinks;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.zip.Adler32;
import p256li1Ii1i.IL;
import p260llI11I.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILil implements lL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final SchedulerConfig f33058I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f33059IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL f33060ILil;

    @Override // p201IL1iLI.lL
    public void IL1Iii(llL1ii lll1ii, int i, boolean z) {
        ComponentName componentName = new ComponentName(this.f33059IL1Iii, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f33059IL1Iii.getSystemService("jobscheduler");
        int iI1I = I1I(lll1ii);
        if (!z && m15614IL(jobScheduler, iI1I, i)) {
            IL1Iii.ILil("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", lll1ii);
            return;
        }
        long jMo16458il = this.f33060ILil.mo16458il(lll1ii);
        JobInfo.Builder builderI1I = this.f33058I1I.I1I(new JobInfo.Builder(iI1I, componentName), lll1ii.mo1666IL(), jMo16458il, i);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", lll1ii.ILil());
        persistableBundle.putInt("priority", p069LllI11.IL1Iii.IL1Iii(lll1ii.mo1666IL()));
        if (lll1ii.I1I() != null) {
            persistableBundle.putString(AppLinks.KEY_NAME_EXTRAS, Base64.encodeToString(lll1ii.I1I(), 0));
        }
        builderI1I.setExtras(persistableBundle);
        IL1Iii.I1I("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", lll1ii, Integer.valueOf(iI1I), Long.valueOf(this.f33058I1I.m4529iILLL1(lll1ii.mo1666IL(), jMo16458il, i)), Long.valueOf(jMo16458il), Integer.valueOf(i));
        jobScheduler.schedule(builderI1I.build());
    }

    @Override // p201IL1iLI.lL
    public void ILil(llL1ii lll1ii, int i) {
        IL1Iii(lll1ii, i, false);
    }

    public int I1I(llL1ii lll1ii) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f33059IL1Iii.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(lll1ii.ILil().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(p069LllI11.IL1Iii.IL1Iii(lll1ii.mo1666IL())).array());
        if (lll1ii.I1I() != null) {
            adler32.update(lll1ii.I1I());
        }
        return (int) adler32.getValue();
    }

    public ILil(Context context, IL il2, SchedulerConfig schedulerConfig) {
        this.f33059IL1Iii = context;
        this.f33060ILil = il2;
        this.f33058I1I = schedulerConfig;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m15614IL(JobScheduler jobScheduler, int i, int i2) {
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JobInfo next = it.next();
            int i3 = next.getExtras().getInt("attemptNumber");
            if (next.getId() == i) {
                if (i3 >= i2) {
                    return true;
                }
            }
        }
        return false;
    }
}
