package p034Il;

import io.adjoe.sdk.internal.AdjoeActivity;
import p139il1Li.L1l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ILL implements L1l {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ String f21928I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ String f21929IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ String f21930ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final /* synthetic */ AdjoeActivity f775IL;

    public ILL(AdjoeActivity adjoeActivity, String str, String str2, String str3) {
        this.f775IL = adjoeActivity;
        this.f21929IL1Iii = str;
        this.f21930ILil = str2;
        this.f21928I1I = str3;
    }

    @Override // p139il1Li.L1l
    public final void onError(Exception exc) {
        iIlL1.m1230lLi1LL("unable to execute s2s Click", exc);
        this.f775IL.llliI(this.f21930ILil, this.f21928I1I, this.f21929IL1Iii, exc);
    }

    @Override // p139il1Li.L1l
    public final void onSuccess(Object obj) {
        this.f775IL.iIlLiL((LI11) obj, this.f21929IL1Iii);
    }
}
