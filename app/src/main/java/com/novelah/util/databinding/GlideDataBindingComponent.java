package com.novelah.util.databinding;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Dimension;
import androidx.databinding.BindingAdapter;
import com.bumptech.glide.ILil;
import com.bumptech.glide.IiL;
import com.novelah.App;
import com.safedk.android.analytics.brandsafety.m;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p039L11.L111;
import p039L11.Ll1;
import p184li11.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00012\b\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0002\u0010\rJ$\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00012\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J3\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00012\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0002\u0010\rJ$\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00012\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J5\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0002\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/novelah/util/databinding/GlideDataBindingComponent;", "", "<init>", "()V", "loadImageCornerWithHolder", "", "v", "Landroid/widget/ImageView;", "url", "holder", "Landroid/graphics/drawable/Drawable;", "corner", "", "(Landroid/widget/ImageView;Ljava/lang/Object;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;)V", "loadImageCircle", "loadImageWithHolder", "loadGifCircle", "loadGifWithHolder", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GlideDataBindingComponent {

    @NotNull
    public static final GlideDataBindingComponent INSTANCE = new GlideDataBindingComponent();

    @BindingAdapter(requireAll = false, value = {"gifCircle", "holder"})
    @JvmStatic
    public static final void loadGifCircle(@NotNull ImageView v, @Nullable Object url, @Nullable Drawable holder) {
        Intrinsics.checkNotNullParameter(v, "v");
        ((IiL) ((IiL) ILil.I11li1(v.getContext()).m4204IL().m4199iIIi1(url).m13971IL()).m13987iILiiLl(holder)).m4194iLI(v);
    }

    @BindingAdapter(requireAll = false, value = {"gif", "holder", "corner"})
    @JvmStatic
    public static final void loadGifWithHolder(@NotNull ImageView v, @Nullable Object url, @Nullable Drawable holder, @Nullable Integer corner) {
        Intrinsics.checkNotNullParameter(v, "v");
        IL1Iii iL1IiiM13987iILiiLl = ILil.I11li1(v.getContext()).m4204IL().m4199iIIi1(url).m13987iILiiLl(holder);
        Intrinsics.checkNotNullExpressionValue(iL1IiiM13987iILiiLl, "placeholder(...)");
        IiL iiL = (IiL) iL1IiiM13987iILiiLl;
        if (corner != null) {
            iiL.m14002ili(new Ll1(), new L111((int) (corner.intValue() * App.INSTANCE.getInstance().getResources().getDisplayMetrics().density)));
        }
        iiL.m4194iLI(v);
    }

    public static /* synthetic */ void loadGifWithHolder$default(ImageView imageView, Object obj, Drawable drawable, Integer num, int i, Object obj2) {
        if ((i & 4) != 0) {
            drawable = null;
        }
        loadGifWithHolder(imageView, obj, drawable, num);
    }

    @BindingAdapter(requireAll = false, value = {"imgCircle", "holder"})
    @JvmStatic
    public static final void loadImageCircle(@NotNull ImageView v, @Nullable Object url, @Nullable Drawable holder) {
        Intrinsics.checkNotNullParameter(v, "v");
        ((IiL) ((IiL) ILil.I11li1(v.getContext()).m4209lIiI(url).m13971IL()).m13987iILiiLl(holder)).m4194iLI(v);
    }

    @BindingAdapter(requireAll = false, value = {"imgCorner", "holder", "corner"})
    @Deprecated(message = "使用imgCircle或img替换")
    @JvmStatic
    public static final void loadImageCornerWithHolder(@NotNull ImageView v, @Nullable Object url, @Nullable Drawable holder, @Dimension @Nullable Integer corner) {
        Intrinsics.checkNotNullParameter(v, "v");
        IL1Iii iL1IiiM13987iILiiLl = ILil.I11li1(v.getContext()).m4209lIiI(url).m13987iILiiLl(holder);
        Intrinsics.checkNotNullExpressionValue(iL1IiiM13987iILiiLl, "placeholder(...)");
        IiL iiL = (IiL) iL1IiiM13987iILiiLl;
        if (corner == null) {
        }
        iiL.m4194iLI(v);
    }

    @BindingAdapter(requireAll = false, value = {m.t, "holder", "corner"})
    @JvmStatic
    public static final void loadImageWithHolder(@NotNull ImageView v, @Nullable Object url, @Nullable Drawable holder, @Nullable Integer corner) {
        Intrinsics.checkNotNullParameter(v, "v");
        IL1Iii iL1IiiM13987iILiiLl = ILil.I11li1(v.getContext()).m4209lIiI(url).m13987iILiiLl(holder);
        Intrinsics.checkNotNullExpressionValue(iL1IiiM13987iILiiLl, "placeholder(...)");
        IiL iiL = (IiL) iL1IiiM13987iILiiLl;
        if (corner != null) {
            iiL.m14002ili(new Ll1(), new L111((int) (corner.intValue() * App.INSTANCE.getInstance().getResources().getDisplayMetrics().density)));
        }
        iiL.m4194iLI(v);
    }

    private GlideDataBindingComponent() {
    }
}
