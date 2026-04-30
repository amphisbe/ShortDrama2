package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.media.C2219ge;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ge, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2219ge {
    public final S0 a;
    public final HashMap b;

    public final void a(final byte b) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: i丨l.IL丨i
            @Override // java.lang.Runnable
            public final void run() {
                C2219ge.a(this.f16156ill, b);
            }
        });
    }

    public C2219ge(S0 timeOutInformer) {
        Intrinsics.checkNotNullParameter(timeOutInformer, "timeOutInformer");
        this.a = timeOutInformer;
        this.b = new HashMap();
    }

    public static final void a(C2219ge this$0, byte b) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a.a(b);
    }
}
