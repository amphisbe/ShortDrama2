package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class HandlerC2222h1 extends Handler {
    public boolean a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC2222h1(Looper looper) {
        super(looper);
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.a = true;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C2270k1.c) {
            return;
        }
        int i = msg.what;
        if (i == 1001 && this.a) {
            this.a = false;
            C2270k1.a(C2270k1.a, false);
            Intrinsics.checkNotNullExpressionValue(C2270k1.b(), "access$getTAG$p(...)");
        } else {
            if (i != 1002 || this.a) {
                return;
            }
            this.a = true;
            C2270k1.a(C2270k1.a, true);
            Intrinsics.checkNotNullExpressionValue(C2270k1.b(), "access$getTAG$p(...)");
        }
    }
}
