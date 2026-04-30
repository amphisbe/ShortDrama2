package com.bytedance.adsdk.pFY.jK;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
class cHk {
    public static com.bytedance.adsdk.pFY.ax.pFY.pFY gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi, int i) throws IOException {
        boolean z = i == 3;
        boolean zNextBoolean = false;
        String strNextString = null;
        com.bytedance.adsdk.pFY.ax.gb.Db<PointF, PointF> dbPFY = null;
        com.bytedance.adsdk.pFY.ax.gb.cHk chkAx = null;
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
        return new com.bytedance.adsdk.pFY.ax.pFY.pFY(strNextString, dbPFY, chkAx, z, zNextBoolean);
    }
}
