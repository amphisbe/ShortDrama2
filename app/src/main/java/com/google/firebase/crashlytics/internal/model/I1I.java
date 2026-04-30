package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class I1I extends CrashlyticsReport.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f26832I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f26833IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f26834ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final long f26835Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f7336IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final String f7337IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final List f7338L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final long f7339iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final long f7340lLi1LL;

    public static final class ILil extends CrashlyticsReport.IL1Iii.ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f26836I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f26837IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f26838ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public long f26839Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f7341IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public String f7342IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public List f7343L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public long f7344iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public long f7345lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public byte f7346il;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.ILil
        public CrashlyticsReport.IL1Iii.ILil I1I(int i) {
            this.f7341IL = i;
            this.f7346il = (byte) (this.f7346il | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.ILil
        public CrashlyticsReport.IL1Iii IL1Iii() {
            String str;
            if (this.f7346il == 63 && (str = this.f26838ILil) != null) {
                return new I1I(this.f26837IL1Iii, str, this.f26836I1I, this.f7341IL, this.f26839Ilil, this.f7345lLi1LL, this.f7344iILLL1, this.f7342IiL, this.f7343L11I);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f7346il & 1) == 0) {
                sb.append(" pid");
            }
            if (this.f26838ILil == null) {
                sb.append(" processName");
            }
            if ((this.f7346il & 2) == 0) {
                sb.append(" reasonCode");
            }
            if ((this.f7346il & 4) == 0) {
                sb.append(" importance");
            }
            if ((this.f7346il & 8) == 0) {
                sb.append(" pss");
            }
            if ((this.f7346il & 16) == 0) {
                sb.append(" rss");
            }
            if ((this.f7346il & 32) == 0) {
                sb.append(" timestamp");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.ILil
        public CrashlyticsReport.IL1Iii.ILil ILil(List list) {
            this.f7343L11I = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.ILil
        public CrashlyticsReport.IL1Iii.ILil Ilil(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f26838ILil = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.ILil
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.IL1Iii.ILil mo6562IL(int i) {
            this.f26837IL1Iii = i;
            this.f7346il = (byte) (this.f7346il | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.ILil
        /* JADX INFO: renamed from: I丨iL */
        public CrashlyticsReport.IL1Iii.ILil mo6563IiL(long j) {
            this.f7345lLi1LL = j;
            this.f7346il = (byte) (this.f7346il | 16);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.ILil
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public CrashlyticsReport.IL1Iii.ILil mo6564L11I(long j) {
            this.f7344iILLL1 = j;
            this.f7346il = (byte) (this.f7346il | 32);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.ILil
        /* JADX INFO: renamed from: iI丨LLL1 */
        public CrashlyticsReport.IL1Iii.ILil mo6565iILLL1(int i) {
            this.f26836I1I = i;
            this.f7346il = (byte) (this.f7346il | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.ILil
        /* JADX INFO: renamed from: l丨Li1LL */
        public CrashlyticsReport.IL1Iii.ILil mo6566lLi1LL(long j) {
            this.f26839Ilil = j;
            this.f7346il = (byte) (this.f7346il | 8);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii.ILil
        /* JADX INFO: renamed from: 丨il */
        public CrashlyticsReport.IL1Iii.ILil mo6567il(String str) {
            this.f7342IiL = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.IL1Iii) {
            CrashlyticsReport.IL1Iii iL1Iii = (CrashlyticsReport.IL1Iii) obj;
            if (this.f26833IL1Iii == iL1Iii.mo6554IL() && this.f26834ILil.equals(iL1Iii.Ilil()) && this.f26832I1I == iL1Iii.mo6557iILLL1() && this.f7336IL == iL1Iii.I1I() && this.f26835Ilil == iL1Iii.mo6558lLi1LL() && this.f7340lLi1LL == iL1Iii.mo6555IiL() && this.f7339iILLL1 == iL1Iii.mo6556L11I() && ((str = this.f7337IiL) != null ? str.equals(iL1Iii.mo6559il()) : iL1Iii.mo6559il() == null) && ((list = this.f7338L11I) != null ? list.equals(iL1Iii.ILil()) : iL1Iii.ILil() == null)) {
                return true;
            }
        }
        return false;
    }

    public I1I(int i, String str, int i2, int i3, long j, long j2, long j3, String str2, List list) {
        this.f26833IL1Iii = i;
        this.f26834ILil = str;
        this.f26832I1I = i2;
        this.f7336IL = i3;
        this.f26835Ilil = j;
        this.f7340lLi1LL = j2;
        this.f7339iILLL1 = j3;
        this.f7337IiL = str2;
        this.f7338L11I = list;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii
    public int I1I() {
        return this.f7336IL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii
    public List ILil() {
        return this.f7338L11I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii
    public String Ilil() {
        return this.f26834ILil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii
    /* JADX INFO: renamed from: I丨L */
    public int mo6554IL() {
        return this.f26833IL1Iii;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii
    /* JADX INFO: renamed from: I丨iL */
    public long mo6555IiL() {
        return this.f7340lLi1LL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public long mo6556L11I() {
        return this.f7339iILLL1;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f26833IL1Iii ^ 1000003) * 1000003) ^ this.f26834ILil.hashCode()) * 1000003) ^ this.f26832I1I) * 1000003) ^ this.f7336IL) * 1000003;
        long j = this.f26835Ilil;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f7340lLi1LL;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.f7339iILLL1;
        int i3 = (i2 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        String str = this.f7337IiL;
        int iHashCode2 = (i3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f7338L11I;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1 */
    public int mo6557iILLL1() {
        return this.f26832I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL */
    public long mo6558lLi1LL() {
        return this.f26835Ilil;
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.f26833IL1Iii + ", processName=" + this.f26834ILil + ", reasonCode=" + this.f26832I1I + ", importance=" + this.f7336IL + ", pss=" + this.f26835Ilil + ", rss=" + this.f7340lLi1LL + ", timestamp=" + this.f7339iILLL1 + ", traceFile=" + this.f7337IiL + ", buildIdMappingForArch=" + this.f7338L11I + "}";
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL1Iii
    /* JADX INFO: renamed from: 丨il */
    public String mo6559il() {
        return this.f7337IiL;
    }
}
