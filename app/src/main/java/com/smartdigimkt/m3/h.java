package com.smartdigimkt.m3;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class h {
    public static final String b = "h";
    private static volatile h c;
    ConcurrentHashMap<String, com.smartdigimkt.v3.g> a = new ConcurrentHashMap<>();

    public static h a() {
        if (c == null) {
            synchronized (h.class) {
                try {
                    if (c == null) {
                        c = new h();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    private h() {
    }

    public void a(int i, String str, com.smartdigimkt.v3.g gVar) {
        this.a.put(i + str, gVar);
    }

    public com.smartdigimkt.v3.g a(int i, String str) {
        return this.a.get(i + str);
    }
}
