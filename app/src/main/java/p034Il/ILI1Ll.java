package p034Il;

import android.content.Context;
import io.adjoe.sdk.internal.C3403lIII;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class ILI1Ll extends iliiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ Collection f21925I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ iliiL f21926IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ Context f21927ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final /* synthetic */ boolean f774IL = true;

    public ILI1Ll(iliiL iliil, Context context, Collection collection) {
        this.f21926IL1Iii = iliil;
        this.f21927ILil = context;
        this.f21925I1I = collection;
    }

    @Override // p034Il.iliiL
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void mo1182IL(JSONObject jSONObject) {
        iIlL1.I1I("AdjoeBackend", "JSONObject " + jSONObject);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("Apps");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("RejectedClicks");
        HashSet hashSet = new HashSet();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                hashSet.add(jSONArrayOptJSONArray.optString(i));
            }
        }
        if (jSONObjectOptJSONObject == null) {
            iliiL iliil = this.f21926IL1Iii;
            if (iliil != null) {
                iliil.mo1182IL(jSONObject);
                return;
            }
            return;
        }
        Map mapLL1IL = C3403lIII.f30629ILil.IL1Iii(this.f21927ILil).LL1IL();
        Iterator it = mapLL1IL.values().iterator();
        while (it.hasNext()) {
            ((L1li1) it.next()).m1192L11I(false);
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            L1li1 l1li1 = (L1li1) mapLL1IL.get(next);
            if (l1li1 != null) {
                l1li1.m1192L11I(true);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject2 != null) {
                    l1li1.Lil(jSONObjectOptJSONObject2.optString("ClickUUID"));
                }
                mapLL1IL.put(l1li1.m12061(), l1li1);
            }
        }
        for (L1li1 l1li12 : mapLL1IL.values()) {
            if (l1li12.m1196lIiI() != null && hashSet.contains(l1li12.m1196lIiI())) {
                l1li12.Lil("");
                l1li12.m1192L11I(false);
            }
        }
        for (lliiI1 lliii1 : this.f21925I1I) {
            String strM1235L11I = lliii1.m1235L11I();
            if (mapLL1IL.containsKey(strM1235L11I)) {
                long jM1237lLi1LL = lliii1.m1237lLi1LL();
                L1li1 l1li13 = (L1li1) mapLL1IL.get(strM1235L11I);
                if (l1li13 != null && jM1237lLi1LL != 0) {
                    l1li13.m1194iILLL1(jM1237lLi1LL);
                }
            }
        }
        Context context = this.f21927ILil;
        C3403lIII.IL1Iii iL1Iii = C3403lIII.f30629ILil;
        iL1Iii.IL1Iii(context).LlLI1(mapLL1IL.values());
        if (this.f774IL) {
            IIi.ILil(this.f21927ILil);
        }
        iL1Iii.IL1Iii(this.f21927ILil).m10891IiL(this.f21925I1I);
        iliiL iliil2 = this.f21926IL1Iii;
        if (iliil2 != null) {
            iliil2.mo1182IL(jSONObject);
        }
    }
}
