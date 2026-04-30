package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.List;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class llL1ii extends CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final List f27040I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f27041IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f27042ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f27043Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I f7469IL;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.ll丨L1ii$ILil */
    public static final class ILil extends CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.AbstractC0434IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public List f27044I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f27045IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f27046ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f27047Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I f7470IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public byte f7471lLi1LL;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.AbstractC0434IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.AbstractC0434IL1Iii I1I(List list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.f27044I1I = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.AbstractC0434IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I IL1Iii() {
            String str;
            List list;
            if (this.f7471lLi1LL == 1 && (str = this.f27045IL1Iii) != null && (list = this.f27044I1I) != null) {
                return new llL1ii(str, this.f27046ILil, list, this.f7470IL, this.f27047Ilil);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f27045IL1Iii == null) {
                sb.append(" type");
            }
            if (this.f27044I1I == null) {
                sb.append(" frames");
            }
            if ((1 & this.f7471lLi1LL) == 0) {
                sb.append(" overflowCount");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.AbstractC0434IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.AbstractC0434IL1Iii ILil(CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I i1i) {
            this.f7470IL = i1i;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.AbstractC0434IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.AbstractC0434IL1Iii Ilil(String str) {
            this.f27046ILil = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.AbstractC0434IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.AbstractC0434IL1Iii mo6640IL(int i) {
            this.f27047Ilil = i;
            this.f7471lLi1LL = (byte) (this.f7471lLi1LL | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.AbstractC0434IL1Iii
        /* JADX INFO: renamed from: l丨Li1LL */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.AbstractC0434IL1Iii mo6641lLi1LL(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f27045IL1Iii = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I i1i;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I) {
            CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I i1i2 = (CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I) obj;
            if (this.f27041IL1Iii.equals(i1i2.mo6639lLi1LL()) && ((str = this.f27042ILil) != null ? str.equals(i1i2.Ilil()) : i1i2.Ilil() == null) && this.f27040I1I.equals(i1i2.I1I()) && ((i1i = this.f7469IL) != null ? i1i.equals(i1i2.ILil()) : i1i2.ILil() == null) && this.f27043Ilil == i1i2.mo6638IL()) {
                return true;
            }
        }
        return false;
    }

    public llL1ii(String str, String str2, List list, CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I i1i, int i) {
        this.f27041IL1Iii = str;
        this.f27042ILil = str2;
        this.f27040I1I = list;
        this.f7469IL = i1i;
        this.f27043Ilil = i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I
    public List I1I() {
        return this.f27040I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I
    public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I ILil() {
        return this.f7469IL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I
    public String Ilil() {
        return this.f27042ILil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I
    /* JADX INFO: renamed from: I丨L */
    public int mo6638IL() {
        return this.f27043Ilil;
    }

    public int hashCode() {
        int iHashCode = (this.f27041IL1Iii.hashCode() ^ 1000003) * 1000003;
        String str = this.f27042ILil;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f27040I1I.hashCode()) * 1000003;
        CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I i1i = this.f7469IL;
        return ((iHashCode2 ^ (i1i != null ? i1i.hashCode() : 0)) * 1000003) ^ this.f27043Ilil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I
    /* JADX INFO: renamed from: l丨Li1LL */
    public String mo6639lLi1LL() {
        return this.f27041IL1Iii;
    }

    public String toString() {
        return "Exception{type=" + this.f27041IL1Iii + ", reason=" + this.f27042ILil + ", frames=" + this.f27040I1I + ", causedBy=" + this.f7469IL + ", overflowCount=" + this.f27043Ilil + "}";
    }
}
