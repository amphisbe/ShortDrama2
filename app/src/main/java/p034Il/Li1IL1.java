package p034Il;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: I丨l.Li1丨IL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class Li1IL1 extends AbstractC1212i {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f815ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f816;

    public Li1IL1(JSONObject jSONObject) throws JSONException {
        this.f815ill = jSONObject.getString("AppID");
        jSONObject.getString("Title");
        this.f816 = jSONObject.getString("Message");
    }
}
