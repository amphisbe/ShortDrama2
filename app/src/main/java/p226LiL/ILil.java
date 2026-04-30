package p226LiL;

import iI1Lll.Ll1;
import p165lil.InterfaceC1101;
import p165lil.li11;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILil extends li11 implements Ll1 {

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public InterfaceC1101 f19688L11I;

    public ILil(int i, int i2, InterfaceC1101 interfaceC1101, String str, Throwable th) {
        super(i, "org.greenrobot.eclipse.core.resources", i2, str, th);
        this.f19688L11I = interfaceC1101;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static int m15804lIiI(int i) {
        if (i == 0) {
            return 0;
        }
        return 1 << ((i % 100) / 33);
    }

    @Override // iI1Lll.Ll1
    public InterfaceC1101 getPath() {
        return this.f19688L11I;
    }

    @Override // p165lil.li11
    public String toString() {
        return "[type: " + m15805ILl() + "], [path: " + getPath() + "], [message: " + getMessage() + "], [plugin: " + Ilil() + "], [exception: " + IL1Iii() + "]\n";
    }

    public ILil(int i, InterfaceC1101 interfaceC1101, String str, Throwable th) {
        this(m15804lIiI(i), i, interfaceC1101, str, th);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final String m15805ILl() {
        int iMo10427IL = mo10427IL();
        if (iMo10427IL != 0) {
            if (iMo10427IL != 1) {
                if (iMo10427IL != 2) {
                    if (iMo10427IL != 4) {
                        return String.valueOf(mo10427IL());
                    }
                    return "ERROR";
                }
                return "WARNING";
            }
            return "INFO";
        }
        return "OK";
    }
}
