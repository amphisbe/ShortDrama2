package com.google.firebase.installations.local;

import com.google.firebase.installations.local.ILil;
import com.google.firebase.installations.local.PersistedInstallation;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class IL1Iii extends com.google.firebase.installations.local.ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final PersistedInstallation.RegistrationStatus f27150I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f27151ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f27152Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f7530IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final String f7531IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final long f7532iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final long f7533lLi1LL;

    public static final class ILil extends ILil.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f27153I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f27154IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public PersistedInstallation.RegistrationStatus f27155ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public Long f27156Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public String f7534IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public String f7535iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public Long f7536lLi1LL;

        public ILil() {
        }

        @Override // com.google.firebase.installations.local.ILil.IL1Iii
        public com.google.firebase.installations.local.ILil IL1Iii() {
            String str = "";
            if (this.f27155ILil == null) {
                str = " registrationStatus";
            }
            if (this.f27156Ilil == null) {
                str = str + " expiresInSecs";
            }
            if (this.f7536lLi1LL == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new IL1Iii(this.f27154IL1Iii, this.f27155ILil, this.f27153I1I, this.f7534IL, this.f27156Ilil.longValue(), this.f7536lLi1LL.longValue(), this.f7535iILLL1);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.local.ILil.IL1Iii
        public ILil.IL1Iii ILil(String str) {
            this.f27153I1I = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.ILil.IL1Iii
        public ILil.IL1Iii Ilil(String str) {
            this.f7535iILLL1 = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.ILil.IL1Iii
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public ILil.IL1Iii mo6718IL(String str) {
            this.f27154IL1Iii = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.ILil.IL1Iii
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public ILil.IL1Iii mo6720iILLL1(PersistedInstallation.RegistrationStatus registrationStatus) {
            if (registrationStatus == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f27155ILil = registrationStatus;
            return this;
        }

        @Override // com.google.firebase.installations.local.ILil.IL1Iii
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public ILil.IL1Iii mo6721lLi1LL(String str) {
            this.f7534IL = str;
            return this;
        }

        public ILil(com.google.firebase.installations.local.ILil iLil) {
            this.f27154IL1Iii = iLil.mo6714IL();
            this.f27155ILil = iLil.mo6716iILLL1();
            this.f27153I1I = iLil.ILil();
            this.f7534IL = iLil.mo6717lLi1LL();
            this.f27156Ilil = Long.valueOf(iLil.I1I());
            this.f7536lLi1LL = Long.valueOf(iLil.mo6715IiL());
            this.f7535iILLL1 = iLil.Ilil();
        }

        @Override // com.google.firebase.installations.local.ILil.IL1Iii
        public ILil.IL1Iii I1I(long j) {
            this.f27156Ilil = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.installations.local.ILil.IL1Iii
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public ILil.IL1Iii mo6719IiL(long j) {
            this.f7536lLi1LL = Long.valueOf(j);
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.firebase.installations.local.ILil) {
            com.google.firebase.installations.local.ILil iLil = (com.google.firebase.installations.local.ILil) obj;
            String str4 = this.f27151ILil;
            if (str4 != null ? str4.equals(iLil.mo6714IL()) : iLil.mo6714IL() == null) {
                if (this.f27150I1I.equals(iLil.mo6716iILLL1()) && ((str = this.f7530IL) != null ? str.equals(iLil.ILil()) : iLil.ILil() == null) && ((str2 = this.f27152Ilil) != null ? str2.equals(iLil.mo6717lLi1LL()) : iLil.mo6717lLi1LL() == null) && this.f7533lLi1LL == iLil.I1I() && this.f7532iILLL1 == iLil.mo6715IiL() && ((str3 = this.f7531IiL) != null ? str3.equals(iLil.Ilil()) : iLil.Ilil() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public IL1Iii(String str, PersistedInstallation.RegistrationStatus registrationStatus, String str2, String str3, long j, long j2, String str4) {
        this.f27151ILil = str;
        this.f27150I1I = registrationStatus;
        this.f7530IL = str2;
        this.f27152Ilil = str3;
        this.f7533lLi1LL = j;
        this.f7532iILLL1 = j2;
        this.f7531IiL = str4;
    }

    @Override // com.google.firebase.installations.local.ILil
    public long I1I() {
        return this.f7533lLi1LL;
    }

    @Override // com.google.firebase.installations.local.ILil
    public String ILil() {
        return this.f7530IL;
    }

    @Override // com.google.firebase.installations.local.ILil
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public ILil.IL1Iii mo6713ILl() {
        return new ILil(this);
    }

    @Override // com.google.firebase.installations.local.ILil
    public String Ilil() {
        return this.f7531IiL;
    }

    @Override // com.google.firebase.installations.local.ILil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String mo6714IL() {
        return this.f27151ILil;
    }

    @Override // com.google.firebase.installations.local.ILil
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public long mo6715IiL() {
        return this.f7532iILLL1;
    }

    public int hashCode() {
        String str = this.f27151ILil;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f27150I1I.hashCode()) * 1000003;
        String str2 = this.f7530IL;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f27152Ilil;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j = this.f7533lLi1LL;
        int i = (iHashCode3 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f7532iILLL1;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        String str4 = this.f7531IiL;
        return i2 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.google.firebase.installations.local.ILil
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public PersistedInstallation.RegistrationStatus mo6716iILLL1() {
        return this.f27150I1I;
    }

    @Override // com.google.firebase.installations.local.ILil
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String mo6717lLi1LL() {
        return this.f27152Ilil;
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f27151ILil + ", registrationStatus=" + this.f27150I1I + ", authToken=" + this.f7530IL + ", refreshToken=" + this.f27152Ilil + ", expiresInSecs=" + this.f7533lLi1LL + ", tokenCreationEpochInSecs=" + this.f7532iILLL1 + ", fisError=" + this.f7531IiL + "}";
    }
}
