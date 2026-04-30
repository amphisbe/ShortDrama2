package com.smartdigimkt.a8;

import android.os.Build;
import com.smartdigimkt.z7.k;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class b extends k {
    private final HttpURLConnection a;
    private final InputStream b;

    @Override // com.smartdigimkt.z7.k
    public long a() {
        try {
            if (this.b == null || Build.VERSION.SDK_INT < 33) {
                return 0L;
            }
            return r0.readAllBytes().length;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.smartdigimkt.z7.k
    public String b() throws Throwable {
        return a(false);
    }

    @Override // com.smartdigimkt.z7.k
    public String c() throws Throwable {
        return a(true);
    }

    public b(HttpURLConnection httpURLConnection, InputStream inputStream) {
        this.a = httpURLConnection;
        this.b = inputStream;
    }

    private String a(boolean z) throws Throwable {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        if (this.b == null) {
            try {
                HttpURLConnection httpURLConnection = this.a;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                    return "";
                }
                return "";
            } catch (Throwable unused) {
                return "";
            }
        }
        BufferedReader bufferedReader2 = null;
        try {
            inputStreamReader = new InputStreamReader(this.b);
            try {
                bufferedReader = new BufferedReader(inputStreamReader);
            } catch (Throwable th) {
                th = th;
            }
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append(line);
                        if (z) {
                            sb.append('\n');
                        }
                    } else {
                        try {
                            break;
                        } catch (Throwable unused2) {
                        }
                    }
                }
                bufferedReader.close();
                try {
                    inputStreamReader.close();
                } catch (Throwable unused3) {
                }
                try {
                    InputStream inputStream = this.b;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    HttpURLConnection httpURLConnection2 = this.a;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                } catch (Throwable unused4) {
                }
                return sb.toString();
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Throwable unused5) {
                    }
                }
                if (inputStreamReader != null) {
                    try {
                        inputStreamReader.close();
                    } catch (Throwable unused6) {
                    }
                }
                try {
                    InputStream inputStream2 = this.b;
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    HttpURLConnection httpURLConnection3 = this.a;
                    if (httpURLConnection3 != null) {
                        httpURLConnection3.disconnect();
                        throw th;
                    }
                    throw th;
                } catch (Throwable unused7) {
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamReader = null;
        }
    }
}
