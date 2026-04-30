package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.List;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class C1 extends CrashlyticsReport.lLi1LL.IL.iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f27072IL1Iii;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.丨丨丨1丨$ILil */
    public static final class ILil extends CrashlyticsReport.lLi1LL.IL.iILLL1.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public List f27073IL1Iii;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.iILLL1.IL1Iii
        public CrashlyticsReport.lLi1LL.IL.iILLL1 IL1Iii() {
            List list = this.f27073IL1Iii;
            if (list != null) {
                return new C1(list);
            }
            throw new IllegalStateException("Missing required properties: rolloutAssignments");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.iILLL1.IL1Iii
        public CrashlyticsReport.lLi1LL.IL.iILLL1.IL1Iii ILil(List list) {
            if (list == null) {
                throw new NullPointerException("Null rolloutAssignments");
            }
            this.f27073IL1Iii = list;
            return this;
        }
    }

    public C1(List list) {
        this.f27072IL1Iii = list;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.iILLL1
    public List ILil() {
        return this.f27072IL1Iii;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.IL.iILLL1) {
            return this.f27072IL1Iii.equals(((CrashlyticsReport.lLi1LL.IL.iILLL1) obj).ILil());
        }
        return false;
    }

    public int hashCode() {
        return this.f27072IL1Iii.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f27072IL1Iii + "}";
    }
}
