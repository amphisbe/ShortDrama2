package p167liiLIL;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import p165lil.AbstractC3672lIII;

/* JADX INFO: renamed from: li丨丨iLIL.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final URL f31381IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f31382ILil;

    public lLi1LL(File file) {
        URL url;
        try {
            url = file.toURI().toURL();
        } catch (MalformedURLException unused) {
            url = null;
        }
        this.f31381IL1Iii = url;
    }

    public abstract boolean I1I();

    public void IL1Iii() {
    }

    public abstract boolean Ilil();

    /* JADX INFO: renamed from: I丨L */
    public abstract boolean mo13258IL();

    /* JADX INFO: renamed from: I丨iL */
    public abstract File mo13259IiL();

    /* JADX INFO: renamed from: Ll丨1 */
    public abstract long mo13260Ll1();

    /* JADX INFO: renamed from: L丨1丨1丨I */
    public abstract InputStream mo13261L11I();

    /* JADX INFO: renamed from: iI丨LLL1 */
    public abstract String mo13262iILLL1();

    /* JADX INFO: renamed from: l丨Li1LL */
    public abstract String mo13263lLi1LL();

    public boolean ILL() {
        return this.f31382ILil;
    }

    public int hashCode() {
        return this.f31381IL1Iii.hashCode();
    }

    public String toString() {
        return this.f31381IL1Iii.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public URL m13295il() {
        return this.f31381IL1Iii;
    }

    public static lLi1LL ILil(URL url) {
        File file;
        try {
            URL urlIL1Iii = AbstractC3672lIII.IL1Iii(url);
            if (urlIL1Iii.getProtocol().equals("file")) {
                try {
                    file = new File(new URI(urlIL1Iii.toExternalForm()));
                } catch (Exception unused) {
                    file = new File(urlIL1Iii.getPath());
                }
                return new I1I(url, file);
            }
            return new iILLL1(url, urlIL1Iii);
        } catch (IOException unused2) {
            return null;
        }
    }

    public lLi1LL(URL url) {
        this.f31381IL1Iii = url;
    }
}
