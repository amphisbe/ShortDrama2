package p096iI1;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences;
import p165lil.InterfaceC1101;
import p165lil.LlIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ILL extends IiL {

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public static InterfaceC1101 f30030llliI;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public InterfaceC1101 f30031I11li1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public int f30032iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public IEclipsePreferences f30033iIlLiL;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public String f15281lIlii;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static Set f15280lL = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public static boolean f30029I11L = false;

    public ILL() {
        this(null, null);
    }

    public ILL(IiL iiL, String str) {
        super(iiL, str);
        m10175I();
        String strMo10190IiL = mo10190IiL();
        int iM10186LLlI1 = IiL.m10186LLlI1(strMo10190IiL);
        this.f30032iIi1 = iM10186LLlI1;
        if (iM10186LLlI1 < 2) {
            return;
        }
        this.f15281lIlii = IiL.m10183L111(strMo10190IiL, 1);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static InterfaceC1101 m10174LlLiLL() {
        if (f30030llliI == null) {
            Ll1.m10212IL().Ilil();
        }
        return f30030llliI;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m10175I() {
        if (f30029I11L || this.f15294IiL == null) {
            return;
        }
        try {
            synchronized (this) {
                for (String str : m10202llL1ii(m10174LlLiLL())) {
                    m10187ILl(str, null);
                }
            }
        } finally {
            f30029I11L = true;
        }
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: LI丨丨l丨l */
    public boolean mo10170LIll(IEclipsePreferences iEclipsePreferences) {
        return f15280lL.contains(iEclipsePreferences.name());
    }

    @Override // p096iI1.IiL
    public InterfaceC1101 LL1IL() {
        if (this.f30031I11li1 == null) {
            this.f30031I11li1 = m10201lIlii(m10174LlLiLL(), this.f15281lIlii);
        }
        return this.f30031I11li1;
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public void mo10176LlIl() {
        if (new LlIl(mo10190IiL()).i1() != 2) {
            return;
        }
        Ll1.m10212IL().Ilil();
        if (IiL.f30041Lil) {
            AbstractC3361ILl.m10177IiL("Cannot load Legacy plug-in preferences since instance location is not set.");
        }
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: lI丨II */
    public IEclipsePreferences mo10171lIII() {
        if (this.f30033iIlLiL == null) {
            if (this.f15281lIlii == null) {
                return null;
            }
            IEclipsePreferences iEclipsePreferences = this;
            for (int i = 2; i < this.f30032iIi1; i++) {
                iEclipsePreferences = (IEclipsePreferences) iEclipsePreferences.mo10203lLi1LL();
            }
            this.f30033iIlLiL = iEclipsePreferences;
        }
        return this.f30033iIlLiL;
    }

    @Override // p096iI1.IiL
    public IiL llI(IiL iiL, String str, Object obj) {
        return new ILL(iiL, str);
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: l丨liiI1 */
    public void mo10172lliiI1() {
        f15280lL.add(name());
    }
}
