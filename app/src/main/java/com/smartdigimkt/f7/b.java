package com.smartdigimkt.f7;

import android.os.SystemClock;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.smartdigimkt.l7.d;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Map;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class b {
    private final String a = getClass().getSimpleName();
    protected String b;
    protected boolean c;
    protected long d;
    protected long e;
    protected long f;
    protected long g;
    protected long h;

    public class a extends d {
        public a() {
        }

        private void b(String str) throws Throwable {
            HttpURLConnection httpURLConnection;
            b bVar;
            b.this.d = System.currentTimeMillis();
            b.this.e = SystemClock.elapsedRealtime();
            HttpURLConnection httpURLConnection2 = null;
            try {
                try {
                    String unused = b.this.a;
                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    try {
                        httpURLConnection.setInstanceFollowRedirects(false);
                        Map<String, String> mapE = b.this.e();
                        if (mapE != null && mapE.size() > 0) {
                            for (String str2 : mapE.keySet()) {
                                httpURLConnection.addRequestProperty(str2, mapE.get(str2));
                                String unused2 = b.this.a;
                                mapE.get(str2);
                            }
                        }
                        bVar = b.this;
                    } catch (OutOfMemoryError e) {
                        e = e;
                        httpURLConnection2 = httpURLConnection;
                        System.gc();
                        String unused3 = b.this.a;
                        e.getMessage();
                        b.this.b("-10000", e.getMessage());
                        if (httpURLConnection2 == null) {
                            return;
                        } else {
                            httpURLConnection = httpURLConnection2;
                        }
                    } catch (StackOverflowError e2) {
                        e = e2;
                        httpURLConnection2 = httpURLConnection;
                        System.gc();
                        String unused4 = b.this.a;
                        e.getMessage();
                        b.this.b("-10000", e.getMessage());
                        if (httpURLConnection2 == null) {
                            return;
                        } else {
                            httpURLConnection = httpURLConnection2;
                        }
                    } catch (Error e3) {
                        e = e3;
                        httpURLConnection2 = httpURLConnection;
                        System.gc();
                        String unused5 = b.this.a;
                        e.getMessage();
                        b.this.b("-10000", e.getMessage());
                        if (httpURLConnection2 == null) {
                            return;
                        } else {
                            httpURLConnection = httpURLConnection2;
                        }
                    } catch (SocketTimeoutException e4) {
                        e = e4;
                        httpURLConnection2 = httpURLConnection;
                        b.this.b("-10000", e.getMessage());
                        String unused6 = b.this.a;
                        e.toString();
                        if (httpURLConnection2 == null) {
                            return;
                        }
                        httpURLConnection = httpURLConnection2;
                    } catch (ConnectTimeoutException e5) {
                        e = e5;
                        httpURLConnection2 = httpURLConnection;
                        b.this.b("-10000", e.getMessage());
                        if (httpURLConnection2 == null) {
                            return;
                        } else {
                            httpURLConnection = httpURLConnection2;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        httpURLConnection2 = httpURLConnection;
                        String unused7 = b.this.a;
                        e.getMessage();
                        b.this.b("-10000", e.getMessage());
                        if (httpURLConnection2 == null) {
                            return;
                        }
                        httpURLConnection = httpURLConnection2;
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection2 = httpURLConnection;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        throw th;
                    }
                } catch (OutOfMemoryError e7) {
                    e = e7;
                } catch (StackOverflowError e8) {
                    e = e8;
                } catch (Error e9) {
                    e = e9;
                } catch (SocketTimeoutException e10) {
                    e = e10;
                } catch (ConnectTimeoutException e11) {
                    e = e11;
                } catch (Exception e12) {
                    e = e12;
                }
                if (bVar.c) {
                    bVar.b("-10001", "Task had been canceled.");
                    httpURLConnection.disconnect();
                    return;
                }
                httpURLConnection.setConnectTimeout(bVar.a());
                httpURLConnection.setReadTimeout(b.this.b());
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 200) {
                    b bVar2 = b.this;
                    if (bVar2.c) {
                        bVar2.b("-10001", "Task had been canceled.");
                        httpURLConnection.disconnect();
                        return;
                    }
                    bVar2.h = httpURLConnection.getContentLength();
                    InputStream inputStream = httpURLConnection.getInputStream();
                    boolean zA = b.this.a(inputStream);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    b.this.f = System.currentTimeMillis();
                    b.this.g = SystemClock.elapsedRealtime();
                    if (zA) {
                        String unused8 = b.this.a;
                        b bVar3 = b.this;
                        String str3 = bVar3.b;
                        bVar3.d();
                    } else {
                        String unused9 = b.this.a;
                        b bVar4 = b.this;
                        String str4 = bVar4.b;
                        bVar4.b("-10000", "Save fail!");
                    }
                    httpURLConnection.disconnect();
                    return;
                }
                String unused10 = b.this.a;
                if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                    b.this.b("-10000", "Resource download fail, status code: " + responseCode + ", " + httpURLConnection.getResponseMessage() + ", url: " + str);
                    httpURLConnection.disconnect();
                    return;
                }
                b bVar5 = b.this;
                if (bVar5.c) {
                    bVar5.b("-10001", "Task had been canceled.");
                } else {
                    String headerField = httpURLConnection.getHeaderField(RtspHeaders.LOCATION);
                    if (headerField != null) {
                        if (!headerField.toLowerCase().startsWith("http")) {
                            b.this.b("-10000", "Final url is wrong:" + headerField);
                            httpURLConnection.disconnect();
                            return;
                        }
                        b(headerField);
                    }
                }
                httpURLConnection.disconnect();
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // com.smartdigimkt.l7.d
        public void d() throws Throwable {
            try {
                b(b.this.b);
            } catch (Exception e) {
                String unused = b.this.a;
                e.getMessage();
                b.this.b("-10000", e.getMessage());
            } catch (OutOfMemoryError e2) {
                e = e2;
                System.gc();
                b.this.b("-10000", e.getMessage());
            } catch (StackOverflowError e3) {
                e = e3;
                System.gc();
                b.this.b("-10000", e.getMessage());
            }
        }
    }

    public int a() {
        return 60000;
    }

    public abstract void a(d dVar);

    public abstract void a(String str, String str2);

    public abstract boolean a(InputStream inputStream);

    public int b() {
        return 60000;
    }

    public abstract void b(String str, String str2);

    public abstract void d();

    public abstract Map<String, String> e();

    public void f() {
        this.c = false;
        c();
    }

    public void g() {
        this.c = true;
    }

    private void c() {
        a(new a());
    }

    public b(String str) {
        this.b = str;
    }
}
