package com.inmobi.media;

import com.safedk.android.internal.partials.InMobiFilesBridge;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class S3 implements Closeable, AutoCloseable {
    public static final Pattern p = Pattern.compile("[a-z0-9_-]{1,64}");
    public static final N3 q = new N3();
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final long f;
    public final of g;
    public BufferedWriter j;
    public int l;
    public long i = 0;
    public final LinkedHashMap k = new LinkedHashMap(0, 0.75f, true);
    public long m = 0;
    public final ThreadPoolExecutor n = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    public final M3 o = new M3(this);
    public final int e = 1;
    public final int h = 2;

    public static void a(S3 s3, P3 p3, boolean z) {
        synchronized (s3) {
            Q3 q3 = p3.a;
            if (q3.d != p3) {
                throw new IllegalStateException("CurrentEditor of Entry didn't match with CurrentEditor instance.");
            }
            if (z && !q3.c) {
                for (int i = 0; i < s3.h; i++) {
                    if (!p3.b[i]) {
                        a(p3.d, p3, false);
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                    if (!q3.b(i).exists()) {
                        a(p3.d, p3, false);
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < s3.h; i2++) {
                File fileB = q3.b(i2);
                if (z) {
                    if (fileB.exists()) {
                        File fileA = q3.a(i2);
                        fileB.renameTo(fileA);
                        long j = q3.b[i2];
                        long length = fileA.length();
                        q3.b[i2] = length;
                        s3.i = (s3.i - j) + length;
                    }
                } else if (fileB.exists() && !fileB.delete()) {
                    throw new IOException();
                }
            }
            s3.l++;
            q3.d = null;
            if (q3.c || z) {
                q3.c = true;
                BufferedWriter bufferedWriter = s3.j;
                StringBuilder sb = new StringBuilder("CLEAN ");
                sb.append(q3.a);
                StringBuilder sb2 = new StringBuilder();
                for (long j2 : q3.b) {
                    sb2.append(' ');
                    sb2.append(j2);
                }
                sb.append(sb2.toString());
                sb.append('\n');
                bufferedWriter.write(sb.toString());
                if (z) {
                    s3.m++;
                }
            } else {
                s3.k.remove(q3.a);
                s3.j.write("REMOVE " + q3.a + '\n');
            }
            s3.j.flush();
            if (s3.i > s3.f || s3.a()) {
                s3.n.submit(s3.o);
            }
        }
    }

    public final void b() throws IOException {
        File file = this.c;
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
        Iterator it = this.k.values().iterator();
        while (it.hasNext()) {
            Q3 q3 = (Q3) it.next();
            int i = 0;
            if (q3.d == null) {
                while (i < this.h) {
                    this.i += q3.b[i];
                    i++;
                }
            } else {
                q3.d = null;
                while (i < this.h) {
                    File fileA = q3.a(i);
                    if (fileA.exists() && !fileA.delete()) {
                        throw new IOException();
                    }
                    File fileB = q3.b(i);
                    if (fileB.exists() && !fileB.delete()) {
                        throw new IOException();
                    }
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void c() {
        Fd fd = new Fd(new FileInputStream(this.b), Ge.a);
        try {
            String strA = fd.a();
            String strA2 = fd.a();
            String strA3 = fd.a();
            String strA4 = fd.a();
            String strA5 = fd.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.e).equals(strA3) || !Integer.toString(this.h).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    c(fd.a());
                    i++;
                } catch (EOFException unused) {
                    this.l = i - this.k.size();
                    Ge.a(fd);
                    return;
                }
            }
        } catch (Throwable th) {
            Ge.a(fd);
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.j == null) {
                return;
            }
            Iterator it = new ArrayList(this.k.values()).iterator();
            while (it.hasNext()) {
                P3 p3 = ((Q3) it.next()).d;
                if (p3 != null) {
                    a(p3.d, p3, false);
                }
            }
            while (this.i > this.f) {
                d((String) ((Map.Entry) this.k.entrySet().iterator().next()).getKey());
            }
            this.j.close();
            this.j = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d() {
        try {
            BufferedWriter bufferedWriter = this.j;
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(InMobiFilesBridge.fileOutputStreamCtor(this.c), Ge.a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter2.write("1");
                bufferedWriter2.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter2.write(Integer.toString(this.e));
                bufferedWriter2.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter2.write(Integer.toString(this.h));
                bufferedWriter2.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter2.write(IOUtils.LINE_SEPARATOR_UNIX);
                for (Q3 q3 : this.k.values()) {
                    if (q3.d != null) {
                        bufferedWriter2.write("DIRTY " + q3.a + '\n');
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("CLEAN ");
                        sb.append(q3.a);
                        StringBuilder sb2 = new StringBuilder();
                        for (long j : q3.b) {
                            sb2.append(' ');
                            sb2.append(j);
                        }
                        sb.append(sb2.toString());
                        sb.append('\n');
                        bufferedWriter2.write(sb.toString());
                    }
                }
                bufferedWriter2.close();
                if (this.b.exists()) {
                    File file = this.b;
                    File file2 = this.d;
                    if (file2.exists() && !file2.delete()) {
                        throw new IOException();
                    }
                    if (!file.renameTo(file2)) {
                        throw new IOException();
                    }
                }
                if (!this.c.renameTo(this.b)) {
                    throw new IOException();
                }
                this.d.delete();
                this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), Ge.a));
            } catch (Throwable th) {
                bufferedWriter2.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public S3(File file, long j, of ofVar) {
        this.a = file;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.f = j;
        this.g = ofVar;
    }

    public final void c(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf != -1) {
            int i = iIndexOf + 1;
            int iIndexOf2 = str.indexOf(32, i);
            if (iIndexOf2 == -1) {
                strSubstring = str.substring(i);
                if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                    this.k.remove(strSubstring);
                    return;
                }
            } else {
                strSubstring = str.substring(i, iIndexOf2);
            }
            Q3 q3 = (Q3) this.k.get(strSubstring);
            if (q3 == null) {
                q3 = new Q3(this, strSubstring);
                this.k.put(strSubstring, q3);
            }
            if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
                String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
                q3.c = true;
                q3.d = null;
                if (strArrSplit.length == q3.e.h) {
                    for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                        try {
                            q3.b[i2] = Long.parseLong(strArrSplit[i2]);
                        } catch (NumberFormatException unused) {
                            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
                        }
                    }
                    return;
                }
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                q3.d = new P3(this, q3);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    public final synchronized R3 b(String key) {
        InputStream inputStream;
        synchronized (this) {
            if (this.j != null) {
                if (p.matcher(key).matches()) {
                    Q3 q3 = (Q3) this.k.get(key);
                    if (q3 == null) {
                        return null;
                    }
                    if (!q3.c) {
                        return null;
                    }
                    InputStream[] inputStreamArr = new InputStream[this.h];
                    for (int i = 0; i < this.h; i++) {
                        try {
                            inputStreamArr[i] = new FileInputStream(q3.a(i));
                        } catch (FileNotFoundException unused) {
                            if (this.g != null) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("urlKey", key));
                                Pd pd = Pd.a;
                                Pd.b("ResourceDiskCacheFileMissing", mapMutableMapOf, Td.a);
                            }
                            for (int i2 = 0; i2 < this.h && (inputStream = inputStreamArr[i2]) != null; i2++) {
                                Ge.a(inputStream);
                            }
                            return null;
                        }
                    }
                    this.l++;
                    this.j.append((CharSequence) ("READ " + key + '\n'));
                    if (a()) {
                        this.n.submit(this.o);
                    }
                    return new R3(inputStreamArr);
                }
                throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + key + "\"");
            }
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized void d(String str) {
        if (this.j != null) {
            if (p.matcher(str).matches()) {
                Q3 q3 = (Q3) this.k.get(str);
                if (q3 != null && q3.d == null) {
                    for (int i = 0; i < this.h; i++) {
                        File file = q3.a(i);
                        if (this.g != null) {
                            Intrinsics.checkNotNullParameter(file, "file");
                            if (str != null && i == 0) {
                                String str2 = "";
                                try {
                                    String strA = Ge.a(new InputStreamReader(new FileInputStream(file), Ge.b));
                                    Intrinsics.checkNotNullExpressionValue(strA, "readFully(...)");
                                    str2 = strA;
                                } catch (Exception unused) {
                                }
                                Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("urlKey", str), TuplesKt.to("url", str2));
                                Pd pd = Pd.a;
                                Pd.b("ResourceDiskCacheFileEvicted", mapMutableMapOf, Td.a);
                            }
                        }
                        if (file.exists() && !file.delete()) {
                            throw new IOException("failed to delete " + file);
                        }
                        long j = this.i;
                        long[] jArr = q3.b;
                        this.i = j - jArr[i];
                        jArr[i] = 0;
                    }
                    this.l++;
                    this.j.append((CharSequence) ("REMOVE " + str + '\n'));
                    this.k.remove(str);
                    if (a()) {
                        this.n.submit(this.o);
                    }
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
        }
        throw new IllegalStateException("cache is closed");
    }

    public final P3 a(String str) {
        synchronized (this) {
            try {
                if (this.j != null) {
                    if (p.matcher(str).matches()) {
                        Q3 q3 = (Q3) this.k.get(str);
                        if (q3 == null) {
                            q3 = new Q3(this, str);
                            this.k.put(str, q3);
                        } else if (q3.d != null) {
                            return null;
                        }
                        P3 p3 = new P3(this, q3);
                        q3.d = p3;
                        this.j.write("DIRTY " + str + '\n');
                        this.j.flush();
                        return p3;
                    }
                    throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
                }
                throw new IllegalStateException("cache is closed");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean a() {
        int i = this.l;
        return i >= 2000 && i >= this.k.size();
    }
}
