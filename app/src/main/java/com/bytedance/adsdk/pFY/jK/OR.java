package com.bytedance.adsdk.pFY.jK;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bytedance.adsdk.pFY.ax.pFY.LQ;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
class OR {
    public static com.bytedance.adsdk.pFY.ax.pFY.LQ gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi, int i) throws IOException {
        boolean zNextBoolean = false;
        boolean z = i == 3;
        String strNextString = null;
        LQ.gb gbVarGb = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb = null;
        com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> dbPFY = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb2 = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb3 = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb4 = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb5 = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb6 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "d":
                    if (jsonReader.nextInt() != 3) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                    break;
                case "p":
                    dbPFY = gb.pFY(jsonReader, czi);
                    break;
                case "r":
                    pfyGb2 = gq.gb(jsonReader, czi, false);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ir":
                    pfyGb3 = gq.gb(jsonReader, czi);
                    break;
                case "is":
                    pfyGb5 = gq.gb(jsonReader, czi, false);
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "or":
                    pfyGb4 = gq.gb(jsonReader, czi);
                    break;
                case "os":
                    pfyGb6 = gq.gb(jsonReader, czi, false);
                    break;
                case "pt":
                    pfyGb = gq.gb(jsonReader, czi, false);
                    break;
                case "sy":
                    gbVarGb = LQ.gb.gb(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.pFY.ax.pFY.LQ(strNextString, gbVarGb, pfyGb, dbPFY, pfyGb2, pfyGb3, pfyGb4, pfyGb5, pfyGb6, zNextBoolean, z);
    }
}
