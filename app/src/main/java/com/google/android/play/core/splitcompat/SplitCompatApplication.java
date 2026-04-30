package com.google.android.play.core.splitcompat;

import android.app.Application;
import android.content.Context;
import p092iIL.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class SplitCompatApplication extends Application {
    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        IL1Iii.IL1Iii(this);
    }
}
