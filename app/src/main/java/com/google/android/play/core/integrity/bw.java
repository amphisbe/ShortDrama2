package com.google.android.play.core.integrity;

import android.app.Activity;
import androidx.annotation.GuardedBy;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.StandardIntegrityManager;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class bw extends StandardIntegrityManager.StandardIntegrityToken {
    private final String a;
    private final long b;
    private final ag c;

    @GuardedBy("dialogRequestedLock")
    private boolean d;
    private final Object e = new Object();

    public bw(String str, long j, ag agVar) {
        this.a = str;
        this.c = agVar;
        this.b = j;
    }

    public final long a() {
        return this.b;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityToken
    public final String token() {
        return this.a;
    }

    public final void b(boolean z) {
        synchronized (this.e) {
            this.d = true;
        }
    }

    public final boolean c() {
        boolean z;
        synchronized (this.e) {
            z = !this.d;
        }
        return z;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityToken
    public final Task<Integer> showDialog(Activity activity, int i) {
        return this.c.a(activity, i);
    }
}
