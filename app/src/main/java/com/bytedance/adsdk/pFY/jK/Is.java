package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Is {
    private com.bytedance.adsdk.pFY.ax.gb.pFY ax;
    private com.bytedance.adsdk.pFY.ax.gb.gb gb;
    private com.bytedance.adsdk.pFY.ax.gb.pFY gq;
    private com.bytedance.adsdk.pFY.ax.gb.pFY jK;
    private com.bytedance.adsdk.pFY.ax.gb.pFY pFY;

    private void pFY(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("v")) {
                strNextString.getClass();
                switch (strNextString) {
                    case "Distance":
                        this.gq = gq.gb(jsonReader, czi);
                        break;
                    case "Opacity":
                        this.pFY = gq.gb(jsonReader, czi, false);
                        break;
                    case "Direction":
                        this.ax = gq.gb(jsonReader, czi, false);
                        break;
                    case "Shadow Color":
                        this.gb = gq.Czi(jsonReader, czi);
                        break;
                    case "Softness":
                        this.jK = gq.gb(jsonReader, czi);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else if (strNextName.equals("nm")) {
                strNextString = jsonReader.nextString();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    public LQ gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        com.bytedance.adsdk.pFY.ax.gb.pFY pfy;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfy2;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfy3;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfy4;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals("ef")) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    pFY(jsonReader, czi);
                }
                jsonReader.endArray();
            }
        }
        com.bytedance.adsdk.pFY.ax.gb.gb gbVar = this.gb;
        if (gbVar != null && (pfy = this.pFY) != null && (pfy2 = this.ax) != null && (pfy3 = this.gq) != null && (pfy4 = this.jK) != null) {
            return new LQ(gbVar, pfy, pfy2, pfy3, pfy4);
        }
        return null;
    }
}
