package freemarker.core;

/* JADX INFO: renamed from: freemarker.core.丨iLL, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC3322iLL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final String f29723I1I = new String();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Object f29724IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public volatile String f29725ILil = f29723I1I;

    public abstract String IL1Iii(Object obj);

    public String toString() {
        String strIL1Iii;
        String str = this.f29725ILil;
        String str2 = f29723I1I;
        if (str != str2) {
            return str;
        }
        synchronized (this) {
            try {
                strIL1Iii = this.f29725ILil;
                if (strIL1Iii == str2) {
                    strIL1Iii = IL1Iii(this.f29724IL1Iii);
                    this.f29725ILil = strIL1Iii;
                    this.f29724IL1Iii = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return strIL1Iii;
    }

    public AbstractC3322iLL(Object obj) {
        this.f29724IL1Iii = obj;
    }
}
