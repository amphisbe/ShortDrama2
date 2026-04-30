package p034Il;

import android.content.Context;
import io.adjoe.core.net.x;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.internal.C3403lIII;
import io.adjoe.sdk.internal.k1;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;
import p139il1Li.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class lLIL1 extends iliiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ Context f21967IL1Iii;

    public lLIL1(Context context) {
        this.f21967IL1Iii = context;
    }

    @Override // p034Il.iliiL
    public final void I1I(JSONArray jSONArray) {
        iIlL1.m1227Ll1("AdjoeBackend", "Received a JSON array response \"" + jSONArray + "\" where a JSON object was expected");
    }

    @Override // p034Il.iliiL
    public final void IL1Iii(x xVar) {
        StringBuilder sbIL1Iii = L111.IL1Iii("A server error occurred (HTTP ");
        sbIL1Iii.append(xVar.a);
        sbIL1Iii.append(")");
        iIlL1.m1231il("AdjoeBackend", "Network error while retrieving PIR Engagement Suppression list", new k1(sbIL1Iii.toString(), xVar));
    }

    @Override // p034Il.iliiL
    public final void ILil(String str) {
        iIlL1.m1227Ll1("AdjoeBackend", "Received a raw string response \"" + str + "\" where a JSON object was expected");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r6v4, types: [io.adjoe.sdk.internal.lI丨II] */
    @Override // p034Il.iliiL
    /* JADX INFO: renamed from: I丨L */
    public final void mo1182IL(JSONObject jSONObject) {
        ?? hashSet;
        JSONArray jSONArrayOptJSONArray;
        try {
            iIlL1.I1I("AdjoeBackend", "JSONObject " + jSONObject);
            try {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("EngagementSuppressed");
            } catch (Exception e) {
                iIlL1.m1231il(Playtime.TAG, "Exception in parsing old Advance Rewarded Packages", e);
            }
            if (jSONArrayOptJSONArray != null) {
                hashSet = new HashSet();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    hashSet.add(jSONArrayOptJSONArray.getString(i));
                }
            } else {
                hashSet = Collections.EMPTY_SET;
            }
            C3403lIII.f30629ILil.IL1Iii(this.f21967IL1Iii).m10902il(hashSet);
        } catch (Exception e2) {
            iIlL1.m1231il("AdjoeBackend", "Exception while parsing PIR Engagement Suppression list Response.", e2);
        }
    }
}
