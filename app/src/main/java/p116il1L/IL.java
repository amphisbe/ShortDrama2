package p116il1L;

import android.os.Process;

/* JADX INFO: renamed from: il1L丨.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IL implements Runnable {
    public abstract void IL1Iii();

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        IL1Iii();
    }
}
