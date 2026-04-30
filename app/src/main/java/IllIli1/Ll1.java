package IllIli1;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: IllIli1.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Ll1 implements IllIli1.ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f21803I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f21804IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL1Iii f21805ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f21806Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ReferenceQueue f622IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f623IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f624iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f625lLi1LL;

    /* JADX INFO: renamed from: IllIli1.Ll丨1$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Object f21807I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public IL1Iii f21808IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public IL1Iii f21809ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Object f626IL;

        public IL1Iii() {
            Ilil();
            this.f626IL = null;
            this.f21807I1I = null;
        }

        public Object I1I() {
            return this.f626IL;
        }

        public Object IL1Iii() {
            return this.f21807I1I;
        }

        public IL1Iii ILil() {
            return this.f21808IL1Iii;
        }

        public void Ilil() {
            this.f21809ILil = this;
            this.f21808IL1Iii = this;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m1055IL(IL1Iii iL1Iii) {
            this.f21809ILil = iL1Iii.f21809ILil;
            iL1Iii.f21809ILil = this;
            this.f21808IL1Iii = iL1Iii;
            this.f21809ILil.f21808IL1Iii = this;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m1056iILLL1() {
            IL1Iii iL1Iii = this.f21809ILil;
            iL1Iii.f21808IL1Iii = this.f21808IL1Iii;
            this.f21808IL1Iii.f21809ILil = iL1Iii;
            this.f21808IL1Iii = null;
            this.f21809ILil = null;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m1057lLi1LL(Object obj) {
            this.f626IL = obj;
        }

        public IL1Iii(Object obj, Object obj2) {
            this.f21807I1I = obj;
            this.f626IL = obj2;
        }
    }

    /* JADX INFO: renamed from: IllIli1.Ll丨1$ILil */
    public static class ILil extends SoftReference {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Object f21810IL1Iii;

        public Object IL1Iii() {
            return this.f21810IL1Iii;
        }

        public ILil(IL1Iii iL1Iii, ReferenceQueue referenceQueue) {
            super(iL1Iii.I1I(), referenceQueue);
            this.f21810IL1Iii = iL1Iii.IL1Iii();
        }
    }

    public final void ILil(IL1Iii iL1Iii) {
        iL1Iii.m1055IL(this.f21804IL1Iii);
        int i = this.f624iILLL1;
        if (i != this.f21806Ilil) {
            this.f624iILLL1 = i + 1;
            return;
        }
        IL1Iii iL1IiiILil = this.f21805ILil.ILil();
        if (iL1IiiILil != this.f21804IL1Iii) {
            iL1IiiILil.m1056iILLL1();
            if (this.f625lLi1LL <= 0) {
                this.f21803I1I.remove(iL1IiiILil.IL1Iii());
                return;
            }
            iL1IiiILil.m1055IL(this.f21805ILil);
            iL1IiiILil.m1057lLi1LL(new ILil(iL1IiiILil, this.f622IL));
            int i2 = this.f623IiL;
            if (i2 != this.f625lLi1LL) {
                this.f623IiL = i2 + 1;
                return;
            }
            IL1Iii iL1IiiILil2 = this.f21804IL1Iii.ILil();
            iL1IiiILil2.m1056iILLL1();
            this.f21803I1I.remove(iL1IiiILil2.IL1Iii());
        }
    }

    public final void Ilil(Object obj) {
        IL1Iii iL1Iii = (IL1Iii) this.f21803I1I.remove(obj);
        if (iL1Iii != null) {
            m1054lLi1LL(iL1Iii);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m1053IL() {
        while (true) {
            ILil iLil = (ILil) this.f622IL.poll();
            if (iLil == null) {
                return;
            } else {
                Ilil(iLil.IL1Iii());
            }
        }
    }

    @Override // IllIli1.ILil
    public void clear() {
        this.f21804IL1Iii.Ilil();
        this.f21805ILil.m1055IL(this.f21804IL1Iii);
        this.f21803I1I.clear();
        this.f623IiL = 0;
        this.f624iILLL1 = 0;
        while (this.f622IL.poll() != null) {
        }
    }

    public Ll1(int i, int i2) {
        IL1Iii iL1Iii = new IL1Iii();
        this.f21804IL1Iii = iL1Iii;
        IL1Iii iL1Iii2 = new IL1Iii();
        this.f21805ILil = iL1Iii2;
        iL1Iii2.m1055IL(iL1Iii);
        this.f21803I1I = new HashMap();
        this.f622IL = new ReferenceQueue();
        this.f624iILLL1 = 0;
        this.f623IiL = 0;
        if (i >= 0) {
            if (i2 >= 0) {
                this.f21806Ilil = i;
                this.f625lLi1LL = i2;
                return;
            }
            throw new IllegalArgumentException("softSizeLimit < 0");
        }
        throw new IllegalArgumentException("strongSizeLimit < 0");
    }

    public final void I1I(IL1Iii iL1Iii, Object obj) {
        if (m1054lLi1LL(iL1Iii) && obj == null) {
            ILil iLil = (ILil) iL1Iii.I1I();
            Object obj2 = iLil.get();
            if (obj2 != null) {
                iL1Iii.m1057lLi1LL(obj2);
                ILil(iL1Iii);
                return;
            } else {
                this.f21803I1I.remove(iLil.IL1Iii());
                return;
            }
        }
        if (obj != null) {
            iL1Iii.m1057lLi1LL(obj);
        }
        ILil(iL1Iii);
    }

    @Override // IllIli1.ILil
    public Object get(Object obj) {
        m1053IL();
        IL1Iii iL1Iii = (IL1Iii) this.f21803I1I.get(obj);
        if (iL1Iii == null) {
            return null;
        }
        I1I(iL1Iii, null);
        Object objI1I = iL1Iii.I1I();
        if (objI1I instanceof ILil) {
            return ((ILil) objI1I).get();
        }
        return objI1I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m1054lLi1LL(IL1Iii iL1Iii) {
        iL1Iii.m1056iILLL1();
        if (iL1Iii.I1I() instanceof ILil) {
            this.f623IiL--;
            return true;
        }
        this.f624iILLL1--;
        return false;
    }

    @Override // IllIli1.ILil
    public void put(Object obj, Object obj2) {
        m1053IL();
        IL1Iii iL1Iii = (IL1Iii) this.f21803I1I.get(obj);
        if (iL1Iii == null) {
            IL1Iii iL1Iii2 = new IL1Iii(obj, obj2);
            this.f21803I1I.put(obj, iL1Iii2);
            ILil(iL1Iii2);
            return;
        }
        I1I(iL1Iii, obj2);
    }
}
