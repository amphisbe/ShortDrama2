package io.reactivex.internal.fuseable;

import p078LiLlI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public interface QueueSubscription<T> extends QueueFuseable<T>, IL {
    @Override // p078LiLlI.IL
    /* synthetic */ void cancel();

    @Override // p078LiLlI.IL
    /* synthetic */ void request(long j);
}
