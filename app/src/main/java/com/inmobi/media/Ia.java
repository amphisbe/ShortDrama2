package com.inmobi.media;

import com.inmobi.media.Ia;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Ia implements La {
    public final Ha a;
    public final C2329nc b;
    public final String c;
    public final AtomicBoolean d;

    public static final void a(Ia this$0, String json) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(json, "$json");
        this$0.getClass();
        try {
            for (C2518za c2518za : this$0.a(json)) {
                this$0.c(c2518za.e);
                a(c2518za);
            }
        } catch (Exception e) {
            a(this$0, (short) 2244);
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        } catch (NoClassDefFoundError e2) {
            a(this$0, (short) 2245);
            S5 s52 = S5.a;
            C2191f2 event = new C2191f2(e2);
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
        } catch (JSONException unused) {
            a(this$0, (short) 2243);
            Ha ha = this$0.a;
            if (ha != null) {
                EnumC2321n4[] enumC2321n4Arr = EnumC2321n4.a;
                ((Yb) ha).a("", -104, "Ping JSON is invalid", System.currentTimeMillis(), 0);
            }
        }
    }

    public final void b(final String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        ((ScheduledThreadPoolExecutor) AbstractC2512z4.b.getValue()).execute(new Runnable() { // from class: i丨l.LIlIlIL
            @Override // java.lang.Runnable
            public final void run() {
                Ia.a(this.f16217ill, json);
            }
        });
    }

    public final void c(String priority) {
        C2329nc c2329nc = this.b;
        if (c2329nc != null) {
            Intrinsics.checkNotNullParameter(priority, "priority");
            Map mapA = c2329nc.a();
            mapA.put("trigger", priority);
            Oa.a("PingStarted", mapA);
        }
    }

    public Ia(Ha ha, C2329nc c2329nc) {
        this.a = ha;
        this.b = c2329nc;
        String id = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(id, "toString(...)");
        this.c = id;
        this.d = new AtomicBoolean(false);
        C2127b5 c2127b5 = Aa.a;
        if (c2127b5 != null) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(this, "listener");
            c2127b5.b.put(id, new WeakReference(this));
            Iterator it = c2127b5.b.entrySet().iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (((WeakReference) ((Map.Entry) next).getValue()).get() == null) {
                    it.remove();
                }
            }
        }
        F3 f3 = Aa.b;
        if (f3 != null) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(this, "listener");
            f3.b.put(id, new WeakReference(this));
            Iterator it2 = f3.b.entrySet().iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                if (((WeakReference) ((Map.Entry) next2).getValue()).get() == null) {
                    it2.remove();
                }
            }
        }
    }

    public static void a(C2518za c2518za) {
        Objects.toString(c2518za);
        if (Intrinsics.areEqual(c2518za.e, "high")) {
            C2127b5 c2127b5 = Aa.a;
            if (c2127b5 != null) {
                c2127b5.b(c2518za);
                return;
            }
            return;
        }
        F3 f3 = Aa.b;
        if (f3 != null) {
            f3.b(c2518za);
        }
    }

    public final List a(String str) {
        URI uri;
        String host;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray(str);
        if (jSONArray.length() == 0) {
            a(this, (short) 2253);
            Ha ha = this.a;
            if (ha != null) {
                EnumC2321n4[] enumC2321n4Arr = EnumC2321n4.a;
                ((Yb) ha).a("", -105, "Ping array is empty", System.currentTimeMillis(), 0);
            }
            return CollectionsKt.emptyList();
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                a(this, (short) 2254);
            } else {
                String strOptString = jSONObjectOptJSONObject.optString("id");
                if (strOptString != null && !StringsKt.isBlank(strOptString)) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("url");
                    if (strOptString2 != null && !StringsKt.isBlank(strOptString2)) {
                        Intrinsics.checkNotNull(strOptString2);
                        try {
                            uri = new URI(strOptString2);
                        } catch (Exception unused) {
                        }
                        if ((Intrinsics.areEqual(uri.getScheme(), "http") || Intrinsics.areEqual(uri.getScheme(), "https")) && (host = uri.getHost()) != null && !StringsKt.isBlank(host)) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("headers");
                            if (jSONObjectOptJSONObject2 != null) {
                                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    Intrinsics.checkNotNull(next);
                                    String strOptString3 = jSONObjectOptJSONObject2.optString(next, "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                    linkedHashMap.put(next, strOptString3);
                                }
                            }
                            boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("allowRedirects", true);
                            String strOptString4 = jSONObjectOptJSONObject.optString("priority", "normal");
                            boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("ackRequired", false);
                            Intrinsics.checkNotNull(strOptString);
                            String str2 = strOptString4 == null ? "normal" : strOptString4;
                            String str3 = this.c;
                            C2329nc c2329nc = this.b;
                            arrayList.add(new C2518za(strOptString2, strOptString, linkedHashMap, zOptBoolean, str2, zOptBoolean2, 0, str3, System.currentTimeMillis(), null, c2329nc != null ? c2329nc.a : null));
                        } else {
                            a(this, (short) 2256);
                            Ha ha2 = this.a;
                            if (ha2 != null) {
                                Intrinsics.checkNotNull(strOptString);
                                EnumC2321n4[] enumC2321n4Arr2 = EnumC2321n4.a;
                                ((Yb) ha2).a(strOptString, -102, "Ping url is invalid", System.currentTimeMillis(), 0);
                            }
                        }
                    } else {
                        a(this, (short) 2252);
                        Ha ha3 = this.a;
                        if (ha3 != null) {
                            Intrinsics.checkNotNull(strOptString);
                            EnumC2321n4[] enumC2321n4Arr3 = EnumC2321n4.a;
                            ((Yb) ha3).a(strOptString, -103, "Ping URL is missing", System.currentTimeMillis(), 0);
                        }
                    }
                } else {
                    a(this, (short) 2255);
                    Ha ha4 = this.a;
                    if (ha4 != null) {
                        Intrinsics.checkNotNull(strOptString);
                        EnumC2321n4[] enumC2321n4Arr4 = EnumC2321n4.a;
                        ((Yb) ha4).a(strOptString, com.smartdigimkt.a6.d.n, "Ping ID is missing", System.currentTimeMillis(), 0);
                    }
                }
            }
        }
        return arrayList;
    }

    public static void a(Ia ia, short s) {
        C2329nc c2329nc = ia.b;
        if (c2329nc != null) {
            Intrinsics.checkNotNullParameter("unknown", "priority");
            Map mapA = c2329nc.a();
            mapA.put("errorCode", Short.valueOf(s));
            mapA.put("trigger", "unknown");
            mapA.put("retryCount", String.valueOf(0));
            Oa.a("PingFailed", mapA);
        }
    }
}
