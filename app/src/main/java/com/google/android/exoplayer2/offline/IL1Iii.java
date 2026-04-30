package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.util.AtomicFile;
import com.google.android.exoplayer2.util.Util;
import com.smartdigimkt.b0.a;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final AtomicFile f25866IL1Iii;

    public static String I1I(Uri uri, String str) {
        return str != null ? str : uri.toString();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static StreamKey m5042iILLL1(String str, int i, DataInputStream dataInputStream) throws IOException {
        int i2;
        int i3;
        int i4;
        if (("hls".equals(str) || a.g0.equals(str)) && i == 0) {
            i2 = dataInputStream.readInt();
            i3 = dataInputStream.readInt();
            i4 = 0;
        } else {
            int i5 = dataInputStream.readInt();
            int i6 = dataInputStream.readInt();
            int i7 = dataInputStream.readInt();
            i4 = i5;
            i2 = i6;
            i3 = i7;
        }
        return new StreamKey(i4, i2, i3);
    }

    public void IL1Iii() {
        this.f25866IL1Iii.delete();
    }

    public boolean ILil() {
        return this.f25866IL1Iii.exists();
    }

    public IL1Iii(File file) {
        this.f25866IL1Iii = new AtomicFile(file);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m5041IL(java.lang.String r4) {
        /*
            int r0 = r4.hashCode()
            r1 = 3680(0xe60, float:5.157E-42)
            r2 = 2
            r3 = 1
            if (r0 == r1) goto L38
            r1 = 103407(0x193ef, float:1.44904E-40)
            if (r0 == r1) goto L2e
            r1 = 3075986(0x2eef92, float:4.310374E-39)
            if (r0 == r1) goto L24
            r1 = 1131547531(0x43720b8b, float:242.04509)
            if (r0 == r1) goto L1a
            goto L43
        L1a:
            java.lang.String r0 = "progressive"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L43
            r4 = 3
            goto L44
        L24:
            java.lang.String r0 = "dash"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L43
            r4 = 0
            goto L44
        L2e:
            java.lang.String r0 = "hls"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L43
            r4 = r3
            goto L44
        L38:
            java.lang.String r0 = "ss"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L43
            r4 = r2
            goto L44
        L43:
            r4 = -1
        L44:
            if (r4 == 0) goto L54
            if (r4 == r3) goto L51
            if (r4 == r2) goto L4e
            java.lang.String r4 = "video/x-unknown"
            return r4
        L4e:
            java.lang.String r4 = "application/vnd.ms-sstr+xml"
            return r4
        L51:
            java.lang.String r4 = "application/x-mpegURL"
            return r4
        L54:
            java.lang.String r4 = "application/dash+xml"
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.offline.IL1Iii.m5041IL(java.lang.String):java.lang.String");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static DownloadRequest m5043lLi1LL(DataInputStream dataInputStream) throws IOException {
        byte[] bArr;
        boolean z;
        String utf;
        String utf2 = dataInputStream.readUTF();
        int i = dataInputStream.readInt();
        Uri uri = Uri.parse(dataInputStream.readUTF());
        boolean z2 = dataInputStream.readBoolean();
        int i2 = dataInputStream.readInt();
        String utf3 = null;
        if (i2 != 0) {
            bArr = new byte[i2];
            dataInputStream.readFully(bArr);
        } else {
            bArr = null;
        }
        boolean z3 = false;
        if (i == 0 && "progressive".equals(utf2)) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = new ArrayList();
        if (!z) {
            int i3 = dataInputStream.readInt();
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList.add(m5042iILLL1(utf2, i, dataInputStream));
            }
        }
        if (i < 2 && ("dash".equals(utf2) || "hls".equals(utf2) || a.g0.equals(utf2))) {
            z3 = true;
        }
        if (!z3 && dataInputStream.readBoolean()) {
            utf3 = dataInputStream.readUTF();
        }
        if (i < 3) {
            utf = I1I(uri, utf3);
        } else {
            utf = dataInputStream.readUTF();
        }
        if (!z2) {
            return new DownloadRequest.Builder(utf, uri).setMimeType(m5041IL(utf2)).setStreamKeys(arrayList).setCustomCacheKey(utf3).setData(bArr).build();
        }
        throw new DownloadRequest.UnsupportedRequestException();
    }

    public DownloadRequest[] Ilil() {
        if (!ILil()) {
            return new DownloadRequest[0];
        }
        try {
            InputStream inputStreamOpenRead = this.f25866IL1Iii.openRead();
            DataInputStream dataInputStream = new DataInputStream(inputStreamOpenRead);
            int i = dataInputStream.readInt();
            if (i <= 0) {
                int i2 = dataInputStream.readInt();
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < i2; i3++) {
                    try {
                        arrayList.add(m5043lLi1LL(dataInputStream));
                    } catch (DownloadRequest.UnsupportedRequestException unused) {
                    }
                }
                DownloadRequest[] downloadRequestArr = (DownloadRequest[]) arrayList.toArray(new DownloadRequest[0]);
                Util.closeQuietly(inputStreamOpenRead);
                return downloadRequestArr;
            }
            StringBuilder sb = new StringBuilder(44);
            sb.append("Unsupported action file version: ");
            sb.append(i);
            throw new IOException(sb.toString());
        } catch (Throwable th) {
            Util.closeQuietly(null);
            throw th;
        }
    }
}
