package com.bytedance.adsdk.pFY.jK;

import android.graphics.Path;
import android.util.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
class UF {
    public static com.bytedance.adsdk.pFY.ax.pFY.kf gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        com.bytedance.adsdk.pFY.ax.gb.gq gqVar = null;
        String strNextString = null;
        com.bytedance.adsdk.pFY.ax.gb.gb gbVarCzi = null;
        boolean zNextBoolean = false;
        boolean zNextBoolean2 = false;
        int iNextInt = 1;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "fillEnabled":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "c":
                    gbVarCzi = gq.Czi(jsonReader, czi);
                    break;
                case "o":
                    gqVar = gq.pFY(jsonReader, czi);
                    break;
                case "r":
                    iNextInt = jsonReader.nextInt();
                    break;
                case "hd":
                    zNextBoolean2 = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (gqVar == null) {
            gqVar = new com.bytedance.adsdk.pFY.ax.gb.gq(Collections.singletonList(new com.bytedance.adsdk.pFY.Czi.gb(100)));
        }
        return new com.bytedance.adsdk.pFY.ax.pFY.kf(strNextString, zNextBoolean, iNextInt == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, gbVarCzi, gqVar, zNextBoolean2);
    }
}
