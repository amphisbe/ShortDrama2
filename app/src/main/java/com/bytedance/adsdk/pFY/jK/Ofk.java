package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
class Ofk {
    public static com.bytedance.adsdk.pFY.ax.pFY.ax gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        com.bytedance.adsdk.pFY.ax.pFY.ax axVarGb;
        String strNextString;
        jsonReader.beginObject();
        int iNextInt = 2;
        while (true) {
            axVarGb = null;
            if (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.getClass();
                if (!strNextName.equals("d")) {
                    if (!strNextName.equals("ty")) {
                        jsonReader.skipValue();
                    } else {
                        strNextString = jsonReader.nextString();
                        break;
                    }
                } else {
                    iNextInt = jsonReader.nextInt();
                }
            } else {
                strNextString = null;
                break;
            }
        }
        if (strNextString == null) {
            return null;
        }
        switch (strNextString) {
            case "el":
                axVarGb = cHk.gb(jsonReader, czi, iNextInt);
                break;
            case "fl":
                axVarGb = UF.gb(jsonReader, czi);
                break;
            case "gf":
                axVarGb = YM.gb(jsonReader, czi);
                break;
            case "gr":
                axVarGb = Xia.gb(jsonReader, czi);
                break;
            case "gs":
                axVarGb = ZMn.gb(jsonReader, czi);
                break;
            case "mm":
                axVarGb = lw.gb(jsonReader);
                czi.gb("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case "rc":
                axVarGb = pst.gb(jsonReader, czi);
                break;
            case "rd":
                axVarGb = MW.gb(jsonReader, czi);
                break;
            case "rp":
                axVarGb = oD.gb(jsonReader, czi);
                break;
            case "sh":
                axVarGb = iwK.gb(jsonReader, czi);
                break;
            case "sr":
                axVarGb = OR.gb(jsonReader, czi, iNextInt);
                break;
            case "st":
                axVarGb = Lb.gb(jsonReader, czi);
                break;
            case "tm":
                axVarGb = Dy.gb(jsonReader, czi);
                break;
            case "tr":
                axVarGb = ax.gb(jsonReader, czi);
                break;
        }
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return axVarGb;
    }
}
