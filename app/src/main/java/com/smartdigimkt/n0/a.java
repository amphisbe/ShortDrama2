package com.smartdigimkt.n0;

import android.os.SystemClock;
import com.smartdigimkt.h0.h;
import com.smartdigimkt.h0.j;
import com.smartdigimkt.h0.m;
import java.io.IOException;
import java.net.ConnectException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import javax.net.ssl.SSLProtocolException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class a implements h {
    private static final String c = "a";
    private static final int d = 3000;
    private com.smartdigimkt.m0.a a;
    private com.smartdigimkt.h0.c b;

    @Override // com.smartdigimkt.h0.h
    public c a(j<?> jVar) throws com.smartdigimkt.i0.a {
        byte[] bArrA;
        b bVar;
        int iC;
        String str;
        String str2;
        String str3;
        String str4;
        char c2;
        byte[] bArr;
        b bVarA;
        if (jVar == null) {
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m mVarK = jVar.k();
        String str5 = "MalformedURLException ex= ";
        char c3 = '\t';
        String str6 = "UnknownHostException ex= ";
        char c4 = 15;
        int i = 399;
        if (mVarK == null || mVarK.f() <= 0) {
            if (jVar.p()) {
                jVar.a("perform-discard-cancelled");
                this.b.b(jVar);
                throw new com.smartdigimkt.i0.a(-2, null);
            }
            try {
                try {
                    jVar.q();
                    b bVarA2 = this.a.a(jVar);
                    try {
                        iC = bVarA2.c();
                        bArrA = jVar.a(bVarA2, this.b);
                        try {
                            bVar = bVarA2;
                        } catch (IOException e) {
                            e = e;
                            bVar = bVarA2;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        bVar = bVarA2;
                        bArrA = null;
                    }
                } catch (ConnectException e3) {
                    a("ConnectException ex= " + e3.getMessage(), SystemClock.elapsedRealtime() - jElapsedRealtime, jVar);
                    throw new com.smartdigimkt.i0.a(12, null);
                } catch (MalformedURLException e4) {
                    a("MalformedURLException ex= " + e4.getMessage(), SystemClock.elapsedRealtime() - jElapsedRealtime, jVar);
                    throw new com.smartdigimkt.i0.a(4, null);
                } catch (SocketTimeoutException e5) {
                    a("SocketTimeoutException ex= " + e5.getMessage(), SystemClock.elapsedRealtime() - jElapsedRealtime, jVar);
                    throw new com.smartdigimkt.i0.a(10, null);
                } catch (UnknownHostException e6) {
                    a("UnknownHostException ex= " + e6.getMessage(), SystemClock.elapsedRealtime() - jElapsedRealtime, jVar);
                    throw new com.smartdigimkt.i0.a(9, null);
                } catch (SSLProtocolException e7) {
                    a("SSLProtocolException ex= " + e7.getMessage(), SystemClock.elapsedRealtime() - jElapsedRealtime, jVar);
                    throw new com.smartdigimkt.i0.a(11, null);
                } catch (ConnectTimeoutException e8) {
                    a("ConnectTimeoutException ex= " + e8.getMessage(), SystemClock.elapsedRealtime() - jElapsedRealtime, jVar);
                    throw new com.smartdigimkt.i0.a(3, null);
                }
            } catch (IOException e9) {
                e = e9;
                bArrA = null;
                bVar = null;
            }
            try {
                a(SystemClock.elapsedRealtime() - jElapsedRealtime, jVar, bArrA, iC);
                if (iC < 200 || iC > 399) {
                    throw new IOException();
                }
                return new c(iC, bArrA, bVar.b());
            } catch (IOException e10) {
                e = e10;
                a("IOException ex= " + e.getMessage(), SystemClock.elapsedRealtime() - jElapsedRealtime, jVar);
                if (bVar == null) {
                    throw new com.smartdigimkt.i0.a(14, null);
                }
                int iC2 = bVar.c();
                if (bArrA == null) {
                    throw new com.smartdigimkt.i0.a(15, null);
                }
                c cVar = new c(iC2, bArrA, bVar.b());
                if (iC2 >= 400 && iC2 <= 499) {
                    throw new com.smartdigimkt.i0.a(6, cVar);
                }
                if (iC2 < 500 || iC2 > 599) {
                    throw new com.smartdigimkt.i0.a(2, cVar);
                }
                throw new com.smartdigimkt.i0.a(7, cVar);
            }
        }
        while (!jVar.p()) {
            try {
                try {
                    jVar.q();
                    try {
                        bVarA = this.a.a(jVar);
                        try {
                            int iC3 = bVarA.c();
                            byte[] bArrA2 = jVar.a(bVarA, this.b);
                            try {
                                str3 = str5;
                                str4 = str6;
                                bArr = bArrA2;
                                try {
                                    a(SystemClock.elapsedRealtime() - jElapsedRealtime, jVar, bArr, iC3);
                                    if (iC3 < 200 || iC3 > i) {
                                        throw new IOException();
                                    }
                                    return new c(iC3, bArr, bVarA.b());
                                } catch (ConnectException e11) {
                                    e = e11;
                                    str = str3;
                                    str2 = str4;
                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                    a("ConnectException ex= " + e.getMessage(), jElapsedRealtime2, jVar);
                                    a(jVar, new com.smartdigimkt.i0.a(12, null), jElapsedRealtime2);
                                    str5 = str;
                                    str6 = str2;
                                    c3 = '\t';
                                    c4 = 15;
                                    i = 399;
                                } catch (MalformedURLException e12) {
                                    e = e12;
                                    str2 = str4;
                                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                    StringBuilder sb = new StringBuilder();
                                    str = str3;
                                    sb.append(str);
                                    sb.append(e.getMessage());
                                    a(sb.toString(), jElapsedRealtime3, jVar);
                                    a(jVar, new com.smartdigimkt.i0.a(4, null), jElapsedRealtime3);
                                    str5 = str;
                                    str6 = str2;
                                    c3 = '\t';
                                    c4 = 15;
                                    i = 399;
                                } catch (SocketTimeoutException e13) {
                                    e = e13;
                                    str = str3;
                                    str2 = str4;
                                    long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                    a("SocketTimeoutException ex= " + e.getMessage(), jElapsedRealtime4, jVar);
                                    a(jVar, new com.smartdigimkt.i0.a(10, null), jElapsedRealtime4);
                                    str5 = str;
                                    str6 = str2;
                                    c3 = '\t';
                                    c4 = 15;
                                    i = 399;
                                } catch (UnknownHostException e14) {
                                    e = e14;
                                    c2 = 15;
                                    long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                    StringBuilder sb2 = new StringBuilder();
                                    String str7 = str4;
                                    sb2.append(str7);
                                    sb2.append(e.getMessage());
                                    a(sb2.toString(), jElapsedRealtime5, jVar);
                                    a(jVar, new com.smartdigimkt.i0.a(9, null), jElapsedRealtime5);
                                    c3 = '\t';
                                    c4 = c2;
                                    str6 = str7;
                                    str5 = str3;
                                    i = 399;
                                } catch (SSLProtocolException e15) {
                                    e = e15;
                                    str = str3;
                                    str2 = str4;
                                    long jElapsedRealtime6 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                    a("SSLProtocolException ex= " + e.getMessage(), jElapsedRealtime6, jVar);
                                    a(jVar, new com.smartdigimkt.i0.a(11, null), jElapsedRealtime6);
                                    str5 = str;
                                    str6 = str2;
                                    c3 = '\t';
                                    c4 = 15;
                                    i = 399;
                                } catch (ConnectTimeoutException e16) {
                                    e = e16;
                                    str = str3;
                                    str2 = str4;
                                    long jElapsedRealtime7 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                    a("ConnectTimeoutException ex= " + e.getMessage(), jElapsedRealtime7, jVar);
                                    a(jVar, new com.smartdigimkt.i0.a(3, null), jElapsedRealtime7);
                                    str5 = str;
                                    str6 = str2;
                                    c3 = '\t';
                                    c4 = 15;
                                    i = 399;
                                } catch (IOException e17) {
                                    e = e17;
                                    long jElapsedRealtime8 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                    a("IOException ex= " + e.getMessage(), jElapsedRealtime8, jVar);
                                    if (bVarA == null) {
                                        a(jVar, new com.smartdigimkt.i0.a(14, null), jElapsedRealtime8);
                                        str5 = str3;
                                        str6 = str4;
                                        c3 = '\t';
                                        c4 = 15;
                                    } else {
                                        int iC4 = bVarA.c();
                                        if (bArr != null) {
                                            c cVar2 = new c(iC4, bArr, bVarA.b());
                                            if (iC4 >= 400 && iC4 <= 499) {
                                                a(jVar, new com.smartdigimkt.i0.a(6, null), jElapsedRealtime8);
                                            } else {
                                                if (iC4 >= 500 && iC4 <= 599) {
                                                    throw new com.smartdigimkt.i0.a(7, cVar2);
                                                }
                                                a(jVar, new com.smartdigimkt.i0.a(2, null), jElapsedRealtime8);
                                            }
                                            str5 = str3;
                                            str6 = str4;
                                            c3 = '\t';
                                            c4 = 15;
                                            i = 399;
                                        } else {
                                            a(jVar, new com.smartdigimkt.i0.a(15, null), jElapsedRealtime8);
                                            c4 = 15;
                                            str5 = str3;
                                            str6 = str4;
                                            c3 = '\t';
                                            i = 399;
                                        }
                                    }
                                }
                            } catch (IOException e18) {
                                e = e18;
                                str3 = str5;
                                str4 = str6;
                                bArr = bArrA2;
                            }
                        } catch (IOException e19) {
                            e = e19;
                            str3 = str5;
                            str4 = str6;
                            bArr = null;
                        }
                    } catch (ConnectException e20) {
                        e = e20;
                        str3 = str5;
                        str4 = str6;
                    } catch (MalformedURLException e21) {
                        e = e21;
                        str3 = str5;
                        str4 = str6;
                    } catch (SocketTimeoutException e22) {
                        e = e22;
                        str3 = str5;
                        str4 = str6;
                    } catch (UnknownHostException e23) {
                        e = e23;
                        str3 = str5;
                        str4 = str6;
                    } catch (SSLProtocolException e24) {
                        e = e24;
                        str3 = str5;
                        str4 = str6;
                    } catch (ConnectTimeoutException e25) {
                        e = e25;
                        str3 = str5;
                        str4 = str6;
                    }
                } catch (ConnectException e26) {
                    e = e26;
                    str = str5;
                    str2 = str6;
                } catch (MalformedURLException e27) {
                    e = e27;
                    str3 = str5;
                    str2 = str6;
                } catch (SocketTimeoutException e28) {
                    e = e28;
                    str = str5;
                    str2 = str6;
                } catch (UnknownHostException e29) {
                    e = e29;
                    str3 = str5;
                    str4 = str6;
                    c2 = c4;
                } catch (SSLProtocolException e30) {
                    e = e30;
                    str = str5;
                    str2 = str6;
                } catch (ConnectTimeoutException e31) {
                    e = e31;
                    str = str5;
                    str2 = str6;
                }
            } catch (IOException e32) {
                e = e32;
                str3 = str5;
                str4 = str6;
                bArr = null;
                bVarA = null;
            }
        }
        jVar.a("perform-discard-cancelled");
        this.b.b(jVar);
        throw new com.smartdigimkt.i0.a(-2, null);
    }

    public a(com.smartdigimkt.m0.a aVar, com.smartdigimkt.h0.c cVar) {
        this.a = aVar;
        this.b = cVar;
    }

    private void a(long j, j<?> jVar, byte[] bArr, int i) {
        if (com.smartdigimkt.b.b.a) {
            Object objValueOf = AbstractJsonLexerKt.NULL;
            try {
                if (j > 3000) {
                    String strO = jVar.o();
                    Integer numValueOf = Integer.valueOf(jVar.i());
                    Long lValueOf = Long.valueOf(j);
                    if (bArr != null) {
                        objValueOf = Integer.valueOf(bArr.length);
                    }
                    String.format("Slow HTTP response for request=<%s> [method=%s] [lifetime=%d], [size=%s], [statusCode=%d], [retryCount=%s]", strO, numValueOf, lValueOf, objValueOf, Integer.valueOf(i), Integer.valueOf(jVar.k().h()));
                    return;
                }
                String strO2 = jVar.o();
                Integer numValueOf2 = Integer.valueOf(jVar.i());
                Long lValueOf2 = Long.valueOf(j);
                if (bArr != null) {
                    objValueOf = Integer.valueOf(bArr.length);
                }
                String.format("Normal HTTP response for request=<%s> [method=%s] [lifetime=%d], [size=%s], [statusCode=%d], [retryCount=%s]", strO2, numValueOf2, lValueOf2, objValueOf, Integer.valueOf(i), Integer.valueOf(jVar.k().h()));
            } catch (Exception unused) {
            }
        }
    }

    private void a(String str, long j, j<?> jVar) {
        if (com.smartdigimkt.b.b.a) {
            try {
                URL url = new URL(jVar.o());
                String str2 = url.getHost() + url.getPath();
                Long lValueOf = Long.valueOf(j);
                if (str == null) {
                    str = AbstractJsonLexerKt.NULL;
                }
                String.format("HTTP exception for request=<%s> [lifetime=%d], [exception=%s], [retryCount=%s-%s]", str2, lValueOf, str, Integer.valueOf(jVar.k().h()), Integer.valueOf(jVar.k().f()));
            } catch (Exception unused) {
            }
        }
    }

    private void a(j<?> jVar, com.smartdigimkt.i0.a aVar, long j) throws com.smartdigimkt.i0.a {
        if (jVar != null && aVar != null) {
            try {
                m mVarK = jVar.k();
                if (mVarK != null) {
                    long jB = mVarK.b();
                    if (mVarK.a(aVar) && j < jB) {
                        this.b.e(jVar);
                        return;
                    }
                    throw aVar;
                }
                throw aVar;
            } catch (Exception unused) {
                throw aVar;
            }
        }
        throw new com.smartdigimkt.i0.a(4, null);
    }
}
