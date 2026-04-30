package com.tapjoy;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class s0 extends Thread {
    public final /* synthetic */ JSONArray a;
    public final /* synthetic */ TJCacheListener b;
    public final /* synthetic */ TapjoyCache c;

    public s0(TapjoyCache tapjoyCache, JSONArray jSONArray, TJCacheListener tJCacheListener) {
        this.c = tapjoyCache;
        this.a = jSONArray;
        this.b = tJCacheListener;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        TapjoyLog.d("Starting to cache asset group size of " + this.a.length());
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.a.length(); i++) {
            try {
                Future<Boolean> futureCacheAssetFromJSONObject = this.c.cacheAssetFromJSONObject(this.a.getJSONObject(i));
                if (futureCacheAssetFromJSONObject != null) {
                    arrayList.add(futureCacheAssetFromJSONObject);
                }
            } catch (JSONException unused) {
                TapjoyLog.d("Failed to load JSON object from JSONArray");
            }
        }
        Iterator it = arrayList.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            try {
            } catch (InterruptedException e) {
                TapjoyLog.d("Caching thread failed: " + e.getMessage());
            } catch (ExecutionException e2) {
                TapjoyLog.d("Caching thread failed: " + e2.getMessage());
            }
            if (!((Boolean) ((Future) it.next()).get()).booleanValue()) {
                i2 = 2;
            }
        }
        TapjoyLog.d("Finished caching group");
        TJCacheListener tJCacheListener = this.b;
        if (tJCacheListener != null) {
            tJCacheListener.onCachingComplete(i2);
        }
    }
}
