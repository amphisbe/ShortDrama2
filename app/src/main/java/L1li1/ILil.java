package L1li1;

import L1li1.AbstractC1233il;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ILil extends AbstractC1233il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final L11I f22198I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f22199IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Integer f22200ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final long f22201Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f1085IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final String f1086IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final byte[] f1087L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Integer f1088iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Map f1089lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final byte[] f1090il;

    /* JADX INFO: renamed from: L1li1.ILil$ILil, reason: collision with other inner class name */
    public static final class C0036ILil extends AbstractC1233il.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public L11I f22202I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f22203IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Integer f22204ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public Long f22205Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Long f1091IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public String f1092IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public byte[] f1093L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public Integer f1094iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public Map f1095lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public byte[] f1096il;

        @Override // L1li1.AbstractC1233il.IL1Iii
        public AbstractC1233il.IL1Iii ILL(byte[] bArr) {
            this.f1096il = bArr;
            return this;
        }

        @Override // L1li1.AbstractC1233il.IL1Iii
        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public AbstractC1233il.IL1Iii mo1657ILl(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f22203IL1Iii = str;
            return this;
        }

        @Override // L1li1.AbstractC1233il.IL1Iii
        public Map Ilil() {
            Map map = this.f1095lLi1LL;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // L1li1.AbstractC1233il.IL1Iii
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public AbstractC1233il mo1658IL() {
            String str = "";
            if (this.f22203IL1Iii == null) {
                str = " transportName";
            }
            if (this.f22202I1I == null) {
                str = str + " encodedPayload";
            }
            if (this.f1091IL == null) {
                str = str + " eventMillis";
            }
            if (this.f22205Ilil == null) {
                str = str + " uptimeMillis";
            }
            if (this.f1095lLi1LL == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new ILil(this.f22203IL1Iii, this.f22204ILil, this.f22202I1I, this.f1091IL.longValue(), this.f22205Ilil.longValue(), this.f1095lLi1LL, this.f1094iILLL1, this.f1092IiL, this.f1093L11I, this.f1096il);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // L1li1.AbstractC1233il.IL1Iii
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public AbstractC1233il.IL1Iii mo1659IiL(L11I l11i) {
            if (l11i == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f22202I1I = l11i;
            return this;
        }

        @Override // L1li1.AbstractC1233il.IL1Iii
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public AbstractC1233il.IL1Iii mo1660Ll1(Integer num) {
            this.f1094iILLL1 = num;
            return this;
        }

        @Override // L1li1.AbstractC1233il.IL1Iii
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public AbstractC1233il.IL1Iii mo1662iILLL1(Integer num) {
            this.f22204ILil = num;
            return this;
        }

        @Override // L1li1.AbstractC1233il.IL1Iii
        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public AbstractC1233il.IL1Iii mo1663lIiI(String str) {
            this.f1092IiL = str;
            return this;
        }

        @Override // L1li1.AbstractC1233il.IL1Iii
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public AbstractC1233il.IL1Iii mo1664lLi1LL(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f1095lLi1LL = map;
            return this;
        }

        @Override // L1li1.AbstractC1233il.IL1Iii
        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public AbstractC1233il.IL1Iii mo1665il(byte[] bArr) {
            this.f1093L11I = bArr;
            return this;
        }

        @Override // L1li1.AbstractC1233il.IL1Iii
        public AbstractC1233il.IL1Iii Lil(long j) {
            this.f22205Ilil = Long.valueOf(j);
            return this;
        }

        @Override // L1li1.AbstractC1233il.IL1Iii
        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public AbstractC1233il.IL1Iii mo1661L11I(long j) {
            this.f1091IL = Long.valueOf(j);
            return this;
        }
    }

    public boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1233il) {
            AbstractC1233il abstractC1233il = (AbstractC1233il) obj;
            if (this.f22199IL1Iii.equals(abstractC1233il.mo1650ILl()) && ((num = this.f22200ILil) != null ? num.equals(abstractC1233il.mo1651IL()) : abstractC1233il.mo1651IL() == null) && this.f22198I1I.equals(abstractC1233il.Ilil()) && this.f1085IL == abstractC1233il.mo1656lLi1LL() && this.f22201Ilil == abstractC1233il.Lil() && this.f1089lLi1LL.equals(abstractC1233il.I1I()) && ((num2 = this.f1088iILLL1) != null ? num2.equals(abstractC1233il.mo1653Ll1()) : abstractC1233il.mo1653Ll1() == null) && ((str = this.f1086IiL) != null ? str.equals(abstractC1233il.mo1655lIiI()) : abstractC1233il.mo1655lIiI() == null)) {
                boolean z = abstractC1233il instanceof ILil;
                if (Arrays.equals(this.f1087L11I, z ? ((ILil) abstractC1233il).f1087L11I : abstractC1233il.mo1654iILLL1())) {
                    if (Arrays.equals(this.f1090il, z ? ((ILil) abstractC1233il).f1090il : abstractC1233il.mo1652IiL())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public ILil(String str, Integer num, L11I l11i, long j, long j2, Map map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f22199IL1Iii = str;
        this.f22200ILil = num;
        this.f22198I1I = l11i;
        this.f1085IL = j;
        this.f22201Ilil = j2;
        this.f1089lLi1LL = map;
        this.f1088iILLL1 = num2;
        this.f1086IiL = str2;
        this.f1087L11I = bArr;
        this.f1090il = bArr2;
    }

    @Override // L1li1.AbstractC1233il
    public Map I1I() {
        return this.f1089lLi1LL;
    }

    @Override // L1li1.AbstractC1233il
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public String mo1650ILl() {
        return this.f22199IL1Iii;
    }

    @Override // L1li1.AbstractC1233il
    public L11I Ilil() {
        return this.f22198I1I;
    }

    @Override // L1li1.AbstractC1233il
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Integer mo1651IL() {
        return this.f22200ILil;
    }

    @Override // L1li1.AbstractC1233il
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public byte[] mo1652IiL() {
        return this.f1090il;
    }

    @Override // L1li1.AbstractC1233il
    public long Lil() {
        return this.f22201Ilil;
    }

    @Override // L1li1.AbstractC1233il
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Integer mo1653Ll1() {
        return this.f1088iILLL1;
    }

    public int hashCode() {
        int iHashCode = (this.f22199IL1Iii.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f22200ILil;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f22198I1I.hashCode()) * 1000003;
        long j = this.f1085IL;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f22201Ilil;
        int iHashCode3 = (((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f1089lLi1LL.hashCode()) * 1000003;
        Integer num2 = this.f1088iILLL1;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f1086IiL;
        return ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f1087L11I)) * 1000003) ^ Arrays.hashCode(this.f1090il);
    }

    @Override // L1li1.AbstractC1233il
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public byte[] mo1654iILLL1() {
        return this.f1087L11I;
    }

    @Override // L1li1.AbstractC1233il
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public String mo1655lIiI() {
        return this.f1086IiL;
    }

    @Override // L1li1.AbstractC1233il
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long mo1656lLi1LL() {
        return this.f1085IL;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f22199IL1Iii + ", code=" + this.f22200ILil + ", encodedPayload=" + this.f22198I1I + ", eventMillis=" + this.f1085IL + ", uptimeMillis=" + this.f22201Ilil + ", autoMetadata=" + this.f1089lLi1LL + ", productId=" + this.f1088iILLL1 + ", pseudonymousId=" + this.f1086IiL + ", experimentIdsClear=" + Arrays.toString(this.f1087L11I) + ", experimentIdsEncrypted=" + Arrays.toString(this.f1090il) + "}";
    }
}
