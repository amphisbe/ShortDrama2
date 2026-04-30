package p019IlILil;

/* JADX INFO: renamed from: IlIL丨il.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class LlLLL extends AbstractC1198lIII {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f21756IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f21757ILil;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1198lIII) {
            AbstractC1198lIII abstractC1198lIII = (AbstractC1198lIII) obj;
            if (this.f21756IL1Iii == abstractC1198lIII.IL1Iii() && this.f21757ILil == abstractC1198lIII.ILil()) {
                return true;
            }
        }
        return false;
    }

    @Override // p019IlILil.AbstractC1198lIII
    public final int IL1Iii() {
        return this.f21756IL1Iii;
    }

    @Override // p019IlILil.AbstractC1198lIII
    public final long ILil() {
        return this.f21757ILil;
    }

    public final int hashCode() {
        long j = this.f21757ILil;
        return ((int) (j ^ (j >>> 32))) ^ ((this.f21756IL1Iii ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.f21756IL1Iii + ", eventTimestamp=" + this.f21757ILil + "}";
    }

    public LlLLL(int i, long j) {
        this.f21756IL1Iii = i;
        this.f21757ILil = j;
    }
}
