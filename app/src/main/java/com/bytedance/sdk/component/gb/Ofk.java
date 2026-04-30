package com.bytedance.sdk.component.gb;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
class Ofk {
    private Rct gb;

    public static Ofk gb(Rct rct) {
        return new Ofk(rct);
    }

    public <T> T gb(String str, Type type) throws JSONException {
        gb(str);
        return (type.equals(JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type))) ? (T) PangleNetworkBridge.jsonObjectInit(str) : (T) this.gb.gb(str, type);
    }

    private Ofk(Rct rct) {
        this.gb = rct;
    }

    public <T> String gb(T t) {
        String string;
        if (t == null) {
            return JsonUtils.EMPTY_JSON;
        }
        if (!(t instanceof JSONObject) && !(t instanceof JSONArray)) {
            string = this.gb.gb(t);
        } else {
            string = t.toString();
        }
        gb(string);
        return string;
    }

    private static void gb(String str) {
        if (str.startsWith("{") && str.endsWith("}")) {
            return;
        }
        id.gb(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(str)));
    }
}
