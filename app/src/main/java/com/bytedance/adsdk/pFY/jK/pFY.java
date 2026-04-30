package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class pFY {
    public static com.bytedance.adsdk.pFY.ax.gb.Is gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.pFY.ax.gb.Is isPFY = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals("a")) {
                jsonReader.skipValue();
            } else {
                isPFY = pFY(jsonReader, czi);
            }
        }
        jsonReader.endObject();
        if (isPFY == null) {
            return new com.bytedance.adsdk.pFY.ax.gb.Is(null, null, null, null);
        }
        return isPFY;
    }

    private static com.bytedance.adsdk.pFY.ax.gb.Is pFY(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.pFY.ax.gb.gb gbVarCzi = null;
        com.bytedance.adsdk.pFY.ax.gb.gb gbVarCzi2 = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "t":
                    pfyGb2 = gq.gb(jsonReader, czi);
                    break;
                case "fc":
                    gbVarCzi = gq.Czi(jsonReader, czi);
                    break;
                case "sc":
                    gbVarCzi2 = gq.Czi(jsonReader, czi);
                    break;
                case "sw":
                    pfyGb = gq.gb(jsonReader, czi);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.pFY.ax.gb.Is(gbVarCzi, gbVarCzi2, pfyGb, pfyGb2);
    }
}
