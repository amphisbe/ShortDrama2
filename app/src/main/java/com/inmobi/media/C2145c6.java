package com.inmobi.media;

import java.util.Calendar;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.c6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2145c6 extends Lambda implements Function0 {
    public final /* synthetic */ C2162d6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2145c6(C2162d6 c2162d6) {
        super(0);
        this.a = c2162d6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        Z5 z5 = this.a.a;
        JSONObject jSONObject = z5.a;
        JSONArray jSONArray = z5.b;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("vitals", jSONObject);
        jSONObject2.put("log", jSONArray);
        String string = jSONObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        AbstractC2308m7.a("IncompleteLogFinalizer", string, this.a.a.c.a);
        String str = this.a.a.c.a;
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        Y6 y6 = this.a.a.c;
        Nc.d().b(new Y6(str, timeInMillis, 0, y6.d, true, y6.f));
        return Unit.INSTANCE;
    }
}
