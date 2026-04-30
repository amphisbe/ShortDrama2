package org.greenrobot.eclipse.core.internal.utils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class WrappedRuntimeException extends RuntimeException {
    private static final long serialVersionUID = 1;
    private Throwable target;

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.target.getMessage();
    }

    public Throwable getTargetException() {
        return this.target;
    }

    public WrappedRuntimeException(Throwable th) {
        this.target = th;
    }
}
