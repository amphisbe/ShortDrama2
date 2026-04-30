package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeSource;
import io.reactivex.functions.Function;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public enum MaybeToPublisher implements Function<MaybeSource<Object>, ILil> {
    INSTANCE;

    public static <T> Function<MaybeSource<T>, ILil> instance() {
        return INSTANCE;
    }

    @Override // io.reactivex.functions.Function
    public ILil apply(MaybeSource<Object> maybeSource) throws Exception {
        return new MaybeToFlowable(maybeSource);
    }
}
