package LlLI1;

import iIi1.iILLL1;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL1Iii implements I1I, AutoCloseable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final HttpURLConnection f2200ill;

    @Override // LlLI1.I1I
    public boolean isSuccessful() {
        try {
            return this.f2200ill.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // LlLI1.I1I
    public String I11L() {
        return this.f2200ill.getContentType();
    }

    public final String ILil(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb.toString();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f2200ill.disconnect();
    }

    @Override // LlLI1.I1I
    public InputStream llliI() {
        return this.f2200ill.getInputStream();
    }

    public IL1Iii(HttpURLConnection httpURLConnection) {
        this.f2200ill = httpURLConnection;
    }

    @Override // LlLI1.I1I
    public String error() {
        try {
            if (isSuccessful()) {
                return null;
            }
            return "Unable to fetch " + this.f2200ill.getURL() + ". Failed with " + this.f2200ill.getResponseCode() + IOUtils.LINE_SEPARATOR_UNIX + ILil(this.f2200ill);
        } catch (IOException e) {
            iILLL1.m10138IL("get error failed ", e);
            return e.getMessage();
        }
    }
}
