package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ye, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2506ye {
    public final Be a;
    public final LinkedHashSet b;

    public final void a(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        synchronized (AbstractC2490xe.class) {
            try {
                if (this.a.A.get()) {
                    return;
                }
                AbstractC2490xe.a();
                Q5.b(AbstractC2522ze.a(jSONObject, Q5.b()));
                JSONObject jSONObjectA = AbstractC2522ze.a(Q5.b());
                for (InMobiUnifiedIdInterface inMobiUnifiedIdInterface : this.b) {
                    if (jSONObjectA == null) {
                        AbstractC2522ze.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.NO_LOCAL_DATA_PRESENT));
                    } else {
                        AbstractC2522ze.a(inMobiUnifiedIdInterface, jSONObjectA, null);
                    }
                }
                this.b.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C2506ye(Be networkRequest, LinkedHashSet inMobiUnifiedIdInterfaceSet) {
        Intrinsics.checkNotNullParameter(networkRequest, "networkRequest");
        Intrinsics.checkNotNullParameter(inMobiUnifiedIdInterfaceSet, "inMobiUnifiedIdInterfaceSet");
        this.a = networkRequest;
        this.b = inMobiUnifiedIdInterfaceSet;
    }

    public final void a(I9 i9) {
        EnumC2337o4 enumC2337o4;
        synchronized (AbstractC2490xe.class) {
            if (i9 != null) {
                try {
                    enumC2337o4 = i9.a;
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                enumC2337o4 = null;
            }
            Objects.toString(enumC2337o4);
            Objects.toString(i9 != null ? i9.a : null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (i9 != null) {
                linkedHashMap.put("errorCode", i9.a);
            }
            Pd pd = Pd.a;
            Pd.b("UnifiedIdNetworkResponseFailure", linkedHashMap, Td.a);
            if (this.a.A.get()) {
                return;
            }
            AbstractC2490xe.a();
            a();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037 A[Catch: all -> 0x0033, JSONException -> 0x0035, TryCatch #1 {JSONException -> 0x0035, blocks: (B:4:0x000d, B:6:0x0013, B:8:0x001d, B:9:0x0023, B:11:0x0029, B:16:0x0037, B:17:0x003d, B:19:0x0043), top: B:27:0x000d, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r5 = this;
            java.lang.String r0 = "ufids"
            org.json.JSONObject r1 = com.inmobi.media.Q5.b()
            org.json.JSONObject r1 = com.inmobi.media.AbstractC2522ze.a(r1)
            r2 = 0
            if (r1 == 0) goto L37
            boolean r3 = r1.has(r0)     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
            if (r3 == 0) goto L37
            org.json.JSONArray r0 = r1.getJSONArray(r0)     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
            int r0 = r0.length()     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
            if (r0 <= 0) goto L37
            java.util.LinkedHashSet r0 = r5.b     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
        L23:
            boolean r3 = r0.hasNext()     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
            if (r3 == 0) goto L57
            java.lang.Object r3 = r0.next()     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
            com.inmobi.unifiedId.InMobiUnifiedIdInterface r3 = (com.inmobi.unifiedId.InMobiUnifiedIdInterface) r3     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
            com.inmobi.media.AbstractC2522ze.a(r3, r1, r2)     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
            goto L23
        L33:
            r0 = move-exception
            goto L5d
        L35:
            r0 = move-exception
            goto L54
        L37:
            java.util.LinkedHashSet r0 = r5.b     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
        L3d:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
            if (r1 == 0) goto L57
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
            com.inmobi.unifiedId.InMobiUnifiedIdInterface r1 = (com.inmobi.unifiedId.InMobiUnifiedIdInterface) r1     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
            java.lang.Error r3 = new java.lang.Error     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
            java.lang.String r4 = "Fetching the unifiedIds from ID Service has failed and there are no unified ids present in cache"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
            com.inmobi.media.AbstractC2522ze.a(r1, r2, r3)     // Catch: java.lang.Throwable -> L33 org.json.JSONException -> L35
            goto L3d
        L54:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L33
        L57:
            java.util.LinkedHashSet r0 = r5.b
            r0.clear()
            return
        L5d:
            java.util.LinkedHashSet r1 = r5.b
            r1.clear()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2506ye.a():void");
    }
}
