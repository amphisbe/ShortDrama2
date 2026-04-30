package com.smartdigimkt.a;

import com.iab.omid.library.toponad.adsession.AdEvents;
import com.iab.omid.library.toponad.adsession.media.Position;
import com.iab.omid.library.toponad.adsession.media.VastProperties;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class a implements com.smartdigimkt.k5.a {
    private final String a = a.class.getSimpleName();
    private AdEvents b;

    @Override // com.smartdigimkt.k5.a
    public void a() {
        AdEvents adEvents = this.b;
        if (adEvents != null) {
            adEvents.impressionOccurred();
        }
    }

    public a(AdEvents adEvents) {
        this.b = adEvents;
    }

    @Override // com.smartdigimkt.k5.a
    public void a(boolean z) {
        AdEvents adEvents = this.b;
        if (adEvents != null) {
            if (z) {
                this.b.loaded(VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE));
            } else {
                adEvents.loaded();
            }
        }
    }
}
