package com.bytedance.sdk.openadsdk.mediation.Rct.LQ;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.ED;
import com.bytedance.sdk.openadsdk.mediation.Is.fw;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class cHk {
    private static gb gb;
    private static gb pFY;

    public static class gb {
        private final long Czi;
        private final int Ofk;
        public long ax;
        private final String cHk;
        public long gb;
        public long pFY;
        private volatile boolean jK = false;
        private int LQ = 0;
        private final long id = System.currentTimeMillis();
        private final Handler gq = new Handler(Looper.getMainLooper());

        public static /* synthetic */ int pFY(gb gbVar) {
            int i = gbVar.LQ;
            gbVar.LQ = i + 1;
            return i;
        }

        public gb(String str, long j, int i) {
            this.cHk = str;
            this.Czi = j;
            this.Ofk = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void gb() {
            this.gq.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.LQ.cHk.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    cHk.pFY(fw.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()));
                    gb.pFY(gb.this);
                    if (gb.this.LQ >= 5 || cHk.pFY()) {
                        gb.this.gb(1);
                        return;
                    }
                    jK.gb(PAGMUserInfoForSegment.TAG, "-==-Repeat eventype:" + gb.this.cHk + ", the number of retries:" + gb.this.LQ);
                    gb.this.gb();
                }
            }, 500L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public synchronized void gb(int r13) {
            /*
                r12 = this;
                monitor-enter(r12)
                android.os.Handler r0 = r12.gq     // Catch: java.lang.Throwable -> L3e
                r1 = 0
                r0.removeCallbacksAndMessages(r1)     // Catch: java.lang.Throwable -> L3e
                boolean r0 = r12.jK     // Catch: java.lang.Throwable -> L3e
                if (r0 == 0) goto Ld
                monitor-exit(r12)
                return
            Ld:
                r0 = 1
                r12.jK = r0     // Catch: java.lang.Throwable -> L3e
                if (r13 != r0) goto L41
                java.lang.String r13 = "PAGMediationSDK"
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = "--==-- final report: eventType:"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = r12.cHk     // Catch: java.lang.Throwable -> L3e
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = ", number of retries: "
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                int r2 = r12.LQ     // Catch: java.lang.Throwable -> L3e
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = ", did: "
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = com.bytedance.sdk.openadsdk.mediation.Rct.LQ.cHk.ax()     // Catch: java.lang.Throwable -> L3e
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L3e
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(r13, r1)     // Catch: java.lang.Throwable -> L3e
                goto L65
            L3e:
                r0 = move-exception
                r13 = r0
                goto La8
            L41:
                r1 = 2
                if (r13 != r1) goto L65
                java.lang.String r13 = "PAGMediationSDK"
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = "--==-- final report: eventType:"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = r12.cHk     // Catch: java.lang.Throwable -> L3e
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = ", report from applog callback , did: "
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = com.bytedance.sdk.openadsdk.mediation.Rct.LQ.cHk.ax()     // Catch: java.lang.Throwable -> L3e
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L3e
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(r13, r1)     // Catch: java.lang.Throwable -> L3e
            L65:
                java.lang.String r13 = r12.cHk     // Catch: java.lang.Throwable -> L3e
                int r1 = r13.hashCode()     // Catch: java.lang.Throwable -> L3e
                r2 = -834688111(0xffffffffce3fab91, float:-8.0392301E8)
                if (r1 == r2) goto L80
                r2 = 270071285(0x1018f5f5, float:3.0166193E-29)
                if (r1 == r2) goto L76
                goto L8a
            L76:
                java.lang.String r1 = "sdk_init"
                boolean r13 = r13.equals(r1)     // Catch: java.lang.Throwable -> L3e
                if (r13 == 0) goto L8a
                r13 = 0
                goto L8b
            L80:
                java.lang.String r1 = "sdk_init_end"
                boolean r13 = r13.equals(r1)     // Catch: java.lang.Throwable -> L3e
                if (r13 == 0) goto L8a
                r13 = r0
                goto L8b
            L8a:
                r13 = -1
            L8b:
                if (r13 == 0) goto La1
                if (r13 == r0) goto L90
                goto L9f
            L90:
                long r1 = r12.Czi     // Catch: java.lang.Throwable -> L3e
                int r3 = r12.Ofk     // Catch: java.lang.Throwable -> L3e
                long r4 = r12.id     // Catch: java.lang.Throwable -> L3e
                long r6 = r12.gb     // Catch: java.lang.Throwable -> L3e
                long r8 = r12.pFY     // Catch: java.lang.Throwable -> L3e
                long r10 = r12.ax     // Catch: java.lang.Throwable -> L3e
                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(r1, r3, r4, r6, r8, r10)     // Catch: java.lang.Throwable -> L3e
            L9f:
                monitor-exit(r12)
                return
            La1:
                long r0 = r12.id     // Catch: java.lang.Throwable -> L3e
                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(r0)     // Catch: java.lang.Throwable -> L3e
                monitor-exit(r12)
                return
            La8:
                monitor-exit(r12)     // Catch: java.lang.Throwable -> L3e
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Rct.LQ.cHk.gb.gb(int):void");
        }
    }

    public static boolean pFY() {
        return !TextUtils.isEmpty(ED.gb("pagm_device_info", gq()).pFY("did", (String) null));
    }

    public static void gb() {
        gb gbVar = new gb("sdk_init", 0L, 0);
        gb = gbVar;
        gbVar.gb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String jK() {
        return ED.gb("pagm_device_info", gq()).pFY("did", (String) null);
    }

    private static Context gq() {
        return com.bytedance.sdk.openadsdk.mediation.gq.gb.gb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ED.gb("pagm_device_info", gq()).gb("did", str);
    }

    public static void gb(long j, int i, long j2, long j3, long j4) {
        gb gbVar = new gb("sdk_init_end", j, i);
        pFY = gbVar;
        gbVar.gb = j2;
        gbVar.pFY = j3;
        gbVar.ax = j4;
        gbVar.gb();
    }
}
