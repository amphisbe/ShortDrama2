package com.novelah.widget.videodragview;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.example.mvvm.mmkv.MMKVUtils;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.storyon.R$styleable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class VideoDragView extends RelativeLayout {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f13835I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f13836IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public float f13837ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public float f13838L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f29105LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public float f13839LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public float f29106i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public IL1Iii f13840iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public float f29107iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f13841ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f13842ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f13843lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public float f13844li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public float f13845;

    public interface IL1Iii {
        void onDragCanShowBottom(View view);

        void onDragGone(View view, Boolean bool, float f, float f2);

        void onDragOverlapBottom(View view, Boolean bool);

        void onDragShowAll(View view);

        void onDragTouchDown(View view);
    }

    public VideoDragView(Context context) {
        this(context, null);
    }

    public VideoDragView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean getOverlapState() {
        return MMKVUtils.INSTANCE.getBoolean(SpKeyConstantKt.OPERATE_VIDEO_DRAG_STATE, false);
    }

    public final void I1I() {
        if (Build.VERSION.SDK_INT >= 26) {
            ((Vibrator) getContext().getSystemService("vibrator")).vibrate(VibrationEffect.createOneShot(100L, -1));
        } else {
            ((Vibrator) getContext().getSystemService("vibrator")).vibrate(100L);
        }
    }

    public void IL1Iii(int i, int i2, int i3, int i4) {
        this.f13836IIiI = i;
        this.f13843lliiI1 = i2;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        layoutParams.topMargin = i2;
        layoutParams.setMarginStart(i);
        setLayoutParams(layoutParams);
    }

    public void ILil(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.DragView);
        this.f13845 = typedArrayObtainStyledAttributes.getDimension(0, this.f13842ill);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getmLeft() {
        return this.f13836IIiI;
    }

    public int getmTop() {
        return this.f13843lliiI1;
    }

    public void setVideoDragViewListener(IL1Iii iL1Iii) {
        this.f13840iI1iI = iL1Iii;
    }

    public VideoDragView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13842ill = 40;
        this.f29105LLL = false;
        this.f13841ili11 = 0;
        ILil(context, attributeSet);
        setFocusableInTouchMode(true);
        setClickable(true);
        setFocusable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2) {
                float fAbs = Math.abs(motionEvent.getX() - this.f13837ILLIi);
                float fAbs2 = Math.abs(motionEvent.getY() - this.f13844li11);
                if (fAbs > 10.0f || fAbs2 > 10.0f) {
                    return true;
                }
            }
        } else {
            this.f13835I1L11L = getOverlapState();
            this.f13837ILLIi = motionEvent.getX();
            this.f13844li11 = motionEvent.getY();
            this.f29107iIilII1 = getLeft();
            this.f29106i1 = getTop();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0299  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instruction units count: 714
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.videodragview.VideoDragView.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
