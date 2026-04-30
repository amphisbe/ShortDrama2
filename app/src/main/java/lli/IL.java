package LLI;

import android.os.Bundle;
import lILi1lLl.iILLL1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: LLI.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IL implements ILil, p150lIiILl1.ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public p150lIiILl1.IL1Iii f22698IL1Iii;

    public static String ILil(String str, Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // p150lIiILl1.ILil
    public void IL1Iii(p150lIiILl1.IL1Iii iL1Iii) {
        this.f22698IL1Iii = iL1Iii;
        iILLL1.m12885lLi1LL().ILil("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // LLI.ILil
    public void onEvent(String str, Bundle bundle) {
        p150lIiILl1.IL1Iii iL1Iii = this.f22698IL1Iii;
        if (iL1Iii != null) {
            try {
                iL1Iii.IL1Iii("$A$:" + ILil(str, bundle));
            } catch (JSONException unused) {
                iILLL1.m12885lLi1LL().ILL("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}
