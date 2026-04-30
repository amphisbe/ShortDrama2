package io.adjoe.sdk.internal;

import android.content.Context;
import io.adjoe.core.net.x;
import io.adjoe.sdk.R$string;
import io.adjoe.sdk.internal.p2;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;
import p034Il.IIi1II;
import p034Il.L1li1;
import p034Il.iI1L1Ll;
import p034Il.iIlL1;
import p034Il.iliiL;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class L111 extends iliiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ Context f30583IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ llliI f30584ILil;

    public L111(llliI lllii, Context context) {
        this.f30584ILil = lllii;
        this.f30583IL1Iii = context;
    }

    @Override // p034Il.iliiL
    public final void I1I(JSONArray jSONArray) {
        iIlL1.m1227Ll1("AdjoeBackend", "Received a JSON array response \"" + jSONArray + "\" where a JSON object was expected");
    }

    @Override // p034Il.iliiL
    public final void IL1Iii(x xVar) {
        StringBuilder sbIL1Iii = p139il1Li.L111.IL1Iii("A server error occurred (HTTP ");
        sbIL1Iii.append(xVar.a);
        sbIL1Iii.append(")");
        iIlL1.m1231il("AdjoeBackend", "Network error while retrieving PIR reward progress", new k1(sbIL1Iii.toString(), xVar));
    }

    @Override // p034Il.iliiL
    public final void ILil(String str) {
        iIlL1.m1227Ll1("AdjoeBackend", "Received a raw string response \"" + str + "\" where a JSON object was expected");
    }

    @Override // p034Il.iliiL
    /* JADX INFO: renamed from: I丨L */
    public final void mo1182IL(JSONObject jSONObject) {
        try {
            String str = (String) this.f30584ILil.f15982iILLL1.m10913IL("config_Currency", String.class, "rewards");
            boolean zBooleanValue = ((Boolean) this.f30584ILil.f15982iILLL1.m10913IL("config_IsCashCurrency", Boolean.class, Boolean.FALSE)).booleanValue();
            p2 p2Var = new p2(p2.a.b);
            p2Var.f30652IL1Iii = str;
            iIlL1.I1I("AdjoeBackend", "JSONObject " + jSONObject);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Apps");
            ArrayList<IIi1II> arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(new IIi1II(jSONArrayOptJSONArray.getJSONObject(i)));
                }
            }
            HashSet hashSet = new HashSet();
            for (IIi1II iIi1II : arrayList) {
                L1li1 l1li1M10900llL1ii = C3403lIII.f30629ILil.IL1Iii(this.f30583IL1Iii).m10900llL1ii(iIi1II.f772ill);
                if (l1li1M10900llL1ii == null || l1li1M10900llL1ii.m12061() == null) {
                    iIlL1.m1227Ll1("AdjoeBackend", "Could not retrieve partner app for showing notification: " + iIi1II.f772ill);
                } else {
                    hashSet.add(iIi1II.f772ill);
                    p2Var.f30653ILil = zBooleanValue ? I11L.LlLI1(I11L.LLL(this.f30583IL1Iii), ((double) iIi1II.f773) / 100.0d) : String.valueOf(iIi1II.f773);
                    p2Var.f30651I1I = iIi1II.f771L11;
                    p2Var.f15989IL = iIi1II.f772ill;
                    p2Var.m10934IL(this.f30583IL1Iii.getResources().getString(R$string.pir_reward_notification_text));
                    iI1L1Ll.I1I(this.f30583IL1Iii, p2Var);
                }
            }
            C3403lIII.f30629ILil.IL1Iii(this.f30583IL1Iii).m10902il(hashSet);
        } catch (Exception e) {
            iIlL1.m1231il("AdjoeBackend", "Exception while parsing PIR Reward Progress Response.", e);
        }
    }
}
