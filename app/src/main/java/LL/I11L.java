package ll;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import p2841.AbstractC3824IiL;
import p2841.C3854l1L;
import p2841.IIi1II;
import p2841.L1iI1;
import p2841.il1L;
import p2841.l1ILIl;
import p2841.lILi1lLl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class I11L {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public p2841.IL1Iii f31389IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Map f31390ILil = null;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Set f31388I1I = null;

    public static class IL1Iii {
    }

    public static final class ILil extends IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f31391IL1Iii;

        public String toString() {
            return "[placeholder string: " + this.f31391IL1Iii + "]";
        }
    }

    public final void I1I(AbstractC3824IiL abstractC3824IiL, String str) {
        ILil iLil = new ILil();
        iLil.f31391IL1Iii = str;
        Ilil(abstractC3824IiL, iLil);
    }

    public Object IL1Iii(AbstractC3824IiL abstractC3824IiL) {
        Map map = this.f31390ILil;
        if (map != null) {
            return map.get(abstractC3824IiL);
        }
        return null;
    }

    public boolean ILil(AbstractC3824IiL abstractC3824IiL) {
        Set set = this.f31388I1I;
        if (set != null) {
            return set.contains(abstractC3824IiL);
        }
        return false;
    }

    public final void Ilil(AbstractC3824IiL abstractC3824IiL, IL1Iii iL1Iii) {
        if (this.f31390ILil == null) {
            this.f31390ILil = new IdentityHashMap();
        }
        this.f31390ILil.put(abstractC3824IiL, iL1Iii);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final AbstractC3824IiL m13296IL(int i) {
        try {
            AbstractC3824IiL abstractC3824IiLILil = this.f31389IL1Iii.ILil(i);
            int iLlLI1 = abstractC3824IiLILil.LlLI1();
            if (iLlLI1 == 23) {
                ((L1iI1) abstractC3824IiLILil).ill1LI1l().add(this.f31389IL1Iii.m17261iILLl());
                return abstractC3824IiLILil;
            }
            if (iLlLI1 == 54) {
                ((l1ILIl) abstractC3824IiLILil).m17694i11i(this.f31389IL1Iii.m17257llL1ii());
                return abstractC3824IiLILil;
            }
            if (iLlLI1 == 58) {
                ((lILi1lLl) abstractC3824IiLILil).m17713LlLiLL().add(this.f31389IL1Iii.m17261iILLl());
                return abstractC3824IiLILil;
            }
            if (iLlLI1 == 60) {
                ((il1L) abstractC3824IiLILil).iI().add(this.f31389IL1Iii.m17261iILLl());
                return abstractC3824IiLILil;
            }
            if (iLlLI1 == 74) {
                ((C3854l1L) abstractC3824IiLILil).I1IILIIL().add(this.f31389IL1Iii.m17241IIi());
                return abstractC3824IiLILil;
            }
            if (iLlLI1 != 83) {
                return abstractC3824IiLILil;
            }
            ((IIi1II) abstractC3824IiLILil).m17230i11LL(IIi1II.IL1Iii.f34127I1I);
            return abstractC3824IiLILil;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public I11L(p2841.IL1Iii iL1Iii) {
        this.f31389IL1Iii = iL1Iii;
    }
}
