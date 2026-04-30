package p007IILLi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f21234I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f21235IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f21236ILil;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ILil iLil = (ILil) obj;
            if (this.f21235IL1Iii == iLil.f21235IL1Iii && this.f21236ILil == iLil.f21236ILil && this.f21234I1I == iLil.f21234I1I) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f21235IL1Iii * 31) + this.f21236ILil) * 31) + this.f21234I1I;
    }

    public ILil(int i, int i2, int i3) {
        this.f21235IL1Iii = i;
        this.f21236ILil = i2;
        this.f21234I1I = i3;
    }
}
