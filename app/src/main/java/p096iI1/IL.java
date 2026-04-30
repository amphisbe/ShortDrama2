package p096iI1;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences;
import p165lil.InterfaceC1101;

/* JADX INFO: renamed from: iI丨1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL extends IiL {

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public static InterfaceC1101 f30037llliI;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public IEclipsePreferences f30038I11li1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public String f30039iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public InterfaceC1101 f30040iIlLiL;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int f15288lIlii;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static Set f15287lL = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public static boolean f30036I11L = false;

    public IL() {
        this(null, null);
    }

    static {
        Ll1.m10212IL().I1I();
    }

    public IL(IiL iiL, String str) {
        InterfaceC1101 interfaceC1101;
        super(iiL, str);
        m10179LlLiLL();
        String strMo10190IiL = mo10190IiL();
        int iM10186LLlI1 = IiL.m10186LLlI1(strMo10190IiL);
        this.f15288lIlii = iM10186LLlI1;
        if (iM10186LLlI1 < 2) {
            return;
        }
        String strM10183L111 = IiL.m10183L111(strMo10190IiL, 1);
        this.f30039iIi1 = strM10183L111;
        if (strM10183L111 == null || (interfaceC1101 = f30037llliI) == null) {
            return;
        }
        this.f30040iIlLiL = m10201lIlii(interfaceC1101, strM10183L111);
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: LI丨丨l丨l */
    public boolean mo10170LIll(IEclipsePreferences iEclipsePreferences) {
        return f15287lL.contains(iEclipsePreferences.name());
    }

    @Override // p096iI1.IiL
    public InterfaceC1101 LL1IL() {
        return this.f30040iIlLiL;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public void m10179LlLiLL() {
        if (f30036I11L || this.f15294IiL == null) {
            return;
        }
        try {
            synchronized (this) {
                InterfaceC1101 interfaceC1101 = f30037llliI;
                if (interfaceC1101 == null) {
                    return;
                }
                for (String str : m10202llL1ii(interfaceC1101)) {
                    m10187ILl(str, null);
                }
            }
        } finally {
            f30036I11L = true;
        }
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: lI丨II */
    public IEclipsePreferences mo10171lIII() {
        if (this.f30038I11li1 == null) {
            if (this.f30039iIi1 == null) {
                return null;
            }
            IiL iiL = this;
            for (int i = 2; i < this.f15288lIlii; i++) {
                iiL = (IiL) iiL.mo10203lLi1LL();
            }
            this.f30038I11li1 = iiL;
        }
        return this.f30038I11li1;
    }

    @Override // p096iI1.IiL
    public IiL llI(IiL iiL, String str, Object obj) {
        return new IL(iiL, str);
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: l丨liiI1 */
    public void mo10172lliiI1() {
        f15287lL.add(name());
    }
}
