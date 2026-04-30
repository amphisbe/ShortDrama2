package LLlIiil;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import p017IiLi.i1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class llI implements OnCompleteListener {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f22849I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.auth.ILil f22850IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ String f22851ILil;

    public llI(FirebaseAuth firebaseAuth, com.google.firebase.auth.ILil iLil, String str) {
        this.f22850IL1Iii = iLil;
        this.f22851ILil = str;
        this.f22849I1I = firebaseAuth;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            if (exception != null) {
                exception.getMessage();
            }
            if (exception != null && p017IiLi.I1I.m441L11I(exception)) {
                FirebaseAuth.m64551((FirebaseException) exception, this.f22850IL1Iii, this.f22851ILil);
                return;
            }
        }
        this.f22849I1I.m6476(this.f22850IL1Iii, (i1) task.getResult());
    }
}
