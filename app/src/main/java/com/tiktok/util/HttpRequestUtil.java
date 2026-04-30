package com.tiktok.util;

import androidx.annotation.Nullable;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.smartdigimkt.b0.a;
import com.smartdigimkt.o0.b;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTCrashHandler;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class HttpRequestUtil {
    private static final String API_ERR = "api_err";
    private static final String MONITOR_API_TYPE = "monitor";
    private static final String TAG = "com.tiktok.util.HttpRequestUtil";
    private static final TTLogger ttLogger = new TTLogger(HttpRequestUtil.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());

    public static class HttpRequestOptions {
        private static int UNSET = -1;
        public int connectTimeout;
        public int readTimeout;

        public void configConnection(HttpURLConnection httpURLConnection) {
            int i = this.connectTimeout;
            if (i != UNSET) {
                httpURLConnection.setConnectTimeout(i);
            }
            int i2 = this.readTimeout;
            if (i2 != UNSET) {
                httpURLConnection.setReadTimeout(i2);
            }
        }

        public HttpRequestOptions() {
            int i = UNSET;
            this.connectTimeout = i;
            this.readTimeout = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.tiktok.util.TTLogger] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.tiktok.util.TTLogger] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.String] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static byte[] compress2Gzip(String str) throws Throwable {
        ?? string;
        ?? r0 = 0;
        gZIPOutputStream = null;
        GZIPOutputStream gZIPOutputStream = null;
        r0 = 0;
        if (str == null || str.length() == 0) {
            return null;
        }
        int i = 0;
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        byte[] byteArray = new byte[0];
        try {
            try {
                string = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(string);
                    try {
                        String str2 = a.R1;
                        gZIPOutputStream2.write(str.getBytes(a.R1));
                        try {
                            gZIPOutputStream2.close();
                            r0 = str2;
                        } catch (IOException e) {
                            TTLogger tTLogger = ttLogger;
                            tTLogger.error(e, e.toString(), new Object[0]);
                            r0 = tTLogger;
                        }
                        byteArray = string.toByteArray();
                        try {
                            string.close();
                        } catch (IOException e2) {
                            r0 = ttLogger;
                            string = e2.toString();
                            i = new Object[0];
                            r0.error(e2, string, i);
                        }
                    } catch (IOException e3) {
                        e = e3;
                        gZIPOutputStream = gZIPOutputStream2;
                        ttLogger.error(e, e.toString(), new Object[0]);
                        r0 = gZIPOutputStream;
                        if (gZIPOutputStream != null) {
                            try {
                                gZIPOutputStream.close();
                                r0 = gZIPOutputStream;
                            } catch (IOException e4) {
                                TTLogger tTLogger2 = ttLogger;
                                tTLogger2.error(e4, e4.toString(), new Object[0]);
                                r0 = tTLogger2;
                            }
                        }
                        if (string != 0) {
                            byteArray = string.toByteArray();
                            try {
                                string.close();
                            } catch (IOException e5) {
                                r0 = ttLogger;
                                string = e5.toString();
                                i = new Object[0];
                                r0.error(e5, string, i);
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        r0 = gZIPOutputStream2;
                        if (r0 != 0) {
                            try {
                                r0.close();
                            } catch (IOException e6) {
                                ttLogger.error(e6, e6.toString(), new Object[i]);
                            }
                        }
                        if (string == 0) {
                            throw th;
                        }
                        string.toByteArray();
                        try {
                            string.close();
                            throw th;
                        } catch (IOException e7) {
                            ttLogger.error(e7, e7.toString(), new Object[i]);
                            throw th;
                        }
                    }
                } catch (IOException e8) {
                    e = e8;
                }
            } catch (IOException e9) {
                e = e9;
                string = 0;
            } catch (Throwable th2) {
                th = th2;
                string = 0;
            }
            return byteArray;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static HttpsURLConnection connect(String str, Map<String, String> map, HttpRequestOptions httpRequestOptions, String str2, String str3) {
        HttpsURLConnection httpsURLConnection = null;
        try {
            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) new URL(str).openConnection();
            try {
                httpsURLConnection2.setRequestMethod(str2);
                httpRequestOptions.configConnection(httpsURLConnection2);
                httpsURLConnection2.setDoInput(true);
                httpsURLConnection2.setUseCaches(false);
                if (str2.equals(ShareTarget.METHOD_GET)) {
                    httpsURLConnection2.setDoOutput(false);
                } else if (str2.equals("POST")) {
                    httpsURLConnection2.setDoOutput(true);
                    httpsURLConnection2.setRequestProperty(RtspHeaders.CONTENT_LENGTH, str3);
                }
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    httpsURLConnection2.setRequestProperty(entry.getKey(), entry.getValue());
                }
                httpsURLConnection2.setRequestProperty(RtspHeaders.CONTENT_ENCODING, b.d);
                httpsURLConnection2.connect();
                return httpsURLConnection2;
            } catch (Exception e) {
                e = e;
                httpsURLConnection = httpsURLConnection2;
                TTCrashHandler.handleCrash(TAG, e, 1);
                if (httpsURLConnection != null) {
                    try {
                        httpsURLConnection.disconnect();
                    } catch (Exception e2) {
                        TTCrashHandler.handleCrash(TAG, e2, 1);
                    }
                }
                return httpsURLConnection;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public static String doPost(String str, Map<String, String> map, String str2, boolean z) {
        HttpRequestOptions httpRequestOptions = new HttpRequestOptions();
        httpRequestOptions.connectTimeout = 2000;
        httpRequestOptions.readTimeout = 5000;
        return doPost(str, map, str2, httpRequestOptions, z);
    }

    public static String getLogIDFromApi(@Nullable String str) {
        if (str != null) {
            try {
                return new JSONObject(str).getString("request_id");
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static boolean shouldRedirect(int i) {
        if (i != 200) {
            return i == 302 || i == 301 || i == 303 || i == 307;
        }
        return false;
    }

    public static int getCodeFromApi(@Nullable String str) {
        if (str == null) {
            return -1;
        }
        try {
            return new JSONObject(str).getInt("code");
        } catch (Exception unused) {
            return -2;
        }
    }

    public static String getMessageFromApi(@Nullable String str) {
        if (str == null) {
            return "result is empty";
        }
        try {
            return new JSONObject(str).getString("message");
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    private static String streamToString(InputStream inputStream) {
        BufferedReader bufferedReader;
        StringBuilder sb;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            try {
                sb = new StringBuilder();
            } finally {
            }
        } catch (Exception e) {
            TTCrashHandler.handleCrash(TAG, e, 1);
            return null;
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                String strTrim = sb.toString().trim();
                bufferedReader.close();
                return strTrim;
            }
            sb.append(line);
            TTCrashHandler.handleCrash(TAG, e, 1);
            return null;
        }
    }

    public static String doGet(String str, Map<String, String> map, HttpRequestOptions httpRequestOptions) {
        String message;
        String strStreamToString;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = "";
        try {
            message = "";
            str2 = new URL(str).getPath().split("/app_sdk/")[1];
        } catch (Throwable th) {
            message = th.getMessage();
        }
        HttpsURLConnection httpsURLConnectionConnect = connect(str, map, httpRequestOptions, ShareTarget.METHOD_GET, null);
        if (httpsURLConnectionConnect == null) {
            return null;
        }
        int responseCode = 0;
        try {
            try {
                if (shouldRedirect(httpsURLConnectionConnect.getResponseCode())) {
                    String headerField = httpsURLConnectionConnect.getHeaderField(RtspHeaders.LOCATION);
                    httpsURLConnectionConnect.disconnect();
                    httpsURLConnectionConnect = connect(headerField, map, httpRequestOptions, ShareTarget.METHOD_GET, null);
                }
                responseCode = httpsURLConnectionConnect.getResponseCode();
                if (responseCode == 200) {
                    strStreamToString = streamToString(httpsURLConnectionConnect.getInputStream());
                } else {
                    strStreamToString = null;
                }
                try {
                    httpsURLConnectionConnect.disconnect();
                } catch (Exception e) {
                    message = e.getMessage();
                    TTCrashHandler.handleCrash(TAG, e, 1);
                }
            } catch (Exception e2) {
                message = e2.getMessage();
                TTCrashHandler.handleCrash(TAG, e2, 1);
                if (httpsURLConnectionConnect != null) {
                    try {
                        httpsURLConnectionConnect.disconnect();
                    } catch (Exception e3) {
                        message = e3.getMessage();
                        TTCrashHandler.handleCrash(TAG, e3, 1);
                    }
                }
                strStreamToString = null;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            try {
                int codeFromApi = getCodeFromApi(strStreamToString);
                if (codeFromApi != 0) {
                    if (responseCode == 200) {
                        message = getMessageFromApi(strStreamToString);
                        responseCode = codeFromApi;
                    }
                    TikTokBusinessSdk.getAppEventLogger().monitorMetric(API_ERR, TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", jCurrentTimeMillis2 - jCurrentTimeMillis).put("api_type", str2).put("status_code", responseCode).put("message", message).put("log_id", getLogIDFromApi(strStreamToString)), null);
                }
            } catch (Exception unused) {
            }
            return strStreamToString;
        } catch (Throwable th2) {
            if (httpsURLConnectionConnect != null) {
                try {
                    httpsURLConnectionConnect.disconnect();
                } catch (Exception e4) {
                    e4.getMessage();
                    TTCrashHandler.handleCrash(TAG, e4, 1);
                }
            }
            throw th2;
        }
    }

    public static String doPost(String str, Map<String, String> map, String str2) {
        return doPost(str, map, str2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0146 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:75:0x0137, B:78:0x013f, B:80:0x0146, B:82:0x014e), top: B:100:0x0137 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String doPost(java.lang.String r18, java.util.Map<java.lang.String, java.lang.String> r19, java.lang.String r20, com.tiktok.util.HttpRequestUtil.HttpRequestOptions r21, boolean r22) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tiktok.util.HttpRequestUtil.doPost(java.lang.String, java.util.Map, java.lang.String, com.tiktok.util.HttpRequestUtil$HttpRequestOptions, boolean):java.lang.String");
    }
}
