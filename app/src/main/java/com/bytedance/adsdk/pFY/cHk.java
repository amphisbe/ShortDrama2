package com.bytedance.adsdk.pFY;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.adsdk.pFY.Czi;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class cHk extends ImageView {
    private static final String gb = "cHk";
    private static final Is<Throwable> pFY = new Is<Throwable>() { // from class: com.bytedance.adsdk.pFY.cHk.1
        @Override // com.bytedance.adsdk.pFY.Is
        public void gb(Throwable th) {
            com.bytedance.adsdk.pFY.cHk.cHk.gb(th);
        }
    };
    private Handler BPf;
    private long CJb;
    private final id Czi;
    private final Set<gq> Db;
    private int ED;
    private boolean Is;
    private boolean LQ;
    private pFY OR;
    private String Ofk;
    private boolean Rct;
    private int Wm;
    private Czi YM;
    private final Handler ZMn;
    private final Is<Czi> ax;
    private int bwT;
    private int cHk;
    private com.bytedance.adsdk.pFY.ax.ax.ax eo;
    private int fw;
    private final Is<Throwable> gq;
    private int id;
    private final Runnable ixo;
    private Is<Throwable> jK;
    private Db<Czi> kf;
    private String lK;
    private int lw;
    private final Set<Object> pn;
    private gb pst;
    private JSONArray rpe;

    public static class ax extends View.BaseSavedState {
        public static final Parcelable.Creator<ax> CREATOR = new Parcelable.Creator<ax>() { // from class: com.bytedance.adsdk.pFY.cHk.ax.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public ax createFromParcel(Parcel parcel) {
                return new ax(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public ax[] newArray(int i) {
                return new ax[i];
            }
        };
        int Czi;
        float ax;
        int cHk;
        String gb;
        boolean gq;
        String jK;
        int pFY;

        public ax(Parcelable parcelable) {
            super(parcelable);
        }

        private ax(Parcel parcel) {
            super(parcel);
            this.gb = parcel.readString();
            this.ax = parcel.readFloat();
            this.gq = parcel.readInt() == 1;
            this.jK = parcel.readString();
            this.cHk = parcel.readInt();
            this.Czi = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.gb);
            parcel.writeFloat(this.ax);
            parcel.writeInt(this.gq ? 1 : 0);
            parcel.writeString(this.jK);
            parcel.writeInt(this.cHk);
            parcel.writeInt(this.Czi);
        }
    }

    public interface gb {
    }

    public enum gq {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public interface pFY {
    }

    public static /* synthetic */ int fw(cHk chk) {
        int i = chk.ED;
        chk.ED = i - 1;
        return i;
    }

    public static /* synthetic */ int jK(cHk chk) {
        int i = chk.fw;
        chk.fw = i + 1;
        return i;
    }

    public void setAnimation(int i) {
        this.id = i;
        this.Ofk = null;
        setCompositionTask(gb(i));
    }

    public void setAnimationFromJson(String str) {
        gb(str, (String) null);
    }

    public void setMaxFrame(int i) {
        this.Czi.pFY(i);
    }

    public void setMinFrame(int i) {
        this.Czi.gb(i);
    }

    public void setProgress(float f) {
        gb(f, true);
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.pFY.cHk$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] gb;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            gb = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                gb[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                gb[ImageView.ScaleType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                gb[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void Db() {
        Db<Czi> db = this.kf;
        if (db != null) {
            db.pFY(this.ax);
            this.kf.gq(this.gq);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Is() {
        final Czi.gb globalConfig = getGlobalConfig();
        if (globalConfig == null || globalConfig.jK <= 0) {
            return;
        }
        if (TextUtils.isEmpty(globalConfig.cHk) && globalConfig.Czi == null) {
            return;
        }
        int maxFrame = globalConfig.jK;
        if (maxFrame > getMaxFrame()) {
            maxFrame = (int) getMaxFrame();
        }
        final float maxFrame2 = maxFrame / getMaxFrame();
        gb(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.pFY.cHk.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                if ((animatedValue instanceof Float) && ((Float) animatedValue).floatValue() >= maxFrame2) {
                    cHk.this.pFY(this);
                    if (cHk.this.OR != null) {
                        pFY unused = cHk.this.OR;
                    }
                }
            }
        });
    }

    private void LQ() {
        gb(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.pFY.cHk.9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i;
                Object animatedValue = valueAnimator.getAnimatedValue();
                if ((animatedValue instanceof Float) && ((Float) animatedValue).floatValue() >= 0.98f) {
                    cHk.jK(cHk.this);
                    Czi.gb globalConfig = cHk.this.getGlobalConfig();
                    if (globalConfig != null && (i = globalConfig.gq) > 0 && i > cHk.this.fw) {
                        cHk.this.pn();
                        cHk.this.gb();
                        cHk.this.setProgress(0.0f);
                    } else {
                        cHk.this.pFY(this);
                        if (cHk.this.pst != null) {
                            gb unused = cHk.this.pst;
                        }
                    }
                }
            }
        });
    }

    private void Ofk() {
        setSaveEnabled(false);
        this.Rct = true;
        setFallbackResource(0);
        setImageAssetsFolder("");
        gb(0.0f, false);
        gb(false, getContext().getApplicationContext());
        setIgnoreDisabledSystemAnimations(false);
        this.Czi.gb(Boolean.valueOf(com.bytedance.adsdk.pFY.cHk.cHk.gb(getContext()) != 0.0f));
        id();
        LQ();
        Rct();
    }

    private void Rct() {
        gb(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.pFY.cHk.11
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                CJb cJbWm;
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - cHk.this.CJb;
                cHk.this.pFY(this);
                String playDelayedELExpressTimeS = cHk.this.getPlayDelayedELExpressTimeS();
                if (!TextUtils.isEmpty(playDelayedELExpressTimeS) && (cJbWm = cHk.this.Czi.Wm()) != null) {
                    try {
                        int i = Integer.parseInt(cJbWm.gb(playDelayedELExpressTimeS)) * 1000;
                        if (cHk.this.CJb > 0) {
                            long jElapsedRealtime2 = (cHk.this.CJb + ((long) i)) - SystemClock.elapsedRealtime();
                            "--==-- lottie delayed time: ".concat(String.valueOf(jElapsedRealtime2));
                            if (jElapsedRealtime2 > 0) {
                                cHk.this.cHk();
                                cHk.this.setVisibility(8);
                                if (cHk.this.BPf == null) {
                                    cHk.this.BPf = new Handler(Looper.getMainLooper());
                                }
                                cHk.this.BPf.removeCallbacksAndMessages(null);
                                cHk.this.BPf.postDelayed(new Runnable() { // from class: com.bytedance.adsdk.pFY.cHk.11.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        cHk.this.setVisibility(0);
                                        cHk.this.gb();
                                        cHk.this.gb(jElapsedRealtime);
                                    }
                                }, jElapsedRealtime2);
                                return;
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
                cHk.this.gb(jElapsedRealtime);
            }
        });
    }

    private void YM() {
        this.ZMn.removeCallbacksAndMessages(null);
    }

    private void ZMn() {
        this.YM = null;
        this.Czi.LQ();
    }

    private void ax(Matrix matrix, float f, float f2, float f3, float f4) {
        matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
    }

    private void fw() {
        boolean zGq = gq();
        setImageDrawable(null);
        setImageDrawable(this.Czi);
        if (zGq) {
            this.Czi.Db();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Czi.gb getGlobalConfig() {
        Czi cziLK;
        id idVar = this.Czi;
        if (idVar == null || (cziLK = idVar.lK()) == null) {
            return null;
        }
        return cziLK.Is();
    }

    private Czi.pFY getGlobalEvent() {
        Czi cziLK;
        id idVar = this.Czi;
        if (idVar == null || (cziLK = idVar.lK()) == null) {
            return null;
        }
        return cziLK.LQ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPlayDelayedELExpressTimeS() {
        Czi cziLK;
        id idVar = this.Czi;
        if (idVar == null || (cziLK = idVar.lK()) == null) {
            return null;
        }
        return cziLK.id();
    }

    private void gq(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 >= f || f4 >= f2) {
            if (f3 / f4 >= f / f2) {
                float f5 = f / f3;
                matrix.preScale(f5, f5);
                matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
                return;
            } else {
                float f6 = f2 / f4;
                matrix.preScale(f6, f6);
                matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
                return;
            }
        }
        if (f3 / f4 >= f / f2) {
            float f7 = f / f3;
            matrix.preScale(f7, f7);
            matrix.postTranslate(0.0f, (f2 - (f4 * f7)) / 2.0f);
        } else {
            float f8 = f2 / f4;
            matrix.preScale(f8, f8);
            matrix.postTranslate((f - (f3 * f8)) / 2.0f, 0.0f);
        }
    }

    private void id() {
        gb(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.pFY.cHk.8
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                cHk.this.pFY(this);
                cHk.this.pn();
                cHk.this.Is();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kf() {
        this.ZMn.postDelayed(this.ixo, 1000L);
    }

    private void pFY(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float fWidth = this.Czi.getBounds().width();
        float fHeight = this.Czi.getBounds().height();
        if (width == 0.0f || height == 0.0f || fWidth == 0.0f || fHeight == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i = AnonymousClass5.gb[getScaleType().ordinal()];
        if (i == 1) {
            gb(matrix, width, height, fWidth, fHeight);
        } else if (i == 2) {
            pFY(matrix, width, height, fWidth, fHeight);
        } else if (i == 3) {
            ax(matrix, width, height, fWidth, fHeight);
        } else if (i == 4) {
            gq(matrix, width, height, fWidth, fHeight);
        }
        matrix.mapRect(rectF, rectF2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pn() {
        id idVar;
        int i;
        int i2;
        final int i3;
        com.bytedance.adsdk.pFY.ax.ax.ax axVarAx;
        if (this.YM == null || (idVar = this.Czi) == null) {
            return;
        }
        CJb cJbWm = idVar.Wm();
        Czi.ax axVarOfk = this.YM.Ofk();
        if (axVarOfk == null || cJbWm == null) {
            return;
        }
        final int i4 = axVarOfk.gb;
        if (i4 < 0) {
            "--==--- timer fail, ke is invalid: ".concat(String.valueOf(i4));
            return;
        }
        int[] iArr = axVarOfk.jK;
        final int i5 = -1;
        if (iArr == null || iArr.length < 2) {
            i = -1;
            i2 = -1;
        } else {
            i2 = iArr[0];
            i = iArr[1];
        }
        String strGb = cJbWm.gb(axVarOfk.ax);
        String strGb2 = cJbWm.gb(axVarOfk.gq);
        try {
            i3 = Integer.parseInt(strGb);
            try {
                i5 = Integer.parseInt(strGb2);
            } catch (NumberFormatException unused) {
            }
        } catch (NumberFormatException unused2) {
            i3 = -1;
        }
        if (TextUtils.isEmpty(axVarOfk.pFY) || (axVarAx = ax(axVarOfk.pFY)) == null) {
            return;
        }
        this.lK = axVarOfk.cHk;
        this.rpe = axVarOfk.Czi;
        this.eo = axVarAx;
        this.ED = i3;
        this.bwT = i3 - i5;
        this.Wm = i2;
        this.lw = i;
        StringBuilder sb = new StringBuilder();
        sb.append(this.ED);
        axVarAx.gb(sb.toString());
        gb(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.pFY.cHk.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (cHk.this.getFrame() < i4 - 1 || cHk.this.getFrame() >= i4 + 2) {
                    return;
                }
                cHk.this.getFrame();
                cHk.this.pFY(this);
                if (i3 >= 0 && i5 >= 0) {
                    cHk.this.kf();
                }
                cHk.this.cHk();
            }
        });
    }

    private void setCompositionTask(Db<Czi> db) {
        this.Db.add(gq.SET_ANIMATION);
        ZMn();
        Db();
        this.kf = db.gb(this.ax).ax(this.gq);
    }

    public void cHk() {
        this.Is = false;
        this.Czi.ixo();
    }

    public boolean getClipToCompositionBounds() {
        return this.Czi.ax();
    }

    public Czi getComposition() {
        return this.YM;
    }

    public long getDuration() {
        Czi czi = this.YM;
        if (czi != null) {
            return (long) czi.jK();
        }
        return 0L;
    }

    public int getFrame() {
        return this.Czi.BPf();
    }

    public String getImageAssetsFolder() {
        return this.Czi.gq();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.Czi.jK();
    }

    public float getMaxFrame() {
        return this.Czi.kf();
    }

    public float getMinFrame() {
        return this.Czi.pn();
    }

    public fw getPerformanceTracker() {
        return this.Czi.Ofk();
    }

    public float getProgress() {
        return this.Czi.OR();
    }

    public BPf getRenderMode() {
        return this.Czi.cHk();
    }

    public int getRepeatCount() {
        return this.Czi.eo();
    }

    public int getRepeatMode() {
        return this.Czi.CJb();
    }

    public float getSpeed() {
        return this.Czi.YM();
    }

    public void jK() {
        this.Db.add(gq.PLAY_OPTION);
        this.Czi.rpe();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof ax)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ax axVar = (ax) parcelable;
        super.onRestoreInstanceState(axVar.getSuperState());
        this.Ofk = axVar.gb;
        Set<gq> set = this.Db;
        gq gqVar = gq.SET_ANIMATION;
        if (!set.contains(gqVar) && !TextUtils.isEmpty(this.Ofk)) {
            setAnimation(this.Ofk);
        }
        this.id = axVar.pFY;
        if (!this.Db.contains(gqVar) && (i = this.id) != 0) {
            setAnimation(i);
        }
        if (!this.Db.contains(gq.SET_PROGRESS)) {
            gb(axVar.ax, false);
        }
        if (!this.Db.contains(gq.PLAY_OPTION) && axVar.gq) {
            gb();
        }
        if (!this.Db.contains(gq.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(axVar.jK);
        }
        if (!this.Db.contains(gq.SET_REPEAT_MODE)) {
            setRepeatMode(axVar.cHk);
        }
        if (this.Db.contains(gq.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(axVar.Czi);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.Rct ? Ofk.gb(getContext(), str) : Ofk.gb(getContext(), str, (String) null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.Czi.jK(z);
    }

    public void setCacheComposition(boolean z) {
        this.Rct = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        this.Czi.gb(z);
    }

    public void setComposition(Czi czi) {
        if (jK.gb) {
            "Set Composition \n".concat(String.valueOf(czi));
        }
        this.Czi.setCallback(this);
        this.YM = czi;
        this.LQ = true;
        boolean zGb = this.Czi.gb(czi, getContext().getApplicationContext());
        this.LQ = false;
        if (getDrawable() != this.Czi || zGb) {
            if (!zGb) {
                fw();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<Object> it = this.pn.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.Czi.Czi(str);
    }

    public void setFailureListener(Is<Throwable> is) {
        this.jK = is;
    }

    public void setFallbackResource(int i) {
        this.cHk = i;
    }

    public void setFontAssetDelegate(com.bytedance.adsdk.pFY.ax axVar) {
        this.Czi.gb(axVar);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.Czi.gb(map);
    }

    public void setFrame(int i) {
        this.Czi.ax(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.Czi.Czi(z);
    }

    public void setImageAssetDelegate(com.bytedance.adsdk.pFY.gq gqVar) {
        this.Czi.gb(gqVar);
    }

    public void setImageAssetsFolder(String str) {
        this.Czi.gb(str);
    }

    public void setLottieAnimListener(gb gbVar) {
        this.pst = gbVar;
    }

    public void setLottieClicklistener(pFY pfy) {
        this.OR = pfy;
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.Czi.pFY(z);
    }

    public void setMaxFrame(String str) {
        this.Czi.ax(str);
    }

    public void setMaxProgress(float f) {
        this.Czi.pFY(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.Czi.gq(str);
    }

    public void setMinFrame(String str) {
        this.Czi.pFY(str);
    }

    public void setMinProgress(float f) {
        this.Czi.gb(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.Czi.gq(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.Czi.ax(z);
    }

    public void setRenderMode(BPf bPf) {
        this.Czi.gb(bPf);
    }

    public void setRepeatCount(int i) {
        this.Db.add(gq.SET_REPEAT_COUNT);
        this.Czi.jK(i);
    }

    public void setRepeatMode(int i) {
        this.Db.add(gq.SET_REPEAT_MODE);
        this.Czi.gq(i);
    }

    public void setSafeMode(boolean z) {
        this.Czi.cHk(z);
    }

    public void setSpeed(float f) {
        this.Czi.ax(f);
    }

    public void setTextDelegate(CJb cJb) {
        this.Czi.gb(cJb);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.Czi.Ofk(z);
    }

    public void setView(View view) {
        this.Czi.gb(view);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        id idVar;
        if (!this.LQ && drawable == (idVar = this.Czi) && idVar.ED()) {
            cHk();
        } else if (!this.LQ && (drawable instanceof id)) {
            id idVar2 = (id) drawable;
            if (idVar2.ED()) {
                idVar2.ixo();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public cHk(Context context) {
        super(context);
        this.ax = new Is<Czi>() { // from class: com.bytedance.adsdk.pFY.cHk.6
            @Override // com.bytedance.adsdk.pFY.Is
            public void gb(Czi czi) {
                cHk.this.setComposition(czi);
            }
        };
        this.gq = new Is<Throwable>() { // from class: com.bytedance.adsdk.pFY.cHk.7
            @Override // com.bytedance.adsdk.pFY.Is
            public void gb(Throwable th) {
                if (cHk.this.cHk != 0) {
                    cHk chk = cHk.this;
                    chk.setImageResource(chk.cHk);
                }
                (cHk.this.jK == null ? cHk.pFY : cHk.this.jK).gb(th);
            }
        };
        this.cHk = 0;
        this.Czi = new id();
        this.LQ = false;
        this.Is = false;
        this.Rct = true;
        this.Db = new HashSet();
        this.pn = new HashSet();
        this.ZMn = new Handler(Looper.getMainLooper());
        this.fw = 0;
        this.CJb = 0L;
        this.ixo = new Runnable() { // from class: com.bytedance.adsdk.pFY.cHk.4
            @Override // java.lang.Runnable
            public void run() {
                int unused = cHk.this.ED;
                int unused2 = cHk.this.bwT;
                if (cHk.this.ED > cHk.this.bwT) {
                    cHk.fw(cHk.this);
                    com.bytedance.adsdk.pFY.ax.ax.ax axVar = cHk.this.eo;
                    StringBuilder sb = new StringBuilder();
                    sb.append(cHk.this.ED);
                    axVar.gb(sb.toString());
                    cHk.this.invalidate();
                    cHk.this.kf();
                    return;
                }
                if (cHk.this.Wm < 0 || cHk.this.lw < 0) {
                    int unused3 = cHk.this.Wm;
                    int unused4 = cHk.this.lw;
                } else {
                    int unused5 = cHk.this.Wm;
                    cHk.this.gb();
                    cHk chk = cHk.this;
                    chk.setFrame(chk.Wm);
                    cHk.this.gb(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.pFY.cHk.4.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            if (cHk.this.getFrame() < cHk.this.lw - 1 || cHk.this.getFrame() >= cHk.this.lw + 2) {
                                return;
                            }
                            int unused6 = cHk.this.lw;
                            cHk.this.pFY(this);
                            cHk.this.cHk();
                        }
                    });
                }
                if ((!TextUtils.isEmpty(cHk.this.lK) || (cHk.this.rpe != null && cHk.this.rpe.length() > 0)) && cHk.this.OR != null) {
                    pFY unused6 = cHk.this.OR;
                    String unused7 = cHk.this.lK;
                    JSONArray unused8 = cHk.this.rpe;
                }
            }
        };
        Ofk();
    }

    private com.bytedance.adsdk.pFY.ax.ax.ax ax(String str) {
        com.bytedance.adsdk.pFY.ax.ax.pFY pFY2;
        id idVar = this.Czi;
        if (idVar == null || (pFY2 = idVar.pFY()) == null) {
            return null;
        }
        return gb(pFY2, str);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof id) && ((id) drawable).cHk() == BPf.SOFTWARE) {
            this.Czi.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        id idVar = this.Czi;
        if (drawable2 == idVar) {
            super.invalidateDrawable(idVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && this.Is) {
            this.Czi.Is();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        YM();
        Handler handler = this.BPf;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ax();
        pFY();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        ax axVar = new ax(super.onSaveInstanceState());
        axVar.gb = this.Ofk;
        axVar.pFY = this.id;
        axVar.ax = this.Czi.OR();
        axVar.gq = this.Czi.bwT();
        axVar.jK = this.Czi.gq();
        axVar.cHk = this.Czi.CJb();
        axVar.Czi = this.Czi.eo();
        return axVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int[][] iArr;
        com.bytedance.adsdk.pFY.ax.ax.gb gbVarGb = gb(motionEvent);
        if (gbVarGb != null) {
            String strId = gbVarGb.id();
            if (gbVarGb instanceof com.bytedance.adsdk.pFY.ax.ax.pFY) {
                if (getGlobalConfig() != null && getGlobalConfig().gb == 1) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            }
            if (strId != null && strId.startsWith("CSJCLOSE")) {
                YM();
            }
            LQ lqGb = gb(gbVarGb.jK());
            if (lqGb != null && motionEvent.getAction() == 1) {
                gb(strId, lqGb.jK(), lqGb.Czi());
                int[][] iArrCHk = lqGb.cHk();
                if (iArrCHk != null) {
                    gb(iArrCHk);
                } else if (getGlobalEvent() != null && (iArr = getGlobalEvent().pFY) != null) {
                    gb(iArr);
                }
            }
            if (strId != null && strId.startsWith("CSJNTP")) {
                return false;
            }
            return super.onTouchEvent(motionEvent);
        }
        if (getGlobalConfig() != null && getGlobalConfig().gb == 1) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        Db();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        Db();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        Db();
        super.setImageResource(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(long j) {
        Map<String, Object> map;
        Czi.gb globalConfig = getGlobalConfig();
        if (this.pst != null) {
            HashMap map2 = new HashMap();
            map2.put("duration", Long.valueOf(j));
            if (globalConfig == null || (map = globalConfig.pFY) == null || map.isEmpty()) {
                return;
            }
            map2.putAll(globalConfig.pFY);
        }
    }

    public void setAnimation(String str) {
        this.Ofk = str;
        this.id = 0;
        setCompositionTask(pFY(str));
    }

    public void ax() {
        this.Czi.fw();
    }

    private LQ gb(String str) {
        id idVar;
        Czi cziLK;
        Map<String, LQ> mapYM;
        if (TextUtils.isEmpty(str) || (idVar = this.Czi) == null || (cziLK = idVar.lK()) == null || (mapYM = cziLK.YM()) == null) {
            return null;
        }
        return mapYM.get(str);
    }

    public boolean gq() {
        return this.Czi.ED();
    }

    private void pFY(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 < f && f4 < f2) {
            matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
            return;
        }
        if (f3 / f4 >= f / f2) {
            float f5 = f / f3;
            matrix.preScale(f5, f5);
            matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
        } else {
            float f6 = f2 / f4;
            matrix.preScale(f6, f6);
            matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
        }
    }

    private void gb(int[][] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        try {
            int[] iArr2 = iArr[0];
            int i = iArr2[0];
            final int i2 = iArr2[1];
            if (i < 0 || i2 < 0) {
                return;
            }
            "--==--- inel enter, play anim, startframe: ".concat(String.valueOf(i));
            YM();
            gb();
            setFrame(i);
            gb(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.pFY.cHk.12
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (cHk.this.getFrame() < i2 - 1 || cHk.this.getFrame() >= i2 + 2) {
                        return;
                    }
                    cHk.this.getFrame();
                    cHk.this.pFY(this);
                    cHk.this.cHk();
                }
            });
        } catch (Throwable unused) {
        }
    }

    private Db<Czi> pFY(final String str) {
        if (isInEditMode()) {
            return new Db<>(new Callable<Rct<Czi>>() { // from class: com.bytedance.adsdk.pFY.cHk.2
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
                public Rct<Czi> call() throws Exception {
                    return cHk.this.Rct ? Ofk.ax(cHk.this.getContext(), str) : Ofk.ax(cHk.this.getContext(), str, null);
                }
            }, true);
        }
        return this.Rct ? Ofk.pFY(getContext(), str) : Ofk.pFY(getContext(), str, (String) null);
    }

    public void pFY(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.Czi.pFY(animatorUpdateListener);
    }

    private void gb(String str, String str2, JSONArray jSONArray) {
        Czi.pFY globalEvent = getGlobalEvent();
        if (globalEvent != null && str != null) {
            if (TextUtils.isEmpty(str2) && !str.contains("CSJNO")) {
                str2 = globalEvent.gb;
            }
            if ((jSONArray == null || jSONArray.length() <= 0) && !str.contains("CSJLELNO")) {
                jSONArray = globalEvent.ax;
            }
        }
        if (!TextUtils.isEmpty(str2) || jSONArray == null) {
            return;
        }
        jSONArray.length();
    }

    public void pFY() {
        this.Czi.ZMn();
    }

    public void pFY(Animator.AnimatorListener animatorListener) {
        this.Czi.pFY(animatorListener);
    }

    private com.bytedance.adsdk.pFY.ax.ax.gb gb(MotionEvent motionEvent) {
        com.bytedance.adsdk.pFY.ax.ax.pFY pFY2;
        id idVar = this.Czi;
        if (idVar == null || (pFY2 = idVar.pFY()) == null) {
            return null;
        }
        return gb(pFY2, motionEvent);
    }

    private com.bytedance.adsdk.pFY.ax.ax.gb gb(com.bytedance.adsdk.pFY.ax.ax.pFY pfy, MotionEvent motionEvent) {
        com.bytedance.adsdk.pFY.ax.ax.gb gbVarGb;
        for (com.bytedance.adsdk.pFY.ax.ax.gb gbVar : pfy.Rct()) {
            if (gbVar instanceof com.bytedance.adsdk.pFY.ax.ax.pFY) {
                if (gbVar.Ofk() && gbVar.cHk() > 0.0f) {
                    RectF rectF = new RectF();
                    gbVar.gb(rectF, gbVar.gq(), true);
                    if (rectF.width() >= 3.0f && rectF.height() >= 3.0f && (gbVarGb = gb((com.bytedance.adsdk.pFY.ax.ax.pFY) gbVar, motionEvent)) != null) {
                        return gbVarGb;
                    }
                }
            } else if (gbVar.Ofk() && gbVar.cHk() > 0.0f) {
                RectF rectF2 = new RectF();
                id idVar = this.Czi;
                if (idVar != null && idVar.Czi()) {
                    gbVar.gb(rectF2, gbVar.gq(), true);
                    RectF rectFPst = this.Czi.pst();
                    if (rectFPst != null) {
                        gb(rectF2, rectFPst);
                    }
                } else {
                    RectF rectF3 = new RectF();
                    gbVar.gb(rectF3, gbVar.gq(), true);
                    pFY(rectF2, rectF3);
                }
                if (gb(motionEvent, rectF2)) {
                    return gbVar;
                }
            }
        }
        return null;
    }

    private boolean gb(MotionEvent motionEvent, RectF rectF) {
        if (motionEvent != null && rectF != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x >= rectF.left && x <= rectF.right && y >= rectF.top && y <= rectF.bottom) {
                return true;
            }
        }
        return false;
    }

    private void gb(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float fWidth = rectF2.width();
        float fHeight = rectF2.height();
        if (width == 0.0f || height == 0.0f || fWidth == 0.0f || fHeight == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i = AnonymousClass5.gb[getScaleType().ordinal()];
        if (i == 1) {
            gb(matrix, width, height, fWidth, fHeight);
        } else if (i == 2) {
            pFY(matrix, width, height, fWidth, fHeight);
        } else if (i == 3) {
            ax(matrix, width, height, fWidth, fHeight);
        } else if (i == 4) {
            gq(matrix, width, height, fWidth, fHeight);
        }
        matrix.mapRect(rectF);
    }

    private void gb(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 / f4 >= f / f2) {
            float f5 = f2 / f4;
            matrix.preScale(f5, f5);
            matrix.postTranslate(-(((f3 * f5) - f) / 2.0f), 0.0f);
        } else {
            float f6 = f / f3;
            matrix.preScale(f6, f6);
            matrix.postTranslate(0.0f, -(((f4 * f6) - f2) / 2.0f));
        }
    }

    public void gb(boolean z, Context context) {
        this.Czi.gb(z, context);
    }

    private Db<Czi> gb(final int i) {
        if (isInEditMode()) {
            return new Db<>(new Callable<Rct<Czi>>() { // from class: com.bytedance.adsdk.pFY.cHk.13
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
                public Rct<Czi> call() throws Exception {
                    return cHk.this.Rct ? Ofk.pFY(cHk.this.getContext(), i) : Ofk.pFY(cHk.this.getContext(), i, (String) null);
                }
            }, true);
        }
        return this.Rct ? Ofk.gb(getContext(), i) : Ofk.gb(getContext(), i, (String) null);
    }

    public void gb(String str, String str2) {
        gb(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void gb(InputStream inputStream, String str) {
        setCompositionTask(Ofk.gb(inputStream, str));
    }

    private com.bytedance.adsdk.pFY.ax.ax.ax gb(com.bytedance.adsdk.pFY.ax.ax.pFY pfy, String str) {
        for (com.bytedance.adsdk.pFY.ax.ax.gb gbVar : pfy.Rct()) {
            if (gbVar instanceof com.bytedance.adsdk.pFY.ax.ax.pFY) {
                com.bytedance.adsdk.pFY.ax.ax.ax axVarGb = gb((com.bytedance.adsdk.pFY.ax.ax.pFY) gbVar, str);
                if (axVarGb != null) {
                    return axVarGb;
                }
            } else if (TextUtils.equals(str, gbVar.id()) && (gbVar instanceof com.bytedance.adsdk.pFY.ax.ax.ax)) {
                return (com.bytedance.adsdk.pFY.ax.ax.ax) gbVar;
            }
        }
        return null;
    }

    public void gb() {
        if (this.CJb == 0) {
            this.CJb = SystemClock.elapsedRealtime();
        }
        this.Db.add(gq.PLAY_OPTION);
        this.Czi.Is();
    }

    public void gb(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.Czi.gb(animatorUpdateListener);
    }

    public void gb(Animator.AnimatorListener animatorListener) {
        this.Czi.gb(animatorListener);
    }

    public void gb(boolean z) {
        this.Czi.jK(z ? -1 : 0);
    }

    public Bitmap gb(String str, Bitmap bitmap) {
        return this.Czi.gb(str, bitmap);
    }

    private void gb(float f, boolean z) {
        if (z) {
            this.Db.add(gq.SET_PROGRESS);
        }
        this.Czi.gq(f);
    }
}
