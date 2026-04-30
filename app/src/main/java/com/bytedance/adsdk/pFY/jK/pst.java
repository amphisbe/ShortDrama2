package com.bytedance.adsdk.pFY.jK;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
class pst {
    public static com.bytedance.adsdk.pFY.ax.pFY.Is gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> dbPFY = null;
        com.bytedance.adsdk.pFY.ax.gb.cHk chkAx = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "p":
                    dbPFY = gb.pFY(jsonReader, czi);
                    break;
                case "r":
                    pfyGb = gq.gb(jsonReader, czi);
                    break;
                case "s":
                    chkAx = gq.ax(jsonReader, czi);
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
        return new com.bytedance.adsdk.pFY.ax.pFY.Is(strNextString, dbPFY, chkAx, pfyGb, zNextBoolean);
    }
}
