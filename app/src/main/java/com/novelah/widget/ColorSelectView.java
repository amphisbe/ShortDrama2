package com.novelah.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\nR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/novelah/widget/ColorSelectView;", "Landroid/widget/RelativeLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "isSelect", "", "()Z", "setSelect", "(Z)V", "enumType", "", "getEnumType", "()I", "setEnumType", "(I)V", "iv_select", "Landroid/widget/ImageView;", "ll_select_bg", "Landroid/widget/LinearLayout;", "initview", "", "updateUI", "setViewIsSelect", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ColorSelectView extends RelativeLayout {
    private int enumType;
    private boolean isSelect;
    private ImageView iv_select;
    private LinearLayout ll_select_bg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorSelectView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorSelectView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ColorSelectView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.isSelect = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.enumType = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        initview();
    }

    public final int getEnumType() {
        return this.enumType;
    }

    /* JADX INFO: renamed from: isSelect, reason: from getter */
    public final boolean getIsSelect() {
        return this.isSelect;
    }

    public final void setEnumType(int i) {
        this.enumType = i;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }

    public final void setViewIsSelect(boolean isSelect) {
        this.isSelect = isSelect;
        updateUI();
    }

    public final void updateUI() {
        boolean zIsDay = ReadSettingUtil.INSTANCE.isDay();
        LinearLayout linearLayout = null;
        ImageView imageView = null;
        ImageView imageView2 = null;
        ImageView imageView3 = null;
        ImageView imageView4 = null;
        LinearLayout linearLayout2 = null;
        LinearLayout linearLayout3 = null;
        LinearLayout linearLayout4 = null;
        LinearLayout linearLayout5 = null;
        LinearLayout linearLayout6 = null;
        LinearLayout linearLayout7 = null;
        if (this.isSelect) {
            ImageView imageView5 = this.iv_select;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iv_select");
                imageView5 = null;
            }
            imageView5.setVisibility(0);
            int i = this.enumType;
            if (i == 0) {
                LinearLayout linearLayout8 = this.ll_select_bg;
                if (linearLayout8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ll_select_bg");
                    linearLayout8 = null;
                }
                linearLayout8.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.shape_read_bg_gray_line));
                ImageView imageView6 = this.iv_select;
                if (imageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iv_select");
                } else {
                    imageView4 = imageView6;
                }
                imageView4.setImageResource(R$drawable.icon_hook_day);
                return;
            }
            if (i == 1) {
                LinearLayout linearLayout9 = this.ll_select_bg;
                if (linearLayout9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ll_select_bg");
                    linearLayout9 = null;
                }
                linearLayout9.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.shape_read_bg_yellow_line));
                ImageView imageView7 = this.iv_select;
                if (imageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iv_select");
                } else {
                    imageView3 = imageView7;
                }
                imageView3.setImageResource(R$drawable.icon_hook_yellow);
                return;
            }
            if (i == 2) {
                LinearLayout linearLayout10 = this.ll_select_bg;
                if (linearLayout10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ll_select_bg");
                    linearLayout10 = null;
                }
                linearLayout10.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.shape_read_bg_green_line));
                ImageView imageView8 = this.iv_select;
                if (imageView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iv_select");
                } else {
                    imageView2 = imageView8;
                }
                imageView2.setImageResource(R$drawable.icon_hook_day);
                return;
            }
            if (i != 3) {
                return;
            }
            LinearLayout linearLayout11 = this.ll_select_bg;
            if (linearLayout11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ll_select_bg");
                linearLayout11 = null;
            }
            linearLayout11.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.shape_read_bg_black_line));
            ImageView imageView9 = this.iv_select;
            if (imageView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iv_select");
            } else {
                imageView = imageView9;
            }
            imageView.setImageResource(R$drawable.icon_hook_night);
            return;
        }
        ImageView imageView10 = this.iv_select;
        if (imageView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_select");
            imageView10 = null;
        }
        imageView10.setVisibility(8);
        int i2 = this.enumType;
        if (i2 == 0) {
            if (zIsDay) {
                LinearLayout linearLayout12 = this.ll_select_bg;
                if (linearLayout12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ll_select_bg");
                } else {
                    linearLayout7 = linearLayout12;
                }
                linearLayout7.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.shape_read_bg_gray));
                return;
            }
            LinearLayout linearLayout13 = this.ll_select_bg;
            if (linearLayout13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ll_select_bg");
            } else {
                linearLayout = linearLayout13;
            }
            linearLayout.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.shape_read_bg_gray_night));
            return;
        }
        if (i2 == 1) {
            if (zIsDay) {
                LinearLayout linearLayout14 = this.ll_select_bg;
                if (linearLayout14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ll_select_bg");
                } else {
                    linearLayout5 = linearLayout14;
                }
                linearLayout5.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.shape_read_bg_yellow));
                return;
            }
            LinearLayout linearLayout15 = this.ll_select_bg;
            if (linearLayout15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ll_select_bg");
            } else {
                linearLayout6 = linearLayout15;
            }
            linearLayout6.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.shape_read_bg_yellow_night));
            return;
        }
        if (i2 == 2) {
            if (zIsDay) {
                LinearLayout linearLayout16 = this.ll_select_bg;
                if (linearLayout16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ll_select_bg");
                } else {
                    linearLayout3 = linearLayout16;
                }
                linearLayout3.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.shape_read_bg_green));
                return;
            }
            LinearLayout linearLayout17 = this.ll_select_bg;
            if (linearLayout17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ll_select_bg");
            } else {
                linearLayout4 = linearLayout17;
            }
            linearLayout4.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.shape_read_bg_green_night));
            return;
        }
        if (i2 != 3) {
            return;
        }
        ImageView imageView11 = this.iv_select;
        if (imageView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_select");
            imageView11 = null;
        }
        imageView11.setVisibility(0);
        ImageView imageView12 = this.iv_select;
        if (imageView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_select");
            imageView12 = null;
        }
        imageView12.setImageResource(R$drawable.icon_select_night);
        LinearLayout linearLayout18 = this.ll_select_bg;
        if (linearLayout18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ll_select_bg");
        } else {
            linearLayout2 = linearLayout18;
        }
        linearLayout2.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.shape_read_bg_black));
    }

    public final void initview() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.view_color_select, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.ll_select_bg = (LinearLayout) viewInflate.findViewById(R$id.ll_select_bg);
        this.iv_select = (ImageView) viewInflate.findViewById(R$id.iv_select);
        updateUI();
    }
}
