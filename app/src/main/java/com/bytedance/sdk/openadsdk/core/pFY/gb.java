package com.bytedance.sdk.openadsdk.core.pFY;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id.Ofk;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb extends pFY {
    private boolean UF;
    private int Xia;
    private boolean ax;
    private boolean gb;
    private boolean pFY;
    private WeakReference<InterfaceC0274gb> vA;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.pFY.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0274gb {
        long getVideoProgress();
    }

    private boolean gq(View view) {
        if (view == null) {
            return false;
        }
        if ((view instanceof com.bytedance.sdk.openadsdk.core.Db.pFY.cHk) || view.getId() == YM.Kq || view.getId() == YM.Dy || view.getId() == YM.HzY || view.getId() == YM.jnv || view.getId() == YM.QLD || view.getId() == 520093726 || view.getId() == YM.AHb) {
            return true;
        }
        if (view instanceof ViewGroup) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    break;
                }
                if (gq(viewGroup.getChildAt(i))) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public boolean ax() {
        return false;
    }

    public void gb(boolean z) {
        this.gb = z;
    }

    public boolean pFY() {
        return false;
    }

    private boolean LQ() {
        bwT bwt = ((pFY) this).cHk;
        if (bwt == null || id()) {
            return false;
        }
        if (bwt.ZU() != 5 && bwt.ZU() != 15) {
            return false;
        }
        if (this.Xia == 0) {
            this.Xia = bwt.azh();
        }
        pFY();
        gb();
        ax();
        if (this.Xia == 5 && Ofk() && gb() && !pFY() && !ax()) {
            return false;
        }
        int i = this.Xia;
        return i == 1 || i == 2 || i == 5;
    }

    private boolean Ofk() {
        bwT bwt = ((pFY) this).cHk;
        return bwT.jK(bwt) && bwt.Kj() == 1;
    }

    private boolean id() {
        return this instanceof Ofk;
    }

    public void ax(boolean z) {
        this.ax = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fc  */
    @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY, com.bytedance.sdk.openadsdk.core.pFY.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gb(android.view.View r28, float r29, float r30, float r31, float r32, android.util.SparseArray<com.bytedance.sdk.openadsdk.core.pFY.ax.gb> r33, boolean r34) {
        /*
            Method dump skipped, instruction units count: 942
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.pFY.gb.gb(android.view.View, float, float, float, float, android.util.SparseArray, boolean):void");
    }

    public void pFY(boolean z) {
        this.pFY = z;
    }

    public gb(@NonNull Context context, @NonNull bwT bwt, @NonNull String str, int i) {
        super(context, bwt, str, i);
        this.gb = true;
        this.pFY = false;
        this.ax = false;
        this.UF = false;
    }

    private String pFY(String str) {
        str.getClass();
        switch (str) {
            case "banner_ad":
                return "banner_call";
            case "open_ad":
                return "open_ad";
            case "embeded_ad":
                return "feed_call";
            case "interaction":
                return "interaction_call";
            case "slide_banner_ad":
                return "banner_call";
            default:
                return "";
        }
    }

    public void gq(boolean z) {
        this.UF = z;
    }

    public boolean gb() {
        bwT bwt = ((pFY) this).cHk;
        if (bwt == null) {
            return true;
        }
        int iPFY = ZMn.gq().pFY(bwt.ItR());
        int iAx = fw.ax(ZMn.gb());
        if (iPFY == 1) {
            return iwK.gq(iAx);
        }
        if (iPFY == 2) {
            return iwK.jK(iAx) || iwK.gq(iAx) || iwK.cHk(iAx);
        }
        if (iPFY != 3) {
            return iPFY != 5 || iwK.gq(iAx) || iwK.cHk(iAx);
        }
        return false;
    }

    public void gb(InterfaceC0274gb interfaceC0274gb) {
        this.vA = new WeakReference<>(interfaceC0274gb);
    }
}
