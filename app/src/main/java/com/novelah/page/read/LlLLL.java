package com.novelah.page.read;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.novelah.App;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.ruite.ad.utils.ScreenUtils;
import java.util.List;
import l1.lLi1LL;

/* JADX INFO: renamed from: com.novelah.page.read.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class LlLLL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public View f28018I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Context f28019IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public StateListDrawable f28020ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public PopupWindow f28021ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f9317ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public View f28022Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public View f9319IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f9320IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f28024Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public int f28025LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public ColorStateList f9322Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public StateListDrawable f9324L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public I1I f9326iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public GradientDrawable f9328lIiI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f9331llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public List f9332lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public StateListDrawable f9334il;

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public boolean f9323L1l = false;

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public int f9333iILLl = ViewCompat.MEASURED_STATE_MASK;

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public int f9318IIi = -1;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public boolean f9338LLlI1 = false;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public boolean f9337 = false;

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public boolean f9327l1IIi1 = true;

    /* JADX INFO: renamed from: llI, reason: collision with root package name */
    public float f28028llI = m7911IL(0.0f);

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int f9330lIlii = -1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public int f28026iIi1 = -1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public float f28027iIlLiL = m7911IL(14.0f);

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public int f28017I11li1 = m7911IL(10.0f);

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int f9335lL = m7911IL(5.0f);

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public int f28016I11L = m7911IL(10.0f);

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public int f28029llliI = m7911IL(5.0f);

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public int f9336l = ViewCompat.MEASURED_STATE_MASK;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public int f93391 = -411601033;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public int f9325LlLLL = m7911IL(8.0f);

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public int f9329lIII = -1694498817;

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public int f28023LL1IL = m7911IL(0.5f);

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public int f9321L111 = m7911IL(16.0f);

    /* JADX INFO: renamed from: com.novelah.page.read.L丨lLLL$I1I */
    public interface I1I {
        void onPopupListClick(View view, int i, int i2);

        boolean showPopupList(View view, View view2, int i);
    }

    /* JADX INFO: renamed from: com.novelah.page.read.L丨lLLL$IL1Iii */
    public class IL1Iii extends Drawable {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ float f28030I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ int f28031IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ float f28032ILil;

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }

        public IL1Iii(int i, float f, float f2) {
            this.f28031IL1Iii = i;
            this.f28032ILil = f;
            this.f28030I1I = f2;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Path path = new Path();
            Paint paint = new Paint();
            paint.setColor(this.f28031IL1Iii);
            paint.setStyle(Paint.Style.FILL);
            if (LlLLL.this.f9338LLlI1) {
                path.moveTo(0.0f, this.f28030I1I);
                path.lineTo(this.f28032ILil, this.f28030I1I);
                path.lineTo(this.f28032ILil / 2.0f, 0.0f);
                path.close();
            } else {
                path.moveTo(0.0f, 0.0f);
                path.lineTo(this.f28032ILil, 0.0f);
                path.lineTo(this.f28032ILil / 2.0f, this.f28030I1I);
                path.close();
            }
            canvas.drawPath(path, paint);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return (int) this.f28030I1I;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return (int) this.f28032ILil;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int m7912IiL(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int m7914L11I(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredWidth();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m7916lIiI(int i, int i2) {
        this.f9322Ll1 = new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{i, i2});
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m7917llL1ii(View view, int i, float f, float f2, List list, I1I i1i, boolean z) {
        this.f9323L1l = true;
        this.f28018I1I = view;
        this.f9320IiL = i;
        this.f9332lLi1LL = list;
        this.f9326iILLL1 = i1i;
        this.f28021ILil = null;
        this.f9319IL = view;
        if (i1i == null || i1i.showPopupList(view, view, i)) {
            this.f28018I1I.getLocationOnScreen(new int[2]);
            if (this.f9337) {
                if (z) {
                    this.f9338LLlI1 = true;
                    LlLI1(this.f28018I1I.getWidth() / 2, f2);
                    return;
                } else {
                    this.f9338LLlI1 = false;
                    LlLI1(this.f28018I1I.getWidth() / 2, f2 - r2[1]);
                    return;
                }
            }
            if (this.f28028llI > f2) {
                this.f9338LLlI1 = true;
                LlLI1(this.f28018I1I.getWidth() / 2.0f, this.f28018I1I.getHeight());
            } else {
                this.f9338LLlI1 = false;
                LlLI1(this.f28018I1I.getWidth() / 2.0f, 0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m7919il() {
        PopupWindow popupWindow;
        this.f9323L1l = false;
        Context context = this.f28019IL1Iii;
        if (((context instanceof Activity) && ((Activity) context).isFinishing()) || (popupWindow = this.f28021ILil) == null || !popupWindow.isShowing()) {
            return;
        }
        this.f28021ILil.dismiss();
    }

    /* JADX INFO: renamed from: com.novelah.page.read.L丨lLLL$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f28033IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f28034ILil;

        public ILil(String str, int i) {
            this.f28033IL1Iii = str;
            this.f28034ILil = i;
        }
    }

    public final /* synthetic */ void ILL(int i, View view) {
        I1I i1i = this.f9326iILLL1;
        if (i1i != null) {
            i1i.onPopupListClick(this.f9319IL, this.f9320IiL, i);
            m7919il();
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m7910ILl(boolean z) {
        this.f9327l1IIi1 = z;
    }

    public View Ilil(Context context) {
        return m7915iILLL1(context, m7911IL(16.0f), m7911IL(8.0f), this.f9333iILLl);
    }

    public void Lil(boolean z) {
        this.f9337 = z;
    }

    public final void LlLI1(float f, float f2) {
        Context context = this.f28019IL1Iii;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        if (this.f28021ILil == null) {
            LinearLayout linearLayout = new LinearLayout(this.f28019IL1Iii);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            linearLayout.setOrientation(1);
            LinearLayout linearLayout2 = new LinearLayout(this.f28019IL1Iii);
            linearLayout2.setPadding(ScreenUtils.dip2px(App.instance, 5.0f), ScreenUtils.dip2px(App.instance, 5.0f), m7911IL(5.0f), m7911IL(5.0f));
            linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            linearLayout2.setOrientation(0);
            linearLayout2.setBackgroundDrawable(this.f9328lIiI);
            View view = this.f28022Ilil;
            if (view != null) {
                LinearLayout.LayoutParams layoutParams = view.getLayoutParams() == null ? new LinearLayout.LayoutParams(-2, -2) : (LinearLayout.LayoutParams) this.f28022Ilil.getLayoutParams();
                layoutParams.gravity = 17;
                this.f28022Ilil.setLayoutParams(layoutParams);
                ViewParent parent = this.f28022Ilil.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(this.f28022Ilil);
                }
                if (this.f9338LLlI1) {
                    linearLayout.addView(this.f28022Ilil);
                    linearLayout.addView(linearLayout2);
                } else {
                    linearLayout.addView(linearLayout2);
                    linearLayout.addView(this.f28022Ilil);
                }
            }
            for (final int i = 0; i < this.f9332lLi1LL.size(); i++) {
                LinearLayout linearLayout3 = (LinearLayout) LayoutInflater.from(this.f28019IL1Iii).inflate(R$layout.item_long_press, (ViewGroup) null);
                ((ImageView) linearLayout3.findViewById(R$id.iv_bg)).setImageResource(((ILil) this.f9332lLi1LL.get(i)).f28034ILil);
                TextView textView = (TextView) linearLayout3.findViewById(R$id.tv_desc);
                lLi1LL.m12779lLi1LL(textView, this.f9318IIi);
                textView.setPadding(this.f28017I11li1, this.f9335lL, this.f28016I11L, this.f28029llliI);
                linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.丨丨丨1丨
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        this.f9655ill.ILL(i, view2);
                    }
                });
                textView.setText(((ILil) this.f9332lLi1LL.get(i)).f28033IL1Iii);
                linearLayout2.addView(linearLayout3);
            }
            if (this.f28025LlLI1 == 0) {
                this.f28025LlLI1 = m7914L11I(linearLayout2);
            }
            View view2 = this.f28022Ilil;
            if (view2 != null && this.f9317ILl == 0) {
                if (view2.getLayoutParams().width > 0) {
                    this.f9317ILl = this.f28022Ilil.getLayoutParams().width;
                } else {
                    this.f9317ILl = m7914L11I(this.f28022Ilil);
                }
            }
            View view3 = this.f28022Ilil;
            if (view3 != null && this.f28024Lil == 0) {
                if (view3.getLayoutParams().height > 0) {
                    this.f28024Lil = this.f28022Ilil.getLayoutParams().height;
                } else {
                    this.f28024Lil = m7912IiL(this.f28022Ilil);
                }
            }
            if (this.f9331llL1ii == 0) {
                this.f9331llL1ii = m7912IiL(linearLayout2) + this.f28024Lil;
            }
            PopupWindow popupWindow = new PopupWindow((View) linearLayout, this.f28025LlLI1, this.f9331llL1ii, true);
            this.f28021ILil = popupWindow;
            popupWindow.setTouchable(true);
            this.f28021ILil.setFocusable(this.f9327l1IIi1);
            this.f28021ILil.setBackgroundDrawable(new BitmapDrawable());
        }
        int[] iArr = new int[2];
        this.f28018I1I.getLocationOnScreen(iArr);
        if (this.f28022Ilil != null) {
            int i2 = this.f9317ILl;
            int i3 = this.f9325LlLLL;
            int i4 = this.f28025LlLI1;
            float f3 = ((i2 / 2.0f) + i3) - (i4 / 2.0f);
            float f4 = ((i4 / 2.0f) - (i2 / 2.0f)) - i3;
            float f5 = this.f28019IL1Iii.getResources().getDisplayMetrics().widthPixels;
            int i5 = iArr[0];
            float f6 = i5 + f;
            int i6 = this.f28025LlLI1;
            if (f6 < i6 / 2.0f) {
                this.f28022Ilil.setTranslationX(Math.max((i5 + f) - (i6 / 2.0f), f3));
            } else if (i5 + f + (i6 / 2.0f) > f5) {
                this.f28022Ilil.setTranslationX(Math.min(((i5 + f) + (i6 / 2.0f)) - f5, f4));
            } else {
                this.f28022Ilil.setTranslationX(0.0f);
            }
        }
        if (this.f28021ILil.isShowing()) {
            return;
        }
        this.f28021ILil.showAtLocation(this.f28018I1I, 0, (int) (((iArr[0] + f) - (this.f28025LlLI1 / 2.0f)) + 0.5f), (int) ((this.f9338LLlI1 ? iArr[1] + f2 : (iArr[1] + f2) - this.f9331llL1ii) + 0.5f));
        I1I(!ReadSettingUtil.INSTANCE.isDay());
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m7913Ll1() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.f93391);
        int i = this.f9325LlLLL;
        gradientDrawable.setCornerRadii(new float[]{i, i, 0.0f, 0.0f, 0.0f, 0.0f, i, i});
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(0);
        int i2 = this.f9325LlLLL;
        gradientDrawable2.setCornerRadii(new float[]{i2, i2, 0.0f, 0.0f, 0.0f, 0.0f, i2, i2});
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f9324L11I = stateListDrawable;
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable);
        this.f9324L11I.addState(new int[0], gradientDrawable2);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(this.f93391);
        int i3 = this.f9325LlLLL;
        gradientDrawable3.setCornerRadii(new float[]{0.0f, 0.0f, i3, i3, i3, i3, 0.0f, 0.0f});
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setColor(0);
        int i4 = this.f9325LlLLL;
        gradientDrawable4.setCornerRadii(new float[]{0.0f, 0.0f, i4, i4, i4, i4, 0.0f, 0.0f});
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        this.f9334il = stateListDrawable2;
        stateListDrawable2.addState(new int[]{R.attr.state_pressed}, gradientDrawable3);
        this.f9334il.addState(new int[0], gradientDrawable4);
        GradientDrawable gradientDrawable5 = new GradientDrawable();
        gradientDrawable5.setColor(this.f93391);
        gradientDrawable5.setCornerRadius(this.f9325LlLLL);
        GradientDrawable gradientDrawable6 = new GradientDrawable();
        gradientDrawable6.setColor(0);
        gradientDrawable6.setCornerRadius(this.f9325LlLLL);
        StateListDrawable stateListDrawable3 = new StateListDrawable();
        this.f28020ILL = stateListDrawable3;
        stateListDrawable3.addState(new int[]{R.attr.state_pressed}, gradientDrawable5);
        this.f28020ILL.addState(new int[0], gradientDrawable6);
        GradientDrawable gradientDrawable7 = new GradientDrawable();
        this.f9328lIiI = gradientDrawable7;
        gradientDrawable7.setColor(this.f9336l);
        this.f9328lIiI.setCornerRadius(this.f9325LlLLL);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public View m7915iILLL1(Context context, float f, float f2, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(new IL1Iii(i, f, f2));
        return imageView;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Resources m7918lLi1LL() {
        Context context = this.f28019IL1Iii;
        return context == null ? Resources.getSystem() : context.getResources();
    }

    public LlLLL(Context context) {
        this.f28019IL1Iii = context;
        this.f28022Ilil = Ilil(this.f28019IL1Iii);
        m7913Ll1();
        m7916lIiI(this.f28026iIi1, this.f9330lIlii);
        I1I(true ^ ReadSettingUtil.INSTANCE.isDay());
    }

    public void I1I(boolean z) {
        if (z) {
            this.f9333iILLl = -13092808;
            GradientDrawable gradientDrawable = this.f9328lIiI;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(-13092808);
            }
            this.f9318IIi = -4079167;
            m7913Ll1();
            m7916lIiI(-4079167, -4079167);
        } else {
            this.f9333iILLl = ViewCompat.MEASURED_STATE_MASK;
            GradientDrawable gradientDrawable2 = this.f9328lIiI;
            if (gradientDrawable2 != null) {
                gradientDrawable2.setColor(ViewCompat.MEASURED_STATE_MASK);
            }
            this.f9318IIi = -1;
            m7913Ll1();
            m7916lIiI(-4079167, -1);
        }
        this.f28022Ilil = Ilil(this.f28019IL1Iii);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m7911IL(float f) {
        return (int) TypedValue.applyDimension(1, f, m7918lLi1LL().getDisplayMetrics());
    }
}
