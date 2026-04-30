package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.SlidingPercentile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class SlidingPercentile {
    private static final int MAX_RECYCLED_SAMPLES = 5;
    private static final int SORT_ORDER_BY_INDEX = 1;
    private static final int SORT_ORDER_BY_VALUE = 0;
    private static final int SORT_ORDER_NONE = -1;
    private final int maxWeight;
    private int nextSampleIndex;
    private int recycledSampleCount;
    private int totalWeight;
    private static final Comparator<ILil> INDEX_COMPARATOR = new Comparator() { // from class: i1iL1.lI丨lii
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return SlidingPercentile.IL1Iii((SlidingPercentile.ILil) obj, (SlidingPercentile.ILil) obj2);
        }
    };
    private static final Comparator<ILil> VALUE_COMPARATOR = new Comparator() { // from class: i1iL1.iIi1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((SlidingPercentile.ILil) obj).f26301I1I, ((SlidingPercentile.ILil) obj2).f26301I1I);
        }
    };
    private final ILil[] recycledSamples = new ILil[5];
    private final ArrayList<ILil> samples = new ArrayList<>();
    private int currentSortOrder = -1;

    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public float f26301I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f26302IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f26303ILil;

        public ILil() {
        }
    }

    public static /* synthetic */ int IL1Iii(ILil iLil, ILil iLil2) {
        return iLil.f26302IL1Iii - iLil2.f26302IL1Iii;
    }

    private void ensureSortedByIndex() {
        if (this.currentSortOrder != 1) {
            Collections.sort(this.samples, INDEX_COMPARATOR);
            this.currentSortOrder = 1;
        }
    }

    private void ensureSortedByValue() {
        if (this.currentSortOrder != 0) {
            Collections.sort(this.samples, VALUE_COMPARATOR);
            this.currentSortOrder = 0;
        }
    }

    public void reset() {
        this.samples.clear();
        this.currentSortOrder = -1;
        this.nextSampleIndex = 0;
        this.totalWeight = 0;
    }

    public SlidingPercentile(int i) {
        this.maxWeight = i;
    }

    public void addSample(int i, float f) {
        ILil iLil;
        ensureSortedByIndex();
        int i2 = this.recycledSampleCount;
        if (i2 > 0) {
            ILil[] iLilArr = this.recycledSamples;
            int i3 = i2 - 1;
            this.recycledSampleCount = i3;
            iLil = iLilArr[i3];
        } else {
            iLil = new ILil();
        }
        int i4 = this.nextSampleIndex;
        this.nextSampleIndex = i4 + 1;
        iLil.f26302IL1Iii = i4;
        iLil.f26303ILil = i;
        iLil.f26301I1I = f;
        this.samples.add(iLil);
        this.totalWeight += i;
        while (true) {
            int i5 = this.totalWeight;
            int i6 = this.maxWeight;
            if (i5 > i6) {
                int i7 = i5 - i6;
                ILil iLil2 = this.samples.get(0);
                int i8 = iLil2.f26303ILil;
                if (i8 <= i7) {
                    this.totalWeight -= i8;
                    this.samples.remove(0);
                    int i9 = this.recycledSampleCount;
                    if (i9 < 5) {
                        ILil[] iLilArr2 = this.recycledSamples;
                        this.recycledSampleCount = i9 + 1;
                        iLilArr2[i9] = iLil2;
                    }
                } else {
                    iLil2.f26303ILil = i8 - i7;
                    this.totalWeight -= i7;
                }
            } else {
                return;
            }
        }
    }

    public float getPercentile(float f) {
        ensureSortedByValue();
        float f2 = f * this.totalWeight;
        int i = 0;
        for (int i2 = 0; i2 < this.samples.size(); i2++) {
            ILil iLil = this.samples.get(i2);
            i += iLil.f26303ILil;
            if (i >= f2) {
                return iLil.f26301I1I;
            }
        }
        if (this.samples.isEmpty()) {
            return Float.NaN;
        }
        return this.samples.get(r5.size() - 1).f26301I1I;
    }
}
