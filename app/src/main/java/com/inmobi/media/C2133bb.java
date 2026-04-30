package com.inmobi.media;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.android.billingclient.api.BillingClient;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.bb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2133bb extends Lambda implements Function1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2133bb() {
        super(1);
        String str = C2167db.a;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C6 c6A;
        C2184eb c2184eb = (C2184eb) obj;
        C2167db.d = 2;
        if (c2184eb == null) {
            C2439ub c2439ub = C2167db.b;
            if (c2439ub != null) {
                c2439ub.a = null;
                BillingClient billingClient = c2439ub.b;
                if (billingClient != null) {
                    billingClient.endConnection();
                }
            }
            C2167db.b = null;
        } else {
            c2184eb.toString();
            JSONObject jSONObject = new JSONObject();
            int i = c2184eb.a;
            if (i > 0) {
                jSONObject.put("p", i);
            }
            int i2 = c2184eb.b;
            if (i2 > 0) {
                jSONObject.put(CmcdData.STREAMING_FORMAT_SS, i2);
            }
            String nipMapJSON = jSONObject.length() == 0 ? null : jSONObject.toString();
            if (nipMapJSON != null) {
                C2167db.a = nipMapJSON;
                Intrinsics.checkNotNullParameter(nipMapJSON, "nipMapJSON");
                Intrinsics.checkNotNullParameter(nipMapJSON, "nipMapJSON");
                Context contextD = Uc.d();
                if (contextD != null) {
                    ConcurrentHashMap concurrentHashMap = C6.b;
                    c6A = B6.a(contextD, "purchase_store");
                } else {
                    c6A = null;
                }
                if (c6A != null) {
                    C6.a(c6A, "purchase_pref", nipMapJSON, false, 4, (Object) null);
                }
            }
            C2439ub c2439ub2 = C2167db.b;
            if (c2439ub2 != null) {
                c2439ub2.a = null;
                BillingClient billingClient2 = c2439ub2.b;
                if (billingClient2 != null) {
                    billingClient2.endConnection();
                }
            }
            C2167db.b = null;
        }
        return Unit.INSTANCE;
    }
}
