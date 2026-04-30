package com.bytedance.sdk.component.pFY.gb;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class id {
    private String gb;
    private String pFY;

    public static id gb(String str) {
        return new id(str);
    }

    public String gb() {
        return this.gb;
    }

    private id(String str) {
        this.gb = str;
    }

    public Charset gb(Charset charset) {
        try {
            String str = this.pFY;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
