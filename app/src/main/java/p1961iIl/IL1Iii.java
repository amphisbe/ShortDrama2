package p1961iIl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p1961iIl.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IL1Iii implements ILil.IL1Iii {
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:?, code lost:
    
        return;
     */
    @Override // 丨1丨iIl.ILil.IL1Iii
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void IL1Iii(android.content.Context r10, java.lang.String[] r11, java.lang.String r12, java.io.File r13, p1961iIl.I1I r14) throws java.lang.Throwable {
        /*
            r9 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            丨1丨iIl.IL1Iii$IL1Iii r10 = r9.m15612IL(r10, r11, r12, r14)     // Catch: java.lang.Throwable -> L9e
            if (r10 == 0) goto L98
            r11 = r0
        La:
            int r3 = r11 + 1
            r4 = 5
            if (r11 >= r4) goto L8d
            java.lang.String r11 = "Found %s! Extracting..."
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L26
            r4[r0] = r12     // Catch: java.lang.Throwable -> L26
            r14.m15609L11I(r11, r4)     // Catch: java.lang.Throwable -> L26
            boolean r11 = r13.exists()     // Catch: java.lang.Throwable -> L26 java.io.IOException -> L8a
            if (r11 != 0) goto L2a
            boolean r11 = r13.createNewFile()     // Catch: java.lang.Throwable -> L26 java.io.IOException -> L8a
            if (r11 != 0) goto L2a
            goto L8a
        L26:
            r11 = move-exception
            r2 = r10
            goto L9f
        L2a:
            java.util.zip.ZipFile r11 = r10.f33031IL1Iii     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.io.FileNotFoundException -> L78
            java.util.zip.ZipEntry r4 = r10.f33032ILil     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.io.FileNotFoundException -> L78
            java.io.InputStream r11 = r11.getInputStream(r4)     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L75 java.io.FileNotFoundException -> L78
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6e java.io.FileNotFoundException -> L70
            r4.<init>(r13)     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6e java.io.FileNotFoundException -> L70
            long r5 = r9.I1I(r11, r4)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L82 java.io.FileNotFoundException -> L86
            java.io.FileDescriptor r7 = r4.getFD()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L82 java.io.FileNotFoundException -> L86
            r7.sync()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L82 java.io.FileNotFoundException -> L86
            long r7 = r13.length()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L82 java.io.FileNotFoundException -> L86
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L51
            r9.ILil(r11)     // Catch: java.lang.Throwable -> L26
        L4d:
            r9.ILil(r4)     // Catch: java.lang.Throwable -> L26
            goto L8a
        L51:
            r9.ILil(r11)     // Catch: java.lang.Throwable -> L26
            r9.ILil(r4)     // Catch: java.lang.Throwable -> L26
            r13.setReadable(r1, r0)     // Catch: java.lang.Throwable -> L26
            r13.setExecutable(r1, r0)     // Catch: java.lang.Throwable -> L26
            r13.setWritable(r1)     // Catch: java.lang.Throwable -> L26
            java.util.zip.ZipFile r10 = r10.f33031IL1Iii     // Catch: java.io.IOException -> L97
            if (r10 == 0) goto L97
        L64:
            r10.close()     // Catch: java.io.IOException -> L97
            goto L97
        L68:
            r12 = move-exception
        L69:
            r2 = r11
            goto L7b
        L6b:
            r12 = move-exception
            r4 = r2
            goto L69
        L6e:
            r4 = r2
            goto L82
        L70:
            r4 = r2
            goto L86
        L72:
            r12 = move-exception
            r4 = r2
            goto L7b
        L75:
            r11 = r2
            r4 = r11
            goto L82
        L78:
            r11 = r2
            r4 = r11
            goto L86
        L7b:
            r9.ILil(r2)     // Catch: java.lang.Throwable -> L26
            r9.ILil(r4)     // Catch: java.lang.Throwable -> L26
            throw r12     // Catch: java.lang.Throwable -> L26
        L82:
            r9.ILil(r11)     // Catch: java.lang.Throwable -> L26
            goto L4d
        L86:
            r9.ILil(r11)     // Catch: java.lang.Throwable -> L26
            goto L4d
        L8a:
            r11 = r3
            goto La
        L8d:
            java.lang.String r11 = "FATAL! Couldn't extract the library from the APK!"
            r14.m15608IiL(r11)     // Catch: java.lang.Throwable -> L26
            java.util.zip.ZipFile r10 = r10.f33031IL1Iii     // Catch: java.io.IOException -> L97
            if (r10 == 0) goto L97
            goto L64
        L97:
            return
        L98:
            com.getkeepsafe.relinker.MissingLibraryException r11 = new com.getkeepsafe.relinker.MissingLibraryException     // Catch: java.lang.Throwable -> L26
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L26
            throw r11     // Catch: java.lang.Throwable -> L26
        L9e:
            r11 = move-exception
        L9f:
            if (r2 == 0) goto La8
            java.util.zip.ZipFile r10 = r2.f33031IL1Iii     // Catch: java.io.IOException -> La8
            if (r10 == 0) goto La8
            r10.close()     // Catch: java.io.IOException -> La8
        La8:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p1961iIl.IL1Iii.IL1Iii(android.content.Context, java.lang.String[], java.lang.String, java.io.File, 丨1丨iIl.I1I):void");
    }

    /* JADX INFO: renamed from: 丨1丨iIl.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C1129IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public ZipFile f33031IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public ZipEntry f33032ILil;

        public C1129IL1Iii(ZipFile zipFile, ZipEntry zipEntry) {
            this.f33031IL1Iii = zipFile;
            this.f33032ILil = zipEntry;
        }
    }

    public final long I1I(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                outputStream.flush();
                return j;
            }
            outputStream.write(bArr, 0, i);
            j += (long) i;
        }
    }

    public final void ILil(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final C1129IL1Iii m15612IL(Context context, String[] strArr, String str, I1I i1i) {
        int i;
        int i2 = 1;
        String[] strArrIlil = Ilil(context);
        int length = strArrIlil.length;
        int i3 = 0;
        ZipFile zipFile = null;
        while (i3 < length) {
            String str2 = strArrIlil[i3];
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                if (i4 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), i2);
                    break;
                } catch (IOException unused) {
                    i4 = i5;
                }
            }
            if (zipFile == null) {
                i = i2;
            } else {
                int i6 = 0;
                while (true) {
                    int i7 = i6 + 1;
                    if (i6 < 5) {
                        int length2 = strArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            String str3 = strArr[i8];
                            StringBuilder sb = new StringBuilder();
                            sb.append("lib");
                            char c = File.separatorChar;
                            sb.append(c);
                            sb.append(str3);
                            sb.append(c);
                            sb.append(str);
                            String string = sb.toString();
                            int i9 = i2;
                            Object[] objArr = new Object[2];
                            objArr[0] = string;
                            objArr[i9] = str2;
                            i1i.m15609L11I("Looking for %s in APK %s...", objArr);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                return new C1129IL1Iii(zipFile, entry);
                            }
                            i8++;
                            i2 = i9;
                        }
                        i6 = i7;
                    } else {
                        i = i2;
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i3++;
            i2 = i;
        }
        return null;
    }

    public final String[] Ilil(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr != null && strArr.length != 0) {
            String[] strArr2 = new String[strArr.length + 1];
            strArr2[0] = applicationInfo.sourceDir;
            System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
            return strArr2;
        }
        return new String[]{applicationInfo.sourceDir};
    }
}
