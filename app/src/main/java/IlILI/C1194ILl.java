package IlILI;

import android.util.SparseLongArray;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: renamed from: IlILI.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class C1194ILl implements MediaClock {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final SparseLongArray f536ill = new SparseLongArray();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public long f537;

    @Override // com.google.android.exoplayer2.util.MediaClock
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
    }

    public void IL1Iii(int i, long j) {
        long j2 = this.f536ill.get(i, -9223372036854775807L);
        if (j2 == -9223372036854775807L || j > j2) {
            this.f536ill.put(i, j);
            if (j2 == -9223372036854775807L || j2 == this.f537) {
                this.f537 = Util.minValue(this.f536ill);
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public PlaybackParameters getPlaybackParameters() {
        return PlaybackParameters.DEFAULT;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public long getPositionUs() {
        return this.f537;
    }
}
