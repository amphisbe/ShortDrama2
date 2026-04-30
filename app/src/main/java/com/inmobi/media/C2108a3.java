package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C2108a3 {
    public static final /* synthetic */ int e = 0;
    public final P9 a;
    public final TreeMap b;
    public final LinkedHashMap c;
    public final R2 d;

    public C2108a3(U2 networkRequest, P9 mNetworkResponse) {
        char c;
        short s;
        Intrinsics.checkNotNullParameter(networkRequest, "networkRequest");
        Intrinsics.checkNotNullParameter(mNetworkResponse, "mNetworkResponse");
        this.a = mNetworkResponse;
        TreeMap treeMap = new TreeMap(networkRequest.y);
        this.b = treeMap;
        this.c = new LinkedHashMap();
        I9 i9 = mNetworkResponse.d;
        Unit unit = null;
        if (i9 != null) {
            for (Map.Entry entry : treeMap.entrySet()) {
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                W2 w2 = new W2(null, (Config) value);
                w2.c = new R2((byte) 0, "Network error in fetching config.");
                LinkedHashMap linkedHashMap = this.c;
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                linkedHashMap.put(key, w2);
            }
            c = 3;
            s = 1;
            this.d = new R2((byte) 0, i9.b);
            Intrinsics.checkNotNullExpressionValue("a3", "TAG");
            Pair pairA = V2.a(this.b);
            Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("errorCode", Integer.valueOf(i9.a.a)), TuplesKt.to("name", (List) pairA.component1()), TuplesKt.to("lts", (List) pairA.component2()), TuplesKt.to("networkType", L3.q()));
            Pd pd = Pd.a;
            Pd.b("InvalidConfig", mapMutableMapOf, Td.a);
            unit = Unit.INSTANCE;
        } else {
            c = 3;
            s = 1;
        }
        if (unit == null) {
            try {
                JSONObject jSONObject = new JSONObject(this.a.a());
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    Config config = (Config) this.b.get(next);
                    if (config != null) {
                        Intrinsics.checkNotNull(config);
                        W2 w22 = new W2(jSONObject2, config);
                        LinkedHashMap linkedHashMap2 = this.c;
                        Intrinsics.checkNotNull(next);
                        linkedHashMap2.put(next, w22);
                    }
                }
                Pair pairA2 = V2.a(this.b);
                List list = (List) pairA2.component1();
                List list2 = (List) pairA2.component2();
                Pair pair = TuplesKt.to("name", list);
                Pair pair2 = TuplesKt.to("lts", list2);
                Pair[] pairArr = new Pair[2];
                pairArr[0] = pair;
                pairArr[s] = pair2;
                Map mapMutableMapOf2 = MapsKt.mutableMapOf(pairArr);
                Pd pd2 = Pd.a;
                Pd.b("ConfigFetched", mapMutableMapOf2, Td.a);
            } catch (JSONException e2) {
                String localizedMessage = e2.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Exception while parsing config";
                } else {
                    Intrinsics.checkNotNull(localizedMessage);
                }
                this.d = new R2((byte) 2, localizedMessage);
                Pair pairA3 = V2.a(this.b);
                List list3 = (List) pairA3.component1();
                List list4 = (List) pairA3.component2();
                Pair pair3 = TuplesKt.to("errorCode", Short.valueOf(s));
                Pair pair4 = TuplesKt.to("name", list3);
                Pair pair5 = TuplesKt.to("lts", list4);
                Pair pair6 = TuplesKt.to("networkType", L3.q());
                Pair[] pairArr2 = new Pair[4];
                pairArr2[0] = pair3;
                pairArr2[s] = pair4;
                pairArr2[2] = pair5;
                pairArr2[c] = pair6;
                Map mapMutableMapOf3 = MapsKt.mutableMapOf(pairArr2);
                Pd pd3 = Pd.a;
                Pd.b("InvalidConfig", mapMutableMapOf3, Td.a);
            }
        }
    }

    public final boolean a() {
        EnumC2337o4 enumC2337o4;
        I9 i9 = this.a.d;
        if ((i9 != null ? i9.a : null) == EnumC2337o4.i) {
            return true;
        }
        if (i9 == null || (enumC2337o4 = i9.a) == null) {
            enumC2337o4 = EnumC2337o4.e;
        }
        int i = enumC2337o4.a;
        return 500 <= i && i < 600;
    }
}
