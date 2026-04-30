package com.bytedance.sdk.component.cHk.pFY.gb.gb.gb;

import android.content.Context;
import com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.pFY;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb extends pFY {
    private static volatile gb gb;

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.pFY
    public /* bridge */ /* synthetic */ pFY.C0222pFY gb() {
        return super.gb();
    }

    public static gb gb(Context context) {
        if (gb == null) {
            synchronized (gb.class) {
                try {
                    if (gb == null) {
                        gb = new gb(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private gb(Context context) {
        super(context);
    }
}
