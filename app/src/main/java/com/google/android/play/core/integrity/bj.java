package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
import p019IlILil.AbstractC1199il;
import p019IlILil.LlIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class bj extends LlIl {
    final /* synthetic */ Context a;
    final /* synthetic */ bs b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(bs bsVar, TaskCompletionSource taskCompletionSource, Context context) {
        super(taskCompletionSource);
        this.a = context;
        Objects.requireNonNull(bsVar);
        this.b = bsVar;
    }

    @Override // p019IlILil.LlIl
    public final void b() {
        this.b.d.trySetResult(Integer.valueOf(AbstractC1199il.IL1Iii(this.a)));
    }
}
