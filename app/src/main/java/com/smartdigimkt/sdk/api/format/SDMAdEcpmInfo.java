package com.smartdigimkt.sdk.api.format;

import com.smartdigimkt.sdk.api.SDMAdConst;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public interface SDMAdEcpmInfo {
    double getEcpm(SDMAdConst.CURRENCY currency);

    String getEncEcpmInfo(SDMAdConst.CURRENCY currency);

    int getSecretId();
}
