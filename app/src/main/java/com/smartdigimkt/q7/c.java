package com.smartdigimkt.q7;

import android.content.Context;
import com.smartdigimkt.sdk.api.format.IMyOfferAdManager;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class c implements IMyOfferAdManager {
    private static volatile c b;
    private final String a = c.class.getSimpleName();

    public static c a() {
        if (b == null) {
            synchronized (c.class) {
                try {
                    if (b == null) {
                        b = new c();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    @Override // com.smartdigimkt.sdk.api.format.IMyOfferAdManager
    public boolean checkOffersOutOfCap(Context context, String str) {
        if (context != null) {
            com.smartdigimkt.m6.b.p().d(context.getApplicationContext());
        }
        return com.smartdigimkt.i5.b.a(context).a(str);
    }

    @Override // com.smartdigimkt.sdk.api.format.IMyOfferAdManager
    public String getDefaultOfferId(Context context, String str) {
        if (context != null) {
            com.smartdigimkt.m6.b.p().d(context.getApplicationContext());
        }
        return com.smartdigimkt.i5.a.a(context).a(str);
    }

    @Override // com.smartdigimkt.sdk.api.format.IMyOfferAdManager
    public String getOutOfCapOfferIds(Context context) {
        if (context != null) {
            com.smartdigimkt.m6.b.p().d(context.getApplicationContext());
        }
        return com.smartdigimkt.i5.b.a(context).a();
    }

    @Override // com.smartdigimkt.sdk.api.format.IMyOfferAdManager
    public void preloadTopOnOffer(Context context, String str, JSONObject jSONObject) {
        if (context != null) {
            com.smartdigimkt.m6.b.p().d(context.getApplicationContext());
        }
        com.smartdigimkt.i5.a.a(context).a(str, jSONObject);
    }

    private c() {
    }
}
