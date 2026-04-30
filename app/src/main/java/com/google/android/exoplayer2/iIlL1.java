package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class iIlL1 extends AbstractConcatenatedTimeline {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final Timeline[] f5406IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final int[] f5407L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final HashMap f25797LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final int[] f5408LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int f5409ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final Object[] f5410lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final int f5411;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iIlL1(Collection collection, ShuffleOrder shuffleOrder) {
        super(false, shuffleOrder);
        int windowCount = 0;
        int size = collection.size();
        this.f5407L11 = new int[size];
        this.f5408LlIl = new int[size];
        this.f5406IIiI = new Timeline[size];
        this.f5410lliiI1 = new Object[size];
        this.f25797LLL = new HashMap();
        Iterator it = collection.iterator();
        int periodCount = 0;
        int i = 0;
        while (it.hasNext()) {
            iILiiLl iiliill = (iILiiLl) it.next();
            this.f5406IIiI[i] = iiliill.getTimeline();
            this.f5408LlIl[i] = windowCount;
            this.f5407L11[i] = periodCount;
            windowCount += this.f5406IIiI[i].getWindowCount();
            periodCount += this.f5406IIiI[i].getPeriodCount();
            this.f5410lliiI1[i] = iiliill.getUid();
            this.f25797LLL.put(this.f5410lliiI1[i], Integer.valueOf(i));
            i++;
        }
        this.f5409ill = windowCount;
        this.f5411 = periodCount;
    }

    public List ILil() {
        return Arrays.asList(this.f5406IIiI);
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    public int getChildIndexByChildUid(Object obj) {
        Integer num = (Integer) this.f25797LLL.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    public int getChildIndexByPeriodIndex(int i) {
        return Util.binarySearchFloor(this.f5407L11, i + 1, false, false);
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    public int getChildIndexByWindowIndex(int i) {
        return Util.binarySearchFloor(this.f5408LlIl, i + 1, false, false);
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    public Object getChildUidByChildIndex(int i) {
        return this.f5410lliiI1[i];
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    public int getFirstPeriodIndexByChildIndex(int i) {
        return this.f5407L11[i];
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    public int getFirstWindowIndexByChildIndex(int i) {
        return this.f5408LlIl[i];
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getPeriodCount() {
        return this.f5411;
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    public Timeline getTimelineByChildIndex(int i) {
        return this.f5406IIiI[i];
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getWindowCount() {
        return this.f5409ill;
    }
}
