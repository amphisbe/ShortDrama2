package com.smartdigimkt.t1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.expressad.splash.view.ATSplashView;
import com.smartdigimkt.t1.g;
import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class d {
    private static String a = "ResManager";
    private static int b = 1;

    public class a implements com.smartdigimkt.f0.c {
        final /* synthetic */ com.smartdigimkt.v1.a a;
        final /* synthetic */ ATSplashView b;

        @Override // com.smartdigimkt.f0.c
        public void a(Bitmap bitmap, String str) {
            com.smartdigimkt.v1.a aVar = this.a;
            if (aVar != null) {
                aVar.a();
            }
            ATSplashView aTSplashView = this.b;
            if (aTSplashView != null) {
                aTSplashView.setImageReady(true);
            }
        }

        public a(com.smartdigimkt.v1.a aVar, ATSplashView aTSplashView) {
            this.a = aVar;
            this.b = aTSplashView;
        }

        @Override // com.smartdigimkt.f0.c
        public void a(String str, String str2) {
            com.smartdigimkt.v1.a aVar = this.a;
            if (aVar != null) {
                aVar.b();
            }
            ATSplashView aTSplashView = this.b;
            if (aTSplashView != null) {
                aTSplashView.setImageReady(false);
            }
        }
    }

    public class b implements com.smartdigimkt.f0.c {
        @Override // com.smartdigimkt.f0.c
        public void a(Bitmap bitmap, String str) {
        }

        @Override // com.smartdigimkt.f0.c
        public void a(String str, String str2) {
        }
    }

    public static void a(ATSplashView aTSplashView, com.smartdigimkt.x.d dVar, com.smartdigimkt.v1.a aVar) {
        com.smartdigimkt.f0.b.a(com.smartdigimkt.m6.b.p().k()).a(dVar.k(), new a(aVar, aTSplashView));
        if (TextUtils.isEmpty(dVar.i())) {
            return;
        }
        com.smartdigimkt.f0.b.a(com.smartdigimkt.m6.b.p().k()).a(dVar.i(), new b());
    }

    private static com.smartdigimkt.x.d b(com.smartdigimkt.x.d dVar) {
        if (TextUtils.isEmpty(dVar.U()) && (TextUtils.isEmpty(dVar.Q()) || !dVar.Q().contains("<MBTPLMARK>"))) {
            dVar.h(false);
            dVar.k(true);
            return dVar;
        }
        dVar.h(true);
        dVar.k(false);
        return dVar;
    }

    private static void a(ATSplashView aTSplashView, String str, com.smartdigimkt.x.d dVar, String str2, String str3, boolean z, int i, boolean z2) {
        g.d dVar2 = new g.d();
        dVar2.c(str3);
        dVar2.b(str2);
        dVar2.a(dVar);
        dVar2.a(str);
        dVar2.a(z);
        dVar2.a(i);
        dVar2.b(z2);
        g.a().a(aTSplashView, dVar2, null);
    }

    private static String a(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return "";
            }
            return "file:///" + file.getAbsolutePath();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Exception e) {
                e.getMessage();
                return "";
            }
        }
    }

    public static boolean a(ATSplashView aTSplashView, com.smartdigimkt.x.d dVar) {
        if (aTSplashView == null) {
            return false;
        }
        boolean zIsVideoReady = !TextUtils.isEmpty(dVar.u2()) ? aTSplashView.isVideoReady() : true;
        if (zIsVideoReady && !TextUtils.isEmpty(dVar.U())) {
            zIsVideoReady = aTSplashView.isH5Ready();
        }
        if (zIsVideoReady && TextUtils.isEmpty(dVar.U()) && !TextUtils.isEmpty(dVar.Q())) {
            zIsVideoReady = aTSplashView.isH5Ready();
        }
        if (TextUtils.isEmpty(dVar.U()) && TextUtils.isEmpty(dVar.Q())) {
            zIsVideoReady = false;
        }
        if (!dVar.H2()) {
            return zIsVideoReady;
        }
        if (TextUtils.isEmpty(dVar.k())) {
            return false;
        }
        return aTSplashView.isImageReady();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(com.smartdigimkt.x.d r7) {
        /*
            java.lang.String r0 = r7.u2()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L2d
            com.smartdigimkt.c3.a r0 = com.smartdigimkt.c3.a.a()
            java.lang.String r3 = r7.u2()
            java.lang.String r0 = r0.a(r3)
            boolean r3 = com.smartdigimkt.v0.y.a(r0)
            if (r3 != 0) goto L2f
            java.io.File r3 = new java.io.File
            r3.<init>(r0)
            long r3 = r3.length()
            r5 = 0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L2f
        L2d:
            r0 = r2
            goto L30
        L2f:
            r0 = r1
        L30:
            if (r0 == 0) goto L47
            java.lang.String r3 = r7.U()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L47
            java.lang.String r3 = r7.Q()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L47
            r0 = r1
        L47:
            boolean r3 = r7.H2()
            if (r3 == 0) goto L6d
            java.lang.String r0 = r7.k()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L6c
            java.lang.String r7 = r7.k()
            java.lang.String r7 = com.smartdigimkt.v0.u.a(r7)
            android.graphics.Bitmap r7 = com.smartdigimkt.f0.a.a(r7)
            if (r7 == 0) goto L6c
            boolean r7 = r7.isRecycled()
            if (r7 != 0) goto L6c
            return r2
        L6c:
            return r1
        L6d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.t1.d.a(com.smartdigimkt.x.d):boolean");
    }
}
