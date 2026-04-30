package p017IiLi;

import android.util.Base64;
import com.google.android.gms.internal.p086firebaseauthapi.zzagh;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import java.security.MessageDigest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class iIilII1 implements Continuation {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ I1I f21494I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ String f21495IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ IntegrityManager f21496ILil;

    public iIilII1(I1I i1i, String str, IntegrityManager integrityManager) {
        this.f21495IL1Iii = str;
        this.f21496ILil = integrityManager;
        this.f21494I1I = i1i;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) {
        if (!task.isSuccessful()) {
            String unused = I1I.f21454ILil;
            task.getException().getMessage();
            return Tasks.forException(task.getException());
        }
        this.f21494I1I.f21455IL1Iii = ((zzagh) task.getResult()).zza();
        return this.f21496ILil.requestIntegrityToken(IntegrityTokenRequest.builder().setCloudProjectNumber(Long.parseLong(((zzagh) task.getResult()).zza())).setNonce(new String(Base64.encode(MessageDigest.getInstance("SHA-256").digest(this.f21495IL1Iii.getBytes("UTF-8")), 11))).build());
    }
}
