package com.ruite.ad;

import com.ruite.ad.GetAdResourceResponse;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public interface NativeAdsLoadListener {
    void loadADFail();

    void loadADSuccess(List<GetAdResourceResponse.AdResource> list);
}
