package l11;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class IL1Iii implements Subtitle {

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final IL1Iii f16735 = new IL1Iii();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final List f16736ill;

    public IL1Iii(Cue cue) {
        this.f16736ill = Collections.singletonList(cue);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public List getCues(long j) {
        return j >= 0 ? this.f16736ill : Collections.EMPTY_LIST;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int i) {
        Assertions.checkArgument(i == 0);
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long j) {
        return j < 0 ? 0 : -1;
    }

    public IL1Iii() {
        this.f16736ill = Collections.EMPTY_LIST;
    }
}
