package org.greenrobot.eclipse.osgi.signedcontent;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class InvalidContentException extends IOException {
    private static final long serialVersionUID = -399150159330289387L;
    private final Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    @Override // java.lang.Throwable
    public Throwable initCause(Throwable th) {
        throw new IllegalStateException();
    }

    public InvalidContentException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }
}
