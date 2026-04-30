package org.greenrobot.eclipse.jdt.core;

import iiiL.iI1iI;
import java.io.PrintStream;
import java.io.PrintWriter;
import org.greenrobot.eclipse.core.runtime.CoreException;
import p165lil.L1l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class JavaModelException extends CoreException {
    private static final long serialVersionUID = -760398656505871287L;
    CoreException nestedCoreException;

    public JavaModelException(Throwable th, int i) {
        this((C1) new iI1iI(i, th));
    }

    @Override // org.greenrobot.eclipse.core.runtime.CoreException, java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        synchronized (printStream) {
            try {
                super.printStackTrace(printStream);
                Throwable exception = getException();
                if (exception != null) {
                    printStream.print("Caused by: ");
                    exception.printStackTrace(printStream);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public JavaModelException(CoreException coreException) {
        super(coreException.getStatus());
        this.nestedCoreException = coreException;
    }

    public Throwable getException() {
        CoreException coreException = this.nestedCoreException;
        return coreException == null ? getStatus().IL1Iii() : coreException;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Java Model Exception: ");
        if (getException() == null) {
            stringBuffer.append(getStatus().toString());
        } else if (getException() instanceof CoreException) {
            CoreException coreException = (CoreException) getException();
            stringBuffer.append("Core Exception [code ");
            stringBuffer.append(coreException.getStatus().getCode());
            stringBuffer.append("] ");
            stringBuffer.append(coreException.getStatus().getMessage());
        } else {
            stringBuffer.append(getException().toString());
        }
        return stringBuffer.toString();
    }

    public C1 getJavaModelStatus() {
        L1l status = getStatus();
        if (status instanceof C1) {
            return (C1) status;
        }
        return new iI1iI(this.nestedCoreException);
    }

    public boolean isDoesNotExist() {
        C1 javaModelStatus = getJavaModelStatus();
        if (javaModelStatus != null && javaModelStatus.mo10428iILLL1()) {
            return true;
        }
        return false;
    }

    public JavaModelException(C1 c1) {
        super(c1);
    }

    public JavaModelException(L1l l1l) {
        super(l1l);
    }

    @Override // org.greenrobot.eclipse.core.runtime.CoreException, java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        synchronized (printWriter) {
            try {
                super.printStackTrace(printWriter);
                Throwable exception = getException();
                if (exception != null) {
                    printWriter.print("Caused by: ");
                    exception.printStackTrace(printWriter);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
