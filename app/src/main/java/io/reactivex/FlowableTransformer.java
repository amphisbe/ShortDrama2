package io.reactivex;

import io.reactivex.annotations.NonNull;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public interface FlowableTransformer<Upstream, Downstream> {
    @NonNull
    ILil apply(@NonNull Flowable<Upstream> flowable);
}
