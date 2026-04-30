package p049LIll;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;
import p048LIl.ILL;
import p266.ILil;

/* JADX INFO: renamed from: LI丨丨l丨l.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class L11I implements ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final URL f22602I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final InterfaceC1260il f22603ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public String f22604Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f1454IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f1455IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public volatile byte[] f1456iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public URL f1457lLi1LL;

    public L11I(URL url) {
        this(url, InterfaceC1260il.f22637ILil);
    }

    public L11I(String str) {
        this(str, InterfaceC1260il.f22637ILil);
    }

    public String I1I() {
        String str = this.f1454IL;
        return str != null ? str : ((URL) ILL.m2054IL(this.f22602I1I)).toString();
    }

    public Map Ilil() {
        return this.f22603ILil.IL1Iii();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final byte[] m2089IL() {
        if (this.f1456iILLL1 == null) {
            this.f1456iILLL1 = I1I().getBytes(ILil.f33968IL1Iii);
        }
        return this.f1456iILLL1;
    }

    @Override // p266.ILil
    public boolean equals(Object obj) {
        if (obj instanceof L11I) {
            L11I l11i = (L11I) obj;
            if (I1I().equals(l11i.I1I()) && this.f22603ILil.equals(l11i.f22603ILil)) {
                return true;
            }
        }
        return false;
    }

    @Override // p266.ILil
    public int hashCode() {
        if (this.f1455IiL == 0) {
            int iHashCode = I1I().hashCode();
            this.f1455IiL = iHashCode;
            this.f1455IiL = (iHashCode * 31) + this.f22603ILil.hashCode();
        }
        return this.f1455IiL;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final URL m2091iILLL1() {
        if (this.f1457lLi1LL == null) {
            this.f1457lLi1LL = new URL(m2092lLi1LL());
        }
        return this.f1457lLi1LL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String m2092lLi1LL() {
        if (TextUtils.isEmpty(this.f22604Ilil)) {
            String string = this.f1454IL;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) ILL.m2054IL(this.f22602I1I)).toString();
            }
            this.f22604Ilil = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f22604Ilil;
    }

    public L11I(URL url, InterfaceC1260il interfaceC1260il) {
        this.f22602I1I = (URL) ILL.m2054IL(url);
        this.f1454IL = null;
        this.f22603ILil = (InterfaceC1260il) ILL.m2054IL(interfaceC1260il);
    }

    @Override // p266.ILil
    public void IL1Iii(MessageDigest messageDigest) {
        messageDigest.update(m2089IL());
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public URL m2090IiL() {
        return m2091iILLL1();
    }

    public String toString() {
        return I1I();
    }

    public L11I(String str, InterfaceC1260il interfaceC1260il) {
        this.f22602I1I = null;
        this.f1454IL = ILL.ILil(str);
        this.f22603ILil = (InterfaceC1260il) ILL.m2054IL(interfaceC1260il);
    }
}
