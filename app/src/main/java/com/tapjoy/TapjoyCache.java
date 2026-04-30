package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class TapjoyCache {
    public static final String CACHE_DIRECTORY_NAME = "Tapjoy/Cache/";
    public static final int CACHE_LIMIT = -1;
    public static TapjoyCache f;
    public static boolean unit_test_mode;
    public final Context a;
    public TapjoyCacheMap b;
    public final Vector c;
    public final ExecutorService d;
    public final File e;

    public class CacheAssetThread implements Callable<Boolean> {
        public final URL a;
        public final String b;
        public final long c;

        public CacheAssetThread(URL url, String str, long j) {
            this.a = url;
            this.b = str;
            this.c = j;
            if (j <= 0) {
                this.c = 86400L;
            }
            TapjoyCache.this.c.add(TapjoyCache.a(url.toString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:101:0x01e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:103:0x01e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:109:? A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r6v12 */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v7, types: [java.io.OutputStream] */
        @Override // java.util.concurrent.Callable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Boolean call() throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 499
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TapjoyCache.CacheAssetThread.call():java.lang.Boolean");
        }
    }

    public Future<Boolean> cacheAssetFromURL(String str, String str2, long j) {
        try {
            URL url = new URL(str);
            if (!this.c.contains(a(str))) {
                return startCachingThread(url, str2, j);
            }
            TapjoyLog.d("URL is already in the process of being cached: ".concat(str));
            return null;
        } catch (MalformedURLException unused) {
            TapjoyLog.d("Invalid cache assetURL");
            return null;
        }
    }

    public static String a(String str) {
        if (str.startsWith("//")) {
            str = "http:".concat(str);
        }
        try {
            return new URL(str).getFile();
        } catch (MalformedURLException unused) {
            TapjoyLog.d("Invalid URL " + str);
            return "";
        }
    }

    public static TapjoyCache getInstance() {
        return f;
    }

    public static void setInstance(TapjoyCache tapjoyCache) {
        f = tapjoyCache;
    }

    public Future<Boolean> cacheAssetFromJSONObject(JSONObject jSONObject) {
        try {
            return cacheAssetFromURL(jSONObject.getString("url"), jSONObject.optString("offerId"), jSONObject.optLong(TapjoyConstants.TJC_TIME_TO_LIVE));
        } catch (JSONException unused) {
            TapjoyLog.d("Required parameters to cache an asset from JSON is not present");
            return null;
        }
    }

    public void cacheAssetGroup(JSONArray jSONArray, TJCacheListener tJCacheListener) {
        if (jSONArray != null && jSONArray.length() > 0) {
            new s0(this, jSONArray, tJCacheListener).start();
        } else if (tJCacheListener != null) {
            tJCacheListener.onCachingComplete(1);
        }
    }

    public String cachedAssetsToJSON() {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, TapjoyCachedAssetData> entry : this.b.entrySet()) {
            try {
                jSONObject.put(entry.getKey().toString(), entry.getValue().toRawJSONString());
            } catch (JSONException e) {
                TapjoyLog.w(e.getMessage());
            }
        }
        return jSONObject.toString();
    }

    public void clearTapjoyCache() {
        TapjoyLog.d("Cleaning Tapjoy cache!");
        TapjoyUtil.deleteFileOrDirectory(this.e);
        if (this.e.mkdirs()) {
            TapjoyLog.d("Created new cache directory at: " + this.e.getPath());
        }
        this.b = new TapjoyCacheMap(this.a, -1);
    }

    public TapjoyCacheMap getCachedData() {
        return this.b;
    }

    public boolean isURLCached(String str) {
        return this.b.get(a(str)) != null;
    }

    public boolean isURLDownloading(String str) {
        String strA;
        return (this.c == null || (strA = a(str)) == "" || !this.c.contains(strA)) ? false : true;
    }

    public void printCacheInformation() {
        TapjoyLog.d("------------- Cache Data -------------");
        TapjoyLog.d("Number of files in cache: " + this.b.size());
        TapjoyLog.d("Cache Size: " + TapjoyUtil.fileOrDirectorySize(this.e));
        TapjoyLog.d("--------------------------------------");
    }

    public Future<Boolean> startCachingThread(URL url, String str, long j) {
        if (url != null) {
            return this.d.submit(new CacheAssetThread(url, str, j));
        }
        return null;
    }

    public TapjoyCache(Context context) {
        if (f == null || unit_test_mode) {
            f = this;
            this.a = context;
            this.b = new TapjoyCacheMap(context, -1);
            this.c = new Vector();
            this.d = Executors.newFixedThreadPool(5);
            if (Environment.getExternalStorageDirectory() != null) {
                TapjoyUtil.deleteFileOrDirectory(new File(Environment.getExternalStorageDirectory(), "tapjoy"));
                TapjoyUtil.deleteFileOrDirectory(new File(Environment.getExternalStorageDirectory(), "tjcache/tmp/"));
            }
            File file = new File(context.getFilesDir() + "/Tapjoy/Cache/");
            this.e = file;
            if (!file.exists()) {
                if (file.mkdirs()) {
                    TapjoyLog.d("Created directory at: " + file.getPath());
                } else {
                    TapjoyLog.d("Error initializing cache");
                    f = null;
                }
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(TapjoyConstants.PREF_TAPJOY_CACHE, 0);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                File file2 = new File(entry.getKey());
                if (file2.exists() && file2.isFile()) {
                    TapjoyCachedAssetData tapjoyCachedAssetDataFromRawJSONString = TapjoyCachedAssetData.fromRawJSONString(entry.getValue().toString());
                    if (tapjoyCachedAssetDataFromRawJSONString != null) {
                        TapjoyLog.d("Loaded Asset: " + tapjoyCachedAssetDataFromRawJSONString.getAssetURL());
                        String strA = a(tapjoyCachedAssetDataFromRawJSONString.getAssetURL());
                        if (strA != null && !"".equals(strA) && strA.length() > 0) {
                            if (tapjoyCachedAssetDataFromRawJSONString.getTimeOfDeathInSeconds() < System.currentTimeMillis() / 1000) {
                                TapjoyLog.d("Asset expired, removing from cache: " + tapjoyCachedAssetDataFromRawJSONString.getAssetURL());
                                if (tapjoyCachedAssetDataFromRawJSONString.getLocalFilePath() != null && tapjoyCachedAssetDataFromRawJSONString.getLocalFilePath().length() > 0) {
                                    TapjoyUtil.deleteFileOrDirectory(new File(tapjoyCachedAssetDataFromRawJSONString.getLocalFilePath()));
                                }
                            } else {
                                this.b.put(strA, tapjoyCachedAssetDataFromRawJSONString);
                            }
                        } else {
                            TapjoyLog.d("Removing asset because deserialization failed.");
                            editorEdit.remove(entry.getKey()).apply();
                        }
                    } else {
                        TapjoyLog.d("Removing asset because deserialization failed.");
                        editorEdit.remove(entry.getKey()).apply();
                    }
                } else {
                    TapjoyLog.d("Removing reference to missing asset: " + entry.getKey());
                    editorEdit.remove(entry.getKey()).apply();
                }
            }
        }
    }

    public TapjoyCachedAssetData getCachedDataForURL(String str) {
        String strA = a(str);
        if (strA != "") {
            return this.b.get(strA);
        }
        return null;
    }

    public String getPathOfCachedURL(String str) {
        String strA = a(str);
        if (strA != "" && this.b.containsKey(strA)) {
            TapjoyCachedAssetData tapjoyCachedAssetData = this.b.get(strA);
            if (new File(tapjoyCachedAssetData.getLocalFilePath()).exists()) {
                return tapjoyCachedAssetData.getLocalURL();
            }
            getInstance().removeAssetFromCache(str);
        }
        return str;
    }

    public boolean removeAssetFromCache(String str) {
        String strA = a(str);
        if (strA != "" && this.b.remove((Object) strA) != null) {
            return true;
        }
        return false;
    }
}
