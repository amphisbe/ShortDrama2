package com.inmobi.media;

import android.content.Context;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.AbstractC2247ia;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: com.inmobi.media.ia, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class AbstractC2247ia {
    public static final void a(AdConfig.OmidConfig omidConfig, int i, N9 mRequest, int i2) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(omidConfig, "$omidConfig");
        Intrinsics.checkNotNullParameter(mRequest, "$mNetworkRequest");
        Context contextD = Uc.d();
        if (contextD == null) {
            return;
        }
        if ((System.currentTimeMillis() / ((long) 1000)) - new Sa(contextD, "omid_js_store").b() > omidConfig.getExpiry()) {
            int i3 = 0;
            while (i3 <= i) {
                Intrinsics.checkNotNullExpressionValue("ia", "TAG");
                Intrinsics.checkNotNullParameter(mRequest, "mRequest");
                P9 p9B = mRequest.b();
                Context contextD2 = Uc.d();
                if (p9B.b()) {
                    Intrinsics.checkNotNullExpressionValue("ia", "TAG");
                    i3++;
                    if (i3 > i) {
                        return;
                    } else {
                        try {
                            Thread.sleep(((long) i2) * 1000);
                        } catch (InterruptedException unused) {
                        }
                    }
                } else if (contextD2 != null) {
                    Sa sa = new Sa(contextD2, "omid_js_store");
                    Map map = p9B.f;
                    String strA = null;
                    List list = map != null ? (List) map.get(RtspHeaders.CONTENT_ENCODING) : null;
                    if (Intrinsics.areEqual(list != null ? (String) list.get(0) : null, com.smartdigimkt.o0.b.d)) {
                        Intrinsics.checkNotNullExpressionValue("ia", "TAG");
                        boolean z = T9.a;
                        byte[] bArr2 = p9B.b;
                        if (bArr2 == null || bArr2.length == 0) {
                            bArr = new byte[0];
                        } else {
                            Intrinsics.checkNotNull(bArr2);
                            bArr = new byte[bArr2.length];
                            byte[] bArr3 = p9B.b;
                            Intrinsics.checkNotNull(bArr3);
                            System.arraycopy(bArr3, 0, bArr, 0, bArr3.length);
                        }
                        byte[] bArrA = T9.a(bArr);
                        if (bArrA != null) {
                            try {
                                String str = new String(bArrA, Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue("ia", "TAG");
                                strA = str;
                            } catch (UnsupportedEncodingException unused2) {
                                Intrinsics.checkNotNullExpressionValue("ia", "TAG");
                            }
                        }
                    } else {
                        Intrinsics.checkNotNullExpressionValue("ia", "TAG");
                        strA = p9B.a();
                    }
                    if (strA != null) {
                        sa.b("omid_js_string", strA);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static void a(final AdConfig.OmidConfig omidConfig) {
        Intrinsics.checkNotNullParameter(omidConfig, "omidConfig");
        String url = omidConfig.getUrl();
        final int maxRetries = omidConfig.getMaxRetries();
        final int retryInterval = omidConfig.getRetryInterval();
        if (url == null) {
            Intrinsics.checkNotNullExpressionValue("ia", "TAG");
            return;
        }
        final N9 n9 = new N9(url, null);
        n9.x = false;
        n9.t = false;
        n9.u = false;
        ((ScheduledThreadPoolExecutor) AbstractC2512z4.b.getValue()).submit(new Runnable() { // from class: i丨l.li丨丨lIL丨
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2247ia.a(omidConfig, maxRetries, n9, retryInterval);
            }
        });
    }
}
