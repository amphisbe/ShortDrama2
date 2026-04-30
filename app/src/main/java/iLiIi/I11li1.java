package iLiIi;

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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class I11li1 {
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

    public static void ILil(lIlii lilii, HttpURLConnection httpURLConnection) {
        if (TextUtils.isEmpty(lilii.f30098I1I)) {
            return;
        }
        DataOutputStream dataOutputStream = null;
        try {
            httpURLConnection.setDoOutput(true);
            dataOutputStream = b.d.equals(lilii.f15408IL.get("content-encoding")) ? new DataOutputStream(new GZIPOutputStream(httpURLConnection.getOutputStream())) : new DataOutputStream(httpURLConnection.getOutputStream());
            dataOutputStream.writeBytes(lilii.f30098I1I);
            dataOutputStream.flush();
            I1I(dataOutputStream);
        } catch (Throwable th) {
            I1I(dataOutputStream);
            throw th;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m10250IL(lIlii lilii, HttpURLConnection httpURLConnection) {
        for (Map.Entry entry : lilii.f15408IL.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
    }
}
