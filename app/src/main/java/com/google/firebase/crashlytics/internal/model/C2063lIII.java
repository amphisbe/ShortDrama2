package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2063lIII extends CrashlyticsReport.lLi1LL.iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f27025IL1Iii;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.lI丨II$ILil */
    public static final class ILil extends CrashlyticsReport.lLi1LL.iILLL1.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f27026IL1Iii;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.iILLL1.IL1Iii
        public CrashlyticsReport.lLi1LL.iILLL1 IL1Iii() {
            String str = this.f27026IL1Iii;
            if (str != null) {
                return new C2063lIII(str);
            }
            throw new IllegalStateException("Missing required properties: identifier");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.iILLL1.IL1Iii
        public CrashlyticsReport.lLi1LL.iILLL1.IL1Iii ILil(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f27026IL1Iii = str;
            return this;
        }
    }

    public C2063lIII(String str) {
        this.f27025IL1Iii = str;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.iILLL1
    public String ILil() {
        return this.f27025IL1Iii;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.iILLL1) {
            return this.f27025IL1Iii.equals(((CrashlyticsReport.lLi1LL.iILLL1) obj).ILil());
        }
        return false;
    }

    public int hashCode() {
        return this.f27025IL1Iii.hashCode() ^ 1000003;
    }

    public String toString() {
        return "User{identifier=" + this.f27025IL1Iii + "}";
    }
}
