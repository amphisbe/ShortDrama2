package p017IiLi;

import android.app.Activity;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: renamed from: Ii丨丨Li.ILL丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ILLIi implements OnFailureListener {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ Activity f21459I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f21460IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ String f21461ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final /* synthetic */ boolean f21462Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final /* synthetic */ boolean f322IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final /* synthetic */ I1I f323IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final /* synthetic */ TaskCompletionSource f324iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final /* synthetic */ iI1iI f325lLi1LL;

    public ILLIi(I1I i1i, FirebaseAuth firebaseAuth, String str, Activity activity, boolean z, boolean z2, iI1iI ii1ii, TaskCompletionSource taskCompletionSource) {
        this.f21460IL1Iii = firebaseAuth;
        this.f21461ILil = str;
        this.f21459I1I = activity;
        this.f322IL = z;
        this.f21462Ilil = z2;
        this.f325lLi1LL = ii1ii;
        this.f324iILLL1 = taskCompletionSource;
        this.f323IiL = i1i;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        String unused = I1I.f21454ILil;
        exc.getMessage();
        if (this.f21460IL1Iii.llI().m447IL("PHONE_PROVIDER")) {
            this.f323IiL.m443IiL(this.f21460IL1Iii, this.f21461ILil, this.f21459I1I, this.f322IL, this.f21462Ilil, this.f325lLi1LL, this.f324iILLL1);
        } else {
            this.f324iILLL1.setResult(new iILilI().IL1Iii());
        }
    }
}
