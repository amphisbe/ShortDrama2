package p049LIll;

import java.util.Queue;
import p048LIl.IiL;
import p048LIl.Ll1;

/* JADX INFO: renamed from: LI丨丨l丨l.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class C1259ILl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IiL f22586IL1Iii;

    /* JADX INFO: renamed from: LI丨丨l丨l.IL丨丨l$IL1Iii */
    public class IL1Iii extends IiL {
        public IL1Iii(long j) {
            super(j);
        }

        @Override // p048LIl.IiL
        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo2061il(ILil iLil, Object obj) {
            iLil.I1I();
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.IL丨丨l$ILil */
    public static final class ILil {

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final Queue f1447IL = Ll1.m2071lLi1LL(0);

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Object f22588I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f22589IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f22590ILil;

        public static ILil IL1Iii(Object obj, int i, int i2) {
            ILil iLil;
            Queue queue = f1447IL;
            synchronized (queue) {
                iLil = (ILil) queue.poll();
            }
            if (iLil == null) {
                iLil = new ILil();
            }
            iLil.ILil(obj, i, i2);
            return iLil;
        }

        public void I1I() {
            Queue queue = f1447IL;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public final void ILil(Object obj, int i, int i2) {
            this.f22588I1I = obj;
            this.f22590ILil = i;
            this.f22589IL1Iii = i2;
        }

        public boolean equals(Object obj) {
            if (obj instanceof ILil) {
                ILil iLil = (ILil) obj;
                if (this.f22590ILil == iLil.f22590ILil && this.f22589IL1Iii == iLil.f22589IL1Iii && this.f22588I1I.equals(iLil.f22588I1I)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f22589IL1Iii * 31) + this.f22590ILil) * 31) + this.f22588I1I.hashCode();
        }
    }

    public C1259ILl(long j) {
        this.f22586IL1Iii = new IL1Iii(j);
    }

    public Object IL1Iii(Object obj, int i, int i2) {
        ILil iLilIL1Iii = ILil.IL1Iii(obj, i, i2);
        Object objM2058iILLL1 = this.f22586IL1Iii.m2058iILLL1(iLilIL1Iii);
        iLilIL1Iii.I1I();
        return objM2058iILLL1;
    }

    public void ILil(Object obj, int i, int i2, Object obj2) {
        this.f22586IL1Iii.ILL(ILil.IL1Iii(obj, i, i2), obj2);
    }
}
