package com.novelah.page.common;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class NewsRefreshHeadView extends FrameLayout implements RefreshHeader {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f8626IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ObjectAnimator f8627L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public float f8628LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public TextView f8629ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ImageView f8630;

    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NewsRefreshHeadView.this.Ilil();
        }
    }

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NewsRefreshHeadView.this.Ilil();
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NewsRefreshHeadView.this.m7532IL();
        }
    }

    public NewsRefreshHeadView(@NonNull Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    @NonNull
    public View getView() {
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public boolean isSupportHorizontalDrag() {
        return false;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onHorizontalDrag(float f, int i, int i2) {
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onInitialized(RefreshKernel refreshKernel, int i, int i2) {
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onReleased(RefreshLayout refreshLayout, int i, int i2) {
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public void setPrimaryColors(int... iArr) {
    }

    /* JADX INFO: renamed from: com.novelah.page.common.NewsRefreshHeadView$I丨L, reason: invalid class name */
    public static /* synthetic */ class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f27839IL1Iii;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f27839IL1Iii = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27839IL1Iii[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27839IL1Iii[RefreshState.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27839IL1Iii[RefreshState.ReleaseToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public NewsRefreshHeadView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void Ilil() {
        ObjectAnimator objectAnimator = this.f8627L11;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.f8630.setRotation(0.0f);
        this.f8626IIiI = false;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m7532IL() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f8630, "rotation", 0.0f, 360.0f);
        this.f8627L11 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(500L);
        this.f8627L11.setInterpolator(new LinearInterpolator());
        this.f8627L11.setRepeatCount(-1);
        this.f8627L11.setRepeatMode(1);
        this.f8627L11.start();
        this.f8626IIiI = true;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    @NonNull
    public p223LL1L11.ILil getSpinnerStyle() {
        return p223LL1L11.ILil.f19673IL;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public int onFinish(RefreshLayout refreshLayout, boolean z) {
        postDelayed(new I1I(), 0L);
        return 0;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        boolean z2 = this.f8626IIiI;
        if (z2) {
            return;
        }
        if (z) {
            float f2 = f * 360.0f;
            this.f8628LlIl = f2;
            this.f8630.setRotation(f2);
            return;
        }
        float f3 = f * 360.0f;
        this.f8628LlIl = f3;
        if (!z2) {
            this.f8630.setRotation(f3);
        }
        if (i == 0) {
            postDelayed(new IL1Iii(), 0L);
        }
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onStartAnimator(RefreshLayout refreshLayout, int i, int i2) {
        post(new ILil());
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshHeader, com.scwang.smart.refresh.layout.api.RefreshComponent, p001I1ILII1.InterfaceC1155il
    public void onStateChanged(RefreshLayout refreshLayout, RefreshState refreshState, RefreshState refreshState2) {
        int i = IL.f27839IL1Iii[refreshState2.ordinal()];
        if (i == 1 || i == 2) {
            this.f8629ill.setText(R$string.pull_text);
        } else if (i == 3) {
            this.f8629ill.setText(R$string.find_text);
        } else {
            if (i != 4) {
                return;
            }
            this.f8629ill.setText(R$string.freed_text);
        }
    }

    public NewsRefreshHeadView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8628LlIl = 0.0f;
        this.f8626IIiI = false;
        I1I(context);
    }

    public final void I1I(Context context) {
        LayoutInflater.from(context).inflate(R$layout.view_news_refresh_head, this);
        this.f8629ill = (TextView) findViewById(R$id.tv_hint);
        this.f8630 = (ImageView) findViewById(R$id.iv_logo);
    }
}
