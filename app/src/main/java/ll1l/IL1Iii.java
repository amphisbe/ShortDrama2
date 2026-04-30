package ll1l;

import java.util.concurrent.TimeUnit;
import p104iLiliI.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f31480I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Lil f31481IL1Iii = Lil.I1I();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public long f31482ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final long f17331IL = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final long f31479Ilil = TimeUnit.MINUTES.toMillis(30);

    public final synchronized long IL1Iii(int i) {
        if (I1I(i)) {
            return (long) Math.min(Math.pow(2.0d, this.f31480I1I) + this.f31481IL1Iii.Ilil(), f31479Ilil);
        }
        return f17331IL;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean ILil() {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.f31480I1I     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto L16
            iLiliI丨.Lil r0 = r4.f31481IL1Iii     // Catch: java.lang.Throwable -> L14
            long r0 = r0.IL1Iii()     // Catch: java.lang.Throwable -> L14
            long r2 = r4.f31482ILil     // Catch: java.lang.Throwable -> L14
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L12
            goto L16
        L12:
            r0 = 0
            goto L17
        L14:
            r0 = move-exception
            goto L19
        L16:
            r0 = 1
        L17:
            monitor-exit(r4)
            return r0
        L19:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ll1l.IL1Iii.ILil():boolean");
    }

    public final synchronized void Ilil() {
        this.f31480I1I = 0;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public synchronized void m13443lLi1LL(int i) {
        if (m13442IL(i)) {
            Ilil();
            return;
        }
        this.f31480I1I++;
        this.f31482ILil = this.f31481IL1Iii.IL1Iii() + IL1Iii(i);
    }

    public static boolean I1I(int i) {
        if (i != 429) {
            return i >= 500 && i < 600;
        }
        return true;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m13442IL(int i) {
        return (i >= 200 && i < 300) || i == 401 || i == 404;
    }
}
