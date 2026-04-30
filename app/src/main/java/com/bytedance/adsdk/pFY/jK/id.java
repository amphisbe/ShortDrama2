package com.bytedance.adsdk.pFY.jK;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bytedance.adsdk.pFY.ax.pFY;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class id implements HzY<com.bytedance.adsdk.pFY.ax.pFY> {
    public static final id gb = new id();

    @Override // com.bytedance.adsdk.pFY.jK.HzY
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.pFY.ax.pFY pFY(JsonReader jsonReader, float f) throws IOException {
        pFY.gb gbVar = pFY.gb.CENTER;
        jsonReader.beginObject();
        pFY.gb gbVar2 = gbVar;
        String strNextString = null;
        String strNextString2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        int iNextInt = 0;
        int iGb = 0;
        int iGb2 = 0;
        boolean zNextBoolean = true;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "f":
                    strNextString2 = jsonReader.nextString();
                    break;
                case "j":
                    int iNextInt2 = jsonReader.nextInt();
                    gbVar2 = pFY.gb.CENTER;
                    if (iNextInt2 <= gbVar2.ordinal() && iNextInt2 >= 0) {
                        gbVar2 = pFY.gb.values()[iNextInt2];
                        break;
                    } else {
                        break;
                    }
                    break;
                case "s":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "t":
                    strNextString = jsonReader.nextString();
                    break;
                case "fc":
                    iGb = BPf.gb(jsonReader);
                    break;
                case "lh":
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    break;
                case "ls":
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    break;
                case "of":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ps":
                    jsonReader.beginArray();
                    PointF pointF3 = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
                    jsonReader.endArray();
                    pointF = pointF3;
                    break;
                case "sc":
                    iGb2 = BPf.gb(jsonReader);
                    break;
                case "sw":
                    fNextDouble4 = (float) jsonReader.nextDouble();
                    break;
                case "sz":
                    jsonReader.beginArray();
                    PointF pointF4 = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
                    jsonReader.endArray();
                    pointF2 = pointF4;
                    break;
                case "tr":
                    iNextInt = jsonReader.nextInt();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.pFY.ax.pFY(strNextString, strNextString2, fNextDouble, gbVar2, iNextInt, fNextDouble2, fNextDouble3, iGb, iGb2, fNextDouble4, zNextBoolean, pointF, pointF2);
    }

    private id() {
    }
}
