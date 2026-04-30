package com.bytedance.sdk.openadsdk.core.Rct;

import android.util.Pair;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Czi {
    protected String ax;
    private final AdEvents cHk;
    protected VastProperties gq;
    private final AdSession jK;
    private boolean Czi = false;
    protected boolean gb = false;
    protected int pFY = 0;

    public void ax() {
        gb(4);
    }

    public void gb(float f, boolean z) {
    }

    public void gq() {
        gb(3);
    }

    public void pFY(int i) {
    }

    public void gb(boolean z) {
    }

    public void pFY() {
        gb(1);
    }

    public Czi(AdSession adSession, AdEvents adEvents, View view) {
        this.jK = adSession;
        this.cHk = adEvents;
        this.ax = adSession.getAdSessionId();
        gb(view);
    }

    public void gb(boolean z, float f) {
    }

    public void gb(View view) {
        AdSession adSession;
        if (view == null || (adSession = this.jK) == null) {
            return;
        }
        adSession.registerAdView(view);
    }

    public void gb(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.jK;
        if (adSession != null) {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
        }
    }

    public boolean gb() {
        return this.gb;
    }

    public void gb(int i) {
        int i2;
        if (this.jK == null || this.cHk == null || !jK.ax()) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 || (i2 = this.pFY) == 0 || i2 == 4) {
                        return;
                    }
                    this.jK.finish();
                    this.gb = false;
                } else {
                    if (this.Czi) {
                        return;
                    }
                    int i3 = this.pFY;
                    if (i3 != 1 && i3 != 2) {
                        return;
                    }
                    this.cHk.impressionOccurred();
                    this.Czi = true;
                }
            } else {
                if (this.pFY != 0) {
                    return;
                }
                this.jK.start();
                if (this.gq == null) {
                    this.gq = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                }
                this.cHk.loaded(this.gq);
                this.gb = true;
                this.gq = null;
            }
        } else {
            if (this.pFY != 0) {
                return;
            }
            this.jK.start();
            this.cHk.loaded();
            this.gb = true;
        }
        this.pFY = i;
    }

    public void gb(Set<Pair<View, FriendlyObstructionPurpose>> set) {
        for (Pair<View, FriendlyObstructionPurpose> pair : set) {
            gb((View) pair.first, (FriendlyObstructionPurpose) pair.second);
        }
    }
}
