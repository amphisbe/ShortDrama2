package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Ll1 extends CrashlyticsReport.lLi1LL.I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f26974I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f26975IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f26976ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final long f26977Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f7429IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final String f7430IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final String f7431L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f7432iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f7433lLi1LL;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.Ll丨1$ILil */
    public static final class ILil extends CrashlyticsReport.lLi1LL.I1I.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f26978I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f26979IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f26980ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public long f26981Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public long f7434IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public String f7435IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public String f7436L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f7437iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f7438lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public byte f7439il;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I.IL1Iii
        public CrashlyticsReport.lLi1LL.I1I.IL1Iii I1I(int i) {
            this.f26978I1I = i;
            this.f7439il = (byte) (this.f7439il | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I.IL1Iii
        public CrashlyticsReport.lLi1LL.I1I IL1Iii() {
            String str;
            String str2;
            String str3;
            if (this.f7439il == 63 && (str = this.f26980ILil) != null && (str2 = this.f7435IiL) != null && (str3 = this.f7436L11I) != null) {
                return new Ll1(this.f26979IL1Iii, str, this.f26978I1I, this.f7434IL, this.f26981Ilil, this.f7438lLi1LL, this.f7437iILLL1, str2, str3);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f7439il & 1) == 0) {
                sb.append(" arch");
            }
            if (this.f26980ILil == null) {
                sb.append(" model");
            }
            if ((this.f7439il & 2) == 0) {
                sb.append(" cores");
            }
            if ((this.f7439il & 4) == 0) {
                sb.append(" ram");
            }
            if ((this.f7439il & 8) == 0) {
                sb.append(" diskSpace");
            }
            if ((this.f7439il & 16) == 0) {
                sb.append(" simulator");
            }
            if ((this.f7439il & 32) == 0) {
                sb.append(" state");
            }
            if (this.f7435IiL == null) {
                sb.append(" manufacturer");
            }
            if (this.f7436L11I == null) {
                sb.append(" modelClass");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I.IL1Iii
        public CrashlyticsReport.lLi1LL.I1I.IL1Iii ILil(int i) {
            this.f26979IL1Iii = i;
            this.f7439il = (byte) (this.f7439il | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I.IL1Iii
        public CrashlyticsReport.lLi1LL.I1I.IL1Iii Ilil(String str) {
            if (str == null) {
                throw new NullPointerException("Null manufacturer");
            }
            this.f7435IiL = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I.IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public CrashlyticsReport.lLi1LL.I1I.IL1Iii mo6593IL(long j) {
            this.f26981Ilil = j;
            this.f7439il = (byte) (this.f7439il | 8);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I.IL1Iii
        /* JADX INFO: renamed from: I丨iL */
        public CrashlyticsReport.lLi1LL.I1I.IL1Iii mo6594IiL(long j) {
            this.f7434IL = j;
            this.f7439il = (byte) (this.f7439il | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I.IL1Iii
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public CrashlyticsReport.lLi1LL.I1I.IL1Iii mo6595L11I(boolean z) {
            this.f7438lLi1LL = z;
            this.f7439il = (byte) (this.f7439il | 16);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I.IL1Iii
        /* JADX INFO: renamed from: iI丨LLL1 */
        public CrashlyticsReport.lLi1LL.I1I.IL1Iii mo6596iILLL1(String str) {
            if (str == null) {
                throw new NullPointerException("Null modelClass");
            }
            this.f7436L11I = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I.IL1Iii
        /* JADX INFO: renamed from: l丨Li1LL */
        public CrashlyticsReport.lLi1LL.I1I.IL1Iii mo6597lLi1LL(String str) {
            if (str == null) {
                throw new NullPointerException("Null model");
            }
            this.f26980ILil = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I.IL1Iii
        /* JADX INFO: renamed from: 丨il */
        public CrashlyticsReport.lLi1LL.I1I.IL1Iii mo6598il(int i) {
            this.f7437iILLL1 = i;
            this.f7439il = (byte) (this.f7439il | 32);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.lLi1LL.I1I) {
            CrashlyticsReport.lLi1LL.I1I i1i = (CrashlyticsReport.lLi1LL.I1I) obj;
            if (this.f26975IL1Iii == i1i.ILil() && this.f26976ILil.equals(i1i.mo6591lLi1LL()) && this.f26974I1I == i1i.I1I() && this.f7429IL == i1i.mo6588IiL() && this.f26977Ilil == i1i.mo6587IL() && this.f7433lLi1LL == i1i.mo6592il() && this.f7432iILLL1 == i1i.mo6589L11I() && this.f7430IiL.equals(i1i.Ilil()) && this.f7431L11I.equals(i1i.mo6590iILLL1())) {
                return true;
            }
        }
        return false;
    }

    public Ll1(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
        this.f26975IL1Iii = i;
        this.f26976ILil = str;
        this.f26974I1I = i2;
        this.f7429IL = j;
        this.f26977Ilil = j2;
        this.f7433lLi1LL = z;
        this.f7432iILLL1 = i3;
        this.f7430IiL = str2;
        this.f7431L11I = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I
    public int I1I() {
        return this.f26974I1I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I
    public int ILil() {
        return this.f26975IL1Iii;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I
    public String Ilil() {
        return this.f7430IiL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I
    /* JADX INFO: renamed from: I丨L */
    public long mo6587IL() {
        return this.f26977Ilil;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I
    /* JADX INFO: renamed from: I丨iL */
    public long mo6588IiL() {
        return this.f7429IL;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public int mo6589L11I() {
        return this.f7432iILLL1;
    }

    public int hashCode() {
        int iHashCode = (((((this.f26975IL1Iii ^ 1000003) * 1000003) ^ this.f26976ILil.hashCode()) * 1000003) ^ this.f26974I1I) * 1000003;
        long j = this.f7429IL;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f26977Ilil;
        return ((((((((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ (this.f7433lLi1LL ? 1231 : 1237)) * 1000003) ^ this.f7432iILLL1) * 1000003) ^ this.f7430IiL.hashCode()) * 1000003) ^ this.f7431L11I.hashCode();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I
    /* JADX INFO: renamed from: iI丨LLL1 */
    public String mo6590iILLL1() {
        return this.f7431L11I;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I
    /* JADX INFO: renamed from: l丨Li1LL */
    public String mo6591lLi1LL() {
        return this.f26976ILil;
    }

    public String toString() {
        return "Device{arch=" + this.f26975IL1Iii + ", model=" + this.f26976ILil + ", cores=" + this.f26974I1I + ", ram=" + this.f7429IL + ", diskSpace=" + this.f26977Ilil + ", simulator=" + this.f7433lLi1LL + ", state=" + this.f7432iILLL1 + ", manufacturer=" + this.f7430IiL + ", modelClass=" + this.f7431L11I + "}";
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.lLi1LL.I1I
    /* JADX INFO: renamed from: 丨il */
    public boolean mo6592il() {
        return this.f7433lLi1LL;
    }
}
