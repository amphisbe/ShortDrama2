package freemarker.template.utility;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class UndeclaredThrowableException extends RuntimeException {
    public UndeclaredThrowableException(Throwable th) {
        super(th);
    }

    public UndeclaredThrowableException(String str, Throwable th) {
        super(str, th);
    }

    public Throwable getUndeclaredThrowable() {
        return getCause();
    }
}
