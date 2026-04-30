package p116il1L;

import I1i.Ll1;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;
import lILi1lLl.iILLL1;

/* JADX INFO: renamed from: il1L丨.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C3394LLlI1 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f30404I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f30405IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Ll1 f30406ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final AtomicBoolean f30407Ilil = new AtomicBoolean(false);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final lILi1lLl.IL1Iii f15773IL;

    /* JADX INFO: renamed from: il1L丨.丨丨LLlI1$IL1Iii */
    public interface IL1Iii {
        void IL1Iii(Ll1 ll1, Thread thread, Throwable th);
    }

    public final boolean ILil(Thread thread, Throwable th) {
        if (thread == null) {
            iILLL1.m12885lLi1LL().m12886IL("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th == null) {
            iILLL1.m12885lLi1LL().m12886IL("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.f15773IL.I1I()) {
            return true;
        }
        iILLL1.m12885lLi1LL().ILil("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    public boolean IL1Iii() {
        return this.f30407Ilil.get();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.f30407Ilil.set(true);
        try {
            try {
                if (ILil(thread, th)) {
                    this.f30405IL1Iii.IL1Iii(this.f30406ILil, thread, th);
                } else {
                    iILLL1.m12885lLi1LL().ILil("Uncaught exception will not be recorded by Crashlytics.");
                }
                if (this.f30404I1I != null) {
                    iILLL1.m12885lLi1LL().ILil("Completed exception processing. Invoking default exception handler.");
                    this.f30404I1I.uncaughtException(thread, th);
                } else {
                    iILLL1.m12885lLi1LL().ILil("Completed exception processing, but no default exception handler.");
                    System.exit(1);
                }
                this.f30407Ilil.set(false);
            } catch (Exception e) {
                iILLL1.m12885lLi1LL().Ilil("An error occurred in the uncaught exception handler", e);
                if (this.f30404I1I != null) {
                    iILLL1.m12885lLi1LL().ILil("Completed exception processing. Invoking default exception handler.");
                    this.f30404I1I.uncaughtException(thread, th);
                } else {
                    iILLL1.m12885lLi1LL().ILil("Completed exception processing, but no default exception handler.");
                    System.exit(1);
                }
                this.f30407Ilil.set(false);
            }
        } catch (Throwable th2) {
            if (this.f30404I1I != null) {
                iILLL1.m12885lLi1LL().ILil("Completed exception processing. Invoking default exception handler.");
                this.f30404I1I.uncaughtException(thread, th);
            } else {
                iILLL1.m12885lLi1LL().ILil("Completed exception processing, but no default exception handler.");
                System.exit(1);
            }
            this.f30407Ilil.set(false);
            throw th2;
        }
    }

    public C3394LLlI1(IL1Iii iL1Iii, Ll1 ll1, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, lILi1lLl.IL1Iii iL1Iii2) {
        this.f30405IL1Iii = iL1Iii;
        this.f30406ILil = ll1;
        this.f30404I1I = uncaughtExceptionHandler;
        this.f15773IL = iL1Iii2;
    }
}
