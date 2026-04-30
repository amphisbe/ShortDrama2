package com.smartdigimkt.expressad.atsignalcommon.mraid;

import com.smartdigimkt.x.d;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public interface IMraidSignalCommunication {
    void close();

    void expand(String str, boolean z);

    d getMraidCampaign();

    void open(String str);

    void unload();

    void useCustomClose(boolean z);
}
