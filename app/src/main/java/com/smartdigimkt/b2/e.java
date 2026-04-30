package com.smartdigimkt.b2;

import android.content.Context;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class e extends c {
    private static final String m = "ProxyShowRewardListener";
    private h d;
    private com.smartdigimkt.f3.d e;
    private String f;
    private String g;
    private boolean h;
    private Context i;
    private boolean j = false;
    private boolean k = false;
    private boolean l = false;

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(com.smartdigimkt.f3.d r7, com.smartdigimkt.x.d r8) {
        /*
            r6 = this;
            com.smartdigimkt.u.a r0 = com.smartdigimkt.u.a.f()     // Catch: java.lang.Exception -> L5c
            java.lang.String r0 = r0.a()     // Catch: java.lang.Exception -> L5c
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L5c
            r2 = 0
            if (r1 != 0) goto L2c
            com.smartdigimkt.n1.b r1 = com.smartdigimkt.n1.b.b()     // Catch: java.lang.Exception -> L5c
            com.smartdigimkt.n1.a r0 = r1.c(r0)     // Catch: java.lang.Exception -> L5c
            if (r0 != 0) goto L22
            com.smartdigimkt.n1.b r0 = com.smartdigimkt.n1.b.b()     // Catch: java.lang.Exception -> L5c
            com.smartdigimkt.n1.a r0 = r0.a()     // Catch: java.lang.Exception -> L5c
        L22:
            if (r0 == 0) goto L2c
            long r0 = r0.G0()     // Catch: java.lang.Exception -> L5c
            r4 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r4
            goto L2d
        L2c:
            r0 = r2
        L2d:
            com.smartdigimkt.f3.c r4 = com.smartdigimkt.f3.c.b()     // Catch: java.lang.Exception -> L5c
            com.smartdigimkt.f3.a r4 = r4.c()     // Catch: java.lang.Exception -> L5c
            if (r4 == 0) goto L3b
            long r2 = r4.f()     // Catch: java.lang.Exception -> L5c
        L3b:
            if (r8 == 0) goto L5c
            boolean r0 = r8.a(r2, r0)     // Catch: java.lang.Exception -> L5c
            r1 = 0
            if (r0 == 0) goto L56
            r0 = 1
            r8.k0(r0)     // Catch: java.lang.Exception -> L5c
            int r7 = r7.P()     // Catch: java.lang.Exception -> L5c
            if (r7 != r0) goto L52
            r8.v(r0)     // Catch: java.lang.Exception -> L5c
            return
        L52:
            r8.v(r1)     // Catch: java.lang.Exception -> L5c
            return
        L56:
            r8.k0(r1)     // Catch: java.lang.Exception -> L5c
            r8.v(r1)     // Catch: java.lang.Exception -> L5c
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.b2.e.a(com.smartdigimkt.f3.d, com.smartdigimkt.x.d):void");
    }

    public e(Context context, boolean z, com.smartdigimkt.f3.d dVar, com.smartdigimkt.x.d dVar2, h hVar, String str, String str2) {
        this.d = hVar;
        this.e = dVar;
        this.f = str2;
        this.g = str;
        this.h = z;
        this.i = context;
        a(dVar, dVar2);
    }

    @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
    public void onAdCloseWithIVReward(boolean z, int i) {
        super.onAdCloseWithIVReward(z, i);
        h hVar = this.d;
        if (hVar != null && !this.l) {
            hVar.onAdCloseWithIVReward(z, i);
        }
    }

    @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
    public void onAdShow() {
        super.onAdShow();
        h hVar = this.d;
        if (hVar != null && !this.j) {
            this.j = true;
            hVar.onAdShow();
        }
    }

    @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
    public void onEndcardShow() {
        super.onEndcardShow();
        h hVar = this.d;
        if (hVar != null) {
            hVar.onEndcardShow();
        }
    }

    @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
    public void onShowFail(String str) {
        super.onShowFail(str);
        h hVar = this.d;
        if (hVar != null && !this.k) {
            this.k = true;
            hVar.onShowFail(str);
        }
    }

    @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
    public void onVideoAdClicked(com.smartdigimkt.x.d dVar) {
        super.onVideoAdClicked(dVar);
        h hVar = this.d;
        if (hVar != null) {
            hVar.onVideoAdClicked(dVar);
        }
    }

    @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
    public void onVideoComplete() {
        super.onVideoComplete();
        h hVar = this.d;
        if (hVar != null) {
            hVar.onVideoComplete();
        }
    }

    @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
    public void a(boolean z, com.smartdigimkt.d3.c cVar) {
        super.a(z, cVar);
        h hVar = this.d;
        if (hVar == null || this.l) {
            return;
        }
        this.l = true;
        hVar.a(z, cVar);
    }
}
