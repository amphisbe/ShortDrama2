package com.thinkup.core.common.no.o;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class mm<K, V> extends LinkedHashMap<K, V> {
    private int o;

    public mm() {
        this((byte) 0);
    }

    private mm(byte b) {
        super(256, 1.0f, true);
        this.o = 256;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry<K, V> entry) {
        if (size() > this.o) {
            return true;
        }
        return false;
    }
}
