package p272IiI1l;

import java.util.Objects;

/* JADX INFO: renamed from: 丨丨Ii丨I1l.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class lL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public long f34040IL1Iii = 0;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Runnable f34041ILil;

    public synchronized boolean IL1Iii(long j) {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = j;
        while (true) {
            long j2 = this.f34040IL1Iii;
            if (j2 > 0) {
                this.f34040IL1Iii = j2 - 1;
                return true;
            }
            if (jCurrentTimeMillis2 <= 0) {
                return false;
            }
            wait(jCurrentTimeMillis2);
            jCurrentTimeMillis2 = (jCurrentTimeMillis + j) - System.currentTimeMillis();
        }
    }

    public synchronized void ILil() {
        this.f34040IL1Iii++;
        notifyAll();
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof lL) && this.f34041ILil == ((lL) obj).f34041ILil;
    }

    public int hashCode() {
        return Objects.hashCode(this.f34041ILil);
    }

    public String toString() {
        return "Semaphore(" + this.f34041ILil + ")";
    }

    public lL(Runnable runnable) {
        this.f34041ILil = runnable;
    }
}
