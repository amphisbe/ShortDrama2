package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IntegrityTokenResponse {
    @Deprecated
    public abstract Task<Integer> showDialog(Activity activity, int i);

    public abstract String token();
}
