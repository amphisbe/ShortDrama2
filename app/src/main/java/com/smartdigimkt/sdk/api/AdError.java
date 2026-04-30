package com.smartdigimkt.sdk.api;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class AdError {
    protected String code;
    protected String message;

    public String getCode() {
        return this.code;
    }

    public String getErrorInfo() {
        return "{code='" + this.code + "', message='" + this.message + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public String getMessage() {
        return this.message;
    }

    public String toString() {
        return "AdError{code='" + this.code + "', message='" + this.message + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public AdError(String str, String str2) {
        this.code = str;
        this.message = str2;
    }
}
