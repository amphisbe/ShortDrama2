package p235i;

import p235i.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class ILL extends lIlii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Integer f33469IL1Iii;

    public static final class ILil extends lIlii.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Integer f33470IL1Iii;

        @Override // p235i.lIlii.IL1Iii
        public lIlii IL1Iii() {
            return new ILL(this.f33470IL1Iii);
        }

        @Override // p235i.lIlii.IL1Iii
        public lIlii.IL1Iii ILil(Integer num) {
            this.f33470IL1Iii = num;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lIlii)) {
            return false;
        }
        Integer num = this.f33469IL1Iii;
        Integer numILil = ((lIlii) obj).ILil();
        return num == null ? numILil == null : num.equals(numILil);
    }

    public ILL(Integer num) {
        this.f33469IL1Iii = num;
    }

    @Override // p235i.lIlii
    public Integer ILil() {
        return this.f33469IL1Iii;
    }

    public int hashCode() {
        Integer num = this.f33469IL1Iii;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f33469IL1Iii + "}";
    }
}
