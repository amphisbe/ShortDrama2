package freemarker.core;

/* JADX INFO: renamed from: freemarker.core.L丨i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Li extends AbstractC3322iLL {
    @Override // freemarker.core.AbstractC3322iLL
    public String IL1Iii(Object obj) {
        String message = ((Throwable) obj).getMessage();
        return (message == null || message.length() == 0) ? "[No exception message]" : message;
    }

    public Li(Throwable th) {
        super(th);
    }
}
