package p034Il;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import io.adjoe.core.net.x;
import io.adjoe.sdk.internal.C3402ILl;
import io.adjoe.sdk.internal.llI;
import org.json.JSONArray;
import org.json.JSONObject;
import p139il1Li.I1I;
import p139il1Li.L111;
import p139il1Li.ili11;

/* JADX INFO: renamed from: I丨l.il丨iiL丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iliiL {
    public void I1I(JSONArray jSONArray) {
        iIlL1.I1I("AdjoeBackend", "JSONArray " + jSONArray);
    }

    public void IL1Iii(x xVar) {
        StringBuilder sbIL1Iii = L111.IL1Iii("Received error: ");
        sbIL1Iii.append(xVar.a);
        sbIL1Iii.append("  ");
        sbIL1Iii.append(xVar.getMessage());
        iIlL1.m1231il("AdjoeBackend", sbIL1Iii.toString(), xVar);
        llI lliM10855lLi1LL = C3402ILl.m10855lLi1LL();
        int i = xVar.a;
        if (i == -998) {
            throw new C1214ili(806, xVar.getMessage(), xVar.getCause());
        }
        if (i == 403) {
            lliM10855lLi1LL.m10916lLi1LL("w", Boolean.TRUE);
            throw new C1214ili(403, "Invalid api key or disabled SDK");
        }
        if (i != 406) {
            throw new C1214ili(xVar.a, xVar.getMessage(), xVar.getCause());
        }
        lliM10855lLi1LL.m10916lLi1LL("m", Integer.valueOf(ili11.ILil(2)));
        throw new C1214ili(TTAdConstant.LANDING_PAGE_TYPE_CODE, "not available for this user");
    }

    public void ILil(String str) {
        iIlL1.I1I("AdjoeBackend", I1I.IL1Iii("String ", str));
    }

    public void Ilil(byte[] bArr) {
        iIlL1.I1I("AdjoeBackend", "Binary Data");
    }

    /* JADX INFO: renamed from: I丨L */
    public void mo1182IL(JSONObject jSONObject) {
        iIlL1.I1I("AdjoeBackend", "JSONObject " + jSONObject);
    }
}
