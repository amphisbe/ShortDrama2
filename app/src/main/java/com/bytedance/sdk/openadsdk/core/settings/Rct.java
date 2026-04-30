package com.bytedance.sdk.openadsdk.core.settings;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.eo;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.settings.jK;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.safedk.android.internal.partials.PangleFilesBridge;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class Rct implements jK {
    private final String Czi;
    private gb LQ;
    private final ConcurrentHashMap<String, Object> ax = new ConcurrentHashMap<>();
    private final Object gq = new Object();
    private final Object jK = new Object();
    private final CountDownLatch cHk = new CountDownLatch(1);
    private Properties Ofk = new Properties();
    private volatile boolean id = false;

    public interface gb {
        void gb();

        void pFY();
    }

    public class pFY implements jK.gb {
        private final Map<String, Object> pFY = new HashMap();
        private final Object ax = new Object();

        @Override // com.bytedance.sdk.openadsdk.core.settings.jK.gb
        public void gb() {
            Object obj;
            Properties properties = new Properties();
            synchronized (this.ax) {
                try {
                    properties.putAll(Rct.this.Ofk);
                    boolean z = false;
                    for (Map.Entry<String, Object> entry : this.pFY.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value != this && value != null) {
                            if (properties.containsKey(key) && (obj = properties.get(key)) != null && obj.equals(value)) {
                            }
                            properties.put(key, String.valueOf(value));
                            z = true;
                        } else if (properties.containsKey(key)) {
                            properties.remove(key);
                            z = true;
                        }
                    }
                    this.pFY.clear();
                    if (z) {
                        Rct.this.gb(properties);
                        Rct.this.Ofk = properties;
                        Rct.this.ax.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public pFY() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.jK.gb
        public jK.gb gb(String str, String str2) {
            synchronized (this.ax) {
                this.pFY.put(str, str2);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.jK.gb
        public jK.gb gb(String str, int i) {
            synchronized (this.ax) {
                this.pFY.put(str, Integer.valueOf(i));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.jK.gb
        public jK.gb gb(String str, long j) {
            synchronized (this.ax) {
                this.pFY.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.jK.gb
        public jK.gb gb(String str) {
            synchronized (this.ax) {
                this.pFY.put(str, this);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.jK.gb
        public jK.gb gb(String str, float f) {
            synchronized (this.ax) {
                this.pFY.put(str, Float.valueOf(f));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.jK.gb
        public jK.gb gb(String str, boolean z) {
            synchronized (this.ax) {
                this.pFY.put(str, Boolean.valueOf(z));
            }
            return this;
        }
    }

    private File cHk() {
        return new File(ZMn.gb().getFilesDir(), this.Czi);
    }

    private void jK() {
        if (this.id) {
            return;
        }
        try {
            SystemClock.elapsedRealtime();
            this.cHk.await(UF.cHk() ? 4 : 8, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            CJb.gb("SdkSettings.Prop", "awaitLoadedLocked: ", e);
        }
    }

    public void gq() {
        gb gbVar = this.LQ;
        if (gbVar != null) {
            gbVar.pFY();
        }
    }

    public Rct(String str, gb gbVar) {
        this.Czi = str;
        this.LQ = gbVar;
        UF.gb(new com.bytedance.sdk.component.Ofk.Ofk("SetL_".concat(String.valueOf(str))) { // from class: com.bytedance.sdk.openadsdk.core.settings.Rct.1
            @Override // java.lang.Runnable
            public void run() {
                Rct.this.gb(false);
            }
        });
    }

    public void ax() {
        File fileCHk = cHk();
        if (fileCHk.exists()) {
            fileCHk.delete();
        }
    }

    public String gb(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return str2;
        }
        jK();
        return this.Ofk.getProperty(str, str2);
    }

    public boolean pFY() {
        return this.id;
    }

    public int gb(String str, int i) {
        if (str != null && !str.isEmpty()) {
            jK();
            try {
                return Integer.parseInt(this.Ofk.getProperty(str, String.valueOf(i)));
            } catch (NumberFormatException e) {
                CJb.gb("SdkSettings.Prop", "", e);
            }
        }
        return i;
    }

    public long gb(String str, long j) {
        if (str != null && !str.isEmpty()) {
            jK();
            try {
                return Long.parseLong(this.Ofk.getProperty(str, String.valueOf(j)));
            } catch (NumberFormatException e) {
                CJb.gb("SdkSettings.Prop", "", e);
            }
        }
        return j;
    }

    public float gb(String str, float f) {
        if (str != null && !str.isEmpty()) {
            jK();
            try {
                return Float.parseFloat(this.Ofk.getProperty(str, String.valueOf(f)));
            } catch (NumberFormatException e) {
                CJb.gb("SdkSettings.Prop", "", e);
            }
        }
        return f;
    }

    public boolean gb(String str, boolean z) {
        if (str != null && !str.isEmpty()) {
            jK();
            try {
                return Boolean.parseBoolean(this.Ofk.getProperty(str, String.valueOf(z)));
            } catch (Exception e) {
                CJb.gb("SdkSettings.Prop", "", e);
            }
        }
        return z;
    }

    public void gb(boolean z) {
        gb gbVar;
        Object obj;
        synchronized (this.gq) {
            try {
                if (!this.id || z) {
                    File fileCHk = cHk();
                    if (fileCHk.exists()) {
                        Properties properties = new Properties();
                        FileInputStream fileInputStream = null;
                        try {
                            try {
                                FileInputStream fileInputStream2 = new FileInputStream(fileCHk);
                                try {
                                    properties.load(fileInputStream2);
                                    properties.size();
                                    new StringBuilder("items from ").append(fileCHk.getAbsolutePath());
                                    if (!properties.isEmpty()) {
                                        this.Ofk = properties;
                                        this.ax.clear();
                                    }
                                    com.bytedance.sdk.openadsdk.utils.Db.gb(fileInputStream2);
                                    obj = this.gq;
                                } catch (OutOfMemoryError unused) {
                                    fileInputStream = fileInputStream2;
                                    try {
                                        com.bytedance.sdk.component.utils.Czi.ax(fileCHk);
                                    } catch (Throwable th) {
                                        CJb.gb("SdkSettings.Prop", "delete: ", th);
                                    }
                                    if (fileInputStream != null) {
                                        com.bytedance.sdk.openadsdk.utils.Db.gb(fileInputStream);
                                    }
                                    obj = this.gq;
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileInputStream = fileInputStream2;
                                    CJb.gb("SdkSettings.Prop", "reload: ", th);
                                    if (fileInputStream != null) {
                                        com.bytedance.sdk.openadsdk.utils.Db.gb(fileInputStream);
                                    }
                                    obj = this.gq;
                                }
                            } catch (OutOfMemoryError unused2) {
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            obj.notifyAll();
                        } catch (Throwable th4) {
                            if (fileInputStream != null) {
                                com.bytedance.sdk.openadsdk.utils.Db.gb(fileInputStream);
                            }
                            this.gq.notifyAll();
                            throw th4;
                        }
                    } else if (eo.gb(ZMn.gb()) && "tt_sdk_settings.prop".equals(this.Czi)) {
                        try {
                            boolean z2 = false;
                            SharedPreferences sharedPreferences = ZMn.gb().getSharedPreferences("tt_sdk_settings", 0);
                            if (!sharedPreferences.getAll().isEmpty()) {
                                jK.gb gbVarGb = gb();
                                for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                                    String key = entry.getKey();
                                    Object value = entry.getValue();
                                    if (key != null && !key.isEmpty() && value != null) {
                                        gbVarGb.gb(key, value.toString());
                                        z2 = true;
                                    }
                                }
                                if (z2) {
                                    gbVarGb.gb();
                                }
                                sharedPreferences.edit().clear().commit();
                            }
                        } catch (Exception unused3) {
                        }
                    }
                    if (!this.id && (gbVar = this.LQ) != null) {
                        gbVar.gb();
                    }
                    this.id = true;
                    this.cHk.countDown();
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public jK.gb gb() {
        return new pFY();
    }

    public <T> T gb(String str, T t, jK.pFY<T> pfy) {
        T tPFY;
        if (str != null && !str.isEmpty()) {
            T t2 = (T) this.ax.get(str);
            if (t2 != null) {
                return t2;
            }
            jK();
            String property = this.Ofk.getProperty(str, null);
            if (property != null && pfy != null && (tPFY = pfy.pFY(property)) != null) {
                this.ax.put(str, tPFY);
                return tPFY;
            }
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(Properties properties) {
        synchronized (this.jK) {
            File fileCHk = cHk();
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    FileOutputStream fileOutputStreamFileOutputStreamCtor = PangleFilesBridge.fileOutputStreamCtor(fileCHk);
                    try {
                        properties.store(fileOutputStreamFileOutputStreamCtor, (String) null);
                        fileCHk.getAbsolutePath();
                        com.bytedance.sdk.openadsdk.utils.Db.gb(fileOutputStreamFileOutputStreamCtor);
                    } catch (Exception e) {
                        e = e;
                        fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                        CJb.gb("SdkSettings.Prop", "saveToLocal: ", e);
                        if (fileOutputStream != null) {
                            com.bytedance.sdk.openadsdk.utils.Db.gb(fileOutputStream);
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                        if (fileOutputStream != null) {
                            com.bytedance.sdk.openadsdk.utils.Db.gb(fileOutputStream);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        Db.hZZ();
    }
}
