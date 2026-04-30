package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
class lK {
    public static com.bytedance.adsdk.pFY.gb.pFY.id gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        boolean z;
        if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
            z = true;
        } else {
            z = false;
        }
        return new com.bytedance.adsdk.pFY.gb.pFY.id(czi, CJb.gb(jsonReader, czi, com.bytedance.adsdk.pFY.cHk.cHk.gb(), rpe.gb, z, false));
    }
}
