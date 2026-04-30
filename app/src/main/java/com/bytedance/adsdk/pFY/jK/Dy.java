package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import com.bytedance.adsdk.pFY.ax.pFY.BPf;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
class Dy {
    public static com.bytedance.adsdk.pFY.ax.pFY.BPf gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        String strNextString = null;
        BPf.gb gbVarGb = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb2 = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb3 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "e":
                    pfyGb2 = gq.gb(jsonReader, czi, false);
                    break;
                case "m":
                    gbVarGb = BPf.gb.gb(jsonReader.nextInt());
                    break;
                case "o":
                    pfyGb3 = gq.gb(jsonReader, czi, false);
                    break;
                case "s":
                    pfyGb = gq.gb(jsonReader, czi, false);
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
        return new com.bytedance.adsdk.pFY.ax.pFY.BPf(strNextString, gbVarGb, pfyGb, pfyGb2, pfyGb3, zNextBoolean);
    }
}
