package I1LilL;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Set f21098I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f21099IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Set f21100ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f21101Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f104IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Set f105iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final L11I f106lLi1LL;

    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Set f21102I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f21103IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Set f21104ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f21105Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f107IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final Set f108iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public L11I f109lLi1LL;

        public ILil I1I() {
            return m144L11I(1);
        }

        public ILil Ilil() {
            return m144L11I(2);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final ILil m145iILLL1() {
            this.f21105Ilil = 1;
            return this;
        }

        public ILil ILil(iIi1 iii1) {
            AbstractC1157lIII.I1I(iii1, "Null dependency");
            m147il(iii1.I1I());
            this.f21102I1I.add(iii1);
            return this;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public I1I m142IL() {
            AbstractC1157lIII.m176IL(this.f109lLi1LL != null, "Missing required property: factory.");
            return new I1I(this.f21103IL1Iii, new HashSet(this.f21104ILil), new HashSet(this.f21102I1I), this.f107IL, this.f21105Ilil, this.f109lLi1LL, this.f108iILLL1);
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public ILil m143IiL(String str) {
            this.f21103IL1Iii = str;
            return this;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final ILil m144L11I(int i) {
            AbstractC1157lIII.m176IL(this.f107IL == 0, "Instantiation type has already been set.");
            this.f107IL = i;
            return this;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public ILil m146lLi1LL(L11I l11i) {
            this.f109lLi1LL = (L11I) AbstractC1157lIII.I1I(l11i, "Null factory");
            return this;
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final void m147il(LL1IL ll1il) {
            AbstractC1157lIII.IL1Iii(!this.f21104ILil.contains(ll1il), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public ILil(Class cls, Class... clsArr) {
            this.f21103IL1Iii = null;
            HashSet hashSet = new HashSet();
            this.f21104ILil = hashSet;
            this.f21102I1I = new HashSet();
            this.f107IL = 0;
            this.f21105Ilil = 0;
            this.f108iILLL1 = new HashSet();
            AbstractC1157lIII.I1I(cls, "Null interface");
            hashSet.add(LL1IL.ILil(cls));
            for (Class cls2 : clsArr) {
                AbstractC1157lIII.I1I(cls2, "Null interface");
                this.f21104ILil.add(LL1IL.ILil(cls2));
            }
        }

        public ILil(LL1IL ll1il, LL1IL... ll1ilArr) {
            this.f21103IL1Iii = null;
            HashSet hashSet = new HashSet();
            this.f21104ILil = hashSet;
            this.f21102I1I = new HashSet();
            this.f107IL = 0;
            this.f21105Ilil = 0;
            this.f108iILLL1 = new HashSet();
            AbstractC1157lIII.I1I(ll1il, "Null interface");
            hashSet.add(ll1il);
            for (LL1IL ll1il2 : ll1ilArr) {
                AbstractC1157lIII.I1I(ll1il2, "Null interface");
            }
            Collections.addAll(this.f21104ILil, ll1ilArr);
        }
    }

    public static /* synthetic */ Object IL1Iii(Object obj, lLi1LL lli1ll) {
        return obj;
    }

    public static /* synthetic */ Object ILil(Object obj, lLi1LL lli1ll) {
        return obj;
    }

    public I1I(String str, Set set, Set set2, int i, int i2, L11I l11i, Set set3) {
        this.f21099IL1Iii = str;
        this.f21100ILil = Collections.unmodifiableSet(set);
        this.f21098I1I = Collections.unmodifiableSet(set2);
        this.f104IL = i;
        this.f21101Ilil = i2;
        this.f106lLi1LL = l11i;
        this.f105iILLL1 = Collections.unmodifiableSet(set3);
    }

    public static ILil I1I(LL1IL ll1il) {
        return new ILil(ll1il, new LL1IL[0]);
    }

    public static ILil Ilil(Class cls) {
        return new ILil(cls, new Class[0]);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ILil m131IL(LL1IL ll1il, LL1IL... ll1ilArr) {
        return new ILil(ll1il, ll1ilArr);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static ILil m135lLi1LL(Class cls, Class... clsArr) {
        return new ILil(cls, clsArr);
    }

    public Set ILL() {
        return this.f105iILLL1;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m136ILl() {
        return this.f104IL == 1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public L11I m137IiL() {
        return this.f106lLi1LL;
    }

    public boolean Lil() {
        return this.f104IL == 2;
    }

    public boolean LlLI1() {
        return this.f21101Ilil == 0;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String m138L11I() {
        return this.f21099IL1Iii;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Set m139iILLL1() {
        return this.f21098I1I;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public I1I m140lIlii(L11I l11i) {
        return new I1I(this.f21099IL1Iii, this.f21100ILil, this.f21098I1I, this.f104IL, this.f21101Ilil, l11i, this.f105iILLL1);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f21100ILil.toArray()) + ">{" + this.f104IL + ", type=" + this.f21101Ilil + ", deps=" + Arrays.toString(this.f21098I1I.toArray()) + "}";
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Set m141il() {
        return this.f21100ILil;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static I1I m132Ll1(final Object obj, Class cls) {
        return m133lIiI(cls).m146lLi1LL(new L11I() { // from class: I1LilL.IL1Iii
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return I1I.ILil(obj, lli1ll);
            }
        }).m142IL();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static ILil m133lIiI(Class cls) {
        return Ilil(cls).m145iILLL1();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static I1I m134llL1ii(final Object obj, Class cls, Class... clsArr) {
        return m135lLi1LL(cls, clsArr).m146lLi1LL(new L11I() { // from class: I1LilL.ILil
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return I1I.IL1Iii(obj, lli1ll);
            }
        }).m142IL();
    }
}
