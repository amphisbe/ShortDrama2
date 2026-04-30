package com.bytedance.sdk.openadsdk.component.id;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.widget.ZMn;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Ofk {
    private static boolean gb;
    private static Drawable pFY;
    private ZMn ax;
    private TextView gq;

    public void gb(ax axVar, bwT bwt, float f, float f2, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (axVar != null) {
            this.ax = axVar.getHostAppIcon();
            this.gq = axVar.getHostAppName();
            View userInfo = axVar.getUserInfo();
            if (axVar instanceof gq) {
                ZMn zMn = this.ax;
                if (zMn != null && (layoutParams2 = zMn.getLayoutParams()) != null) {
                    if (bwt.Rnz() == 1) {
                        int iPFY = Lb.pFY(this.ax.getContext(), 40.0f);
                        layoutParams2.width = iPFY;
                        layoutParams2.height = iPFY;
                    } else {
                        int iPFY2 = Lb.pFY(this.ax.getContext(), 30.0f);
                        layoutParams2.width = iPFY2;
                        layoutParams2.height = iPFY2;
                    }
                    this.ax.setLayoutParams(layoutParams2);
                }
                if (this.gq != null) {
                    if (bwt.Rnz() == 1) {
                        this.gq.setTextSize(30.0f);
                    } else {
                        this.gq.setTextSize(24.0f);
                    }
                }
                if (userInfo != null && (layoutParams = userInfo.getLayoutParams()) != null) {
                    if (bwt.Rnz() == 1) {
                        layoutParams.height = Lb.pFY(userInfo.getContext(), 107.0f);
                    } else {
                        layoutParams.height = Lb.pFY(userInfo.getContext(), 60.0f);
                    }
                    userInfo.setLayoutParams(layoutParams);
                }
            }
            if (userInfo != null) {
                userInfo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.id.Ofk.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/id/Ofk$1;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked(h.u, view);
                        safedk_Ofk$1_onClick_7a37694b7f6e7602c6724309e841a98a(view);
                    }

                    public void safedk_Ofk$1_onClick_7a37694b7f6e7602c6724309e841a98a(View p0) {
                    }
                });
            }
        }
    }

    public static Drawable ax() {
        return pFY;
    }

    public void pFY() {
        if (gb) {
            return;
        }
        try {
            int iLQ = id.pFY().LQ();
            if (iLQ != 0) {
                pFY = com.bytedance.sdk.openadsdk.core.ZMn.gb().getResources().getDrawable(iLQ);
            }
            gb = true;
        } catch (Throwable unused) {
            gb = true;
        }
    }

    public void gb() {
        String strId = id.pFY().id();
        if (TextUtils.isEmpty(strId)) {
            this.gq.setVisibility(8);
        } else {
            this.gq.setText(strId);
        }
        pFY();
        try {
            Drawable drawable = pFY;
            if (drawable == null) {
                this.ax.setVisibility(8);
                return;
            }
            this.ax.setImageDrawable(drawable);
            if (this.gq.getVisibility() == 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ax.getLayoutParams();
                marginLayoutParams.setMargins(0, 0, 0, 0);
                this.ax.setLayoutParams(marginLayoutParams);
            }
        } catch (Throwable unused) {
            this.ax.setVisibility(8);
        }
    }
}
