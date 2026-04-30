package ii1;

import androidx.browser.trusted.sharing.ShareTarget;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.safedk.android.analytics.brandsafety.m;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import lILi1lLl.iILLL1;

/* JADX INFO: renamed from: ii1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f30166I1I = new HashMap();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30167IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f30168ILil;

    public final String IL1Iii(Map map) {
        StringBuilder sb = new StringBuilder();
        Iterator it = map.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append(m.ae);
        sb.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), "UTF-8") : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append("&");
            sb.append((String) entry2.getKey());
            sb.append(m.ae);
            sb.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), "UTF-8") : "");
        }
        return sb.toString();
    }

    public final String Ilil(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        char[] cArr = new char[8192];
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i = bufferedReader.read(cArr);
            if (i == -1) {
                return sb.toString();
            }
            sb.append(cArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IL m10299IL(String str, String str2) {
        this.f30166I1I.put(str, str2);
        return this;
    }

    public IL(String str, Map map) {
        this.f30167IL1Iii = str;
        this.f30168ILil = map;
    }

    public iILLL1 I1I() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        CrashlyticsWorkers.checkBlockingThread();
        InputStream inputStream = null;
        String strIlil = null;
        inputStream = null;
        try {
            String strILil = ILil(this.f30167IL1Iii, this.f30168ILil);
            iILLL1.m12885lLi1LL().m12889L11I("GET Request URL: " + strILil);
            httpsURLConnection = (HttpsURLConnection) new URL(strILil).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
                for (Map.Entry entry : this.f30166I1I.entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        strIlil = Ilil(inputStream2);
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new iILLL1(responseCode, strIlil);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public final String ILil(String str, Map map) {
        String strIL1Iii = IL1Iii(map);
        if (strIL1Iii.isEmpty()) {
            return str;
        }
        if (str.contains("?")) {
            if (!str.endsWith("&")) {
                strIL1Iii = "&" + strIL1Iii;
            }
            return str + strIL1Iii;
        }
        return str + "?" + strIL1Iii;
    }
}
