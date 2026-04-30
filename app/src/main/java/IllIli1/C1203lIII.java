package IllIli1;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: renamed from: IllIli1.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C1203lIII {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public InputStream f21826I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final URL f21827IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public URLConnection f21828ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Boolean f630IL;

    public void IL1Iii() {
        try {
            InputStream inputStream = this.f21826I1I;
            if (inputStream != null) {
                inputStream.close();
            } else {
                this.f21828ILil.getInputStream().close();
            }
            this.f21826I1I = null;
            this.f21828ILil = null;
        } catch (Throwable th) {
            this.f21826I1I = null;
            this.f21828ILil = null;
            throw th;
        }
    }

    public Boolean I1I() {
        return this.f630IL;
    }

    public InputStream ILil() throws IOException {
        InputStream inputStream = this.f21826I1I;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
            this.f21828ILil = this.f21827IL1Iii.openConnection();
        }
        InputStream inputStream2 = this.f21828ILil.getInputStream();
        this.f21826I1I = inputStream2;
        return inputStream2;
    }

    public void Ilil(boolean z) {
        URLConnection uRLConnection = this.f21828ILil;
        if (uRLConnection != null) {
            uRLConnection.setUseCaches(z);
            this.f630IL = Boolean.valueOf(z);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long m1065IL() {
        URLConnection uRLConnection = this.f21828ILil;
        if (!(uRLConnection instanceof JarURLConnection)) {
            long lastModified = uRLConnection.getLastModified();
            return (lastModified == -1 && this.f21827IL1Iii.getProtocol().equals("file")) ? new File(this.f21827IL1Iii.getFile()).lastModified() : lastModified;
        }
        URL jarFileURL = ((JarURLConnection) uRLConnection).getJarFileURL();
        if (jarFileURL.getProtocol().equals("file")) {
            return new File(jarFileURL.getFile()).lastModified();
        }
        URLConnection uRLConnectionOpenConnection = null;
        try {
            uRLConnectionOpenConnection = jarFileURL.openConnection();
            long lastModified2 = uRLConnectionOpenConnection.getLastModified();
            try {
                uRLConnectionOpenConnection.getInputStream().close();
            } catch (IOException unused) {
            }
            return lastModified2;
        } catch (IOException unused2) {
            if (uRLConnectionOpenConnection != null) {
                try {
                    uRLConnectionOpenConnection.getInputStream().close();
                } catch (IOException unused3) {
                }
            }
            return -1L;
        } catch (Throwable th) {
            if (uRLConnectionOpenConnection != null) {
                try {
                    uRLConnectionOpenConnection.getInputStream().close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof C1203lIII) {
            return this.f21827IL1Iii.equals(((C1203lIII) obj).f21827IL1Iii);
        }
        return false;
    }

    public int hashCode() {
        return this.f21827IL1Iii.hashCode();
    }

    public String toString() {
        return this.f21827IL1Iii.toString();
    }

    public C1203lIII(URL url, Boolean bool) throws IOException {
        this.f21827IL1Iii = url;
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        this.f21828ILil = uRLConnectionOpenConnection;
        this.f630IL = bool;
        if (bool != null) {
            uRLConnectionOpenConnection.setUseCaches(bool.booleanValue());
        }
    }
}
