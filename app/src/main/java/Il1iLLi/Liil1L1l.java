package Il1iLLi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface Liil1L1l {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Liil1L1l f21612IL1Iii = new IL1Iii();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Liil1L1l f21613ILil = new ILil();

    public static class I1I implements Liil1L1l {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final boolean[] f21614I1I;

        @Override // Il1iLLi.Liil1L1l
        public boolean IL1Iii() {
            return true;
        }

        @Override // Il1iLLi.Liil1L1l
        public boolean ILil(int i) {
            return this.f21614I1I[i];
        }

        public I1I(boolean[] zArr) {
            this.f21614I1I = zArr;
        }
    }

    public class IL1Iii implements Liil1L1l {
        @Override // Il1iLLi.Liil1L1l
        public boolean IL1Iii() {
            return false;
        }

        @Override // Il1iLLi.Liil1L1l
        public boolean ILil(int i) {
            return false;
        }
    }

    public class ILil implements Liil1L1l {
        @Override // Il1iLLi.Liil1L1l
        public boolean IL1Iii() {
            return true;
        }

        @Override // Il1iLLi.Liil1L1l
        public boolean ILil(int i) {
            return true;
        }
    }

    boolean IL1Iii();

    boolean ILil(int i);
}
