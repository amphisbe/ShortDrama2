package com.smartdigimkt.sdk.api.format;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface SDMAdHandler {
    SDMAd getSDMAd();

    void notifyLoss(SDMLossInfo sDMLossInfo);

    void notifyWin(SDMWinInfo sDMWinInfo);
}
