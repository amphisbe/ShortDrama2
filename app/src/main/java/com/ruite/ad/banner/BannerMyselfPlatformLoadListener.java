package com.ruite.ad.banner;

import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public interface BannerMyselfPlatformLoadListener {
    void click(View.OnClickListener onClickListener);

    void loadADFail();

    void loadADSuccess(String str);
}
