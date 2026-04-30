package com.tapjoy;

import android.R;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.facebook.share.internal.ShareConstants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class TJAdUnitJSBridge implements TJWebViewJSInterfaceListener {
    public static Object g;
    public TJWebViewJSInterface a;
    public final TJJSBridgeDelegate b;
    public TJSplitWebView c;
    public ProgressDialog d;
    public boolean e;
    public boolean didLaunchOtherActivity = false;
    public boolean allowRedirect = true;
    public String otherActivityCallbackID = null;
    public boolean customClose = false;
    public boolean closeRequested = false;
    public String splitWebViewCallbackID = null;
    public final ConcurrentLinkedQueue f = new ConcurrentLinkedQueue();

    public TJAdUnitJSBridge(TJJSBridgeDelegate tJJSBridgeDelegate) {
        this.b = tJJSBridgeDelegate;
        TapjoyLog.i("creating AdUnit/JS Bridge");
        WebView webView = tJJSBridgeDelegate.getWebView();
        if (webView == null) {
            TapjoyLog.e("Cannot create AdUnitJSBridge -- webview is NULL");
            return;
        }
        TJWebViewJSInterface tJWebViewJSInterface = new TJWebViewJSInterface(webView, this);
        this.a = tJWebViewJSInterface;
        webView.addJavascriptInterface(tJWebViewJSInterface, TJAdUnitConstants.JAVASCRIPT_INTERFACE_ID);
        setEnabled(true);
        try {
            Context context = tJJSBridgeDelegate.getContext();
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle.containsKey("appJSMessageHandler")) {
                if (g == null) {
                    g = Class.forName(bundle.getString("appJSMessageHandler")).newInstance();
                }
                g.getClass().getDeclaredMethod("setHandler", Object.class, String.class).invoke(g, new u(this), u.class.getDeclaredMethods()[0].getName());
            }
        } catch (PackageManager.NameNotFoundException e) {
            e = e;
            throw new RuntimeException(e);
        } catch (ClassNotFoundException unused) {
            TapjoyLog.d("No app-provided support for JS handler");
        } catch (IllegalAccessException e2) {
            e = e2;
            throw new RuntimeException(e);
        } catch (InstantiationException e3) {
            e = e3;
            throw new RuntimeException(e);
        } catch (NoSuchMethodException e4) {
            e = e4;
            throw new RuntimeException(e);
        } catch (InvocationTargetException e5) {
            e = e5;
            throw new RuntimeException(e);
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.h.j);
        p0.startActivity(p1);
    }

    public final /* synthetic */ void a(JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2, String str, String str2, String str3, String str4, String str5) {
        WebView webView = this.b.getWebView();
        if (webView != null) {
            TJSplitWebView tJSplitWebView = this.c;
            if (tJSplitWebView == null) {
                ViewParent parent = webView.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    TJSplitWebView tJSplitWebView2 = new TJSplitWebView(this.b.getContext(), jSONObject, this.b.getStatusBarHeight(), this);
                    this.c = tJSplitWebView2;
                    viewGroup.addView(tJSplitWebView2, new RelativeLayout.LayoutParams(-1, -1));
                    this.c.animateOpen(viewGroup);
                }
            } else {
                tJSplitWebView.setExitHosts(jSONArray);
                this.c.applyLayoutOption(jSONObject2);
            }
            TJSplitWebView tJSplitWebView3 = this.c;
            if (tJSplitWebView3 != null) {
                tJSplitWebView3.setUserAgent(str);
                this.c.setTrigger(str2, str3);
                this.splitWebViewCallbackID = str4;
                try {
                    this.c.loadUrl(str5);
                    return;
                } catch (Exception e) {
                    TapjoyLog.w(e.getMessage());
                    return;
                }
            }
        }
        this.c = null;
        this.splitWebViewCallbackID = null;
        invokeJSCallback(str4, Boolean.FALSE);
    }

    public void alert(JSONObject jSONObject, String str) {
        String str2;
        JSONArray jSONArray;
        String string;
        TapjoyLog.d("alert_method: " + jSONObject);
        String string2 = "";
        try {
            string = jSONObject.getString("title");
            try {
                string2 = jSONObject.getString("message");
                jSONArray = jSONObject.getJSONArray(TJAdUnitConstants.String.BUTTONS);
            } catch (Exception e) {
                e = e;
                str2 = string2;
                string2 = string;
                invokeJSCallback(str, Boolean.FALSE);
                TapjoyLog.w(e.getMessage());
                jSONArray = null;
                String str3 = str2;
                string = string2;
                string2 = str3;
            }
        } catch (Exception e2) {
            e = e2;
            str2 = "";
        }
        Context context = this.b.getContext();
        if (context == null) {
            TapjoyLog.d("Cannot alert -- TJAdUnitActivity is null");
            return;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context, R.style.Theme.Material.Light.Dialog.Alert).setTitle(string).setMessage(string2).create();
        if (jSONArray == null || jSONArray.length() == 0) {
            invokeJSCallback(str, Boolean.FALSE);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < jSONArray.length()) {
            int i2 = i != 0 ? i != 1 ? -1 : -3 : -2;
            try {
                arrayList.add(jSONArray.getString(i));
            } catch (Exception e3) {
                TapjoyLog.e(e3.getMessage());
            }
            alertDialogCreate.setButton(i2, (CharSequence) arrayList.get(i), new m(this, str));
            i++;
        }
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }

    public void cacheAsset(JSONObject jSONObject, String str) {
        String string;
        Long lValueOf = 0L;
        try {
            String string2 = jSONObject.getString("url");
            try {
                string = jSONObject.getString("offerId");
            } catch (Exception unused) {
                string = "";
            }
            try {
                lValueOf = Long.valueOf(jSONObject.getLong(TapjoyConstants.TJC_TIME_TO_LIVE));
            } catch (Exception unused2) {
            }
            if (TapjoyCache.getInstance() != null) {
                invokeJSCallback(str, TapjoyCache.getInstance().cacheAssetFromURL(string2, string, lValueOf.longValue()));
            } else {
                invokeJSCallback(str, Boolean.FALSE);
            }
        } catch (Exception unused3) {
            TapjoyLog.w("Unable to cache asset. Invalid parameters.");
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void cachePathForURL(JSONObject jSONObject, String str) {
        try {
            String string = jSONObject.getString("url");
            if (TapjoyCache.getInstance() != null) {
                invokeJSCallback(str, TapjoyCache.getInstance().getPathOfCachedURL(string));
            } else {
                invokeJSCallback(str, "");
            }
        } catch (Exception unused) {
            invokeJSCallback(str, "");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void checkPermission(org.json.JSONObject r8, java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJAdUnitJSBridge.checkPermission(org.json.JSONObject, java.lang.String):void");
    }

    public void clearCache(JSONObject jSONObject, String str) {
        if (TapjoyCache.getInstance() == null) {
            invokeJSCallback(str, Boolean.FALSE);
        } else {
            TapjoyCache.getInstance().clearTapjoyCache();
            invokeJSCallback(str, Boolean.TRUE);
        }
    }

    public void contentError(JSONObject jSONObject, String str) {
        int i;
        String string;
        try {
            i = jSONObject.getInt("code");
        } catch (JSONException e) {
            TapjoyLog.e(e.getLocalizedMessage());
            i = -1;
        }
        try {
            string = jSONObject.getString("message");
        } catch (JSONException e2) {
            TapjoyLog.e(e2.getLocalizedMessage());
            string = "Unknown Content Error";
        }
        TJJSBridgeDelegate tJJSBridgeDelegate = this.b;
        if (tJJSBridgeDelegate == null) {
            invokeJSCallback(str, Boolean.FALSE);
        } else {
            tJJSBridgeDelegate.fireContentError(new TJError(i, string));
            invokeJSCallback(str, Boolean.TRUE);
        }
    }

    public void destroy() {
    }

    public void dismiss(JSONObject jSONObject, String str) {
        invokeJSCallback(str, Boolean.TRUE);
        this.b.dismiss();
    }

    public void display() {
        invokeJSAdunitMethod("display", new Object[0]);
    }

    public void displayFullscreenWebview(JSONObject jSONObject, String str) {
        String string;
        Boolean boolValueOf = null;
        try {
            string = jSONObject.getString("url");
        } catch (JSONException unused) {
            string = null;
        }
        try {
            if (jSONObject.has(TJAdUnitConstants.String.REUSE_HTML)) {
                boolValueOf = Boolean.valueOf(jSONObject.getBoolean(TJAdUnitConstants.String.REUSE_HTML));
            }
        } catch (JSONException unused2) {
        }
        if ((string == null || string.length() == 0) && boolValueOf == null) {
            invokeJSCallback(str, Boolean.FALSE);
            return;
        }
        Intent intent = new Intent(this.b.getContext(), (Class<?>) TJWebViewActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.setPackage(this.b.getContext().getPackageName());
        intent.putExtra("url", string);
        intent.putExtra(TJAdUnitConstants.String.REUSE_HTML, boolValueOf);
        String str2 = (String) this.b.getData("html", String.class);
        if (str2 != null) {
            intent.putExtra("html", str2);
        }
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.b.getContext(), intent);
        invokeJSCallback(str, Boolean.TRUE);
    }

    public void displayURL(final JSONObject jSONObject, final String str) {
        String str2;
        Exception exc;
        final String strOptString;
        final String str3;
        try {
            String strOptString2 = jSONObject.optString("style");
            final String string = jSONObject.getString("url");
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TJAdUnitConstants.String.SPLIT_VIEW_LAYOUT);
            final JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(TJAdUnitConstants.String.SPLIT_VIEW_EXIT_HOSTS);
            final String strOptString3 = jSONObject.optString(TJAdUnitConstants.String.USER_AGENT, null);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER);
            if (jSONObjectOptJSONObject2 != null) {
                try {
                    String strOptString4 = jSONObjectOptJSONObject2.optString("on", null);
                    strOptString = jSONObjectOptJSONObject2.optString("to", null);
                    str3 = strOptString4;
                } catch (Exception e) {
                    exc = e;
                    str2 = str;
                }
            } else {
                str3 = null;
                strOptString = null;
            }
            try {
                if (TJAdUnitConstants.String.STYLE_SPLIT.equals(strOptString2)) {
                    TapjoyUtil.runOnMainThread(new Runnable() { // from class: iLLI丨I.l丨Li1LL
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f15379ill.a(jSONObject, jSONArrayOptJSONArray, jSONObjectOptJSONObject, strOptString3, str3, strOptString, str, string);
                        }
                    });
                    return;
                }
                this.didLaunchOtherActivity = true;
                this.otherActivityCallbackID = str;
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.b.getContext(), new Intent("android.intent.action.VIEW", Uri.parse(string)));
                return;
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            str2 = str;
        }
        exc = e;
        invokeJSCallback(str2, Boolean.TRUE);
        TapjoyLog.e(exc.getMessage());
    }

    public void fetchData(JSONObject jSONObject, String str) {
        try {
            invokeJSCallback(str, new TJDataFetcher().a(jSONObject.getJSONArray("values")));
        } catch (Exception e) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.e("Exception: " + e);
        }
    }

    public void getCachedAssets(JSONObject jSONObject, String str) {
        if (TapjoyCache.getInstance() != null) {
            invokeJSCallback(str, TapjoyCache.getInstance().cachedAssetsToJSON());
        } else {
            invokeJSCallback(str, "");
        }
    }

    public void getDeviceTheme(JSONObject jSONObject, String str) {
        try {
            if (this.b.getContext() == null) {
                invokeJSCallback(str, TapjoyConstants.TJC_THEME_LIGHT);
            } else {
                invokeJSCallback(str, (this.b.getContext().getResources().getConfiguration().uiMode & 48) == 32 ? TapjoyConstants.TJC_THEME_DARK : TapjoyConstants.TJC_THEME_LIGHT);
            }
        } catch (Exception unused) {
            invokeJSCallback(str, TapjoyConstants.TJC_THEME_LIGHT);
        }
    }

    public void getKeyValue(JSONObject jSONObject, String str) {
        try {
            invokeJSCallback(str, new TJKeyValueStorage(this.b.getContext()).getValue(jSONObject.getString("key")));
        } catch (Exception e) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.w("Exception: " + e);
        }
    }

    public void invokeJSAdunitMethod(String str, Object... objArr) {
        ArrayList<?> arrayList = new ArrayList<>(Arrays.asList(objArr));
        TJWebViewJSInterface tJWebViewJSInterface = this.a;
        if (tJWebViewJSInterface != null) {
            tJWebViewJSInterface.callback(arrayList, str, (String) null);
        }
    }

    public void invokeJSCallback(String str, Object... objArr) {
        if (TextUtils.isEmpty(str)) {
            TapjoyLog.d("invokeJSCallback -- no callbackID provided");
            return;
        }
        ArrayList<?> arrayList = new ArrayList<>(Arrays.asList(objArr));
        TJWebViewJSInterface tJWebViewJSInterface = this.a;
        if (tJWebViewJSInterface != null) {
            tJWebViewJSInterface.callback(arrayList, "", str);
        }
    }

    public void isNetworkAvailable(JSONObject jSONObject, String str) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.b.getContext().getSystemService("connectivity")).getActiveNetworkInfo();
            invokeJSCallback(str, Boolean.valueOf(activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()));
        } catch (Exception unused) {
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void log(JSONObject jSONObject, String str) {
        try {
            TapjoyLog.d("Logging message=" + jSONObject.getString("message"));
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.e(e.getMessage());
        }
    }

    public void notifyThemeChanged(String str) {
        invokeJSAdunitMethod(TJAdUnitConstants.String.THEME_CHANGED_EVENT, str);
    }

    @Override // com.tapjoy.TJWebViewJSInterfaceListener
    public void onDispatchMethod(String str, JSONObject jSONObject) {
        if (!this.e) {
            TapjoyLog.d("Bridge currently disabled. Adding " + str + " to message queue");
            this.f.add(new Pair(str, jSONObject));
            return;
        }
        String strOptString = null;
        try {
            strOptString = jSONObject.optString(TJAdUnitConstants.String.CALLBACK_ID, null);
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            Method method = TJAdUnitJSBridge.class.getMethod(str, JSONObject.class, String.class);
            TapjoyLog.d("Dispatching method: " + method + " with data=" + jSONObject2 + "; callbackID=" + strOptString);
            if (this.a == null) {
                return;
            }
            method.invoke(this, jSONObject2, strOptString);
        } catch (Exception unused) {
            TapjoyLog.w("API unavailable, please update to latest SDK");
            invokeJSCallback(strOptString, Boolean.FALSE);
        }
    }

    public void openApp(JSONObject jSONObject, String str) {
        try {
            Context context = this.b.getContext();
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, context.getPackageManager().getLaunchIntentForPackage(jSONObject.getString(TJAdUnitConstants.String.BUNDLE)));
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e) {
            invokeJSCallback(str, Boolean.FALSE);
            e.printStackTrace();
        }
    }

    public void openSettingsByAction(JSONObject jSONObject, String str) {
        if (this.b.getContext() == null) {
            invokeJSCallback(str, Boolean.FALSE);
            return;
        }
        try {
            String string = jSONObject.getString("action");
            Intent intent = new Intent(string);
            if (jSONObject.has(ShareConstants.MEDIA_URI)) {
                intent.setData(Uri.parse(jSONObject.getString(ShareConstants.MEDIA_URI)));
            } else if ("android.settings.APP_NOTIFICATION_SETTINGS".equals(string) && jSONObject.optBoolean("includePackage", false)) {
                String packageName = this.b.getContext().getPackageName();
                int i = this.b.getContext().getApplicationInfo().uid;
                if (Build.VERSION.SDK_INT >= 26) {
                    intent.putExtra("android.provider.extra.APP_PACKAGE", packageName);
                } else {
                    intent.putExtra("app_package", packageName);
                    intent.putExtra("app_uid", i);
                }
            } else if (jSONObject.has("includePackage") && jSONObject.getBoolean("includePackage")) {
                intent.setData(Uri.parse("package:" + this.b.getContext().getPackageName()));
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.b.getContext(), intent);
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e) {
            TapjoyLog.e(e.getMessage());
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void present(JSONObject jSONObject, String str) {
        try {
            Boolean boolValueOf = Boolean.FALSE;
            Boolean boolValueOf2 = Boolean.valueOf(jSONObject.getString(TJAdUnitConstants.String.VISIBLE));
            try {
                boolValueOf = Boolean.valueOf(jSONObject.getString(TJAdUnitConstants.String.TRANSPARENT));
            } catch (Exception unused) {
            }
            try {
                this.customClose = Boolean.valueOf(jSONObject.getString(TJAdUnitConstants.String.CUSTOM_CLOSE)).booleanValue();
            } catch (Exception unused2) {
            }
            final boolean zBooleanValue = boolValueOf2.booleanValue();
            final boolean zBooleanValue2 = boolValueOf.booleanValue();
            final WebView webView = this.b.getWebView();
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: iLLI丨I.iI丨LLL1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15358ill.a(webView, zBooleanValue, zBooleanValue2);
                }
            });
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.e(e.getMessage());
        }
    }

    public void removeAssetFromCache(JSONObject jSONObject, String str) {
        try {
            String string = jSONObject.getString("url");
            if (TapjoyCache.getInstance() != null) {
                invokeJSCallback(str, Boolean.valueOf(TapjoyCache.getInstance().removeAssetFromCache(string)));
            } else {
                invokeJSCallback(str, Boolean.FALSE);
            }
        } catch (Exception unused) {
            TapjoyLog.w("Unable to cache asset. Invalid parameters.");
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void sendMessageToApp(JSONObject jSONObject, String str) {
        try {
            Object obj = g;
            if (obj != null) {
                obj.getClass().getDeclaredMethod("onMessage", String.class, Object.class).invoke(g, "message", jSONObject.get("message"));
                invokeJSCallback(str, Boolean.TRUE);
            }
        } catch (Exception e) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.e("Exception: " + e);
        }
    }

    public void setAllowRedirect(JSONObject jSONObject, String str) {
        boolean z;
        try {
            z = jSONObject.getBoolean(TJAdUnitConstants.String.ENABLED);
        } catch (Exception unused) {
            z = true;
        }
        this.allowRedirect = z;
        invokeJSCallback(str, Boolean.TRUE);
    }

    public void setCloseButtonClickable(JSONObject jSONObject, String str) {
        try {
            this.b.setCloseButtonClickable(jSONObject.optBoolean(TJAdUnitConstants.String.CLICKABLE));
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.e(e.getMessage());
        }
    }

    public void setCloseButtonVisible(JSONObject jSONObject, String str) {
        try {
            this.b.setCloseButtonVisible(jSONObject.getBoolean(TJAdUnitConstants.String.VISIBLE));
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e) {
            invokeJSCallback(str, Boolean.FALSE);
            e.printStackTrace();
        }
    }

    public void setEventPreloadLimit(JSONObject jSONObject, String str) {
        if (TapjoyCache.getInstance() == null) {
            invokeJSCallback(str, Boolean.FALSE);
            return;
        }
        try {
            TJPlacementManager.setCachedPlacementLimit(jSONObject.getInt(TJAdUnitConstants.String.TJC_PLACEMENT_CACHE_LIMIT));
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception unused) {
            TapjoyLog.w("Unable to set Tapjoy cache's event preload limit. Invalid parameters.");
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void setKeyValue(JSONObject jSONObject, String str) {
        try {
            new TJKeyValueStorage(this.b.getContext()).setValue(jSONObject.getString("key"), jSONObject.get("value"));
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.e("Exception: " + e);
        }
    }

    public void setNavigationEventBlocker(JSONObject jSONObject, String str) {
        invokeJSCallback(str, Boolean.FALSE);
    }

    public void setOrientation(JSONObject jSONObject, String str) {
        try {
            String string = jSONObject.getString("orientation");
            invokeJSCallback(str, Boolean.valueOf(this.b.setOrientation((string.equals(TJAdUnitConstants.String.LANDSCAPE) || string.equals(TJAdUnitConstants.String.LANDSCAPE_LEFT)) ? 8 : string.equals(TJAdUnitConstants.String.LANDSCAPE_RIGHT) ? 0 : 1)));
        } catch (Exception unused) {
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void setPrerenderLimit(JSONObject jSONObject, String str) {
        try {
            TJPlacementManager.setPreRenderedPlacementLimit(jSONObject.getInt(TJAdUnitConstants.String.TJC_PLACEMENT_PRE_RENDERED_LIMIT));
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception unused) {
            TapjoyLog.w("Unable to set Tapjoy placement pre-render limit. Invalid parameters.");
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void setScrollable(JSONObject jSONObject, String str) {
        invokeJSCallback(str, Boolean.FALSE);
    }

    public void setSpinnerVisible(JSONObject jSONObject, String str) {
        try {
            boolean z = jSONObject.getBoolean(TJAdUnitConstants.String.VISIBLE);
            String strOptString = jSONObject.optString("title");
            String strOptString2 = jSONObject.optString("message");
            Context context = this.b.getContext();
            try {
                if (context != null) {
                    TapjoyUtil.runOnMainThread(new q(this, z, context, strOptString, strOptString2, str));
                    return;
                } else {
                    TapjoyLog.d("Cannot setSpinnerVisible -- Context is null");
                    invokeJSCallback(str, Boolean.FALSE);
                    return;
                }
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
        }
        Exception exc = e;
        invokeJSCallback(str, Boolean.FALSE);
        TapjoyLog.e(exc.getMessage());
    }

    public void setupSdkBeacons(JSONObject jSONObject, String str) {
        TapjoyLog.d("setupSdkBeacons_method: " + jSONObject);
        try {
            this.b.setupSdkBeacons(new com.tapjoy.internal.g0(jSONObject.getString("url"), jSONObject.getJSONObject("params"), jSONObject.getJSONObject(TJAdUnitConstants.String.BEACON_PATH_MAP)));
            HashMap map = new HashMap();
            map.put("status", "true");
            invokeJSCallback(str, map);
        } catch (Exception e) {
            invokeJSCallback(str, Boolean.FALSE);
            TapjoyLog.w(e.getMessage());
        }
    }

    public void shouldClose(JSONObject jSONObject, String str) {
        try {
            this.b.shouldClose(Boolean.valueOf(jSONObject.getString("close")).booleanValue());
            invokeJSCallback(str, Boolean.TRUE);
        } catch (Exception e) {
            invokeJSCallback(str, Boolean.FALSE);
            this.b.shouldClose(true);
            TapjoyLog.e(e.getMessage());
        }
        this.closeRequested = false;
    }

    public void cleanUpJSBridge() {
        TJWebViewJSInterface tJWebViewJSInterface = this.a;
        if (tJWebViewJSInterface != null) {
            WebView webView = tJWebViewJSInterface.b;
            if (webView != null) {
                webView.removeAllViews();
                this.a.b.destroy();
                this.a.b = null;
            }
            this.a = null;
        }
    }

    public void closeRequested(Boolean bool) {
        TJSplitWebView tJSplitWebView = this.c;
        if (tJSplitWebView != null) {
            if (tJSplitWebView.goBack()) {
                return;
            }
            this.c.j.dismissSplitView(null, null);
        } else {
            this.closeRequested = true;
            HashMap map = new HashMap();
            map.put(TJAdUnitConstants.String.FORCE_CLOSE, bool);
            invokeJSAdunitMethod(TJAdUnitConstants.String.CLOSE_REQUESTED, map);
        }
    }

    public void contentReady(JSONObject jSONObject, String str) {
        invokeJSCallback(str, Boolean.valueOf(this.b.fireContentReady()));
    }

    public void dismissSplitView(JSONObject jSONObject, String str) {
        TapjoyUtil.runOnMainThread(new s(this, str));
    }

    public void flushBacklogMessageQueue() {
        while (true) {
            Pair pair = (Pair) this.f.poll();
            if (pair == null) {
                return;
            } else {
                onDispatchMethod((String) pair.first, (JSONObject) pair.second);
            }
        }
    }

    public void flushMessageQueue() {
        TJWebViewJSInterface tJWebViewJSInterface = this.a;
        if (tJWebViewJSInterface == null) {
            return;
        }
        tJWebViewJSInterface.flushMessageQueue();
    }

    public void getOrientation(JSONObject jSONObject, String str) {
        invokeJSCallback(str, this.b.getOrientation());
    }

    public void getSplitViewURL(JSONObject jSONObject, String str) {
        TapjoyUtil.runOnMainThread(new t(this, str));
    }

    public void getStatusBarHeight(JSONObject jSONObject, String str) {
        try {
            invokeJSCallback(str, Integer.valueOf(this.b.getStatusBarHeight()));
        } catch (Exception unused) {
        }
    }

    public void getTextZoom(JSONObject jSONObject, String str) {
        TapjoyUtil.runOnMainThread(new o(this, str));
    }

    public void hasSplitView(JSONObject jSONObject, String str) {
        TapjoyUtil.runOnMainThread(new r(this, str));
    }

    public void notifyOrientationChanged(String str, int i, int i2) {
        HashMap map = new HashMap();
        map.put("orientation", str);
        map.put("width", Integer.valueOf(i));
        map.put("height", Integer.valueOf(i2));
        invokeJSAdunitMethod(TJAdUnitConstants.String.ORIENTATION_CHANGED_EVENT, map);
    }

    public void pause() {
        try {
            invokeJSAdunitMethod("onVisibilityStateChange", "hidden");
        } catch (Exception e) {
            TapjoyLog.e("Exception: " + e);
        }
    }

    public void resume() {
        try {
            invokeJSAdunitMethod("onVisibilityStateChange", TJAdUnitConstants.String.VISIBLE);
        } catch (Exception e) {
            TapjoyLog.e("Exception: " + e);
        }
    }

    public void setBackgroundColor(JSONObject jSONObject, String str) {
        try {
            this.b.setBackgroundColor(jSONObject.getString("backgroundColor"), new p(this, str));
        } catch (Exception unused) {
            TapjoyLog.w("Unable to set background color. Invalid parameters.");
            invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void setEnabled(boolean z) {
        this.e = z;
        if (z) {
            flushBacklogMessageQueue();
        }
    }

    public void setTextZoom(JSONObject jSONObject, String str) {
        try {
            float f = (float) jSONObject.getDouble(TJAdUnitConstants.String.TEXT_ZOOM);
            this.b.setTextZoom(f);
            invokeJSAdunitMethod(str, Float.valueOf(f));
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public void unsetOrientation(JSONObject jSONObject, String str) {
        invokeJSCallback(str, Boolean.valueOf(this.b.unsetOrientation()));
    }

    public void dismissStoreView(JSONObject jSONObject, String str) {
        dismissSplitView(jSONObject, str);
    }

    public void displayStoreURL(JSONObject jSONObject, String str) {
        displayURL(jSONObject, str);
    }

    public void invokeJSAdunitMethod(String str, Map<String, Object> map) {
        TJWebViewJSInterface tJWebViewJSInterface = this.a;
        if (tJWebViewJSInterface != null) {
            tJWebViewJSInterface.callback(map, str, (String) null);
        }
    }

    public void invokeJSCallback(String str, Map<String, Object> map) {
        this.a.callback(map, "", str);
    }

    public final /* synthetic */ void a(WebView webView, boolean z, boolean z2) {
        if (webView != null) {
            webView.post(new v(this, webView, z, z2));
        }
    }
}
