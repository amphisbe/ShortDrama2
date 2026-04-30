package com.bytedance.sdk.openadsdk.fw.gb;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.jK.Is;
import com.bytedance.sdk.component.jK.LQ;
import com.bytedance.sdk.component.jK.Ofk;
import com.bytedance.sdk.component.jK.YM;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.id.gq;
import com.bytedance.sdk.openadsdk.utils.Lb;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gb {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.fw.gb.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0280gb {
        void gb(int i, String str, Throwable th);

        void gb(String str, pFY pfy);
    }

    public void gb(com.bytedance.sdk.openadsdk.fw.gb gbVar, final InterfaceC0280gb interfaceC0280gb, int i, int i2, ImageView.ScaleType scaleType, String str, final int i3, bwT bwt) {
        LQ lqGb = gq.gb(gbVar.gb).gb(gbVar.pFY).gb(i).pFY(i2).jK(Lb.jK(ZMn.gb())).gq(Lb.ax(ZMn.gb())).pFY(str).gb(scaleType).gb(!TextUtils.isEmpty(str));
        if (i3 <= 0 || Build.VERSION.SDK_INT < 26) {
            lqGb.ax(1);
        } else {
            lqGb.ax(2).gb(new Ofk() { // from class: com.bytedance.sdk.openadsdk.fw.gb.gb.1
                @Override // com.bytedance.sdk.component.jK.Ofk
                public Bitmap gb(Bitmap bitmap) {
                    return com.bytedance.sdk.component.adexpress.gq.gb.gb(ZMn.gb(), bitmap, i3);
                }
            });
        }
        lqGb.gb(new com.bytedance.sdk.openadsdk.id.pFY(bwt, gbVar.gb, new YM() { // from class: com.bytedance.sdk.openadsdk.fw.gb.gb.2
            @Override // com.bytedance.sdk.component.jK.YM
            public void gb(Is is) {
                gb.this.gb(is, interfaceC0280gb);
            }

            @Override // com.bytedance.sdk.component.jK.YM
            public void gb(int i4, String str2, Throwable th) {
                gb.this.gb(i4, str2, th, interfaceC0280gb);
            }
        }));
    }

    public void gb(Is is, InterfaceC0280gb interfaceC0280gb) {
        if (interfaceC0280gb != null) {
            Object objPFY = is.pFY();
            int iGb = gb(is);
            if (objPFY instanceof Drawable) {
                interfaceC0280gb.gb(is.gb(), new pFY((Drawable) objPFY, iGb));
                return;
            }
            if (objPFY instanceof byte[]) {
                interfaceC0280gb.gb(is.gb(), new pFY((byte[]) objPFY, iGb));
                return;
            }
            if (objPFY instanceof Bitmap) {
                interfaceC0280gb.gb(is.gb(), new pFY((Bitmap) objPFY, is.ax() instanceof Bitmap ? (Bitmap) is.ax() : null, iGb));
            } else {
                interfaceC0280gb.gb(0, "not bitmap or gif result!", null);
            }
        }
    }

    private int gb(Is is) {
        Object obj;
        Map<String, String> mapGq = is.gq();
        if (mapGq == null || (obj = mapGq.get("image_size")) == null || !(obj instanceof Integer)) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }

    public void gb(int i, String str, Throwable th, InterfaceC0280gb interfaceC0280gb) {
        if (interfaceC0280gb != null) {
            interfaceC0280gb.gb(i, str, th);
        }
    }
}
