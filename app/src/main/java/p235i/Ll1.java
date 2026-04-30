package p235i;

import p235i.iIi1;

/* JADX INFO: renamed from: 丨i.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class Ll1 extends iIi1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lIlii f33490IL1Iii;

    /* JADX INFO: renamed from: 丨i.Ll丨1$ILil */
    public static final class ILil extends iIi1.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public lIlii f33491IL1Iii;

        @Override // 丨i.iIi1.IL1Iii
        public iIi1 IL1Iii() {
            return new Ll1(this.f33491IL1Iii);
        }

        @Override // 丨i.iIi1.IL1Iii
        public iIi1.IL1Iii ILil(lIlii lilii) {
            this.f33491IL1Iii = lilii;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof iIi1)) {
            return false;
        }
        lIlii lilii = this.f33490IL1Iii;
        lIlii liliiILil = ((iIi1) obj).ILil();
        return lilii == null ? liliiILil == null : lilii.equals(liliiILil);
    }

    public Ll1(lIlii lilii) {
        this.f33490IL1Iii = lilii;
    }

    @Override // p235i.iIi1
    public lIlii ILil() {
        return this.f33490IL1Iii;
    }

    public int hashCode() {
        lIlii lilii = this.f33490IL1Iii;
        return (lilii == null ? 0 : lilii.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f33490IL1Iii + "}";
    }
}
