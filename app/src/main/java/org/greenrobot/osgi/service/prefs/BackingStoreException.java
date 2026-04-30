package org.greenrobot.osgi.service.prefs;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class BackingStoreException extends Exception {
    static final long serialVersionUID = -1415637364122829574L;

    public BackingStoreException(String str) {
        super(str);
    }

    public BackingStoreException(String str, Throwable th) {
        super(str, th);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return super.getCause();
    }

    @Override // java.lang.Throwable
    public Throwable initCause(Throwable th) {
        return super.initCause(th);
    }
}
