package p034Il;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: I丨l.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class C1210lIII extends AbstractC1212i {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final String f883L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f884ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final int f885;

    public C1210lIII(JSONObject jSONObject) throws JSONException {
        this.f884ill = jSONObject.getString("BundleURL");
        this.f885 = jSONObject.getInt("BundleVersion");
        this.f883L11 = jSONObject.getString("BundleCheckSum");
    }
}
