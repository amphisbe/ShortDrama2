package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class F5 implements Runnable {
    public final C2506ye a;
    public final Be b;

    public F5(C2506ye c2506ye, Be request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.a = c2506ye;
        this.b = request;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        while (true) {
            Be be = this.b;
            if (i > be.y) {
                return;
            }
            P9 p9B = be.b();
            if (this.b.A.get()) {
                return;
            }
            if (p9B.b()) {
                Intrinsics.checkNotNullExpressionValue("F5", "TAG");
                I9 i9 = p9B.d;
                if (i == this.b.y) {
                    this.a.a(i9);
                    return;
                }
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(p9B.a());
                    if (Intrinsics.areEqual(JSONObject.class, JSONObject.class)) {
                        this.a.a(jSONObject);
                    } else {
                        this.a.a(new C2371q6().a(jSONObject, JSONObject.class));
                    }
                    return;
                } catch (Exception e) {
                    Intrinsics.checkNotNullExpressionValue("F5", "TAG");
                    if (i == this.b.y) {
                        C2506ye c2506ye = this.a;
                        EnumC2337o4 enumC2337o4 = EnumC2337o4.l;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Exception while parsing the response";
                        }
                        c2506ye.a(new I9(enumC2337o4, message));
                        return;
                    }
                }
            }
            try {
                Thread.sleep(this.b.z * 1000);
            } catch (InterruptedException unused) {
                Intrinsics.checkNotNullExpressionValue("F5", "TAG");
            }
            if (this.b.A.get()) {
                return;
            } else {
                i++;
            }
        }
    }
}
