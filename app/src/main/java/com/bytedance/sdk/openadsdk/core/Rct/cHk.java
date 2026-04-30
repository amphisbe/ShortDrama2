package com.bytedance.sdk.openadsdk.core.Rct;

import android.os.Handler;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class cHk {
    final Set<Pair<View, FriendlyObstructionPurpose>> gb = new HashSet();
    private Czi pFY;

    /* JADX INFO: Access modifiers changed from: private */
    public void Czi() {
        Czi czi = this.pFY;
        if (czi != null) {
            try {
                czi.gq();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ofk() {
        Czi czi = this.pFY;
        if (czi != null) {
            try {
                czi.ax();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cHk() {
        if (this.pFY != null) {
            try {
                gb((View) null, (FriendlyObstructionPurpose) null);
                this.pFY.pFY();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(WebView webView) {
        try {
            if (this.pFY == null) {
                this.pFY = Ofk.gb(webView);
            }
        } catch (Throwable th) {
            CJb.ax("createWebViewSession failed : ".concat(String.valueOf(th)), new Object[0]);
            HashMap map = new HashMap();
            map.put("scene", "createWebViewSession");
            map.put("message", th.getMessage());
            jK.gb(map);
        }
    }

    @UiThread
    public void ax() {
        if (com.bykv.vk.openvk.gb.gb.pFY.pFY.gb.gb()) {
            Czi();
        } else {
            jK().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Rct.cHk.6
                @Override // java.lang.Runnable
                public void run() {
                    cHk.this.Czi();
                }
            });
        }
    }

    private cHk() {
        jK.gb(ZMn.gb());
    }

    private Handler jK() {
        return com.bytedance.sdk.component.utils.id.pFY();
    }

    @UiThread
    public void gq() {
        if (com.bykv.vk.openvk.gb.gb.pFY.pFY.gb.gb()) {
            Ofk();
        } else {
            jK().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Rct.cHk.7
                @Override // java.lang.Runnable
                public void run() {
                    cHk.this.Ofk();
                }
            });
        }
    }

    public static cHk gb() {
        return new cHk();
    }

    @UiThread
    public void gb(final WebView webView) {
        if (webView == null || this.pFY != null) {
            return;
        }
        if (com.bykv.vk.openvk.gb.gb.pFY.pFY.gb.gb()) {
            pFY(webView);
        } else {
            jK().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Rct.cHk.1
                @Override // java.lang.Runnable
                public void run() {
                    cHk.this.pFY(webView);
                }
            });
        }
    }

    @UiThread
    public void pFY() {
        if (com.bykv.vk.openvk.gb.gb.pFY.pFY.gb.gb()) {
            cHk();
        } else {
            jK().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Rct.cHk.4
                @Override // java.lang.Runnable
                public void run() {
                    cHk.this.cHk();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(boolean z, float f) {
        if (this.pFY != null) {
            try {
                gb((View) null, (FriendlyObstructionPurpose) null);
                this.pFY.gb(z, f);
            } catch (Throwable unused) {
            }
        }
    }

    public void gb(final View view, final bwT bwt) {
        if (this.pFY != null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = bwt.BuU();
        final Set<LQ> setPFY = gqVarBuU != null ? gqVarBuU.pFY() : null;
        if (view == null || setPFY == null) {
            return;
        }
        if (com.bykv.vk.openvk.gb.gb.pFY.pFY.gb.gb()) {
            gb(view, setPFY, bwt);
        } else {
            jK().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Rct.cHk.3
                @Override // java.lang.Runnable
                public void run() {
                    cHk.this.gb(view, (Set<LQ>) setPFY, bwt);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
        Czi czi = this.pFY;
        try {
            if (czi == null) {
                if (view == null || friendlyObstructionPurpose == null) {
                    return;
                }
                this.gb.add(new Pair<>(view, friendlyObstructionPurpose));
                return;
            }
            if (view != null && friendlyObstructionPurpose != null) {
                czi.gb(view, friendlyObstructionPurpose);
            }
            if (this.gb.size() > 0) {
                czi.gb(this.gb);
                this.gb.clear();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(View view, Set<LQ> set, bwT bwt) {
        try {
            if (this.pFY == null) {
                this.pFY = Ofk.gb(view, set);
                if (bwt.QU()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, bwt.gq(), "track_create", (JSONObject) null);
            }
        } catch (Throwable th) {
            CJb.ax("createVideoSession failed : ".concat(String.valueOf(th)), new Object[0]);
            HashMap map = new HashMap();
            map.put("scene", "createVideoSession");
            map.put("message", th.getMessage());
            jK.gb(map);
        }
    }

    public void pFY(long j, boolean z) {
        Czi czi = this.pFY;
        if (czi != null) {
            try {
                czi.gb(j / 1000.0f, z);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(boolean z) {
        Czi czi = this.pFY;
        if (czi != null) {
            try {
                czi.gb(z);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(int i) {
        Czi czi = this.pFY;
        if (czi != null) {
            try {
                czi.pFY(i);
            } catch (Throwable unused) {
            }
        }
    }

    @UiThread
    public void gb(final boolean z, final float f) {
        if (com.bykv.vk.openvk.gb.gb.pFY.pFY.gb.gb()) {
            pFY(z, f);
        } else {
            jK().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Rct.cHk.5
                @Override // java.lang.Runnable
                public void run() {
                    cHk.this.pFY(z, f);
                }
            });
        }
    }

    @UiThread
    public void gb(@Nullable final View view, @Nullable final FriendlyObstructionPurpose friendlyObstructionPurpose) {
        if (com.bykv.vk.openvk.gb.gb.pFY.pFY.gb.gb()) {
            pFY(view, friendlyObstructionPurpose);
        } else {
            jK().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Rct.cHk.8
                @Override // java.lang.Runnable
                public void run() {
                    cHk.this.pFY(view, friendlyObstructionPurpose);
                }
            });
        }
    }

    @UiThread
    public void gb(final long j, final boolean z) {
        if (com.bykv.vk.openvk.gb.gb.pFY.pFY.gb.gb()) {
            pFY(j, z);
        } else {
            jK().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Rct.cHk.9
                @Override // java.lang.Runnable
                public void run() {
                    cHk.this.pFY(j, z);
                }
            });
        }
    }

    @UiThread
    public void gb(final boolean z) {
        if (com.bykv.vk.openvk.gb.gb.pFY.pFY.gb.gb()) {
            pFY(z);
        } else {
            jK().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Rct.cHk.10
                @Override // java.lang.Runnable
                public void run() {
                    cHk.this.pFY(z);
                }
            });
        }
    }

    @UiThread
    public void gb(final int i) {
        if (com.bykv.vk.openvk.gb.gb.pFY.pFY.gb.gb()) {
            pFY(i);
        } else {
            jK().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Rct.cHk.2
                @Override // java.lang.Runnable
                public void run() {
                    cHk.this.pFY(i);
                }
            });
        }
    }
}
