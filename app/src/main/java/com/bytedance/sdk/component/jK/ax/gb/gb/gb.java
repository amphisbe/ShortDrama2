package com.bytedance.sdk.component.jK.ax.gb.gb;

import com.bytedance.sdk.component.utils.LQ;
import com.safedk.android.internal.partials.PangleFilesBridge;
import com.thinkup.core.common.n.mo;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class gb implements Closeable, AutoCloseable {
    private final File Czi;
    private final int LQ;
    private final int Ofk;
    private Writer Rct;
    private final File cHk;
    private final File gq;
    private long id;
    private final File jK;
    final ExecutorService pFY;
    private int pn;
    static final Pattern gb = Pattern.compile("[a-z0-9_-]{1,120}");
    public static final OutputStream ax = new OutputStream() { // from class: com.bytedance.sdk.component.jK.ax.gb.gb.gb.2
        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
        }
    };
    private long Is = 0;
    private final LinkedHashMap<String, pFY> Db = new LinkedHashMap<>(0, 0.75f, true);
    private long kf = -1;
    private long YM = 0;
    private final Callable<Void> ZMn = new Callable<Void>() { // from class: com.bytedance.sdk.component.jK.ax.gb.gb.gb.1
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (gb.this) {
                try {
                    if (gb.this.Rct == null) {
                        return null;
                    }
                    gb.this.Ofk();
                    if (gb.this.cHk()) {
                        gb.this.jK();
                        gb.this.pn = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    public final class ax implements Closeable, AutoCloseable {
        private final long ax;
        private final InputStream[] gq;
        private final long[] jK;
        private final String pFY;

        private ax(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.pFY = str;
            this.ax = j;
            this.gq = inputStreamArr;
            this.jK = jArr;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.gq) {
                LQ.gb(inputStream);
            }
        }

        public InputStream gb(int i) {
            return this.gq[i];
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.jK.ax.gb.gb.gb$gb, reason: collision with other inner class name */
    public final class C0224gb {
        private final boolean[] ax;
        private boolean gq;
        private boolean jK;
        private final pFY pFY;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.jK.ax.gb.gb.gb$gb$gb, reason: collision with other inner class name */
        public class C0225gb extends FilterOutputStream implements AutoCloseable {
            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    C0224gb.this.gq = true;
                }
            }

            private C0225gb(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    C0224gb.this.gq = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    C0224gb.this.gq = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    C0224gb.this.gq = true;
                }
            }
        }

        private C0224gb(pFY pfy) {
            this.pFY = pfy;
            this.ax = pfy.gq ? null : new boolean[gb.this.LQ];
        }

        public void pFY() throws IOException {
            gb.this.gb(this, false);
        }

        public OutputStream gb(int i) throws IOException {
            FileOutputStream fileOutputStreamFileOutputStreamCtor;
            C0225gb c0225gb;
            if (i < 0 || i >= gb.this.LQ) {
                throw new IllegalArgumentException("Expected index " + i + " to be greater than 0 and less than the maximum value count of " + gb.this.LQ);
            }
            synchronized (gb.this) {
                try {
                    if (this.pFY.jK == this) {
                        if (!this.pFY.gq) {
                            this.ax[i] = true;
                        }
                        File filePFY = this.pFY.pFY(i);
                        try {
                            fileOutputStreamFileOutputStreamCtor = PangleFilesBridge.fileOutputStreamCtor(filePFY);
                        } catch (FileNotFoundException unused) {
                            gb.this.gq.mkdirs();
                            try {
                                fileOutputStreamFileOutputStreamCtor = PangleFilesBridge.fileOutputStreamCtor(filePFY);
                            } catch (FileNotFoundException unused2) {
                                return gb.ax;
                            }
                        }
                        c0225gb = new C0225gb(fileOutputStreamFileOutputStreamCtor);
                    } else {
                        throw new IllegalStateException();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c0225gb;
        }

        public void gb() throws IOException {
            if (this.gq) {
                gb.this.gb(this, false);
                gb.this.ax(this.pFY.pFY);
            } else {
                gb.this.gb(this, true);
            }
            this.jK = true;
        }
    }

    public final class pFY {
        private final long[] ax;
        private long cHk;
        private boolean gq;
        private C0224gb jK;
        private final String pFY;

        private pFY(String str) {
            this.pFY = str;
            this.ax = new long[gb.this.LQ];
        }

        private IOException pFY(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File pFY(int i) {
            return new File(gb.this.gq, this.pFY + mo.ono + i + ".tmp");
        }

        public String gb() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.ax) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void gb(String[] strArr) throws IOException {
            if (strArr.length == gb.this.LQ) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.ax[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw pFY(strArr);
                    }
                }
                return;
            }
            throw pFY(strArr);
        }

        public File gb(int i) {
            return new File(gb.this.gq, this.pFY + mo.ono + i);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.Rct == null) {
                return;
            }
            for (pFY pfy : new ArrayList(this.Db.values())) {
                if (pfy.jK != null) {
                    pfy.jK.pFY();
                }
            }
            Ofk();
            this.Rct.close();
            this.Rct = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void Czi() {
        if (this.Rct == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ofk() throws IOException {
        long j = this.id;
        long j2 = this.kf;
        if (j2 >= 0) {
            j = j2;
        }
        while (this.Is > j) {
            ax(this.Db.entrySet().iterator().next().getKey());
        }
        this.kf = -1L;
    }

    private void ax() throws IOException {
        com.bytedance.sdk.component.jK.ax.gb.gb.ax axVar = new com.bytedance.sdk.component.jK.ax.gb.gb.ax(new FileInputStream(this.jK), gq.gb);
        try {
            String strGb = axVar.gb();
            String strGb2 = axVar.gb();
            String strGb3 = axVar.gb();
            String strGb4 = axVar.gb();
            String strGb5 = axVar.gb();
            if (!"libcore.io.DiskLruCache".equals(strGb) || !"1".equals(strGb2) || !Integer.toString(this.Ofk).equals(strGb3) || !Integer.toString(this.LQ).equals(strGb4) || !"".equals(strGb5)) {
                throw new IOException("unexpected journal header: [" + strGb + ", " + strGb2 + ", " + strGb4 + ", " + strGb5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    gq(axVar.gb());
                    i++;
                } catch (EOFException unused) {
                    this.pn = i - this.Db.size();
                    if (axVar.pFY()) {
                        jK();
                    } else {
                        this.Rct = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.jK, true), gq.gb));
                    }
                    LQ.gb(axVar);
                    return;
                }
            }
        } catch (Throwable th) {
            LQ.gb(axVar);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cHk() {
        int i = this.pn;
        return i >= 2000 && i >= this.Db.size();
    }

    private void gq(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.Db.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        pFY pfy = this.Db.get(strSubstring);
        if (pfy == null) {
            pfy = new pFY(strSubstring);
            this.Db.put(strSubstring, pfy);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            pfy.gq = true;
            pfy.jK = null;
            pfy.gb(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            pfy.jK = new C0224gb(pfy);
        } else if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void jK() throws IOException {
        try {
            Writer writer = this.Rct;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(PangleFilesBridge.fileOutputStreamCtor(this.cHk), gq.gb));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter.write("1");
                bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter.write(Integer.toString(this.Ofk));
                bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter.write(Integer.toString(this.LQ));
                bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
                bufferedWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
                for (pFY pfy : this.Db.values()) {
                    if (pfy.jK != null) {
                        bufferedWriter.write("DIRTY " + pfy.pFY + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + pfy.pFY + pfy.gb() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.jK.exists()) {
                    gb(this.jK, this.Czi, true);
                }
                gb(this.cHk, this.jK, false);
                this.Czi.delete();
                this.Rct = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.jK, true), gq.gb));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public C0224gb pFY(String str) throws IOException {
        return gb(str, -1L);
    }

    private gb(File file, int i, int i2, long j, ExecutorService executorService) {
        this.gq = file;
        this.Ofk = i;
        this.jK = new File(file, "journal");
        this.cHk = new File(file, "journal.tmp");
        this.Czi = new File(file, "journal.bkp");
        this.LQ = i2;
        this.id = j;
        this.pFY = executorService;
    }

    public void pFY() throws IOException {
        close();
        gq.gb(this.gq);
    }

    public static gb gb(File file, int i, int i2, long j, ExecutorService executorService) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    gb(file2, file3, false);
                }
            }
            gb gbVar = new gb(file, i, i2, j, executorService);
            if (gbVar.jK.exists()) {
                try {
                    gbVar.ax();
                    gbVar.gq();
                    return gbVar;
                } catch (IOException e) {
                    Objects.toString(file);
                    e.getMessage();
                    gbVar.pFY();
                }
            }
            file.mkdirs();
            gb gbVar2 = new gb(file, i, i2, j, executorService);
            gbVar2.jK();
            return gbVar2;
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    public synchronized boolean ax(String str) throws IOException {
        try {
            Czi();
            jK(str);
            pFY pfy = this.Db.get(str);
            if (pfy != null && pfy.jK == null) {
                for (int i = 0; i < this.LQ; i++) {
                    File fileGb = pfy.gb(i);
                    if (fileGb.exists() && !fileGb.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(fileGb)));
                    }
                    this.Is -= pfy.ax[i];
                    pfy.ax[i] = 0;
                }
                this.pn++;
                this.Rct.append((CharSequence) ("REMOVE " + str + '\n'));
                this.Db.remove(str);
                if (cHk()) {
                    this.pFY.submit(this.ZMn);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    private static void gb(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private void gq() throws IOException {
        gb(this.cHk);
        Iterator<pFY> it = this.Db.values().iterator();
        while (it.hasNext()) {
            pFY next = it.next();
            int i = 0;
            if (next.jK != null) {
                next.jK = null;
                while (i < this.LQ) {
                    gb(next.gb(i));
                    gb(next.pFY(i));
                    i++;
                }
                it.remove();
            } else {
                while (i < this.LQ) {
                    this.Is += next.ax[i];
                    i++;
                }
            }
        }
    }

    private static void gb(File file, File file2, boolean z) throws IOException {
        if (z) {
            gb(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    private void jK(String str) {
        if (gb.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    public synchronized ax gb(String str) throws Throwable {
        Throwable th;
        InputStream inputStream;
        try {
            Czi();
            jK(str);
            pFY pfy = this.Db.get(str);
            if (pfy == null) {
                return null;
            }
            if (!pfy.gq) {
                return null;
            }
            InputStream[] inputStreamArr = new InputStream[this.LQ];
            for (int i = 0; i < this.LQ; i++) {
                try {
                    try {
                        try {
                            inputStreamArr[i] = new FileInputStream(pfy.gb(i));
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (FileNotFoundException unused) {
                        for (int i2 = 0; i2 < this.LQ && (inputStream = inputStreamArr[i2]) != null; i2++) {
                            LQ.gb(inputStream);
                        }
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                }
            }
            this.pn++;
            this.Rct.append((CharSequence) ("READ " + str + '\n'));
            if (cHk()) {
                this.pFY.submit(this.ZMn);
            }
            return new ax(str, pfy.cHk, inputStreamArr, pfy.ax);
        } catch (Throwable th4) {
            th = th4;
        }
        th = th;
        throw th;
    }

    private synchronized C0224gb gb(String str, long j) throws IOException {
        Czi();
        jK(str);
        pFY pfy = this.Db.get(str);
        if (j != -1 && (pfy == null || pfy.cHk != j)) {
            return null;
        }
        if (pfy != null) {
            if (pfy.jK != null) {
                return null;
            }
        } else {
            pfy = new pFY(str);
            this.Db.put(str, pfy);
        }
        C0224gb c0224gb = new C0224gb(pfy);
        pfy.jK = c0224gb;
        this.Rct.write("DIRTY " + str + '\n');
        this.Rct.flush();
        return c0224gb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void gb(C0224gb c0224gb, boolean z) throws IOException {
        pFY pfy = c0224gb.pFY;
        if (pfy.jK == c0224gb) {
            if (z && !pfy.gq) {
                for (int i = 0; i < this.LQ; i++) {
                    if (c0224gb.ax[i]) {
                        if (!pfy.pFY(i).exists()) {
                            c0224gb.pFY();
                            return;
                        }
                    } else {
                        c0224gb.pFY();
                        throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                    }
                }
            }
            for (int i2 = 0; i2 < this.LQ; i2++) {
                File filePFY = pfy.pFY(i2);
                if (z) {
                    if (filePFY.exists()) {
                        File fileGb = pfy.gb(i2);
                        filePFY.renameTo(fileGb);
                        long j = pfy.ax[i2];
                        long length = fileGb.length();
                        pfy.ax[i2] = length;
                        this.Is = (this.Is - j) + length;
                    }
                } else {
                    gb(filePFY);
                }
            }
            this.pn++;
            pfy.jK = null;
            if (!(pfy.gq | z)) {
                this.Db.remove(pfy.pFY);
                this.Rct.write("REMOVE " + pfy.pFY + '\n');
            } else {
                pfy.gq = true;
                this.Rct.write("CLEAN " + pfy.pFY + pfy.gb() + '\n');
                if (z) {
                    long j2 = this.YM;
                    this.YM = 1 + j2;
                    pfy.cHk = j2;
                }
            }
            this.Rct.flush();
            if (this.Is > this.id || cHk()) {
                this.pFY.submit(this.ZMn);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public synchronized void gb() throws IOException {
        Czi();
        Ofk();
        this.Rct.flush();
    }
}
