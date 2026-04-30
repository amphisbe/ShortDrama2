package com.google.android.exoplayer2.text.ssa;

import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ILil implements Subtitle {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final List f5944ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final List f5945;

    @Override // com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int i) {
        Assertions.checkArgument(i >= 0);
        Assertions.checkArgument(i < this.f5945.size());
        return ((Long) this.f5945.get(i)).longValue();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public List getCues(long j) {
        int iBinarySearchFloor = Util.binarySearchFloor((List<? extends Comparable<? super Long>>) this.f5945, Long.valueOf(j), true, false);
        return iBinarySearchFloor == -1 ? Collections.EMPTY_LIST : (List) this.f5944ill.get(iBinarySearchFloor);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return this.f5945.size();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long j) {
        int iBinarySearchCeil = Util.binarySearchCeil((List<? extends Comparable<? super Long>>) this.f5945, Long.valueOf(j), false, false);
        if (iBinarySearchCeil < this.f5945.size()) {
            return iBinarySearchCeil;
        }
        return -1;
    }

    public ILil(List list, List list2) {
        this.f5944ill = list;
        this.f5945 = list2;
    }
}
