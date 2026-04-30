package com.google.android.play.core.integrity;

import androidx.annotation.GuardedBy;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class StandardIntegrityException extends ApiException {
    private final Throwable a;
    private final boolean b;

    @GuardedBy("dialogRequestedLock")
    private boolean c;
    private final Object d;

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.a;
    }

    public boolean isRemediable() {
        return this.b;
    }

    public StandardIntegrityException(int i, boolean z, Throwable th) {
        super(new Status(i, String.format(Locale.ROOT, "Standard Integrity API error (%d): %s.", Integer.valueOf(i), com.google.android.play.core.integrity.model.b.a(i))));
        this.d = new Object();
        if (i == 0) {
            throw new IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.a = th;
        this.b = z;
    }

    public final void a(boolean z) {
        synchronized (this.d) {
            this.c = true;
        }
    }

    public final boolean b() {
        boolean z;
        synchronized (this.d) {
            try {
                z = false;
                if (!this.c && this.b) {
                    z = true;
                }
            } finally {
            }
        }
        return z;
    }

    public int getErrorCode() {
        return super.getStatusCode();
    }
}
