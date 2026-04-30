package freemarker.template;

import p042L1ll.IiL;

/* JADX INFO: renamed from: freemarker.template.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class iILLL1 extends IiL {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f15108I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f15109ILLIi;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f15110li11;

    public boolean I11li1() {
        return this.f15110li11;
    }

    public boolean iIi1() {
        return this.f15109ILLIi;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public boolean m9958lL() {
        return this.f15108I1L11L;
    }

    public iILLL1(Version version) {
        boolean z;
        super(IL.llI(version), true);
        if (m1715IL().intValue() >= IIiI.f29788Ilil) {
            z = true;
        } else {
            z = false;
        }
        this.f15108I1L11L = z;
        this.f15109ILLIi = true;
    }

    @Override // p042L1ll.IiL
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        iILLL1 iilll1 = (iILLL1) obj;
        if (this.f15108I1L11L != iilll1.m9958lL() || this.f15109ILLIi != iilll1.f15109ILLIi || this.f15110li11 != iilll1.f15110li11) {
            return false;
        }
        return true;
    }

    @Override // p042L1ll.IiL
    public int hashCode() {
        int i;
        int i2;
        int iHashCode = super.hashCode() * 31;
        int i3 = 1237;
        if (this.f15108I1L11L) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i4 = (iHashCode + i) * 31;
        if (this.f15109ILLIi) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i5 = (i4 + i2) * 31;
        if (this.f15110li11) {
            i3 = 1231;
        }
        return i5 + i3;
    }
}
