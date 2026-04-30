package freemarker.core;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class InvalidFormatStringException extends TemplateValueFormatException {
    public InvalidFormatStringException(String str, Throwable th) {
        super(str, th);
    }

    public InvalidFormatStringException(String str) {
        this(str, null);
    }
}
