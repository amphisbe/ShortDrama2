package io.adjoe.protection;

import android.content.Context;
import io.adjoe.protection.LlLI1;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.adjoe.protection.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C3398ILl extends LlLI1.IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ boolean f30487I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ C3399lIII f30488IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ Context f30489ILil;

    public C3398ILl(C3399lIII c3399lIII, Context context, boolean z) {
        this.f30488IL1Iii = c3399lIII;
        this.f30489ILil = context;
        this.f30487I1I = z;
    }

    @Override // io.adjoe.protection.LlLI1.IL
    public final void I1I(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("integrityCPN");
        AdjoeProtectionLibrary.f30463IL1Iii.m10741IL("init_success", this.f30488IL1Iii);
        AdjoeProtectionLibrary.m10729lLi1LL(this.f30489ILil, strOptString, this.f30487I1I);
        AdjoeProtectionLibrary.LlLI1();
    }

    @Override // io.adjoe.protection.LlLI1.I1I
    public final void ILil(Exception exc) {
        AdjoeProtectionLibrary.f30463IL1Iii.Ilil("init_fail", this.f30488IL1Iii, exc);
        AdjoeProtectionLibrary.m10726lIiI(new AdjoeProtectionException("Could not post update", exc));
        AdjoeProtectionLibrary.f15841il = false;
    }
}
