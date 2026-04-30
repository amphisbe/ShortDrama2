package com.smartdigimkt.a;

import com.iab.omid.library.toponad.adsession.media.InteractionType;
import com.iab.omid.library.toponad.adsession.media.MediaEvents;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class c implements com.smartdigimkt.k5.c {
    MediaEvents a;
    private a b = a.UNKNOWN;

    public enum a {
        UNKNOWN,
        START,
        FIRST,
        SECOND,
        THIRD
    }

    @Override // com.smartdigimkt.k5.c
    public void a(float f, float f2) {
        a aVar;
        if (this.a == null || (aVar = a.START) == this.b || aVar.ordinal() <= this.b.ordinal()) {
            return;
        }
        this.a.start(f, f2);
        this.b = aVar;
    }

    @Override // com.smartdigimkt.k5.c
    public void b() {
        MediaEvents mediaEvents = this.a;
        if (mediaEvents != null) {
            mediaEvents.bufferStart();
        }
    }

    @Override // com.smartdigimkt.k5.c
    public void c() {
        a aVar;
        if (this.a == null || (aVar = a.FIRST) == this.b || aVar.ordinal() <= this.b.ordinal()) {
            return;
        }
        this.a.firstQuartile();
        this.b = aVar;
    }

    @Override // com.smartdigimkt.k5.c
    public void d() {
        MediaEvents mediaEvents = this.a;
        if (mediaEvents != null) {
            mediaEvents.complete();
        }
    }

    @Override // com.smartdigimkt.k5.c
    public void e() {
        a aVar;
        if (this.a == null || (aVar = a.SECOND) == this.b || aVar.ordinal() <= this.b.ordinal()) {
            return;
        }
        this.a.midpoint();
        this.b = aVar;
    }

    @Override // com.smartdigimkt.k5.c
    public void f() {
        a aVar;
        if (this.a == null || (aVar = a.THIRD) == this.b || aVar.ordinal() <= this.b.ordinal()) {
            return;
        }
        this.a.thirdQuartile();
        this.b = aVar;
    }

    @Override // com.smartdigimkt.k5.c
    public void g() {
        MediaEvents mediaEvents = this.a;
        if (mediaEvents != null) {
            mediaEvents.bufferFinish();
        }
    }

    @Override // com.smartdigimkt.k5.c
    public void h() {
        MediaEvents mediaEvents = this.a;
        if (mediaEvents != null) {
            mediaEvents.adUserInteraction(InteractionType.CLICK);
        }
    }

    @Override // com.smartdigimkt.k5.c
    public void pause() {
        MediaEvents mediaEvents = this.a;
        if (mediaEvents != null) {
            mediaEvents.pause();
        }
    }

    @Override // com.smartdigimkt.k5.c
    public void resume() {
        MediaEvents mediaEvents = this.a;
        if (mediaEvents != null) {
            mediaEvents.resume();
        }
    }

    public c(MediaEvents mediaEvents) {
        this.a = mediaEvents;
    }

    @Override // com.smartdigimkt.k5.c
    public void a() {
        MediaEvents mediaEvents = this.a;
        if (mediaEvents != null) {
            mediaEvents.skipped();
        }
    }

    @Override // com.smartdigimkt.k5.c
    public void a(float f) {
        MediaEvents mediaEvents = this.a;
        if (mediaEvents != null) {
            mediaEvents.volumeChange(f);
        }
    }
}
