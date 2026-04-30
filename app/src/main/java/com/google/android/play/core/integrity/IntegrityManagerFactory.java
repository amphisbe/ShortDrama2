package com.google.android.play.core.integrity;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IntegrityManagerFactory {
    private IntegrityManagerFactory() {
    }

    @NonNull
    public static StandardIntegrityManager createStandard(Context context) {
        return (StandardIntegrityManager) bb.a(context, false).f.a();
    }

    @NonNull
    public static IntegrityManager create(Context context) {
        return (IntegrityManager) ah.a(context).e.a();
    }
}
