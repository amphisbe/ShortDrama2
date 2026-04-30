package Il1iLLi;

import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class iIlL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final C1190l f21625I1I = new IL1Iii();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final C1190l f447IL = new ILil();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f21626IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f21627ILil;

    public class IL1Iii extends C1190l {
        @Override // Il1iLLi.C1190l, Il1iLLi.llliI
        /* JADX INFO: renamed from: l丨Li1LL */
        public Object mo474lLi1LL(IiL iiL) {
            return this;
        }

        @Override // Il1iLLi.C1190l
        public String toString() {
            return "TRUE";
        }
    }

    public class ILil extends C1190l {
        @Override // Il1iLLi.C1190l, Il1iLLi.llliI
        /* JADX INFO: renamed from: l丨Li1LL */
        public Object mo474lLi1LL(IiL iiL) {
            return this;
        }

        @Override // Il1iLLi.C1190l
        public String toString() {
            return "FALSE";
        }
    }

    public static String IL1Iii(int i) {
        switch (i) {
            case 1:
                return " → ";
            case 2:
                return " <: ";
            case 3:
                return " :> ";
            case 4:
                return " = ";
            case 5:
                return " <= ";
            case 6:
                return " captureOf ";
            case 7:
            default:
                throw new IllegalArgumentException("Unknown type relation " + i);
            case 8:
                return " →? ";
        }
    }
}
