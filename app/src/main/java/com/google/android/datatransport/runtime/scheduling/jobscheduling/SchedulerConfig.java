package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.ILil;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class SchedulerConfig {

    public enum Flag {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public p133iLI.IL1Iii f25283IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Map f25284ILil = new HashMap();

        public IL1Iii I1I(p133iLI.IL1Iii iL1Iii) {
            this.f25283IL1Iii = iL1Iii;
            return this;
        }

        public IL1Iii IL1Iii(Priority priority, ILil iLil) {
            this.f25284ILil.put(priority, iLil);
            return this;
        }

        public SchedulerConfig ILil() {
            if (this.f25283IL1Iii == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f25284ILil.keySet().size() < Priority.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map map = this.f25284ILil;
            this.f25284ILil = new HashMap();
            return SchedulerConfig.m4526IL(this.f25283IL1Iii, map);
        }
    }

    public static abstract class ILil {

        public static abstract class IL1Iii {
            public abstract IL1Iii I1I(Set set);

            public abstract ILil IL1Iii();

            public abstract IL1Iii ILil(long j);

            /* JADX INFO: renamed from: I丨L */
            public abstract IL1Iii mo4525IL(long j);
        }

        public abstract Set I1I();

        public abstract long ILil();

        /* JADX INFO: renamed from: I丨L */
        public abstract long mo4524IL();

        public static IL1Iii IL1Iii() {
            return new ILil.C0365ILil().I1I(Collections.EMPTY_SET);
        }
    }

    public abstract p133iLI.IL1Iii Ilil();

    /* JADX INFO: renamed from: I丨iL */
    public abstract Map mo4523IiL();

    public static IL1Iii ILil() {
        return new IL1Iii();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static SchedulerConfig m4526IL(p133iLI.IL1Iii iL1Iii, Map map) {
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.IL1Iii(iL1Iii, map);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Set m4527L11I(Object... objArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(objArr)));
    }

    public final long IL1Iii(int i, long j) {
        return (long) (Math.pow(3.0d, i - 1) * j * Math.max(1.0d, Math.log(10000.0d) / Math.log((j > 1 ? j : 2L) * ((long) r7))));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m4530il(JobInfo.Builder builder, Set set) {
        if (set.contains(Flag.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(Flag.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(Flag.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static SchedulerConfig m4528lLi1LL(p133iLI.IL1Iii iL1Iii) {
        return ILil().IL1Iii(Priority.DEFAULT, ILil.IL1Iii().ILil(30000L).mo4525IL(86400000L).IL1Iii()).IL1Iii(Priority.HIGHEST, ILil.IL1Iii().ILil(1000L).mo4525IL(86400000L).IL1Iii()).IL1Iii(Priority.VERY_LOW, ILil.IL1Iii().ILil(86400000L).mo4525IL(86400000L).I1I(m4527L11I(Flag.DEVICE_IDLE)).IL1Iii()).I1I(iL1Iii).ILil();
    }

    public JobInfo.Builder I1I(JobInfo.Builder builder, Priority priority, long j, int i) {
        builder.setMinimumLatency(m4529iILLL1(priority, j, i));
        m4530il(builder, ((ILil) mo4523IiL().get(priority)).I1I());
        return builder;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long m4529iILLL1(Priority priority, long j, int i) {
        long jIL1Iii = j - Ilil().IL1Iii();
        ILil iLil = (ILil) mo4523IiL().get(priority);
        return Math.min(Math.max(IL1Iii(i, iLil.ILil()), jIL1Iii), iLil.mo4524IL());
    }
}
