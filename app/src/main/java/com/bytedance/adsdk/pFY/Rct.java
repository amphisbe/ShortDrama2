package com.bytedance.adsdk.pFY;

import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class Rct<V> {
    private final V gb;
    private final Throwable pFY;

    public Rct(V v) {
        this.gb = v;
        this.pFY = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rct)) {
            return false;
        }
        Rct rct = (Rct) obj;
        if (gb() != null && gb().equals(rct.gb())) {
            return true;
        }
        if (pFY() == null || rct.pFY() == null) {
            return false;
        }
        return pFY().toString().equals(pFY().toString());
    }

    public V gb() {
        return this.gb;
    }

    public Throwable pFY() {
        return this.pFY;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{gb(), pFY()});
    }

    public Rct(Throwable th) {
        this.pFY = th;
        this.gb = null;
    }
}
