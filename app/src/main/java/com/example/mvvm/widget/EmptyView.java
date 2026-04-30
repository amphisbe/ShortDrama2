package com.example.mvvm.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import com.example.mvvm.R$color;
import com.example.mvvm.R$id;
import com.example.mvvm.R$layout;
import com.example.mvvm.R$mipmap;
import com.example.mvvm.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000bH\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/example/mvvm/widget/EmptyView;", "Landroid/widget/LinearLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "ivEmpty", "Landroid/widget/ImageView;", "tvEmpty", "Landroid/widget/TextView;", "icon", "", "textRes", "setEmptyInfo", "", "textColor", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmptyView extends LinearLayout {
    private int icon;

    @NotNull
    private ImageView ivEmpty;
    private int textRes;

    @NotNull
    private TextView tvEmpty;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.icon = R$mipmap.icon_empty;
        this.textRes = R$string.empty_text;
        LayoutInflater.from(context).inflate(R$layout.layout_empty_view, this);
        this.ivEmpty = (ImageView) findViewById(R$id.ivEmpty);
        this.tvEmpty = (TextView) findViewById(R$id.tvEmpty);
    }

    public static /* synthetic */ void setEmptyInfo$default(EmptyView emptyView, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = R$mipmap.icon_empty;
        }
        if ((i4 & 2) != 0) {
            i2 = R$string.empty_text;
        }
        if ((i4 & 4) != 0) {
            i3 = R$color.grey_AAAAAA;
        }
        emptyView.setEmptyInfo(i, i2, i3);
    }

    @RequiresApi(26)
    public final void setEmptyInfo(int icon, int textRes, int textColor) {
        this.icon = icon;
        this.textRes = textRes;
        ImageView imageView = this.ivEmpty;
        if (imageView != null) {
            imageView.setImageResource(icon);
        }
        TextView textView = this.tvEmpty;
        if (textView != null) {
            textView.setText(getContext().getString(textRes));
        }
    }
}
