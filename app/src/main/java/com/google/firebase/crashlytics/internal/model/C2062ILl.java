package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.List;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class C2062ILl extends CrashlyticsReport.lLi1LL.IL.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final List f26941I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil f26942IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f26943ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I f26944Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Boolean f7418IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f7419iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final List f7420lLi1LL;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.IL丨丨l$ILil */
    public static final class ILil extends CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public List f26945I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil f26946IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public List f26947ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I f26948Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Boolean f7421IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public byte f7422IiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f7423iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public List f7424lLi1LL;

        public ILil() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii I1I(Boolean bool) {
            this.f7421IL = bool;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii IL1Iii() {
            CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil iLil;
            if (this.f7422IiL == 1 && (iLil = this.f26946IL1Iii) != null) {
                return new C2062ILl(iLil, this.f26947ILil, this.f26945I1I, this.f7421IL, this.f26948Ilil, this.f7424lLi1LL, this.f7423iILLL1);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f26946IL1Iii == null) {
                sb.append(" execution");
            }
            if ((1 & this.f7422IiL) == 0) {
                sb.append(" uiOrientation");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii ILil(List list) {
            this.f7424lLi1LL = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii Ilil(List list) {
            this.f26947ILil = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii mo6632IL(CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I i1i) {
            this.f26948Ilil = i1i;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii
        /* JADX INFO: renamed from: I丨iL */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii mo6633IiL(int i) {
            this.f7423iILLL1 = i;
            this.f7422IiL = (byte) (this.f7422IiL | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii
        /* JADX INFO: renamed from: iI丨LLL1 */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii mo6634iILLL1(List list) {
            this.f26945I1I = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii
        /* JADX INFO: renamed from: l丨Li1LL */
        public CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii mo6635lLi1LL(CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil iLil) {
            if (iLil == null) {
                throw new NullPointerException("Null execution");
            }
            this.f26946IL1Iii = iLil;
            return this;
        }

        public ILil(CrashlyticsReport.lLi1LL.IL.IL1Iii iL1Iii) {
            this.f26946IL1Iii = iL1Iii.mo6629lLi1LL();
            this.f26947ILil = iL1Iii.Ilil();
            this.f26945I1I = iL1Iii.mo6628iILLL1();
            this.f7421IL = iL1Iii.I1I();
            this.f26948Ilil = iL1Iii.mo6625IL();
            this.f7424lLi1LL = iL1Iii.ILil();
            this.f7423iILLL1 = iL1Iii.mo6626IiL();
            this.f7422IiL = (byte) 1;
        }
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        Boolean bool;
        CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I i1i;
        List list3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.IL.IL1Iii) {
            CrashlyticsReport.lLi1LL.IL.IL1Iii iL1Iii = (CrashlyticsReport.lLi1LL.IL.IL1Iii) obj;
            if (this.f26942IL1Iii.equals(iL1Iii.mo6629lLi1LL()) && ((list = this.f26943ILil) != null ? list.equals(iL1Iii.Ilil()) : iL1Iii.Ilil() == null) && ((list2 = this.f26941I1I) != null ? list2.equals(iL1Iii.mo6628iILLL1()) : iL1Iii.mo6628iILLL1() == null) && ((bool = this.f7418IL) != null ? bool.equals(iL1Iii.I1I()) : iL1Iii.I1I() == null) && ((i1i = this.f26944Ilil) != null ? i1i.equals(iL1Iii.mo6625IL()) : iL1Iii.mo6625IL() == null) && ((list3 = this.f7420lLi1LL) != null ? list3.equals(iL1Iii.ILil()) : iL1Iii.ILil() == null) && this.f7419iILLL1 == iL1Iii.mo6626IiL()) {
                return true;
            }
        }
        return false;
    }

    public C2062ILl(CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil iLil, List list, List list2, Boolean bool, CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I i1i, List list3, int i) {
        this.f26942IL1Iii = iLil;
        this.f26943ILil = list;
        this.f26941I1I = list2;
        this.f7418IL = bool;
        this.f26944Ilil = i1i;
        this.f7420lLi1LL = list3;
        this.f7419iILLL1 = i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii
    public Boolean I1I() {
        return this.f7418IL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii
    public List ILil() {
        return this.f7420lLi1LL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii
    public List Ilil() {
        return this.f26943ILil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii
    /* JADX INFO: renamed from: I丨L */
    public CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I mo6625IL() {
        return this.f26944Ilil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii
    /* JADX INFO: renamed from: I丨iL */
    public int mo6626IiL() {
        return this.f7419iILLL1;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii mo6627L11I() {
        return new ILil(this);
    }

    public int hashCode() {
        int iHashCode = (this.f26942IL1Iii.hashCode() ^ 1000003) * 1000003;
        List list = this.f26943ILil;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.f26941I1I;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.f7418IL;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I i1i = this.f26944Ilil;
        int iHashCode5 = (iHashCode4 ^ (i1i == null ? 0 : i1i.hashCode())) * 1000003;
        List list3 = this.f7420lLi1LL;
        return ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.f7419iILLL1;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1 */
    public List mo6628iILLL1() {
        return this.f26941I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.IL.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL */
    public CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil mo6629lLi1LL() {
        return this.f26942IL1Iii;
    }

    public String toString() {
        return "Application{execution=" + this.f26942IL1Iii + ", customAttributes=" + this.f26943ILil + ", internalKeys=" + this.f26941I1I + ", background=" + this.f7418IL + ", currentProcessDetails=" + this.f26944Ilil + ", appProcessDetails=" + this.f7420lLi1LL + ", uiOrientation=" + this.f7419iILLL1 + "}";
    }
}
