package iii;

import android.content.Context;
import android.os.Process;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: iii.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IL {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static Map f30182ILil = new HashMap();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii f30183IL1Iii;

    /* JADX INFO: renamed from: iii.I丨L$IL1Iii */
    public class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final long f30184I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final AtomicLong f30185IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final AtomicInteger f30186ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final Map f30187Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int f15537IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public File f15539lLi1LL;

        /* JADX INFO: renamed from: iii.I丨L$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class RunnableC1056IL1Iii implements Runnable {
            public RunnableC1056IL1Iii() {
            }

            @Override // java.lang.Runnable
            public void run() {
                File[] fileArrListFiles = IL1Iii.this.f15539lLi1LL.listFiles();
                if (fileArrListFiles != null) {
                    int iM10319IiL = 0;
                    int i = 0;
                    for (File file : fileArrListFiles) {
                        iM10319IiL = (int) (((long) iM10319IiL) + IL1Iii.this.m10319IiL(file));
                        i++;
                        IL1Iii.this.f30187Ilil.put(file, Long.valueOf(file.lastModified()));
                    }
                    IL1Iii.this.f30185IL1Iii.set(iM10319IiL);
                    IL1Iii.this.f30186ILil.set(i);
                }
            }
        }

        public IL1Iii(File file, long j, int i) {
            this.f30187Ilil = Collections.synchronizedMap(new HashMap());
            this.f15539lLi1LL = file;
            this.f30184I1I = j;
            this.f15537IL = i;
            this.f30185IL1Iii = new AtomicLong();
            this.f30186ILil = new AtomicInteger();
            m10321iILLL1();
        }

        public final long ILL() {
            File file;
            if (this.f30187Ilil.isEmpty()) {
                return 0L;
            }
            Set<Map.Entry> setEntrySet = this.f30187Ilil.entrySet();
            synchronized (this.f30187Ilil) {
                try {
                    file = null;
                    Long l = null;
                    for (Map.Entry entry : setEntrySet) {
                        if (file == null) {
                            file = (File) entry.getKey();
                            l = (Long) entry.getValue();
                        } else {
                            Long l2 = (Long) entry.getValue();
                            if (l2.longValue() < l.longValue()) {
                                file = (File) entry.getKey();
                                l = l2;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            long jM10319IiL = m10319IiL(file);
            if (file.delete()) {
                this.f30187Ilil.remove(file);
            }
            return jM10319IiL;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final File m10320L11I(String str) {
            return new File(this.f15539lLi1LL, str.hashCode() + "");
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final void m10321iILLL1() {
            new Thread(new RunnableC1056IL1Iii()).start();
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final void m10322il(File file) {
            int iAddAndGet = this.f30186ILil.get();
            while (iAddAndGet + 1 > this.f15537IL) {
                this.f30185IL1Iii.addAndGet(-ILL());
                iAddAndGet = this.f30186ILil.addAndGet(-1);
            }
            this.f30186ILil.addAndGet(1);
            long jM10319IiL = m10319IiL(file);
            long jAddAndGet = this.f30185IL1Iii.get();
            while (jAddAndGet + jM10319IiL > this.f30184I1I) {
                jAddAndGet = this.f30185IL1Iii.addAndGet(-ILL());
            }
            this.f30185IL1Iii.addAndGet(jM10319IiL);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            file.setLastModified(jCurrentTimeMillis);
            this.f30187Ilil.put(file, lValueOf);
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final long m10319IiL(File file) {
            return file.length();
        }
    }

    /* JADX INFO: renamed from: iii.I丨L$ILil */
    public static class ILil {
        public static String I1I(int i, String str) {
            return ILil(i) + str;
        }

        public static String ILil(int i) {
            String str = System.currentTimeMillis() + "";
            while (str.length() < 13) {
                str = "0" + str;
            }
            return str + "-" + i + ' ';
        }
    }

    public static IL I1I(File file, long j, int i) {
        IL il2 = (IL) f30182ILil.get(file.getAbsoluteFile() + m10315IL());
        if (il2 != null) {
            return il2;
        }
        IL il3 = new IL(file, j, i);
        f30182ILil.put(file.getAbsolutePath() + m10315IL(), il3);
        return il3;
    }

    public static IL IL1Iii(Context context) {
        return ILil(context, "ACache");
    }

    public static IL ILil(Context context, String str) {
        return I1I(new File(context.getCacheDir(), str), 50000000L, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m10315IL() {
        return "_" + Process.myPid();
    }

    public void Ilil(String str, String str2) throws Throwable {
        File fileM10320L11I = this.f30183IL1Iii.m10320L11I(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(fileM10320L11I), 1024);
                try {
                    bufferedWriter2.write(str2);
                    try {
                        bufferedWriter2.flush();
                        bufferedWriter2.close();
                    } catch (IOException e) {
                        e = e;
                        e.printStackTrace();
                    }
                } catch (IOException e2) {
                    e = e2;
                    bufferedWriter = bufferedWriter2;
                    e.printStackTrace();
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.flush();
                            bufferedWriter.close();
                        } catch (IOException e3) {
                            e = e3;
                            e.printStackTrace();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.flush();
                            bufferedWriter.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    this.f30183IL1Iii.m10322il(fileM10320L11I);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e5) {
            e = e5;
        }
        this.f30183IL1Iii.m10322il(fileM10320L11I);
    }

    public IL(File file, long j, int i) {
        if (!file.exists() && !file.mkdirs()) {
            throw new RuntimeException("can't make dirs in " + file.getAbsolutePath());
        }
        this.f30183IL1Iii = new IL1Iii(file, j, i);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m10316lLi1LL(String str, String str2, int i) throws Throwable {
        Ilil(str, ILil.I1I(i, str2));
    }
}
