package com.smartdigimkt.w1;

import android.content.Context;
import com.smartdigimkt.b.c;
import com.smartdigimkt.h0.n;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class b implements c {
    public static Map<String, String> c;
    private Context a;
    private boolean b = false;

    private void a() {
        this.b = false;
        try {
            n.a(this.a);
            com.smartdigimkt.u.b.a().a(c, this.a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.b.c
    public void a(Map<String, String> map, Context context) {
        this.a = context.getApplicationContext();
        c = map;
        a();
    }
}
