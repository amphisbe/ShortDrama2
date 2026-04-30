package com.smartdigimkt.y3;

import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.ts.TsExtractor;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.smartdigimkt.v0.p;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class a {
    public static final int a = 16;
    public static final int b = 10;
    private static final int c = 256;
    private static final int d = 1536;
    private static final int[] e = {1, 2, 3, 6};
    private static final int[] f = {48000, 44100, 32000};
    private static final int[] g = {24000, 22050, 16000};
    private static final int[] h = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] i = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, RendererCapabilities.DECODER_SUPPORT_MASK, p.e.a, 512, 576, 640};
    private static final int[] j = {69, 87, 104, 121, TsExtractor.TS_STREAM_TYPE_DTS_UHD, 174, 208, 243, com.smartdigimkt.b0.a.W0, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static final class b {
        public static final int g = -1;
        public static final int h = 0;
        public static final int i = 1;
        public static final int j = 2;
        public final String a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        /* JADX INFO: renamed from: com.smartdigimkt.y3.a$b$a, reason: collision with other inner class name */
        @Retention(RetentionPolicy.SOURCE)
        public @interface InterfaceC0911a {
        }

        private b(String str, int i2, int i3, int i4, int i5, int i6) {
            this.a = str;
            this.b = i2;
            this.d = i3;
            this.c = i4;
            this.e = i5;
            this.f = i6;
        }
    }

    public static int a() {
        return d;
    }

    public static com.smartdigimkt.w3.m b(com.smartdigimkt.p4.s sVar, String str, String str2, com.smartdigimkt.a4.e eVar) {
        sVar.f(2);
        int i2 = f[(sVar.x() & 192) >> 6];
        int iX = sVar.x();
        int i3 = h[(iX & 14) >> 1];
        if ((iX & 1) != 0) {
            i3++;
        }
        if (((sVar.x() & 30) >> 1) > 0 && (2 & sVar.x()) != 0) {
            i3 += 2;
        }
        return com.smartdigimkt.w3.m.a(str, (sVar.a() <= 0 || (sVar.x() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc", null, -1, -1, i3, i2, null, eVar, 0, str2);
    }

    public static com.smartdigimkt.w3.m a(com.smartdigimkt.p4.s sVar, String str, String str2, com.smartdigimkt.a4.e eVar) {
        int i2 = f[(sVar.x() & 192) >> 6];
        int iX = sVar.x();
        int i3 = h[(iX & 56) >> 3];
        if ((iX & 4) != 0) {
            i3++;
        }
        return com.smartdigimkt.w3.m.a(str, "audio/ac3", null, -1, -1, i3, i2, null, eVar, 0, str2);
    }

    private a() {
    }

    public static b a(com.smartdigimkt.p4.r rVar) {
        int iA;
        int i2;
        int i3;
        String str;
        int i4;
        int iA2;
        int i5;
        int i6;
        int iE = rVar.e();
        rVar.c(40);
        boolean z = rVar.a(5) == 16;
        rVar.b(iE);
        int i7 = -1;
        if (z) {
            rVar.c(16);
            int iA3 = rVar.a(2);
            if (iA3 == 0) {
                i7 = 0;
            } else if (iA3 == 1) {
                i7 = 1;
            } else if (iA3 == 2) {
                i7 = 2;
            }
            rVar.c(3);
            iA = (rVar.a(11) + 1) * 2;
            int iA4 = rVar.a(2);
            if (iA4 == 3) {
                i5 = 6;
                i2 = g[rVar.a(2)];
                iA2 = 3;
            } else {
                iA2 = rVar.a(2);
                i5 = e[iA2];
                i2 = f[iA4];
            }
            i4 = i5 * 256;
            int iA5 = rVar.a(3);
            boolean zF = rVar.f();
            i3 = h[iA5] + (zF ? 1 : 0);
            rVar.c(10);
            if (rVar.f()) {
                rVar.c(8);
            }
            if (iA5 == 0) {
                rVar.c(5);
                if (rVar.f()) {
                    rVar.c(8);
                }
            }
            if (i7 == 1 && rVar.f()) {
                rVar.c(16);
            }
            if (rVar.f()) {
                if (iA5 > 2) {
                    rVar.c(2);
                }
                if ((iA5 & 1) != 0 && iA5 > 2) {
                    rVar.c(6);
                }
                if ((iA5 & 4) != 0) {
                    rVar.c(6);
                }
                if (zF && rVar.f()) {
                    rVar.c(5);
                }
                if (i7 == 0) {
                    if (rVar.f()) {
                        rVar.c(6);
                    }
                    if (iA5 == 0 && rVar.f()) {
                        rVar.c(6);
                    }
                    if (rVar.f()) {
                        rVar.c(6);
                    }
                    int iA6 = rVar.a(2);
                    if (iA6 == 1) {
                        rVar.c(5);
                    } else if (iA6 == 2) {
                        rVar.c(12);
                    } else if (iA6 == 3) {
                        int iA7 = rVar.a(5);
                        if (rVar.f()) {
                            rVar.c(5);
                            if (rVar.f()) {
                                rVar.c(4);
                            }
                            if (rVar.f()) {
                                rVar.c(4);
                            }
                            if (rVar.f()) {
                                rVar.c(4);
                            }
                            if (rVar.f()) {
                                rVar.c(4);
                            }
                            if (rVar.f()) {
                                rVar.c(4);
                            }
                            if (rVar.f()) {
                                rVar.c(4);
                            }
                            if (rVar.f()) {
                                rVar.c(4);
                            }
                            if (rVar.f()) {
                                if (rVar.f()) {
                                    rVar.c(4);
                                }
                                if (rVar.f()) {
                                    rVar.c(4);
                                }
                            }
                        }
                        if (rVar.f()) {
                            rVar.c(5);
                            if (rVar.f()) {
                                rVar.c(7);
                                if (rVar.f()) {
                                    rVar.c(8);
                                }
                            }
                        }
                        rVar.c((iA7 + 2) * 8);
                        rVar.c();
                    }
                    if (iA5 < 2) {
                        if (rVar.f()) {
                            rVar.c(14);
                        }
                        if (iA5 == 0 && rVar.f()) {
                            rVar.c(14);
                        }
                    }
                    if (rVar.f()) {
                        if (iA2 == 0) {
                            rVar.c(5);
                        } else {
                            for (int i8 = 0; i8 < i5; i8++) {
                                if (rVar.f()) {
                                    rVar.c(5);
                                }
                            }
                        }
                    }
                }
            }
            if (rVar.f()) {
                rVar.c(5);
                if (iA5 == 2) {
                    rVar.c(4);
                }
                if (iA5 >= 6) {
                    rVar.c(2);
                }
                if (rVar.f()) {
                    rVar.c(8);
                }
                if (iA5 == 0 && rVar.f()) {
                    rVar.c(8);
                }
                i6 = 3;
                if (iA4 < 3) {
                    rVar.g();
                }
            } else {
                i6 = 3;
            }
            if (i7 == 0 && iA2 != i6) {
                rVar.g();
            }
            if (i7 == 2 && (iA2 == i6 || rVar.f())) {
                rVar.c(6);
            }
            if (rVar.f() && rVar.a(6) == 1 && rVar.a(8) == 1) {
                str = "audio/eac3-joc";
            } else {
                str = "audio/eac3";
            }
        } else {
            rVar.c(32);
            int iA8 = rVar.a(2);
            iA = a(iA8, rVar.a(6));
            rVar.c(8);
            int iA9 = rVar.a(3);
            if ((iA9 & 1) != 0 && iA9 != 1) {
                rVar.c(2);
            }
            if ((iA9 & 4) != 0) {
                rVar.c(2);
            }
            if (iA9 == 2) {
                rVar.c(2);
            }
            i2 = f[iA8];
            i3 = h[iA9] + (rVar.f() ? 1 : 0);
            str = "audio/ac3";
            i4 = d;
        }
        return new b(str, i7, i3, i2, iA, i4);
    }

    public static int b(ByteBuffer byteBuffer) {
        return (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? e[(byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4] : 6) * 256;
    }

    public static int b(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b2 = bArr[7];
            if ((b2 & 254) == 186) {
                return 40 << ((bArr[(b2 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }

    public static int a(byte[] bArr) {
        if (bArr.length < 5) {
            return -1;
        }
        byte b2 = bArr[4];
        return a((b2 & 192) >> 6, b2 & 63);
    }

    public static int a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i2 = iPosition; i2 <= iLimit; i2++) {
            if ((byteBuffer.getInt(i2 + 4) & (-16777217)) == -1167101192) {
                return i2 - iPosition;
            }
        }
        return -1;
    }

    public static int a(ByteBuffer byteBuffer, int i2) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i2) + ((byteBuffer.get((byteBuffer.position() + i2) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    private static int a(int i2, int i3) {
        int i4 = i3 / 2;
        if (i2 < 0) {
            return -1;
        }
        int[] iArr = f;
        if (i2 >= iArr.length || i3 < 0) {
            return -1;
        }
        int[] iArr2 = j;
        if (i4 >= iArr2.length) {
            return -1;
        }
        int i5 = iArr[i2];
        if (i5 == 44100) {
            return (iArr2[i4] + (i3 % 2)) * 2;
        }
        int i6 = i[i4];
        return i5 == 32000 ? i6 * 6 : i6 * 4;
    }
}
