package com.smartdigimkt.y4;

import android.app.Activity;
import android.content.Context;
import com.smartdigimkt.v3.i;
import com.smartdigimkt.y4.c;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class e extends c {
    public static final String p = "e";

    public void a(Activity activity) {
        String str = "";
        try {
            Map<String, Object> mapE = e();
            if (mapE == null) {
                mapE = new HashMap<>(2);
            }
            Map<String, Object> map = mapE;
            String strA = com.smartdigimkt.n8.h.a(map, "extra_scenario", "");
            String strA2 = a(this.f);
            if (this.d != null) {
                str = this.d.f + this.d.e;
            }
            this.k.b(activity, map, strA2, strA, str);
        } catch (Exception e) {
            e.printStackTrace();
            com.smartdigimkt.f5.a aVar = this.g;
            if (aVar != null) {
                aVar.onShowFailed(i.a("-9999", e.getMessage()));
            }
        }
    }

    public e(Context context, c.g gVar, com.smartdigimkt.v6.a aVar, com.smartdigimkt.l8.f fVar) {
        super(context, gVar, aVar, fVar);
    }

    @Override // com.smartdigimkt.y4.c
    public void c() {
        super.c();
        this.g = null;
    }
}
