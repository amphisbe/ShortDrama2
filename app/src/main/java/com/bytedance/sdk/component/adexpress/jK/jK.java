package com.bytedance.sdk.component.adexpress.jK;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.bytedance.sdk.component.gb.lw;
import com.bytedance.sdk.component.id.cHk;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class jK {
    private static int Ofk = 10;
    private static int cHk = 10;
    private static volatile jK id;
    private static final byte[] jK = new byte[0];
    private final AtomicBoolean Czi = new AtomicBoolean(false);
    private List<cHk> gb = new ArrayList();
    private List<cHk> pFY = new ArrayList();
    private Map<Integer, ax> ax = new HashMap();
    private Map<Integer, gq> gq = new HashMap();

    public static jK gb() {
        if (id == null) {
            synchronized (jK.class) {
                try {
                    if (id == null) {
                        id = new jK();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return id;
    }

    @UiThread
    public void ax(cHk chk) {
        if (chk == null) {
            return;
        }
        Czi(chk);
        chk.b_("SDK_INJECT_GLOBAL");
        cHk(chk);
        gq(chk);
    }

    public void gq(cHk chk) {
        if (chk == null) {
            return;
        }
        if (this.gb.size() >= cHk) {
            try {
                Context context = chk.getContext();
                if (context instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                }
                chk.YM();
                return;
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
        if (this.gb.contains(chk)) {
            return;
        }
        try {
            Context context2 = chk.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                chk.setRecycler(true);
                this.gb.add(chk);
                ax();
            }
        } catch (Throwable th2) {
            ax();
            th2.getMessage();
        }
    }

    @UiThread
    public void pFY(cHk chk) {
        if (chk == null) {
            return;
        }
        Czi(chk);
        chk.b_("SDK_INJECT_GLOBAL");
        cHk(chk);
        gb(chk);
    }

    public void cHk(cHk chk) {
        if (chk == null) {
            return;
        }
        ax axVar = this.ax.get(Integer.valueOf(chk.hashCode()));
        if (axVar != null) {
            axVar.gb(null);
        }
        chk.b_("SDK_INJECT_GLOBAL");
    }

    public boolean jK(cHk chk) {
        if (chk == null) {
            return false;
        }
        try {
            Context context = chk.getContext();
            if (context instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
            }
            chk.YM();
            return true;
        } catch (Throwable th) {
            th.getMessage();
            return true;
        }
    }

    private jK() {
        com.bytedance.sdk.component.adexpress.gb.gb.ax axVarAx = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax();
        if (axVarAx != null) {
            cHk = axVarAx.LQ();
            Ofk = axVarAx.Is();
        }
    }

    private void Czi(cHk chk) {
        try {
            chk.removeAllViews();
            chk.Czi();
            chk.setWebChromeClient(null);
            chk.setWebViewClient(null);
            chk.setDownloadListener(null);
            chk.setJavaScriptEnabled(true);
            chk.setCacheMode(-1);
            chk.setSupportZoom(false);
            chk.setUseWideViewPort(true);
            chk.setJavaScriptCanOpenWindowsAutomatically(true);
            chk.setDomStorageEnabled(true);
            chk.setBuiltInZoomControls(false);
            chk.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
            chk.setLoadWithOverviewMode(false);
            chk.setDefaultTextEncodingName("UTF-8");
            chk.setDefaultFontSize(16);
        } catch (Throwable unused) {
        }
    }

    public int ax() {
        return this.gb.size();
    }

    @Nullable
    public cHk pFY(Context context, String str) {
        if (ax() <= 0) {
            return null;
        }
        if (com.bytedance.sdk.component.adexpress.gq.jK.gb(str) && ax() <= 1) {
            ax();
            return null;
        }
        cHk chkRemove = this.gb.remove(0);
        if (chkRemove == null) {
            return null;
        }
        try {
            Context context2 = chkRemove.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context.getApplicationContext());
                chkRemove.setRecycler(false);
                ax();
            }
            return chkRemove;
        } catch (Throwable unused) {
            ax();
            return null;
        }
    }

    @Nullable
    public cHk gb(Context context, String str) {
        if (gq() <= 0) {
            return null;
        }
        if (com.bytedance.sdk.component.adexpress.gq.jK.gb(str) && gq() <= 1) {
            gq();
            return null;
        }
        cHk chkRemove = this.pFY.remove(0);
        if (chkRemove == null) {
            return null;
        }
        try {
            Context context2 = chkRemove.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context.getApplicationContext());
                chkRemove.setRecycler(false);
                gq();
            }
            return chkRemove;
        } catch (Throwable unused) {
            gq();
            return null;
        }
    }

    public int gq() {
        return this.pFY.size();
    }

    public void pFY() {
        for (cHk chk : this.gb) {
            if (chk != null) {
                try {
                    Context context = chk.getContext();
                    if (context instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                    }
                    chk.YM();
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        }
        this.gb.clear();
        for (cHk chk2 : this.pFY) {
            if (chk2 != null) {
                try {
                    Context context2 = chk2.getContext();
                    if (context2 instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                    }
                    chk2.YM();
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
        }
        this.pFY.clear();
    }

    public void gb(cHk chk) {
        if (chk == null) {
            return;
        }
        if (this.pFY.size() >= Ofk) {
            try {
                Context context = chk.getContext();
                if (context instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                }
                chk.YM();
                return;
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
        if (this.pFY.contains(chk)) {
            return;
        }
        try {
            Context context2 = chk.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                chk.setRecycler(true);
                this.pFY.add(chk);
                gq();
            }
        } catch (Throwable th2) {
            gq();
            th2.getMessage();
        }
    }

    public void pFY(int i) {
        synchronized (jK) {
            Ofk = i;
        }
    }

    public void gb(cHk chk, pFY pfy) {
        if (chk == null || pfy == null) {
            return;
        }
        ax axVar = this.ax.get(Integer.valueOf(chk.hashCode()));
        if (axVar != null) {
            axVar.gb(pfy);
        } else {
            axVar = new ax(pfy);
            this.ax.put(Integer.valueOf(chk.hashCode()), axVar);
        }
        chk.gb(axVar, "SDK_INJECT_GLOBAL");
    }

    public void gb(WebView webView, lw lwVar, String str) {
        if (webView == null || lwVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        gq gqVar = this.gq.get(Integer.valueOf(webView.hashCode()));
        if (gqVar != null) {
            gqVar.gb(lwVar);
        } else {
            gqVar = new gq(lwVar);
            this.gq.put(Integer.valueOf(webView.hashCode()), gqVar);
        }
        PangleNetworkBridge.webviewAddJavascriptInterface(webView, gqVar, str);
    }

    public void gb(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        gq gqVar = this.gq.get(Integer.valueOf(webView.hashCode()));
        if (gqVar != null) {
            gqVar.gb(null);
        }
        webView.removeJavascriptInterface(str);
    }

    public void gb(int i) {
        synchronized (jK) {
            cHk = i;
        }
    }
}
