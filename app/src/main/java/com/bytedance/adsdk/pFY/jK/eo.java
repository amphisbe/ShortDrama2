package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
class eo {
    public static <T> List<com.bytedance.adsdk.pFY.Czi.gb<T>> gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi, float f, HzY<T> hzY, boolean z) throws IOException {
        JsonReader jsonReader2;
        com.bytedance.adsdk.pFY.Czi czi2;
        float f2;
        HzY<T> hzY2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            czi.gb("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals("k")) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    JsonReader jsonReader3 = jsonReader;
                    com.bytedance.adsdk.pFY.Czi czi3 = czi;
                    float f3 = f;
                    HzY<T> hzY3 = hzY;
                    boolean z3 = z;
                    com.bytedance.adsdk.pFY.Czi.gb gbVarGb = CJb.gb(jsonReader3, czi3, f3, hzY3, false, z3);
                    jsonReader2 = jsonReader3;
                    czi2 = czi3;
                    f2 = f3;
                    hzY2 = hzY3;
                    z2 = z3;
                    arrayList.add(gbVarGb);
                } else {
                    jsonReader2 = jsonReader;
                    czi2 = czi;
                    f2 = f;
                    hzY2 = hzY;
                    z2 = z;
                    while (jsonReader2.hasNext()) {
                        arrayList.add(CJb.gb(jsonReader2, czi2, f2, hzY2, true, z2));
                    }
                }
                jsonReader2.endArray();
                jsonReader = jsonReader2;
                czi = czi2;
                f = f2;
                hzY = hzY2;
                z = z2;
            } else {
                JsonReader jsonReader4 = jsonReader;
                arrayList.add(CJb.gb(jsonReader4, czi, f, hzY, false, z));
                jsonReader = jsonReader4;
            }
        }
        jsonReader.endObject();
        gb(arrayList);
        return arrayList;
    }

    public static <T> void gb(List<? extends com.bytedance.adsdk.pFY.Czi.gb<T>> list) {
        int i;
        T t;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            com.bytedance.adsdk.pFY.Czi.gb<T> gbVar = list.get(i2);
            i2++;
            com.bytedance.adsdk.pFY.Czi.gb<T> gbVar2 = list.get(i2);
            gbVar.Czi = Float.valueOf(gbVar2.cHk);
            if (gbVar.pFY == null && (t = gbVar2.gb) != null) {
                gbVar.pFY = t;
                if (gbVar instanceof com.bytedance.adsdk.pFY.gb.pFY.id) {
                    ((com.bytedance.adsdk.pFY.gb.pFY.id) gbVar).gb();
                }
            }
        }
        com.bytedance.adsdk.pFY.Czi.gb<T> gbVar3 = list.get(i);
        if ((gbVar3.gb == null || gbVar3.pFY == null) && list.size() > 1) {
            list.remove(gbVar3);
        }
    }
}
