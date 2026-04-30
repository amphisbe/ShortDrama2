package iiiL;

import java.text.NumberFormat;
import java.util.Enumeration;
import org.greenrobot.eclipse.jdt.core.IiL;
import org.greenrobot.eclipse.jdt.core.InterfaceC3731il;
import org.greenrobot.eclipse.jdt.core.l1IIi1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static ILL f30199I1I;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean f15548IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public C3381il f30200IL1Iii = new C3381il(60);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public InterfaceC3731il f30201ILil = new IL1Iii();

    public class IL1Iii implements InterfaceC3731il {
        public IL1Iii() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static IiL I1I(l1IIi1 l1iii1) {
        org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1 = (org.greenrobot.eclipse.jdt.internal.core.LlLI1) l1iii1;
        llLI1.lI11lLL();
        return new i11LL(null, l1iii1, llLI1.mo10357llI11I());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static IiL ILil(l1IIi1 l1iii1) {
        org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1 = (org.greenrobot.eclipse.jdt.internal.core.LlLI1) l1iii1;
        llLI1.lI11lLL();
        return new L11I(null, l1iii1, llLI1.mo10357llI11I());
    }

    public static synchronized ILL Ilil() {
        try {
            if (f30199I1I == null) {
                f30199I1I = new ILL();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f30199I1I;
    }

    public void IL1Iii(IiL iiL) {
        if (f15548IL) {
            String strM15093LLil = ((iIl1il) iiL.ILL()).m15093LLil();
            System.out.println("Adding buffer for " + strM15093LLil);
        }
        synchronized (this.f30200IL1Iii) {
            this.f30200IL1Iii.m10384l1IIi1(iiL.ILL(), iiL);
        }
        this.f30200IL1Iii.m10497IIi();
        if (f15548IL) {
            System.out.println("-> Buffer cache filling ratio = " + NumberFormat.getInstance().format(this.f30200IL1Iii.I1I()) + "%");
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IiL m10346IL(l1IIi1 l1iii1) {
        IiL iiL;
        synchronized (this.f30200IL1Iii) {
            iiL = (IiL) this.f30200IL1Iii.m13625IL(l1iii1);
        }
        return iiL;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m10347iILLL1(IiL iiL) {
        if (f15548IL) {
            String strM15093LLil = ((iIl1il) iiL.ILL()).m15093LLil();
            System.out.println("Removing buffer for " + strM15093LLil);
        }
        synchronized (this.f30200IL1Iii) {
            this.f30200IL1Iii.m10382L1l(iiL.ILL());
        }
        this.f30200IL1Iii.m10497IIi();
        if (f15548IL) {
            System.out.println("-> Buffer cache filling ratio = " + NumberFormat.getInstance().format(this.f30200IL1Iii.I1I()) + "%");
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Enumeration m10348lLi1LL() {
        Enumeration enumerationM10388l;
        synchronized (this.f30200IL1Iii) {
            this.f30200IL1Iii.m10386iILLl();
            enumerationM10388l = this.f30200IL1Iii.m10388l();
        }
        this.f30200IL1Iii.m10497IIi();
        return enumerationM10388l;
    }
}
