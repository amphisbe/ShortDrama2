package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class MW {
    public static com.bytedance.adsdk.pFY.ax.pFY.Db gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "r":
                    pfyGb = gq.gb(jsonReader, czi, true);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (zNextBoolean) {
            return null;
        }
        return new com.bytedance.adsdk.pFY.ax.pFY.Db(strNextString, pfyGb);
    }
}
