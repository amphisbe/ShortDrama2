package com.bytedance.adsdk.pFY.jK;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class fw implements HzY<Integer> {
    public static final fw gb = new fw();

    private fw() {
    }

    @Override // com.bytedance.adsdk.pFY.jK.HzY
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public Integer pFY(JsonReader jsonReader, float f) throws IOException {
        return Integer.valueOf(Math.round(BPf.pFY(jsonReader) * f));
    }
}
