package com.bytedance.adsdk.pFY.jK;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class vA implements HzY<com.bytedance.adsdk.pFY.ax.pFY.pn> {
    public static final vA gb = new vA();

    @Override // com.bytedance.adsdk.pFY.jK.HzY
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.pFY.ax.pFY.pn pFY(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> listGb = null;
        boolean zNextBoolean = false;
        List<PointF> listGb2 = null;
        List<PointF> listGb3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "c":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "i":
                    listGb2 = BPf.gb(jsonReader, f);
                    break;
                case "o":
                    listGb3 = BPf.gb(jsonReader, f);
                    break;
                case "v":
                    listGb = BPf.gb(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (jsonReader.peek() == JsonToken.END_ARRAY) {
            jsonReader.endArray();
        }
        if (listGb == null || listGb2 == null || listGb3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listGb.isEmpty()) {
            return new com.bytedance.adsdk.pFY.ax.pFY.pn(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listGb.size();
        PointF pointF = listGb.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = listGb.get(i);
            int i2 = i - 1;
            arrayList.add(new com.bytedance.adsdk.pFY.ax.gb(com.bytedance.adsdk.pFY.cHk.jK.gb(listGb.get(i2), listGb3.get(i2)), com.bytedance.adsdk.pFY.cHk.jK.gb(pointF2, listGb2.get(i)), pointF2));
        }
        if (zNextBoolean) {
            PointF pointF3 = listGb.get(0);
            int i3 = size - 1;
            arrayList.add(new com.bytedance.adsdk.pFY.ax.gb(com.bytedance.adsdk.pFY.cHk.jK.gb(listGb.get(i3), listGb3.get(i3)), com.bytedance.adsdk.pFY.cHk.jK.gb(pointF3, listGb2.get(0)), pointF3));
        }
        return new com.bytedance.adsdk.pFY.ax.pFY.pn(pointF, zNextBoolean, arrayList);
    }

    private vA() {
    }
}
