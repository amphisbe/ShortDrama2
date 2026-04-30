package com.smartdigimkt.a4;

import android.media.MediaCrypto;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class k implements i {
    private final MediaCrypto a;
    private final boolean b;

    public k(MediaCrypto mediaCrypto) {
        this(mediaCrypto, false);
    }

    public MediaCrypto a() {
        return this.a;
    }

    public k(MediaCrypto mediaCrypto, boolean z) {
        this.a = (MediaCrypto) com.smartdigimkt.p4.a.a(mediaCrypto);
        this.b = z;
    }

    @Override // com.smartdigimkt.a4.i
    public boolean a(String str) {
        return !this.b && this.a.requiresSecureDecoderComponent(str);
    }
}
