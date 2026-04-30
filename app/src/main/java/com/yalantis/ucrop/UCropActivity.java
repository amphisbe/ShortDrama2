package com.yalantis.ucrop;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.transition.AutoTransition;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.TransformImageView;
import com.yalantis.ucrop.view.UCropView;
import com.yalantis.ucrop.view.widget.AspectRatioTextView;
import com.yalantis.ucrop.view.widget.HorizontalProgressWheelView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p112iilIl.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class UCropActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public static final Bitmap.CompressFormat f29351LL = Bitmap.CompressFormat.JPEG;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public ViewGroup f29352I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public TextView f29353I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f14288I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f14289IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f14290ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public ViewGroup f14291I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f14292L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public ViewGroup f29354L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public UCropView f14293LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f29356LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f14294LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public OverlayView f14295LlLiLL;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public GestureCropImageView f29360iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f14296iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public boolean f29361iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public ViewGroup f14298iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public ViewGroup f14299iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean f14300ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public View f29362ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f14301ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public TextView f29363l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public Transition f14302lIIiIlL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f14303lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f14304li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public ViewGroup f14305i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f14307;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f29359i1 = true;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public List f29364lL = new ArrayList();

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public Bitmap.CompressFormat f14306i11LL = f29351LL;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public int f14297iIl1il = 90;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public int[] f29355LI11 = {1, 2, 3};

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public TransformImageView.I1I f29357LiL1 = new IL1Iii();

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public final View.OnClickListener f29358Liil1L1l = new IiL();

    public class I1I implements HorizontalProgressWheelView.IL1Iii {
        public I1I() {
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.IL1Iii
        public void I1I(float f, float f2) {
            UCropActivity.this.f29360iI.m9258lL(f / 42.0f);
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.IL1Iii
        public void IL1Iii() {
            UCropActivity.this.f29360iI.llliI();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.IL1Iii
        public void ILil() {
            UCropActivity.this.f29360iI.m9256lIlii();
        }
    }

    public class IL1Iii implements TransformImageView.I1I {
        public IL1Iii() {
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.I1I
        public void I1I(float f) {
            UCropActivity.this.m9203L1l(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.I1I
        public void IL1Iii() {
            UCropActivity.this.f14293LIl.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropActivity.this.f29362ill1LI1l.setClickable(false);
            if (UCropActivity.this.getIntent().getBooleanExtra("com.yalantis.ucrop.ForbidCropGifWebp", false)) {
                String strM10545lLi1LL = p112iilIl.iILLL1.m10545lLi1LL(UCropActivity.this, (Uri) UCropActivity.this.getIntent().getParcelableExtra("com.yalantis.ucrop.InputUri"));
                if (p112iilIl.iILLL1.m10542lIiI(strM10545lLi1LL) || p112iilIl.iILLL1.iIlLiL(strM10545lLi1LL)) {
                    UCropActivity.this.f29362ill1LI1l.setClickable(true);
                }
            }
            UCropActivity.this.f29359i1 = false;
            UCropActivity.this.supportInvalidateOptionsMenu();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.I1I
        public void ILil(Exception exc) {
            UCropActivity.this.llI(exc);
            UCropActivity.this.finish();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.I1I
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void mo9216IL(float f) {
            UCropActivity.this.LL1IL(f);
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.f29360iI.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).m9282lLi1LL(view.isSelected()));
            UCropActivity.this.f29360iI.llliI();
            if (view.isSelected()) {
                return;
            }
            for (ViewGroup viewGroup : UCropActivity.this.f29364lL) {
                viewGroup.setSelected(viewGroup == view);
            }
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$I丨L, reason: invalid class name */
    public class IL implements View.OnClickListener {
        public IL() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.m92141();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$I丨iL, reason: invalid class name */
    public class IiL implements View.OnClickListener {
        public IiL() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropActivity.this.m9201LIll(view.getId());
            }
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements iLLlI.IL1Iii {
        public L11I() {
        }

        @Override // iLLlI.IL1Iii
        public void IL1Iii(Uri uri, int i, int i2, int i3, int i4) {
            UCropActivity uCropActivity = UCropActivity.this;
            uCropActivity.m9206l1IIi1(uri, uCropActivity.f29360iI.getTargetAspectRatio(), i, i2, i3, i4);
            UCropActivity.this.finish();
        }

        @Override // iLLlI.IL1Iii
        public void ILil(Throwable th) {
            UCropActivity.this.llI(th);
            UCropActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements HorizontalProgressWheelView.IL1Iii {
        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.IL1Iii
        public void I1I(float f, float f2) {
            if (f > 0.0f) {
                UCropActivity.this.f29360iI.m9253LlLLL(UCropActivity.this.f29360iI.getCurrentScale() + (f * ((UCropActivity.this.f29360iI.getMaxScale() - UCropActivity.this.f29360iI.getMinScale()) / 15000.0f)));
            } else {
                UCropActivity.this.f29360iI.LL1IL(UCropActivity.this.f29360iI.getCurrentScale() + (f * ((UCropActivity.this.f29360iI.getMaxScale() - UCropActivity.this.f29360iI.getMinScale()) / 15000.0f)));
            }
        }

        public iILLL1() {
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.IL1Iii
        public void IL1Iii() {
            UCropActivity.this.f29360iI.llliI();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.IL1Iii
        public void ILil() {
            UCropActivity.this.f29360iI.m9256lIlii();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements View.OnClickListener {
        public lLi1LL() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.m9204LlLLL(90);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.ucrop_menu_activity, menu);
        MenuItem menuItemFindItem = menu.findItem(R$id.menu_loader);
        Drawable icon = menuItemFindItem.getIcon();
        if (icon != null) {
            try {
                icon.mutate();
                icon.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(this.f29356LLL, BlendModeCompat.SRC_ATOP));
                menuItemFindItem.setIcon(icon);
            } catch (IllegalStateException e) {
                String.format("%s - %s", e.getMessage(), getString(R$string.ucrop_mutate_exception_hint));
            }
            ((Animatable) menuItemFindItem.getIcon()).start();
        }
        MenuItem menuItemFindItem2 = menu.findItem(R$id.menu_crop);
        Drawable drawable = ContextCompat.getDrawable(this, this.f14290ILLIi);
        if (drawable != null) {
            drawable.mutate();
            drawable.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(this.f29356LLL, BlendModeCompat.SRC_ATOP));
            menuItemFindItem2.setIcon(drawable);
        }
        return true;
    }

    static {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
    }

    public final void I11li1(int i) {
        TransitionManager.beginDelayedTransition((ViewGroup) findViewById(R$id.ucrop_photobox), this.f14302lIIiIlL);
        this.f14298iILilI.findViewById(R$id.text_view_scale).setVisibility(i == R$id.state_scale ? 0 : 8);
        this.f14291I.findViewById(R$id.text_view_crop).setVisibility(i == R$id.state_aspect_ratio ? 0 : 8);
        this.f14299iiIIi11.findViewById(R$id.text_view_rotate).setVisibility(i == R$id.state_rotate ? 0 : 8);
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m9197IIiI() {
        ImageView imageView = (ImageView) findViewById(R$id.image_view_state_scale);
        ImageView imageView2 = (ImageView) findViewById(R$id.image_view_state_rotate);
        ImageView imageView3 = (ImageView) findViewById(R$id.image_view_state_aspect_ratio);
        imageView.setImageDrawable(new ILL(imageView.getDrawable(), this.f14303lliiI1));
        imageView2.setImageDrawable(new ILL(imageView2.getDrawable(), this.f14303lliiI1));
        imageView3.setImageDrawable(new ILL(imageView3.getDrawable(), this.f14303lliiI1));
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m9199L11() {
        this.f29363l1Lll = (TextView) findViewById(R$id.text_view_rotate);
        int i = R$id.rotate_scroll_wheel;
        ((HorizontalProgressWheelView) findViewById(i)).setScrollingListener(new I1I());
        ((HorizontalProgressWheelView) findViewById(i)).setMiddleLineColor(this.f14303lliiI1);
        findViewById(R$id.wrapper_reset_rotate).setOnClickListener(new IL());
        findViewById(R$id.wrapper_rotate_by_angle).setOnClickListener(new lLi1LL());
        m9200L111(this.f14303lliiI1);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m9200L111(int i) {
        TextView textView = this.f29363l1Lll;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m9201LIll(int i) {
        if (this.f29361iIilII1) {
            ViewGroup viewGroup = this.f14291I;
            int i2 = R$id.state_aspect_ratio;
            viewGroup.setSelected(i == i2);
            ViewGroup viewGroup2 = this.f14299iiIIi11;
            int i3 = R$id.state_rotate;
            viewGroup2.setSelected(i == i3);
            ViewGroup viewGroup3 = this.f14298iILilI;
            int i4 = R$id.state_scale;
            viewGroup3.setSelected(i == i4);
            this.f29352I1.setVisibility(i == i2 ? 0 : 8);
            this.f14305i11i.setVisibility(i == i3 ? 0 : 8);
            this.f29354L1iI1.setVisibility(i == i4 ? 0 : 8);
            I11li1(i);
            if (i == i4) {
                m9207lIII(0);
            } else if (i == i3) {
                m9207lIII(1);
            } else {
                m9207lIII(2);
            }
        }
    }

    public final void LL1IL(float f) {
        TextView textView = this.f29363l1Lll;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f)));
        }
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final void m9202LlIl() {
        this.f29353I1IILIIL = (TextView) findViewById(R$id.text_view_scale);
        int i = R$id.scale_scroll_wheel;
        ((HorizontalProgressWheelView) findViewById(i)).setScrollingListener(new iILLL1());
        ((HorizontalProgressWheelView) findViewById(i)).setMiddleLineColor(this.f14303lliiI1);
        m9209iILLl(this.f14303lliiI1);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m9203L1l(float f) {
        TextView textView = this.f29353I1IILIIL;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f * 100.0f))));
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m9204LlLLL(int i) {
        this.f29360iI.m9258lL(i);
        this.f29360iI.llliI();
    }

    public final void iIlLiL() {
        if (this.f29362ill1LI1l == null) {
            this.f29362ill1LI1l = new View(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(3, R$id.toolbar);
            this.f29362ill1LI1l.setLayoutParams(layoutParams);
            this.f29362ill1LI1l.setClickable(true);
        }
        ((RelativeLayout) findViewById(R$id.ucrop_photobox)).addView(this.f29362ill1LI1l);
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final void m9205ill() {
        m9198IIi(this.f14289IIiI);
        Toolbar toolbar = (Toolbar) findViewById(R$id.toolbar);
        toolbar.setBackgroundColor(this.f14294LlIl);
        toolbar.setTitleTextColor(this.f29356LLL);
        TextView textView = (TextView) toolbar.findViewById(R$id.toolbar_title);
        textView.setTextColor(this.f29356LLL);
        textView.setText(this.f14301ill);
        textView.setTextSize(this.f14307);
        Drawable drawableMutate = AppCompatResources.getDrawable(this, this.f14288I1L11L).mutate();
        drawableMutate.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(this.f29356LLL, BlendModeCompat.SRC_ATOP));
        toolbar.setNavigationIcon(drawableMutate);
        setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayShowTitleEnabled(false);
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m9207lIII(int i) {
        GestureCropImageView gestureCropImageView = this.f29360iI;
        int i2 = this.f29355LI11[i];
        gestureCropImageView.setScaleEnabled(i2 == 3 || i2 == 1);
        GestureCropImageView gestureCropImageView2 = this.f29360iI;
        int i3 = this.f29355LI11[i];
        gestureCropImageView2.setRotateEnabled(i3 == 3 || i3 == 2);
        this.f29360iI.setGestureEnabled(getIntent().getBooleanExtra("com.yalantis.ucrop.isDragImages", true));
    }

    public void llI(Throwable th) {
        setResult(96, new Intent().putExtra("com.yalantis.ucrop.Error", th));
    }

    public final void llliI() {
        UCropView uCropView = (UCropView) findViewById(R$id.ucrop);
        this.f14293LIl = uCropView;
        this.f29360iI = uCropView.getCropImageView();
        this.f14295LlLiLL = this.f14293LIl.getOverlayView();
        this.f29360iI.setTransformImageListener(this.f29357LiL1);
        ((ImageView) findViewById(R$id.image_view_logo)).setColorFilter(this.f14304li11, PorterDuff.Mode.SRC_ATOP);
        int i = R$id.ucrop_frame;
        findViewById(i).setBackgroundColor(this.f14296iI1iI);
        if (this.f29361iIilII1) {
            return;
        }
        ((RelativeLayout.LayoutParams) findViewById(i).getLayoutParams()).bottomMargin = 0;
        findViewById(i).requestLayout();
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final void m9208lliiI1(Intent intent) {
        this.f14300ili11 = intent.getBooleanExtra("com.yalantis.ucrop.ForbidCropGifWebp", false);
        this.f14289IIiI = intent.getIntExtra("com.yalantis.ucrop.StatusBarColor", ContextCompat.getColor(this, R$color.ucrop_color_statusbar));
        this.f14294LlIl = intent.getIntExtra("com.yalantis.ucrop.ToolbarColor", ContextCompat.getColor(this, R$color.ucrop_color_toolbar));
        this.f14303lliiI1 = intent.getIntExtra("com.yalantis.ucrop.UcropColorControlsWidgetActive", ContextCompat.getColor(this, R$color.ucrop_color_active_controls_color));
        this.f29356LLL = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarWidgetColor", ContextCompat.getColor(this, R$color.ucrop_color_toolbar_widget));
        this.f14288I1L11L = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCancelDrawable", R$drawable.ucrop_ic_cross);
        this.f14290ILLIi = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCropDrawable", R$drawable.ucrop_ic_done);
        this.f14301ill = intent.getStringExtra("com.yalantis.ucrop.UcropToolbarTitleText");
        this.f14307 = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarTitleTextSize", 18);
        String string = this.f14301ill;
        if (string == null) {
            string = getResources().getString(R$string.ucrop_label_edit_photo);
        }
        this.f14301ill = string;
        this.f14304li11 = intent.getIntExtra("com.yalantis.ucrop.UcropLogoColor", ContextCompat.getColor(this, R$color.ucrop_color_default_logo));
        this.f29361iIilII1 = !intent.getBooleanExtra("com.yalantis.ucrop.HideBottomControls", false);
        this.f14296iI1iI = intent.getIntExtra("com.yalantis.ucrop.UcropRootViewBackgroundColor", ContextCompat.getColor(this, R$color.ucrop_color_crop_background));
        m9205ill();
        llliI();
        if (this.f29361iIilII1) {
            ViewGroup viewGroup = (ViewGroup) ((ViewGroup) findViewById(R$id.ucrop_photobox)).findViewById(R$id.controls_wrapper);
            viewGroup.setVisibility(0);
            LayoutInflater.from(this).inflate(R$layout.ucrop_controls, viewGroup, true);
            AutoTransition autoTransition = new AutoTransition();
            this.f14302lIIiIlL = autoTransition;
            autoTransition.setDuration(50L);
            ViewGroup viewGroup2 = (ViewGroup) findViewById(R$id.state_aspect_ratio);
            this.f14291I = viewGroup2;
            viewGroup2.setOnClickListener(this.f29358Liil1L1l);
            ViewGroup viewGroup3 = (ViewGroup) findViewById(R$id.state_rotate);
            this.f14299iiIIi11 = viewGroup3;
            viewGroup3.setOnClickListener(this.f29358Liil1L1l);
            ViewGroup viewGroup4 = (ViewGroup) findViewById(R$id.state_scale);
            this.f14298iILilI = viewGroup4;
            viewGroup4.setOnClickListener(this.f29358Liil1L1l);
            this.f29352I1 = (ViewGroup) findViewById(R$id.layout_aspect_ratio);
            this.f14305i11i = (ViewGroup) findViewById(R$id.layout_rotate_wheel);
            this.f29354L1iI1 = (ViewGroup) findViewById(R$id.layout_scale_wheel);
            m9215(intent);
            m9199L11();
            m9202LlIl();
            m9197IIiI();
        }
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(R$id.menu_crop).setVisible(!this.f29359i1);
        menu.findItem(R$id.menu_loader).setVisible(this.f29359i1);
        return super.onPrepareOptionsMenu(menu);
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final void m9209iILLl(int i) {
        TextView textView = this.f29353I1IILIIL;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m9210lL() {
        this.f29362ill1LI1l.setClickable(true);
        this.f29359i1 = true;
        supportInvalidateOptionsMenu();
        this.f29360iI.iIi1(this.f14306i11LL, this.f14297iIl1il, new L11I());
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m9211l(Intent intent) {
        String stringExtra = intent.getStringExtra("com.yalantis.ucrop.CompressionFormatName");
        Bitmap.CompressFormat compressFormatValueOf = !TextUtils.isEmpty(stringExtra) ? Bitmap.CompressFormat.valueOf(stringExtra) : null;
        if (compressFormatValueOf == null) {
            compressFormatValueOf = f29351LL;
        }
        this.f14306i11LL = compressFormatValueOf;
        this.f14297iIl1il = intent.getIntExtra("com.yalantis.ucrop.CompressionQuality", 90);
        int[] intArrayExtra = intent.getIntArrayExtra("com.yalantis.ucrop.AllowedGestures");
        if (intArrayExtra != null && intArrayExtra.length == 3) {
            this.f29355LI11 = intArrayExtra;
        }
        this.f14292L11 = intent.getBooleanExtra("com.yalantis.ucrop.CustomLoaderCropBitmap", false);
        this.f29360iI.setMaxBitmapSize(intent.getIntExtra("com.yalantis.ucrop.MaxBitmapSize", 0));
        this.f29360iI.setMaxScaleMultiplier(intent.getFloatExtra("com.yalantis.ucrop.MaxScaleMultiplier", 10.0f));
        this.f29360iI.setImageToWrapCropBoundsAnimDuration(intent.getIntExtra("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", 500));
        this.f14295LlLiLL.setFreestyleCropEnabled(intent.getBooleanExtra("com.yalantis.ucrop.FreeStyleCrop", false));
        this.f14295LlLiLL.setDragSmoothToCenter(intent.getBooleanExtra("com.yalantis.ucrop.DragSmoothToCenter", false));
        OverlayView overlayView = this.f14295LlLiLL;
        Resources resources = getResources();
        int i = R$color.ucrop_color_default_dimmed;
        overlayView.setDimmedColor(intent.getIntExtra("com.yalantis.ucrop.DimmedLayerColor", resources.getColor(i)));
        this.f14295LlLiLL.setCircleStrokeColor(intent.getIntExtra("com.yalantis.ucrop.CircleStrokeColor", getResources().getColor(i)));
        this.f14295LlLiLL.setCircleDimmedLayer(intent.getBooleanExtra("com.yalantis.ucrop.CircleDimmedLayer", false));
        this.f14295LlLiLL.setShowCropFrame(intent.getBooleanExtra("com.yalantis.ucrop.ShowCropFrame", true));
        this.f14295LlLiLL.setCropFrameColor(intent.getIntExtra("com.yalantis.ucrop.CropFrameColor", getResources().getColor(R$color.ucrop_color_default_crop_frame)));
        this.f14295LlLiLL.setCropFrameStrokeWidth(intent.getIntExtra("com.yalantis.ucrop.CropFrameStrokeWidth", getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_frame_stoke_width)));
        this.f14295LlLiLL.setShowCropGrid(intent.getBooleanExtra("com.yalantis.ucrop.ShowCropGrid", true));
        this.f14295LlLiLL.setCropGridRowCount(intent.getIntExtra("com.yalantis.ucrop.CropGridRowCount", 2));
        this.f14295LlLiLL.setCropGridColumnCount(intent.getIntExtra("com.yalantis.ucrop.CropGridColumnCount", 2));
        this.f14295LlLiLL.setCropGridColor(intent.getIntExtra("com.yalantis.ucrop.CropGridColor", getResources().getColor(R$color.ucrop_color_default_crop_grid)));
        OverlayView overlayView2 = this.f14295LlLiLL;
        Resources resources2 = getResources();
        int i2 = R$dimen.ucrop_default_crop_grid_stoke_width;
        overlayView2.setCropGridStrokeWidth(intent.getIntExtra("com.yalantis.ucrop.CropGridStrokeWidth", resources2.getDimensionPixelSize(i2)));
        this.f14295LlLiLL.setDimmedStrokeWidth(intent.getIntExtra("com.yalantis.ucrop.CircleStrokeWidth", getResources().getDimensionPixelSize(i2)));
        float floatExtra = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioX", -1.0f);
        float floatExtra2 = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioY", -1.0f);
        int intExtra = intent.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
        if (floatExtra >= 0.0f && floatExtra2 >= 0.0f) {
            ViewGroup viewGroup = this.f14291I;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            float f = floatExtra / floatExtra2;
            this.f29360iI.setTargetAspectRatio(Float.isNaN(f) ? 0.0f : f);
        } else if (parcelableArrayListExtra == null || intExtra >= parcelableArrayListExtra.size()) {
            this.f29360iI.setTargetAspectRatio(0.0f);
        } else {
            float fI1I = ((AspectRatio) parcelableArrayListExtra.get(intExtra)).I1I() / ((AspectRatio) parcelableArrayListExtra.get(intExtra)).Ilil();
            this.f29360iI.setTargetAspectRatio(Float.isNaN(fI1I) ? 0.0f : fI1I);
        }
        int intExtra2 = intent.getIntExtra("com.yalantis.ucrop.MaxSizeX", 0);
        int intExtra3 = intent.getIntExtra("com.yalantis.ucrop.MaxSizeY", 0);
        if (intExtra2 <= 0 || intExtra3 <= 0) {
            return;
        }
        this.f29360iI.setMaxResultImageSizeX(intExtra2);
        this.f29360iI.setMaxResultImageSizeY(intExtra3);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m9212() {
        if (!this.f29361iIilII1) {
            m9207lIII(0);
        } else if (this.f14291I.getVisibility() == 0) {
            m9201LIll(R$id.state_aspect_ratio);
        } else {
            m9201LIll(R$id.state_scale);
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m9213LLlI1(Intent intent) {
        Uri uri = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.InputUri");
        Uri uri2 = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
        m9211l(intent);
        if (uri == null || uri2 == null) {
            llI(new NullPointerException(getString(R$string.ucrop_error_input_data_is_absent)));
            finish();
            return;
        }
        try {
            this.f29360iI.m9278il(uri, p112iilIl.iILLL1.I11li1(this, this.f14300ili11, uri, uri2), this.f14292L11);
        } catch (Exception e) {
            llI(e);
            finish();
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m92141() {
        GestureCropImageView gestureCropImageView = this.f29360iI;
        gestureCropImageView.m9258lL(-gestureCropImageView.getCurrentAngle());
        this.f29360iI.llliI();
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m9215(Intent intent) {
        int intExtra = intent.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList<AspectRatio> parcelableArrayListExtra = intent.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
        if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
            parcelableArrayListExtra = new ArrayList();
            parcelableArrayListExtra.add(new AspectRatio(null, 1.0f, 1.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 3.0f, 4.0f));
            parcelableArrayListExtra.add(new AspectRatio(getString(R$string.ucrop_label_original).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 3.0f, 2.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 16.0f, 9.0f));
            intExtra = 2;
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.layout_aspect_ratio);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        for (AspectRatio aspectRatio : parcelableArrayListExtra) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(R$layout.ucrop_aspect_ratio, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.f14303lliiI1);
            aspectRatioTextView.setAspectRatio(aspectRatio);
            linearLayout.addView(frameLayout);
            this.f29364lL.add(frameLayout);
        }
        ((ViewGroup) this.f29364lL.get(intExtra)).setSelected(true);
        Iterator it = this.f29364lL.iterator();
        while (it.hasNext()) {
            ((ViewGroup) it.next()).setOnClickListener(new ILil());
        }
    }

    private void I11L() {
        Intent intent = getIntent();
        boolean booleanExtra = intent.getBooleanExtra("com.yalantis.ucrop.isDarkStatusBarBlack", false);
        int intExtra = intent.getIntExtra("com.yalantis.ucrop.StatusBarColor", ContextCompat.getColor(this, R$color.ucrop_color_statusbar));
        this.f14289IIiI = intExtra;
        p244iL1II.IL1Iii.IL1Iii(this, intExtra, intExtra, booleanExtra);
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final void m9198IIi(int i) {
        Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i);
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m9206l1IIi1(Uri uri, float f, int i, int i2, int i3, int i4) {
        setResult(-1, new Intent().putExtra("com.yalantis.ucrop.OutputUri", uri).putExtra("com.yalantis.ucrop.CropAspectRatio", f).putExtra("com.yalantis.ucrop.ImageWidth", i3).putExtra("com.yalantis.ucrop.ImageHeight", i4).putExtra("com.yalantis.ucrop.OffsetX", i).putExtra("com.yalantis.ucrop.OffsetY", i2).putExtra("com.yalantis.ucrop.CropInputOriginal", p112iilIl.iILLL1.Ilil((Uri) getIntent().getParcelableExtra("com.yalantis.ucrop.InputUri"))));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        I11L();
        setContentView(R$layout.ucrop_activity_photobox);
        Intent intent = getIntent();
        m9208lliiI1(intent);
        m9213LLlI1(intent);
        m9212();
        iIlLiL();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        p128i1Ii11l.ILil.IL1Iii();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.menu_crop) {
            m9210lL();
            return true;
        }
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        GestureCropImageView gestureCropImageView = this.f29360iI;
        if (gestureCropImageView != null) {
            gestureCropImageView.m9256lIlii();
        }
    }
}
