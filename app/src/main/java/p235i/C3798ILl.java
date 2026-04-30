package p235i;

import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import java.util.List;
import p235i.I11li1;

/* JADX INFO: renamed from: 丨i.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class C3798ILl extends I11li1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ClientInfo f33471I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f33472IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f33473ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f33474Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Integer f19729IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final QosTier f19730iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final List f19731lLi1LL;

    /* JADX INFO: renamed from: 丨i.IL丨丨l$ILil */
    public static final class ILil extends I11li1.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public ClientInfo f33475I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Long f33476IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Long f33477ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public String f33478Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Integer f19732IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public QosTier f19733iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public List f19734lLi1LL;

        @Override // 丨i.I11li1.IL1Iii
        public I11li1.IL1Iii I1I(List list) {
            this.f19734lLi1LL = list;
            return this;
        }

        @Override // 丨i.I11li1.IL1Iii
        public I11li1 IL1Iii() {
            String str = "";
            if (this.f33476IL1Iii == null) {
                str = " requestTimeMs";
            }
            if (this.f33477ILil == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new C3798ILl(this.f33476IL1Iii.longValue(), this.f33477ILil.longValue(), this.f33475I1I, this.f19732IL, this.f33478Ilil, this.f19734lLi1LL, this.f19733iILLL1);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // 丨i.I11li1.IL1Iii
        public I11li1.IL1Iii ILil(ClientInfo clientInfo) {
            this.f33475I1I = clientInfo;
            return this;
        }

        @Override // 丨i.I11li1.IL1Iii
        public I11li1.IL1Iii Ilil(String str) {
            this.f33478Ilil = str;
            return this;
        }

        @Override // 丨i.I11li1.IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public I11li1.IL1Iii mo16278IL(Integer num) {
            this.f19732IL = num;
            return this;
        }

        @Override // 丨i.I11li1.IL1Iii
        /* JADX INFO: renamed from: l丨Li1LL */
        public I11li1.IL1Iii mo16282lLi1LL(QosTier qosTier) {
            this.f19733iILLL1 = qosTier;
            return this;
        }

        @Override // 丨i.I11li1.IL1Iii
        /* JADX INFO: renamed from: I丨iL */
        public I11li1.IL1Iii mo16279IiL(long j) {
            this.f33477ILil = Long.valueOf(j);
            return this;
        }

        @Override // 丨i.I11li1.IL1Iii
        /* JADX INFO: renamed from: iI丨LLL1 */
        public I11li1.IL1Iii mo16281iILLL1(long j) {
            this.f33476IL1Iii = Long.valueOf(j);
            return this;
        }
    }

    public boolean equals(Object obj) {
        ClientInfo clientInfo;
        Integer num;
        String str;
        List list;
        QosTier qosTier;
        if (obj == this) {
            return true;
        }
        if (obj instanceof I11li1) {
            I11li1 i11li1 = (I11li1) obj;
            if (this.f33472IL1Iii == i11li1.mo16276iILLL1() && this.f33473ILil == i11li1.mo16275IiL() && ((clientInfo = this.f33471I1I) != null ? clientInfo.equals(i11li1.ILil()) : i11li1.ILil() == null) && ((num = this.f19729IL) != null ? num.equals(i11li1.mo16274IL()) : i11li1.mo16274IL() == null) && ((str = this.f33474Ilil) != null ? str.equals(i11li1.Ilil()) : i11li1.Ilil() == null) && ((list = this.f19731lLi1LL) != null ? list.equals(i11li1.I1I()) : i11li1.I1I() == null) && ((qosTier = this.f19730iILLL1) != null ? qosTier.equals(i11li1.mo16277lLi1LL()) : i11li1.mo16277lLi1LL() == null)) {
                return true;
            }
        }
        return false;
    }

    public C3798ILl(long j, long j2, ClientInfo clientInfo, Integer num, String str, List list, QosTier qosTier) {
        this.f33472IL1Iii = j;
        this.f33473ILil = j2;
        this.f33471I1I = clientInfo;
        this.f19729IL = num;
        this.f33474Ilil = str;
        this.f19731lLi1LL = list;
        this.f19730iILLL1 = qosTier;
    }

    @Override // p235i.I11li1
    public List I1I() {
        return this.f19731lLi1LL;
    }

    @Override // p235i.I11li1
    public ClientInfo ILil() {
        return this.f33471I1I;
    }

    @Override // p235i.I11li1
    public String Ilil() {
        return this.f33474Ilil;
    }

    @Override // p235i.I11li1
    /* JADX INFO: renamed from: I丨L */
    public Integer mo16274IL() {
        return this.f19729IL;
    }

    @Override // p235i.I11li1
    /* JADX INFO: renamed from: I丨iL */
    public long mo16275IiL() {
        return this.f33473ILil;
    }

    public int hashCode() {
        long j = this.f33472IL1Iii;
        long j2 = this.f33473ILil;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        ClientInfo clientInfo = this.f33471I1I;
        int iHashCode = (i ^ (clientInfo == null ? 0 : clientInfo.hashCode())) * 1000003;
        Integer num = this.f19729IL;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f33474Ilil;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f19731lLi1LL;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier qosTier = this.f19730iILLL1;
        return iHashCode4 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    @Override // p235i.I11li1
    /* JADX INFO: renamed from: iI丨LLL1 */
    public long mo16276iILLL1() {
        return this.f33472IL1Iii;
    }

    @Override // p235i.I11li1
    /* JADX INFO: renamed from: l丨Li1LL */
    public QosTier mo16277lLi1LL() {
        return this.f19730iILLL1;
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f33472IL1Iii + ", requestUptimeMs=" + this.f33473ILil + ", clientInfo=" + this.f33471I1I + ", logSource=" + this.f19729IL + ", logSourceName=" + this.f33474Ilil + ", logEvents=" + this.f19731lLi1LL + ", qosTier=" + this.f19730iILLL1 + "}";
    }
}
