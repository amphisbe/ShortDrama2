package p017IiLi;

import android.app.Application;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.Recaptcha;

/* JADX INFO: renamed from: Ii丨丨Li.L丨1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class L1l implements iILLl {
    @Override // p017IiLi.iILLl
    public final Task IL1Iii(Application application, String str) {
        return Recaptcha.getTasksClient(application, str);
    }
}
