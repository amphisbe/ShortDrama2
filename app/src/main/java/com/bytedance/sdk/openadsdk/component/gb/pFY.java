package com.bytedance.sdk.openadsdk.component.gb;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.BPf.gb.gb.Czi;
import com.bytedance.sdk.openadsdk.core.id.Ofk;
import com.bytedance.sdk.openadsdk.core.id.id;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import com.smartdigimkt.w5.g;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class pFY {
    public static gb gb(bwT bwt, Activity activity, com.bytedance.sdk.openadsdk.component.Ofk.gb gbVar) {
        gb gbVar2 = new gb(activity.getApplicationContext(), bwt, "open_ad", 4, gbVar);
        gbVar2.gb(activity.findViewById(R.id.content));
        gbVar2.pFY(activity.findViewById(520093713));
        gb(activity.getApplicationContext(), bwt, gbVar2);
        gb(gbVar2, bwt);
        return gbVar2;
    }

    public static Ofk pFY(bwT bwt, Activity activity, final com.bytedance.sdk.openadsdk.component.Ofk.gb gbVar, com.bytedance.sdk.openadsdk.component.id.pFY pfy) {
        Ofk ofk = new Ofk(activity.getApplicationContext(), bwt, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.gb.pFY.2
            @Override // com.bytedance.sdk.openadsdk.core.pFY.gb, com.bytedance.sdk.openadsdk.core.pFY.pFY, com.bytedance.sdk.openadsdk.core.pFY.ax
            public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, boolean z) {
                HashMap map = new HashMap();
                map.put("duration", Long.valueOf(gbVar.ax()));
                gb(map);
                super.gb(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        ofk.gb((View) pfy);
        gb(activity.getApplicationContext(), bwt, ofk);
        gb(ofk, bwt);
        return ofk;
    }

    public static id gb(bwT bwt, Activity activity, final com.bytedance.sdk.openadsdk.component.Ofk.gb gbVar, com.bytedance.sdk.openadsdk.component.id.pFY pfy) {
        id idVar = new id(activity, bwt, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.gb.pFY.1
            @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY, com.bytedance.sdk.openadsdk.core.pFY.ax
            public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, boolean z) {
                HashMap map = new HashMap();
                map.put("duration", Long.valueOf(gbVar.ax()));
                gb(map);
                super.gb(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        idVar.gb(pfy);
        gb(activity.getApplicationContext(), bwt, idVar);
        gb(idVar, bwt);
        return idVar;
    }

    public static void gb(com.bytedance.sdk.openadsdk.core.pFY.pFY pfy, bwT bwt) {
        HashMap map = new HashMap();
        map.put(g.a.g, Integer.valueOf(bwt.Bn()));
        map.put("openad_creative_type", bwT.jK(bwt) ? "video_normal_ad" : "image_normal_ad");
        map.put("click_scence", Integer.valueOf(ixo.ax(bwt) ? 3 : 1));
        pfy.gb(map);
    }

    private static void gb(Context context, bwT bwt, com.bytedance.sdk.openadsdk.core.pFY.pFY pfy) {
        if (bwt == null || bwt.Kq() != 4) {
            return;
        }
        pfy.gb(Czi.gb(context, "open_ad"));
    }
}
