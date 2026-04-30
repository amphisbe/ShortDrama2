package com.example.mvvm.bus;

import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import com.safedk.android.analytics.events.CrashEvent;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\b\u0012\u0004\u0012\u0002H\t0\u0006\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000bJ \u0010\f\u001a\b\u0012\u0004\u0012\u0002H\t0\u0006\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000bJ \u0010\r\u001a\b\u0012\u0004\u0012\u0002H\t0\u000e\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000bJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\t0\u000e\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000bR \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/example/mvvm/bus/SharedFlowBus;", "", "<init>", "()V", CrashEvent.f, "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "stickyEvents", "with", "T", "objectKey", "Ljava/lang/Class;", "withSticky", "on", "Landroidx/lifecycle/LiveData;", "onSticky", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharedFlowBus {

    @NotNull
    public static final SharedFlowBus INSTANCE = new SharedFlowBus();

    @NotNull
    private static ConcurrentHashMap<Object, MutableSharedFlow<Object>> events = new ConcurrentHashMap<>();

    @NotNull
    private static ConcurrentHashMap<Object, MutableSharedFlow<Object>> stickyEvents = new ConcurrentHashMap<>();

    @NotNull
    public final <T> LiveData<T> on(@NotNull Class<T> objectKey) {
        Intrinsics.checkNotNullParameter(objectKey, "objectKey");
        return FlowLiveDataConversions.asLiveData$default(with(objectKey), (CoroutineContext) null, 0L, 3, (Object) null);
    }

    @NotNull
    public final <T> LiveData<T> onSticky(@NotNull Class<T> objectKey) {
        Intrinsics.checkNotNullParameter(objectKey, "objectKey");
        return FlowLiveDataConversions.asLiveData$default(withSticky(objectKey), (CoroutineContext) null, 0L, 3, (Object) null);
    }

    @NotNull
    public final <T> MutableSharedFlow<T> with(@NotNull Class<T> objectKey) {
        Intrinsics.checkNotNullParameter(objectKey, "objectKey");
        if (!events.containsKey(objectKey)) {
            events.put(objectKey, SharedFlowKt.MutableSharedFlow(0, 1, BufferOverflow.DROP_OLDEST));
        }
        SharedFlow sharedFlow = events.get(objectKey);
        Intrinsics.checkNotNull(sharedFlow, "null cannot be cast to non-null type kotlinx.coroutines.flow.MutableSharedFlow<T of com.example.mvvm.bus.SharedFlowBus.with>");
        return (MutableSharedFlow) sharedFlow;
    }

    @NotNull
    public final <T> MutableSharedFlow<T> withSticky(@NotNull Class<T> objectKey) {
        Intrinsics.checkNotNullParameter(objectKey, "objectKey");
        if (!stickyEvents.containsKey(objectKey)) {
            stickyEvents.put(objectKey, SharedFlowKt.MutableSharedFlow(1, 1, BufferOverflow.DROP_OLDEST));
        }
        SharedFlow sharedFlow = stickyEvents.get(objectKey);
        Intrinsics.checkNotNull(sharedFlow, "null cannot be cast to non-null type kotlinx.coroutines.flow.MutableSharedFlow<T of com.example.mvvm.bus.SharedFlowBus.withSticky>");
        return (MutableSharedFlow) sharedFlow;
    }

    private SharedFlowBus() {
    }
}
