package io.reactivex.internal.operators.parallel;

import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableConcatMap;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.parallel.ParallelFlowable;
import p078LiLlI.I1I;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ParallelConcatMap<T, R> extends ParallelFlowable<R> {
    final ErrorMode errorMode;
    final Function<? super T, ? extends ILil> mapper;
    final int prefetch;
    final ParallelFlowable<T> source;

    @Override // io.reactivex.parallel.ParallelFlowable
    public int parallelism() {
        return this.source.parallelism();
    }

    public ParallelConcatMap(ParallelFlowable<T> parallelFlowable, Function<? super T, ? extends ILil> function, int i, ErrorMode errorMode) {
        this.source = parallelFlowable;
        this.mapper = (Function) ObjectHelper.requireNonNull(function, "mapper");
        this.prefetch = i;
        this.errorMode = (ErrorMode) ObjectHelper.requireNonNull(errorMode, "errorMode");
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public void subscribe(I1I[] i1iArr) {
        if (!validate(i1iArr)) {
            return;
        }
        int length = i1iArr.length;
        I1I[] i1iArr2 = new I1I[length];
        for (int i = 0; i < length; i++) {
            i1iArr2[i] = FlowableConcatMap.subscribe(i1iArr[i], this.mapper, this.prefetch, this.errorMode);
        }
        this.source.subscribe(i1iArr2);
    }
}
