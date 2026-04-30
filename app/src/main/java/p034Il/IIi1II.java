package p034Il;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class IIi1II extends AbstractC1212i {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f771L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f772ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f773;

    public IIi1II(JSONObject jSONObject) throws JSONException {
        this.f772ill = jSONObject.getString("AppID");
        this.f773 = jSONObject.getInt("Coins");
        this.f771L11 = jSONObject.optString("AppName", "");
    }
}
