package com.inmobi.media;

import android.content.ContentValues;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Pa extends T1 {
    @Override // com.inmobi.media.T1
    public final Object a(ContentValues contentValues) throws JSONException {
        String str;
        String str2;
        String str3;
        C2233hc c2233hc;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        String asString = contentValues.getAsString("id");
        String asString2 = contentValues.getAsString("url");
        JSONObject jSONObject2 = new JSONObject(contentValues.getAsString("headers"));
        Intrinsics.checkNotNullParameter(jSONObject2, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (true) {
            String str4 = "";
            if (!itKeys.hasNext()) {
                break;
            }
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            String string = jSONObject2.getString(next);
            if (string != null) {
                Intrinsics.checkNotNull(string);
                str4 = string;
            }
            linkedHashMap.put(next, str4);
        }
        boolean z = Boolean.parseBoolean(contentValues.getAsString("allow_redirects"));
        String asString3 = contentValues.getAsString("priority");
        boolean z2 = Boolean.parseBoolean(contentValues.getAsString("ack_required"));
        Integer asInteger = contentValues.getAsInteger("retry_count");
        int iIntValue = asInteger == null ? 0 : asInteger.intValue();
        String asString4 = contentValues.getAsString("owner");
        if (asString4 == null) {
            asString4 = "unknown";
        }
        String str5 = asString4;
        Long asLong = contentValues.getAsLong("retryAfter");
        Long asLong2 = contentValues.getAsLong("time_created");
        Intrinsics.checkNotNull(asString2);
        Intrinsics.checkNotNull(asString);
        Intrinsics.checkNotNull(asString3);
        Intrinsics.checkNotNull(asLong2);
        long jLongValue = asLong2.longValue();
        String json = contentValues.getAsString("telemetry_metadata");
        if (json != null) {
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                jSONObject = new JSONObject(json);
                str = asString3;
            } catch (JSONException unused) {
                str = asString3;
            }
            try {
                String string2 = jSONObject.getString("adType");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                str2 = asString2;
                str3 = asString;
                try {
                    Z zA = new X(string2).a(jSONObject.getLong("plId")).a();
                    String string3 = jSONObject.getString("markupType");
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String strOptString = jSONObject.optString("metadataBlob", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String string4 = jSONObject.getString("creativeType");
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    String string5 = jSONObject.getString("creativeId");
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    c2233hc = new C2233hc(zA, string3, strOptString, 0, string4, string5, jSONObject.getBoolean("isRewarded"), jSONObject.getInt("adPosition"), null, null, null);
                } catch (JSONException unused2) {
                    c2233hc = null;
                }
            } catch (JSONException unused3) {
                str2 = asString2;
                str3 = asString;
            }
        } else {
            str = asString3;
            str2 = asString2;
            str3 = asString;
            c2233hc = null;
        }
        return new C2518za(str2, str3, linkedHashMap, z, str, z2, iIntValue, str5, jLongValue, asLong, c2233hc);
    }

    public Pa() {
        super("pings", "(id TEXT PRIMARY KEY,url TEXT NOT NULL,headers TEXT,allow_redirects TEXT NOT NULL,priority TEXT NOT NULL,ack_required TEXT NOT NULL,time_created INTEGER NOT NULL,owner TEXT NOT NULL,retry_count INTEGER DEFAULT 0,retryAfter INTEGER DEFAULT 0,telemetry_metadata TEXT)");
    }

    @Override // com.inmobi.media.T1
    public final ContentValues b(Object obj) throws JSONException {
        C2518za item = (C2518za) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", item.b);
        contentValues.put("url", item.a);
        Map map = item.c;
        Intrinsics.checkNotNullParameter(map, "<this>");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), (String) entry.getValue());
        }
        contentValues.put("headers", jSONObject.toString());
        contentValues.put("allow_redirects", String.valueOf(item.d));
        contentValues.put("priority", item.e);
        contentValues.put("ack_required", String.valueOf(item.f));
        contentValues.put("time_created", Long.valueOf(item.i));
        contentValues.put("retry_count", Integer.valueOf(item.g));
        contentValues.put("owner", item.h);
        Long l = item.j;
        contentValues.put("retryAfter", Long.valueOf(l != null ? l.longValue() : 0L));
        C2233hc c2233hc = item.k;
        if (c2233hc != null) {
            String string = new JSONObject().put("plType", c2233hc.a.m()).put("plId", c2233hc.a.l()).put("adType", c2233hc.a.b()).put("markupType", c2233hc.b).put("networkType", L3.q()).put("creativeType", c2233hc.e).put("creativeId", c2233hc.f).put("isRewarded", c2233hc.g).put("adPosition", c2233hc.h).put("metadataBlob", c2233hc.c).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            contentValues.put("telemetry_metadata", string);
        }
        return contentValues;
    }

    public final ArrayList a(Integer num) {
        Intrinsics.checkNotNullParameter("high", "priority");
        return T1.a(this, "priority = ? AND retry_count >= ? AND retryAfter <= ?", new String[]{"high", "1", String.valueOf(System.currentTimeMillis())}, null, null, "time_created ASC", num, 12);
    }

    public final C2518za a(String priority) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        C2518za c2518za = (C2518za) CollectionsKt.firstOrNull((List) T1.a(this, "priority = ?", new String[]{priority}, null, null, "time_created ASC", 1, 12));
        if (c2518za == null) {
            return null;
        }
        a("id = ?", new String[]{c2518za.b});
        return c2518za;
    }
}
