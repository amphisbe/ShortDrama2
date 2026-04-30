package org.greenrobot.osgi.framework.hooks.weaving;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class WeavingException extends RuntimeException {
    private static final long serialVersionUID = 1;

    public WeavingException(String str, Throwable th) {
        super(str, th);
    }

    public WeavingException(String str) {
        super(str);
    }
}
