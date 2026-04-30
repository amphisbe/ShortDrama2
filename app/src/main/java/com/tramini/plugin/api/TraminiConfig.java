package com.tramini.plugin.api;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class TraminiConfig {
    private static TraminiInfoListener traminiInfoListener;

    public static synchronized TraminiInfoListener getTraminiInfoListener() {
        return traminiInfoListener;
    }

    public static synchronized void setTraminiInfoListener(TraminiInfoListener traminiInfoListener2) {
        traminiInfoListener = traminiInfoListener2;
    }
}
