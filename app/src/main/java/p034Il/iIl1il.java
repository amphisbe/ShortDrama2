package p034Il;

import androidx.collection.IL1Iii;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;
import p139il1Li.L111;

/* JADX INFO: renamed from: I丨l.iIl1il丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class iIl1il extends AbstractC1212i {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final long f858ill;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iIl1il) && this.f858ill == ((iIl1il) obj).f858ill;
    }

    public final JSONObject IL1Iii() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "init-duration");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("duration", this.f858ill);
        Unit unit = Unit.INSTANCE;
        jSONObject.put("data", jSONObject2);
        return jSONObject;
    }

    public final int hashCode() {
        return IL1Iii.IL1Iii(this.f858ill);
    }

    public final String toString() {
        StringBuilder sbIL1Iii = L111.IL1Iii("InitDurationMetricRequest(duration=");
        sbIL1Iii.append(this.f858ill);
        sbIL1Iii.append(')');
        return sbIL1Iii.toString();
    }

    public iIl1il(long j) {
        this.f858ill = j;
    }
}
