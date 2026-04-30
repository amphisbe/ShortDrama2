package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.media.AbstractC2410se;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.se, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC2410se extends G1 {
    public static final void a(AbstractC2410se this$0, Object obj) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a(obj);
    }

    public abstract void a(Object obj);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2410se(S0 obj, byte b) {
        super(obj);
        Intrinsics.checkNotNullParameter(obj, "obj");
    }

    public final void b(final Object obj) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: i丨l.iL丨1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2410se.a(this.f16328ill, obj);
            }
        });
    }
}
