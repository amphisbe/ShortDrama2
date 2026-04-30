package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.media.Ya;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Ya {
    public static Sa c;
    public static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(Ya.class, "cachedJson", "getCachedJson()Lorg/json/JSONObject;", 0))};
    public static final Ya a = new Ya();
    public static final C2477x1 d = new C2477x1((Object) new JSONObject(), (Function0) Xa.a, true, true);

    public static void b() {
        final Context contextD = Uc.d();
        if (contextD != null) {
            Uc.a(new Runnable() { // from class: i丨l.III
                @Override // java.lang.Runnable
                public final void run() {
                    Ya.a(contextD);
                }
            });
        }
    }

    public final LinkedHashMap a() {
        String str;
        Iterator<Map.Entry<String, String>> it;
        JSONObject jSONObject = (JSONObject) d.getValue(this, b[0]);
        LinkedHashMap linkedHashMap = O2.a;
        SignalsConfig.PublisherConfig publisher = ((SignalsConfig) AbstractC2354p5.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getPublisher();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, String> entry : publisher.getGeneralKeys().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (jSONObject.has(key)) {
                int iHashCode = value.hashCode();
                if (iHashCode != -1325958191) {
                    if (iHashCode != -891985903) {
                        if (iHashCode != 104431) {
                            if (iHashCode == 3029738 && value.equals("bool")) {
                                linkedHashMap2.put(key, Boolean.valueOf(jSONObject.optBoolean(key)));
                            }
                        } else if (value.equals(com.safedk.android.analytics.brandsafety.m.w)) {
                            linkedHashMap2.put(key, Integer.valueOf(jSONObject.optInt(key)));
                        }
                    } else if (value.equals("string")) {
                        String strOptString = jSONObject.optString(key);
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        linkedHashMap2.put(key, strOptString);
                    }
                } else if (value.equals("double")) {
                    linkedHashMap2.put(key, Double.valueOf(jSONObject.optDouble(key)));
                }
            }
        }
        Iterator<Map.Entry<String, String>> it2 = publisher.getAdSpecificKeys().entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<String, String> next = it2.next();
            String key2 = next.getKey();
            String value2 = next.getValue();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(key2);
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                int i = 0;
                while (i < length) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(key2);
                    sb.append('_');
                    if (i == 0) {
                        str = "ban";
                    } else if (i == 1) {
                        str = com.safedk.android.analytics.brandsafety.m.w;
                    } else if (i == 2) {
                        str = "rew";
                    } else if (i != 3) {
                        it = it2;
                        i++;
                        it2 = it;
                    } else {
                        str = "nat";
                    }
                    sb.append(str);
                    String string = sb.toString();
                    int iHashCode2 = value2.hashCode();
                    it = it2;
                    if (iHashCode2 != -1325958191) {
                        if (iHashCode2 != -891985903) {
                            if (iHashCode2 != 104431) {
                                if (iHashCode2 == 3029738 && value2.equals("bool")) {
                                    linkedHashMap2.put(string, Boolean.valueOf(jSONArrayOptJSONArray.optBoolean(i)));
                                }
                            } else if (value2.equals(com.safedk.android.analytics.brandsafety.m.w)) {
                                linkedHashMap2.put(string, Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
                            }
                        } else if (value2.equals("string")) {
                            String strOptString2 = jSONArrayOptJSONArray.optString(i);
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            linkedHashMap2.put(string, strOptString2);
                        }
                    } else if (value2.equals("double")) {
                        linkedHashMap2.put(string, Double.valueOf(jSONArrayOptJSONArray.optDouble(i)));
                    }
                    i++;
                    it2 = it;
                }
            }
        }
        return linkedHashMap2;
    }

    public static final void b(JSONObject this_saveSignalsToPersistentCache) {
        Intrinsics.checkNotNullParameter(this_saveSignalsToPersistentCache, "$this_saveSignalsToPersistentCache");
        Context contextD = Uc.d();
        if (contextD != null) {
            a.getClass();
            if (c == null) {
                c = new Sa(contextD, "pub_signals_store");
            }
            Sa sa = c;
            if (sa == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefDao");
                sa = null;
            }
            String string = this_saveSignalsToPersistentCache.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sa.a("saved_signals", string);
            d.a();
            AbstractC2228h7.a((byte) 2, "PubSignalsStore", "Publisher Signals saved successfully.");
        }
    }

    public static final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "$context");
        try {
            a.getClass();
            if (c == null) {
                c = new Sa(context, "pub_signals_store");
            }
            Sa sa = c;
            if (sa == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefDao");
                sa = null;
            }
            sa.c("saved_signals");
            d.a();
        } catch (Exception e) {
            AbstractC2228h7.a((byte) 1, "PubSignalsStore", "Publisher signals could not be reset.");
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    public static LinkedHashMap a(LinkedHashMap linkedHashMap, SignalsConfig.PublisherConfig publisherConfig) {
        Object objA;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.putAll(linkedHashMap);
        for (Map.Entry<String, String> entry : publisherConfig.getGeneralKeys().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            Object obj = linkedHashMap.get(key);
            if (obj != null && (objA = a(obj, value)) != null) {
                linkedHashMap3.remove(key);
                linkedHashMap2.put(key, objA);
            }
        }
        for (Map.Entry<String, String> entry2 : publisherConfig.getAdSpecificKeys().entrySet()) {
            String key2 = entry2.getKey();
            String value2 = entry2.getValue();
            String str = key2 + "_ban";
            String str2 = key2 + "_int";
            String str3 = key2 + "_rew";
            String str4 = key2 + "_nat";
            Object obj2 = linkedHashMap.get(str);
            Object objA2 = obj2 != null ? a(obj2, value2) : null;
            Object obj3 = linkedHashMap.get(str2);
            Object objA3 = obj3 != null ? a(obj3, value2) : null;
            Object obj4 = linkedHashMap.get(str3);
            Object objA4 = obj4 != null ? a(obj4, value2) : null;
            Object obj5 = linkedHashMap.get(str4);
            Object objA5 = obj5 != null ? a(obj5, value2) : null;
            if (objA2 != null || objA3 != null || objA4 != null || objA5 != null) {
                if (objA2 != null) {
                    linkedHashMap3.remove(str);
                }
                if (objA3 != null) {
                    linkedHashMap3.remove(str2);
                }
                if (objA4 != null) {
                    linkedHashMap3.remove(str3);
                }
                if (objA5 != null) {
                    linkedHashMap3.remove(str4);
                }
                JSONArray jSONArray = new JSONArray();
                if (objA2 == null) {
                    objA2 = a(value2);
                }
                JSONArray jSONArrayPut = jSONArray.put(objA2);
                if (objA3 == null) {
                    objA3 = a(value2);
                }
                JSONArray jSONArrayPut2 = jSONArrayPut.put(objA3);
                if (objA4 == null) {
                    objA4 = a(value2);
                }
                JSONArray jSONArrayPut3 = jSONArrayPut2.put(objA4);
                if (objA5 == null) {
                    objA5 = a(value2);
                }
                JSONArray jSONArrayPut4 = jSONArrayPut3.put(objA5);
                Intrinsics.checkNotNullExpressionValue(jSONArrayPut4, "put(...)");
                linkedHashMap2.put(key2, jSONArrayPut4);
            }
        }
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            AbstractC2228h7.a((byte) 1, "PubSignalsStore", "Publisher Signal, " + ((String) entry3.getKey()) + '=' + entry3.getValue() + " Not supported");
        }
        return linkedHashMap2;
    }

    public static Object a(Object obj, String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1325958191) {
            if (!str.equals("double")) {
                return null;
            }
            if (obj instanceof Double) {
                return (Double) obj;
            }
            if (obj instanceof Integer) {
                return Double.valueOf(((Number) obj).intValue());
            }
            if (obj instanceof Float) {
                return Double.valueOf(((Number) obj).floatValue());
            }
            return null;
        }
        if (iHashCode == -891985903) {
            if (str.equals("string") && (obj instanceof String)) {
                return (String) obj;
            }
            return null;
        }
        if (iHashCode != 104431) {
            if (iHashCode == 3029738 && str.equals("bool") && (obj instanceof Boolean)) {
                return (Boolean) obj;
            }
            return null;
        }
        if (str.equals(com.safedk.android.analytics.brandsafety.m.w) && (obj instanceof Integer)) {
            return (Integer) obj;
        }
        return null;
    }

    public static Object a(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1325958191) {
            if (iHashCode == -891985903) {
                str.equals("string");
            } else if (iHashCode != 104431) {
                if (iHashCode == 3029738) {
                    str.equals("bool");
                }
            } else if (str.equals(com.safedk.android.analytics.brandsafety.m.w)) {
                return Integer.valueOf(Integer.parseInt("-1"));
            }
        } else if (str.equals("double")) {
            return Double.valueOf(Double.parseDouble("-1"));
        }
        return "-1";
    }

    public static JSONObject a(LinkedHashMap linkedHashMap) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                jSONObject.put(str, value);
            } else if (value instanceof Integer) {
                jSONObject.put(str, ((Number) value).intValue());
            } else if (value instanceof Boolean) {
                jSONObject.put(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Double) {
                jSONObject.put(str, ((Number) value).doubleValue());
            } else if (value instanceof JSONArray) {
                jSONObject.put(str, value);
            }
        }
        return jSONObject;
    }

    public static void a(final JSONObject jSONObject) {
        Uc.a(new Runnable() { // from class: i丨l.I丨1L
            @Override // java.lang.Runnable
            public final void run() {
                Ya.b(jSONObject);
            }
        });
    }

    public static JSONObject a(JSONObject jSONObject, SignalsConfig.PublisherConfig publisherConfig) {
        if (jSONObject.toString().length() <= publisherConfig.getPayloadSize()) {
            return jSONObject;
        }
        AbstractC2228h7.a((byte) 1, "PubSignalsStore", "Publisher Signal payload size exceeded.");
        S5 s5 = S5.a;
        C2191f2 event = new C2191f2(new IllegalStateException("Publisher signals size exceeds the limit"));
        Intrinsics.checkNotNullParameter(event, "event");
        S5.d.a(event);
        return null;
    }
}
