package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.cast.MediaTrack;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;
import java.text.DecimalFormat;
import java.util.ArrayList;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lw extends cHk {
    private boolean gb() {
        DynamicRootView dynamicRootView = this.pn;
        return (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || this.pn.getRenderRequest().LQ() == 4) ? false : true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    public boolean id() {
        int i;
        double d;
        super.id();
        if (TextUtils.isEmpty(getText())) {
            this.kf.setVisibility(4);
            return true;
        }
        if (this.Rct.iwK()) {
            Is();
            return true;
        }
        ((TextView) this.kf).setText(this.Rct.cHk());
        ((TextView) this.kf).setTextDirection(5);
        this.kf.setTextAlignment(this.Rct.Ofk());
        ((TextView) this.kf).setTextColor(this.Rct.Czi());
        ((TextView) this.kf).setTextSize(this.Rct.jK());
        if (this.Rct.ED()) {
            int iBwT = this.Rct.bwT();
            if (iBwT > 0) {
                ((TextView) this.kf).setLines(iBwT);
                ((TextView) this.kf).setEllipsize(TextUtils.TruncateAt.END);
            }
        } else {
            ((TextView) this.kf).setMaxLines(1);
            ((TextView) this.kf).setGravity(17);
            ((TextView) this.kf).setEllipsize(TextUtils.TruncateAt.END);
        }
        com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk = this.Db;
        if (ofk != null && ofk.LQ() != null) {
            if (com.bytedance.sdk.component.adexpress.gq.pFY() && gb() && (TextUtils.equals(this.Db.LQ().pFY(), "text_star") || TextUtils.equals(this.Db.LQ().pFY(), "score-count") || TextUtils.equals(this.Db.LQ().pFY(), "score-count-type-1") || TextUtils.equals(this.Db.LQ().pFY(), "score-count-type-2"))) {
                setVisibility(8);
                return true;
            }
            if (TextUtils.equals(this.Db.LQ().pFY(), "score-count") || TextUtils.equals(this.Db.LQ().pFY(), "score-count-type-2")) {
                try {
                    try {
                        i = Integer.parseInt(getText());
                    } catch (Exception unused) {
                    }
                } catch (NumberFormatException unused2) {
                    i = -1;
                }
                if (i < 0) {
                    if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
                        setVisibility(8);
                        return true;
                    }
                    this.kf.setVisibility(0);
                }
                if (TextUtils.equals(this.Db.LQ().pFY(), "score-count-type-2")) {
                    ((TextView) this.kf).setText(String.format(new DecimalFormat("(###,###,###)").format(i), Integer.valueOf(i)));
                    ((TextView) this.kf).setGravity(17);
                    return true;
                }
                gb((TextView) this.kf, i, getContext(), "tt_comment_num");
            } else if (TextUtils.equals(this.Db.LQ().pFY(), "text_star")) {
                try {
                    d = Double.parseDouble(getText());
                } catch (Exception unused3) {
                    d = -1.0d;
                }
                if (d < 0.0d || d > 5.0d) {
                    if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
                        setVisibility(8);
                        return true;
                    }
                    this.kf.setVisibility(0);
                }
                ((TextView) this.kf).setIncludeFontPadding(false);
                ((TextView) this.kf).setText(String.format("%.1f", Double.valueOf(d)));
            } else if (TextUtils.equals("privacy-detail", this.Db.LQ().pFY())) {
                ((TextView) this.kf).setText("Permission list | Privacy policy");
            } else if (TextUtils.equals(this.Db.LQ().pFY(), "development-name")) {
                ((TextView) this.kf).setText(com.bytedance.sdk.component.utils.bwT.gb(com.bytedance.sdk.component.adexpress.gq.gb(), "tt_text_privacy_development") + getText());
            } else if (TextUtils.equals(this.Db.LQ().pFY(), "app-version")) {
                ((TextView) this.kf).setText(com.bytedance.sdk.component.utils.bwT.gb(com.bytedance.sdk.component.adexpress.gq.gb(), "tt_text_privacy_app_version") + getText());
            } else {
                ((TextView) this.kf).setText(getText());
            }
            this.kf.setTextAlignment(this.Rct.Ofk());
            ((TextView) this.kf).setGravity(this.Rct.id());
            if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
                LQ();
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void Is() {
        if (this.kf instanceof com.bytedance.sdk.component.adexpress.cHk.gb) {
            String text = getText();
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(text);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.optString(i));
                }
            } catch (JSONException unused) {
                arrayList.add(text);
            }
            ((com.bytedance.sdk.component.adexpress.cHk.gb) this.kf).setMaxLines(1);
            ((com.bytedance.sdk.component.adexpress.cHk.gb) this.kf).setTextColor(this.Rct.Czi());
            ((com.bytedance.sdk.component.adexpress.cHk.gb) this.kf).setTextSize(this.Rct.jK());
            ((com.bytedance.sdk.component.adexpress.cHk.gb) this.kf).setAnimationText(arrayList);
            ((com.bytedance.sdk.component.adexpress.cHk.gb) this.kf).setAnimationType(this.Rct.Dy());
            ((com.bytedance.sdk.component.adexpress.cHk.gb) this.kf).setAnimationDuration(this.Rct.Lb() * 1000);
            ((com.bytedance.sdk.component.adexpress.cHk.gb) this.kf).gb();
        }
    }

    private void LQ() {
        int iGb;
        if (TextUtils.equals(this.Db.LQ().pFY(), ShareConstants.FEED_SOURCE_PARAM) || TextUtils.equals(this.Db.LQ().pFY(), "title") || TextUtils.equals(this.Db.LQ().pFY(), "text_star")) {
            int[] iArrPFY = com.bytedance.sdk.component.adexpress.dynamic.jK.Is.pFY(this.Rct.cHk(), this.Rct.jK(), true);
            int iGb2 = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), this.Rct.pFY());
            int iGb3 = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), this.Rct.ax());
            int iGb4 = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), this.Rct.gq());
            int iGb5 = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), this.Rct.gb());
            int iMin = Math.min(iGb2, iGb5);
            if (TextUtils.equals(this.Db.LQ().pFY(), ShareConstants.FEED_SOURCE_PARAM) && (iGb = ((this.Ofk - ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), this.Rct.jK()))) - iGb2) - iGb5) > 1 && iGb <= iMin * 2) {
                int i = iGb / 2;
                this.kf.setPadding(iGb3, iGb2 - i, iGb4, iGb5 - (iGb - i));
                return;
            }
            int i2 = (((iArrPFY[1] + iGb2) + iGb5) - this.Ofk) - 2;
            if (i2 <= 1) {
                return;
            }
            if (i2 <= iMin * 2) {
                int i3 = i2 / 2;
                this.kf.setPadding(iGb3, iGb2 - i3, iGb4, iGb5 - (i2 - i3));
            } else if (i2 > iGb2 + iGb5) {
                final int i4 = (i2 - iGb2) - iGb5;
                this.kf.setPadding(iGb3, 0, iGb4, 0);
                if (i4 <= ((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), 1.0f)) + 1) {
                    ((TextView) this.kf).setTextSize(this.Rct.jK() - 1.0f);
                } else if (i4 <= (((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), 1.0f)) + 1) * 2) {
                    ((TextView) this.kf).setTextSize(this.Rct.jK() - 2.0f);
                } else {
                    post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lw.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ViewGroup.LayoutParams layoutParams = lw.this.kf.getLayoutParams();
                                lw lwVar = lw.this;
                                layoutParams.height = lwVar.Ofk + i4;
                                lwVar.kf.setLayoutParams(layoutParams);
                                lw.this.kf.setTranslationY(-i4);
                                ((ViewGroup) lw.this.kf.getParent()).setClipChildren(false);
                                ((ViewGroup) lw.this.kf.getParent().getParent()).setClipChildren(false);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } else if (iGb2 > iGb5) {
                this.kf.setPadding(iGb3, iGb2 - (i2 - iMin), iGb4, iGb5 - iMin);
            } else {
                this.kf.setPadding(iGb3, iGb2 - iMin, iGb4, iGb5 - (i2 - iMin));
            }
        }
        if (TextUtils.equals(this.Db.LQ().pFY(), "fillButton")) {
            this.kf.setTextAlignment(2);
            ((TextView) this.kf).setGravity(17);
        }
    }

    public String getText() {
        String strCHk = this.Rct.cHk();
        if (TextUtils.isEmpty(strCHk)) {
            if (!com.bytedance.sdk.component.adexpress.gq.pFY() && TextUtils.equals(this.Db.LQ().pFY(), "text_star")) {
                strCHk = "5";
            }
            if (!com.bytedance.sdk.component.adexpress.gq.pFY() && TextUtils.equals(this.Db.LQ().pFY(), "score-count")) {
                strCHk = "6870";
            }
        }
        return (TextUtils.equals(this.Db.LQ().pFY(), "title") || TextUtils.equals(this.Db.LQ().pFY(), MediaTrack.ROLE_SUBTITLE)) ? strCHk.replace(IOUtils.LINE_SEPARATOR_UNIX, "") : strCHk;
    }

    public lw(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        this.Ofk += 6;
        if (this.Rct.iwK()) {
            com.bytedance.sdk.component.adexpress.cHk.gb gbVar = new com.bytedance.sdk.component.adexpress.cHk.gb(context, this.Rct.Czi(), this.Rct.jK(), 1, this.Rct.Ofk());
            this.kf = gbVar;
            gbVar.setMaxLines(1);
        } else {
            TextView textView = new TextView(context);
            this.kf = textView;
            textView.setIncludeFontPadding(false);
        }
        this.kf.setTag(Integer.valueOf(getClickArea()));
        addView(this.kf, getWidgetLayoutParams());
    }

    public void gb(TextView textView, int i, Context context, String str) {
        textView.setText("(" + String.format(com.bytedance.sdk.component.utils.bwT.gb(context, str), Integer.valueOf(i)) + ")");
        if (i == -1) {
            textView.setVisibility(8);
        }
    }
}
