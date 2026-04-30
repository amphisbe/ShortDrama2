package com.bytedance.adsdk.pFY.ax.ax;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.adsdk.pFY.CJb;
import com.bytedance.adsdk.pFY.LQ;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax extends gq {
    private final List<TextView> Is;
    private final List<String> LQ;
    private LinearLayout Ofk;
    private String Rct;
    private final LinearLayout.LayoutParams id;

    private void gb(TextView textView, LQ.gb gbVar, String str) {
        if (TextUtils.isEmpty(str)) {
            textView.setText("");
        } else {
            textView.setText(str);
        }
        if (!TextUtils.isEmpty(gbVar.ax)) {
            textView.setTextColor(Color.parseColor(gbVar.ax));
        }
        if (!TextUtils.isEmpty(gbVar.gq)) {
            textView.setBackgroundColor(Color.parseColor(gbVar.gq));
        }
        textView.setGravity(17);
        textView.setTextSize(gbVar.jK);
    }

    private void pFY(String str) {
        if (TextUtils.isEmpty(str)) {
            this.Ofk.setGravity(17);
            return;
        }
        str.getClass();
        if (str.equals("left")) {
            this.Ofk.setGravity(3);
        } else if (str.equals("right")) {
            this.Ofk.setGravity(5);
        } else {
            this.Ofk.setGravity(17);
        }
    }

    private List<String> Rct() {
        com.bytedance.adsdk.pFY.id idVar;
        CJb cJbWm;
        List<LQ.gb> listAx;
        if (((gq) this).Czi == null || (idVar = this.pFY) == null || (cJbWm = idVar.Wm()) == null) {
            return null;
        }
        String strGq = ((gq) this).Czi.gq();
        if ((!TextUtils.isEmpty(strGq) || !TextUtils.isEmpty(this.Rct)) && (listAx = ((gq) this).Czi.ax()) != null) {
            String strGb = this.Rct;
            if (TextUtils.isEmpty(strGb)) {
                strGb = cJbWm.gb(strGq);
            }
            if (!TextUtils.isEmpty(strGb)) {
                int length = strGb.length();
                this.LQ.clear();
                for (int i = 0; i < listAx.size(); i++) {
                    LQ.gb gbVar = listAx.get(i);
                    int iMax = gbVar.gb;
                    int iMax2 = gbVar.pFY;
                    if (iMax < 0) {
                        iMax = Math.max(iMax + length, 0);
                    }
                    if (iMax2 < 0) {
                        iMax2 = Math.max(iMax2 + length, 0);
                    }
                    if (iMax + iMax2 > length) {
                        this.LQ.add("");
                    } else {
                        if (listAx.size() == 1 && iMax == 0 && iMax2 == 0) {
                            iMax2 = length;
                        }
                        this.LQ.add(strGb.substring(iMax, iMax2 + iMax));
                    }
                }
                return this.LQ;
            }
        }
        return null;
    }

    private void ax(float f) {
        List<LQ.gb> listAx;
        com.bytedance.adsdk.pFY.LQ lq = ((gq) this).Czi;
        if (lq == null || (listAx = lq.ax()) == null || listAx.size() <= 0) {
            return;
        }
        this.Ofk.setOrientation(0);
        this.Ofk.setGravity(17);
        if (this.Ofk.getChildCount() <= 0) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.Ofk.getChildAt(0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(80);
        this.Ofk.removeAllViews();
        if (linearLayout.getChildCount() != listAx.size()) {
            return;
        }
        List<String> listRct = Rct();
        this.Is.clear();
        int i = 0;
        while (i < listAx.size()) {
            LQ.gb gbVar = listAx.get(i);
            TextView textView = (TextView) linearLayout.getChildAt(i);
            this.Is.add(textView);
            gb(textView, gbVar, (listRct == null || i >= listRct.size()) ? "" : listRct.get(i));
            i++;
        }
        linearLayout.removeAllViews();
        for (int i2 = 0; i2 < listAx.size(); i2++) {
            LQ.gb gbVar2 = listAx.get(i2);
            TextView textView2 = this.Is.get(i2);
            textView2.setAlpha(f);
            linearLayout.setAlpha(f);
            int i3 = gbVar2.cHk;
            if (i3 != 0) {
                this.id.bottomMargin = (int) (i3 * com.bytedance.adsdk.pFY.cHk.cHk.gb());
                linearLayout.addView(textView2, this.id);
            } else {
                linearLayout.addView(textView2);
            }
        }
        this.Ofk.setAlpha(f);
        this.Ofk.addView(linearLayout);
        float fGb = com.bytedance.adsdk.pFY.cHk.cHk.gb();
        gb(this.Ofk, (int) (((gq) this).Czi.gb() * fGb), (int) (((gq) this).Czi.pFY() * fGb));
    }

    public ax(com.bytedance.adsdk.pFY.id idVar, jK jKVar, Context context) {
        List<LQ.gb> listAx;
        String str;
        super(idVar, jKVar);
        this.id = new LinearLayout.LayoutParams(-2, -2);
        this.LQ = new ArrayList();
        this.Is = new ArrayList();
        com.bytedance.adsdk.pFY.LQ lq = ((gq) this).Czi;
        if (lq != null && (listAx = lq.ax()) != null && listAx.size() > 0) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.Ofk = linearLayout;
            linearLayout.setOrientation(0);
            pFY(listAx.get(0).Czi);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(80);
            this.Ofk.addView(linearLayout2);
            List<String> listRct = Rct();
            for (int i = 0; i < listAx.size(); i++) {
                LQ.gb gbVar = listAx.get(i);
                TextView textView = new TextView(context);
                if (listRct != null && i < listRct.size()) {
                    str = listRct.get(i);
                } else {
                    str = "";
                }
                gb(textView, gbVar, str);
                int i2 = gbVar.cHk;
                if (i2 != 0) {
                    this.id.bottomMargin = (int) (i2 * com.bytedance.adsdk.pFY.cHk.cHk.gb());
                    linearLayout2.addView(textView, this.id);
                } else {
                    linearLayout2.addView(textView);
                }
            }
            float fGb = com.bytedance.adsdk.pFY.cHk.cHk.gb();
            gb(this.Ofk, (int) (((gq) this).Czi.gb() * fGb), (int) (((gq) this).Czi.pFY() * fGb));
        }
    }

    @Override // com.bytedance.adsdk.pFY.ax.ax.gq, com.bytedance.adsdk.pFY.ax.ax.gb
    public void pFY(Canvas canvas, Matrix matrix, int i) {
        if (this.Ofk != null) {
            canvas.save();
            canvas.concat(matrix);
            gb(i);
            ax(cHk());
            this.Ofk.draw(canvas);
            canvas.restore();
            return;
        }
        super.pFY(canvas, matrix, i);
    }

    private static void gb(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void gb(String str) {
        this.Rct = str;
    }
}
