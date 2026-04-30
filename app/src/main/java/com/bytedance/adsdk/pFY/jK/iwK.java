package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
class iwK {
    public static com.bytedance.adsdk.pFY.ax.pFY.ZMn gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.pFY.ax.gb.Ofk ofkJK = null;
        int iNextInt = 0;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ks":
                    ofkJK = gq.jK(jsonReader, czi);
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "ind":
                    iNextInt = jsonReader.nextInt();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.pFY.ax.pFY.ZMn(strNextString, iNextInt, ofkJK, zNextBoolean);
    }
}
