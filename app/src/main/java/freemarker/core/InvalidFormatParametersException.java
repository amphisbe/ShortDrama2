package freemarker.core;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class InvalidFormatParametersException extends InvalidFormatStringException {
    public InvalidFormatParametersException(String str, Throwable th) {
        super(str, th);
    }

    public InvalidFormatParametersException(String str) {
        this(str, null);
    }
}
