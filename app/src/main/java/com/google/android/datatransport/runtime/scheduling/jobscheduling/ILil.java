package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class ILil extends SchedulerConfig.ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Set f25277I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f25278IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f25279ILil;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.jobscheduling.ILil$ILil, reason: collision with other inner class name */
    public static final class C0365ILil extends SchedulerConfig.ILil.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Set f25280I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Long f25281IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Long f25282ILil;

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ILil.IL1Iii
        public SchedulerConfig.ILil.IL1Iii I1I(Set set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f25280I1I = set;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ILil.IL1Iii
        public SchedulerConfig.ILil IL1Iii() {
            String str = "";
            if (this.f25281IL1Iii == null) {
                str = " delta";
            }
            if (this.f25282ILil == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f25280I1I == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new ILil(this.f25281IL1Iii.longValue(), this.f25282ILil.longValue(), this.f25280I1I);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ILil.IL1Iii
        public SchedulerConfig.ILil.IL1Iii ILil(long j) {
            this.f25281IL1Iii = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ILil.IL1Iii
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public SchedulerConfig.ILil.IL1Iii mo4525IL(long j) {
            this.f25282ILil = Long.valueOf(j);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SchedulerConfig.ILil) {
            SchedulerConfig.ILil iLil = (SchedulerConfig.ILil) obj;
            if (this.f25278IL1Iii == iLil.ILil() && this.f25279ILil == iLil.mo4524IL() && this.f25277I1I.equals(iLil.I1I())) {
                return true;
            }
        }
        return false;
    }

    public ILil(long j, long j2, Set set) {
        this.f25278IL1Iii = j;
        this.f25279ILil = j2;
        this.f25277I1I = set;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ILil
    public Set I1I() {
        return this.f25277I1I;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ILil
    public long ILil() {
        return this.f25278IL1Iii;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ILil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long mo4524IL() {
        return this.f25279ILil;
    }

    public int hashCode() {
        long j = this.f25278IL1Iii;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.f25279ILil;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f25277I1I.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f25278IL1Iii + ", maxAllowedDelay=" + this.f25279ILil + ", flags=" + this.f25277I1I + "}";
    }
}
