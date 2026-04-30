package com.example.mvvm.bus;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0006\u0018\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u0002H\u0006H\u0086\b¢\u0006\u0002\u0010\nJI\u0010\u000b\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0006\u0018\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u0011H\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00050\u000fH\u0086\bø\u0001\u0000JA\u0010\u0012\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0006\u0018\u00012\u0006\u0010\u0007\u001a\u00020\b2#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u0011H\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00050\u000fH\u0086\bø\u0001\u0000JA\u0010\u0013\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0006\u0018\u00012\u0006\u0010\u0007\u001a\u00020\b2#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u0011H\u0006¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00050\u000fH\u0086\bø\u0001\u0000R\u001a\u0010\u0014\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001a"}, d2 = {"Lcom/example/mvvm/bus/Bus;", "", "<init>", "()V", "post", "", "T", "key", "", "value", "(Ljava/lang/String;Ljava/lang/Object;)V", "observe", "owner", "Landroidx/lifecycle/LifecycleOwner;", "observer", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "observeForever", "removeObserver", "LoadingState", "getLoadingState", "()Ljava/lang/String;", "setLoadingState", "(Ljava/lang/String;)V", "CLOSE_ALL_PROCESS", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Bus {

    @NotNull
    public static final String CLOSE_ALL_PROCESS = "close_all_process";

    @NotNull
    public static final Bus INSTANCE = new Bus();

    @NotNull
    private static String LoadingState = "LoadingState";

    @NotNull
    public final String getLoadingState() {
        return LoadingState;
    }

    public final /* synthetic */ <T> void observe(String key, LifecycleOwner owner, final Function1<? super T, Unit> observer) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.reifiedOperationMarker(4, "T");
        p2691lIii.IL1Iii.ILil(key, Object.class).mo15763IL(owner, new Observer() { // from class: com.example.mvvm.bus.Bus.observe.1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                observer.invoke(t);
            }
        });
    }

    public final /* synthetic */ <T> void observeForever(String key, final Function1<? super T, Unit> observer) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.reifiedOperationMarker(4, "T");
        p2691lIii.IL1Iii.ILil(key, Object.class).IL1Iii(new Observer() { // from class: com.example.mvvm.bus.Bus.observeForever.1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                observer.invoke(t);
            }
        });
    }

    public final /* synthetic */ <T> void post(String key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.reifiedOperationMarker(4, "T");
        p2691lIii.IL1Iii.ILil(key, Object.class).I1I(value);
    }

    public final /* synthetic */ <T> void removeObserver(String key, final Function1<? super T, Unit> observer) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.reifiedOperationMarker(4, "T");
        p2691lIii.IL1Iii.ILil(key, Object.class).ILil(new Observer() { // from class: com.example.mvvm.bus.Bus.removeObserver.1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                observer.invoke(t);
            }
        });
    }

    public final void setLoadingState(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        LoadingState = str;
    }

    private Bus() {
    }
}
