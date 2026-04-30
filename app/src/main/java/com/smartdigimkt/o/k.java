package com.smartdigimkt.o;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.share.internal.ShareConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class k {
    private static final String d = "SocketSpider";
    private static final byte e = 2;
    private static final byte f = 3;
    private static volatile AtomicInteger g = new AtomicInteger(1);
    private com.smartdigimkt.n1.a a;
    private String b;
    private int c = 9377;

    public com.smartdigimkt.p.a a(String str, com.smartdigimkt.x.d dVar, boolean z, boolean z2) {
        com.smartdigimkt.p.a aVar = new com.smartdigimkt.p.a();
        aVar.g = str;
        if (TextUtils.isEmpty(str)) {
            aVar.h = "request url can not null.";
            return aVar;
        }
        String strReplace = str.replace(" ", "%20");
        JSONObject jSONObjectB = b(strReplace, dVar, z, z2);
        if (jSONObjectB.length() == 0) {
            aVar.h = "request content generation failed.";
            return aVar;
        }
        if (TextUtils.isEmpty(jSONObjectB.optString(ShareConstants.MEDIA_URI))) {
            aVar.h = "request url parse error.";
            return aVar;
        }
        if (dVar != null) {
            int iH2 = dVar.h2();
            if (iH2 == 0) {
                iH2 = 9377;
            }
            this.c = iH2;
        }
        if (!TextUtils.isEmpty(this.b)) {
            return a(strReplace, jSONObjectB.toString());
        }
        aVar.h = "request url parse error.";
        return aVar;
    }

    private JSONObject b(String str, com.smartdigimkt.x.d dVar, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String host = uri.getHost();
                String path = uri.getPath();
                String encodedQuery = uri.getEncodedQuery();
                this.b = host;
                jSONObject.put(ShareConstants.MEDIA_URI, com.safedk.android.analytics.brandsafety.creatives.discoveries.d.u + host + path);
                jSONObject.put("data", encodedQuery);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!z && !z2) {
                jSONObject2.put("User-Agent", com.smartdigimkt.n8.c.w());
            }
            if (dVar != null) {
                if (z && dVar.z2() == 1) {
                    jSONObject2.put("User-Agent", com.smartdigimkt.n8.c.w());
                }
                if (z2 && dVar.O0() == 1) {
                    jSONObject2.put("User-Agent", com.smartdigimkt.n8.c.w());
                }
            } else {
                jSONObject2.put("User-Agent", com.smartdigimkt.n8.c.w());
            }
            jSONObject2.put("Accept-Encoding", com.smartdigimkt.o0.b.d);
            if (this.a.u1() && !TextUtils.isEmpty(str)) {
                jSONObject2.put("referer", str);
            }
            jSONObject.put(com.smartdigimkt.x.g.B, jSONObject2);
        } catch (Throwable th2) {
            th2.getMessage();
        }
        return jSONObject;
    }

    public k() {
        com.smartdigimkt.n1.a aVarC = com.smartdigimkt.n1.b.b().c(com.smartdigimkt.u.a.f().a());
        this.a = aVarC;
        if (aVarC == null) {
            this.a = com.smartdigimkt.n1.b.b().a();
        }
    }

    private com.smartdigimkt.p.a a(String str, String str2) {
        OutputStream outputStream;
        String str3;
        com.smartdigimkt.p.a aVar = new com.smartdigimkt.p.a();
        Socket socket = null;
        OutputStream outputStream2 = null;
        try {
            Socket socket2 = new Socket(this.b, this.c);
            try {
                socket2.setSoTimeout(15000);
                outputStream2 = socket2.getOutputStream();
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[8]);
                ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                byteBufferWrap.order(byteOrder);
                byteBufferWrap.put((byte) 2);
                byteBufferWrap.put((byte) 3);
                byteBufferWrap.putShort((short) g.getAndIncrement());
                if (TextUtils.isEmpty(str2)) {
                    byteBufferWrap.putInt(0);
                    outputStream2.write(byteBufferWrap.array());
                } else {
                    byte[] bArrA = a(str2);
                    byteBufferWrap.putInt(bArrA.length);
                    outputStream2.write(byteBufferWrap.array());
                    outputStream2.write(bArrA);
                }
                outputStream2.flush();
                Arrays.toString(byteBufferWrap.array());
                InputStream inputStream = socket2.getInputStream();
                byte[] bArr = new byte[8];
                inputStream.read(bArr, 0, 8);
                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr);
                byteBufferWrap2.order(byteOrder);
                int i = byteBufferWrap2.getInt(4);
                byte b = bArr[1];
                boolean z = b == 3;
                boolean z2 = b == 2;
                Arrays.toString(bArr);
                byte[] bArr2 = new byte[i];
                new DataInputStream(socket2.getInputStream()).readFully(bArr2);
                boolean z3 = z;
                z3 = z;
                if (!z && i > 2) {
                    z3 = z;
                    if (((bArr2[0] << 8) | (bArr2[1] & 255)) == 8075) {
                        z3 = true;
                    }
                }
                if (z2 && i == 0) {
                    aVar.f = 200;
                    aVar.g = str;
                    aVar.e = 0;
                    try {
                        socket2.close();
                        outputStream2.close();
                        return aVar;
                    } catch (Exception e2) {
                        e2.getMessage();
                    }
                } else if (i < 1) {
                    aVar.f = 200;
                    aVar.g = str;
                    aVar.e = 0;
                    try {
                        socket2.close();
                        outputStream2.close();
                        return aVar;
                    } catch (Exception e3) {
                        e3.getMessage();
                    }
                } else {
                    try {
                        if (z3) {
                            str3 = a(bArr2);
                        } else {
                            str3 = new String(bArr2);
                        }
                    } catch (Throwable th) {
                        th.getMessage();
                        aVar.h = th.getMessage();
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        aVar.f = 200;
                        aVar.g = str;
                        aVar.e = 0;
                        try {
                            JSONObject jSONObjectOptJSONObject = new JSONObject(str3).optJSONObject("data");
                            if (jSONObjectOptJSONObject != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("location");
                                if (!TextUtils.isEmpty(strOptString)) {
                                    aVar.f = 302;
                                    aVar.a = strOptString;
                                }
                            }
                        } catch (Throwable th2) {
                            th2.getMessage();
                        }
                        try {
                            socket2.close();
                            outputStream2.close();
                        } catch (Exception e4) {
                            e4.getMessage();
                        }
                    } else {
                        inputStream.close();
                        try {
                            socket2.close();
                            outputStream2.close();
                        } catch (Exception e5) {
                            e5.getMessage();
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                outputStream = outputStream2;
                socket = socket2;
                try {
                    th.getMessage();
                    aVar.h = th.getMessage();
                } finally {
                    if (socket != null) {
                        try {
                            socket.close();
                            if (outputStream != null) {
                                outputStream.close();
                            }
                        } catch (Exception e6) {
                            e6.getMessage();
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            outputStream = null;
        }
        return aVar;
    }

    public byte[] a(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(str.getBytes());
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public String a(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
        byte[] bArr2 = new byte[1024];
        while (true) {
            int i = gZIPInputStream.read(bArr2, 0, 1024);
            if (i > 0) {
                byteArrayOutputStream.write(bArr2, 0, i);
            } else {
                gZIPInputStream.close();
                byteArrayInputStream.close();
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toString();
            }
        }
    }
}
