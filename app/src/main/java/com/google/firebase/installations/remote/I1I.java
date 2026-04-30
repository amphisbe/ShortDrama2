package com.google.firebase.installations.remote;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.JsonReader;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.smartdigimkt.f3.b;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
import p263lL1.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ll1l.IL1Iii f27161I1I = new ll1l.IL1Iii();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f27162IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Ilii.I1I f27163ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Pattern f7537IL = Pattern.compile("[0-9]+s");

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final Charset f27160Ilil = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m6730L11I(int i) {
        return i >= 200 && i < 300;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m6732il() {
    }

    public TokenResult Ilil(String str, String str2, String str3, String str4) {
        int responseCode;
        TokenResult tokenResultLlLI1;
        if (!this.f27161I1I.ILil()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        URL urlM6736iILLL1 = m6736iILLL1(String.format("projects/%s/installations/%s/authTokens:generate", str3, str2));
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionM6735Ll1 = m6735Ll1(urlM6736iILLL1, str);
            try {
                try {
                    httpURLConnectionM6735Ll1.setRequestMethod("POST");
                    httpURLConnectionM6735Ll1.addRequestProperty(RtspHeaders.AUTHORIZATION, "FIS_v2 " + str4);
                    httpURLConnectionM6735Ll1.setDoOutput(true);
                    m6737lIlii(httpURLConnectionM6735Ll1);
                    responseCode = httpURLConnectionM6735Ll1.getResponseCode();
                    this.f27161I1I.m13443lLi1LL(responseCode);
                } catch (IOException | AssertionError unused) {
                }
                if (m6730L11I(responseCode)) {
                    tokenResultLlLI1 = LlLI1(httpURLConnectionM6735Ll1);
                } else {
                    ILL(httpURLConnectionM6735Ll1, null, str, str3);
                    if (responseCode == 401 || responseCode == 404) {
                        tokenResultLlLI1 = TokenResult.IL1Iii().ILil(TokenResult.ResponseCode.AUTH_ERROR).IL1Iii();
                    } else {
                        if (responseCode == 429) {
                            throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            m6732il();
                            tokenResultLlLI1 = TokenResult.IL1Iii().ILil(TokenResult.ResponseCode.BAD_CONFIG).IL1Iii();
                        }
                    }
                }
                return tokenResultLlLI1;
            } finally {
                httpURLConnectionM6735Ll1.disconnect();
                TrafficStats.clearThreadStatsTag();
            }
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public InstallationResponse m6734IL(String str, String str2, String str3, String str4, String str5) {
        int responseCode;
        InstallationResponse installationResponseM6733ILl;
        if (!this.f27161I1I.ILil()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        URL urlM6736iILLL1 = m6736iILLL1(String.format("projects/%s/installations", str3));
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionM6735Ll1 = m6735Ll1(urlM6736iILLL1, str);
            try {
                try {
                    httpURLConnectionM6735Ll1.setRequestMethod("POST");
                    httpURLConnectionM6735Ll1.setDoOutput(true);
                    if (str5 != null) {
                        httpURLConnectionM6735Ll1.addRequestProperty("x-goog-fis-android-iid-migration-auth", str5);
                    }
                    m6738llL1ii(httpURLConnectionM6735Ll1, str2, str4);
                    responseCode = httpURLConnectionM6735Ll1.getResponseCode();
                    this.f27161I1I.m13443lLi1LL(responseCode);
                } catch (Throwable th) {
                    httpURLConnectionM6735Ll1.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused) {
            }
            if (m6730L11I(responseCode)) {
                installationResponseM6733ILl = m6733ILl(httpURLConnectionM6735Ll1);
            } else {
                ILL(httpURLConnectionM6735Ll1, str4, str, str3);
                if (responseCode == 429) {
                    throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);
                }
                if (responseCode < 500 || responseCode >= 600) {
                    m6732il();
                    installationResponseM6733ILl = InstallationResponse.IL1Iii().Ilil(InstallationResponse.ResponseCode.BAD_CONFIG).IL1Iii();
                }
                httpURLConnectionM6735Ll1.disconnect();
                TrafficStats.clearThreadStatsTag();
            }
            httpURLConnectionM6735Ll1.disconnect();
            TrafficStats.clearThreadStatsTag();
            return installationResponseM6733ILl;
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String m6739lLi1LL() {
        try {
            Context context = this.f27162IL1Iii;
            byte[] packageCertificateHashBytes = AndroidUtilsLight.getPackageCertificateHashBytes(context, context.getPackageName());
            if (packageCertificateHashBytes != null) {
                return Hex.bytesToStringUppercase(packageCertificateHashBytes, false);
            }
            this.f27162IL1Iii.getPackageName();
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            this.f27162IL1Iii.getPackageName();
            return null;
        }
    }

    public static JSONObject I1I() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:18.0.0");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            return jSONObject2;
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    public static JSONObject ILil(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put(b.u, str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:18.0.0");
            return jSONObject;
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static long m6731lIiI(String str) {
        Preconditions.checkArgument(f7537IL.matcher(str).matches(), "Invalid Expiration Timestamp.");
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final URL m6736iILLL1(String str) throws FirebaseInstallationsException {
        try {
            return new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", str));
        } catch (MalformedURLException e) {
            throw new FirebaseInstallationsException(e.getMessage(), FirebaseInstallationsException.Status.UNAVAILABLE);
        }
    }

    public I1I(Context context, Ilii.I1I i1i) {
        this.f27162IL1Iii = context;
        this.f27163ILil = i1i;
    }

    public static String IL1Iii(String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            str4 = "";
        } else {
            str4 = ", " + str;
        }
        return String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", str2, str3, str4);
    }

    public static void ILL(HttpURLConnection httpURLConnection, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(Lil(httpURLConnection))) {
            IL1Iii(str, str2, str3);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static byte[] m6729IiL(JSONObject jSONObject) {
        return jSONObject.toString().getBytes("UTF-8");
    }

    public static String Lil(HttpURLConnection httpURLConnection) {
        StringBuilder sb;
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f27160Ilil));
        try {
            try {
                sb = new StringBuilder();
            } catch (IOException unused) {
                bufferedReader.close();
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (IOException unused3) {
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb.append(line);
            sb.append('\n');
            return null;
        }
        String str = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb);
        try {
            bufferedReader.close();
        } catch (IOException unused4) {
        }
        return str;
    }

    public static void iIi1(URLConnection uRLConnection, byte[] bArr) throws IOException {
        OutputStream outputStream = uRLConnection.getOutputStream();
        if (outputStream != null) {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
            try {
                gZIPOutputStream.write(bArr);
                try {
                    return;
                } catch (IOException unused) {
                    return;
                }
            } finally {
                try {
                    gZIPOutputStream.close();
                    outputStream.close();
                } catch (IOException unused2) {
                }
            }
        }
        throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final InstallationResponse m6733ILl(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f27160Ilil));
        TokenResult.IL1Iii IL1Iii2 = TokenResult.IL1Iii();
        InstallationResponse.IL1Iii IL1Iii3 = InstallationResponse.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("name")) {
                IL1Iii3.mo6743lLi1LL(jsonReader.nextString());
            } else if (strNextName.equals("fid")) {
                IL1Iii3.I1I(jsonReader.nextString());
            } else if (strNextName.equals("refreshToken")) {
                IL1Iii3.mo6742IL(jsonReader.nextString());
            } else if (strNextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if (strNextName2.equals(BidResponsed.KEY_TOKEN)) {
                        IL1Iii2.I1I(jsonReader.nextString());
                    } else if (strNextName2.equals("expiresIn")) {
                        IL1Iii2.mo6745IL(m6731lIiI(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                IL1Iii3.ILil(IL1Iii2.IL1Iii());
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return IL1Iii3.Ilil(InstallationResponse.ResponseCode.OK).IL1Iii();
    }

    public final TokenResult LlLI1(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f27160Ilil));
        TokenResult.IL1Iii IL1Iii2 = TokenResult.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals(BidResponsed.KEY_TOKEN)) {
                IL1Iii2.I1I(jsonReader.nextString());
            } else if (strNextName.equals("expiresIn")) {
                IL1Iii2.mo6745IL(m6731lIiI(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return IL1Iii2.ILil(TokenResult.ResponseCode.OK).IL1Iii();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final HttpURLConnection m6735Ll1(URL url, String str) throws FirebaseInstallationsException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.addRequestProperty("Content-Type", "application/json");
            httpURLConnection.addRequestProperty("Accept", "application/json");
            httpURLConnection.addRequestProperty(RtspHeaders.CONTENT_ENCODING, com.smartdigimkt.o0.b.d);
            httpURLConnection.addRequestProperty(RtspHeaders.CACHE_CONTROL, "no-cache");
            httpURLConnection.addRequestProperty("X-Android-Package", this.f27162IL1Iii.getPackageName());
            L11I l11i = (L11I) this.f27163ILil.get();
            if (l11i != null) {
                try {
                    httpURLConnection.addRequestProperty("x-firebase-client", (String) Tasks.await(l11i.ILil()));
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException unused2) {
                }
            }
            httpURLConnection.addRequestProperty("X-Android-Cert", m6739lLi1LL());
            httpURLConnection.addRequestProperty("x-goog-api-key", str);
            return httpURLConnection;
        } catch (IOException unused3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m6737lIlii(HttpURLConnection httpURLConnection) throws IOException {
        iIi1(httpURLConnection, m6729IiL(I1I()));
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m6738llL1ii(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        iIi1(httpURLConnection, m6729IiL(ILil(str, str2)));
    }
}
