package com.novelah.util;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.IiL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r¨\u0006\u0014"}, d2 = {"Lcom/novelah/util/BlurUtils;", "", "<init>", "()V", "loadBlurImage", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "imageUrl", "", "imageView", "Landroid/widget/ImageView;", "radius", "", "sampling", "alphaProgress", "", "calculateAlphaForImageView", "scrollY", "maxDistance", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BlurUtils {

    @NotNull
    public static final BlurUtils INSTANCE = new BlurUtils();

    public final float calculateAlphaForImageView(int scrollY, int maxDistance) {
        return RangesKt.coerceIn(1.0f - (scrollY / maxDistance), 0.0f, 1.0f);
    }

    public static /* synthetic */ float calculateAlphaForImageView$default(BlurUtils blurUtils, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 200;
        }
        return blurUtils.calculateAlphaForImageView(i, i2);
    }

    public static /* synthetic */ void loadBlurImage$default(BlurUtils blurUtils, Context context, String str, ImageView imageView, int i, int i2, float f, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i = 25;
        }
        int i4 = i;
        if ((i3 & 16) != 0) {
            i2 = 2;
        }
        int i5 = i2;
        if ((i3 & 32) != 0) {
            f = 1.0f;
        }
        blurUtils.loadBlurImage(context, str, imageView, i4, i5, f);
    }

    public final void loadBlurImage(@NotNull Context context, @Nullable String imageUrl, @NotNull ImageView imageView, int radius, int sampling, float alphaProgress) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (imageUrl == null || imageUrl.length() == 0) {
            imageView.setVisibility(8);
            return;
        }
        try {
            ((IiL) ((IiL) ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(context).m4203ILl(imageUrl).m139951(0)).Lil(0)).m13981iI1LI(400, 200)).m13976L11I(p143l1IIi1.ILL.f16769IL)).m13978iI1L1Ll(new p281l1i1L.ILil(radius, sampling))).m4194iLI(imageView);
            imageView.setAlpha(alphaProgress);
            imageView.setVisibility(0);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setVisibility(8);
        }
    }

    private BlurUtils() {
    }
}
