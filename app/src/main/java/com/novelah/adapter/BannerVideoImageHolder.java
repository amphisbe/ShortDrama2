package com.novelah.adapter;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$id;
import com.novelah.widget.ExposureLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/novelah/adapter/BannerVideoImageHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "imageView", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "setImageView", "(Landroid/widget/ImageView;)V", "exposureLayout", "Lcom/novelah/widget/ExposureLayout;", "getExposureLayout", "()Lcom/novelah/widget/ExposureLayout;", "setExposureLayout", "(Lcom/novelah/widget/ExposureLayout;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BannerVideoImageHolder extends RecyclerView.ViewHolder {

    @NotNull
    private ExposureLayout exposureLayout;

    @NotNull
    private ImageView imageView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerVideoImageHolder(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.imageView = (ImageView) view.findViewById(R$id.banner_image);
        this.exposureLayout = (ExposureLayout) view.findViewById(R$id.exposureLayout);
    }

    @NotNull
    public final ExposureLayout getExposureLayout() {
        return this.exposureLayout;
    }

    @NotNull
    public final ImageView getImageView() {
        return this.imageView;
    }

    public final void setExposureLayout(@NotNull ExposureLayout exposureLayout) {
        Intrinsics.checkNotNullParameter(exposureLayout, "<set-?>");
        this.exposureLayout = exposureLayout;
    }

    public final void setImageView(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.imageView = imageView;
    }
}
