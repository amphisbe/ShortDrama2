package com.smartdigimkt.a;

import android.view.View;
import com.iab.omid.library.toponad.adsession.AdEvents;
import com.iab.omid.library.toponad.adsession.AdSession;
import com.iab.omid.library.toponad.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.toponad.adsession.media.MediaEvents;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class b implements com.smartdigimkt.k5.b {
    private final String a = b.class.getSimpleName();
    private AdSession b;
    private AdEvents c;
    private MediaEvents d;

    @Override // com.smartdigimkt.k5.b
    public void a() {
        AdSession adSession = this.b;
        if (adSession != null) {
            adSession.finish();
        }
    }

    @Override // com.smartdigimkt.k5.b
    public void b(View view) {
        AdSession adSession = this.b;
        if (adSession == null || view == null) {
            return;
        }
        adSession.registerAdView(view);
    }

    @Override // com.smartdigimkt.k5.b
    public com.smartdigimkt.k5.a c() {
        AdEvents adEvents;
        if (this.b == null || (adEvents = this.c) == null) {
            return null;
        }
        return new a(adEvents);
    }

    @Override // com.smartdigimkt.k5.b
    public void start() {
        AdSession adSession = this.b;
        if (adSession != null) {
            adSession.start();
        }
    }

    public b(AdSession adSession, boolean z) {
        this.b = adSession;
        this.c = AdEvents.createAdEvents(adSession);
        if (z) {
            this.d = MediaEvents.createMediaEvents(this.b);
        }
    }

    @Override // com.smartdigimkt.k5.b
    public void a(View view) {
        AdSession adSession = this.b;
        if (adSession == null || view == null) {
            return;
        }
        adSession.addFriendlyObstruction(view, FriendlyObstructionPurpose.CLOSE_AD, null);
    }

    @Override // com.smartdigimkt.k5.b
    public com.smartdigimkt.k5.c b() {
        MediaEvents mediaEvents;
        if (this.b == null || (mediaEvents = this.d) == null) {
            return null;
        }
        return new c(mediaEvents);
    }

    @Override // com.smartdigimkt.k5.b
    public void a(List<View> list) {
        if (list != null) {
            list.size();
        }
        if (this.b == null || list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            this.b.addFriendlyObstruction(list.get(i), FriendlyObstructionPurpose.OTHER, null);
        }
    }
}
