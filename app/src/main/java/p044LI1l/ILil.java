package p044LI1l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ILil extends AbstractC1249il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f22385I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f22386ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f22387Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f1265IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final long f1266lLi1LL;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1249il) {
            AbstractC1249il abstractC1249il = (AbstractC1249il) obj;
            if (this.f22386ILil.equals(abstractC1249il.Ilil()) && this.f22385I1I.equals(abstractC1249il.I1I()) && this.f1265IL.equals(abstractC1249il.mo1823IL()) && this.f22387Ilil.equals(abstractC1249il.mo1824iILLL1()) && this.f1266lLi1LL == abstractC1249il.mo1825lLi1LL()) {
                return true;
            }
        }
        return false;
    }

    @Override // p044LI1l.AbstractC1249il
    public String I1I() {
        return this.f22385I1I;
    }

    @Override // p044LI1l.AbstractC1249il
    public String Ilil() {
        return this.f22386ILil;
    }

    @Override // p044LI1l.AbstractC1249il
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String mo1823IL() {
        return this.f1265IL;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f22386ILil.hashCode() ^ 1000003) * 1000003) ^ this.f22385I1I.hashCode()) * 1000003) ^ this.f1265IL.hashCode()) * 1000003) ^ this.f22387Ilil.hashCode()) * 1000003;
        long j = this.f1266lLi1LL;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    @Override // p044LI1l.AbstractC1249il
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String mo1824iILLL1() {
        return this.f22387Ilil;
    }

    @Override // p044LI1l.AbstractC1249il
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long mo1825lLi1LL() {
        return this.f1266lLi1LL;
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f22386ILil + ", parameterKey=" + this.f22385I1I + ", parameterValue=" + this.f1265IL + ", variantId=" + this.f22387Ilil + ", templateVersion=" + this.f1266lLi1LL + "}";
    }

    public ILil(String str, String str2, String str3, String str4, long j) {
        if (str != null) {
            this.f22386ILil = str;
            if (str2 != null) {
                this.f22385I1I = str2;
                if (str3 != null) {
                    this.f1265IL = str3;
                    if (str4 != null) {
                        this.f22387Ilil = str4;
                        this.f1266lLi1LL = j;
                        return;
                    }
                    throw new NullPointerException("Null variantId");
                }
                throw new NullPointerException("Null parameterValue");
            }
            throw new NullPointerException("Null parameterKey");
        }
        throw new NullPointerException("Null rolloutId");
    }
}
