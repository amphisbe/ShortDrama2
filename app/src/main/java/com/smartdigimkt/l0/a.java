package com.smartdigimkt.l0;

import com.smartdigimkt.h0.j;
import com.smartdigimkt.h0.l;
import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a extends j<Void> {
    private static final String n = "a";
    private File l;
    private File m;

    public a(File file, String str) {
        super(0, str);
        this.l = file;
        this.m = new File(file + ".tmp");
    }

    @Override // com.smartdigimkt.h0.j
    public l<Void> a(com.smartdigimkt.n0.c cVar) {
        return !p() ? (!this.m.canRead() || this.m.length() <= 0) ? l.a(new com.smartdigimkt.i0.a(4, cVar)) : this.m.renameTo(this.l) ? l.a(null, cVar) : l.a(new com.smartdigimkt.i0.a(4, cVar)) : l.a(new com.smartdigimkt.i0.a(-2, cVar));
    }

    @Override // com.smartdigimkt.h0.j
    public int j() {
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
    
        r12.b(r10);
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.smartdigimkt.h0.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] a(com.smartdigimkt.n0.b r11, com.smartdigimkt.h0.c r12) throws java.lang.Throwable {
        /*
            r10 = this;
            java.util.List r0 = r11.b()
            java.lang.String r1 = "Content-Length"
            java.lang.String r0 = com.smartdigimkt.o0.d.b(r0, r1)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 0
            if (r1 != 0) goto L1c
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r0 = r0.longValue()
            r6 = r0
            goto L1d
        L1c:
            r6 = r2
        L1d:
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r1 = 0
            if (r0 <= 0) goto L3a
            java.io.File r0 = r10.l
            long r4 = r0.length()
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L3a
            java.io.File r11 = r10.l
            java.io.File r0 = r10.m
            r11.renameTo(r0)
            r8 = r6
            r5 = r10
            r4 = r12
            r4.a(r5, r6, r8)
            return r1
        L3a:
            r5 = r10
            r4 = r12
            java.io.RandomAccessFile r12 = new java.io.RandomAccessFile
            java.io.File r0 = r5.m
            java.lang.String r0 = r0.getAbsolutePath()
            java.lang.String r8 = "rw"
            r12.<init>(r0, r8)
            r12.setLength(r2)
            java.io.InputStream r8 = r11.a()     // Catch: java.lang.Throwable -> L9a
            java.util.List r11 = r11.b()     // Catch: java.lang.Throwable -> L64
            boolean r11 = com.smartdigimkt.o0.d.b(r11)     // Catch: java.lang.Throwable -> L64
            if (r11 == 0) goto L68
            boolean r11 = r8 instanceof java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L64
            if (r11 != 0) goto L68
            java.util.zip.GZIPInputStream r11 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L64
            r11.<init>(r8)     // Catch: java.lang.Throwable -> L64
            goto L69
        L64:
            r0 = move-exception
            r11 = r0
            r1 = r8
            goto L9c
        L68:
            r11 = r8
        L69:
            r0 = 6144(0x1800, float:8.61E-42)
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L87
        L6d:
            int r8 = r11.read(r0)     // Catch: java.lang.Throwable -> L87
            r9 = -1
            if (r8 == r9) goto L8d
            r9 = 0
            r12.write(r0, r9, r8)     // Catch: java.lang.Throwable -> L87
            long r8 = (long) r8     // Catch: java.lang.Throwable -> L87
            long r8 = r8 + r2
            r4.a(r5, r6, r8)     // Catch: java.lang.Throwable -> L87
            boolean r2 = r10.p()     // Catch: java.lang.Throwable -> L87
            if (r2 == 0) goto L8b
            r4.b(r10)     // Catch: java.lang.Throwable -> L87
            goto L8d
        L87:
            r0 = move-exception
            r1 = r11
        L89:
            r11 = r0
            goto L9c
        L8b:
            r2 = r8
            goto L6d
        L8d:
            r11.close()     // Catch: java.lang.Exception -> L91
            goto L96
        L91:
            r0 = move-exception
            r11 = r0
            r11.getMessage()
        L96:
            r12.close()
            return r1
        L9a:
            r0 = move-exception
            goto L89
        L9c:
            if (r1 == 0) goto La6
            r1.close()     // Catch: java.lang.Exception -> La2
            goto La6
        La2:
            r0 = move-exception
            r0.getMessage()
        La6:
            r12.close()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.l0.a.a(com.smartdigimkt.n0.b, com.smartdigimkt.h0.c):byte[]");
    }
}
