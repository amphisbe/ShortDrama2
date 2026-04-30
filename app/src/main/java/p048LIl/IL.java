package p048LIl;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: LI丨l.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Executor f22556IL1Iii = new IL1Iii();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Executor f22557ILil = new ILil();

    /* JADX INFO: renamed from: LI丨l.I丨L$IL1Iii */
    public class IL1Iii implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            Ll1.m2073lL(runnable);
        }
    }

    /* JADX INFO: renamed from: LI丨l.I丨L$ILil */
    public class ILil implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    public static Executor IL1Iii() {
        return f22557ILil;
    }

    public static Executor ILil() {
        return f22556IL1Iii;
    }
}
