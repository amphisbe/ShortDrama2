package Li1iLi;

import androidx.concurrent.futures.AbstractResolvableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Li1iLi.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class llL1ii extends AbstractResolvableFuture implements ScheduledFuture {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ScheduledFuture f1735ill;

    /* JADX INFO: renamed from: Li1iLi.ll丨L1ii$I1I */
    public interface I1I {
        ScheduledFuture<?> IL1Iii(ILil iLil);
    }

    /* JADX INFO: renamed from: Li1iLi.ll丨L1ii$IL1Iii */
    public class IL1Iii implements ILil {
        public IL1Iii() {
        }

        @Override // Li1iLi.llL1ii.ILil
        public void IL1Iii(Throwable th) {
            llL1ii.this.setException(th);
        }

        @Override // Li1iLi.llL1ii.ILil
        public void set(Object obj) {
            llL1ii.this.set(obj);
        }
    }

    /* JADX INFO: renamed from: Li1iLi.ll丨L1ii$ILil */
    public interface ILil {
        void IL1Iii(Throwable th);

        void set(Object obj);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public int compareTo(Delayed delayed) {
        return this.f1735ill.compareTo(delayed);
    }

    @Override // androidx.concurrent.futures.AbstractResolvableFuture
    public void afterDone() {
        this.f1735ill.cancel(wasInterrupted());
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return this.f1735ill.getDelay(timeUnit);
    }

    public llL1ii(I1I i1i) {
        this.f1735ill = i1i.IL1Iii(new IL1Iii());
    }
}
