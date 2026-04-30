package p167liiLIL;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* JADX INFO: renamed from: li丨丨iLIL.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class iILLL1 extends lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public JarFile f31379I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public URL f31380Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public JarEntry f17238IL;

    @Override // p167liiLIL.lLi1LL
    public boolean I1I() {
        return false;
    }

    @Override // p167liiLIL.lLi1LL
    public boolean Ilil() {
        try {
            if (this.f31379I1I == null) {
                JarURLConnection jarURLConnection = (JarURLConnection) this.f31380Ilil.openConnection();
                jarURLConnection.setUseCaches(false);
                JarFile jarFile = jarURLConnection.getJarFile();
                if (jarFile == null) {
                    return false;
                }
                jarFile.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // p167liiLIL.lLi1LL
    /* JADX INFO: renamed from: I丨L */
    public boolean mo13258IL() {
        return false;
    }

    @Override // p167liiLIL.lLi1LL
    /* JADX INFO: renamed from: I丨iL */
    public File mo13259IiL() {
        return null;
    }

    @Override // p167liiLIL.lLi1LL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public String mo13262iILLL1() {
        return null;
    }

    @Override // p167liiLIL.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL */
    public String mo13263lLi1LL() {
        return null;
    }

    @Override // p167liiLIL.lLi1LL
    public void IL1Iii() {
        JarFile jarFile = this.f31379I1I;
        if (jarFile != null) {
            try {
                jarFile.close();
            } catch (IOException unused) {
            }
            this.f31379I1I = null;
        }
    }

    @Override // p167liiLIL.lLi1LL
    /* JADX INFO: renamed from: Ll丨1 */
    public long mo13260Ll1() {
        return -1L;
    }

    @Override // p167liiLIL.lLi1LL
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public InputStream mo13261L11I() {
        JarEntry jarEntry;
        if (this.f31379I1I == null) {
            JarURLConnection jarURLConnection = (JarURLConnection) this.f31380Ilil.openConnection();
            jarURLConnection.setUseCaches(false);
            this.f31379I1I = jarURLConnection.getJarFile();
            this.f17238IL = jarURLConnection.getJarEntry();
        }
        JarFile jarFile = this.f31379I1I;
        if (jarFile == null || (jarEntry = this.f17238IL) == null) {
            return null;
        }
        return jarFile.getInputStream(jarEntry);
    }

    public boolean equals(Object obj) {
        if (obj instanceof iILLL1) {
            return this.f31380Ilil.equals(((iILLL1) obj).f31380Ilil);
        }
        return false;
    }

    public iILLL1(URL url, URL url2) {
        super(url);
        this.f31379I1I = null;
        this.f17238IL = null;
        this.f31380Ilil = url2;
    }
}
