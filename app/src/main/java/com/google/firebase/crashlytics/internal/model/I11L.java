package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class I11L extends CrashlyticsReport.lLi1LL.IL.AbstractC0444IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f26823IL1Iii;

    public static final class ILil extends CrashlyticsReport.lLi1LL.IL.AbstractC0444IL.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f26824IL1Iii;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0444IL.IL1Iii
        public CrashlyticsReport.lLi1LL.IL.AbstractC0444IL IL1Iii() {
            String str = this.f26824IL1Iii;
            if (str != null) {
                return new I11L(str);
            }
            throw new IllegalStateException("Missing required properties: content");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0444IL.IL1Iii
        public CrashlyticsReport.lLi1LL.IL.AbstractC0444IL.IL1Iii ILil(String str) {
            if (str == null) {
                throw new NullPointerException("Null content");
            }
            this.f26824IL1Iii = str;
            return this;
        }
    }

    public I11L(String str) {
        this.f26823IL1Iii = str;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.AbstractC0444IL
    public String ILil() {
        return this.f26823IL1Iii;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.IL.AbstractC0444IL) {
            return this.f26823IL1Iii.equals(((CrashlyticsReport.lLi1LL.IL.AbstractC0444IL) obj).ILil());
        }
        return false;
    }

    public int hashCode() {
        return this.f26823IL1Iii.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Log{content=" + this.f26823IL1Iii + "}";
    }
}
