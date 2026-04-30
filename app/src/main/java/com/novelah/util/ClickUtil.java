package com.novelah.util;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f¢\u0006\u0002\b\u000e¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0012"}, d2 = {"Lcom/novelah/util/ClickUtil;", "", "<init>", "()V", "debounceSuspend", "Lkotlin/Function0;", "", "delayMs", "", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "f", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(JLkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function0;", "debounceOnMainThread", "callback", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClickUtil {

    @NotNull
    public static final ClickUtil INSTANCE = new ClickUtil();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void debounceOnMainThread$lambda$2(Function0 function0) {
    }

    public static /* synthetic */ void debounceOnMainThread$default(ClickUtil clickUtil, long j, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 500;
        }
        clickUtil.debounceOnMainThread(j, function0);
    }

    public static /* synthetic */ Function0 debounceSuspend$default(ClickUtil clickUtil, long j, CoroutineScope coroutineScope, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 1000;
        }
        return clickUtil.debounceSuspend(j, coroutineScope, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, kotlinx.coroutines.Job] */
    public static final Unit debounceSuspend$lambda$0(Ref.ObjectRef objectRef, CoroutineScope coroutineScope, long j, Function2 function2) {
        Job job = (Job) objectRef.element;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        objectRef.element = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ClickUtil$debounceSuspend$1$1(j, objectRef, function2, null), 3, null);
        return Unit.INSTANCE;
    }

    public final void debounceOnMainThread(long delayMs, @NotNull final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Handler handler = new Handler(Looper.getMainLooper());
        Runnable runnable = new Runnable() { // from class: com.novelah.util.lIi丨I
            @Override // java.lang.Runnable
            public final void run() {
                ClickUtil.debounceOnMainThread$lambda$2(callback);
            }
        };
        Intrinsics.checkNotNull(runnable);
        handler.postDelayed(runnable, delayMs);
    }

    @NotNull
    public final Function0<Unit> debounceSuspend(final long delayMs, @NotNull final CoroutineScope coroutineScope, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> f) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(f, "f");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        return new Function0() { // from class: com.novelah.util.Ll丨1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ClickUtil.debounceSuspend$lambda$0(objectRef, coroutineScope, delayMs, f);
            }
        };
    }

    private ClickUtil() {
    }
}
