package com.mbridge.msdk.foundation.download;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class DownloadError {
    private Exception exception;

    public Exception getException() {
        return this.exception;
    }

    public DownloadError(Exception exc) {
        this.exception = exc;
    }
}
