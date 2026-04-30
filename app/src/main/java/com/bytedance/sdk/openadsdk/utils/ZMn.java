package com.bytedance.sdk.openadsdk.utils;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.fw.gb.gb;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ZMn {

    public interface gb {
        void gb();

        void gb(com.bytedance.sdk.openadsdk.fw.gb.pFY pfy);
    }

    public static void gb(com.bytedance.sdk.openadsdk.fw.gb gbVar, int i, int i2, gb gbVar2, String str) {
        gb(gbVar, i, i2, gbVar2, str, 0);
    }

    public static void gb(com.bytedance.sdk.openadsdk.fw.gb gbVar, int i, int i2, final gb gbVar2, String str, int i3) {
        Objects.toString(gbVar);
        com.bytedance.sdk.openadsdk.fw.pFY.pFY().gq().gb(gbVar, new gb.InterfaceC0280gb() { // from class: com.bytedance.sdk.openadsdk.utils.ZMn.1
            @Override // com.bytedance.sdk.openadsdk.fw.gb.gb.InterfaceC0280gb
            public void gb(String str2, com.bytedance.sdk.openadsdk.fw.gb.pFY pfy) {
                gb gbVar3;
                if (pfy.jK() && (gbVar3 = gbVar2) != null) {
                    gbVar3.gb(pfy);
                    return;
                }
                gb gbVar4 = gbVar2;
                if (gbVar4 != null) {
                    gbVar4.gb();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.fw.gb.gb.InterfaceC0280gb
            public void gb(int i4, String str2, Throwable th) {
                gb gbVar3 = gbVar2;
                if (gbVar3 != null) {
                    gbVar3.gb();
                }
            }
        }, i, i2, ImageView.ScaleType.CENTER_INSIDE, str, i3, null);
    }

    public static Drawable gb(byte[] bArr, int i) {
        if (bArr != null && bArr.length > 0) {
            try {
                return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            } catch (Throwable unused) {
                return new ColorDrawable(0);
            }
        }
        return new ColorDrawable(0);
    }
}
