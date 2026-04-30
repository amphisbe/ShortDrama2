package freemarker.core;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class UnparsableValueException extends TemplateValueFormatException {
    public UnparsableValueException(String str, Throwable th) {
        super(str, th);
    }

    public UnparsableValueException(String str) {
        this(str, null);
    }
}
