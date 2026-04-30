package com.novelah.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0006\u0010\u0013\u001a\u00020\u0011J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/novelah/widget/GrabPointsNextSuperView;", "Landroid/widget/FrameLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "oneView", "Landroid/view/View;", "twoView", "threeView", "rootView", "isRTL", "", "()Z", "onAttachedToWindow", "", "prepareInitialState", "startAnimation", "playEnterAnimation", "w", "", "duration", "", "playExitAnimation", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGrabPointsNextSuperView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabPointsNextSuperView.kt\ncom/novelah/widget/GrabPointsNextSuperView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,137:1\n67#2,4:138\n37#2,2:142\n55#2:144\n72#2:145\n*S KotlinDebug\n*F\n+ 1 GrabPointsNextSuperView.kt\ncom/novelah/widget/GrabPointsNextSuperView\n*L\n48#1:138,4\n48#1:142,2\n48#1:144\n48#1:145\n*E\n"})
public final class GrabPointsNextSuperView extends FrameLayout {

    @NotNull
    private final View oneView;

    @NotNull
    private final View rootView;

    @NotNull
    private final View threeView;

    @NotNull
    private final View twoView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GrabPointsNextSuperView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ GrabPointsNextSuperView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final void playEnterAnimation(float w, long duration) {
        this.rootView.setVisibility(0);
        this.oneView.animate().translationX(0.0f).alpha(1.0f).setDuration(duration).setInterpolator(new DecelerateInterpolator()).start();
        this.threeView.animate().translationX(0.0f).alpha(1.0f).setDuration(duration).setInterpolator(new DecelerateInterpolator()).start();
        this.twoView.animate().translationX(0.0f).alpha(1.0f).setDuration(duration).setInterpolator(new DecelerateInterpolator()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playExitAnimation$lambda$2(GrabPointsNextSuperView grabPointsNextSuperView) {
        grabPointsNextSuperView.rootView.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GrabPointsNextSuperView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_grab_points_next_super_layout, (ViewGroup) this, true);
        this.oneView = findViewById(R$id.oneView);
        this.twoView = findViewById(R$id.twoView);
        this.threeView = findViewById(R$id.threeView);
        View viewFindViewById = findViewById(R$id.rootView);
        this.rootView = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }

    private final boolean isRTL() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playExitAnimation(float w, long duration) {
        float f;
        if (isRTL()) {
            f = w;
        } else {
            f = -w;
        }
        if (isRTL()) {
            w = -w;
        }
        this.oneView.animate().translationX(f).alpha(0.0f).setDuration(duration).setInterpolator(new AccelerateInterpolator()).start();
        this.threeView.animate().translationX(f).alpha(0.0f).setDuration(duration).setInterpolator(new AccelerateInterpolator()).start();
        this.twoView.animate().translationX(w).alpha(0.0f).setDuration(duration).setInterpolator(new AccelerateInterpolator()).withEndAction(new Runnable() { // from class: com.novelah.widget.llliI
            @Override // java.lang.Runnable
            public final void run() {
                GrabPointsNextSuperView.playExitAnimation$lambda$2(this.f13773ill);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareInitialState() {
        float f;
        float width = getWidth();
        if (isRTL()) {
            f = width;
        } else {
            f = -width;
        }
        if (isRTL()) {
            width = -width;
        }
        this.oneView.setTranslationX(f);
        this.threeView.setTranslationX(f);
        this.twoView.setTranslationX(width);
        this.oneView.setAlpha(0.0f);
        this.twoView.setAlpha(0.0f);
        this.threeView.setAlpha(0.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isLaidOut() && !isLayoutRequested()) {
            prepareInitialState();
        } else {
            addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.novelah.widget.GrabPointsNextSuperView$onAttachedToWindow$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top2, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    view.removeOnLayoutChangeListener(this);
                    this.this$0.prepareInitialState();
                }
            });
        }
    }

    public final void startAnimation() {
        final float width = getWidth();
        final long j = 1000;
        playEnterAnimation(width, 1000L);
        postDelayed(new Runnable() { // from class: com.novelah.widget.I11L
            @Override // java.lang.Runnable
            public final void run() {
                this.f13189ill.playExitAnimation(width, j);
            }
        }, 2500L);
    }
}
