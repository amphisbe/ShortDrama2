package ll;

import iI11.ILL;
import org.greenrobot.eclipse.jface.text.BadLocationException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class I11li1 {

    public class IL1Iii extends I11li1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ILL f31392IL1Iii;

        public IL1Iii(ILL ill) {
            this.f31392IL1Iii = ill;
        }

        @Override // ll.I11li1
        public int I1I(int i) {
            try {
                return this.f31392IL1Iii.I1I(i);
            } catch (BadLocationException unused) {
                return -1;
            }
        }

        @Override // ll.I11li1
        public int ILil(int i) {
            try {
                return this.f31392IL1Iii.mo10032iILLL1(i);
            } catch (BadLocationException unused) {
                return -1;
            }
        }
    }

    public abstract int I1I(int i);

    public abstract int ILil(int i);

    public static I11li1 IL1Iii(ILL ill) {
        return new IL1Iii(ill);
    }
}
