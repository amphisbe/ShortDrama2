package com.smartdigimkt.b4;

import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class c implements h {
    private static final Constructor<? extends e> c;
    private int a;
    private int b;

    static {
        Constructor<? extends e> constructor = null;
        try {
            constructor = Class.forName("com.smartdigimkt.sdk.basead.exoplayer.ext.flac.FlacExtractor").asSubclass(e.class).getConstructor(null);
        } catch (ClassNotFoundException unused) {
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        c = constructor;
    }

    public synchronized c a(int i) {
        this.b = i;
        return this;
    }

    public synchronized c b(int i) {
        this.a = i;
        return this;
    }

    @Override // com.smartdigimkt.b4.h
    public synchronized e[] a() {
        e[] eVarArr;
        Constructor<? extends e> constructor = c;
        eVarArr = new e[constructor == null ? 2 : 3];
        eVarArr[0] = new com.smartdigimkt.c4.e(this.b);
        eVarArr[1] = new com.smartdigimkt.c4.g(this.a);
        if (constructor != null) {
            try {
                eVarArr[2] = constructor.newInstance(null);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
            }
        }
        return eVarArr;
    }
}
