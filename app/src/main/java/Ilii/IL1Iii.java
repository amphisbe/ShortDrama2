package IliI;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class IL1Iii implements Subtitle {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Cue[] f617ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final long[] f618;

    @Override // com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int i) {
        Assertions.checkArgument(i >= 0);
        Assertions.checkArgument(i < this.f618.length);
        return this.f618[i];
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public List getCues(long j) {
        Cue cue;
        int iBinarySearchFloor = Util.binarySearchFloor(this.f618, j, true, false);
        return (iBinarySearchFloor == -1 || (cue = this.f617ill[iBinarySearchFloor]) == Cue.EMPTY) ? Collections.EMPTY_LIST : Collections.singletonList(cue);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return this.f618.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long j) {
        int iBinarySearchCeil = Util.binarySearchCeil(this.f618, j, false, false);
        if (iBinarySearchCeil < this.f618.length) {
            return iBinarySearchCeil;
        }
        return -1;
    }

    public IL1Iii(Cue[] cueArr, long[] jArr) {
        this.f617ill = cueArr;
        this.f618 = jArr;
    }
}
