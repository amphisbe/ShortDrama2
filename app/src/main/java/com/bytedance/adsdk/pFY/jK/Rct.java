package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Rct implements HzY<Float> {
    public static final Rct gb = new Rct();

    private Rct() {
    }

    @Override // com.bytedance.adsdk.pFY.jK.HzY
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public Float pFY(JsonReader jsonReader, float f) throws IOException {
        return Float.valueOf(BPf.pFY(jsonReader) * f);
    }
}
