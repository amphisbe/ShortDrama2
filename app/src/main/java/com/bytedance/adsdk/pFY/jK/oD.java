package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
class oD {
    public static com.bytedance.adsdk.pFY.ax.pFY.Rct gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb2 = null;
        com.bytedance.adsdk.pFY.ax.gb.Rct rctGb = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "c":
                    pfyGb = gq.gb(jsonReader, czi, false);
                    break;
                case "o":
                    pfyGb2 = gq.gb(jsonReader, czi, false);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "tr":
                    rctGb = ax.gb(jsonReader, czi);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.pFY.ax.pFY.Rct(strNextString, pfyGb, pfyGb2, rctGb, zNextBoolean);
    }
}
