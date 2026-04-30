package com.bytedance.adsdk.gb.pFY.pFY.gb;

import com.tapjoy.TJAdUnitConstants;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Czi implements com.bytedance.adsdk.gb.pFY.pFY.gb {
    private final Object gb;

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public Object gb(Map<String, JSONObject> map) {
        return this.gb;
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public com.bytedance.adsdk.gb.pFY.gq.jK gb() {
        return com.bytedance.adsdk.gb.pFY.gq.cHk.CONSTANT;
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public String pFY() {
        Object obj = this.gb;
        return obj != null ? obj.toString() : "NULL";
    }

    public String toString() {
        return "KeywordNode [keywordValue=" + this.gb + "]";
    }

    public Czi(String str) {
        if (str.equalsIgnoreCase("true")) {
            this.gb = Boolean.TRUE;
        } else if (str.equalsIgnoreCase(TJAdUnitConstants.String.FALSE)) {
            this.gb = Boolean.FALSE;
        } else {
            if (str.equalsIgnoreCase(AbstractJsonLexerKt.NULL)) {
                this.gb = null;
                return;
            }
            throw new IllegalArgumentException();
        }
    }
}
