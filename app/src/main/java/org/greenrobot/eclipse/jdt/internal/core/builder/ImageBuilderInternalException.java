package org.greenrobot.eclipse.jdt.internal.core.builder;

import org.greenrobot.eclipse.core.runtime.CoreException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ImageBuilderInternalException extends RuntimeException {
    private static final long serialVersionUID = 28252254530437336L;
    protected CoreException coreException;

    public CoreException getThrowable() {
        return this.coreException;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        if (this.coreException == null) {
            super.printStackTrace();
            return;
        }
        System.err.println(this);
        System.err.println("Stack trace of embedded core exception:");
        this.coreException.printStackTrace();
    }

    public ImageBuilderInternalException(CoreException coreException) {
        this.coreException = coreException;
    }
}
