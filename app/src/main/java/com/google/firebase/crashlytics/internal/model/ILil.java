package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ILil extends CrashlyticsReport {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f26932I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final CrashlyticsReport.lLi1LL f26933ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f26934ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f26935Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f7402IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final String f7403IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final CrashlyticsReport.IL f7404Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final String f7405L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String f7406iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final CrashlyticsReport.IL1Iii f7407lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f7408lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final String f7409il;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.ILil$ILil, reason: collision with other inner class name */
    public static final class C0448ILil extends CrashlyticsReport.ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f26936I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f26937IL1Iii;

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public CrashlyticsReport.IL f26938ILL;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f26939ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public String f26940Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public String f7410IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public String f7411IiL;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public CrashlyticsReport.IL1Iii f7412Ll1;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public String f7413L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public String f7414iILLL1;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public byte f7415lIiI;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public String f7416lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public CrashlyticsReport.lLi1LL f7417il;

        public C0448ILil() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ILil
        public CrashlyticsReport.ILil I1I(String str) {
            this.f7414iILLL1 = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ILil
        public CrashlyticsReport IL1Iii() {
            if (this.f7415lIiI == 1 && this.f26937IL1Iii != null && this.f26939ILil != null && this.f7410IL != null && this.f7411IiL != null && this.f7413L11I != null) {
                return new ILil(this.f26937IL1Iii, this.f26939ILil, this.f26936I1I, this.f7410IL, this.f26940Ilil, this.f7416lLi1LL, this.f7414iILLL1, this.f7411IiL, this.f7413L11I, this.f7417il, this.f26938ILL, this.f7412Ll1);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f26937IL1Iii == null) {
                sb.append(" sdkVersion");
            }
            if (this.f26939ILil == null) {
                sb.append(" gmpAppId");
            }
            if ((1 & this.f7415lIiI) == 0) {
                sb.append(" platform");
            }
            if (this.f7410IL == null) {
                sb.append(" installationUuid");
            }
            if (this.f7411IiL == null) {
                sb.append(" buildVersion");
            }
            if (this.f7413L11I == null) {
                sb.append(" displayVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ILil
        public CrashlyticsReport.ILil ILL(int i) {
            this.f26936I1I = i;
            this.f7415lIiI = (byte) (this.f7415lIiI | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ILil
        public CrashlyticsReport.ILil ILil(CrashlyticsReport.IL1Iii iL1Iii) {
            this.f7412Ll1 = iL1Iii;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ILil
        public CrashlyticsReport.ILil Ilil(String str) {
            if (str == null) {
                throw new NullPointerException("Null displayVersion");
            }
            this.f7413L11I = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ILil
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.ILil mo6568IL(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f7411IiL = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ILil
        /* JADX INFO: renamed from: I丨iL */
        public CrashlyticsReport.ILil mo6569IiL(String str) {
            if (str == null) {
                throw new NullPointerException("Null gmpAppId");
            }
            this.f26939ILil = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ILil
        /* JADX INFO: renamed from: Ll丨1 */
        public CrashlyticsReport.ILil mo6570Ll1(String str) {
            if (str == null) {
                throw new NullPointerException("Null sdkVersion");
            }
            this.f26937IL1Iii = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ILil
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public CrashlyticsReport.ILil mo6571L11I(String str) {
            if (str == null) {
                throw new NullPointerException("Null installationUuid");
            }
            this.f7410IL = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ILil
        /* JADX INFO: renamed from: iI丨LLL1 */
        public CrashlyticsReport.ILil mo6572iILLL1(String str) {
            this.f26940Ilil = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ILil
        /* JADX INFO: renamed from: lIi丨I */
        public CrashlyticsReport.ILil mo6573lIiI(CrashlyticsReport.lLi1LL lli1ll) {
            this.f7417il = lli1ll;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ILil
        /* JADX INFO: renamed from: l丨Li1LL */
        public CrashlyticsReport.ILil mo6574lLi1LL(String str) {
            this.f7416lLi1LL = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ILil
        /* JADX INFO: renamed from: 丨il */
        public CrashlyticsReport.ILil mo6575il(CrashlyticsReport.IL il2) {
            this.f26938ILL = il2;
            return this;
        }

        public C0448ILil(CrashlyticsReport crashlyticsReport) {
            this.f26937IL1Iii = crashlyticsReport.mo6548lIiI();
            this.f26939ILil = crashlyticsReport.mo6546L11I();
            this.f26936I1I = crashlyticsReport.mo6545Ll1();
            this.f7410IL = crashlyticsReport.mo6552il();
            this.f26940Ilil = crashlyticsReport.mo6544IiL();
            this.f7416lLi1LL = crashlyticsReport.mo6547iILLL1();
            this.f7414iILLL1 = crashlyticsReport.mo6543IL();
            this.f7411IiL = crashlyticsReport.Ilil();
            this.f7413L11I = crashlyticsReport.mo6551lLi1LL();
            this.f7417il = crashlyticsReport.mo6542ILl();
            this.f26938ILL = crashlyticsReport.ILL();
            this.f7412Ll1 = crashlyticsReport.I1I();
            this.f7415lIiI = (byte) 1;
        }
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        CrashlyticsReport.lLi1LL lli1ll;
        CrashlyticsReport.IL il2;
        CrashlyticsReport.IL1Iii iL1Iii;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport) {
            CrashlyticsReport crashlyticsReport = (CrashlyticsReport) obj;
            if (this.f26934ILil.equals(crashlyticsReport.mo6548lIiI()) && this.f26932I1I.equals(crashlyticsReport.mo6546L11I()) && this.f7402IL == crashlyticsReport.mo6545Ll1() && this.f26935Ilil.equals(crashlyticsReport.mo6552il()) && ((str = this.f7408lLi1LL) != null ? str.equals(crashlyticsReport.mo6544IiL()) : crashlyticsReport.mo6544IiL() == null) && ((str2 = this.f7406iILLL1) != null ? str2.equals(crashlyticsReport.mo6547iILLL1()) : crashlyticsReport.mo6547iILLL1() == null) && ((str3 = this.f7403IiL) != null ? str3.equals(crashlyticsReport.mo6543IL()) : crashlyticsReport.mo6543IL() == null) && this.f7405L11I.equals(crashlyticsReport.Ilil()) && this.f7409il.equals(crashlyticsReport.mo6551lLi1LL()) && ((lli1ll = this.f26933ILL) != null ? lli1ll.equals(crashlyticsReport.mo6542ILl()) : crashlyticsReport.mo6542ILl() == null) && ((il2 = this.f7404Ll1) != null ? il2.equals(crashlyticsReport.ILL()) : crashlyticsReport.ILL() == null) && ((iL1Iii = this.f7407lIiI) != null ? iL1Iii.equals(crashlyticsReport.I1I()) : crashlyticsReport.I1I() == null)) {
                return true;
            }
        }
        return false;
    }

    public ILil(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, CrashlyticsReport.lLi1LL lli1ll, CrashlyticsReport.IL il2, CrashlyticsReport.IL1Iii iL1Iii) {
        this.f26934ILil = str;
        this.f26932I1I = str2;
        this.f7402IL = i;
        this.f26935Ilil = str3;
        this.f7408lLi1LL = str4;
        this.f7406iILLL1 = str5;
        this.f7403IiL = str6;
        this.f7405L11I = str7;
        this.f7409il = str8;
        this.f26933ILL = lli1ll;
        this.f7404Ll1 = il2;
        this.f7407lIiI = iL1Iii;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public CrashlyticsReport.IL1Iii I1I() {
        return this.f7407lIiI;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public CrashlyticsReport.IL ILL() {
        return this.f7404Ll1;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: IL丨丨l */
    public CrashlyticsReport.lLi1LL mo6542ILl() {
        return this.f26933ILL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String Ilil() {
        return this.f7405L11I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: I丨L */
    public String mo6543IL() {
        return this.f7403IiL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: I丨iL */
    public String mo6544IiL() {
        return this.f7408lLi1LL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public CrashlyticsReport.ILil Lil() {
        return new C0448ILil(this);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: Ll丨1 */
    public int mo6545Ll1() {
        return this.f7402IL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public String mo6546L11I() {
        return this.f26932I1I;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f26934ILil.hashCode() ^ 1000003) * 1000003) ^ this.f26932I1I.hashCode()) * 1000003) ^ this.f7402IL) * 1000003) ^ this.f26935Ilil.hashCode()) * 1000003;
        String str = this.f7408lLi1LL;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f7406iILLL1;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f7403IiL;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f7405L11I.hashCode()) * 1000003) ^ this.f7409il.hashCode()) * 1000003;
        CrashlyticsReport.lLi1LL lli1ll = this.f26933ILL;
        int iHashCode5 = (iHashCode4 ^ (lli1ll == null ? 0 : lli1ll.hashCode())) * 1000003;
        CrashlyticsReport.IL il2 = this.f7404Ll1;
        int iHashCode6 = (iHashCode5 ^ (il2 == null ? 0 : il2.hashCode())) * 1000003;
        CrashlyticsReport.IL1Iii iL1Iii = this.f7407lIiI;
        return iHashCode6 ^ (iL1Iii != null ? iL1Iii.hashCode() : 0);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: iI丨LLL1 */
    public String mo6547iILLL1() {
        return this.f7406iILLL1;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: lIi丨I */
    public String mo6548lIiI() {
        return this.f26934ILil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: l丨Li1LL */
    public String mo6551lLi1LL() {
        return this.f7409il;
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f26934ILil + ", gmpAppId=" + this.f26932I1I + ", platform=" + this.f7402IL + ", installationUuid=" + this.f26935Ilil + ", firebaseInstallationId=" + this.f7408lLi1LL + ", firebaseAuthenticationToken=" + this.f7406iILLL1 + ", appQualitySessionId=" + this.f7403IiL + ", buildVersion=" + this.f7405L11I + ", displayVersion=" + this.f7409il + ", session=" + this.f26933ILL + ", ndkPayload=" + this.f7404Ll1 + ", appExitInfo=" + this.f7407lIiI + "}";
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: 丨il */
    public String mo6552il() {
        return this.f26935Ilil;
    }
}
