package com.bytedance.sdk.openadsdk.core.Is.pFY;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class pFY extends com.bytedance.adsdk.ugeno.id.cHk.pFY {
    private String eE;
    private String xw;

    public pFY(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.id.cHk.pFY
    public void Is(String str) {
        float f;
        float f2;
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, AbstractJsonLexerKt.NULL)) {
            str = "";
        }
        if (TextUtils.isEmpty(this.eE) || TextUtils.equals(this.eE, AbstractJsonLexerKt.NULL)) {
            this.eE = "";
        }
        if (TextUtils.isEmpty(this.xw) || TextUtils.equals(this.xw, AbstractJsonLexerKt.NULL)) {
            this.xw = "";
        }
        String str2 = this.xw + str + this.eE;
        ((com.bytedance.adsdk.ugeno.id.cHk.pFY) this).gb = str2;
        ((com.bytedance.adsdk.ugeno.id.cHk.gb) this.jK).setText(str2);
        try {
            if (this.MW) {
                f = this.rpe;
            } else {
                f = this.lK;
            }
            if (this.nU) {
                f2 = this.ixo;
            } else {
                f2 = this.lK;
            }
            float fMeasureText = ((com.bytedance.adsdk.ugeno.id.cHk.gb) this.jK).getPaint().measureText(((com.bytedance.adsdk.ugeno.id.cHk.pFY) this).gb);
            if (fMeasureText >= 0.0f) {
                jK((int) (f + fMeasureText + f2));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.id.cHk.pFY, com.bytedance.adsdk.ugeno.pFY.ax
    public void gb(String str, String str2) {
        super.gb(str, str2);
        str.getClass();
        if (!str.equals(TtmlNode.ANNOTATION_POSITION_BEFORE)) {
            if (!str.equals(TtmlNode.ANNOTATION_POSITION_AFTER)) {
                return;
            }
            this.eE = str2;
            return;
        }
        this.xw = str2;
    }

    @Override // com.bytedance.adsdk.ugeno.id.cHk.pFY, com.bytedance.adsdk.ugeno.pFY.ax
    public void pFY() {
        super.pFY();
        if (TextUtils.isEmpty(this.eE) || TextUtils.equals(this.eE, AbstractJsonLexerKt.NULL)) {
            this.eE = "";
        }
        if (TextUtils.isEmpty(this.xw) || TextUtils.equals(this.xw, AbstractJsonLexerKt.NULL)) {
            this.xw = "";
        }
        String str = this.xw + this.eE;
        ((com.bytedance.adsdk.ugeno.id.cHk.pFY) this).gb = str;
        ((com.bytedance.adsdk.ugeno.id.cHk.gb) this.jK).setText(str);
        ((com.bytedance.adsdk.ugeno.id.cHk.gb) this.jK).setGravity(17);
    }
}
