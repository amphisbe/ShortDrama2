package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import iIi1.iILLL1;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import p070Ll1.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final llI f3567LIl = new llI() { // from class: com.airbnb.lottie.iI丨LLL1
        @Override // com.airbnb.lottie.llI
        public final void onResult(Object obj) {
            LottieAnimationView.ILil((Throwable) obj);
        }
    };

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f3568I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final C1750LLlI1 f3569IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f3570ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public llI f3571L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f24565LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f3572LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public LIll f24566i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f3573iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final Set f24567iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public L11I f3574ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final llI f3575ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f3576lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final Set f3577li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final llI f3578;

    public class IL1Iii implements llI {
        public IL1Iii() {
        }

        @Override // com.airbnb.lottie.llI
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            if (LottieAnimationView.this.f3572LlIl != 0) {
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                lottieAnimationView.setImageResource(lottieAnimationView.f3572LlIl);
            }
            (LottieAnimationView.this.f3571L11 == null ? LottieAnimationView.f3567LIl : LottieAnimationView.this.f3571L11).onResult(th);
        }
    }

    public enum ILil {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new IL1Iii();

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public String f3579IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public float f3580L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public int f24569LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public boolean f3581LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public String f3582ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public int f3583lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f3584;

        public class IL1Iii implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, IL1Iii iL1Iii) {
            this(parcel);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f3582ill = parcel.readString();
            this.f3580L11 = parcel.readFloat();
            this.f3581LlIl = parcel.readInt() == 1;
            this.f3579IIiI = parcel.readString();
            this.f3583lliiI1 = parcel.readInt();
            this.f24569LLL = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f3582ill);
            parcel.writeFloat(this.f3580L11);
            parcel.writeInt(this.f3581LlIl ? 1 : 0);
            parcel.writeString(this.f3579IIiI);
            parcel.writeInt(this.f3583lliiI1);
            parcel.writeInt(this.f24569LLL);
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.f3575ill = new llI() { // from class: com.airbnb.lottie.I丨L
            @Override // com.airbnb.lottie.llI
            public final void onResult(Object obj) {
                this.f24554IL1Iii.setComposition((L11I) obj);
            }
        };
        this.f3578 = new IL1Iii();
        this.f3572LlIl = 0;
        this.f3569IIiI = new C1750LLlI1();
        this.f3573iI1iI = false;
        this.f3568I1L11L = false;
        this.f3570ILLIi = true;
        this.f3577li11 = new HashSet();
        this.f24567iIilII1 = new HashSet();
        m3647lIiI(null, R$attr.lottieAnimationViewStyle);
    }

    public void Lil() {
        this.f3568I1L11L = false;
        this.f3569IIiI.m3781LIl();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m3645L11I() {
        this.f3574ili11 = null;
        this.f3569IIiI.iIi1();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.airbnb.lottie", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void setAnimation(@RawRes int i) {
        this.f24565LLL = i;
        this.f3576lliiI1 = null;
        setCompositionTask(m3644Ll1(i));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        m3648lIlii(str, null);
    }

    public void setMaxFrame(int i) {
        this.f3569IIiI.m3788iIl1il(i);
    }

    public void setMinFrame(int i) {
        this.f3569IIiI.m3795i1I1I1l(i);
    }

    public static /* synthetic */ iILLl I1I(LottieAnimationView lottieAnimationView, int i) {
        return lottieAnimationView.f3570ILLIi ? llL1ii.I11li1(lottieAnimationView.getContext(), i) : llL1ii.m3677lL(lottieAnimationView.getContext(), i, null);
    }

    public static /* synthetic */ iILLl IL1Iii(LottieAnimationView lottieAnimationView, String str) {
        return lottieAnimationView.f3570ILLIi ? llL1ii.m3667Ll1(lottieAnimationView.getContext(), str) : llL1ii.m3671lIiI(lottieAnimationView.getContext(), str, null);
    }

    private void setCompositionTask(LIll lIll) {
        this.f3577li11.add(ILil.SET_ANIMATION);
        m3645L11I();
        m3643IiL();
        this.f24566i1 = lIll.m3634IL(this.f3575ill).I1I(this.f3578);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m3642ILl() {
        return this.f3569IIiI.iIilII1();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m3643IiL() {
        LIll lIll = this.f24566i1;
        if (lIll != null) {
            lIll.m3636L11I(this.f3575ill);
            this.f24566i1.m3635IiL(this.f3578);
        }
    }

    public void LlLI1() {
        this.f3577li11.add(ILil.PLAY_OPTION);
        this.f3569IIiI.iI();
    }

    public boolean getClipToCompositionBounds() {
        return this.f3569IIiI.m3780L111();
    }

    @Nullable
    public L11I getComposition() {
        return this.f3574ili11;
    }

    public long getDuration() {
        L11I l11i = this.f3574ili11;
        if (l11i != null) {
            return (long) l11i.m3652IL();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f3569IIiI.m3797l1IIi1();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.f3569IIiI.m3810iILLl();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f3569IIiI.m3782LIll();
    }

    public float getMaxFrame() {
        return this.f3569IIiI.m3794ill();
    }

    public float getMinFrame() {
        return this.f3569IIiI.m3816();
    }

    @Nullable
    public C1747ill getPerformanceTracker() {
        return this.f3569IIiI.m3779L11();
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.f3569IIiI.m3783LlIl();
    }

    public RenderMode getRenderMode() {
        return this.f3569IIiI.m3775IIiI();
    }

    public int getRepeatCount() {
        return this.f3569IIiI.m3803lliiI1();
    }

    public int getRepeatMode() {
        return this.f3569IIiI.LLL();
    }

    public float getSpeed() {
        return this.f3569IIiI.m3787iI1iI();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m3646iILLL1(IL il2, Object obj, iIlLiL.I1I i1i) {
        this.f3569IIiI.LlLI1(il2, obj, i1i);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m3648lIlii(String str, String str2) {
        m3649llL1ii(new ByteArrayInputStream(str.getBytes()), str2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f3576lliiI1 = savedState.f3582ill;
        Set set = this.f3577li11;
        ILil iLil = ILil.SET_ANIMATION;
        if (!set.contains(iLil) && !TextUtils.isEmpty(this.f3576lliiI1)) {
            setAnimation(this.f3576lliiI1);
        }
        this.f24565LLL = savedState.f3584;
        if (!this.f3577li11.contains(iLil) && (i = this.f24565LLL) != 0) {
            setAnimation(i);
        }
        if (!this.f3577li11.contains(ILil.SET_PROGRESS)) {
            setProgress(savedState.f3580L11);
        }
        if (!this.f3577li11.contains(ILil.PLAY_OPTION) && savedState.f3581LlIl) {
            LlLI1();
        }
        if (!this.f3577li11.contains(ILil.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.f3579IIiI);
        }
        if (!this.f3577li11.contains(ILil.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.f3583lliiI1);
        }
        if (this.f3577li11.contains(ILil.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.f24569LLL);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f3570ILLIi ? llL1ii.I11L(getContext(), str) : llL1ii.llliI(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.f3569IIiI.I1(z);
    }

    public void setCacheComposition(boolean z) {
        this.f3570ILLIi = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        this.f3569IIiI.m3808i11i(z);
    }

    public void setComposition(@NonNull L11I l11i) {
        if (I1I.f24548IL1Iii) {
            Objects.toString(l11i);
        }
        this.f3569IIiI.setCallback(this);
        this.f3574ili11 = l11i;
        this.f3573iI1iI = true;
        boolean zL1iI1 = this.f3569IIiI.L1iI1(l11i);
        this.f3573iI1iI = false;
        if (getDrawable() != this.f3569IIiI || zL1iI1) {
            if (!zL1iI1) {
                iIi1();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it = this.f24567iIilII1.iterator();
            if (it.hasNext()) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
                throw null;
            }
        }
    }

    public void setFailureListener(@Nullable llI lli2) {
        this.f3571L11 = lli2;
    }

    public void setFallbackResource(@DrawableRes int i) {
        this.f3572LlIl = i;
    }

    public void setFontAssetDelegate(com.airbnb.lottie.IL1Iii iL1Iii) {
        this.f3569IIiI.lL(iL1Iii);
    }

    public void setFrame(int i) {
        this.f3569IIiI.l1Lll(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.f3569IIiI.I1IILIIL(z);
    }

    public void setImageAssetDelegate(com.airbnb.lottie.ILil iLil) {
        this.f3569IIiI.ill1LI1l(iLil);
    }

    public void setImageAssetsFolder(String str) {
        this.f3569IIiI.m3798lIIiIlL(str);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.f3569IIiI.m3809i11LL(z);
    }

    public void setMaxFrame(String str) {
        this.f3569IIiI.LI11(str);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.f3569IIiI.LiL1(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.f3569IIiI.LL(str);
    }

    public void setMinFrame(String str) {
        this.f3569IIiI.m3789iI1LI(str);
    }

    public void setMinProgress(float f) {
        this.f3569IIiI.m38051(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.f3569IIiI.m3796iILiiLl(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.f3569IIiI.ILI1Ll(z);
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.f3577li11.add(ILil.SET_PROGRESS);
        this.f3569IIiI.m3802l(f);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.f3569IIiI.m38061iIl(renderMode);
    }

    public void setRepeatCount(int i) {
        this.f3577li11.add(ILil.SET_REPEAT_COUNT);
        this.f3569IIiI.LII(i);
    }

    public void setRepeatMode(int i) {
        this.f3577li11.add(ILil.SET_REPEAT_MODE);
        this.f3569IIiI.LIlLi(i);
    }

    public void setSafeMode(boolean z) {
        this.f3569IIiI.lI1I1(z);
    }

    public void setSpeed(float f) {
        this.f3569IIiI.li(f);
    }

    public void setTextDelegate(L11 l112) {
        this.f3569IIiI.m3792iil1(l112);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        C1750LLlI1 c1750LLlI1;
        if (!this.f3573iI1iI && drawable == (c1750LLlI1 = this.f3569IIiI) && c1750LLlI1.iIilII1()) {
            Lil();
        } else if (!this.f3573iI1iI && (drawable instanceof C1750LLlI1)) {
            C1750LLlI1 c1750LLlI12 = (C1750LLlI1) drawable;
            if (c1750LLlI12.iIilII1()) {
                c1750LLlI12.m3781LIl();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m3650il(boolean z) {
        this.f3569IIiI.llliI(z);
    }

    public static /* synthetic */ void ILil(Throwable th) {
        if (iIi1.ILL.ILL(th)) {
            iILLL1.m10138IL("Unable to load composition.", th);
            return;
        }
        throw new IllegalStateException("Unable to parse composition", th);
    }

    public final LIll ILL(final String str) {
        if (isInEditMode()) {
            return new LIll(new Callable() { // from class: com.airbnb.lottie.l丨Li1LL
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.IL1Iii(this.f3625ill, str);
                }
            }, true);
        }
        if (this.f3570ILLIi) {
            return llL1ii.m3676il(getContext(), str);
        }
        return llL1ii.ILL(getContext(), str, null);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final LIll m3644Ll1(final int i) {
        if (isInEditMode()) {
            return new LIll(new Callable() { // from class: com.airbnb.lottie.I丨iL
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.I1I(this.f3556ill, i);
                }
            }, true);
        }
        if (this.f3570ILLIi) {
            return llL1ii.iIi1(getContext(), i);
        }
        return llL1ii.iIlLiL(getContext(), i, null);
    }

    public final void iIi1() {
        boolean zM3642ILl = m3642ILl();
        setImageDrawable(null);
        setImageDrawable(this.f3569IIiI);
        if (zM3642ILl) {
            this.f3569IIiI.m3791iiIIi11();
        }
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof C1750LLlI1) && ((C1750LLlI1) drawable).m3775IIiI() == RenderMode.SOFTWARE) {
            this.f3569IIiI.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        C1750LLlI1 c1750LLlI1 = this.f3569IIiI;
        if (drawable2 == c1750LLlI1) {
            super.invalidateDrawable(c1750LLlI1);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m3647lIiI(AttributeSet attributeSet, int i) {
        String string;
        boolean z = false;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView, i, 0);
        this.f3570ILLIi = typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_cacheComposition, true);
        int i2 = R$styleable.LottieAnimationView_lottie_rawRes;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i2);
        int i3 = R$styleable.LottieAnimationView_lottie_fileName;
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(i3);
        int i4 = R$styleable.LottieAnimationView_lottie_url;
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(i4);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(i2, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(i3);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(i4)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.f3568I1L11L = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_loop, false)) {
            this.f3569IIiI.LII(-1);
        }
        int i5 = R$styleable.LottieAnimationView_lottie_repeatMode;
        if (typedArrayObtainStyledAttributes.hasValue(i5)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(i5, 1));
        }
        int i6 = R$styleable.LottieAnimationView_lottie_repeatCount;
        if (typedArrayObtainStyledAttributes.hasValue(i6)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(i6, -1));
        }
        int i7 = R$styleable.LottieAnimationView_lottie_speed;
        if (typedArrayObtainStyledAttributes.hasValue(i7)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(i7, 1.0f));
        }
        int i8 = R$styleable.LottieAnimationView_lottie_clipToCompositionBounds;
        if (typedArrayObtainStyledAttributes.hasValue(i8)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(i8, true));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_imageAssetsFolder));
        setProgress(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_progress, 0.0f));
        m3650il(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        int i9 = R$styleable.LottieAnimationView_lottie_colorFilter;
        if (typedArrayObtainStyledAttributes.hasValue(i9)) {
            m3646iILLL1(new IL("**"), L1l.f3586IIi, new iIlLiL.I1I(new C0136(AppCompatResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes.getResourceId(i9, -1)).getDefaultColor())));
        }
        int i10 = R$styleable.LottieAnimationView_lottie_renderMode;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i10, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        typedArrayObtainStyledAttributes.recycle();
        C1750LLlI1 c1750LLlI1 = this.f3569IIiI;
        if (iIi1.ILL.m10119lLi1LL(getContext()) != 0.0f) {
            z = true;
        }
        c1750LLlI1.m3807IillIi(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m3649llL1ii(InputStream inputStream, String str) {
        setCompositionTask(llL1ii.m3664ILl(inputStream, str));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && this.f3568I1L11L) {
            this.f3569IIiI.iI();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f3582ill = this.f3576lliiI1;
        savedState.f3584 = this.f24565LLL;
        savedState.f3580L11 = this.f3569IIiI.m3783LlIl();
        savedState.f3581LlIl = this.f3569IIiI.i1();
        savedState.f3579IIiI = this.f3569IIiI.m3810iILLl();
        savedState.f3583lliiI1 = this.f3569IIiI.LLL();
        savedState.f24569LLL = this.f3569IIiI.m3803lliiI1();
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        m3643IiL();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        m3643IiL();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        m3643IiL();
        super.setImageResource(i);
    }

    public void setAnimation(String str) {
        this.f3576lliiI1 = str;
        this.f24565LLL = 0;
        setCompositionTask(ILL(str));
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3575ill = new llI() { // from class: com.airbnb.lottie.I丨L
            @Override // com.airbnb.lottie.llI
            public final void onResult(Object obj) {
                this.f24554IL1Iii.setComposition((L11I) obj);
            }
        };
        this.f3578 = new IL1Iii();
        this.f3572LlIl = 0;
        this.f3569IIiI = new C1750LLlI1();
        this.f3573iI1iI = false;
        this.f3568I1L11L = false;
        this.f3570ILLIi = true;
        this.f3577li11 = new HashSet();
        this.f24567iIilII1 = new HashSet();
        m3647lIiI(attributeSet, R$attr.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3575ill = new llI() { // from class: com.airbnb.lottie.I丨L
            @Override // com.airbnb.lottie.llI
            public final void onResult(Object obj) {
                this.f24554IL1Iii.setComposition((L11I) obj);
            }
        };
        this.f3578 = new IL1Iii();
        this.f3572LlIl = 0;
        this.f3569IIiI = new C1750LLlI1();
        this.f3573iI1iI = false;
        this.f3568I1L11L = false;
        this.f3570ILLIi = true;
        this.f3577li11 = new HashSet();
        this.f24567iIilII1 = new HashSet();
        m3647lIiI(attributeSet, i);
    }
}
