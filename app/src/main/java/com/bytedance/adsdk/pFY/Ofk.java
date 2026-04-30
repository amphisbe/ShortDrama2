package com.bytedance.adsdk.pFY;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.JsonReader;
import com.bytedance.adsdk.pFY.jK.bwT;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Ofk {
    private static final Map<String, Db<Czi>> gb = new HashMap();
    private static final Set<Object> pFY = new HashSet();
    private static final byte[] ax = {80, 75, 3, 4};

    public static Rct<Czi> ax(Context context, String str) {
        return ax(context, str, "asset_".concat(String.valueOf(str)));
    }

    public static Db<Czi> pFY(Context context, String str) {
        return pFY(context, str, "asset_".concat(String.valueOf(str)));
    }

    public static Rct<Czi> ax(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return pFY(context.getAssets().open(str), str2);
            }
            return gb(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new Rct<>((Throwable) e);
        }
    }

    public static Db<Czi> gb(Context context, String str) {
        return gb(context, str, "url_".concat(String.valueOf(str)));
    }

    public static Db<Czi> pFY(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return gb(str2, new Callable<Rct<Czi>>() { // from class: com.bytedance.adsdk.pFY.Ofk.4
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public Rct<Czi> call() throws Exception {
                return Ofk.ax(applicationContext, str, str2);
            }
        });
    }

    public static Db<Czi> gb(final Context context, final String str, final String str2) {
        return gb(str2, new Callable<Rct<Czi>>() { // from class: com.bytedance.adsdk.pFY.Ofk.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public Rct<Czi> call() throws Exception {
                Rct<Czi> rctGb = jK.gb(context).gb(context, str, str2);
                if (str2 != null && rctGb.gb() != null) {
                    com.bytedance.adsdk.pFY.ax.jK.gb().gb(str2, rctGb.gb());
                }
                return rctGb;
            }
        });
    }

    public static Db<Czi> gb(Context context, int i) {
        return gb(context, i, ax(context, i));
    }

    public static Rct<Czi> pFY(Context context, int i) {
        return pFY(context, i, ax(context, i));
    }

    public static Db<Czi> gb(Context context, final int i, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return gb(str, new Callable<Rct<Czi>>() { // from class: com.bytedance.adsdk.pFY.Ofk.5
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public Rct<Czi> call() throws Exception {
                Context context2 = (Context) weakReference.get();
                if (context2 == null) {
                    context2 = applicationContext;
                }
                return Ofk.pFY(context2, i, str);
            }
        });
    }

    public static Rct<Czi> pFY(Context context, int i, String str) {
        try {
            return pFY(context.getResources().openRawResource(i), ax(context, i));
        } catch (Resources.NotFoundException e) {
            return new Rct<>((Throwable) e);
        }
    }

    private static String ax(Context context, int i) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append(gb(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    public static Rct<Czi> pFY(InputStream inputStream, String str) {
        return gb(inputStream, str, true);
    }

    private static boolean gb(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private static Rct<Czi> pFY(Context context, ZipInputStream zipInputStream, String str) {
        FileOutputStream fileOutputStream;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            Czi cziGb = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().endsWith(".json")) {
                    cziGb = gb(new JsonReader(new InputStreamReader(zipInputStream)), (String) null, false).gb();
                } else if (!name.endsWith(".png") && !name.endsWith(".webp") && !name.endsWith(BrandSafetyUtils.a) && !name.endsWith(".jpeg")) {
                    if (!name.endsWith(".ttf") && !name.endsWith(".otf")) {
                        zipInputStream.closeEntry();
                    } else if (name.contains("../")) {
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    } else {
                        String[] strArrSplit = name.split("/");
                        String str2 = strArrSplit[strArrSplit.length - 1];
                        String str3 = str2.split("\\.")[0];
                        File file = new File(context.getCacheDir(), str2);
                        new FileOutputStream(file);
                        try {
                            fileOutputStream = new FileOutputStream(file);
                        } catch (Throwable unused) {
                        }
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = zipInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i);
                            }
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                            if (!file.delete()) {
                                file.getAbsolutePath();
                            }
                            map2.put(str3, typefaceCreateFromFile);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        }
                    }
                } else if (name.contains("../")) {
                    zipInputStream.closeEntry();
                    nextEntry = zipInputStream.getNextEntry();
                } else {
                    String[] strArrSplit2 = name.split("/");
                    map.put(strArrSplit2[strArrSplit2.length - 1], BitmapFactory.decodeStream(zipInputStream));
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (cziGb == null) {
                return new Rct<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                LQ lqGb = gb(cziGb, (String) entry.getKey());
                if (lqGb != null) {
                    lqGb.gb(com.bytedance.adsdk.pFY.cHk.cHk.gb((Bitmap) entry.getValue(), lqGb.gb(), lqGb.pFY()));
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean z = false;
                for (com.bytedance.adsdk.pFY.ax.ax axVar : cziGb.kf().values()) {
                    if (axVar.gb().equals(entry2.getKey())) {
                        axVar.gb((Typeface) entry2.getValue());
                        z = true;
                    }
                }
                if (!z) {
                }
            }
            if (map.isEmpty()) {
                Iterator<Map.Entry<String, LQ>> it = cziGb.YM().entrySet().iterator();
                while (it.hasNext()) {
                    LQ value = it.next().getValue();
                    if (value == null) {
                        return null;
                    }
                    String strId = value.id();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (strId.startsWith("data:") && strId.indexOf("base64,") > 0) {
                        try {
                            byte[] bArrDecode = Base64.decode(strId.substring(strId.indexOf(44) + 1), 0);
                            value.gb(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
                        } catch (IllegalArgumentException unused2) {
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry<String, LQ> entry3 : cziGb.YM().entrySet()) {
                if (entry3.getValue().Is() == null) {
                    return new Rct<>((Throwable) new IllegalStateException("There is no image for " + entry3.getValue().id()));
                }
            }
            if (str != null) {
                com.bytedance.adsdk.pFY.ax.jK.gb().gb(str, cziGb);
            }
            return new Rct<>(cziGb);
        } catch (IOException e) {
            return new Rct<>((Throwable) e);
        }
    }

    public static Db<Czi> gb(final InputStream inputStream, final String str) {
        return gb(str, new Callable<Rct<Czi>>() { // from class: com.bytedance.adsdk.pFY.Ofk.6
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public Rct<Czi> call() throws Exception {
                return Ofk.pFY(inputStream, str);
            }
        });
    }

    private static Rct<Czi> gb(InputStream inputStream, String str, boolean z) {
        try {
            return gb(new JsonReader(new InputStreamReader(inputStream)), str);
        } finally {
            if (z) {
                com.bytedance.adsdk.pFY.cHk.cHk.gb(inputStream);
            }
        }
    }

    public static Rct<Czi> gb(JsonReader jsonReader, String str) {
        return gb(jsonReader, str, true);
    }

    private static Rct<Czi> gb(JsonReader jsonReader, String str, boolean z) {
        try {
            try {
                Czi cziGb = bwT.gb(jsonReader);
                com.bytedance.adsdk.pFY.ax.jK.gb().gb(str, cziGb);
                Rct<Czi> rct = new Rct<>(cziGb);
                if (z) {
                    gb(jsonReader);
                }
                return rct;
            } catch (Exception e) {
                Rct<Czi> rct2 = new Rct<>(e);
                if (z) {
                    gb(jsonReader);
                }
                return rct2;
            }
        } catch (Throwable th) {
            if (z) {
                gb(jsonReader);
            }
            throw th;
        }
    }

    public static void gb(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static Rct<Czi> gb(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return pFY(context, zipInputStream, str);
        } finally {
            com.bytedance.adsdk.pFY.cHk.cHk.gb(zipInputStream);
        }
    }

    private static LQ gb(Czi czi, String str) {
        for (LQ lq : czi.YM().values()) {
            if (lq.id().equals(str)) {
                return lq;
            }
        }
        return null;
    }

    private static Db<Czi> gb(final String str, Callable<Rct<Czi>> callable) {
        final Czi cziGb = str == null ? null : com.bytedance.adsdk.pFY.ax.jK.gb().gb(str);
        if (cziGb != null) {
            return new Db<>(new Callable<Rct<Czi>>() { // from class: com.bytedance.adsdk.pFY.Ofk.7
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
                public Rct<Czi> call() throws Exception {
                    return new Rct<>(cziGb);
                }
            });
        }
        if (str != null) {
            Map<String, Db<Czi>> map = gb;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        Db<Czi> db = new Db<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            db.gb(new Is<Czi>() { // from class: com.bytedance.adsdk.pFY.Ofk.2
                @Override // com.bytedance.adsdk.pFY.Is
                public void gb(Czi czi) {
                    Ofk.gb.remove(str);
                    atomicBoolean.set(true);
                    if (Ofk.gb.size() == 0) {
                        Ofk.pFY(true);
                    }
                }
            });
            db.ax(new Is<Throwable>() { // from class: com.bytedance.adsdk.pFY.Ofk.3
                @Override // com.bytedance.adsdk.pFY.Is
                public void gb(Throwable th) {
                    Ofk.gb.remove(str);
                    atomicBoolean.set(true);
                    if (Ofk.gb.size() == 0) {
                        Ofk.pFY(true);
                    }
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, Db<Czi>> map2 = gb;
                map2.put(str, db);
                if (map2.size() == 1) {
                    pFY(false);
                }
            }
        }
        return db;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(boolean z) {
        ArrayList arrayList = new ArrayList(pFY);
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList.get(i);
        }
    }
}
