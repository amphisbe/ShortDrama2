package p034Il;

import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class LI11 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f21942IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f21943ILil;

    public final String IL1Iii() {
        return this.f21942IL1Iii;
    }

    public final String ILil() {
        return this.f21943ILil;
    }

    public LI11(JSONObject jSONObject) {
        this.f21942IL1Iii = jSONObject.getString("ClickUUID");
        this.f21943ILil = jSONObject.getString("MarketLink");
    }
}
