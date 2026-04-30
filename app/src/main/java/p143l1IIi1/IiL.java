package p143l1IIi1;

import com.bumptech.glide.IL;
import com.bumptech.glide.Priority;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p049LIll.Lil;
import p143l1IIi1.L11I;
import p243iILLl.IL1Iii;
import p266.ILil;
import p266.lLi1LL;
import p286.lIiI;

/* JADX INFO: renamed from: l1IIi1丨.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class IiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public IL f30924I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public Class f30926ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public ILil f16770ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f30928Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Object f16771IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public L11I.lLi1LL f16772IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public Priority f30929Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public ILL f30930LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f16773Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public lLi1LL f16774L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Class f16775iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f16776lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f16777lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean f16778llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f16779lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Map f16780il;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f30925IL1Iii = new ArrayList();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f30927ILil = new ArrayList();

    public void IL1Iii() {
        this.f30924I1I = null;
        this.f16771IL = null;
        this.f16770ILl = null;
        this.f16775iILLL1 = null;
        this.f30926ILL = null;
        this.f16774L11I = null;
        this.f30929Lil = null;
        this.f16780il = null;
        this.f30930LlLI1 = null;
        this.f30925IL1Iii.clear();
        this.f16773Ll1 = false;
        this.f30927ILil.clear();
        this.f16776lIiI = false;
    }

    public boolean I11L(lL lLVar) {
        return this.f30924I1I.m4185L11I().m4215ILl(lLVar);
    }

    public List I1I() {
        if (!this.f16776lIiI) {
            this.f16776lIiI = true;
            this.f30927ILil.clear();
            List listM12791iILLL1 = m12791iILLL1();
            int size = listM12791iILLL1.size();
            for (int i = 0; i < size; i++) {
                Lil.IL1Iii iL1Iii = (Lil.IL1Iii) listM12791iILLL1.get(i);
                if (!this.f30927ILil.contains(iL1Iii.f22594IL1Iii)) {
                    this.f30927ILil.add(iL1Iii.f22594IL1Iii);
                }
                for (int i2 = 0; i2 < iL1Iii.f22595ILil.size(); i2++) {
                    if (!this.f30927ILil.contains(iL1Iii.f22595ILil.get(i2))) {
                        this.f30927ILil.add(iL1Iii.f22595ILil.get(i2));
                    }
                }
            }
        }
        return this.f30927ILil;
    }

    public lLi1LL ILL() {
        return this.f16774L11I;
    }

    public p073L1l.ILil ILil() {
        return this.f30924I1I.ILil();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public p266.IiL m12786ILl(lL lLVar) {
        return this.f30924I1I.m4185L11I().ILL(lLVar);
    }

    public ILL Ilil() {
        return this.f30930LlLI1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IL1Iii m12787IL() {
        return this.f16772IiL.IL1Iii();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public iIlLiL m12788IiL(Class cls) {
        return this.f30924I1I.m4185L11I().m4217IiL(cls, this.f16775iILLL1, this.f30926ILL);
    }

    public com.bumptech.glide.load.data.lLi1LL Lil(Object obj) {
        return this.f30924I1I.m4185L11I().m4218Ll1(obj);
    }

    public ILil LlLI1() {
        return this.f16770ILl;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Priority m12789Ll1() {
        return this.f30929Lil;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Class m12790L11I() {
        return this.f16771IL.getClass();
    }

    public p266.L11I iIi1(Class cls) {
        p266.L11I l11i = (p266.L11I) this.f16780il.get(cls);
        if (l11i == null) {
            Iterator it = this.f16780il.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    l11i = (p266.L11I) entry.getValue();
                    break;
                }
            }
        }
        if (l11i != null) {
            return l11i;
        }
        if (!this.f16780il.isEmpty() || !this.f16778llL1ii) {
            return lIiI.I1I();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    public int iIlLiL() {
        return this.f30928Ilil;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public List m12791iILLL1() {
        if (!this.f16773Ll1) {
            this.f16773Ll1 = true;
            this.f30925IL1Iii.clear();
            List listM4219L11I = this.f30924I1I.m4185L11I().m4219L11I(this.f16771IL);
            int size = listM4219L11I.size();
            for (int i = 0; i < size; i++) {
                Lil.IL1Iii IL1Iii2 = ((Lil) listM4219L11I.get(i)).IL1Iii(this.f16771IL, this.f30928Ilil, this.f16779lLi1LL, this.f16774L11I);
                if (IL1Iii2 != null) {
                    this.f30925IL1Iii.add(IL1Iii2);
                }
            }
        }
        return this.f30925IL1Iii;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public List m12792lIiI() {
        return this.f30924I1I.m4185L11I().m4225il(this.f16771IL.getClass(), this.f16775iILLL1, this.f30926ILL);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public Class m12793lIlii() {
        return this.f30926ILL;
    }

    public boolean llliI() {
        return this.f16777lIlii;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public p266.IL1Iii m12794llL1ii(Object obj) {
        return this.f30924I1I.m4185L11I().m4221lIiI(obj);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m12795lLi1LL() {
        return this.f16779lLi1LL;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public List m12796il(File file) {
        return this.f30924I1I.m4185L11I().m4219L11I(file);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m12797lL(IL il2, Object obj, ILil iLil, int i, int i2, ILL ill, Class cls, Class cls2, Priority priority, lLi1LL lli1ll, Map map, boolean z, boolean z2, L11I.lLi1LL lli1ll2) {
        this.f30924I1I = il2;
        this.f16771IL = obj;
        this.f16770ILl = iLil;
        this.f30928Ilil = i;
        this.f16779lLi1LL = i2;
        this.f30930LlLI1 = ill;
        this.f16775iILLL1 = cls;
        this.f16772IiL = lli1ll2;
        this.f30926ILL = cls2;
        this.f30929Lil = priority;
        this.f16774L11I = lli1ll;
        this.f16780il = map;
        this.f16778llL1ii = z;
        this.f16777lIlii = z2;
    }

    public boolean I11li1(Class cls) {
        if (m12788IiL(cls) != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public boolean m12798l(ILil iLil) {
        List listM12791iILLL1 = m12791iILLL1();
        int size = listM12791iILLL1.size();
        for (int i = 0; i < size; i++) {
            if (((Lil.IL1Iii) listM12791iILLL1.get(i)).f22594IL1Iii.equals(iLil)) {
                return true;
            }
        }
        return false;
    }
}
