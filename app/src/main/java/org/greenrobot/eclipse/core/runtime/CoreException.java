package org.greenrobot.eclipse.core.runtime;

import java.io.PrintStream;
import java.io.PrintWriter;
import p041L1.L11I;
import p165lil.L1l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class CoreException extends Exception {
    private static final long serialVersionUID = 1;
    private final L1l status;

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.status.IL1Iii();
    }

    public final L1l getStatus() {
        return this.status;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        synchronized (printStream) {
            super.printStackTrace(printStream);
            L11I.IL1Iii(this.status, printStream);
        }
    }

    public CoreException(L1l l1l) {
        super(l1l.getMessage());
        this.status = l1l;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        synchronized (printWriter) {
            super.printStackTrace(printWriter);
            L11I.ILil(this.status, printWriter);
        }
    }
}
