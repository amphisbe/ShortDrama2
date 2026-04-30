package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.annotation.GuardedBy;
import androidx.annotation.RequiresApi;
import com.safedk.android.internal.partials.PangleFilesBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class pFY {
    private static ArrayMap<File, pFY> Db;

    @GuardedBy("TTPropHelper.class")
    private static ArrayMap<String, File> Rct;
    protected static gb gb;
    private static boolean pFY;

    @GuardedBy("mLoadLock")
    private int Czi;
    private final File Is;
    private final File LQ;

    @GuardedBy("this")
    private long Ofk;
    private final Object ax;
    private volatile boolean cHk;
    private final Object gq;

    @GuardedBy("mWriteLock")
    private long id;

    @GuardedBy("mLoadLock")
    private Properties jK;

    public class ax implements SharedPreferences.Editor {
        private final Object pFY = new Object();

        @GuardedBy("mEditorLock")
        private final Map<String, Object> ax = new HashMap();

        @GuardedBy("mEditorLock")
        private boolean gq = false;

        public ax gb(String str, Set<String> set) {
            synchronized (this.pFY) {
                this.ax.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        public ax() {
        }

        private C0227pFY pFY() {
            Properties properties;
            long j;
            Object obj;
            boolean z;
            synchronized (pFY.this.ax) {
                try {
                    if (pFY.this.Czi > 0) {
                        Properties properties2 = new Properties();
                        properties2.putAll(pFY.this.jK);
                        pFY.this.jK = properties2;
                    }
                    properties = pFY.this.jK;
                    pFY.jK(pFY.this);
                    synchronized (this.pFY) {
                        try {
                            boolean z2 = false;
                            if (this.gq) {
                                if (properties.isEmpty()) {
                                    z = false;
                                } else {
                                    properties.clear();
                                    z = true;
                                }
                                this.gq = false;
                                z2 = z;
                            }
                            for (Map.Entry<String, Object> entry : this.ax.entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                if (value == this || value == null) {
                                    if (properties.containsKey(key)) {
                                        properties.remove(key);
                                        z2 = true;
                                    }
                                } else if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(String.valueOf(value))) {
                                    properties.put(key, String.valueOf(value));
                                    z2 = true;
                                }
                            }
                            this.ax.clear();
                            if (z2) {
                                pFY.cHk(pFY.this);
                            }
                            j = pFY.this.Ofk;
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new C0227pFY(j, properties);
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            pFY.this.gb(pFY(), false);
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            if (pFY.pFY) {
                System.currentTimeMillis();
            }
            C0227pFY c0227pFYPFY = pFY();
            pFY.this.gb(c0227pFYPFY, true);
            try {
                c0227pFYPFY.ax.await();
                if (pFY.pFY) {
                    pFY.this.LQ.getName();
                    System.currentTimeMillis();
                }
                return c0227pFYPFY.gq;
            } catch (InterruptedException unused) {
                if (pFY.pFY) {
                    pFY.this.LQ.getName();
                    long j = c0227pFYPFY.gb;
                    System.currentTimeMillis();
                    return false;
                }
                return false;
            } catch (Throwable th) {
                if (pFY.pFY) {
                    pFY.this.LQ.getName();
                    long j2 = c0227pFYPFY.gb;
                    System.currentTimeMillis();
                }
                throw th;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putStringSet(String str, Set set) {
            return gb(str, (Set<String>) set);
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public ax putInt(String str, int i) {
            synchronized (this.pFY) {
                this.ax.put(str, Integer.valueOf(i));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public ax putLong(String str, long j) {
            synchronized (this.pFY) {
                this.ax.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public ax putFloat(String str, float f) {
            synchronized (this.pFY) {
                this.ax.put(str, Float.valueOf(f));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public ax putString(String str, String str2) {
            synchronized (this.pFY) {
                this.ax.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public ax putBoolean(String str, boolean z) {
            synchronized (this.pFY) {
                this.ax.put(str, Boolean.valueOf(z));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public ax remove(String str) {
            synchronized (this.pFY) {
                this.ax.put(str, this);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public ax clear() {
            synchronized (this.pFY) {
                this.gq = true;
            }
            return this;
        }
    }

    public interface gb {
        ExecutorService getExecutorService();

        HandlerThread getSafeHandlerThread(String str, int i);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.pFY$pFY, reason: collision with other inner class name */
    public static class C0227pFY {
        final CountDownLatch ax;
        final long gb;

        @GuardedBy("mWritingToDiskLock")
        volatile boolean gq;
        boolean jK;
        final Properties pFY;

        private C0227pFY(long j, Properties properties) {
            this.ax = new CountDownLatch(1);
            this.gq = false;
            this.jK = false;
            this.gb = j;
            this.pFY = properties;
        }

        public void gb(boolean z, boolean z2) {
            this.jK = z;
            this.gq = z2;
            this.ax.countDown();
        }
    }

    public static /* synthetic */ long cHk(pFY pfy) {
        long j = pfy.Ofk;
        pfy.Ofk = 1 + j;
        return j;
    }

    private void gq() {
        while (!this.cHk) {
            try {
                this.ax.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public static /* synthetic */ int id(pFY pfy) {
        int i = pfy.Czi;
        pfy.Czi = i - 1;
        return i;
    }

    public static /* synthetic */ int jK(pFY pfy) {
        int i = pfy.Czi;
        pfy.Czi = i + 1;
        return i;
    }

    private pFY(File file) {
        Object obj = new Object();
        this.ax = obj;
        this.gq = new Object();
        this.jK = new Properties();
        this.cHk = false;
        this.Czi = 0;
        this.LQ = file;
        this.Is = gb(file);
        synchronized (obj) {
            this.cHk = false;
        }
        gb gbVar = gb;
        if (gbVar != null && gbVar.getExecutorService() != null) {
            gb.getExecutorService().execute(new Runnable() { // from class: com.bytedance.sdk.component.pFY.2
                @Override // java.lang.Runnable
                public void run() {
                    pFY.this.gb();
                }
            });
        } else {
            new Thread("TTPropHelper") { // from class: com.bytedance.sdk.component.pFY.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    pFY.this.gb();
                }
            }.start();
        }
    }

    public ax pFY() {
        return new ax();
    }

    public static void gb(@NotNull gb gbVar) {
        gb = gbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mWriteLock")
    public void pFY(C0227pFY c0227pFY, boolean z) {
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        Throwable th;
        boolean z2;
        if (pFY) {
            System.currentTimeMillis();
        }
        boolean zExists = this.LQ.exists();
        if (pFY) {
            System.currentTimeMillis();
        }
        if (zExists) {
            if (this.id >= c0227pFY.gb) {
                z2 = false;
            } else if (z) {
                z2 = true;
            } else {
                synchronized (this.ax) {
                    z2 = this.Ofk == c0227pFY.gb;
                }
            }
            if (!z2) {
                c0227pFY.gb(false, true);
                return;
            }
            boolean zExists2 = this.Is.exists();
            if (pFY) {
                System.currentTimeMillis();
            }
            if (!zExists2) {
                if (!this.LQ.renameTo(this.Is)) {
                    Objects.toString(this.LQ);
                    Objects.toString(this.Is);
                    c0227pFY.gb(false, false);
                    return;
                }
            } else {
                this.LQ.delete();
            }
        }
        try {
            synchronized (this.gq) {
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        fileOutputStreamFileOutputStreamCtor = PangleFilesBridge.fileOutputStreamCtor(this.LQ);
                        try {
                            if (pFY) {
                                System.currentTimeMillis();
                            }
                            c0227pFY.pFY.store(fileOutputStreamFileOutputStreamCtor, (String) null);
                            if (pFY) {
                                Objects.toString(c0227pFY.pFY);
                                this.LQ.getAbsolutePath();
                            }
                            try {
                                fileOutputStreamFileOutputStreamCtor.close();
                            } catch (Throwable th2) {
                                th = th2;
                                th.getMessage();
                            }
                        } catch (Exception unused) {
                            fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                            c0227pFY.gb(false, false);
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th3) {
                                    th = th3;
                                    th.getMessage();
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            if (fileOutputStreamFileOutputStreamCtor != null) {
                                try {
                                    fileOutputStreamFileOutputStreamCtor.close();
                                } catch (Throwable th5) {
                                    th5.getMessage();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th6) {
                        fileOutputStreamFileOutputStreamCtor = fileOutputStream;
                        th = th6;
                    }
                } catch (Exception unused2) {
                }
            }
            if (pFY) {
                System.currentTimeMillis();
            }
            this.Is.delete();
            if (pFY) {
                System.currentTimeMillis();
            }
            this.id = c0227pFY.gb;
            c0227pFY.gb(true, true);
        } catch (Throwable unused3) {
            if (this.LQ.exists() && !this.LQ.delete()) {
                Objects.toString(this.LQ);
            }
            c0227pFY.gb(false, false);
        }
    }

    @RequiresApi(api = 19)
    public static pFY gb(@NotNull Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_prop";
        }
        synchronized (pFY.class) {
            try {
                if (Rct == null) {
                    Rct = new ArrayMap<>();
                }
                File file = Rct.get(str);
                if (file == null) {
                    file = new File(context.getFilesDir(), str);
                    Rct.put(str, file);
                }
                if (Db == null) {
                    Db = new ArrayMap<>();
                }
                pFY pfy = Db.get(file);
                if (pfy != null) {
                    return pfy;
                }
                pFY pfy2 = new pFY(file);
                Db.put(file, pfy2);
                return pfy2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static File gb(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x005b -> B:54:0x0064). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gb() {
        /*
            r4 = this;
            java.lang.Object r0 = r4.ax
            monitor-enter(r0)
            boolean r1 = r4.cHk     // Catch: java.lang.Throwable -> L9
            if (r1 == 0) goto Lc
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return
        L9:
            r1 = move-exception
            goto L81
        Lc:
            java.io.File r1 = r4.Is     // Catch: java.lang.Throwable -> L9
            boolean r1 = r1.exists()     // Catch: java.lang.Throwable -> L9
            if (r1 == 0) goto L20
            java.io.File r1 = r4.LQ     // Catch: java.lang.Throwable -> L9
            r1.delete()     // Catch: java.lang.Throwable -> L9
            java.io.File r1 = r4.Is     // Catch: java.lang.Throwable -> L9
            java.io.File r2 = r4.LQ     // Catch: java.lang.Throwable -> L9
            r1.renameTo(r2)     // Catch: java.lang.Throwable -> L9
        L20:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            boolean r0 = com.bytedance.sdk.component.pFY.pFY
            if (r0 == 0) goto L2f
            java.io.File r0 = r4.LQ
            r0.getAbsolutePath()
            java.io.File r0 = r4.LQ
            r0.exists()
        L2f:
            java.io.File r0 = r4.LQ
            boolean r0 = r0.exists()
            r1 = 0
            if (r0 == 0) goto L65
            java.util.Properties r0 = new java.util.Properties
            r0.<init>()
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L5f
            java.io.File r3 = r4.LQ     // Catch: java.lang.Throwable -> L5f
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L5f
            r0.load(r2)     // Catch: java.lang.Throwable -> L54
            boolean r1 = com.bytedance.sdk.component.pFY.pFY     // Catch: java.lang.Throwable -> L54
            if (r1 == 0) goto L56
            r0.size()     // Catch: java.lang.Throwable -> L54
            java.io.File r1 = r4.LQ     // Catch: java.lang.Throwable -> L54
            r1.getAbsolutePath()     // Catch: java.lang.Throwable -> L54
            goto L56
        L54:
            r1 = r2
            goto L5f
        L56:
            r2.close()     // Catch: java.lang.Throwable -> L5a
            goto L64
        L5a:
            r1 = move-exception
            r1.getMessage()
            goto L64
        L5f:
            if (r1 == 0) goto L64
            r1.close()     // Catch: java.lang.Throwable -> L5a
        L64:
            r1 = r0
        L65:
            java.lang.Object r0 = r4.ax
            monitor-enter(r0)
            if (r1 == 0) goto L75
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L73
            if (r2 != 0) goto L75
            r4.jK = r1     // Catch: java.lang.Throwable -> L73
            goto L75
        L73:
            r1 = move-exception
            goto L7f
        L75:
            r1 = 1
            r4.cHk = r1     // Catch: java.lang.Throwable -> L73
            java.lang.Object r1 = r4.ax     // Catch: java.lang.Throwable -> L73
            r1.notifyAll()     // Catch: java.lang.Throwable -> L73
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L73
            return
        L7f:
            monitor-exit(r0)
            throw r1
        L81:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.pFY.gb():void");
    }

    public String gb(String str, String str2) {
        String property;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        synchronized (this.ax) {
            gq();
            property = this.jK.getProperty(str, str2);
        }
        return property;
    }

    public int gb(String str, int i) {
        int i2;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.ax) {
                try {
                    try {
                        gq();
                        i2 = Integer.parseInt(this.jK.getProperty(str, String.valueOf(i)));
                    } catch (NumberFormatException e) {
                        e.getMessage();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return i2;
        }
        return i;
    }

    public long gb(String str, long j) {
        long j2;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.ax) {
                try {
                    try {
                        gq();
                        j2 = Long.parseLong(this.jK.getProperty(str, String.valueOf(j)));
                    } catch (NumberFormatException e) {
                        e.getMessage();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return j2;
        }
        return j;
    }

    public float gb(String str, float f) {
        float f2;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.ax) {
                try {
                    try {
                        gq();
                        f2 = Float.parseFloat(this.jK.getProperty(str, String.valueOf(f)));
                    } catch (NumberFormatException e) {
                        e.getMessage();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return f2;
        }
        return f;
    }

    public boolean gb(String str, boolean z) {
        boolean z2;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.ax) {
                try {
                    try {
                        gq();
                        z2 = Boolean.parseBoolean(this.jK.getProperty(str, String.valueOf(z)));
                    } catch (NumberFormatException e) {
                        e.getMessage();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z2;
        }
        return z;
    }

    public boolean gb(String str) {
        boolean zContainsKey;
        synchronized (this.ax) {
            try {
                try {
                    gq();
                    zContainsKey = this.jK.containsKey(str);
                } catch (NumberFormatException e) {
                    e.getMessage();
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zContainsKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final C0227pFY c0227pFY, final boolean z) {
        boolean z2;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.pFY.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (pFY.this.gq) {
                    try {
                        pFY.this.pFY(c0227pFY, z);
                    } catch (OutOfMemoryError unused) {
                    }
                }
                synchronized (pFY.this.ax) {
                    pFY.id(pFY.this);
                }
            }
        };
        if (z) {
            synchronized (this.ax) {
                z2 = this.Czi == 1;
            }
            if (z2) {
                runnable.run();
                return;
            }
        }
        com.bytedance.sdk.component.ax.gb(runnable, true ^ z);
    }
}
