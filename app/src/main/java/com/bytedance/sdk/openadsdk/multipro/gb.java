package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public interface gb {
    int gb(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr);

    int gb(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr);

    Cursor gb(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2);

    Uri gb(@NonNull Uri uri, @Nullable ContentValues contentValues);

    @NonNull
    String gb();

    String gb(@NonNull Uri uri);
}
