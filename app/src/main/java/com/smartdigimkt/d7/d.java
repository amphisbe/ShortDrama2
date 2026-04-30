package com.smartdigimkt.d7;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.d7.a;
import com.smartdigimkt.n8.l;
import com.smartdigimkt.w6.f;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class d {
    public static final String f = "about:blank";
    private static final String g = "sdm_internal_resouce";
    private static final String h = "sdm_custom_resouce";
    private static final String i = "sdm_internal_extra_resource";
    private static final String j = "sdm_internal_video_resource";
    private static final String k = "sdm_internal_html_resouce";
    private static final String l = "sdm_internal_html_template";
    private static volatile d m = null;
    public static final String n = "foldername";
    private Context b;
    private File c;
    private final String a = getClass().getSimpleName();
    ConcurrentHashMap<Integer, a> d = new ConcurrentHashMap<>();
    final long e = 172800000;

    public static d c() {
        if (m == null) {
            synchronized (d.class) {
                try {
                    if (m == null) {
                        m = new d();
                    }
                } finally {
                }
            }
        }
        return m;
    }

    public long a(int i2) {
        if (i2 == 1 || i2 == 4 || i2 == 5) {
            return com.smartdigimkt.k8.a.e().g() * 1024;
        }
        return 26214400L;
    }

    public void b(com.smartdigimkt.v6.a aVar, f fVar) {
        try {
            File file = new File(new File(this.c, k), aVar.f + "_" + fVar.L() + ".html");
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable unused) {
        }
    }

    public String d() {
        return this.c.getAbsolutePath();
    }

    public String a(String str, com.smartdigimkt.v6.a aVar, f fVar) {
        FileOutputStream fileOutputStream;
        File file = new File(this.c, k);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, aVar.f + "_" + fVar.L() + ".html");
        try {
            try {
                byte[] bytes = str.getBytes(com.smartdigimkt.b0.a.R1);
                fileOutputStream = new FileOutputStream(file2);
                try {
                    fileOutputStream.write(bytes, 0, bytes.length);
                    String string = file2.toURI().toString();
                    fileOutputStream.close();
                    return string;
                } catch (Throwable unused) {
                    str = "";
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    return str;
                }
            } catch (Throwable unused2) {
                fileOutputStream = null;
            }
        } catch (Throwable unused3) {
        }
    }

    public String d(int i2, String str) {
        return b(i2) + File.separator + c(i2, str);
    }

    private d() {
        Context contextK = com.smartdigimkt.m6.b.p().k();
        this.b = contextK;
        this.c = l.b(contextK);
    }

    public boolean e(int i2, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(d(i2, str)).exists();
    }

    public void b() {
        File[] fileArrListFiles;
        try {
            File file = new File(this.c, k);
            if (!file.exists() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                try {
                    if (file2.isFile() && System.currentTimeMillis() - file2.lastModified() > 86400000) {
                        file2.delete();
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public String c(int i2, String str) {
        if (i2 != 4) {
            if (i2 == 5) {
                return str + ".zip";
            }
            if (i2 != 6) {
                return str + ".0";
            }
        }
        return str;
    }

    public void a() {
        try {
            long jA = a(1);
            String strB = c().b(1);
            long jA2 = l.a(strB);
            if (jA2 <= 0 || jA2 <= jA * 1.5d) {
                return;
            }
            File[] fileArrListFiles = new File(strB).listFiles();
            ArrayList arrayList = new ArrayList();
            if (fileArrListFiles != null) {
                Collections.addAll(arrayList, fileArrListFiles);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (arrayList.size() > 0) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    File file = (File) arrayList.get(i2);
                    if (jCurrentTimeMillis - file.lastModified() > 172800000) {
                        try {
                            file.delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public FileInputStream b(int i2, String str) throws Throwable {
        InputStream inputStreamA;
        if (i2 != 4) {
            String strB = b(i2);
            if (TextUtils.isEmpty(strB)) {
                return null;
            }
            File file = new File(strB);
            if (!file.exists()) {
                file.mkdirs();
            }
            a aVarA = a(i2, file);
            if (aVarA != null) {
                try {
                    a.d dVarB = aVarA.b(str);
                    if (dVarB != null && (inputStreamA = dVarB.a(0)) != null) {
                        return (FileInputStream) inputStreamA;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return null;
        }
        try {
            return new FileInputStream(new File(d(4, str)));
        } catch (Throwable unused) {
            return null;
        }
    }

    public File a(com.smartdigimkt.v6.a aVar, f fVar) {
        File file = new File(new File(this.c, k), aVar.f + "_" + fVar.L() + ".html");
        if (file.exists()) {
            return file;
        }
        return null;
    }

    public String b(int i2) {
        String str;
        if (i2 == 1) {
            str = g;
        } else if (i2 == 3) {
            str = i;
        } else if (i2 == 4) {
            str = j;
        } else if (i2 != 5 && i2 != 6) {
            str = h;
        } else {
            str = l;
        }
        return new File(this.c, str).getAbsolutePath();
    }

    public String a(String str) {
        String strD = d(6, l.b(str));
        try {
            if (!new File(strD).exists()) {
                return "";
            }
            String str2 = strD + File.separator + "index.html";
            return !new File(str2).exists() ? "" : str2;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(int r6, java.lang.String r7, java.io.InputStream r8) throws java.lang.Throwable {
        /*
            r5 = this;
            r0 = 0
            if (r7 == 0) goto L81
            if (r8 != 0) goto L7
            goto L81
        L7:
            java.lang.String r1 = r5.b(r6)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L12
            return r0
        L12:
            java.io.File r2 = new java.io.File
            r2.<init>(r1)
            boolean r1 = r2.exists()
            if (r1 != 0) goto L20
            r2.mkdirs()
        L20:
            com.smartdigimkt.d7.a r6 = r5.a(r6, r2)
            if (r6 == 0) goto L81
            r1 = 0
            com.smartdigimkt.d7.a$d r2 = r6.b(r7)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L54
            if (r2 != 0) goto L57
            com.smartdigimkt.d7.a$b r6 = r6.a(r7)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L54
            if (r6 == 0) goto L5e
            java.io.OutputStream r1 = r6.c(r0)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r7 = 2048(0x800, float:2.87E-42)
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
        L3b:
            int r2 = r8.read(r7)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r3 = -1
            if (r2 == r3) goto L4d
            r1.write(r7, r0, r2)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            goto L3b
        L46:
            r6 = move-exception
            goto L7b
        L48:
            r7 = move-exception
            r4 = r1
            r1 = r6
            r6 = r4
            goto L63
        L4d:
            r6.b()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            r1.close()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            goto L5e
        L54:
            r7 = move-exception
            r6 = r1
            goto L63
        L57:
            java.io.InputStream r6 = r2.a(r0)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L54
            r6.close()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L54
        L5e:
            r0 = 1
            if (r1 == 0) goto L62
            goto L77
        L62:
            return r0
        L63:
            r7.toString()     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L74
            r1.a()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
            goto L74
        L6c:
            r7 = move-exception
            r1 = r6
            r6 = r7
            goto L7b
        L70:
            r7 = move-exception
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L6c
        L74:
            if (r6 == 0) goto L81
            r1 = r6
        L77:
            r1.close()     // Catch: java.io.IOException -> L81
            goto L81
        L7b:
            if (r1 == 0) goto L80
            r1.close()     // Catch: java.io.IOException -> L80
        L80:
            throw r6
        L81:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.d7.d.a(int, java.lang.String, java.io.InputStream):boolean");
    }

    private synchronized a a(int i2, File file) {
        a aVarA;
        aVarA = this.d.get(Integer.valueOf(i2));
        if (aVarA == null) {
            try {
                aVarA = a.a(file, 1, 1, a(i2));
                this.d.put(Integer.valueOf(i2), aVarA);
            } catch (Throwable th) {
                if (com.smartdigimkt.m6.b.p().D()) {
                    th.printStackTrace();
                }
            }
        }
        return aVarA;
    }

    public void a(int i2, String str) {
        File file;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (i2 != 4) {
                file = new File(b(i2) + File.separator + str + ".0");
            } else {
                file = new File(b(i2) + File.separator + str);
            }
            file.delete();
        } catch (Throwable unused) {
        }
    }
}
