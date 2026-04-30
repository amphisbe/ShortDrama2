package freemarker.core;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ParsingNotSupportedException extends TemplateValueFormatException {
    public ParsingNotSupportedException(String str, Throwable th) {
        super(str, th);
    }

    public ParsingNotSupportedException(String str) {
        this(str, null);
    }
}
