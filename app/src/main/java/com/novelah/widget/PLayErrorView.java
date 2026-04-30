package com.novelah.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.VideoPlayErrorLayerBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u000fR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/novelah/widget/PLayErrorView;", "Landroid/widget/RelativeLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/novelah/storyon/databinding/VideoPlayErrorLayerBinding;", "initView", "", "showError", "showPasue", "showNothing", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PLayErrorView extends RelativeLayout {
    private VideoPlayErrorLayerBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PLayErrorView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    public final void showError() {
        VideoPlayErrorLayerBinding videoPlayErrorLayerBinding = this.binding;
        VideoPlayErrorLayerBinding videoPlayErrorLayerBinding2 = null;
        if (videoPlayErrorLayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            videoPlayErrorLayerBinding = null;
        }
        videoPlayErrorLayerBinding.f12688L11.setVisibility(0);
        VideoPlayErrorLayerBinding videoPlayErrorLayerBinding3 = this.binding;
        if (videoPlayErrorLayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            videoPlayErrorLayerBinding2 = videoPlayErrorLayerBinding3;
        }
        videoPlayErrorLayerBinding2.f12691.setVisibility(4);
    }

    public final void showNothing() {
        VideoPlayErrorLayerBinding videoPlayErrorLayerBinding = this.binding;
        VideoPlayErrorLayerBinding videoPlayErrorLayerBinding2 = null;
        if (videoPlayErrorLayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            videoPlayErrorLayerBinding = null;
        }
        videoPlayErrorLayerBinding.f12688L11.setVisibility(4);
        VideoPlayErrorLayerBinding videoPlayErrorLayerBinding3 = this.binding;
        if (videoPlayErrorLayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            videoPlayErrorLayerBinding2 = videoPlayErrorLayerBinding3;
        }
        videoPlayErrorLayerBinding2.f12691.setVisibility(4);
    }

    public final void showPasue() {
        VideoPlayErrorLayerBinding videoPlayErrorLayerBinding = this.binding;
        VideoPlayErrorLayerBinding videoPlayErrorLayerBinding2 = null;
        if (videoPlayErrorLayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            videoPlayErrorLayerBinding = null;
        }
        videoPlayErrorLayerBinding.f12688L11.setVisibility(4);
        VideoPlayErrorLayerBinding videoPlayErrorLayerBinding3 = this.binding;
        if (videoPlayErrorLayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            videoPlayErrorLayerBinding2 = videoPlayErrorLayerBinding3;
        }
        videoPlayErrorLayerBinding2.f12691.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PLayErrorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    private final void initView(Context context) {
        this.binding = VideoPlayErrorLayerBinding.bind(LayoutInflater.from(context).inflate(R$layout.video_play_error_layer, (ViewGroup) this, true));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PLayErrorView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }
}
