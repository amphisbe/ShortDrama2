package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class nU implements HzY<com.bytedance.adsdk.pFY.Czi.ax> {
    public static final nU gb = new nU();

    private nU() {
    }

    @Override // com.bytedance.adsdk.pFY.jK.HzY
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.pFY.Czi.ax pFY(JsonReader jsonReader, float f) throws IOException {
        boolean z;
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jsonReader.beginArray();
        }
        float fNextDouble = (float) jsonReader.nextDouble();
        float fNextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        if (z) {
            jsonReader.endArray();
        }
        return new com.bytedance.adsdk.pFY.Czi.ax((fNextDouble / 100.0f) * f, (fNextDouble2 / 100.0f) * f);
    }
}
