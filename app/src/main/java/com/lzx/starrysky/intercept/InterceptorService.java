package com.lzx.starrysky.intercept;

import android.os.AsyncTask;
import com.lzx.starrysky.SongInfo;
import com.lzx.starrysky.intercept.InterceptorService;
import com.lzx.starrysky.utils.MainLooper;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\n2\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J,\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002R \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/lzx/starrysky/intercept/InterceptorService;", "", "<init>", "()V", "interceptors", "", "Lkotlin/Pair;", "Lcom/lzx/starrysky/intercept/StarrySkyInterceptor;", "", "attachInterceptors", "", "handlerInterceptor", "songInfo", "Lcom/lzx/starrysky/SongInfo;", "callback", "Lcom/lzx/starrysky/intercept/InterceptCallback;", "doInterceptor", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "doInterceptImpl", "interceptor", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InterceptorService {

    @NotNull
    private List<Pair<StarrySkyInterceptor, String>> interceptors = new ArrayList();

    /* JADX INFO: renamed from: com.lzx.starrysky.intercept.InterceptorService$doInterceptImpl$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"com/lzx/starrysky/intercept/InterceptorService$doInterceptImpl$1", "Lcom/lzx/starrysky/intercept/InterceptCallback;", "onNext", "", "songInfo", "Lcom/lzx/starrysky/SongInfo;", "onInterrupt", "msg", "", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements InterceptCallback {
        final /* synthetic */ InterceptCallback $callback;
        final /* synthetic */ int $index;

        public AnonymousClass1(int i, InterceptCallback interceptCallback) {
            this.$index = i;
            this.$callback = interceptCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onInterrupt$lambda$0(InterceptCallback interceptCallback, String str) {
            if (interceptCallback != null) {
                interceptCallback.onInterrupt(str);
            }
        }

        @Override // com.lzx.starrysky.intercept.InterceptCallback
        public void onInterrupt(final String msg) {
            MainLooper companion = MainLooper.INSTANCE.getInstance();
            final InterceptCallback interceptCallback = this.$callback;
            companion.runOnUiThread(new Runnable() { // from class: com.lzx.starrysky.intercept.I丨L
                @Override // java.lang.Runnable
                public final void run() {
                    InterceptorService.AnonymousClass1.onInterrupt$lambda$0(interceptCallback, msg);
                }
            });
        }

        @Override // com.lzx.starrysky.intercept.InterceptCallback
        public void onNext(SongInfo songInfo) {
            InterceptorService.this.doInterceptor(this.$index + 1, songInfo, this.$callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doInterceptImpl(StarrySkyInterceptor interceptor, int index, SongInfo songInfo, InterceptCallback callback) {
        interceptor.process(songInfo, new AnonymousClass1(index, callback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doInterceptor(final int index, final SongInfo songInfo, final InterceptCallback callback) {
        if (index >= this.interceptors.size()) {
            MainLooper.INSTANCE.getInstance().runOnUiThread(new Runnable() { // from class: com.lzx.starrysky.intercept.I1I
                @Override // java.lang.Runnable
                public final void run() {
                    InterceptorService.doInterceptor$lambda$4(callback, songInfo);
                }
            });
            return;
        }
        Pair<StarrySkyInterceptor, String> pair = this.interceptors.get(index);
        final StarrySkyInterceptor first = pair.getFirst();
        if (Intrinsics.areEqual(pair.getSecond(), InterceptorThread.UI)) {
            MainLooper.INSTANCE.getInstance().runOnUiThread(new Runnable() { // from class: com.lzx.starrysky.intercept.IL1Iii
                @Override // java.lang.Runnable
                public final void run() {
                    this.f8367ill.doInterceptImpl(first, index, songInfo, callback);
                }
            });
        } else {
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: com.lzx.starrysky.intercept.ILil
                @Override // java.lang.Runnable
                public final void run() {
                    this.f8372ill.doInterceptImpl(first, index, songInfo, callback);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doInterceptor$lambda$4(InterceptCallback interceptCallback, SongInfo songInfo) {
        if (interceptCallback != null) {
            interceptCallback.onNext(songInfo);
        }
    }

    public final void attachInterceptors(@NotNull List<Pair<StarrySkyInterceptor, String>> interceptors) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.interceptors.clear();
        this.interceptors.addAll(interceptors);
    }

    public final void handlerInterceptor(@Nullable SongInfo songInfo, @Nullable InterceptCallback callback) {
        Object objM11159constructorimpl;
        List<Pair<StarrySkyInterceptor, String>> list = this.interceptors;
        if (list == null || list.isEmpty()) {
            if (callback != null) {
                callback.onNext(songInfo);
                return;
            }
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            doInterceptor(0, songInfo, callback);
            objM11159constructorimpl = Result.m11159constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM11159constructorimpl = Result.m11159constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM11162exceptionOrNullimpl = Result.m11162exceptionOrNullimpl(objM11159constructorimpl);
        if (thM11162exceptionOrNullimpl != null && callback != null) {
            callback.onInterrupt(thM11162exceptionOrNullimpl.getMessage());
        }
        Result.m11158boximpl(objM11159constructorimpl);
    }
}
