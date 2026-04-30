package iI11;

import java.util.List;
import org.greenrobot.eclipse.jface.text.BadLocationException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class ILil implements InterfaceC3353ILl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public List f29881IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public InterfaceC3353ILl f29882ILil = new IL1Iii();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f29880I1I = true;

    public static class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f29883I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f29884IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f29885ILil;
    }

    public class IL1Iii extends iIi1 {
        public IL1Iii() {
        }

        @Override // iI11.iIi1
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public I1I mo10050Ll1(String str, int i) {
            return ILil.this.mo10048lIiI(str, i);
        }

        @Override // iI11.InterfaceC3353ILl
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public String[] mo10051lLi1LL() {
            return ILil.this.mo10051lLi1LL();
        }
    }

    /* JADX INFO: renamed from: iI11.ILil$ILil, reason: collision with other inner class name */
    public class C1034ILil extends I11L {
        public C1034ILil(iIi1 iii1) {
            super(iii1);
        }

        @Override // iI11.I11L
        public I1I LlLI1(String str, int i) {
            return ILil.this.mo10048lIiI(str, i);
        }

        @Override // iI11.InterfaceC3353ILl
        /* JADX INFO: renamed from: l丨Li1LL */
        public String[] mo10051lLi1LL() {
            return ILil.this.mo10051lLi1LL();
        }
    }

    /* JADX INFO: renamed from: iI11.ILil$I丨L, reason: invalid class name */
    public static class IL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final String f29888I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f29889IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f29890ILil;

        public IL(int i, int i2, String str) {
            this.f29889IL1Iii = i;
            this.f29890ILil = i2;
            this.f29888I1I = str;
        }

        public boolean IL1Iii() {
            return this.f29889IL1Iii > -1 && this.f29890ILil > -1;
        }

        public IL(String str) {
            this.f29889IL1Iii = -1;
            this.f29890ILil = -1;
            this.f29888I1I = str;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean m10047Ll1() {
        return false;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public abstract I1I mo10048lIiI(String str, int i);

    public final void ILL() throws BadLocationException {
        this.f29881IL1Iii = null;
        for (IL il2 : this.f29881IL1Iii) {
            if (il2.IL1Iii()) {
                IL1Iii(il2.f29889IL1Iii, il2.f29890ILil, il2.f29888I1I);
            } else {
                Ilil(il2.f29888I1I);
            }
        }
    }

    public final void ILil() {
        if (this.f29880I1I) {
            this.f29880I1I = false;
            this.f29882ILil = new C1034ILil((iIi1) this.f29882ILil);
        }
    }

    @Override // iI11.InterfaceC3353ILl
    public int I1I(int i) throws BadLocationException {
        m10049il();
        return this.f29882ILil.I1I(i);
    }

    @Override // iI11.InterfaceC3353ILl
    public void IL1Iii(int i, int i2, String str) throws BadLocationException {
        if (m10047Ll1()) {
            this.f29881IL1Iii.add(new IL(i, i2, str));
        } else {
            ILil();
            this.f29882ILil.IL1Iii(i, i2, str);
        }
    }

    @Override // iI11.InterfaceC3353ILl
    public void Ilil(String str) {
        if (m10047Ll1()) {
            this.f29881IL1Iii.clear();
            this.f29881IL1Iii.add(new IL(str));
        } else {
            this.f29882ILil.Ilil(str);
        }
    }

    @Override // iI11.InterfaceC3353ILl
    /* JADX INFO: renamed from: I丨L */
    public String mo10000IL(int i) throws BadLocationException {
        m10049il();
        return this.f29882ILil.mo10000IL(i);
    }

    @Override // iI11.InterfaceC3353ILl
    /* JADX INFO: renamed from: I丨iL */
    public int mo10001IiL() {
        try {
            m10049il();
        } catch (BadLocationException unused) {
        }
        return this.f29882ILil.mo10001IiL();
    }

    @Override // iI11.InterfaceC3353ILl
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public int mo10006L11I(int i) throws BadLocationException {
        m10049il();
        return this.f29882ILil.mo10006L11I(i);
    }

    @Override // iI11.InterfaceC3353ILl
    /* JADX INFO: renamed from: iI丨LLL1 */
    public LlLI1 mo10008iILLL1(int i) throws BadLocationException {
        m10049il();
        return this.f29882ILil.mo10008iILLL1(i);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m10049il() throws BadLocationException {
        if (m10047Ll1()) {
            ILL();
        }
    }
}
