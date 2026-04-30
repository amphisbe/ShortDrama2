package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Lil extends CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final CrashlyticsReport.IL1Iii f26959I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f26960IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I f26961ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final List f26962Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL f7425IL;

    public static final class ILil extends CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0437ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public CrashlyticsReport.IL1Iii f26963I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public List f26964IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I f26965ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public List f26966Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL f7426IL;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0437ILil
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0437ILil I1I(List list) {
            if (list == null) {
                throw new NullPointerException("Null binaries");
            }
            this.f26966Ilil = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0437ILil
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil IL1Iii() {
            List list;
            CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL abstractC0438IL = this.f7426IL;
            if (abstractC0438IL != null && (list = this.f26966Ilil) != null) {
                return new Lil(this.f26964IL1Iii, this.f26965ILil, this.f26963I1I, abstractC0438IL, list);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f7426IL == null) {
                sb.append(" signal");
            }
            if (this.f26966Ilil == null) {
                sb.append(" binaries");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0437ILil
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0437ILil ILil(CrashlyticsReport.IL1Iii iL1Iii) {
            this.f26963I1I = iL1Iii;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0437ILil
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0437ILil Ilil(CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL abstractC0438IL) {
            if (abstractC0438IL == null) {
                throw new NullPointerException("Null signal");
            }
            this.f7426IL = abstractC0438IL;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0437ILil
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0437ILil mo6646IL(CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I i1i) {
            this.f26965ILil = i1i;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0437ILil
        /* JADX INFO: renamed from: l丨Li1LL */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0437ILil mo6647lLi1LL(List list) {
            this.f26964IL1Iii = list;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil) {
            CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil iLil = (CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil) obj;
            List list = this.f26960IL1Iii;
            if (list != null ? list.equals(iLil.mo6637lLi1LL()) : iLil.mo6637lLi1LL() == null) {
                CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I i1i = this.f26961ILil;
                if (i1i != null ? i1i.equals(iLil.mo6636IL()) : iLil.mo6636IL() == null) {
                    CrashlyticsReport.IL1Iii iL1Iii = this.f26959I1I;
                    if (iL1Iii != null ? iL1Iii.equals(iLil.ILil()) : iLil.ILil() == null) {
                        if (this.f7425IL.equals(iLil.Ilil()) && this.f26962Ilil.equals(iLil.I1I())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public Lil(List list, CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I i1i, CrashlyticsReport.IL1Iii iL1Iii, CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL abstractC0438IL, List list2) {
        this.f26960IL1Iii = list;
        this.f26961ILil = i1i;
        this.f26959I1I = iL1Iii;
        this.f7425IL = abstractC0438IL;
        this.f26962Ilil = list2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil
    public List I1I() {
        return this.f26962Ilil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil
    public CrashlyticsReport.IL1Iii ILil() {
        return this.f26959I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil
    public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL Ilil() {
        return this.f7425IL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil
    /* JADX INFO: renamed from: I丨L */
    public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I mo6636IL() {
        return this.f26961ILil;
    }

    public int hashCode() {
        List list = this.f26960IL1Iii;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I i1i = this.f26961ILil;
        int iHashCode2 = (iHashCode ^ (i1i == null ? 0 : i1i.hashCode())) * 1000003;
        CrashlyticsReport.IL1Iii iL1Iii = this.f26959I1I;
        return ((((iHashCode2 ^ (iL1Iii != null ? iL1Iii.hashCode() : 0)) * 1000003) ^ this.f7425IL.hashCode()) * 1000003) ^ this.f26962Ilil.hashCode();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil
    /* JADX INFO: renamed from: l丨Li1LL */
    public List mo6637lLi1LL() {
        return this.f26960IL1Iii;
    }

    public String toString() {
        return "Execution{threads=" + this.f26960IL1Iii + ", exception=" + this.f26961ILil + ", appExitInfo=" + this.f26959I1I + ", signal=" + this.f7425IL + ", binaries=" + this.f26962Ilil + "}";
    }
}
