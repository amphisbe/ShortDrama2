package com.smartdigimkt.d7;

import com.thinkup.core.common.n.mo;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class a implements Closeable, AutoCloseable {
    static final String n = "journal";
    static final String o = "journal.tmp";
    static final String p = "libcore.io.DiskLruCache";
    static final String q = "1";
    static final long r = -1;
    private static final String s = "CLEAN";
    private static final String t = "DIRTY";
    private static final String u = "REMOVE";
    private static final String v = "READ";
    private static final Charset w = Charset.forName("UTF-8");
    private static final int x = 8192;
    private final File a;
    private final File b;
    private final File c;
    private final int d;
    private final long e;
    private final int f;
    private Writer h;
    private int j;
    private long g = 0;
    private final LinkedHashMap<String, c> i = new LinkedHashMap<>(0, 0.75f, true);
    private long k = 0;
    private final ExecutorService l = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    private final Callable<Void> m = new CallableC0726a();

    /* JADX INFO: renamed from: com.smartdigimkt.d7.a$a, reason: collision with other inner class name */
    public class CallableC0726a implements Callable<Void> {
        public CallableC0726a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (a.this) {
                try {
                    if (a.this.h == null) {
                        return null;
                    }
                    a.this.m();
                    if (a.this.g()) {
                        a.this.k();
                        a.this.j = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final class b {
        private final c a;
        private boolean b;

        /* JADX INFO: renamed from: com.smartdigimkt.d7.a$b$a, reason: collision with other inner class name */
        public class C0727a extends FilterOutputStream implements AutoCloseable {
            public /* synthetic */ C0727a(b bVar, OutputStream outputStream, CallableC0726a callableC0726a) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    b.this.b = true;
                }
            }

            private C0727a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    b.this.b = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    b.this.b = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    b.this.b = true;
                }
            }
        }

        public /* synthetic */ b(a aVar, c cVar, CallableC0726a callableC0726a) {
            this(cVar);
        }

        public InputStream b(int i) throws IOException {
            synchronized (a.this) {
                try {
                    if (this.a.d != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.a.c) {
                        return null;
                    }
                    return new FileInputStream(this.a.a(i));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private b(c cVar) {
            this.a = cVar;
        }

        public OutputStream c(int i) throws IOException {
            C0727a c0727a;
            synchronized (a.this) {
                try {
                    if (this.a.d != this) {
                        throw new IllegalStateException();
                    }
                    c0727a = new C0727a(this, new FileOutputStream(this.a.b(i)), null);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c0727a;
        }

        public String a(int i) throws IOException {
            InputStream inputStreamB = b(i);
            if (inputStreamB != null) {
                return a.b(inputStreamB);
            }
            return null;
        }

        public void a(int i, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter;
            OutputStreamWriter outputStreamWriter2 = null;
            try {
                outputStreamWriter = new OutputStreamWriter(c(i), a.w);
            } catch (Throwable th) {
                th = th;
            }
            try {
                outputStreamWriter.write(str);
                a.a(outputStreamWriter);
            } catch (Throwable th2) {
                th = th2;
                outputStreamWriter2 = outputStreamWriter;
                a.a(outputStreamWriter2);
                throw th;
            }
        }

        public void b() throws IOException {
            if (this.b) {
                a.this.a(this, false);
                a.this.d(this.a.a);
            } else {
                a.this.a(this, true);
            }
        }

        public void a() throws IOException {
            a.this.a(this, false);
        }
    }

    public final class c {
        private final String a;
        private final long[] b;
        private boolean c;
        private b d;
        private long e;

        public /* synthetic */ c(a aVar, String str, CallableC0726a callableC0726a) {
            this(str);
        }

        private c(String str) {
            this.a = str;
            this.b = new long[a.this.f];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(String[] strArr) throws IOException {
            if (strArr.length != a.this.f) {
                throw a(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.b[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw a(strArr);
                }
            }
        }

        public String a() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        public File b(int i) {
            return new File(a.this.a, this.a + mo.ono + i + ".tmp");
        }

        private IOException a(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File a(int i) {
            return new File(a.this.a, this.a + mo.ono + i);
        }
    }

    public final class d implements Closeable, AutoCloseable {
        private final String a;
        private final long b;
        private final InputStream[] c;

        public /* synthetic */ d(a aVar, String str, long j, InputStream[] inputStreamArr, CallableC0726a callableC0726a) {
            this(str, j, inputStreamArr);
        }

        public b a() throws IOException {
            return a.this.a(this.a, this.b);
        }

        private d(String str, long j, InputStream[] inputStreamArr) {
            this.a = str;
            this.b = j;
            this.c = inputStreamArr;
        }

        public InputStream a(int i) {
            return this.c[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.c) {
                a.a((Closeable) inputStream);
            }
        }

        public String b(int i) throws IOException {
            return a.b(a(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void k() throws IOException {
        try {
            Writer writer = this.h;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(this.c), 8192);
            bufferedWriter.write(p);
            bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
            bufferedWriter.write("1");
            bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
            bufferedWriter.write(Integer.toString(this.d));
            bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
            bufferedWriter.write(Integer.toString(this.f));
            bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
            bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
            for (c cVar : this.i.values()) {
                if (cVar.d != null) {
                    bufferedWriter.write("DIRTY " + cVar.a + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + cVar.a + cVar.a() + '\n');
                }
            }
            bufferedWriter.close();
            this.c.renameTo(this.b);
            this.h = new BufferedWriter(new FileWriter(this.b, true), 8192);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.h == null) {
                return;
            }
            for (c cVar : new ArrayList(this.i.values())) {
                if (cVar.d != null) {
                    cVar.d.a();
                }
            }
            m();
            this.h.close();
            this.h = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long l() {
        return this.g;
    }

    private static void b(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static String c(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder(80);
        while (true) {
            int i = inputStream.read();
            if (i == -1) {
                throw new EOFException();
            }
            if (i == 10) {
                int length = sb.length();
                if (length > 0) {
                    int i2 = length - 1;
                    if (sb.charAt(i2) == '\r') {
                        sb.setLength(i2);
                    }
                }
                return sb.toString();
            }
            sb.append((char) i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        int i = this.j;
        return i >= 2000 && i >= this.i.size();
    }

    private void i() throws IOException {
        b(this.c);
        Iterator<c> it = this.i.values().iterator();
        while (it.hasNext()) {
            c next = it.next();
            int i = 0;
            if (next.d == null) {
                while (i < this.f) {
                    this.g += next.b[i];
                    i++;
                }
            } else {
                next.d = null;
                while (i < this.f) {
                    b(next.a(i));
                    b(next.b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    private void j() throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(this.b), 8192);
        try {
            String strC = c(bufferedInputStream);
            String strC2 = c(bufferedInputStream);
            String strC3 = c(bufferedInputStream);
            String strC4 = c(bufferedInputStream);
            String strC5 = c(bufferedInputStream);
            if (!p.equals(strC) || !"1".equals(strC2) || !Integer.toString(this.d).equals(strC3) || !Integer.toString(this.f).equals(strC4) || !"".equals(strC5)) {
                throw new IOException("unexpected journal header: [" + strC + ", " + strC2 + ", " + strC4 + ", " + strC5 + "]");
            }
            while (true) {
                try {
                    c(c(bufferedInputStream));
                } catch (EOFException unused) {
                    return;
                }
            }
        } finally {
            a((Closeable) bufferedInputStream);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() throws IOException {
        while (this.g > this.e) {
            d(this.i.entrySet().iterator().next().getKey());
        }
    }

    public synchronized boolean d(String str) throws IOException {
        try {
            b();
            e(str);
            c cVar = this.i.get(str);
            if (cVar != null && cVar.d == null) {
                for (int i = 0; i < this.f; i++) {
                    File fileA = cVar.a(i);
                    if (!fileA.delete()) {
                        throw new IOException("failed to delete " + fileA);
                    }
                    this.g -= cVar.b[i];
                    cVar.b[i] = 0;
                }
                this.j++;
                this.h.append((CharSequence) ("REMOVE " + str + '\n'));
                this.i.remove(str);
                if (g()) {
                    this.l.submit(this.m);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    public File e() {
        return this.a;
    }

    public boolean f() {
        return this.h == null;
    }

    public long h() {
        return this.e;
    }

    private a(File file, int i, int i2, long j) {
        this.a = file;
        this.d = i;
        this.b = new File(file, n);
        this.c = new File(file, o);
        this.f = i2;
        this.e = j;
    }

    private void e(String str) {
        if (str.contains(" ") || str.contains(IOUtils.LINE_SEPARATOR_UNIX) || str.contains("\r")) {
            throw new IllegalArgumentException("keys must not contain spaces or newlines: \"" + str + "\"");
        }
    }

    public synchronized d b(String str) throws Throwable {
        Throwable th;
        try {
            try {
                b();
                e(str);
                c cVar = this.i.get(str);
                if (cVar == null) {
                    return null;
                }
                if (!cVar.c) {
                    return null;
                }
                InputStream[] inputStreamArr = new InputStream[this.f];
                for (int i = 0; i < this.f; i++) {
                    try {
                        try {
                            inputStreamArr[i] = new FileInputStream(cVar.a(i));
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                }
                this.j++;
                this.h.append((CharSequence) ("READ " + str + '\n'));
                if (g()) {
                    this.l.submit(this.m);
                }
                this.h.flush();
                return new d(this, str, cVar.e, inputStreamArr, null);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        th = th;
        throw th;
    }

    private static <T> T[] a(T[] tArr, int i, int i2) {
        int length = tArr.length;
        if (i > i2) {
            throw new IllegalArgumentException();
        }
        if (i >= 0 && i <= length) {
            int i3 = i2 - i;
            int iMin = Math.min(i3, length - i);
            T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i3));
            System.arraycopy(tArr, i, tArr2, 0, iMin);
            return tArr2;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    private void c(String str) throws IOException {
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length >= 2) {
            String str2 = strArrSplit[1];
            if (strArrSplit[0].equals(u) && strArrSplit.length == 2) {
                this.i.remove(str2);
                return;
            }
            c cVar = this.i.get(str2);
            CallableC0726a callableC0726a = null;
            if (cVar == null) {
                cVar = new c(this, str2, callableC0726a);
                this.i.put(str2, cVar);
            }
            if (strArrSplit[0].equals(s) && strArrSplit.length == this.f + 2) {
                cVar.c = true;
                cVar.d = null;
                cVar.b((String[]) a(strArrSplit, 2, strArrSplit.length));
                return;
            } else if (strArrSplit[0].equals(t) && strArrSplit.length == 2) {
                cVar.d = new b(this, cVar, callableC0726a);
                return;
            } else {
                if (strArrSplit[0].equals(v) && strArrSplit.length == 2) {
                    return;
                }
                throw new IOException("unexpected journal line: " + str);
            }
        }
        throw new IOException("unexpected journal line: " + str);
    }

    public static String a(Reader reader) throws IOException {
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[1024];
            while (true) {
                int i = reader.read(cArr);
                if (i != -1) {
                    stringWriter.write(cArr, 0, i);
                } else {
                    String string = stringWriter.toString();
                    reader.close();
                    return string;
                }
            }
        } catch (Throwable th) {
            reader.close();
            throw th;
        }
    }

    private void b() {
        if (this.h == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public synchronized void d() throws IOException {
        b();
        m();
        this.h.flush();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(InputStream inputStream) throws IOException {
        return a((Reader) new InputStreamReader(inputStream, w));
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static void a(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    a(file2);
                }
                if (!file2.delete()) {
                    throw new IOException("failed to delete file: " + file2);
                }
            }
            return;
        }
        throw new IllegalArgumentException("not a directory: " + file);
    }

    public void c() throws IOException {
        close();
        a(this.a);
    }

    public static a a(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 > 0) {
            a aVar = new a(file, i, i2, j);
            if (aVar.b.exists()) {
                try {
                    aVar.j();
                    aVar.i();
                    aVar.h = new BufferedWriter(new FileWriter(aVar.b, true), 8192);
                    return aVar;
                } catch (IOException unused) {
                    aVar.c();
                }
            }
            file.mkdirs();
            a aVar2 = new a(file, i, i2, j);
            aVar2.k();
            return aVar2;
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    public b a(String str) throws IOException {
        return a(str, -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized b a(String str, long j) throws IOException {
        b();
        e(str);
        c cVar = this.i.get(str);
        CallableC0726a callableC0726a = null;
        if (j != -1 && (cVar == null || cVar.e != j)) {
            return null;
        }
        if (cVar != null) {
            if (cVar.d != null) {
                return null;
            }
        } else {
            cVar = new c(this, str, callableC0726a);
            this.i.put(str, cVar);
        }
        b bVar = new b(this, cVar, callableC0726a);
        cVar.d = bVar;
        this.h.write("DIRTY " + str + '\n');
        this.h.flush();
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(b bVar, boolean z) throws IOException {
        try {
            c cVar = bVar.a;
            if (cVar.d == bVar) {
                if (z && !cVar.c) {
                    for (int i = 0; i < this.f; i++) {
                        if (!cVar.b(i).exists()) {
                            bVar.a();
                            throw new IllegalStateException("edit didn't create file " + i);
                        }
                    }
                }
                for (int i2 = 0; i2 < this.f; i2++) {
                    File fileB = cVar.b(i2);
                    if (z) {
                        if (fileB.exists()) {
                            File fileA = cVar.a(i2);
                            fileB.renameTo(fileA);
                            long j = cVar.b[i2];
                            long length = fileA.length();
                            cVar.b[i2] = length;
                            this.g = (this.g - j) + length;
                        }
                    } else {
                        b(fileB);
                    }
                }
                this.j++;
                cVar.d = null;
                if (!(cVar.c | z)) {
                    this.i.remove(cVar.a);
                    this.h.write("REMOVE " + cVar.a + '\n');
                } else {
                    cVar.c = true;
                    this.h.write("CLEAN " + cVar.a + cVar.a() + '\n');
                    if (z) {
                        long j2 = this.k;
                        this.k = 1 + j2;
                        cVar.e = j2;
                    }
                }
                this.h.flush();
                if (this.g > this.e || g()) {
                    this.l.submit(this.m);
                }
            } else {
                throw new IllegalStateException();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
