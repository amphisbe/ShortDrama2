package com.drake.brv.listener;

import android.os.SystemClock;
import android.view.View;
import com.drake.brv.utils.BRV;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B(\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0006H\u0016R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001f\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00038B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/drake/brv/listener/OnDebounceClickListener;", "Landroid/view/View$OnClickListener;", "interval", "", "block", "Lkotlin/Function1;", "Landroid/view/View;", "", "Lkotlin/ExtensionFunctionType;", "(JLkotlin/jvm/functions/Function1;)V", "_lastDebounceClickTime", "value", "lastDebounceClickTime", "getLastDebounceClickTime", "()J", "setLastDebounceClickTime", "(J)V", "onClick", "v", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
final class OnDebounceClickListener implements View.OnClickListener {
    private long _lastDebounceClickTime;

    @NotNull
    private Function1<? super View, Unit> block;
    private final long interval;

    public OnDebounceClickListener(long j, @NotNull Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.interval = j;
        this.block = block;
    }

    private final long getLastDebounceClickTime() {
        BRV brv = BRV.INSTANCE;
        return brv.getDebounceGlobalEnabled() ? brv.getLastDebounceClickTime() : this._lastDebounceClickTime;
    }

    private final void setLastDebounceClickTime(long j) {
        BRV brv = BRV.INSTANCE;
        if (brv.getDebounceGlobalEnabled()) {
            brv.setLastDebounceClickTime(j);
        } else {
            this._lastDebounceClickTime = j;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - getLastDebounceClickTime() > this.interval) {
            setLastDebounceClickTime(jElapsedRealtime);
            this.block.invoke(v);
        }
    }

    public /* synthetic */ OnDebounceClickListener(long j, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 500L : j, function1);
    }
}
