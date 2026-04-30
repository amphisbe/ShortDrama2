package p243iILLl;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p048LIl.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f33554IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ILil f33555ILil = new ILil();

    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Lock f33556IL1Iii = new ReentrantLock();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f33557ILil;
    }

    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Queue f33558IL1Iii = new ArrayDeque();

        public IL1Iii IL1Iii() {
            IL1Iii iL1Iii;
            synchronized (this.f33558IL1Iii) {
                iL1Iii = (IL1Iii) this.f33558IL1Iii.poll();
            }
            return iL1Iii == null ? new IL1Iii() : iL1Iii;
        }

        public void ILil(IL1Iii iL1Iii) {
            synchronized (this.f33558IL1Iii) {
                try {
                    if (this.f33558IL1Iii.size() < 10) {
                        this.f33558IL1Iii.offer(iL1Iii);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void IL1Iii(String str) {
        IL1Iii IL1Iii2;
        synchronized (this) {
            try {
                IL1Iii2 = (IL1Iii) this.f33554IL1Iii.get(str);
                if (IL1Iii2 == null) {
                    IL1Iii2 = this.f33555ILil.IL1Iii();
                    this.f33554IL1Iii.put(str, IL1Iii2);
                }
                IL1Iii2.f33557ILil++;
            } catch (Throwable th) {
                throw th;
            }
        }
        IL1Iii2.f33556IL1Iii.lock();
    }

    public void ILil(String str) {
        IL1Iii iL1Iii;
        synchronized (this) {
            try {
                iL1Iii = (IL1Iii) ILL.m2054IL(this.f33554IL1Iii.get(str));
                int i = iL1Iii.f33557ILil;
                if (i < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + iL1Iii.f33557ILil);
                }
                int i2 = i - 1;
                iL1Iii.f33557ILil = i2;
                if (i2 == 0) {
                    IL1Iii iL1Iii2 = (IL1Iii) this.f33554IL1Iii.remove(str);
                    if (!iL1Iii2.equals(iL1Iii)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + iL1Iii + ", but actually removed: " + iL1Iii2 + ", safeKey: " + str);
                    }
                    this.f33555ILil.ILil(iL1Iii2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        iL1Iii.f33556IL1Iii.unlock();
    }
}
