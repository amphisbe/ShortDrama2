package androidx.emoji2.text;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final /* synthetic */ class IL1Iii implements Executor {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ Handler f2613ill;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f2613ill.post(runnable);
    }
}
