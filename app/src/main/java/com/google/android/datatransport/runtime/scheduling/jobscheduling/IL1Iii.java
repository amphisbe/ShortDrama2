package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IL1Iii extends SchedulerConfig {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final p133iLI.IL1Iii f25275IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f25276ILil;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SchedulerConfig) {
            SchedulerConfig schedulerConfig = (SchedulerConfig) obj;
            if (this.f25275IL1Iii.equals(schedulerConfig.Ilil()) && this.f25276ILil.equals(schedulerConfig.mo4523IiL())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    public p133iLI.IL1Iii Ilil() {
        return this.f25275IL1Iii;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Map mo4523IiL() {
        return this.f25276ILil;
    }

    public int hashCode() {
        return ((this.f25275IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f25276ILil.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f25275IL1Iii + ", values=" + this.f25276ILil + "}";
    }

    public IL1Iii(p133iLI.IL1Iii iL1Iii, Map map) {
        if (iL1Iii != null) {
            this.f25275IL1Iii = iL1Iii;
            if (map != null) {
                this.f25276ILil = map;
                return;
            }
            throw new NullPointerException("Null values");
        }
        throw new NullPointerException("Null clock");
    }
}
