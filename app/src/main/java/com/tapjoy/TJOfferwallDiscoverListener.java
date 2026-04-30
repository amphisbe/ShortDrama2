package com.tapjoy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public interface TJOfferwallDiscoverListener {
    void contentError(TJError tJError);

    void contentReady();

    void requestFailure(TJError tJError);

    void requestSuccess();
}
