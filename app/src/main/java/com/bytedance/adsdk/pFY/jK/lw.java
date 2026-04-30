package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import com.bytedance.adsdk.pFY.ax.pFY.id;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
class lw {
    public static com.bytedance.adsdk.pFY.ax.pFY.id gb(JsonReader jsonReader) throws IOException {
        String strNextString = null;
        id.gb gbVarGb = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "mm":
                    gbVarGb = id.gb.gb(jsonReader.nextInt());
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.pFY.ax.pFY.id(strNextString, gbVarGb, zNextBoolean);
    }
}
