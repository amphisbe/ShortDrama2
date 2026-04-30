package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.List;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class L11I extends CrashlyticsReport.lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f26982I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f26983IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final List f26984ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f26985ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Long f26986Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f7440IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.iILLL1 f7441IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final int f7442Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL f7443L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.IL1Iii f7444iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f7445lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final CrashlyticsReport.lLi1LL.I1I f7446il;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.L丨1丨1丨I$ILil */
    public static final class ILil extends CrashlyticsReport.lLi1LL.ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f26987I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f26988IL1Iii;

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public List f26989ILL;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f26990ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public Long f26991Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public long f7447IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public CrashlyticsReport.lLi1LL.iILLL1 f7448IiL;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public int f7449Ll1;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL f7450L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public CrashlyticsReport.lLi1LL.IL1Iii f7451iILLL1;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public byte f7452lIiI;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f7453lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public CrashlyticsReport.lLi1LL.I1I f7454il;

        public ILil() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.ILil
        public CrashlyticsReport.lLi1LL.ILil I1I(String str) {
            this.f26987I1I = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.ILil
        public CrashlyticsReport.lLi1LL IL1Iii() {
            String str;
            String str2;
            CrashlyticsReport.lLi1LL.IL1Iii iL1Iii;
            if (this.f7452lIiI == 7 && (str = this.f26988IL1Iii) != null && (str2 = this.f26990ILil) != null && (iL1Iii = this.f7451iILLL1) != null) {
                return new L11I(str, str2, this.f26987I1I, this.f7447IL, this.f26991Ilil, this.f7453lLi1LL, iL1Iii, this.f7448IiL, this.f7450L11I, this.f7454il, this.f26989ILL, this.f7449Ll1);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f26988IL1Iii == null) {
                sb.append(" generator");
            }
            if (this.f26990ILil == null) {
                sb.append(" identifier");
            }
            if ((this.f7452lIiI & 1) == 0) {
                sb.append(" startedAt");
            }
            if ((this.f7452lIiI & 2) == 0) {
                sb.append(" crashed");
            }
            if (this.f7451iILLL1 == null) {
                sb.append(" app");
            }
            if ((this.f7452lIiI & 4) == 0) {
                sb.append(" generatorType");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.ILil
        public CrashlyticsReport.lLi1LL.ILil ILil(CrashlyticsReport.lLi1LL.IL1Iii iL1Iii) {
            if (iL1Iii == null) {
                throw new NullPointerException("Null app");
            }
            this.f7451iILLL1 = iL1Iii;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.ILil
        /* JADX INFO: renamed from: IL丨丨l */
        public CrashlyticsReport.lLi1LL.ILil mo6606ILl(CrashlyticsReport.lLi1LL.iILLL1 iilll1) {
            this.f7448IiL = iilll1;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.ILil
        public CrashlyticsReport.lLi1LL.ILil Ilil(CrashlyticsReport.lLi1LL.I1I i1i) {
            this.f7454il = i1i;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.ILil
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.lLi1LL.ILil mo6607IL(boolean z) {
            this.f7453lLi1LL = z;
            this.f7452lIiI = (byte) (this.f7452lIiI | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.ILil
        /* JADX INFO: renamed from: I丨iL */
        public CrashlyticsReport.lLi1LL.ILil mo6608IiL(String str) {
            if (str == null) {
                throw new NullPointerException("Null generator");
            }
            this.f26988IL1Iii = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.ILil
        /* JADX INFO: renamed from: Ll丨1 */
        public CrashlyticsReport.lLi1LL.ILil mo6609Ll1(CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL abstractC0446lLi1LL) {
            this.f7450L11I = abstractC0446lLi1LL;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.ILil
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public CrashlyticsReport.lLi1LL.ILil mo6610L11I(int i) {
            this.f7449Ll1 = i;
            this.f7452lIiI = (byte) (this.f7452lIiI | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.ILil
        /* JADX INFO: renamed from: iI丨LLL1 */
        public CrashlyticsReport.lLi1LL.ILil mo6611iILLL1(List list) {
            this.f26989ILL = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.ILil
        /* JADX INFO: renamed from: lIi丨I */
        public CrashlyticsReport.lLi1LL.ILil mo6612lIiI(long j) {
            this.f7447IL = j;
            this.f7452lIiI = (byte) (this.f7452lIiI | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.ILil
        /* JADX INFO: renamed from: l丨Li1LL */
        public CrashlyticsReport.lLi1LL.ILil mo6613lLi1LL(Long l) {
            this.f26991Ilil = l;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.ILil
        /* JADX INFO: renamed from: 丨il */
        public CrashlyticsReport.lLi1LL.ILil mo6614il(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f26990ILil = str;
            return this;
        }

        public ILil(CrashlyticsReport.lLi1LL lli1ll) {
            this.f26988IL1Iii = lli1ll.mo6581iILLL1();
            this.f26990ILil = lli1ll.mo6580L11I();
            this.f26987I1I = lli1ll.I1I();
            this.f7447IL = lli1ll.mo6579Ll1();
            this.f26991Ilil = lli1ll.Ilil();
            this.f7453lLi1LL = lli1ll.mo6576ILl();
            this.f7451iILLL1 = lli1ll.ILil();
            this.f7448IiL = lli1ll.mo6582lIiI();
            this.f7450L11I = lli1ll.ILL();
            this.f7454il = lli1ll.mo6577IL();
            this.f26989ILL = lli1ll.mo6585lLi1LL();
            this.f7449Ll1 = lli1ll.mo6578IiL();
            this.f7452lIiI = (byte) 7;
        }
    }

    public boolean equals(Object obj) {
        String str;
        Long l;
        CrashlyticsReport.lLi1LL.iILLL1 iilll1;
        CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL abstractC0446lLi1LL;
        CrashlyticsReport.lLi1LL.I1I i1i;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL) {
            CrashlyticsReport.lLi1LL lli1ll = (CrashlyticsReport.lLi1LL) obj;
            if (this.f26983IL1Iii.equals(lli1ll.mo6581iILLL1()) && this.f26985ILil.equals(lli1ll.mo6580L11I()) && ((str = this.f26982I1I) != null ? str.equals(lli1ll.I1I()) : lli1ll.I1I() == null) && this.f7440IL == lli1ll.mo6579Ll1() && ((l = this.f26986Ilil) != null ? l.equals(lli1ll.Ilil()) : lli1ll.Ilil() == null) && this.f7445lLi1LL == lli1ll.mo6576ILl() && this.f7444iILLL1.equals(lli1ll.ILil()) && ((iilll1 = this.f7441IiL) != null ? iilll1.equals(lli1ll.mo6582lIiI()) : lli1ll.mo6582lIiI() == null) && ((abstractC0446lLi1LL = this.f7443L11I) != null ? abstractC0446lLi1LL.equals(lli1ll.ILL()) : lli1ll.ILL() == null) && ((i1i = this.f7446il) != null ? i1i.equals(lli1ll.mo6577IL()) : lli1ll.mo6577IL() == null) && ((list = this.f26984ILL) != null ? list.equals(lli1ll.mo6585lLi1LL()) : lli1ll.mo6585lLi1LL() == null) && this.f7442Ll1 == lli1ll.mo6578IiL()) {
                return true;
            }
        }
        return false;
    }

    public L11I(String str, String str2, String str3, long j, Long l, boolean z, CrashlyticsReport.lLi1LL.IL1Iii iL1Iii, CrashlyticsReport.lLi1LL.iILLL1 iilll1, CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL abstractC0446lLi1LL, CrashlyticsReport.lLi1LL.I1I i1i, List list, int i) {
        this.f26983IL1Iii = str;
        this.f26985ILil = str2;
        this.f26982I1I = str3;
        this.f7440IL = j;
        this.f26986Ilil = l;
        this.f7445lLi1LL = z;
        this.f7444iILLL1 = iL1Iii;
        this.f7441IiL = iilll1;
        this.f7443L11I = abstractC0446lLi1LL;
        this.f7446il = i1i;
        this.f26984ILL = list;
        this.f7442Ll1 = i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL
    public String I1I() {
        return this.f26982I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL
    public CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL ILL() {
        return this.f7443L11I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL
    public CrashlyticsReport.lLi1LL.IL1Iii ILil() {
        return this.f7444iILLL1;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL
    /* JADX INFO: renamed from: IL丨丨l */
    public boolean mo6576ILl() {
        return this.f7445lLi1LL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL
    public Long Ilil() {
        return this.f26986Ilil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL
    /* JADX INFO: renamed from: I丨L */
    public CrashlyticsReport.lLi1LL.I1I mo6577IL() {
        return this.f7446il;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL
    /* JADX INFO: renamed from: I丨iL */
    public int mo6578IiL() {
        return this.f7442Ll1;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL
    public CrashlyticsReport.lLi1LL.ILil Lil() {
        return new ILil(this);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL
    /* JADX INFO: renamed from: Ll丨1 */
    public long mo6579Ll1() {
        return this.f7440IL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public String mo6580L11I() {
        return this.f26985ILil;
    }

    public int hashCode() {
        int iHashCode = (((this.f26983IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f26985ILil.hashCode()) * 1000003;
        String str = this.f26982I1I;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.f7440IL;
        int i = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        Long l = this.f26986Ilil;
        int iHashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f7445lLi1LL ? 1231 : 1237)) * 1000003) ^ this.f7444iILLL1.hashCode()) * 1000003;
        CrashlyticsReport.lLi1LL.iILLL1 iilll1 = this.f7441IiL;
        int iHashCode4 = (iHashCode3 ^ (iilll1 == null ? 0 : iilll1.hashCode())) * 1000003;
        CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL abstractC0446lLi1LL = this.f7443L11I;
        int iHashCode5 = (iHashCode4 ^ (abstractC0446lLi1LL == null ? 0 : abstractC0446lLi1LL.hashCode())) * 1000003;
        CrashlyticsReport.lLi1LL.I1I i1i = this.f7446il;
        int iHashCode6 = (iHashCode5 ^ (i1i == null ? 0 : i1i.hashCode())) * 1000003;
        List list = this.f26984ILL;
        return ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.f7442Ll1;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public String mo6581iILLL1() {
        return this.f26983IL1Iii;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL
    /* JADX INFO: renamed from: lIi丨I */
    public CrashlyticsReport.lLi1LL.iILLL1 mo6582lIiI() {
        return this.f7441IiL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL */
    public List mo6585lLi1LL() {
        return this.f26984ILL;
    }

    public String toString() {
        return "Session{generator=" + this.f26983IL1Iii + ", identifier=" + this.f26985ILil + ", appQualitySessionId=" + this.f26982I1I + ", startedAt=" + this.f7440IL + ", endedAt=" + this.f26986Ilil + ", crashed=" + this.f7445lLi1LL + ", app=" + this.f7444iILLL1 + ", user=" + this.f7441IiL + ", os=" + this.f7443L11I + ", device=" + this.f7446il + ", events=" + this.f26984ILL + ", generatorType=" + this.f7442Ll1 + "}";
    }
}
