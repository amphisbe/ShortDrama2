package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.media.A0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class A0 implements InterfaceC2429u1 {
    public final /* synthetic */ B0 a;

    public static final void a(B0 this$0, byte b) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a.a(this$0.c, false, b == 1 ? (short) 78 : b == 2 ? (short) 79 : b == 3 ? (short) 80 : b == 4 ? (short) 81 : b == 5 ? (short) 5 : b == 6 ? (short) 77 : b == 7 ? (short) 31 : b == 8 ? (short) 27 : (short) 82);
    }

    public A0(B0 b0) {
        this.a = b0;
    }

    public static final void a(B0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a.a(this$0.c, true, (short) 0);
    }

    @Override // com.inmobi.media.InterfaceC2429u1
    public final void a(C2268k assetBatch, final byte b) {
        Intrinsics.checkNotNullParameter(assetBatch, "assetBatch");
        this.a.h.a(assetBatch, b);
        B0 b0 = this.a;
        InterfaceC2513z5 interfaceC2513z5 = b0.f;
        if (interfaceC2513z5 != null) {
            String str = b0.d;
            StringBuilder sbA = H6.a(str, "access$getTAG$p(...)", "Notifying failure  to ad unit with placement ID (");
            sbA.append(this.a.c);
            sbA.append(')');
            ((A5) interfaceC2513z5).b(str, sbA.toString());
        }
        Handler handler = new Handler(Looper.getMainLooper());
        final B0 b02 = this.a;
        handler.post(new Runnable() { // from class: i丨l.Li1l
            @Override // java.lang.Runnable
            public final void run() {
                A0.a(b02, b);
            }
        });
    }

    @Override // com.inmobi.media.InterfaceC2429u1
    public final void a(C2268k assetBatch) {
        Intrinsics.checkNotNullParameter(assetBatch, "assetBatch");
        this.a.h.a(assetBatch);
        B0 b0 = this.a;
        InterfaceC2513z5 interfaceC2513z5 = b0.f;
        if (interfaceC2513z5 != null) {
            String str = b0.d;
            StringBuilder sbA = H6.a(str, "access$getTAG$p(...)", "Notifying ad unit with placement ID (");
            sbA.append(this.a.c);
            sbA.append(')');
            ((A5) interfaceC2513z5).a(str, sbA.toString());
        }
        Handler handler = new Handler(Looper.getMainLooper());
        final B0 b02 = this.a;
        handler.post(new Runnable() { // from class: i丨l.丨ll丨I11I
            @Override // java.lang.Runnable
            public final void run() {
                A0.a(b02);
            }
        });
    }
}
