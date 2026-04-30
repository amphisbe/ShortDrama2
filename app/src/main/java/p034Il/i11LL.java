package p034Il;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: I丨l.丨i1丨1丨LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class i11LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f21977IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f21978ILil;

    public final JSONObject IL1Iii() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("CreativeSetUUID", this.f21977IL1Iii);
        jSONObject.put(RtspHeaders.TIMESTAMP, this.f21978ILil);
        return jSONObject;
    }

    public i11LL(String str, String str2) {
        this.f21977IL1Iii = str;
        this.f21978ILil = str2;
    }
}
