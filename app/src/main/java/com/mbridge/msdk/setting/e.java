package com.mbridge.msdk.setting;

import android.text.TextUtils;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class e {
    public int a;
    private HashMap<String, f> b;

    public static class b {
        private static final e a = new e();
    }

    public static e a() {
        return b.a;
    }

    private e() {
        this.a = 6;
        this.b = new HashMap<>();
    }

    public int a(String str) {
        HashMap<String, f> map;
        f fVar;
        if (TextUtils.isEmpty(str) || (map = this.b) == null || !map.containsKey(str) || (fVar = this.b.get(str)) == null) {
            return 0;
        }
        int i = fVar.b() ? 1 : fVar.a() >= this.a ? 2 : 0;
        fVar.a(false);
        return i;
    }

    public void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObjectJsonObjectInit = MintegralNetworkBridge.jsonObjectInit(str);
                if (this.b == null) {
                    this.b = new HashMap<>();
                }
                Iterator<String> itKeys = jSONObjectJsonObjectInit.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = jSONObjectJsonObjectInit.getString(next);
                    f fVar = new f();
                    fVar.a(next);
                    fVar.b(string);
                    this.b.put(next, fVar);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
