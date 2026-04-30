package com.inmobi.media;

import android.content.Context;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.inmobi.media.A7;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class A7 {
    public final String a;
    public final int b;
    public final int c;
    public final long d;
    public final InterfaceC2513z5 e;
    public final String f = A7.class.getSimpleName();
    public N9 g;

    public final void a() {
        String str = this.a;
        if (str == null) {
            InterfaceC2513z5 interfaceC2513z5 = this.e;
            if (interfaceC2513z5 != null) {
                String TAG = this.f;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).b(TAG, "MRAID Js Url provided is invalid.");
                return;
            }
            return;
        }
        N9 n9 = new N9(str, this.e);
        n9.t = false;
        n9.u = false;
        n9.x = false;
        this.g = n9;
        ((ScheduledThreadPoolExecutor) AbstractC2512z4.b.getValue()).submit(new Runnable() { // from class: i丨l.丨IL1i丨LI
            @Override // java.lang.Runnable
            public final void run() {
                A7.a(this.f16477ill);
            }
        });
    }

    public A7(String str, int i, int i2, long j, InterfaceC2513z5 interfaceC2513z5) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = interfaceC2513z5;
    }

    public static final void a(A7 this$0) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        N9 mRequest = this$0.g;
        Context contextD = Uc.d();
        if (contextD != null) {
            if ((System.currentTimeMillis() / ((long) 1000)) - new Sa(contextD, "mraid_js_store").b() <= this$0.d || mRequest == null) {
                return;
            }
            int i = 0;
            while (i <= this$0.b) {
                InterfaceC2513z5 interfaceC2513z5 = this$0.e;
                if (interfaceC2513z5 != null) {
                    String TAG = this$0.f;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z5).a(TAG, "Attempting to get MRAID Js.");
                }
                Intrinsics.checkNotNullParameter(mRequest, "mRequest");
                P9 p9B = mRequest.b();
                Context contextD2 = Uc.d();
                if (p9B.b()) {
                    InterfaceC2513z5 interfaceC2513z52 = this$0.e;
                    if (interfaceC2513z52 != null) {
                        String TAG2 = this$0.f;
                        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                        ((A5) interfaceC2513z52).b(TAG2, "Getting MRAID Js from server failed.");
                    }
                    i++;
                    if (i > this$0.b) {
                        return;
                    }
                    try {
                        Thread.sleep(this$0.c * 1000);
                    } catch (InterruptedException e) {
                        InterfaceC2513z5 interfaceC2513z53 = this$0.e;
                        if (interfaceC2513z53 != null) {
                            String TAG3 = this$0.f;
                            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                            ((A5) interfaceC2513z53).a(TAG3, "MRAID Js client interrupted while sleeping.", e);
                        }
                    }
                } else if (contextD2 != null) {
                    Sa sa = new Sa(contextD2, "mraid_js_store");
                    Map map = p9B.f;
                    String strA = null;
                    List list = map != null ? (List) map.get(RtspHeaders.CONTENT_ENCODING) : null;
                    if (Intrinsics.areEqual(list != null ? (String) list.get(0) : null, com.smartdigimkt.o0.b.d)) {
                        InterfaceC2513z5 interfaceC2513z54 = this$0.e;
                        if (interfaceC2513z54 != null) {
                            String TAG4 = this$0.f;
                            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
                            ((A5) interfaceC2513z54).a(TAG4, "Response is GZIP-compressed, uncompressing it");
                        }
                        boolean z = T9.a;
                        byte[] bArr2 = p9B.b;
                        if (bArr2 != null && bArr2.length != 0) {
                            Intrinsics.checkNotNull(bArr2);
                            bArr = new byte[bArr2.length];
                            byte[] bArr3 = p9B.b;
                            Intrinsics.checkNotNull(bArr3);
                            System.arraycopy(bArr3, 0, bArr, 0, bArr3.length);
                        } else {
                            bArr = new byte[0];
                        }
                        byte[] bArrA = T9.a(bArr);
                        if (bArrA != null) {
                            try {
                                String str = new String(bArrA, Charsets.UTF_8);
                                InterfaceC2513z5 interfaceC2513z55 = this$0.e;
                                if (interfaceC2513z55 != null) {
                                    String TAG5 = this$0.f;
                                    Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
                                    ((A5) interfaceC2513z55).a(TAG5, "Getting MRAID Js from server succeeded.");
                                }
                                strA = str;
                            } catch (UnsupportedEncodingException e2) {
                                InterfaceC2513z5 interfaceC2513z56 = this$0.e;
                                if (interfaceC2513z56 != null) {
                                    String str2 = this$0.f;
                                    StringBuilder sbA = H6.a(str2, "TAG", "Failed to get MRAID JS \n");
                                    sbA.append(e2.getMessage());
                                    ((A5) interfaceC2513z56).b(str2, sbA.toString());
                                }
                            }
                        }
                    } else {
                        InterfaceC2513z5 interfaceC2513z57 = this$0.e;
                        if (interfaceC2513z57 != null) {
                            String TAG6 = this$0.f;
                            Intrinsics.checkNotNullExpressionValue(TAG6, "TAG");
                            ((A5) interfaceC2513z57).a(TAG6, "Getting MRAID Js from server succeeded.");
                        }
                        strA = p9B.a();
                    }
                    if (strA != null) {
                        sa.b("mraid_js_string", strA);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
