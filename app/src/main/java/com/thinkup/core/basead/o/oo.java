package com.thinkup.core.basead.o;

import com.thinkup.core.basead.adx.api.ITUAdxHandler;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.on0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class oo implements ITUAdxHandler {
    public static String o = "tpn_thinkup_adx_handler";
    private on0 m;
    private o0mm n;
    private n0 o0;
    private boolean om;
    private boolean oo;

    @Override // com.thinkup.core.basead.adx.api.ITUAdxHandler
    public final synchronized void destroy() {
        if (this.om) {
            return;
        }
        this.om = true;
        this.o0.oomn();
        this.n.m0o();
        try {
            com.thinkup.core.common.o.o().o(this.o0.oomn(), this.n, this.o0.oon0());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0097 A[Catch: all -> 0x0032, PHI: r2
  0x0097: PHI (r2v5 java.lang.String) = (r2v4 java.lang.String), (r2v3 java.lang.String), (r2v6 java.lang.String), (r2v6 java.lang.String) binds: [B:41:0x0094, B:35:0x0071, B:37:0x008d, B:38:0x008f] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0032, blocks: (B:18:0x0022, B:26:0x0039, B:28:0x0048, B:30:0x0052, B:31:0x0056, B:33:0x0060, B:42:0x0097, B:41:0x0094, B:34:0x006f, B:36:0x0073, B:38:0x008f), top: B:54:0x0022, outer: #2, inners: #1 }] */
    @Override // com.thinkup.core.basead.adx.api.ITUAdxHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void notifyLose(com.thinkup.core.basead.adx.api.ITUAdxHandler.LOSS_REASON r7, double r8, java.util.Map<java.lang.String, java.lang.Object> r10) {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.oo     // Catch: java.lang.Throwable -> La7
            if (r0 == 0) goto L7
            monitor-exit(r6)
            return
        L7:
            r0 = 1
            r6.oo = r0     // Catch: java.lang.Throwable -> La7
            com.thinkup.core.common.on.on0 r1 = r6.m     // Catch: java.lang.Throwable -> La7
            if (r1 == 0) goto La9
            com.thinkup.core.common.on.o0mm r1 = r6.n     // Catch: java.lang.Throwable -> La7
            if (r1 != 0) goto L14
            goto La9
        L14:
            r1 = 0
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 > 0) goto L1c
            monitor-exit(r6)
            return
        L1c:
            java.util.Objects.toString(r7)     // Catch: java.lang.Throwable -> La7
            java.util.Objects.toString(r10)     // Catch: java.lang.Throwable -> La7
            int[] r1 = com.thinkup.core.basead.o.oo.AnonymousClass1.o     // Catch: java.lang.Throwable -> L32
            int r2 = r7.ordinal()     // Catch: java.lang.Throwable -> L32
            r1 = r1[r2]     // Catch: java.lang.Throwable -> L32
            r2 = 2
            if (r1 == r0) goto L37
            if (r1 == r2) goto L34
            java.lang.String r0 = "103"
            goto L39
        L32:
            r7 = move-exception
            goto La2
        L34:
            java.lang.String r0 = "102"
            goto L39
        L37:
            java.lang.String r0 = "100"
        L39:
            com.thinkup.core.common.on.on0 r1 = r6.m     // Catch: java.lang.Throwable -> L32
            com.thinkup.core.common.on.o0mm r3 = r6.n     // Catch: java.lang.Throwable -> L32
            com.thinkup.core.common.on.n0 r4 = r6.o0     // Catch: java.lang.Throwable -> L32
            com.thinkup.core.common.on.mnn r5 = new com.thinkup.core.common.on.mnn     // Catch: java.lang.Throwable -> L32
            r5.<init>(r2, r3, r4)     // Catch: java.lang.Throwable -> L32
            java.lang.String r2 = ""
            if (r10 == 0) goto L6f
            java.lang.String r3 = "bidding_name"
            java.lang.Object r3 = r10.get(r3)     // Catch: java.lang.Throwable -> L32
            boolean r4 = r3 instanceof java.lang.String     // Catch: java.lang.Throwable -> L32
            if (r4 == 0) goto L56
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L32
        L56:
            java.lang.String r3 = "waterfall_info"
            java.lang.Object r10 = r10.get(r3)     // Catch: java.lang.Throwable -> L32
            boolean r3 = r10 instanceof java.lang.String     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L6f
            com.thinkup.core.common.o0 r3 = com.thinkup.core.common.o0.o()     // Catch: java.lang.Throwable -> L32
            com.thinkup.core.common.on.n0 r4 = r6.o0     // Catch: java.lang.Throwable -> L32
            java.lang.String r4 = r4.oomn()     // Catch: java.lang.Throwable -> L32
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Throwable -> L32
            r3.o(r4, r10)     // Catch: java.lang.Throwable -> L32
        L6f:
            com.thinkup.core.basead.adx.api.ITUAdxHandler$LOSS_REASON r10 = com.thinkup.core.basead.adx.api.ITUAdxHandler.LOSS_REASON.LOSS_TO_AUCTION_FLOOR     // Catch: java.lang.Throwable -> L93
            if (r7 != r10) goto L97
            java.lang.String r2 = ""
            com.thinkup.core.common.n.o0n r7 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Throwable -> L93
            android.content.Context r7 = r7.on()     // Catch: java.lang.Throwable -> L93
            com.thinkup.core.common.on.n0 r10 = r6.o0     // Catch: java.lang.Throwable -> L93
            java.lang.String r10 = r10.oomn()     // Catch: java.lang.Throwable -> L93
            com.thinkup.core.common.on.n0 r3 = r6.o0     // Catch: java.lang.Throwable -> L93
            java.lang.String r3 = r3.oono()     // Catch: java.lang.Throwable -> L93
            com.thinkup.core.common.om r7 = com.thinkup.core.common.om.o(r7, r10, r3)     // Catch: java.lang.Throwable -> L93
            if (r7 == 0) goto L97
            r7.o0()     // Catch: java.lang.Throwable -> L93
            goto L97
        L93:
            r7 = move-exception
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L32
        L97:
            r5.o(r8, r2, r0)     // Catch: java.lang.Throwable -> L32
            r7 = 0
            r8 = 28
            com.thinkup.core.n.o0.n.o(r1, r5, r7, r8)     // Catch: java.lang.Throwable -> L32
            monitor-exit(r6)
            return
        La2:
            r7.printStackTrace()     // Catch: java.lang.Throwable -> La7
            monitor-exit(r6)
            return
        La7:
            r7 = move-exception
            goto Lab
        La9:
            monitor-exit(r6)
            return
        Lab:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La7
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.basead.o.oo.notifyLose(com.thinkup.core.basead.adx.api.ITUAdxHandler$LOSS_REASON, double, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006b A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x001d, B:16:0x0026, B:24:0x0042, B:26:0x004c, B:27:0x0050, B:29:0x005a, B:21:0x003c, B:31:0x006b, B:32:0x0075, B:34:0x0079, B:35:0x007c, B:18:0x002e), top: B:47:0x001d, outer: #1, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0079 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x001d, B:16:0x0026, B:24:0x0042, B:26:0x004c, B:27:0x0050, B:29:0x005a, B:21:0x003c, B:31:0x006b, B:32:0x0075, B:34:0x0079, B:35:0x007c, B:18:0x002e), top: B:47:0x001d, outer: #1, inners: #2 }] */
    @Override // com.thinkup.core.basead.adx.api.ITUAdxHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void notifyWin(java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.oo     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L7
            monitor-exit(r6)
            return
        L7:
            r0 = 1
            r6.oo = r0     // Catch: java.lang.Throwable -> L87
            com.thinkup.core.common.on.on0 r0 = r6.m     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L89
            com.thinkup.core.common.on.o0mm r0 = r6.n     // Catch: java.lang.Throwable -> L87
            if (r0 != 0) goto L14
            goto L89
        L14:
            java.lang.String r0 = "notifyWin, extraMap: "
            java.lang.String r1 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> L87
            r0.concat(r1)     // Catch: java.lang.Throwable -> L87
            com.thinkup.core.common.on.on0 r0 = r6.m     // Catch: java.lang.Throwable -> L40
            com.thinkup.core.common.on.o0mm r1 = r6.n     // Catch: java.lang.Throwable -> L40
            java.lang.String r2 = ""
            r3 = 0
            if (r7 == 0) goto L69
            java.lang.String r4 = "second_price"
            java.lang.Object r4 = r7.get(r4)     // Catch: java.lang.Throwable -> L40
            if (r4 == 0) goto L42
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L3b
            double r4 = java.lang.Double.parseDouble(r4)     // Catch: java.lang.Throwable -> L3b
            java.lang.Double r3 = java.lang.Double.valueOf(r4)     // Catch: java.lang.Throwable -> L3b
            goto L42
        L3b:
            r4 = move-exception
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L40
            goto L42
        L40:
            r7 = move-exception
            goto L82
        L42:
            java.lang.String r4 = "bidding_name"
            java.lang.Object r4 = r7.get(r4)     // Catch: java.lang.Throwable -> L40
            boolean r5 = r4 instanceof java.lang.String     // Catch: java.lang.Throwable -> L40
            if (r5 == 0) goto L50
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> L40
        L50:
            java.lang.String r4 = "waterfall_info"
            java.lang.Object r7 = r7.get(r4)     // Catch: java.lang.Throwable -> L40
            boolean r4 = r7 instanceof java.lang.String     // Catch: java.lang.Throwable -> L40
            if (r4 == 0) goto L69
            com.thinkup.core.common.o0 r4 = com.thinkup.core.common.o0.o()     // Catch: java.lang.Throwable -> L40
            com.thinkup.core.common.on.n0 r5 = r6.o0     // Catch: java.lang.Throwable -> L40
            java.lang.String r5 = r5.oomn()     // Catch: java.lang.Throwable -> L40
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L40
            r4.o(r5, r7)     // Catch: java.lang.Throwable -> L40
        L69:
            if (r3 != 0) goto L75
            double r2 = com.thinkup.core.common.ooo.nn.o(r1)     // Catch: java.lang.Throwable -> L40
            java.lang.Double r3 = java.lang.Double.valueOf(r2)     // Catch: java.lang.Throwable -> L40
            java.lang.String r2 = "TopOn"
        L75:
            com.thinkup.core.common.on.oo0m r7 = r0.oom     // Catch: java.lang.Throwable -> L40
            if (r7 == 0) goto L7c
            r7.o(r3, r2)     // Catch: java.lang.Throwable -> L40
        L7c:
            r7 = 4
            com.thinkup.core.n.o0.n.o(r0, r1, r7)     // Catch: java.lang.Throwable -> L40
            monitor-exit(r6)
            return
        L82:
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L87
            monitor-exit(r6)
            return
        L87:
            r7 = move-exception
            goto L8b
        L89:
            monitor-exit(r6)
            return
        L8b:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L87
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.basead.o.oo.notifyWin(java.util.Map):void");
    }

    /* JADX INFO: renamed from: com.thinkup.core.basead.o.oo$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] o;

        static {
            int[] iArr = new int[ITUAdxHandler.LOSS_REASON.values().length];
            o = iArr;
            try {
                iArr[ITUAdxHandler.LOSS_REASON.LOSS_TO_AUCTION_FLOOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                o[ITUAdxHandler.LOSS_REASON.LOSS_TO_HIGHER_BID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                o[ITUAdxHandler.LOSS_REASON.LOSS_TO_NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public oo(on0 on0Var, o0mm o0mmVar, n0 n0Var) {
        this.m = on0Var;
        this.n = o0mmVar;
        this.o0 = n0Var;
    }
}
