package llIl;

import com.google.firebase.messaging.threads.ThreadPriority;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final llIl.IL1Iii f31492IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static volatile llIl.IL1Iii f31493ILil;

    /* JADX INFO: renamed from: llIl.ILil$ILil, reason: collision with other inner class name */
    public static class C1105ILil implements llIl.IL1Iii {
        public C1105ILil() {
        }

        @Override // llIl.IL1Iii
        public ExecutorService IL1Iii(ThreadFactory threadFactory, ThreadPriority threadPriority) {
            return ILil(1, threadFactory, threadPriority);
        }

        public ExecutorService ILil(int i, ThreadFactory threadFactory, ThreadPriority threadPriority) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return Executors.unconfigurableExecutorService(threadPoolExecutor);
        }
    }

    static {
        C1105ILil c1105ILil = new C1105ILil();
        f31492IL1Iii = c1105ILil;
        f31493ILil = c1105ILil;
    }

    public static llIl.IL1Iii IL1Iii() {
        return f31493ILil;
    }
}
