package p139il1Li;

import android.text.TextUtils;
import com.smartdigimkt.o0.b;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: i丨l1Li.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class LlLLL {
    public static void I1I(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    public static String IL1Iii(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            return "";
        }
        BufferedReader bufferedReader = null;
        try {
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        String string = sb.toString();
                        I1I(bufferedReader2);
                        I1I(inputStream);
                        return string;
                    }
                    sb.append(line);
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    I1I(bufferedReader);
                    I1I(inputStream);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void ILil(I i, HttpURLConnection httpURLConnection) {
        if (TextUtils.isEmpty(i.f30778I1I)) {
            return;
        }
        DataOutputStream dataOutputStream = null;
        try {
            httpURLConnection.setDoOutput(true);
            dataOutputStream = b.d.equals(i.f16557IL.get("content-encoding")) ? new DataOutputStream(new GZIPOutputStream(httpURLConnection.getOutputStream())) : new DataOutputStream(httpURLConnection.getOutputStream());
            dataOutputStream.writeBytes(i.f30778I1I);
            dataOutputStream.flush();
            I1I(dataOutputStream);
        } catch (Throwable th) {
            I1I(dataOutputStream);
            throw th;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m11099IL(I i, HttpURLConnection httpURLConnection) {
        for (Map.Entry entry : i.f16557IL.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
    }
}
