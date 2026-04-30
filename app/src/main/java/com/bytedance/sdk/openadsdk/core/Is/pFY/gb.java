package com.bytedance.sdk.openadsdk.core.Is.pFY;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.bwT;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb extends com.bytedance.adsdk.ugeno.id.cHk.pFY {
    public gb(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.id.cHk.pFY
    public void Is(String str) {
        super.Is(str);
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(AbstractJsonLexerKt.NULL, str)) {
            try {
                String str2 = String.format(bwT.gb(this.pFY, "tt_comment_num"), Integer.valueOf(Integer.parseInt(str)));
                ((com.bytedance.adsdk.ugeno.id.cHk.gb) this.jK).setText("(" + str2 + ")");
            } catch (Exception unused) {
            }
        }
    }
}
