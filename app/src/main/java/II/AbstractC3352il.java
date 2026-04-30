package iI;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: iI.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class AbstractC3352il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final IiL f29855IL1Iii = new IL1Iii();

    /* JADX INFO: renamed from: iI.丨il$IL1Iii */
    public class IL1Iii implements IiL {
        @Override // iI.AbstractC3352il.IiL
        public void IL1Iii(Object obj) {
        }
    }

    /* JADX INFO: renamed from: iI.丨il$ILil */
    public class ILil implements IL {
        @Override // iI.AbstractC3352il.IL
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public List IL1Iii() {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: iI.丨il$I丨L, reason: invalid class name */
    public interface IL {
        Object IL1Iii();
    }

    /* JADX INFO: renamed from: iI.丨il$I丨iL, reason: invalid class name */
    public interface IiL {
        void IL1Iii(@NonNull Object obj);
    }

    /* JADX INFO: renamed from: iI.丨il$iI丨LLL1, reason: invalid class name */
    public interface iILLL1 {
        @NonNull
        Ll1 Ilil();
    }

    /* JADX INFO: renamed from: iI.丨il$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL implements Pools.Pool {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Pools.Pool f29856I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final IL f29857IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final IiL f29858ILil;

        @Override // androidx.core.util.Pools.Pool
        public Object acquire() {
            Object objAcquire = this.f29856I1I.acquire();
            if (objAcquire == null) {
                objAcquire = this.f29857IL1Iii.IL1Iii();
                if (Log.isLoggable("FactoryPools", 2)) {
                    objAcquire.getClass().toString();
                }
            }
            if (objAcquire instanceof iILLL1) {
                ((iILLL1) objAcquire).Ilil().ILil(false);
            }
            return objAcquire;
        }

        @Override // androidx.core.util.Pools.Pool
        public boolean release(Object obj) {
            if (obj instanceof iILLL1) {
                ((iILLL1) obj).Ilil().ILil(true);
            }
            this.f29858ILil.IL1Iii(obj);
            return this.f29856I1I.release(obj);
        }

        public lLi1LL(Pools.Pool pool, IL il2, IiL iiL) {
            this.f29856I1I = pool;
            this.f29857IL1Iii = il2;
            this.f29858ILil = iiL;
        }
    }

    /* JADX INFO: renamed from: iI.丨il$I1I */
    public class I1I implements IiL {
        @Override // iI.AbstractC3352il.IiL
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(List list) {
            list.clear();
        }
    }

    public static IiL I1I() {
        return f29855IL1Iii;
    }

    public static Pools.Pool ILil(Pools.Pool pool, IL il2, IiL iiL) {
        return new lLi1LL(pool, il2, iiL);
    }

    public static Pools.Pool Ilil() {
        return m9997lLi1LL(20);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Pools.Pool m9996IL(int i, IL il2) {
        return IL1Iii(new Pools.SynchronizedPool(i), il2);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Pools.Pool m9997lLi1LL(int i) {
        return ILil(new Pools.SynchronizedPool(i), new ILil(), new I1I());
    }

    public static Pools.Pool IL1Iii(Pools.Pool pool, IL il2) {
        return ILil(pool, il2, I1I());
    }
}
