package p017IiLi;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: renamed from: Ii丨丨Li.ili丨11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ili11 implements OnSuccessListener {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f21503IL1Iii;

    public ili11(I1I i1i, TaskCompletionSource taskCompletionSource) {
        this.f21503IL1Iii = taskCompletionSource;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* synthetic */ void onSuccess(Object obj) {
        this.f21503IL1Iii.setResult(new iILilI().mo463IL((String) obj).IL1Iii());
    }
}
