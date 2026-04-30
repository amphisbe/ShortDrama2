package Li1iLi;

import Li1iLi.llL1ii;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LlLI1 implements ScheduledExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExecutorService f1715ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ScheduledExecutorService f1716;

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.core.content.res.ILil.IL1Iii(this);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.f1715ill.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.f1715ill.invokeAny(collection);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Runnable runnable, final long j, final TimeUnit timeUnit) {
        return new llL1ii(new llL1ii.I1I() { // from class: Li1iLi.I1I
            @Override // Li1iLi.llL1ii.I1I
            public final ScheduledFuture IL1Iii(llL1ii.ILil iLil) {
                LlLI1 llLI1 = this.f22870IL1Iii;
                return llLI1.f1716.schedule(new Runnable() { // from class: Li1iLi.ILL
                    @Override // java.lang.Runnable
                    public final void run() {
                        llLI1.f1715ill.execute(new Runnable() { // from class: Li1iLi.IL丨丨l
                            @Override // java.lang.Runnable
                            public final void run() {
                                LlLI1.m2291ILl(runnable, iLil);
                            }
                        });
                    }
                }, j, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.f1715ill.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f1715ill.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f1715ill.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        return this.f1715ill.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return this.f1715ill.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f1715ill.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f1715ill.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Callable callable, final long j, final TimeUnit timeUnit) {
        return new llL1ii(new llL1ii.I1I() { // from class: Li1iLi.L丨1丨1丨I
            @Override // Li1iLi.llL1ii.I1I
            public final ScheduledFuture IL1Iii(llL1ii.ILil iLil) {
                LlLI1 llLI1 = this.f22877IL1Iii;
                return llLI1.f1716.schedule(new Callable() { // from class: Li1iLi.Ll丨1
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.f1718ill.f1715ill.submit(new Runnable() { // from class: Li1iLi.Lil
                            @Override // java.lang.Runnable
                            public final void run() {
                                LlLI1.Ilil(callable, iLil);
                            }
                        });
                    }
                }, j, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        return new llL1ii(new llL1ii.I1I() { // from class: Li1iLi.iI丨LLL1
            @Override // Li1iLi.llL1ii.I1I
            public final ScheduledFuture IL1Iii(llL1ii.ILil iLil) {
                LlLI1 llLI1 = this.f22880IL1Iii;
                return llLI1.f1716.scheduleAtFixedRate(new Runnable() { // from class: Li1iLi.丨il
                    @Override // java.lang.Runnable
                    public final void run() {
                        llLI1.f1715ill.execute(new Runnable() { // from class: Li1iLi.I丨L
                            @Override // java.lang.Runnable
                            public final void run() throws Exception {
                                LlLI1.m2296lLi1LL(runnable, iLil);
                            }
                        });
                    }
                }, j, j2, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        return new llL1ii(new llL1ii.I1I() { // from class: Li1iLi.I丨iL
            @Override // Li1iLi.llL1ii.I1I
            public final ScheduledFuture IL1Iii(llL1ii.ILil iLil) {
                LlLI1 llLI1 = this.f22873IL1Iii;
                return llLI1.f1716.scheduleWithFixedDelay(new Runnable() { // from class: Li1iLi.lIi丨I
                    @Override // java.lang.Runnable
                    public final void run() {
                        llLI1.f1715ill.execute(new Runnable() { // from class: Li1iLi.l丨Li1LL
                            @Override // java.lang.Runnable
                            public final void run() {
                                LlLI1.ILL(runnable, iLil);
                            }
                        });
                    }
                }, j, j2, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.f1715ill.submit(runnable, obj);
    }

    public LlLI1(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.f1715ill = executorService;
        this.f1716 = scheduledExecutorService;
    }

    public static /* synthetic */ void ILL(Runnable runnable, llL1ii.ILil iLil) {
        try {
            runnable.run();
        } catch (Exception e) {
            iLil.IL1Iii(e);
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static /* synthetic */ void m2291ILl(Runnable runnable, llL1ii.ILil iLil) {
        try {
            runnable.run();
            iLil.set(null);
        } catch (Exception e) {
            iLil.IL1Iii(e);
        }
    }

    public static /* synthetic */ void Ilil(Callable callable, llL1ii.ILil iLil) {
        try {
            iLil.set(callable.call());
        } catch (Exception e) {
            iLil.IL1Iii(e);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ void m2296lLi1LL(Runnable runnable, llL1ii.ILil iLil) throws Exception {
        try {
            runnable.run();
        } catch (Exception e) {
            iLil.IL1Iii(e);
            throw e;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.f1715ill.submit(runnable);
    }
}
