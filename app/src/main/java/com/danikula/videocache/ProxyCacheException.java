package com.danikula.videocache;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class ProxyCacheException extends Exception {
    public ProxyCacheException(String str) {
        super(str + ". Version: 11.1.0");
    }

    public ProxyCacheException(String str, Throwable th) {
        super(str + ". Version: 11.1.0", th);
    }

    public ProxyCacheException(Throwable th) {
        super("No explanation error. Version: 11.1.0", th);
    }
}
