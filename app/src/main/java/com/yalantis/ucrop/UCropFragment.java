package com.yalantis.ucrop;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class UCropFragment extends Fragment {

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public static final Bitmap.CompressFormat f29369I1IILIIL = Bitmap.CompressFormat.JPEG;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public static final String f29370ill1LI1l = UCropFragment.class.getSimpleName();

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public GestureCropImageView f14312I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f14313IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public OverlayView f14314ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public TextView f14315I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f14316L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public ViewGroup f14317LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public Transition f29373LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f14318LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ViewGroup f29374i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public ViewGroup f29375iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public UCropView f14320iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public ViewGroup f29376iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public View f14321iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public TextView f14322iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public ViewGroup f14323ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public com.yalantis.ucrop.ILil f14324ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f14325lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public ViewGroup f14326li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f14328;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final List f14319LlLiLL = new ArrayList();

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public Bitmap.CompressFormat f29371I1 = f29369I1IILIIL;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public int f14327i11i = 90;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public int[] f29372L1iI1 = {1, 2, 3};

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public final TransformImageView.I1I f29378lL = new IL1Iii();

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public final View.OnClickListener f29377l1Lll = new IiL();

    public class I1I implements HorizontalProgressWheelView.IL1Iii {
        public I1I() {
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.IL1Iii
        public void I1I(float f, float f2) {
            UCropFragment.this.f14312I1L11L.m9258lL(f / 42.0f);
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.IL1Iii
        public void IL1Iii() {
            UCropFragment.this.f14312I1L11L.llliI();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.IL1Iii
        public void ILil() {
            UCropFragment.this.f14312I1L11L.m9256lIlii();
        }
    }

    public class IL1Iii implements TransformImageView.I1I {
        public IL1Iii() {
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.I1I
        public void I1I(float f) {
            UCropFragment.this.m9224lIII(f);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.I1I
        public void IL1Iii() {
            UCropFragment.this.f14320iI1iI.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropFragment.this.f14321iILilI.setClickable(false);
            UCropFragment.this.f14324ill.IL1Iii(false);
            if (UCropFragment.this.getArguments().getBoolean("com.yalantis.ucrop.ForbidCropGifWebp", false)) {
                String strM10545lLi1LL = p112iilIl.iILLL1.m10545lLi1LL(UCropFragment.this.getContext(), (Uri) UCropFragment.this.getArguments().getParcelable("com.yalantis.ucrop.InputUri"));
                if (p112iilIl.iILLL1.m10542lIiI(strM10545lLi1LL) || p112iilIl.iILLL1.iIlLiL(strM10545lLi1LL)) {
                    UCropFragment.this.f14321iILilI.setClickable(true);
                }
            }
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.I1I
        public void ILil(Exception exc) {
            UCropFragment.this.f14324ill.ILil(UCropFragment.this.LlLI1(exc));
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.I1I
        /* JADX INFO: renamed from: I丨L */
        public void mo9216IL(float f) {
            UCropFragment.this.llliI(f);
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.f14312I1L11L.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).m9282lLi1LL(view.isSelected()));
            UCropFragment.this.f14312I1L11L.llliI();
            if (view.isSelected()) {
                return;
            }
            for (ViewGroup viewGroup : UCropFragment.this.f14319LlLiLL) {
                viewGroup.setSelected(viewGroup == view);
            }
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropFragment$I丨L, reason: invalid class name */
    public class IL implements View.OnClickListener {
        public IL() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.I11li1();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropFragment$I丨iL, reason: invalid class name */
    public class IiL implements View.OnClickListener {
        public IiL() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropFragment.this.m9219L111(view.getId());
            }
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropFragment$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements iLLlI.IL1Iii {
        public L11I() {
        }

        @Override // iLLlI.IL1Iii
        public void IL1Iii(Uri uri, int i, int i2, int i3, int i4) {
            com.yalantis.ucrop.ILil iLil = UCropFragment.this.f14324ill;
            UCropFragment uCropFragment = UCropFragment.this;
            iLil.ILil(uCropFragment.m9234llL1ii(uri, uCropFragment.f14312I1L11L.getTargetAspectRatio(), i, i2, i3, i4));
            UCropFragment.this.f14324ill.IL1Iii(false);
        }

        @Override // iLLlI.IL1Iii
        public void ILil(Throwable th) {
            UCropFragment.this.f14324ill.ILil(UCropFragment.this.LlLI1(th));
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropFragment$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements HorizontalProgressWheelView.IL1Iii {
        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.IL1Iii
        public void I1I(float f, float f2) {
            if (f > 0.0f) {
                UCropFragment.this.f14312I1L11L.m9253LlLLL(UCropFragment.this.f14312I1L11L.getCurrentScale() + (f * ((UCropFragment.this.f14312I1L11L.getMaxScale() - UCropFragment.this.f14312I1L11L.getMinScale()) / 15000.0f)));
            } else {
                UCropFragment.this.f14312I1L11L.LL1IL(UCropFragment.this.f14312I1L11L.getCurrentScale() + (f * ((UCropFragment.this.f14312I1L11L.getMaxScale() - UCropFragment.this.f14312I1L11L.getMinScale()) / 15000.0f)));
            }
        }

        public iILLL1() {
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.IL1Iii
        public void IL1Iii() {
            UCropFragment.this.f14312I1L11L.llliI();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.IL1Iii
        public void ILil() {
            UCropFragment.this.f14312I1L11L.m9256lIlii();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropFragment$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements View.OnClickListener {
        public lLi1LL() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropFragment.this.m9227lL(90);
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropFragment$丨il, reason: invalid class name and case insensitive filesystem */
    public static class C3235il {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f29383IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Intent f29384ILil;

        public C3235il(int i, Intent intent) {
            this.f29383IL1Iii = i;
            this.f29384ILil = intent;
        }
    }

    static {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
    }

    private void I11L(int i) {
        GestureCropImageView gestureCropImageView = this.f14312I1L11L;
        int i2 = this.f29372L1iI1[i];
        gestureCropImageView.setScaleEnabled(i2 == 3 || i2 == 1);
        GestureCropImageView gestureCropImageView2 = this.f14312I1L11L;
        int i3 = this.f29372L1iI1[i];
        gestureCropImageView2.setRotateEnabled(i3 == 3 || i3 == 2);
        this.f14312I1L11L.setGestureEnabled(getArguments().getBoolean("com.yalantis.ucrop.isDragImages", true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I11li1() {
        GestureCropImageView gestureCropImageView = this.f14312I1L11L;
        gestureCropImageView.m9258lL(-gestureCropImageView.getCurrentAngle());
        this.f14312I1L11L.llliI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m9219L111(int i) {
        if (this.f14325lliiI1) {
            ViewGroup viewGroup = this.f14326li11;
            int i2 = R$id.state_aspect_ratio;
            viewGroup.setSelected(i == i2);
            ViewGroup viewGroup2 = this.f29376iIilII1;
            int i3 = R$id.state_rotate;
            viewGroup2.setSelected(i == i3);
            ViewGroup viewGroup3 = this.f29374i1;
            int i4 = R$id.state_scale;
            viewGroup3.setSelected(i == i4);
            this.f14323ili11.setVisibility(i == i2 ? 0 : 8);
            this.f14317LIl.setVisibility(i == i3 ? 0 : 8);
            this.f29375iI.setVisibility(i == i4 ? 0 : 8);
            m9223lIiI(i);
            if (i == i4) {
                I11L(0);
            } else if (i == i3) {
                I11L(1);
            } else {
                I11L(2);
            }
        }
    }

    private void LL1IL(int i) {
        TextView textView = this.f14322iiIIi11;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    private void m9221LlLLL() {
        if (!this.f14325lliiI1) {
            I11L(0);
        } else if (this.f14326li11.getVisibility() == 0) {
            m9219L111(R$id.state_aspect_ratio);
        } else {
            m9219L111(R$id.state_scale);
        }
    }

    public static UCropFragment iIi1(Bundle bundle) {
        UCropFragment uCropFragment = new UCropFragment();
        uCropFragment.setArguments(bundle);
        return uCropFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m9224lIII(float f) {
        TextView textView = this.f14322iiIIi11;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f * 100.0f))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void llliI(float f) {
        TextView textView = this.f14315I;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m9227lL(int i) {
        this.f14312I1L11L.m9258lL(i);
        this.f14312I1L11L.llliI();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    private void m9228l(int i) {
        TextView textView = this.f14315I;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m9229ILl() {
        this.f14321iILilI.setClickable(true);
        this.f14324ill.IL1Iii(true);
        this.f14312I1L11L.iIi1(this.f29371I1, this.f14327i11i, new L11I());
    }

    public C3235il LlLI1(Throwable th) {
        return new C3235il(96, new Intent().putExtra("com.yalantis.ucrop.Error", th));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m9230Ll1(View view) {
        if (this.f14321iILilI == null) {
            this.f14321iILilI = new View(getContext());
            this.f14321iILilI.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.f14321iILilI.setClickable(true);
        }
        ((RelativeLayout) view.findViewById(R$id.ucrop_photobox)).addView(this.f14321iILilI);
    }

    public final void iIlLiL(Bundle bundle) {
        String string = bundle.getString("com.yalantis.ucrop.CompressionFormatName");
        Bitmap.CompressFormat compressFormatValueOf = !TextUtils.isEmpty(string) ? Bitmap.CompressFormat.valueOf(string) : null;
        if (compressFormatValueOf == null) {
            compressFormatValueOf = f29369I1IILIIL;
        }
        this.f29371I1 = compressFormatValueOf;
        this.f14327i11i = bundle.getInt("com.yalantis.ucrop.CompressionQuality", 90);
        this.f14328 = bundle.getBoolean("com.yalantis.ucrop.CustomLoaderCropBitmap", false);
        int[] intArray = bundle.getIntArray("com.yalantis.ucrop.AllowedGestures");
        if (intArray != null && intArray.length == 3) {
            this.f29372L1iI1 = intArray;
        }
        this.f14312I1L11L.setMaxBitmapSize(bundle.getInt("com.yalantis.ucrop.MaxBitmapSize", 0));
        this.f14312I1L11L.setMaxScaleMultiplier(bundle.getFloat("com.yalantis.ucrop.MaxScaleMultiplier", 10.0f));
        this.f14312I1L11L.setImageToWrapCropBoundsAnimDuration(bundle.getInt("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", 500));
        this.f14314ILLIi.setFreestyleCropEnabled(bundle.getBoolean("com.yalantis.ucrop.FreeStyleCrop", false));
        this.f14314ILLIi.setDragSmoothToCenter(bundle.getBoolean("com.yalantis.ucrop.DragSmoothToCenter", false));
        OverlayView overlayView = this.f14314ILLIi;
        Resources resources = getResources();
        int i = R$color.ucrop_color_default_dimmed;
        overlayView.setDimmedColor(bundle.getInt("com.yalantis.ucrop.DimmedLayerColor", resources.getColor(i)));
        this.f14314ILLIi.setCircleStrokeColor(bundle.getInt("com.yalantis.ucrop.CircleStrokeColor", getResources().getColor(i)));
        this.f14314ILLIi.setCircleDimmedLayer(bundle.getBoolean("com.yalantis.ucrop.CircleDimmedLayer", false));
        this.f14314ILLIi.setShowCropFrame(bundle.getBoolean("com.yalantis.ucrop.ShowCropFrame", true));
        this.f14314ILLIi.setCropFrameColor(bundle.getInt("com.yalantis.ucrop.CropFrameColor", getResources().getColor(R$color.ucrop_color_default_crop_frame)));
        this.f14314ILLIi.setCropFrameStrokeWidth(bundle.getInt("com.yalantis.ucrop.CropFrameStrokeWidth", getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_frame_stoke_width)));
        this.f14314ILLIi.setShowCropGrid(bundle.getBoolean("com.yalantis.ucrop.ShowCropGrid", true));
        this.f14314ILLIi.setCropGridRowCount(bundle.getInt("com.yalantis.ucrop.CropGridRowCount", 2));
        this.f14314ILLIi.setCropGridColumnCount(bundle.getInt("com.yalantis.ucrop.CropGridColumnCount", 2));
        this.f14314ILLIi.setCropGridColor(bundle.getInt("com.yalantis.ucrop.CropGridColor", getResources().getColor(R$color.ucrop_color_default_crop_grid)));
        OverlayView overlayView2 = this.f14314ILLIi;
        Resources resources2 = getResources();
        int i2 = R$dimen.ucrop_default_crop_grid_stoke_width;
        overlayView2.setCropGridStrokeWidth(bundle.getInt("com.yalantis.ucrop.CropGridStrokeWidth", resources2.getDimensionPixelSize(i2)));
        this.f14314ILLIi.setDimmedStrokeWidth(bundle.getInt("com.yalantis.ucrop.CircleStrokeWidth", getResources().getDimensionPixelSize(i2)));
        float f = bundle.getFloat("com.yalantis.ucrop.AspectRatioX", -1.0f);
        float f2 = bundle.getFloat("com.yalantis.ucrop.AspectRatioY", -1.0f);
        int i3 = bundle.getInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions");
        if (f >= 0.0f && f2 >= 0.0f) {
            ViewGroup viewGroup = this.f14326li11;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            float f3 = f / f2;
            this.f14312I1L11L.setTargetAspectRatio(Float.isNaN(f3) ? 0.0f : f3);
        } else if (parcelableArrayList == null || i3 >= parcelableArrayList.size()) {
            this.f14312I1L11L.setTargetAspectRatio(0.0f);
        } else {
            float fI1I = ((AspectRatio) parcelableArrayList.get(i3)).I1I() / ((AspectRatio) parcelableArrayList.get(i3)).Ilil();
            this.f14312I1L11L.setTargetAspectRatio(Float.isNaN(fI1I) ? 0.0f : fI1I);
        }
        int i4 = bundle.getInt("com.yalantis.ucrop.MaxSizeX", 0);
        int i5 = bundle.getInt("com.yalantis.ucrop.MaxSizeY", 0);
        if (i4 <= 0 || i5 <= 0) {
            return;
        }
        this.f14312I1L11L.setMaxResultImageSizeX(i4);
        this.f14312I1L11L.setMaxResultImageSizeY(i5);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m9232l1IIi1(View view) {
        ImageView imageView = (ImageView) view.findViewById(R$id.image_view_state_scale);
        ImageView imageView2 = (ImageView) view.findViewById(R$id.image_view_state_rotate);
        ImageView imageView3 = (ImageView) view.findViewById(R$id.image_view_state_aspect_ratio);
        imageView.setImageDrawable(new ILL(imageView.getDrawable(), this.f14316L11));
        imageView2.setImageDrawable(new ILL(imageView2.getDrawable(), this.f14316L11));
        imageView3.setImageDrawable(new ILL(imageView3.getDrawable(), this.f14316L11));
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m9233lIlii(View view) {
        UCropView uCropView = (UCropView) view.findViewById(R$id.ucrop);
        this.f14320iI1iI = uCropView;
        this.f14312I1L11L = uCropView.getCropImageView();
        this.f14314ILLIi = this.f14320iI1iI.getOverlayView();
        this.f14312I1L11L.setTransformImageListener(this.f29378lL);
        ((ImageView) view.findViewById(R$id.image_view_logo)).setColorFilter(this.f14313IIiI, PorterDuff.Mode.SRC_ATOP);
        view.findViewById(R$id.ucrop_frame).setBackgroundColor(this.f14318LlIl);
    }

    public final void llI(View view) {
        this.f14322iiIIi11 = (TextView) view.findViewById(R$id.text_view_scale);
        int i = R$id.scale_scroll_wheel;
        ((HorizontalProgressWheelView) view.findViewById(i)).setScrollingListener(new iILLL1());
        ((HorizontalProgressWheelView) view.findViewById(i)).setMiddleLineColor(this.f14316L11);
        LL1IL(this.f14316L11);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R$layout.ucrop_fragment_photobox, viewGroup, false);
        Bundle arguments = getArguments();
        m9231L1l(viewInflate, arguments);
        m92371(arguments);
        m9221LlLLL();
        m9230Ll1(viewInflate);
        return viewInflate;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m9235(View view) {
        this.f14315I = (TextView) view.findViewById(R$id.text_view_rotate);
        int i = R$id.rotate_scroll_wheel;
        ((HorizontalProgressWheelView) view.findViewById(i)).setScrollingListener(new I1I());
        ((HorizontalProgressWheelView) view.findViewById(i)).setMiddleLineColor(this.f14316L11);
        view.findViewById(R$id.wrapper_reset_rotate).setOnClickListener(new IL());
        view.findViewById(R$id.wrapper_rotate_by_angle).setOnClickListener(new lLi1LL());
        m9228l(this.f14316L11);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m9236LLlI1(Bundle bundle, View view) {
        int i = bundle.getInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList<AspectRatio> parcelableArrayList = bundle.getParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions");
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            parcelableArrayList = new ArrayList();
            parcelableArrayList.add(new AspectRatio(null, 1.0f, 1.0f));
            parcelableArrayList.add(new AspectRatio(null, 3.0f, 4.0f));
            parcelableArrayList.add(new AspectRatio(getString(R$string.ucrop_label_original).toUpperCase(), 0.0f, 0.0f));
            parcelableArrayList.add(new AspectRatio(null, 3.0f, 2.0f));
            parcelableArrayList.add(new AspectRatio(null, 16.0f, 9.0f));
            i = 2;
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.layout_aspect_ratio);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        for (AspectRatio aspectRatio : parcelableArrayList) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(R$layout.ucrop_aspect_ratio, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.f14316L11);
            aspectRatioTextView.setAspectRatio(aspectRatio);
            linearLayout.addView(frameLayout);
            this.f14319LlLiLL.add(frameLayout);
        }
        ((ViewGroup) this.f14319LlLiLL.get(i)).setSelected(true);
        Iterator it = this.f14319LlLiLL.iterator();
        while (it.hasNext()) {
            ((ViewGroup) it.next()).setOnClickListener(new ILil());
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m92371(Bundle bundle) {
        Uri uri = (Uri) bundle.getParcelable("com.yalantis.ucrop.InputUri");
        Uri uri2 = (Uri) bundle.getParcelable("com.yalantis.ucrop.OutputUri");
        iIlLiL(bundle);
        if (uri == null || uri2 == null) {
            this.f14324ill.ILil(LlLI1(new NullPointerException(getString(R$string.ucrop_error_input_data_is_absent))));
            return;
        }
        try {
            this.f14312I1L11L.m9278il(uri, p112iilIl.iILLL1.I11li1(getContext(), bundle.getBoolean("com.yalantis.ucrop.ForbidCropGifWebp", false), uri, uri2), this.f14328);
        } catch (Exception e) {
            this.f14324ill.ILil(LlLI1(e));
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    private void m9223lIiI(int i) {
        int i2;
        int i3;
        if (getView() != null) {
            TransitionManager.beginDelayedTransition((ViewGroup) getView().findViewById(R$id.ucrop_photobox), this.f29373LLL);
        }
        View viewFindViewById = this.f29374i1.findViewById(R$id.text_view_scale);
        int i4 = 8;
        if (i == R$id.state_scale) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        viewFindViewById.setVisibility(i2);
        View viewFindViewById2 = this.f14326li11.findViewById(R$id.text_view_crop);
        if (i == R$id.state_aspect_ratio) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        viewFindViewById2.setVisibility(i3);
        View viewFindViewById3 = this.f29376iIilII1.findViewById(R$id.text_view_rotate);
        if (i == R$id.state_rotate) {
            i4 = 0;
        }
        viewFindViewById3.setVisibility(i4);
    }

    public void Lil() {
        m92371(getArguments());
        this.f14320iI1iI.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
        boolean z = false;
        this.f14324ill.IL1Iii(false);
        if (getArguments().getBoolean("com.yalantis.ucrop.ForbidCropGifWebp", false)) {
            String strM10545lLi1LL = p112iilIl.iILLL1.m10545lLi1LL(getContext(), (Uri) getArguments().getParcelable("com.yalantis.ucrop.InputUri"));
            if (p112iilIl.iILLL1.m10542lIiI(strM10545lLi1LL) || p112iilIl.iILLL1.iIlLiL(strM10545lLi1LL)) {
                z = true;
            }
        }
        this.f14321iILilI.setClickable(z);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m9231L1l(View view, Bundle bundle) {
        this.f14316L11 = bundle.getInt("com.yalantis.ucrop.UcropColorControlsWidgetActive", ContextCompat.getColor(getContext(), R$color.ucrop_color_active_controls_color));
        this.f14313IIiI = bundle.getInt("com.yalantis.ucrop.UcropLogoColor", ContextCompat.getColor(getContext(), R$color.ucrop_color_default_logo));
        this.f14325lliiI1 = !bundle.getBoolean("com.yalantis.ucrop.HideBottomControls", false);
        this.f14318LlIl = bundle.getInt("com.yalantis.ucrop.UcropRootViewBackgroundColor", ContextCompat.getColor(getContext(), R$color.ucrop_color_crop_background));
        m9233lIlii(view);
        this.f14324ill.IL1Iii(true);
        if (this.f14325lliiI1) {
            ViewGroup viewGroup = (ViewGroup) view.findViewById(R$id.controls_wrapper);
            viewGroup.setVisibility(0);
            LayoutInflater.from(getContext()).inflate(R$layout.ucrop_controls, viewGroup, true);
            AutoTransition autoTransition = new AutoTransition();
            this.f29373LLL = autoTransition;
            autoTransition.setDuration(50L);
            ViewGroup viewGroup2 = (ViewGroup) view.findViewById(R$id.state_aspect_ratio);
            this.f14326li11 = viewGroup2;
            viewGroup2.setOnClickListener(this.f29377l1Lll);
            ViewGroup viewGroup3 = (ViewGroup) view.findViewById(R$id.state_rotate);
            this.f29376iIilII1 = viewGroup3;
            viewGroup3.setOnClickListener(this.f29377l1Lll);
            ViewGroup viewGroup4 = (ViewGroup) view.findViewById(R$id.state_scale);
            this.f29374i1 = viewGroup4;
            viewGroup4.setOnClickListener(this.f29377l1Lll);
            this.f14323ili11 = (ViewGroup) view.findViewById(R$id.layout_aspect_ratio);
            this.f14317LIl = (ViewGroup) view.findViewById(R$id.layout_rotate_wheel);
            this.f29375iI = (ViewGroup) view.findViewById(R$id.layout_scale_wheel);
            m9236LLlI1(bundle, view);
            m9235(view);
            llI(view);
            m9232l1IIi1(view);
            return;
        }
        int i = R$id.ucrop_frame;
        ((RelativeLayout.LayoutParams) view.findViewById(i).getLayoutParams()).bottomMargin = 0;
        view.findViewById(i).requestLayout();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public C3235il m9234llL1ii(Uri uri, float f, int i, int i2, int i3, int i4) {
        return new C3235il(-1, new Intent().putExtra("com.yalantis.ucrop.OutputUri", uri).putExtra("com.yalantis.ucrop.CropAspectRatio", f).putExtra("com.yalantis.ucrop.ImageWidth", i3).putExtra("com.yalantis.ucrop.ImageHeight", i4).putExtra("com.yalantis.ucrop.OffsetX", i).putExtra("com.yalantis.ucrop.OffsetY", i2).putExtra("com.yalantis.ucrop.CropInputOriginal", p112iilIl.iILLL1.Ilil((Uri) getArguments().getParcelable("com.yalantis.ucrop.InputUri"))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getParentFragment() instanceof com.yalantis.ucrop.ILil) {
            this.f14324ill = (com.yalantis.ucrop.ILil) getParentFragment();
        } else {
            if (context instanceof com.yalantis.ucrop.ILil) {
                this.f14324ill = (com.yalantis.ucrop.ILil) context;
                return;
            }
            throw new IllegalArgumentException(context.toString() + " must implement UCropFragmentCallback");
        }
    }
}
