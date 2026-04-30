package p235i;

import com.google.android.datatransport.cct.internal.ComplianceData;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import java.util.Arrays;
import p235i.iIlLiL;

/* JADX INFO: renamed from: 丨i.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class lIiI extends iIlLiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ComplianceData f33493I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f33494IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Integer f33495ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final byte[] f33496Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f19749IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final NetworkConnectionInfo f19750IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final llL1ii f19751L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final long f19752iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f19753lLi1LL;

    /* JADX INFO: renamed from: 丨i.lIi丨I$ILil */
    public static final class ILil extends iIlLiL.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public ComplianceData f33497I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Long f33498IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Integer f33499ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public byte[] f33500Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Long f19754IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public NetworkConnectionInfo f19755IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public llL1ii f19756L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public Long f19757iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public String f19758lLi1LL;

        @Override // 丨i.iIlLiL.IL1Iii
        public iIlLiL.IL1Iii I1I(Integer num) {
            this.f33499ILil = num;
            return this;
        }

        @Override // 丨i.iIlLiL.IL1Iii
        public iIlLiL IL1Iii() {
            String str = "";
            if (this.f33498IL1Iii == null) {
                str = " eventTimeMs";
            }
            if (this.f19754IL == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f19757iILLL1 == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new lIiI(this.f33498IL1Iii.longValue(), this.f33499ILil, this.f33497I1I, this.f19754IL.longValue(), this.f33500Ilil, this.f19758lLi1LL, this.f19757iILLL1.longValue(), this.f19755IiL, this.f19756L11I);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // 丨i.iIlLiL.IL1Iii
        public iIlLiL.IL1Iii ILil(ComplianceData complianceData) {
            this.f33497I1I = complianceData;
            return this;
        }

        @Override // 丨i.iIlLiL.IL1Iii
        /* JADX INFO: renamed from: I丨iL */
        public iIlLiL.IL1Iii mo16308IiL(byte[] bArr) {
            this.f33500Ilil = bArr;
            return this;
        }

        @Override // 丨i.iIlLiL.IL1Iii
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public iIlLiL.IL1Iii mo16309L11I(String str) {
            this.f19758lLi1LL = str;
            return this;
        }

        @Override // 丨i.iIlLiL.IL1Iii
        /* JADX INFO: renamed from: iI丨LLL1 */
        public iIlLiL.IL1Iii mo16310iILLL1(NetworkConnectionInfo networkConnectionInfo) {
            this.f19755IiL = networkConnectionInfo;
            return this;
        }

        @Override // 丨i.iIlLiL.IL1Iii
        /* JADX INFO: renamed from: l丨Li1LL */
        public iIlLiL.IL1Iii mo16311lLi1LL(llL1ii lll1ii) {
            this.f19756L11I = lll1ii;
            return this;
        }

        @Override // 丨i.iIlLiL.IL1Iii
        public iIlLiL.IL1Iii Ilil(long j) {
            this.f19754IL = Long.valueOf(j);
            return this;
        }

        @Override // 丨i.iIlLiL.IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public iIlLiL.IL1Iii mo16307IL(long j) {
            this.f33498IL1Iii = Long.valueOf(j);
            return this;
        }

        @Override // 丨i.iIlLiL.IL1Iii
        /* JADX INFO: renamed from: 丨il */
        public iIlLiL.IL1Iii mo16312il(long j) {
            this.f19757iILLL1 = Long.valueOf(j);
            return this;
        }
    }

    public boolean equals(Object obj) {
        Integer num;
        ComplianceData complianceData;
        String str;
        NetworkConnectionInfo networkConnectionInfo;
        llL1ii lll1ii;
        if (obj == this) {
            return true;
        }
        if (obj instanceof iIlLiL) {
            iIlLiL iillil = (iIlLiL) obj;
            if (this.f33494IL1Iii == iillil.mo16301IL() && ((num = this.f33495ILil) != null ? num.equals(iillil.I1I()) : iillil.I1I() == null) && ((complianceData = this.f33493I1I) != null ? complianceData.equals(iillil.ILil()) : iillil.ILil() == null) && this.f19749IL == iillil.Ilil()) {
                if (Arrays.equals(this.f33496Ilil, iillil instanceof lIiI ? ((lIiI) iillil).f33496Ilil : iillil.mo16302IiL()) && ((str = this.f19753lLi1LL) != null ? str.equals(iillil.mo16303L11I()) : iillil.mo16303L11I() == null) && this.f19752iILLL1 == iillil.mo16306il() && ((networkConnectionInfo = this.f19750IiL) != null ? networkConnectionInfo.equals(iillil.mo16304iILLL1()) : iillil.mo16304iILLL1() == null) && ((lll1ii = this.f19751L11I) != null ? lll1ii.equals(iillil.mo16305lLi1LL()) : iillil.mo16305lLi1LL() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public lIiI(long j, Integer num, ComplianceData complianceData, long j2, byte[] bArr, String str, long j3, NetworkConnectionInfo networkConnectionInfo, llL1ii lll1ii) {
        this.f33494IL1Iii = j;
        this.f33495ILil = num;
        this.f33493I1I = complianceData;
        this.f19749IL = j2;
        this.f33496Ilil = bArr;
        this.f19753lLi1LL = str;
        this.f19752iILLL1 = j3;
        this.f19750IiL = networkConnectionInfo;
        this.f19751L11I = lll1ii;
    }

    @Override // p235i.iIlLiL
    public Integer I1I() {
        return this.f33495ILil;
    }

    @Override // p235i.iIlLiL
    public ComplianceData ILil() {
        return this.f33493I1I;
    }

    @Override // p235i.iIlLiL
    public long Ilil() {
        return this.f19749IL;
    }

    @Override // p235i.iIlLiL
    /* JADX INFO: renamed from: I丨L */
    public long mo16301IL() {
        return this.f33494IL1Iii;
    }

    @Override // p235i.iIlLiL
    /* JADX INFO: renamed from: I丨iL */
    public byte[] mo16302IiL() {
        return this.f33496Ilil;
    }

    @Override // p235i.iIlLiL
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public String mo16303L11I() {
        return this.f19753lLi1LL;
    }

    public int hashCode() {
        long j = this.f33494IL1Iii;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f33495ILil;
        int iHashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        ComplianceData complianceData = this.f33493I1I;
        int iHashCode2 = complianceData == null ? 0 : complianceData.hashCode();
        long j2 = this.f19749IL;
        int iHashCode3 = (((((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f33496Ilil)) * 1000003;
        String str = this.f19753lLi1LL;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        long j3 = this.f19752iILLL1;
        int i2 = (((iHashCode3 ^ iHashCode4) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        NetworkConnectionInfo networkConnectionInfo = this.f19750IiL;
        int iHashCode5 = (i2 ^ (networkConnectionInfo == null ? 0 : networkConnectionInfo.hashCode())) * 1000003;
        llL1ii lll1ii = this.f19751L11I;
        return iHashCode5 ^ (lll1ii != null ? lll1ii.hashCode() : 0);
    }

    @Override // p235i.iIlLiL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public NetworkConnectionInfo mo16304iILLL1() {
        return this.f19750IiL;
    }

    @Override // p235i.iIlLiL
    /* JADX INFO: renamed from: l丨Li1LL */
    public llL1ii mo16305lLi1LL() {
        return this.f19751L11I;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f33494IL1Iii + ", eventCode=" + this.f33495ILil + ", complianceData=" + this.f33493I1I + ", eventUptimeMs=" + this.f19749IL + ", sourceExtension=" + Arrays.toString(this.f33496Ilil) + ", sourceExtensionJsonProto3=" + this.f19753lLi1LL + ", timezoneOffsetSeconds=" + this.f19752iILLL1 + ", networkConnectionInfo=" + this.f19750IiL + ", experimentIds=" + this.f19751L11I + "}";
    }

    @Override // p235i.iIlLiL
    /* JADX INFO: renamed from: 丨il */
    public long mo16306il() {
        return this.f19752iILLL1;
    }
}
