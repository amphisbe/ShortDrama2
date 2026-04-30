package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
class jK {
    public static com.bytedance.adsdk.pFY.ax.pFY.gb gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        com.bytedance.adsdk.pFY.ax.pFY.gb gbVar = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.bytedance.adsdk.pFY.ax.pFY.gb gbVarPFY = pFY(jsonReader, czi);
                    if (gbVarPFY != null) {
                        gbVar = gbVarPFY;
                    }
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        return gbVar;
    }

    private static com.bytedance.adsdk.pFY.ax.pFY.gb pFY(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.pFY.ax.pFY.gb gbVar = null;
        while (true) {
            boolean z = false;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.getClass();
                if (!strNextName.equals("v")) {
                    if (!strNextName.equals("ty")) {
                        jsonReader.skipValue();
                    } else if (jsonReader.nextInt() == 0) {
                        z = true;
                    }
                } else if (z) {
                    gbVar = new com.bytedance.adsdk.pFY.ax.pFY.gb(gq.gb(jsonReader, czi));
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            return gbVar;
        }
    }
}
