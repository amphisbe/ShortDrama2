package p096iI1;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences;
import p165lil.LlIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class I1I extends IiL {

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static Set f30026I11li1 = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public int f30027iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public IEclipsePreferences f30028iIlLiL;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public String f15279lIlii;

    public I1I() {
        this(null, null);
    }

    public I1I(IiL iiL, String str) {
        super(iiL, str);
        LlIl llIl2 = new LlIl(mo10190IiL());
        int iI1 = llIl2.i1();
        this.f30027iIi1 = iI1;
        if (iI1 >= 2 && "bundle_defaults".equals(llIl2.mo13227lIII(0))) {
            this.f15279lIlii = llIl2.mo13227lIII(1);
        }
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public boolean mo10170LIll(IEclipsePreferences iEclipsePreferences) {
        return f30026I11li1.contains(iEclipsePreferences.name());
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public IEclipsePreferences mo10171lIII() {
        if (this.f30028iIlLiL == null) {
            if (this.f15279lIlii == null) {
                return null;
            }
            IEclipsePreferences iEclipsePreferences = this;
            for (int i = 2; i < this.f30027iIi1; i++) {
                iEclipsePreferences = (IEclipsePreferences) iEclipsePreferences.mo10203lLi1LL();
            }
            this.f30028iIlLiL = iEclipsePreferences;
        }
        return this.f30028iIlLiL;
    }

    @Override // p096iI1.IiL
    public IiL llI(IiL iiL, String str, Object obj) {
        return new I1I(iiL, str);
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void mo10172lliiI1() {
        f30026I11li1.add(name());
    }

    @Override // p096iI1.IiL
    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void mo10173() {
        String strL1iI1 = lLi1LL.L1iI1(mo10190IiL());
        if (strL1iI1 != null) {
            lIiI.m10218il().IL1Iii().IL1Iii("default").IL1Iii(strL1iI1);
        }
    }
}
