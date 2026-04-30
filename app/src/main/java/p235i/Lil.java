package p235i;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class Lil extends lL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f33489IL1Iii;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof lL) && this.f33489IL1Iii == ((lL) obj).I1I();
    }

    @Override // p235i.lL
    public long I1I() {
        return this.f33489IL1Iii;
    }

    public int hashCode() {
        long j = this.f33489IL1Iii;
        return ((int) (j ^ (j >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f33489IL1Iii + "}";
    }

    public Lil(long j) {
        this.f33489IL1Iii = j;
    }
}
