package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
class Xia {
    public static com.bytedance.adsdk.pFY.ax.pFY.YM gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strNextString = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "it":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.bytedance.adsdk.pFY.ax.pFY.ax axVarGb = Ofk.gb(jsonReader, czi);
                        if (axVarGb != null) {
                            arrayList.add(axVarGb);
                        }
                    }
                    jsonReader.endArray();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.pFY.ax.pFY.YM(strNextString, arrayList, zNextBoolean);
    }
}
