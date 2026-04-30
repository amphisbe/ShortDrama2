package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.iIi1;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class LlLI1 extends lIlii {

    public static final class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Future f7167ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final InterfaceC2054ILl f7168;

        @Override // java.lang.Runnable
        public void run() {
            Throwable thIL1Iii;
            Object obj = this.f7167ill;
            if ((obj instanceof lILIlI.IL1Iii) && (thIL1Iii = lILIlI.ILil.IL1Iii((lILIlI.IL1Iii) obj)) != null) {
                this.f7168.onFailure(thIL1Iii);
                return;
            }
            try {
                this.f7168.onSuccess(LlLI1.ILil(this.f7167ill));
            } catch (ExecutionException e) {
                this.f7168.onFailure(e.getCause());
            } catch (Throwable th) {
                this.f7168.onFailure(th);
            }
        }

        public IL1Iii(Future future, InterfaceC2054ILl interfaceC2054ILl) {
            this.f7167ill = future;
            this.f7168 = interfaceC2054ILl;
        }

        public String toString() {
            return p016IiL.ILL.ILil(this).ILL(this.f7168).toString();
        }
    }

    public static final class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final boolean f26729IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final ImmutableList f26730ILil;

        public class IL1Iii implements Callable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Runnable f7169ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ ILil f7170;

            public IL1Iii(ILil iLil, Runnable runnable) {
                this.f7169ill = runnable;
                this.f7170 = iLil;
            }

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.f7169ill.run();
                return null;
            }
        }

        public /* synthetic */ ILil(boolean z, ImmutableList immutableList, Lil lil) {
            this(z, immutableList);
        }

        public ILil(boolean z, ImmutableList immutableList) {
            this.f26729IL1Iii = z;
            this.f26730ILil = immutableList;
        }

        public lL IL1Iii(Callable callable, Executor executor) {
            return new L11I(this.f26730ILil, this.f26729IL1Iii, executor, callable);
        }

        public lL ILil(Runnable runnable, Executor executor) {
            return IL1Iii(new IL1Iii(this, runnable), executor);
        }
    }

    public static lL Ilil() {
        return iIi1.f7177;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static lL m6408IL(Object obj) {
        return obj == null ? iIi1.f7177 : new iIi1(obj);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static ILil m6409lLi1LL(Iterable iterable) {
        return new ILil(false, ImmutableList.copyOf(iterable), null);
    }

    public static lL I1I(Throwable th) {
        p016IiL.LlLI1.m416llL1ii(th);
        return new iIi1.IL1Iii(th);
    }

    public static void IL1Iii(lL lLVar, InterfaceC2054ILl interfaceC2054ILl, Executor executor) {
        p016IiL.LlLI1.m416llL1ii(interfaceC2054ILl);
        lLVar.addListener(new IL1Iii(lLVar, interfaceC2054ILl), executor);
    }

    public static Object ILil(Future future) {
        p016IiL.LlLI1.m420l(future.isDone(), "Future was expected to be done: %s", future);
        return AbstractC2057LLlI1.IL1Iii(future);
    }
}
