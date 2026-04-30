package iLiIi;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LL1IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30091IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f30092ILil;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LL1IL)) {
            return false;
        }
        LL1IL ll1il = (LL1IL) obj;
        return this.f30092ILil == ll1il.f30092ILil && Objects.equals(this.f30091IL1Iii, ll1il.f30091IL1Iii);
    }

    public JSONObject IL1Iii() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appName", this.f30091IL1Iii);
        jSONObject.put("lastUsedUnix", this.f30092ILil);
        return jSONObject;
    }

    public int hashCode() {
        return Objects.hash(this.f30091IL1Iii, Long.valueOf(this.f30092ILil));
    }

    public LL1IL(String str, long j) {
        this.f30091IL1Iii = str;
        this.f30092ILil = j;
    }
}
