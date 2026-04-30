package com.bytedance.sdk.component.jK.jK;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.jK.ZMn;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LQ extends gb {
    @Override // com.bytedance.sdk.component.jK.jK.id
    public void gb(com.bytedance.sdk.component.jK.ax.ax axVar) {
        int iRct = axVar.Rct();
        Bitmap bitmapPFY = (iRct == 2 || iRct == 1) ? (axVar.CJb() || axVar.BPf().id()) ? pFY(axVar) : ax(axVar) : null;
        if (bitmapPFY == null) {
            axVar.gb(new Rct());
        } else {
            axVar.gb(new Db(bitmapPFY, null, false));
        }
    }

    private Bitmap ax(com.bytedance.sdk.component.jK.ax.ax axVar) {
        return axVar.fw().gb(axVar.BPf()).gb(axVar.LQ());
    }

    private Bitmap pFY(com.bytedance.sdk.component.jK.ax.ax axVar) {
        Collection<ZMn> collectionGb = axVar.fw().gb();
        Bitmap bitmapGb = null;
        if (collectionGb == null) {
            return null;
        }
        Iterator<ZMn> it = collectionGb.iterator();
        while (it.hasNext() && (bitmapGb = it.next().gb(axVar.LQ())) == null) {
        }
        return bitmapGb;
    }

    @Override // com.bytedance.sdk.component.jK.jK.id
    public String gb() {
        return "memory_cache";
    }
}
