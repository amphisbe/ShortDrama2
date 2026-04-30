package p017IiLi;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: renamed from: Ii丨丨Li.I1L丨11L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class I1L11L implements OnSuccessListener {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f21457IL1Iii;

    public I1L11L(I1I i1i, TaskCompletionSource taskCompletionSource) {
        this.f21457IL1Iii = taskCompletionSource;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* synthetic */ void onSuccess(Object obj) {
        this.f21457IL1Iii.setResult(new iILilI().I1I((String) obj).IL1Iii());
    }
}
