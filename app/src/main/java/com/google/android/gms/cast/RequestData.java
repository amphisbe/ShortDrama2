package com.google.android.gms.cast;

import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public interface RequestData {
    @Nullable
    JSONObject getCustomData();

    @KeepForSdk
    long getRequestId();
}
