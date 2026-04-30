package p123iliiL;

import com.google.android.datatransport.Priority;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class IL1Iii extends IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Priority f30444I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Integer f30445IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Object f30446ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final iILLL1 f15824IL;

    @Override // p123iliiL.IL
    public lLi1LL ILil() {
        return null;
    }

    public boolean equals(Object obj) {
        iILLL1 iilll1;
        if (obj == this) {
            return true;
        }
        if (obj instanceof IL) {
            IL il2 = (IL) obj;
            Integer num = this.f30445IL1Iii;
            if (num != null ? num.equals(il2.IL1Iii()) : il2.IL1Iii() == null) {
                if (this.f30446ILil.equals(il2.I1I()) && this.f30444I1I.equals(il2.mo10706IL()) && ((iilll1 = this.f15824IL) != null ? iilll1.equals(il2.Ilil()) : il2.Ilil() == null)) {
                    il2.ILil();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p123iliiL.IL
    public Object I1I() {
        return this.f30446ILil;
    }

    @Override // p123iliiL.IL
    public Integer IL1Iii() {
        return this.f30445IL1Iii;
    }

    @Override // p123iliiL.IL
    public iILLL1 Ilil() {
        return this.f15824IL;
    }

    @Override // p123iliiL.IL
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Priority mo10706IL() {
        return this.f30444I1I;
    }

    public int hashCode() {
        Integer num = this.f30445IL1Iii;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f30446ILil.hashCode()) * 1000003) ^ this.f30444I1I.hashCode()) * 1000003;
        iILLL1 iilll1 = this.f15824IL;
        return (iHashCode ^ (iilll1 != null ? iilll1.hashCode() : 0)) * 1000003;
    }

    public String toString() {
        return "Event{code=" + this.f30445IL1Iii + ", payload=" + this.f30446ILil + ", priority=" + this.f30444I1I + ", productData=" + this.f15824IL + ", eventContext=" + ((Object) null) + "}";
    }

    public IL1Iii(Integer num, Object obj, Priority priority, iILLL1 iilll1, lLi1LL lli1ll) {
        this.f30445IL1Iii = num;
        if (obj != null) {
            this.f30446ILil = obj;
            if (priority != null) {
                this.f30444I1I = priority;
                this.f15824IL = iilll1;
                return;
            }
            throw new NullPointerException("Null priority");
        }
        throw new NullPointerException("Null payload");
    }
}
