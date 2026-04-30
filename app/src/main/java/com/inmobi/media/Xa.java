package com.inmobi.media;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Xa extends Lambda implements Function0 {
    public static final Xa a = new Xa();

    public Xa() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Ya.a.getClass();
        Context contextD = Uc.d();
        JSONObject jSONObject = null;
        if (contextD != null) {
            if (Ya.c == null) {
                Ya.c = new Sa(contextD, "pub_signals_store");
            }
            Sa sa = Ya.c;
            if (sa == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefDao");
                sa = null;
            }
            String strA = sa.a("saved_signals");
            if (strA != null) {
                jSONObject = new JSONObject(strA);
            }
        }
        return jSONObject == null ? new JSONObject() : jSONObject;
    }
}
