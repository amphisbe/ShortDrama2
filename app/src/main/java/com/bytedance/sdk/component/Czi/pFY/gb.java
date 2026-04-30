package com.bytedance.sdk.component.Czi.pFY;

import android.text.TextUtils;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.bytedance.sdk.component.pFY.gb.Is;
import com.bytedance.sdk.component.pFY.gb.Rct;
import com.inmobi.unification.sdk.InitializationStatus;
import com.smartdigimkt.o0.b;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb extends ax {
    private volatile boolean LQ;
    public File gb;
    public File pFY;

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean jK(Map<String, String> map) {
        if (TextUtils.equals(map.get("Accept-Ranges"), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get("Content-Range");
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        return str != null && str.startsWith("bytes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean Czi(Map<String, String> map) {
        return TextUtils.equals(map.get(RtspHeaders.CONTENT_ENCODING), b.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long cHk(Map<String, String> map) {
        String str = map.containsKey("content-length") ? map.get("content-length") : map.containsKey(RtspHeaders.CONTENT_LENGTH) ? map.get(RtspHeaders.CONTENT_LENGTH) : null;
        if (!TextUtils.isEmpty(str) && str != null) {
            try {
                return Long.valueOf(str).longValue();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    public gb(Is is) {
        super(is);
    }

    public void gb(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.gb = new File(str, str2);
        this.pFY = new File(str, str2 + ".temp");
    }

    @Override // com.bytedance.sdk.component.Czi.pFY.ax
    public void pFY() {
        this.LQ = true;
        super.pFY();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jK() {
        try {
            this.gb.delete();
        } catch (Throwable unused) {
        }
        try {
            this.pFY.delete();
        } catch (Throwable unused2) {
        }
    }

    public void gb(final com.bytedance.sdk.component.Czi.gb.gb gbVar) {
        File file = this.gb;
        if (file == null || this.pFY == null) {
            if (gbVar != null) {
                gbVar.gb(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.gb.length() != 0 && gbVar != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.Czi.pFY pfy = new com.bytedance.sdk.component.Czi.pFY(true, 200, InitializationStatus.SUCCESS, null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            pfy.gb(this.gb);
            gbVar.gb(this, pfy);
            return;
        }
        long length = this.pFY.length();
        final long j = length >= 0 ? length : 0L;
        Rct.gb gbVar2 = new Rct.gb();
        gbVar2.gb((Object) ax());
        pFY("Range", "bytes=" + j + "-");
        if (TextUtils.isEmpty(this.Ofk)) {
            gbVar.gb(this, new IOException("Url is Empty"));
            return;
        }
        try {
            gbVar2.pFY(this.Ofk);
            if (!TextUtils.isEmpty(this.jK)) {
                gbVar2.gb(this.jK);
            }
            int i = this.cHk;
            if (i > 0) {
                gbVar2.gb(i);
            }
            gb(gbVar2);
            com.bytedance.sdk.component.pFY.gb.pFY pfyGb = this.ax.gb(gbVar2.gb().pFY());
            if (pfyGb == null) {
                gbVar.gb(this, new IOException("new call error"));
            } else {
                pfyGb.gb(new com.bytedance.sdk.component.pFY.gb.ax() { // from class: com.bytedance.sdk.component.Czi.pFY.gb.1
                    @Override // com.bytedance.sdk.component.pFY.gb.ax
                    public void gb(com.bytedance.sdk.component.pFY.gb.pFY pfy2, IOException iOException) {
                        com.bytedance.sdk.component.Czi.gb.gb gbVar3 = gbVar;
                        if (gbVar3 != null) {
                            gbVar3.gb(gb.this, iOException);
                        }
                        gb.this.jK();
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:82:0x0207, code lost:
                    
                        r9.close();
                     */
                    /* JADX WARN: Removed duplicated region for block: B:119:0x018c A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:54:0x015c A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:44:0x012f, B:46:0x013d, B:48:0x0141, B:51:0x014b, B:52:0x0152, B:54:0x015c, B:56:0x0168, B:59:0x0179, B:62:0x0184, B:63:0x018b, B:58:0x0170, B:65:0x018e, B:67:0x0196, B:70:0x01a2, B:72:0x01ac, B:74:0x01b8, B:76:0x01c4, B:77:0x01d3, B:78:0x01e0, B:81:0x01fa), top: B:110:0x012f }] */
                    @Override // com.bytedance.sdk.component.pFY.gb.ax
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void gb(com.bytedance.sdk.component.pFY.gb.pFY r21, com.bytedance.sdk.component.pFY.gb.pn r22) throws java.io.IOException {
                        /*
                            Method dump skipped, instruction units count: 572
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.Czi.pFY.gb.AnonymousClass1.gb(com.bytedance.sdk.component.pFY.gb.pFY, com.bytedance.sdk.component.pFY.gb.pn):void");
                    }
                });
            }
        } catch (IllegalArgumentException unused) {
            gbVar.gb(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012c A[PHI: r10
  0x012c: PHI (r10v4 long) = (r10v3 long), (r10v8 long) binds: [B:40:0x00f2, B:43:0x0101] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bytedance.sdk.component.Czi.pFY gb() {
        /*
            Method dump skipped, instruction units count: 589
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.Czi.pFY.gb.gb():com.bytedance.sdk.component.Czi.pFY");
    }
}
