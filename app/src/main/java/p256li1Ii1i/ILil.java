package p256li1Ii1i;

import L1li1.AbstractC1233il;
import L1li1.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ILil extends Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final AbstractC1233il f33682I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f33683IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final llL1ii f33684ILil;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Ll1) {
            Ll1 ll1 = (Ll1) obj;
            if (this.f33683IL1Iii == ll1.I1I() && this.f33684ILil.equals(ll1.mo16451IL()) && this.f33682I1I.equals(ll1.ILil())) {
                return true;
            }
        }
        return false;
    }

    @Override // p256li1Ii1i.Ll1
    public long I1I() {
        return this.f33683IL1Iii;
    }

    @Override // p256li1Ii1i.Ll1
    public AbstractC1233il ILil() {
        return this.f33682I1I;
    }

    @Override // p256li1Ii1i.Ll1
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public llL1ii mo16451IL() {
        return this.f33684ILil;
    }

    public int hashCode() {
        long j = this.f33683IL1Iii;
        return ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f33684ILil.hashCode()) * 1000003) ^ this.f33682I1I.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f33683IL1Iii + ", transportContext=" + this.f33684ILil + ", event=" + this.f33682I1I + "}";
    }

    public ILil(long j, llL1ii lll1ii, AbstractC1233il abstractC1233il) {
        this.f33683IL1Iii = j;
        if (lll1ii != null) {
            this.f33684ILil = lll1ii;
            if (abstractC1233il != null) {
                this.f33682I1I = abstractC1233il;
                return;
            }
            throw new NullPointerException("Null event");
        }
        throw new NullPointerException("Null transportContext");
    }
}
