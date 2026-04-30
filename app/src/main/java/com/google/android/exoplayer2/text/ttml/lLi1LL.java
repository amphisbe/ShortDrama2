package com.google.android.exoplayer2.text.ttml;

import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.exoplayer2.text.ttml.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class lLi1LL implements Subtitle {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final Map f5986IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Map f5987L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final Map f5988LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ILil f5989ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final long[] f5990;

    @Override // com.google.android.exoplayer2.text.Subtitle
    public List getCues(long j) {
        return this.f5989ill.m5340IiL(j, this.f5987L11, this.f5988LlIl, this.f5986IIiI);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int i) {
        return this.f5990[i];
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return this.f5990.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long j) {
        int iBinarySearchCeil = Util.binarySearchCeil(this.f5990, j, false, false);
        if (iBinarySearchCeil < this.f5990.length) {
            return iBinarySearchCeil;
        }
        return -1;
    }

    public lLi1LL(ILil iLil, Map map, Map map2, Map map3) {
        Map mapUnmodifiableMap;
        this.f5989ill = iLil;
        this.f5988LlIl = map2;
        this.f5986IIiI = map3;
        if (map != null) {
            mapUnmodifiableMap = Collections.unmodifiableMap(map);
        } else {
            mapUnmodifiableMap = Collections.EMPTY_MAP;
        }
        this.f5987L11 = mapUnmodifiableMap;
        this.f5990 = iLil.m5346il();
    }
}
