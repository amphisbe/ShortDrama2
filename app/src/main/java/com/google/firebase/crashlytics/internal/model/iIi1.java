package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class iIi1 extends CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final List f26999I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f27000IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f27001ILil;

    public static final class ILil extends CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0441IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public List f27002I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f27003IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f27004ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public byte f7457IL;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0441IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0441IL1Iii I1I(int i) {
            this.f27004ILil = i;
            this.f7457IL = (byte) (this.f7457IL | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0441IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL IL1Iii() {
            String str;
            List list;
            if (this.f7457IL == 1 && (str = this.f27003IL1Iii) != null && (list = this.f27002I1I) != null) {
                return new iIi1(str, this.f27004ILil, list);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f27003IL1Iii == null) {
                sb.append(" name");
            }
            if ((1 & this.f7457IL) == 0) {
                sb.append(" importance");
            }
            if (this.f27002I1I == null) {
                sb.append(" frames");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0441IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0441IL1Iii ILil(List list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.f27002I1I = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0441IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0441IL1Iii mo6651IL(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f27003IL1Iii = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL) {
            CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL abstractC0440lLi1LL = (CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL) obj;
            if (this.f27000IL1Iii.equals(abstractC0440lLi1LL.mo6650IL()) && this.f27001ILil == abstractC0440lLi1LL.I1I() && this.f26999I1I.equals(abstractC0440lLi1LL.ILil())) {
                return true;
            }
        }
        return false;
    }

    public iIi1(String str, int i, List list) {
        this.f27000IL1Iii = str;
        this.f27001ILil = i;
        this.f26999I1I = list;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL
    public int I1I() {
        return this.f27001ILil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL
    public List ILil() {
        return this.f26999I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL
    /* JADX INFO: renamed from: I丨L */
    public String mo6650IL() {
        return this.f27000IL1Iii;
    }

    public int hashCode() {
        return ((((this.f27000IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f27001ILil) * 1000003) ^ this.f26999I1I.hashCode();
    }

    public String toString() {
        return "Thread{name=" + this.f27000IL1Iii + ", importance=" + this.f27001ILil + ", frames=" + this.f26999I1I + "}";
    }
}
