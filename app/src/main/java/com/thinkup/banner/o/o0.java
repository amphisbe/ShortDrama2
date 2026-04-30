package com.thinkup.banner.o;

import android.content.Context;
import com.thinkup.banner.unitgroup.api.CustomBannerAdapter;
import com.thinkup.core.api.TUNetworkConfirmInfo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public interface o0 {
    void onBannerClicked(CustomBannerAdapter customBannerAdapter);

    void onBannerClose(CustomBannerAdapter customBannerAdapter);

    void onBannerShow(CustomBannerAdapter customBannerAdapter, boolean z);

    void onDeeplinkCallback(CustomBannerAdapter customBannerAdapter, boolean z);

    void onDownloadConfirm(Context context, CustomBannerAdapter customBannerAdapter, TUNetworkConfirmInfo tUNetworkConfirmInfo);
}
