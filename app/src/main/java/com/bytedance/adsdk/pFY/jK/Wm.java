package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import com.bytedance.adsdk.pFY.ax.pFY.Ofk;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
class Wm {
    public static com.bytedance.adsdk.pFY.ax.pFY.Ofk gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        jsonReader.beginObject();
        Ofk.gb gbVar = null;
        com.bytedance.adsdk.pFY.ax.gb.Ofk ofkJK = null;
        com.bytedance.adsdk.pFY.ax.gb.gq gqVarPFY = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "o":
                    gqVarPFY = gq.pFY(jsonReader, czi);
                    break;
                case "pt":
                    ofkJK = gq.jK(jsonReader, czi);
                    break;
                case "inv":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "mode":
                    String strNextString = jsonReader.nextString();
                    strNextString.getClass();
                    switch (strNextString) {
                        case "a":
                            gbVar = Ofk.gb.MASK_MODE_ADD;
                            break;
                        case "i":
                            czi.gb("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            gbVar = Ofk.gb.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            gbVar = Ofk.gb.MASK_MODE_NONE;
                            break;
                        case "s":
                            gbVar = Ofk.gb.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            gbVar = Ofk.gb.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.pFY.ax.pFY.Ofk(gbVar, ofkJK, gqVarPFY, zNextBoolean);
    }
}
