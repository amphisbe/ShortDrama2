package com.inmobi.media;

import android.content.Context;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.q9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2374q9 implements InvocationHandler {
    public final C2164d8 a;
    public final WeakReference b;
    public final WeakReference c;

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String strA;
        HashMap map = D9.c;
        Intrinsics.checkNotNullExpressionValue("D9", "access$getTAG$cp(...)");
        Objects.toString(method);
        if (StringsKt.equals("onError", method != null ? method.getName() : null, true)) {
            Context context = (Context) this.b.get();
            ImageView imageView = (ImageView) this.c.get();
            C2164d8 c2164d8 = this.a;
            if (context != null && imageView != null) {
                String str = c2164d8.p;
                if (StringsKt.equals("cross_button", c2164d8.b, true)) {
                    if (str != null) {
                        int length = str.length() - 1;
                        int i = 0;
                        boolean z = false;
                        while (i <= length) {
                            boolean z2 = Intrinsics.compare((int) str.charAt(!z ? i : length), 32) <= 0;
                            if (z) {
                                if (!z2) {
                                    break;
                                }
                                length--;
                            } else if (z2) {
                                i++;
                            } else {
                                z = true;
                            }
                        }
                        strA = I7.a(length, 1, str, i);
                    } else {
                        strA = null;
                    }
                    if (strA == null || strA.length() == 0) {
                        C2326n9.a(context, imageView);
                    }
                }
            }
            HashMap map2 = new HashMap();
            map2.put("[ERRORCODE]", "603");
            c2164d8.a("error", map2, (L7) null, (InterfaceC2513z5) null);
        }
        return null;
    }

    public C2374q9(Context context, ImageView imageView, C2164d8 imageAsset) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(imageAsset, "imageAsset");
        this.a = imageAsset;
        this.b = new WeakReference(context);
        this.c = new WeakReference(imageView);
    }
}
