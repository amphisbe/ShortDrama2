package com.smartdigimkt.y7;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class f implements h {
    private static final String d = "HttpLoaderInterceptor";
    private final Context a;
    private final Map<String, h> b;
    private final a c;

    @Override // com.smartdigimkt.y7.h
    public com.smartdigimkt.x7.e a(com.smartdigimkt.x7.c cVar) {
        h hVarA;
        if (this.a != null && cVar != null) {
            try {
                a aVar = this.c;
                eVarA = aVar != null ? aVar.a(cVar) : null;
                return ((eVarA == null || !eVarA.g()) && (hVarA = a(this.a, cVar)) != null) ? hVarA.a(cVar) : eVarA;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return eVarA;
    }

    public f(Context context) {
        context = context instanceof Activity ? context.getApplicationContext() : context;
        this.a = context;
        this.b = new ConcurrentHashMap();
        this.c = new a(context);
    }

    @Override // com.smartdigimkt.y7.h
    public void a(com.smartdigimkt.x7.e eVar, com.smartdigimkt.x7.c cVar) {
        if (this.a == null || eVar == null || cVar == null) {
            return;
        }
        try {
            a aVar = this.c;
            if (aVar != null) {
                aVar.a(eVar, cVar);
            }
            h hVarA = a(this.a, cVar);
            if (hVarA != null) {
                hVarA.a(eVar, cVar);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private h a(Context context, com.smartdigimkt.x7.c cVar) {
        h hVarA;
        if (cVar == null || this.b == null) {
            return null;
        }
        String strC = cVar.c();
        h hVar = this.b.get(strC);
        if (hVar != null) {
            return hVar;
        }
        synchronized (this) {
            hVarA = a(context, strC);
        }
        return hVarA;
    }

    private h a(Context context, String str) {
        h bVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.getClass();
        switch (str) {
            case "app_strategy":
                bVar = new b(context);
                break;
            case "eu_traffic":
                bVar = new e(context);
                break;
            case "get_area":
                bVar = new c(context);
                break;
        }
        if (bVar != null) {
            this.b.put(str, bVar);
        }
        return bVar;
    }
}
