package com.google.android.exoplayer2;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.StandaloneMediaClock;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class DefaultMediaClock implements MediaClock {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f5002IIiI = true;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Renderer f5003L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public MediaClock f5004LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final StandaloneMediaClock f5005ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f5006lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final PlaybackParametersListener f5007;

    public interface PlaybackParametersListener {
        void onPlaybackParametersChanged(PlaybackParameters playbackParameters);
    }

    public void Ilil() {
        this.f5006lliiI1 = true;
        this.f5005ill.start();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m4544lLi1LL() {
        this.f5006lliiI1 = false;
        this.f5005ill.stop();
    }

    public void I1I(long j) {
        this.f5005ill.resetPosition(j);
    }

    public void IL1Iii(Renderer renderer) {
        if (renderer == this.f5003L11) {
            this.f5004LlIl = null;
            this.f5003L11 = null;
            this.f5002IIiI = true;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m4541IL(boolean z) {
        Renderer renderer = this.f5003L11;
        if (renderer == null || renderer.isEnded()) {
            return true;
        }
        if (this.f5003L11.isReady()) {
            return false;
        }
        return z || this.f5003L11.hasReadStreamToEnd();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public PlaybackParameters getPlaybackParameters() {
        MediaClock mediaClock = this.f5004LlIl;
        return mediaClock != null ? mediaClock.getPlaybackParameters() : this.f5005ill.getPlaybackParameters();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public long getPositionUs() {
        return this.f5002IIiI ? this.f5005ill.getPositionUs() : ((MediaClock) Assertions.checkNotNull(this.f5004LlIl)).getPositionUs();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        MediaClock mediaClock = this.f5004LlIl;
        if (mediaClock != null) {
            mediaClock.setPlaybackParameters(playbackParameters);
            playbackParameters = this.f5004LlIl.getPlaybackParameters();
        }
        this.f5005ill.setPlaybackParameters(playbackParameters);
    }

    public DefaultMediaClock(PlaybackParametersListener playbackParametersListener, Clock clock) {
        this.f5007 = playbackParametersListener;
        this.f5005ill = new StandaloneMediaClock(clock);
    }

    public void ILil(Renderer renderer) throws ExoPlaybackException {
        MediaClock mediaClock;
        MediaClock mediaClock2 = renderer.getMediaClock();
        if (mediaClock2 != null && mediaClock2 != (mediaClock = this.f5004LlIl)) {
            if (mediaClock == null) {
                this.f5004LlIl = mediaClock2;
                this.f5003L11 = renderer;
                mediaClock2.setPlaybackParameters(this.f5005ill.getPlaybackParameters());
                return;
            }
            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m4542IiL(boolean z) {
        if (m4541IL(z)) {
            this.f5002IIiI = true;
            if (this.f5006lliiI1) {
                this.f5005ill.start();
                return;
            }
            return;
        }
        MediaClock mediaClock = (MediaClock) Assertions.checkNotNull(this.f5004LlIl);
        long positionUs = mediaClock.getPositionUs();
        if (this.f5002IIiI) {
            if (positionUs < this.f5005ill.getPositionUs()) {
                this.f5005ill.stop();
                return;
            } else {
                this.f5002IIiI = false;
                if (this.f5006lliiI1) {
                    this.f5005ill.start();
                }
            }
        }
        this.f5005ill.resetPosition(positionUs);
        PlaybackParameters playbackParameters = mediaClock.getPlaybackParameters();
        if (!playbackParameters.equals(this.f5005ill.getPlaybackParameters())) {
            this.f5005ill.setPlaybackParameters(playbackParameters);
            this.f5007.onPlaybackParametersChanged(playbackParameters);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long m4543iILLL1(boolean z) {
        m4542IiL(z);
        return getPositionUs();
    }
}
