package p017IiLi;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p086firebaseauthapi.zzag;
import com.google.android.gms.internal.p086firebaseauthapi.zzagm;
import com.google.android.gms.internal.p086firebaseauthapi.zzx;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.auth.internal.zzbw;
import java.util.List;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: Ii丨丨Li.il丨l丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class C1171ill implements Continuation {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ String f21504IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ IIi f21505ILil;

    public C1171ill(IIi iIi, String str) {
        this.f21504IL1Iii = str;
        this.f21505ILil = iIi;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) {
        String str;
        if (!task.isSuccessful()) {
            return Tasks.forException(new zzbw((String) Preconditions.checkNotNull(((Exception) Preconditions.checkNotNull(task.getException())).getMessage())));
        }
        zzagm zzagmVar = (zzagm) task.getResult();
        String strZza = zzagmVar.zza();
        if (zzag.zzc(strZza)) {
            return Tasks.forException(new zzbw("No Recaptcha Enterprise siteKey configured for tenant/project " + this.f21504IL1Iii));
        }
        List<String> listZza = zzx.zza(IOUtils.DIR_SEPARATOR_UNIX).zza((CharSequence) strZza);
        if (listZza.size() != 4) {
            str = null;
        } else {
            str = listZza.get(3);
        }
        if (TextUtils.isEmpty(str)) {
            return Tasks.forException(new Exception("Invalid siteKey format " + strZza));
        }
        Log.isLoggable("RecaptchaHandler", 4);
        IIi iIi = this.f21505ILil;
        Task<RecaptchaTasksClient> taskIL1Iii = iIi.f327lLi1LL.IL1Iii((Application) iIi.f326IL.m6751Ll1(), str);
        IIi.I1I(this.f21505ILil, zzagmVar, taskIL1Iii, this.f21504IL1Iii);
        return taskIL1Iii;
    }
}
