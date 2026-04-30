package freemarker.core;

import freemarker.template.TemplateException;
import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class StopException extends TemplateException {
    public StopException(Environment environment) {
        super(environment);
    }

    @Override // freemarker.template.TemplateException, java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        synchronized (printWriter) {
            try {
                String message = getMessage();
                printWriter.print("Encountered stop instruction");
                if (message == null || message.equals("")) {
                    printWriter.println();
                } else {
                    printWriter.println("\nCause given: " + message);
                }
                super.printStackTrace(printWriter);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public StopException(Environment environment, String str) {
        super(str, environment);
    }

    @Override // freemarker.template.TemplateException, java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        synchronized (printStream) {
            try {
                String message = getMessage();
                printStream.print("Encountered stop instruction");
                if (message != null && !message.equals("")) {
                    printStream.println("\nCause given: " + message);
                } else {
                    printStream.println();
                }
                super.printStackTrace(printStream);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
