package com.bytedance.adsdk.gb.pFY.gb;

import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb {
    private String gb;
    private Object[] pFY;

    public String gb() {
        return this.gb;
    }

    public void gb(String str) {
        this.gb = str;
    }

    public Object[] pFY() {
        return this.pFY;
    }

    public String toString() {
        return "MethodResult{methodName='" + this.gb + "', args=" + Arrays.toString(this.pFY) + AbstractJsonLexerKt.END_OBJ;
    }

    public void gb(Object[] objArr) {
        this.pFY = objArr;
    }
}
