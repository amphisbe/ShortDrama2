package com.inmobi.media;

import com.iab.omid.library.inmobi.adsession.Partner;
import com.thinkup.core.common.n.mo;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.oa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2343oa extends AbstractC2327na {
    public Partner b = Partner.createPartner("Inmobi", "a" + StringsKt.replace$default("10.8.7", mo.ono, "", false, 4, (Object) null));

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012 A[Catch: Exception -> 0x000f, TryCatch #0 {Exception -> 0x000f, blocks: (B:3:0x0002, B:5:0x0008, B:11:0x0017, B:10:0x0012), top: B:15:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.inmobi.commons.core.configs.AdConfig r10) {
        /*
            r9 = this;
            if (r10 == 0) goto L12
            com.inmobi.commons.core.configs.AdConfig$ViewabilityConfig r10 = r10.getViewability()     // Catch: java.lang.Exception -> Lf
            if (r10 == 0) goto L12
            com.inmobi.commons.core.configs.AdConfig$OmidConfig r10 = r10.getOmidConfig()     // Catch: java.lang.Exception -> Lf
            if (r10 != 0) goto L17
            goto L12
        Lf:
            r0 = move-exception
            r10 = r0
            goto L40
        L12:
            com.inmobi.commons.core.configs.AdConfig$OmidConfig r10 = new com.inmobi.commons.core.configs.AdConfig$OmidConfig     // Catch: java.lang.Exception -> Lf
            r10.<init>()     // Catch: java.lang.Exception -> Lf
        L17:
            java.lang.String r0 = r10.getPartnerKey()     // Catch: java.lang.Exception -> Lf
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lf
            java.lang.String r2 = "a"
            r1.<init>(r2)     // Catch: java.lang.Exception -> Lf
            java.lang.String r3 = "10.8.7"
            java.lang.String r4 = "."
            java.lang.String r5 = ""
            r7 = 4
            r8 = 0
            r6 = 0
            java.lang.String r2 = kotlin.text.StringsKt.replace$default(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> Lf
            r1.append(r2)     // Catch: java.lang.Exception -> Lf
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lf
            com.iab.omid.library.inmobi.adsession.Partner r0 = com.iab.omid.library.inmobi.adsession.Partner.createPartner(r0, r1)     // Catch: java.lang.Exception -> Lf
            r9.b = r0     // Catch: java.lang.Exception -> Lf
            com.inmobi.media.AbstractC2247ia.a(r10)     // Catch: java.lang.Exception -> Lf
            return
        L40:
            com.inmobi.media.S5 r0 = com.inmobi.media.S5.a
            java.lang.String r0 = "event"
            com.inmobi.media.f2 r10 = com.inmobi.media.AbstractC2465w5.a(r10, r0)
            com.inmobi.media.E6 r0 = com.inmobi.media.S5.d
            r0.a(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2343oa.a(com.inmobi.commons.core.configs.AdConfig):void");
    }
}
