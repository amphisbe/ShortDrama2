package org.greenrobot.eclipse.core.internal.resources;

import iI1Lll.Ll1;
import java.io.PrintStream;
import java.io.PrintWriter;
import org.greenrobot.eclipse.core.runtime.CoreException;
import p165lil.InterfaceC1101;
import p165lil.L1l;
import p226LiL.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ResourceException extends CoreException {
    private static final long serialVersionUID = 1;

    public ResourceException(int i, InterfaceC1101 interfaceC1101, String str, Throwable th) {
        super(new ILil(i, interfaceC1101, str, provideStackTrace(str, th)));
    }

    @Override // org.greenrobot.eclipse.core.runtime.CoreException, java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public ResourceException(L1l l1l) {
        super(l1l);
    }

    private static Throwable provideStackTrace(String str, Throwable th) {
        return th != null ? th : new Exception(str);
    }

    @Override // org.greenrobot.eclipse.core.runtime.CoreException, java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        synchronized (printStream) {
            try {
                L1l status = getStatus();
                if (status.IL1Iii() != null) {
                    String str = "()";
                    if (status instanceof Ll1) {
                        str = "(" + ((Ll1) status).getPath() + ")";
                    }
                    printStream.print(getClass().getName() + str + "[" + status.getCode() + "]: ");
                    status.IL1Iii().printStackTrace(printStream);
                } else {
                    super.printStackTrace(printStream);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.greenrobot.eclipse.core.runtime.CoreException, java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        synchronized (printWriter) {
            try {
                L1l status = getStatus();
                if (status.IL1Iii() != null) {
                    String str = "()";
                    if (status instanceof Ll1) {
                        str = "(" + ((Ll1) status).getPath() + ")";
                    }
                    printWriter.print(getClass().getName() + str + "[" + status.getCode() + "]: ");
                    status.IL1Iii().printStackTrace(printWriter);
                } else {
                    super.printStackTrace(printWriter);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
