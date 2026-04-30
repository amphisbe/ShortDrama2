package com.bytedance.adsdk.pFY.jK;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gb {
    public static com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> pFY(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.pFY.ax.gb.jK jKVarGb = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb2 = null;
        boolean z = false;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "k":
                    jKVarGb = gb(jsonReader, czi);
                    break;
                case "x":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        pfyGb = gq.gb(jsonReader, czi);
                        break;
                    } else {
                        z = true;
                        jsonReader.skipValue();
                        break;
                    }
                    break;
                case "y":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        pfyGb2 = gq.gb(jsonReader, czi);
                        break;
                    } else {
                        z = true;
                        jsonReader.skipValue();
                        break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            czi.gb("Lottie doesn't support expressions.");
        }
        return jKVarGb != null ? jKVarGb : new com.bytedance.adsdk.pFY.ax.gb.id(pfyGb, pfyGb2);
    }

    public static com.bytedance.adsdk.pFY.ax.gb.jK gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(lK.gb(jsonReader, czi));
            }
            jsonReader.endArray();
            eo.gb(arrayList);
        } else {
            arrayList.add(new com.bytedance.adsdk.pFY.Czi.gb(BPf.pFY(jsonReader, com.bytedance.adsdk.pFY.cHk.cHk.gb())));
        }
        return new com.bytedance.adsdk.pFY.ax.gb.jK(arrayList);
    }
}
