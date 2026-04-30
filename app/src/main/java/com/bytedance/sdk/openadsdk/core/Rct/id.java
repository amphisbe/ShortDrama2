package com.bytedance.sdk.openadsdk.core.Rct;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.media.InteractionType;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.adsession.media.PlayerState;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class id extends Czi {
    private boolean cHk;

    @NonNull
    private final MediaEvents jK;

    @Override // com.bytedance.sdk.openadsdk.core.Rct.Czi
    public void gb(boolean z, float f) {
        if (z) {
            this.gq = VastProperties.createVastPropertiesForSkippableMedia(f, true, Position.STANDALONE);
        } else {
            this.gq = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        }
        gb(2);
    }

    public id(@NonNull AdSession adSession, @NonNull AdEvents adEvents, @NonNull View view, @NonNull MediaEvents mediaEvents) {
        super(adSession, adEvents, view);
        this.jK = mediaEvents;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Rct.Czi
    public void pFY(int i) {
        float f;
        if (!gb()) {
            return;
        }
        switch (i) {
            case 0:
                this.jK.pause();
                break;
            case 1:
                this.jK.resume();
                break;
            case 2:
            case 14:
                this.jK.skipped();
                break;
            case 4:
                this.jK.bufferStart();
                break;
            case 5:
                this.jK.bufferFinish();
                break;
            case 6:
                this.jK.firstQuartile();
                break;
            case 7:
                this.jK.midpoint();
                break;
            case 8:
                this.jK.thirdQuartile();
                break;
            case 9:
                this.jK.complete();
                break;
            case 10:
                this.jK.playerStateChange(PlayerState.FULLSCREEN);
                break;
            case 11:
                this.jK.playerStateChange(PlayerState.NORMAL);
                break;
            case 12:
                MediaEvents mediaEvents = this.jK;
                if (this.cHk) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                mediaEvents.volumeChange(f);
                break;
            case 13:
                this.jK.adUserInteraction(InteractionType.CLICK);
                break;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Rct.Czi
    public void gb(float f, boolean z) {
        if (gb()) {
            this.jK.start(f, z ? 0.0f : 1.0f);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Rct.Czi
    public void gb(boolean z) {
        this.cHk = z;
        pFY(12);
    }
}
