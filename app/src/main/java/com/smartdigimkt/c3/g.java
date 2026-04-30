package com.smartdigimkt.c3;

import android.webkit.URLUtil;
import com.smartdigimkt.c3.i;
import com.smartdigimkt.v0.y;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class g {
    private static final String a = "DownLoadUtils";
    public static final String b = "<anythinkloadend></anythinkloadend>";
    private static final int c = 20000;
    private static final int d = 30000;

    public class a extends com.smartdigimkt.s0.a {
        final /* synthetic */ i.d e0;
        final /* synthetic */ String f0;
        final /* synthetic */ String g0;

        @Override // com.smartdigimkt.s0.a
        public void a(boolean z) {
        }

        @Override // com.smartdigimkt.s0.a
        public void c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:49:0x00af A[Catch: all -> 0x00ab, TRY_LEAVE, TryCatch #9 {all -> 0x00ab, blocks: (B:45:0x00a7, B:49:0x00af), top: B:90:0x00a7 }] */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00be A[Catch: all -> 0x00c6, TryCatch #3 {all -> 0x00c6, blocks: (B:52:0x00ba, B:54:0x00be, B:57:0x00c8, B:59:0x00cc), top: B:83:0x00ba }] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00c8 A[Catch: all -> 0x00c6, TryCatch #3 {all -> 0x00c6, blocks: (B:52:0x00ba, B:54:0x00be, B:57:0x00c8, B:59:0x00cc), top: B:83:0x00ba }] */
        /* JADX WARN: Removed duplicated region for block: B:79:0x010b A[Catch: all -> 0x0107, TRY_LEAVE, TryCatch #4 {all -> 0x0107, blocks: (B:75:0x0103, B:79:0x010b), top: B:84:0x0103 }] */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:90:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // com.smartdigimkt.s0.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void f() throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 278
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.c3.g.a.f():void");
        }

        public a(i.d dVar, String str, String str2) {
            this.e0 = dVar;
            this.f0 = str;
            this.g0 = str2;
        }
    }

    public static void a(String str, String str2, i.d dVar) {
        try {
            if (!y.a(str) && URLUtil.isNetworkUrl(str)) {
                h.a().a(new a(dVar, str, str2));
                return;
            }
            if (dVar != null) {
                dVar.a("url is error");
            }
        } catch (Throwable th) {
            if (com.smartdigimkt.b.b.a) {
                th.printStackTrace();
            }
        }
    }
}
