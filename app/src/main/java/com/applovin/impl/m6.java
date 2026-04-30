package com.applovin.impl;

import com.applovin.impl.q0;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class m6 extends o6 {

    public class a implements q0.e {
        public a() {
        }

        @Override // com.applovin.impl.q0.e
        public void a(String str, JSONObject jSONObject, int i) {
            m6.this.b(jSONObject);
        }

        @Override // com.applovin.impl.q0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            m6.this.a(i);
        }
    }

    public abstract void b(JSONObject jSONObject);

    public abstract l4 h();

    public abstract void i();

    @Override // com.applovin.impl.o6
    public int g() {
        return ((Integer) this.a.a(v4.e1)).intValue();
    }

    public m6(String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
    }

    private JSONObject a(l4 l4Var) {
        JSONObject jSONObjectE = e();
        JsonUtils.putString(jSONObjectE, "result", l4Var.b());
        Map mapA = l4Var.a();
        if (mapA != null) {
            JsonUtils.putJSONObject(jSONObjectE, "params", new JSONObject(mapA));
        }
        return jSONObjectE;
    }

    @Override // java.lang.Runnable
    public void run() {
        l4 l4VarH = h();
        if (l4VarH != null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Reporting pending reward: " + l4VarH + "...");
            }
            a(a(l4VarH), new a());
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.c.b(this.b, "Pending reward not found");
        }
        i();
    }
}
