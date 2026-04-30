package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import java.util.ArrayList;
import java.util.Iterator;
import p131iI1II.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class PartShadowContainer extends FrameLayout {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public IL1Iii f8306IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public float f8307L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public float f8308LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ArrayList f8309ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public BasePopupView f8310;

    public PartShadowContainer(@NonNull Context context) {
        super(context);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View childAt = getChildAt(0);
        int[] iArr = new int[2];
        childAt.getLocationInWindow(iArr);
        int i = iArr[0];
        if (!lLi1LL.I11li1(motionEvent.getRawX(), motionEvent.getRawY(), new Rect(i, iArr[1], childAt.getMeasuredWidth() + i, iArr[1] + childAt.getMeasuredHeight()))) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f8307L11 = motionEvent.getX();
                this.f8308LlIl = motionEvent.getY();
            } else if (action == 1 || action == 2 || action == 3) {
                if (((float) Math.sqrt(Math.pow(motionEvent.getX() - this.f8307L11, 2.0d) + Math.pow(motionEvent.getY() - this.f8308LlIl, 2.0d))) < ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    ArrayList arrayList = this.f8309ill;
                    if (arrayList == null || arrayList.isEmpty()) {
                        IL1Iii iL1Iii = this.f8306IIiI;
                        if (iL1Iii != null) {
                            iL1Iii.IL1Iii();
                        }
                    } else {
                        Iterator it = this.f8309ill.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (lLi1LL.I11li1(motionEvent.getRawX(), motionEvent.getRawY(), (Rect) it.next())) {
                                    break;
                                }
                            } else {
                                IL1Iii iL1Iii2 = this.f8306IIiI;
                                if (iL1Iii2 != null) {
                                    iL1Iii2.IL1Iii();
                                }
                            }
                        }
                    }
                }
                this.f8307L11 = 0.0f;
                this.f8308LlIl = 0.0f;
            }
        }
        return true;
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setOnClickOutsideListener(IL1Iii iL1Iii) {
        this.f8306IIiI = iL1Iii;
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
