package p040L111;

import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ILil implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Writer f965I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final int f966IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final File f968L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final int f22063LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final File f969LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final File f972ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public long f973lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f974li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final File f975;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public long f970iI1iI = 0;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final LinkedHashMap f967ILLIi = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public long f22065iIilII1 = 0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final ThreadPoolExecutor f22064i1 = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0033ILil(null));

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final Callable f971ili11 = new IL1Iii();

    public final class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f22066I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final IL f22067IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final boolean[] f22068ILil;

        public /* synthetic */ I1I(ILil iLil, IL il2, IL1Iii iL1Iii) {
            this(il2);
        }

        public I1I(IL il2) {
            this.f22067IL1Iii = il2;
            this.f22068ILil = il2.f22072Ilil ? null : new boolean[ILil.this.f22063LLL];
        }

        public void IL1Iii() {
            ILil.this.Lil(this, false);
        }

        public void ILil() {
            if (this.f22066I1I) {
                return;
            }
            try {
                IL1Iii();
            } catch (IOException unused) {
            }
        }

        public void Ilil() {
            ILil.this.Lil(this, true);
            this.f22066I1I = true;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public File m1335lLi1LL(int i) {
            File fileILL;
            synchronized (ILil.this) {
                try {
                    if (this.f22067IL1Iii.f981lLi1LL != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f22067IL1Iii.f22072Ilil) {
                        this.f22068ILil[i] = true;
                    }
                    fileILL = this.f22067IL1Iii.ILL(i);
                    ILil.this.f972ill.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fileILL;
        }
    }

    public class IL1Iii implements Callable {
        public IL1Iii() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (ILil.this) {
                try {
                    if (ILil.this.f965I1L11L == null) {
                        return null;
                    }
                    ILil.this.m1328L1l();
                    if (ILil.this.m13331()) {
                        ILil.this.m1332LLlI1();
                        ILil.this.f974li11 = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1.ILil$ILil, reason: collision with other inner class name */
    public static final class ThreadFactoryC0033ILil implements ThreadFactory {
        public ThreadFactoryC0033ILil() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        public /* synthetic */ ThreadFactoryC0033ILil(IL1Iii iL1Iii) {
            this();
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1.ILil$I丨L, reason: invalid class name */
    public final class IL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public File[] f22069I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f22070IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long[] f22071ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public boolean f22072Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public File[] f978IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public long f980iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public I1I f981lLi1LL;

        public /* synthetic */ IL(ILil iLil, String str, IL1Iii iL1Iii) {
            this(str);
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public final void m1341ILl(String[] strArr) throws IOException {
            if (strArr.length != ILil.this.f22063LLL) {
                throw m1343lIiI(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.f22071ILil[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw m1343lIiI(strArr);
                }
            }
        }

        public IL(String str) {
            this.f22070IL1Iii = str;
            this.f22071ILil = new long[ILil.this.f22063LLL];
            this.f22069I1I = new File[ILil.this.f22063LLL];
            this.f978IL = new File[ILil.this.f22063LLL];
            StringBuilder sb = new StringBuilder(str);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            int length = sb.length();
            for (int i = 0; i < ILil.this.f22063LLL; i++) {
                sb.append(i);
                this.f22069I1I[i] = new File(ILil.this.f972ill, sb.toString());
                sb.append(".tmp");
                this.f978IL[i] = new File(ILil.this.f972ill, sb.toString());
                sb.setLength(length);
            }
        }

        public File ILL(int i) {
            return this.f978IL[i];
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public String m1342Ll1() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.f22071ILil) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public final IOException m1343lIiI(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public File m1344il(int i) {
            return this.f22069I1I[i];
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1.ILil$l丨Li1LL, reason: invalid class name */
    public final class lLi1LL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final long[] f22073I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f22074IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f22075ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final File[] f982IL;

        public /* synthetic */ lLi1LL(ILil iLil, String str, long j, File[] fileArr, long[] jArr, IL1Iii iL1Iii) {
            this(str, j, fileArr, jArr);
        }

        public lLi1LL(String str, long j, File[] fileArr, long[] jArr) {
            this.f22074IL1Iii = str;
            this.f22075ILil = j;
            this.f982IL = fileArr;
            this.f22073I1I = jArr;
        }

        public File IL1Iii(int i) {
            return this.f982IL[i];
        }
    }

    public final synchronized void Lil(I1I i1i, boolean z) {
        IL il2 = i1i.f22067IL1Iii;
        if (il2.f981lLi1LL != i1i) {
            throw new IllegalStateException();
        }
        if (z && !il2.f22072Ilil) {
            for (int i = 0; i < this.f22063LLL; i++) {
                if (!i1i.f22068ILil[i]) {
                    i1i.IL1Iii();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!il2.ILL(i).exists()) {
                    i1i.IL1Iii();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.f22063LLL; i2++) {
            File fileILL = il2.ILL(i2);
            if (!z) {
                m1324lIlii(fileILL);
            } else if (fileILL.exists()) {
                File fileM1344il = il2.m1344il(i2);
                fileILL.renameTo(fileM1344il);
                long j = il2.f22071ILil[i2];
                long length = fileM1344il.length();
                il2.f22071ILil[i2] = length;
                this.f970iI1iI = (this.f970iI1iI - j) + length;
            }
        }
        this.f974li11++;
        il2.f981lLi1LL = null;
        if (il2.f22072Ilil || z) {
            il2.f22072Ilil = true;
            this.f965I1L11L.append((CharSequence) "CLEAN");
            this.f965I1L11L.append(' ');
            this.f965I1L11L.append((CharSequence) il2.f22070IL1Iii);
            this.f965I1L11L.append((CharSequence) il2.m1342Ll1());
            this.f965I1L11L.append('\n');
            if (z) {
                long j2 = this.f22065iIilII1;
                this.f22065iIilII1 = 1 + j2;
                il2.f980iILLL1 = j2;
            }
        } else {
            this.f967ILLIi.remove(il2.f22070IL1Iii);
            this.f965I1L11L.append((CharSequence) "REMOVE");
            this.f965I1L11L.append(' ');
            this.f965I1L11L.append((CharSequence) il2.f22070IL1Iii);
            this.f965I1L11L.append('\n');
        }
        I11li1(this.f965I1L11L);
        if (this.f970iI1iI > this.f973lliiI1 || m13331()) {
            this.f22064i1.submit(this.f971ili11);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f965I1L11L == null) {
                return;
            }
            for (IL il2 : new ArrayList(this.f967ILLIi.values())) {
                if (il2.f981lLi1LL != null) {
                    il2.f981lLi1LL.IL1Iii();
                }
            }
            m1328L1l();
            m1319ILl(this.f965I1L11L);
            this.f965I1L11L = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized I1I iIlLiL(String str, long j) {
        m1327Ll1();
        IL il2 = (IL) this.f967ILLIi.get(str);
        IL1Iii iL1Iii = null;
        if (j != -1 && (il2 == null || il2.f980iILLL1 != j)) {
            return null;
        }
        if (il2 == null) {
            il2 = new IL(this, str, iL1Iii);
            this.f967ILLIi.put(str, il2);
        } else if (il2.f981lLi1LL != null) {
            return null;
        }
        I1I i1i = new I1I(this, il2, iL1Iii);
        il2.f981lLi1LL = i1i;
        this.f965I1L11L.append((CharSequence) "DIRTY");
        this.f965I1L11L.append(' ');
        this.f965I1L11L.append((CharSequence) str);
        this.f965I1L11L.append('\n');
        I11li1(this.f965I1L11L);
        return i1i;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public synchronized lLi1LL m1330l(String str) {
        Throwable th;
        try {
            try {
                m1327Ll1();
                IL il2 = (IL) this.f967ILLIi.get(str);
                if (il2 == null) {
                    return null;
                }
                if (!il2.f22072Ilil) {
                    return null;
                }
                for (File file : il2.f22069I1I) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                this.f974li11++;
                this.f965I1L11L.append((CharSequence) "READ");
                this.f965I1L11L.append(' ');
                this.f965I1L11L.append((CharSequence) str);
                this.f965I1L11L.append('\n');
                if (m13331()) {
                    this.f22064i1.submit(this.f971ili11);
                }
                return new lLi1LL(this, str, il2.f980iILLL1, il2.f22069I1I, il2.f22071ILil, null);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        th = th;
        throw th;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public synchronized boolean m1331(String str) {
        try {
            m1327Ll1();
            IL il2 = (IL) this.f967ILLIi.get(str);
            if (il2 != null && il2.f981lLi1LL == null) {
                for (int i = 0; i < this.f22063LLL; i++) {
                    File fileM1344il = il2.m1344il(i);
                    if (fileM1344il.exists() && !fileM1344il.delete()) {
                        throw new IOException("failed to delete " + fileM1344il);
                    }
                    this.f970iI1iI -= il2.f22071ILil[i];
                    il2.f22071ILil[i] = 0;
                }
                this.f974li11++;
                this.f965I1L11L.append((CharSequence) "REMOVE");
                this.f965I1L11L.append(' ');
                this.f965I1L11L.append((CharSequence) str);
                this.f965I1L11L.append('\n');
                this.f967ILLIi.remove(str);
                if (m13331()) {
                    this.f22064i1.submit(this.f971ili11);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final synchronized void m1332LLlI1() {
        try {
            Writer writer = this.f965I1L11L;
            if (writer != null) {
                m1319ILl(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f968L11), p040L111.IL.f22077IL1Iii));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter.write("1");
                bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter.write(Integer.toString(this.f966IIiI));
                bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter.write(Integer.toString(this.f22063LLL));
                bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
                for (IL il2 : this.f967ILLIi.values()) {
                    if (il2.f981lLi1LL != null) {
                        bufferedWriter.write("DIRTY " + il2.f22070IL1Iii + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + il2.f22070IL1Iii + il2.m1342Ll1() + '\n');
                    }
                }
                m1319ILl(bufferedWriter);
                if (this.f975.exists()) {
                    llI(this.f975, this.f969LlIl, true);
                }
                llI(this.f968L11, this.f975, false);
                this.f969LlIl.delete();
                this.f965I1L11L = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f975, true), p040L111.IL.f22077IL1Iii));
            } catch (Throwable th) {
                m1319ILl(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public ILil(File file, int i, int i2, long j) {
        this.f972ill = file;
        this.f966IIiI = i;
        this.f975 = new File(file, "journal");
        this.f968L11 = new File(file, "journal.tmp");
        this.f969LlIl = new File(file, "journal.bkp");
        this.f22063LLL = i2;
        this.f973lliiI1 = j;
    }

    public static void I11li1(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m1319ILl(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static ILil m1322LlLLL(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                llI(file2, file3, false);
            }
        }
        ILil iLil = new ILil(file, i, i2, j);
        if (iLil.f975.exists()) {
            try {
                iLil.LL1IL();
                iLil.m1329lIII();
                return iLil;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                iLil.LlLI1();
            }
        }
        file.mkdirs();
        ILil iLil2 = new ILil(file, i, i2, j);
        iLil2.m1332LLlI1();
        return iLil2;
    }

    public static void llI(File file, File file2, boolean z) throws IOException {
        if (z) {
            m1324lIlii(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m1326L111(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f967ILLIi.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        IL il2 = (IL) this.f967ILLIi.get(strSubstring);
        IL1Iii iL1Iii = null;
        if (il2 == null) {
            il2 = new IL(this, strSubstring, iL1Iii);
            this.f967ILLIi.put(strSubstring, il2);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            il2.f22072Ilil = true;
            il2.f981lLi1LL = null;
            il2.m1341ILl(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            il2.f981lLi1LL = new I1I(this, il2, iL1Iii);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    public final void LL1IL() {
        p040L111.I1I i1i = new p040L111.I1I(new FileInputStream(this.f975), p040L111.IL.f22077IL1Iii);
        try {
            String strIlil = i1i.Ilil();
            String strIlil2 = i1i.Ilil();
            String strIlil3 = i1i.Ilil();
            String strIlil4 = i1i.Ilil();
            String strIlil5 = i1i.Ilil();
            if (!"libcore.io.DiskLruCache".equals(strIlil) || !"1".equals(strIlil2) || !Integer.toString(this.f966IIiI).equals(strIlil3) || !Integer.toString(this.f22063LLL).equals(strIlil4) || !"".equals(strIlil5)) {
                throw new IOException("unexpected journal header: [" + strIlil + ", " + strIlil2 + ", " + strIlil4 + ", " + strIlil5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m1326L111(i1i.Ilil());
                    i++;
                } catch (EOFException unused) {
                    this.f974li11 = i - this.f967ILLIi.size();
                    if (i1i.m1318IL()) {
                        m1332LLlI1();
                    } else {
                        this.f965I1L11L = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f975, true), p040L111.IL.f22077IL1Iii));
                    }
                    p040L111.IL.IL1Iii(i1i);
                    return;
                }
            }
        } catch (Throwable th) {
            p040L111.IL.IL1Iii(i1i);
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m1327Ll1() {
        if (this.f965I1L11L == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m1328L1l() {
        while (this.f970iI1iI > this.f973lliiI1) {
            m1331((String) ((Map.Entry) this.f967ILLIi.entrySet().iterator().next()).getKey());
        }
    }

    public I1I iIi1(String str) {
        return iIlLiL(str, -1L);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m1329lIII() throws IOException {
        m1324lIlii(this.f968L11);
        Iterator it = this.f967ILLIi.values().iterator();
        while (it.hasNext()) {
            IL il2 = (IL) it.next();
            int i = 0;
            if (il2.f981lLi1LL == null) {
                while (i < this.f22063LLL) {
                    this.f970iI1iI += il2.f22071ILil[i];
                    i++;
                }
            } else {
                il2.f981lLi1LL = null;
                while (i < this.f22063LLL) {
                    m1324lIlii(il2.m1344il(i));
                    m1324lIlii(il2.ILL(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final boolean m13331() {
        int i = this.f974li11;
        return i >= 2000 && i >= this.f967ILLIi.size();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static void m1324lIlii(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public void LlLI1() throws IOException {
        close();
        p040L111.IL.ILil(this.f972ill);
    }
}
