package io.adjoe.protection;

import android.content.Context;
import io.adjoe.protection.LlLI1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class Lil extends LlLI1.IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ boolean f30493I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ C3399lIII f30494IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ Context f30495ILil;

    public Lil(C3399lIII c3399lIII, Context context, boolean z) {
        this.f30494IL1Iii = c3399lIII;
        this.f30495ILil = context;
        this.f30493I1I = z;
    }

    @Override // io.adjoe.protection.LlLI1.IL
    public final void I1I(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("uuid");
            String strOptString = jSONObject.optString("integrityCPN");
            this.f30494IL1Iii.IL1Iii("user_uuid", string);
            AdjoeProtectionLibrary.f30463IL1Iii.m10741IL("init_success", this.f30494IL1Iii);
            this.f30495ILil.getSharedPreferences("adjoe-protection", 0).edit().putBoolean("create-finished", true).putString("uuid", string).commit();
            AdjoeProtectionLibrary.m10729lLi1LL(this.f30495ILil, strOptString, this.f30493I1I);
            AdjoeProtectionLibrary.LlLI1();
        } catch (JSONException e) {
            AdjoeProtectionLibrary.f30463IL1Iii.Ilil("init_fail", this.f30494IL1Iii, e);
            AdjoeProtectionLibrary.m10726lIiI(new AdjoeProtectionException("Can not get uuid", e));
            AdjoeProtectionLibrary.f15841il = false;
        }
    }

    @Override // io.adjoe.protection.LlLI1.I1I
    public final void ILil(Exception exc) {
        AdjoeProtectionLibrary.f30463IL1Iii.Ilil("init_fail", this.f30494IL1Iii, exc);
        AdjoeProtectionLibrary.m10726lIiI(new AdjoeProtectionException("Could not post create", exc));
        AdjoeProtectionLibrary.f15841il = false;
    }
}
