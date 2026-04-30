package iI;

/* JADX INFO: renamed from: iI.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class Ll1 {

    /* JADX INFO: renamed from: iI.Ll丨1$ILil */
    public static class ILil extends Ll1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public volatile boolean f29854IL1Iii;

        public ILil() {
            super();
        }

        @Override // iI.Ll1
        public void I1I() {
            if (this.f29854IL1Iii) {
                throw new IllegalStateException("Already released");
            }
        }

        @Override // iI.Ll1
        public void ILil(boolean z) {
            this.f29854IL1Iii = z;
        }
    }

    public abstract void I1I();

    public abstract void ILil(boolean z);

    public Ll1() {
    }

    public static Ll1 IL1Iii() {
        return new ILil();
    }
}
