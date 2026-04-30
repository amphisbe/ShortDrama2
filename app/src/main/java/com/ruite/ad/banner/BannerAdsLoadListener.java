package com.ruite.ad.banner;

import com.ruite.ad.GetAdResourceResponse;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public interface BannerAdsLoadListener {
    void loadADFail();

    void loadADSuccess(List<GetAdResourceResponse.AdResource> list);
}
