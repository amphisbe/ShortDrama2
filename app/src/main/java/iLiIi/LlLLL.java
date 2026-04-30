package iLiIi;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: iLiIi.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class LlLLL extends LL1IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f30093I1I;

    @Override // iLiIi.LL1IL
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && LlLLL.class == obj.getClass() && super.equals(obj) && this.f30093I1I == ((LlLLL) obj).f30093I1I;
    }

    @Override // iLiIi.LL1IL
    public final JSONObject IL1Iii() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appName", this.f30091IL1Iii);
        jSONObject.put("lastUsedUnix", this.f30092ILil);
        jSONObject.put("isIterruptiveNotification", this.f30093I1I);
        return jSONObject;
    }

    public LlLLL(String str, long j) {
        super(str, j);
        this.f30093I1I = true;
    }

    @Override // iLiIi.LL1IL
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Boolean.valueOf(this.f30093I1I));
    }
}
