package com.bytedance.adsdk.pFY.jK;

import android.graphics.Path;
import android.util.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
class YM {
    public static com.bytedance.adsdk.pFY.ax.pFY.jK gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        com.bytedance.adsdk.pFY.ax.gb.gq gqVar = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strNextString = null;
        com.bytedance.adsdk.pFY.ax.pFY.Czi czi2 = null;
        com.bytedance.adsdk.pFY.ax.gb.ax axVarGb = null;
        com.bytedance.adsdk.pFY.ax.gb.cHk chkAx = null;
        com.bytedance.adsdk.pFY.ax.gb.cHk chkAx2 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "e":
                    chkAx2 = gq.ax(jsonReader, czi);
                    break;
                case "g":
                    jsonReader.beginObject();
                    int iNextInt = -1;
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("k")) {
                            axVarGb = gq.gb(jsonReader, czi, iNextInt);
                        } else if (strNextName2.equals("p")) {
                            iNextInt = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                case "o":
                    gqVar = gq.pFY(jsonReader, czi);
                    break;
                case "r":
                    fillType = jsonReader.nextInt() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case "s":
                    chkAx = gq.ax(jsonReader, czi);
                    break;
                case "t":
                    czi2 = jsonReader.nextInt() == 1 ? com.bytedance.adsdk.pFY.ax.pFY.Czi.LINEAR : com.bytedance.adsdk.pFY.ax.pFY.Czi.RADIAL;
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
        if (gqVar == null) {
            gqVar = new com.bytedance.adsdk.pFY.ax.gb.gq(Collections.singletonList(new com.bytedance.adsdk.pFY.Czi.gb(100)));
        }
        return new com.bytedance.adsdk.pFY.ax.pFY.jK(strNextString, czi2, fillType, axVarGb, gqVar, chkAx, chkAx2, null, null, zNextBoolean);
    }
}
