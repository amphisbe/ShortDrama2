package I1LilL;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class iIi1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f21130I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final LL1IL f21131IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f21132ILil;

    public iIi1(Class cls, int i, int i2) {
        this(LL1IL.ILil(cls), i, i2);
    }

    public iIi1(LL1IL ll1il, int i, int i2) {
        this.f21131IL1Iii = (LL1IL) AbstractC1157lIII.I1I(ll1il, "Null dependency anInterface.");
        this.f21132ILil = i;
        this.f21130I1I = i2;
    }

    public static iIi1 IL1Iii(Class cls) {
        return new iIi1(cls, 0, 2);
    }

    public static iIi1 ILL(LL1IL ll1il) {
        return new iIi1(ll1il, 1, 0);
    }

    public static String ILil(int i) {
        if (i == 0) {
            return DevicePublicKeyStringDef.DIRECT;
        }
        if (i == 1) {
            return "provider";
        }
        if (i == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static iIi1 m167ILl(Class cls) {
        return new iIi1(cls, 1, 1);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static iIi1 m168IiL(Class cls) {
        return new iIi1(cls, 0, 0);
    }

    public static iIi1 Lil(Class cls) {
        return new iIi1(cls, 2, 0);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static iIi1 m169Ll1(Class cls) {
        return new iIi1(cls, 1, 0);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static iIi1 m170L11I(LL1IL ll1il) {
        return new iIi1(ll1il, 0, 1);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static iIi1 m171lIiI(LL1IL ll1il) {
        return new iIi1(ll1il, 1, 1);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static iIi1 m172il(Class cls) {
        return new iIi1(cls, 0, 1);
    }

    public LL1IL I1I() {
        return this.f21131IL1Iii;
    }

    public boolean Ilil() {
        return this.f21130I1I == 0;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m173IL() {
        return this.f21130I1I == 2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof iIi1) {
            iIi1 iii1 = (iIi1) obj;
            if (this.f21131IL1Iii.equals(iii1.f21131IL1Iii) && this.f21132ILil == iii1.f21132ILil && this.f21130I1I == iii1.f21130I1I) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f21131IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f21132ILil) * 1000003) ^ this.f21130I1I;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m174iILLL1() {
        return this.f21132ILil == 2;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m175lLi1LL() {
        return this.f21132ILil == 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f21131IL1Iii);
        sb.append(", type=");
        int i = this.f21132ILil;
        sb.append(i == 1 ? "required" : i == 0 ? "optional" : "set");
        sb.append(", injection=");
        sb.append(ILil(this.f21130I1I));
        sb.append("}");
        return sb.toString();
    }
}
