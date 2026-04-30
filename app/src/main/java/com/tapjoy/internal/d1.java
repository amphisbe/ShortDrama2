package com.tapjoy.internal;

import android.os.SystemClock;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.tapjoy.TJCacheListener;
import com.tapjoy.TJError;
import com.tapjoy.TJOfferwallDiscoverRequestListener;
import com.tapjoy.TJPlacementData;
import com.tapjoy.TJPlacementManager;
import com.tapjoy.TJPlacementRequestListener;
import com.tapjoy.TapjoyCache;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.TapjoyException;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyUtil;
import com.tapjoy.internal.d1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class d1 extends t0 {
    public List i;
    public final c1 j;

    public static final void a(f2 response, TJOfferwallDiscoverRequestListener callback) {
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        int i = response.a;
        if (i == 200) {
            callback.onContentRequestSuccess(response);
        } else {
            callback.onContentRequestFailure(new TJError(i, "Unknown Error"));
        }
    }

    public final HashMap b() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        return map;
    }

    public d1() {
        List currencyList = CollectionsKt.emptyList();
        c1 placement = new c1();
        Intrinsics.checkNotNullParameter(currencyList, "currencyList");
        Intrinsics.checkNotNullParameter(placement, "placement");
        this.i = currencyList;
        this.j = placement;
    }

    public final String c() {
        return TapjoyConnectCore.getInstance().getPlacementURL() + "v2/content?";
    }

    public final void a(String placementKey, String placementName, boolean z, String str, HashMap currencyMap, final com.tapjoy.a0 callback) {
        Intrinsics.checkNotNullParameter(placementKey, "placementKey");
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(currencyMap, "currencyMap");
        Intrinsics.checkNotNullParameter(callback, "callback");
        c1 c1Var = this.j;
        c1Var.a = placementName;
        c1Var.d = z;
        c1Var.c = str;
        List list = MapsKt.toList(currencyMap);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (true) {
            Integer num = null;
            if (!it.hasNext()) {
                break;
            }
            Pair pair = (Pair) it.next();
            String str2 = (String) pair.getFirst();
            Integer num2 = (Integer) ((Pair) pair.getSecond()).getFirst();
            if (num2 == null || num2.intValue() != -9999) {
                num = (Integer) ((Pair) pair.getSecond()).getFirst();
            }
            arrayList.add(new x0(str2, num, (Integer) ((Pair) pair.getSecond()).getSecond()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            x0 x0Var = (x0) obj;
            if (x0Var.b != null || x0Var.c != null) {
                arrayList2.add(obj);
            }
        }
        this.i = arrayList2;
        f2 f2VarA = e2.a(c(), b(), a().toString());
        TJPlacementData tJPlacementData = new TJPlacementData(c(), placementKey, placementName, f2VarA.b, UUID.randomUUID().toString());
        if (!Intrinsics.areEqual(f2VarA.a("x-tapjoy-prerender"), "0")) {
            tJPlacementData.setPrerenderingRequested(true);
        }
        TapjoyLog.d("Tapjoy-Server-Debug: " + f2VarA.a("X-Tapjoy-Debug"));
        if (!Intrinsics.areEqual(f2VarA.a("x-tapjoy-handle-dismiss-on-pause"), "0")) {
            tJPlacementData.setHandleDismissOnPause(true);
        }
        long j = f2VarA.e;
        if (j > 0) {
            long jElapsedRealtime = f2VarA.d;
            if (jElapsedRealtime <= 0) {
                int i = h2.d;
                jElapsedRealtime = SystemClock.elapsedRealtime() + h2.c;
            }
            long j2 = j - jElapsedRealtime;
            if (j2 > 0) {
                tJPlacementData.setRequestExpiration(Long.valueOf(SystemClock.elapsedRealtime() + j2));
            }
        } else {
            tJPlacementData.setRequestExpiration(0L);
        }
        int i2 = f2VarA.a;
        if (i2 == 0) {
            String str3 = f2VarA.b;
            if (str3 == null) {
                str3 = TapjoyErrorMessage.NETWORK_ERROR;
            }
            callback.b.a(callback.a, new TJError(i2, str3));
            return;
        }
        if (i2 != 200) {
            callback.b.a(callback.a);
            return;
        }
        String strA = f2VarA.a("Content-Type");
        if (!TextUtils.isEmpty(strA) && StringsKt.contains$default((CharSequence) strA, (CharSequence) "json", false, 2, (Object) null)) {
            if (Intrinsics.areEqual(f2VarA.a("X-Tapjoy-Disable-Preload"), "1")) {
                try {
                    if (f2VarA.b != null) {
                        try {
                            TapjoyLog.d("Disable preload flag is set for placement " + tJPlacementData.getPlacementName());
                            String str4 = f2VarA.b;
                            if (str4 == null) {
                                str4 = JsonUtils.EMPTY_JSON;
                            }
                            tJPlacementData.setRedirectURL(new JSONObject(str4).getString("redirect_url"));
                            tJPlacementData.setPreloadDisabled(true);
                            tJPlacementData.setHasProgressSpinner(true);
                            TapjoyLog.d("redirect_url:" + tJPlacementData.getRedirectURL());
                            callback.onContentRequestSuccess(tJPlacementData);
                            callback.b.a();
                            return;
                        } catch (JSONException unused) {
                            throw new TapjoyException("PlacementRequest request failed, malformed server response");
                        }
                    }
                    throw new TapjoyException("PlacementRequest request failed due to null response");
                } catch (TapjoyException e) {
                    callback.b.a(callback.a, new TJError(f2VarA.a, e.getMessage() + " for placement " + tJPlacementData.getPlacementName()));
                    return;
                }
            }
            return;
        }
        callback.onContentRequestSuccess(tJPlacementData);
        String strA2 = f2VarA.a("x-tapjoy-cacheable-assets");
        try {
            if (!TJPlacementManager.canCachePlacement()) {
                TapjoyLog.i("Placement caching limit reached. No content will be cached for placement " + tJPlacementData.getPlacementName());
                callback.onCachingCompleted();
                return;
            }
            JSONArray jSONArray = new JSONArray(strA2);
            if (jSONArray.length() > 0) {
                TapjoyLog.i("Begin caching content for placement " + tJPlacementData.getPlacementName());
                TJPlacementManager.incrementPlacementCacheCount();
                tJPlacementData.setDidIncrementCache(true);
                TapjoyCache.getInstance().cacheAssetGroup(jSONArray, new TJCacheListener() { // from class: iL丨1.l丨Li1LL
                    @Override // com.tapjoy.TJCacheListener
                    public final void onCachingComplete(int i3) {
                        d1.a(callback, i3);
                    }
                });
                return;
            }
            callback.onCachingCompleted();
        } catch (Exception e2) {
            callback.onCachingCompleted();
            TapjoyLog.d("Error while handling placement cache: " + e2.getMessage());
        }
    }

    public static final void a(TJPlacementRequestListener callback, int i) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        callback.onCachingCompleted();
    }

    public final void a(String placementName, final com.tapjoy.b0 callback) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        c1 c1Var = this.j;
        c1Var.a = placementName;
        c1Var.b = true;
        final f2 f2VarA = e2.a(c(), b(), a().toString());
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: iL丨1.I丨L
            @Override // java.lang.Runnable
            public final void run() {
                d1.a(f2VarA, callback);
            }
        });
    }

    @Override // com.tapjoy.internal.t0
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        c1 c1Var = this.j;
        c1Var.getClass();
        JSONObject jSONObject = new JSONObject();
        q.a(jSONObject, "name", c1Var.a);
        q.a(jSONObject, "entry_point", c1Var.c);
        q.a(jSONObject, "system_placement", Boolean.valueOf(c1Var.d));
        q.a(jSONObject, "offerwall_discover", Boolean.valueOf(c1Var.b));
        q.a(jSONObjectA, "placement", jSONObject);
        JSONArray jSONArray = new JSONArray();
        for (x0 x0Var : this.i) {
            x0Var.getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", x0Var.a);
            Integer num = x0Var.b;
            if (num != null) {
                q.a(jSONObject2, "balance", Integer.valueOf(num.intValue()));
            }
            Integer num2 = x0Var.c;
            if (num2 != null) {
                q.a(jSONObject2, "amount_required", Integer.valueOf(num2.intValue()));
            }
            jSONArray.put(jSONObject2);
        }
        Unit unit = Unit.INSTANCE;
        q.a(jSONObjectA, "currencies", jSONArray);
        q.a(jSONObjectA, "retry", null);
        return jSONObjectA;
    }
}
