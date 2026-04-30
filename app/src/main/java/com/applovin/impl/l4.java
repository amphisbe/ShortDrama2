package com.applovin.impl;

import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class l4 {
    private final String a;
    private Map b;

    public static l4 a(String str) {
        return a(str, null);
    }

    public static l4 a(String str, Map map) {
        return new l4(str, map);
    }

    public String b() {
        return this.a;
    }

    public String toString() {
        return "PendingReward{result='" + this.a + "'params='" + this.b + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    private l4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public Map a() {
        return this.b;
    }
}
