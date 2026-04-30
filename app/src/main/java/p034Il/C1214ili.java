package p034Il;

import p139il1Li.L111;

/* JADX INFO: renamed from: I丨l.丨ili丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class C1214ili extends RuntimeException {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int f917ill;

    public C1214ili(int i, String str) {
        super(str);
        this.f917ill = i;
    }

    public final int IL1Iii() {
        return this.f917ill;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        StringBuilder sbIL1Iii = L111.IL1Iii("statusCode:");
        sbIL1Iii.append(this.f917ill);
        sbIL1Iii.append(", message: ");
        sbIL1Iii.append(getMessage());
        return sbIL1Iii.toString();
    }

    public C1214ili(int i, String str, Throwable th) {
        super(str, th);
        this.f917ill = i;
    }

    public C1214ili(int i, Exception exc) {
        super(exc);
        this.f917ill = i;
    }
}
