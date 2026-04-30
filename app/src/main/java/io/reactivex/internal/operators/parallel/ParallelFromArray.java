package io.reactivex.internal.operators.parallel;

import io.reactivex.parallel.ParallelFlowable;
import p078LiLlI.I1I;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ParallelFromArray<T> extends ParallelFlowable<T> {
    final ILil[] sources;

    @Override // io.reactivex.parallel.ParallelFlowable
    public int parallelism() {
        return this.sources.length;
    }

    public ParallelFromArray(ILil[] iLilArr) {
        this.sources = iLilArr;
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public void subscribe(I1I[] i1iArr) {
        if (validate(i1iArr)) {
            int length = i1iArr.length;
            for (int i = 0; i < length; i++) {
                this.sources[i].subscribe(i1iArr[i]);
            }
        }
    }
}
