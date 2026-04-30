package com.tapjoy;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class TJSplitWebView extends RelativeLayout {
    public final int A;
    public boolean B;
    public int C;
    public TJWebView a;
    public h0 b;
    public h0 c;
    public String d;
    public String e;
    public String f;
    public Uri g;
    public HashSet h;
    public final JSONObject i;
    public TJAdUnitJSBridge j;
    public final Context k;
    public final Boolean l;
    public final boolean m;
    public RelativeLayout n;
    public FrameLayout o;
    public ProgressBar p;
    public TextView q;
    public TJImageButton r;
    public TJImageButton s;
    public final String t;
    public boolean u;
    public String v;
    public String w;
    public String x;
    public final int y;
    public final int z;

    public TJSplitWebView(Context context, JSONObject jSONObject, int i, TJAdUnitJSBridge tJAdUnitJSBridge) {
        ViewGroup.LayoutParams layoutParams;
        String strOptString;
        int i2;
        String str;
        String str2;
        String str3;
        String str4;
        boolean z;
        boolean z2;
        int i3;
        int iOptInt;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z3;
        ViewGroup.LayoutParams layoutParams2;
        boolean zOptBoolean;
        boolean zOptBoolean2;
        int i4;
        String str9;
        String str10;
        String str11;
        String strOptString2;
        int i5;
        super(context);
        this.y = 2;
        this.z = 40;
        this.B = false;
        this.C = -1;
        this.j = tJAdUnitJSBridge;
        this.k = context;
        this.A = i;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TJAdUnitConstants.String.SPLIT_VIEW_LAYOUT);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(TJAdUnitConstants.String.SPLIT_VIEW_EXIT_HOSTS);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(TJAdUnitConstants.String.SPLIT_VIEW_ERROR_DIALOG_STRINGS);
        this.t = jSONObject.optString(TJAdUnitConstants.String.SPLIT_VIEW_URL_FOR_EXTERNAL_OPEN);
        this.i = jSONObject.optJSONObject(TJAdUnitConstants.String.SPLIT_VIEW_ANIMATION);
        setLayoutOption(jSONObjectOptJSONObject);
        setExitHosts(jSONArrayOptJSONArray);
        setErrorDialog(jSONObjectOptJSONObject2);
        ViewGroup.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        TJWebView tJWebView = new TJWebView(context);
        this.a = tJWebView;
        tJWebView.setId(TapjoyUtil.generateViewId());
        this.a.setBackgroundColor(-1);
        this.a.getSettings().setUseWideViewPort(true);
        this.a.setWebViewClient(new i0(this));
        this.l = Boolean.valueOf(jSONObject.optBoolean(TJAdUnitConstants.String.SPLIT_VIEW_SHOW_TOOLBAR));
        this.m = jSONObject.optBoolean(TJAdUnitConstants.String.SPLIT_VIEW_SHOW_URL, true);
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < 4; i6++) {
            arrayList.add(5);
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(TJAdUnitConstants.String.APPEARANCE);
        String strOptString3 = "#ffffff";
        String strOptString4 = "#dddddd";
        String strOptString5 = "#5d95ff";
        String strOptString6 = "";
        if (jSONObjectOptJSONObject3 != null) {
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject(TJAdUnitConstants.String.TOOLBAR);
            if (jSONObjectOptJSONObject4 != null) {
                this.l = Boolean.valueOf(jSONObjectOptJSONObject4.optBoolean("show", false));
                strOptString3 = jSONObjectOptJSONObject4.optString(TJAdUnitConstants.String.BACKGROUND, "#ffffff");
                strOptString4 = jSONObjectOptJSONObject4.optString(TJAdUnitConstants.String.BOUNDARY, "#dddddd");
                this.z = jSONObjectOptJSONObject4.optInt("height", 40);
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject3.optJSONObject("title");
            if (jSONObjectOptJSONObject5 != null) {
                String strOptString7 = jSONObjectOptJSONObject5.optString("foreground", "#5d95ff");
                strOptString6 = jSONObjectOptJSONObject5.optString("text");
                layoutParams = layoutParams3;
                int iOptInt2 = jSONObjectOptJSONObject5.optInt("size", 14);
                String strOptString8 = jSONObjectOptJSONObject5.optString(TJAdUnitConstants.String.WEIGHT, "semibold");
                zOptBoolean2 = jSONObjectOptJSONObject5.optBoolean(TJAdUnitConstants.String.ALLOW_TAP, false);
                zOptBoolean = jSONObjectOptJSONObject5.optBoolean(TJAdUnitConstants.String.SHOW_LINK, false);
                str9 = strOptString7;
                str4 = strOptString8;
                i4 = iOptInt2;
            } else {
                layoutParams = layoutParams3;
                zOptBoolean = false;
                zOptBoolean2 = false;
                str4 = "semibold";
                i4 = 14;
                str9 = "#5d95ff";
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject3.optJSONObject(TJAdUnitConstants.String.CLOSE_BUTTON);
            boolean z4 = zOptBoolean;
            if (jSONObjectOptJSONObject6 != null) {
                strOptString2 = jSONObjectOptJSONObject6.optString("foreground", "#000000");
                str10 = str9;
                int iOptInt3 = jSONObjectOptJSONObject6.optInt(TJAdUnitConstants.String.EDGE_OFFSET, 10);
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject6.optJSONArray(TJAdUnitConstants.String.INSETS);
                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                    str11 = strOptString3;
                } else {
                    arrayList.clear();
                    str11 = strOptString3;
                    for (int i7 = 0; i7 < jSONArrayOptJSONArray2.length(); i7++) {
                        int iOptInt4 = jSONArrayOptJSONArray2.optInt(i7, -1);
                        if (iOptInt4 >= 0) {
                            arrayList.add(Integer.valueOf(iOptInt4));
                        }
                    }
                }
                i5 = iOptInt3;
            } else {
                str10 = str9;
                str11 = strOptString3;
                strOptString2 = "#000000";
                i5 = 10;
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject3.optJSONObject(TJAdUnitConstants.String.PROGRESS_BAR);
            if (jSONObjectOptJSONObject7 != null) {
                strOptString5 = jSONObjectOptJSONObject7.optString("foreground", "#5d95ff");
                this.y = jSONObjectOptJSONObject7.optInt("height", 2);
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject3.optJSONObject(TJAdUnitConstants.String.NAVIGATION_BUTTONS);
            if (jSONObjectOptJSONObject8 != null) {
                boolean zOptBoolean3 = jSONObjectOptJSONObject8.optBoolean("show", true);
                String strOptString9 = jSONObjectOptJSONObject8.optString(TJAdUnitConstants.String.FOREGROUND_ACTIVE, "#000000");
                strOptString = jSONObjectOptJSONObject8.optString(TJAdUnitConstants.String.FOREGROUND_INACTIVE, "#bbbbbb");
                str2 = strOptString4;
                str3 = strOptString5;
                str7 = strOptString6;
                i2 = i4;
                str5 = strOptString2;
                str = str11;
                iOptInt = jSONObjectOptJSONObject8.optInt(TJAdUnitConstants.String.EDGE_OFFSET, 10);
                z2 = zOptBoolean3;
                i3 = i5;
                str8 = strOptString9;
                z = zOptBoolean2;
                str6 = str10;
            } else {
                strOptString = "#bbbbbb";
                str2 = strOptString4;
                str3 = strOptString5;
                i2 = i4;
                str5 = strOptString2;
                str = str11;
                z2 = true;
                iOptInt = 10;
                i3 = i5;
                str7 = strOptString6;
                z = zOptBoolean2;
                str6 = str10;
                str8 = "#000000";
            }
            z3 = z4;
        } else {
            layoutParams = layoutParams3;
            strOptString = "#bbbbbb";
            i2 = 14;
            str = "#ffffff";
            str2 = "#dddddd";
            str3 = "#5d95ff";
            str4 = "semibold";
            z = false;
            z2 = true;
            i3 = 10;
            iOptInt = 10;
            str5 = "#000000";
            str6 = str3;
            str7 = "";
            str8 = str5;
            z3 = false;
        }
        if (this.l.booleanValue()) {
            layoutParams2 = layoutParams;
            addToolbar(str, this.z, str6, str7, i2, str4, z, z3, str5, i3, arrayList, z2, str8, strOptString, iOptInt);
            addLineBreak(str2);
            addProgressBar(str3);
            this.a.setWebChromeClient(new f0(this));
        } else {
            layoutParams2 = layoutParams;
        }
        addView(this.a, layoutParams2);
        b();
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.h.j);
        p0.startActivity(p1);
    }

    public final /* synthetic */ void a() {
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        int height = getRootView().getHeight();
        int iHeight = rect.height();
        boolean z = ((double) (height - iHeight)) > ((double) height) * 0.15d;
        if (z != this.B || Math.abs(this.C - iHeight) > 50) {
            this.B = z;
            this.C = iHeight;
            TapjoyLog.d("Keyboard visibility changed: " + this.B + ", visible height: " + iHeight);
            int width = getWidth();
            if (z) {
                height = iHeight;
            }
            a(width, height);
        }
    }

    public void addToolbar(String str, int i, String str2, String str3, int i2, String str4, boolean z, boolean z2, String str5, int i3, List<Integer> list, boolean z3, String str6, String str7, int i4) {
        int i5;
        RelativeLayout relativeLayout = new RelativeLayout(this.k);
        this.n = relativeLayout;
        relativeLayout.setId(TapjoyUtil.generateViewId());
        this.n.setFocusable(true);
        this.n.setClickable(true);
        TJDeviceUtils tJDeviceUtils = TJDeviceUtils.INSTANCE;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) (tJDeviceUtils.getDensity(this.k) * i));
        layoutParams.addRule(6);
        this.n.setBackgroundColor(Color.parseColor(str));
        this.n.setVisibility(0);
        float density = tJDeviceUtils.getDensity(getContext());
        RelativeLayout relativeLayout2 = new RelativeLayout(getContext());
        TJImageButton tJImageButton = new TJImageButton(this.k);
        this.r = tJImageButton;
        tJImageButton.setId(TapjoyUtil.generateViewId());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(9);
        int i6 = (int) (i4 * density);
        layoutParams2.setMargins(i6, i6, i6, i6);
        int i7 = (int) (5.0f * density);
        int i8 = (int) (10.0f * density);
        this.r.setPadding(i7, i8, i8, i8);
        this.r.setImageBitmap(TapjoyIcons.getBackImage(density));
        this.r.setBackgroundColor(0);
        this.r.setOnClickListener(new View.OnClickListener() { // from class: iLLI丨I.丨lL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f15387ill.a(view);
            }
        });
        this.r.setDisabledColor(Color.parseColor(str7));
        this.r.setEnabledColor(Color.parseColor(str6));
        this.r.setVisibility(z3 ? 0 : 4);
        relativeLayout2.addView(this.r, layoutParams2);
        this.s = new TJImageButton(this.k);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(15);
        layoutParams3.addRule(1, this.r.getId());
        layoutParams3.setMargins(i8, i8, i8, i8);
        this.s.setPadding(i8, i8, i7, i8);
        this.s.setImageBitmap(TapjoyIcons.getForwardImage(density));
        this.s.setBackgroundColor(0);
        this.s.setOnClickListener(new View.OnClickListener() { // from class: iLLI丨I.I11L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f15331ill.b(view);
            }
        });
        this.s.setDisabledColor(Color.parseColor(str7));
        this.s.setEnabledColor(Color.parseColor(str6));
        this.s.setVisibility(z3 ? 0 : 4);
        relativeLayout2.addView(this.s, layoutParams3);
        ImageButton imageButton = new ImageButton(this.k);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15);
        layoutParams4.addRule(11);
        int i9 = (int) (i3 * density);
        layoutParams4.setMargins(i9, i9, i9, i9);
        imageButton.setPadding((int) (list.get(1).intValue() * density), (int) (list.get(0).intValue() * density), (int) (list.get(3).intValue() * density), (int) (list.get(2).intValue() * density));
        imageButton.setImageBitmap(TapjoyIcons.getCloseImage(density));
        imageButton.setBackgroundColor(0);
        imageButton.setColorFilter(Color.parseColor(str5), PorterDuff.Mode.SRC_IN);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: iLLI丨I.llliI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f15373ill.c(view);
            }
        });
        relativeLayout2.addView(imageButton, layoutParams4);
        TextView textView = new TextView(this.k);
        this.q = textView;
        textView.setId(TapjoyUtil.generateViewId());
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(13);
        this.q.setMaxLines(1);
        this.q.setMaxEms(200);
        this.q.setTextAlignment(4);
        this.q.setTextColor(Color.parseColor(str2));
        this.q.setBackgroundColor(0);
        this.q.setTextSize(2, i2);
        this.q.setEnabled(false);
        if (z) {
            this.q.setOnClickListener(new View.OnClickListener() { // from class: iLLI丨I.丨l丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f15388ill.d(view);
                }
            });
        }
        str4.getClass();
        if (str4.equals("bold")) {
            this.q.setTypeface(Typeface.create("sans-serif", 1));
        } else if (str4.equals("semibold")) {
            this.q.setTypeface(Typeface.create("sans-serif-medium", 0));
        } else {
            this.q.setTypeface(Typeface.create("sans-serif", 0));
        }
        if (!str3.isEmpty()) {
            this.q.setText(str3);
        }
        relativeLayout2.addView(this.q, layoutParams5);
        ImageButton imageButton2 = new ImageButton(this.k);
        imageButton2.setId(TapjoyUtil.generateViewId());
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(1, this.q.getId());
        layoutParams6.addRule(15);
        imageButton2.setPadding(i7, i7, i7, i7);
        imageButton2.setImageBitmap(TapjoyIcons.getOpenBrowserImage(density));
        imageButton2.setColorFilter(Color.parseColor(str2));
        imageButton2.setBackgroundColor(0);
        if (z) {
            imageButton2.setOnClickListener(new View.OnClickListener() { // from class: iLLI丨I.丨丨丨1丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f15391ill.e(view);
                }
            });
        }
        relativeLayout2.addView(imageButton2, layoutParams6);
        if (this.m) {
            i5 = 4;
        } else {
            i5 = 4;
            this.q.setVisibility(4);
            imageButton2.setVisibility(4);
        }
        if (!z2) {
            imageButton2.setVisibility(i5);
        }
        this.n.addView(relativeLayout2, new RelativeLayout.LayoutParams(-1, -2));
        addView(this.n, layoutParams);
    }

    public final void b() {
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: iLLI丨I.I11li1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f15332ill.a();
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(com.safedk.android.utils.h.j, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void setTrigger(@Nullable String str, @Nullable String str2) {
        if (str == null || str.length() == 0) {
            str = null;
        }
        this.f = str;
        this.g = str2 != null ? Uri.parse(str2) : null;
    }

    public void addLineBreak(String str) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.o = frameLayout;
        frameLayout.setBackgroundColor(Color.parseColor(str));
        addView(this.o);
    }

    public void addProgressBar(String str) {
        ProgressBar progressBar = new ProgressBar(this.k, null, R.attr.progressBarStyleHorizontal);
        this.p = progressBar;
        progressBar.setMax(100);
        this.p.setProgressTintList(ColorStateList.valueOf(Color.parseColor(str)));
        this.p.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#dddddd")));
        addView(this.p);
    }

    public void animateOpen(ViewGroup viewGroup) {
        JSONObject jSONObject = this.i;
        if (jSONObject != null && jSONObject.has(TJAdUnitConstants.String.ANIMATION_EVENT_ON_OPEN) && this.i.optString(TJAdUnitConstants.String.ANIMATION_EVENT_ON_OPEN).equalsIgnoreCase(TJAdUnitConstants.String.ANIMATION_TYPE_SLIDE_UP)) {
            setY(viewGroup.getHeight());
            animate().translationY(0.0f);
        }
    }

    public final /* synthetic */ void b(View view) {
        this.a.goForward();
    }

    public final void c(View view) {
        this.j.dismissSplitView(null, null);
    }

    public String getLastUrl() {
        return this.e;
    }

    public boolean goBack() {
        if (!this.a.canGoBack()) {
            return false;
        }
        this.a.goBack();
        return true;
    }

    public void isFirstOrLastPage() {
        this.r.setEnabled(this.a.canGoBack());
        this.s.setEnabled(this.a.canGoForward());
    }

    public void loadUrl(String str) {
        TJWebView tJWebView = this.a;
        if (tJWebView != null) {
            this.d = str;
            this.e = str;
            tJWebView.loadUrl(str);
        }
    }

    public void openInExternalBrowser() {
        Uri uri;
        if (TextUtils.isEmpty(this.t)) {
            uri = Uri.parse(this.a.getUrl());
            if (uri == null) {
                uri = Uri.parse(getLastUrl());
            }
        } else {
            uri = Uri.parse(this.t);
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(uri);
        intent.addFlags(268435456);
        if (this.a.getContext() != null) {
            try {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.a.getContext(), intent);
            } catch (Exception e) {
                TapjoyLog.d(e.getMessage());
            }
        }
    }

    public void setErrorDialog(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.u = true;
            this.v = jSONObject.optString("description");
            this.w = jSONObject.optString("close");
            this.x = jSONObject.optString("reload");
        }
    }

    public void setExitHosts(JSONArray jSONArray) {
        if (jSONArray == null) {
            this.h = null;
            return;
        }
        this.h = new HashSet();
        for (int i = 0; i <= jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            if (strOptString != null) {
                this.h.add(strOptString);
            }
        }
    }

    public void setLayoutOption(JSONObject jSONObject) {
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TJAdUnitConstants.String.LANDSCAPE);
            this.c = jSONObjectOptJSONObject != null ? new h0(jSONObjectOptJSONObject) : null;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(TJAdUnitConstants.String.PORTRAIT);
            this.b = jSONObjectOptJSONObject2 != null ? new h0(jSONObjectOptJSONObject2) : null;
        }
    }

    public void setUserAgent(String str) {
        this.a.getSettings().setUserAgentString(str);
    }

    public void showErrorDialog() {
        new AlertDialog.Builder(this.k, R.style.Theme.Material.Light.Dialog.Alert).setMessage(this.v).setPositiveButton(this.w, new DialogInterface.OnClickListener() { // from class: iLLI丨I.iIi1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        }).setNegativeButton(this.x, new DialogInterface.OnClickListener() { // from class: iLLI丨I.iIlLiL
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f15355ill.b(dialogInterface, i);
            }
        }).create().show();
    }

    public void applyLayoutOption(JSONObject jSONObject) {
        setLayoutOption(jSONObject);
        a(getWidth(), getHeight());
    }

    public final /* synthetic */ void b(DialogInterface dialogInterface, int i) {
        if (TextUtils.isEmpty(getLastUrl())) {
            loadUrl(this.d);
        } else {
            loadUrl(getLastUrl());
        }
        dialogInterface.cancel();
    }

    public final /* synthetic */ void d(View view) {
        openInExternalBrowser();
    }

    public final /* synthetic */ void e(View view) {
        openInExternalBrowser();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.B && (i3 = this.C) > 0) {
            size2 = i3;
        }
        if (this.a != null) {
            a(size, size2);
        }
        super.onMeasure(i, i2);
    }

    public final /* synthetic */ void a(View view) {
        if (this.a.canGoBack()) {
            this.a.goBack();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r19, int r20) {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJSplitWebView.a(int, int):void");
    }
}
