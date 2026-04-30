package com.tapjoy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public interface TJSetUserIDListener {
    void onSetUserIDFailure(int i, String str);

    @Deprecated
    void onSetUserIDFailure(String str);

    void onSetUserIDSuccess();
}
