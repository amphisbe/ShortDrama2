package p123iliiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ILil extends iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Integer f30447IL1Iii;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof iILLL1)) {
            return false;
        }
        Integer num = this.f30447IL1Iii;
        Integer numIL1Iii = ((iILLL1) obj).IL1Iii();
        return num == null ? numIL1Iii == null : num.equals(numIL1Iii);
    }

    @Override // p123iliiL.iILLL1
    public Integer IL1Iii() {
        return this.f30447IL1Iii;
    }

    public int hashCode() {
        Integer num = this.f30447IL1Iii;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ProductData{productId=" + this.f30447IL1Iii + "}";
    }

    public ILil(Integer num) {
        this.f30447IL1Iii = num;
    }
}
