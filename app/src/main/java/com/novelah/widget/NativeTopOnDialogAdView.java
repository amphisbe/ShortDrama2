package com.novelah.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.novelah.storyon.R$id;
import com.ruite.ad.AdListPositionResponse;
import com.thinkup.core.api.ITUAdvertiserInfoOperate;
import com.thinkup.nativead.api.NativeAd;
import com.thinkup.nativead.api.TUNativeImageView;
import com.thinkup.nativead.api.TUNativeMaterial;
import com.thinkup.nativead.api.TUNativePrepareExInfo;
import com.thinkup.nativead.api.TUNativeView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"J*\u0010#\u001a\u00020\u001e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J\u0016\u0010*\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010+\u001a\u00020,R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/novelah/widget/NativeTopOnDialogAdView;", "Landroid/widget/FrameLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "native_cta", "Landroid/widget/Button;", "native_main_image", "native_title", "Landroid/widget/TextView;", "native_text", "native_icon_image", "rl_native_ad_panglr", "Landroid/widget/RelativeLayout;", "ad_options_view", "Landroid/widget/LinearLayout;", "at_native_ad_view", "Lcom/thinkup/nativead/api/TUNativeView;", "native_selfrender_view", "advertiser_textView", "native_ad_logo", "Lcom/thinkup/nativead/api/TUNativeImageView;", "setTopOnNativeAd", "", "pagNativeAd", "Lcom/thinkup/nativead/api/NativeAd;", "currentPLayAdResponse", "Lcom/ruite/ad/AdListPositionResponse;", "bindSelfRenderView", "adMaterial", "Lcom/thinkup/nativead/api/TUNativeMaterial;", "selfRenderView", "Landroid/view/View;", "nativePrepareInfo", "Lcom/thinkup/nativead/api/TUNativePrepareInfo;", "dip2px", "dipValue", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNativeTopOnDialogAdView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeTopOnDialogAdView.kt\ncom/novelah/widget/NativeTopOnDialogAdView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,332:1\n1#2:333\n*E\n"})
public final class NativeTopOnDialogAdView extends FrameLayout {

    @Nullable
    private LinearLayout ad_options_view;

    @Nullable
    private TextView advertiser_textView;

    @Nullable
    private TUNativeView at_native_ad_view;

    @Nullable
    private TUNativeImageView native_ad_logo;

    @Nullable
    private Button native_cta;

    @Nullable
    private FrameLayout native_icon_image;

    @Nullable
    private FrameLayout native_main_image;

    @Nullable
    private RelativeLayout native_selfrender_view;

    @Nullable
    private TextView native_text;

    @Nullable
    private TextView native_title;

    @Nullable
    private RelativeLayout rl_native_ad_panglr;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativeTopOnDialogAdView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:175:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void bindSelfRenderView(final android.content.Context r18, com.thinkup.nativead.api.TUNativeMaterial r19, final android.view.View r20, com.thinkup.nativead.api.TUNativePrepareInfo r21) {
        /*
            Method dump skipped, instruction units count: 754
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.NativeTopOnDialogAdView.bindSelfRenderView(android.content.Context, com.thinkup.nativead.api.TUNativeMaterial, android.view.View, com.thinkup.nativead.api.TUNativePrepareInfo):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativeTopOnDialogAdView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindSelfRenderView$lambda$5(ITUAdvertiserInfoOperate iTUAdvertiserInfoOperate, NativeTopOnDialogAdView nativeTopOnDialogAdView, View view) {
        iTUAdvertiserInfoOperate.showAdvertiserInfoDialog(nativeTopOnDialogAdView.advertiser_textView, true);
    }

    public final int dip2px(@NotNull Context context, float dipValue) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((dipValue * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void setTopOnNativeAd(@NotNull NativeAd pagNativeAd, @NotNull AdListPositionResponse currentPLayAdResponse) {
        Intrinsics.checkNotNullParameter(pagNativeAd, "pagNativeAd");
        Intrinsics.checkNotNullParameter(currentPLayAdResponse, "currentPLayAdResponse");
        TUNativePrepareExInfo tUNativePrepareExInfo = new TUNativePrepareExInfo();
        if (pagNativeAd.isNativeExpress()) {
            pagNativeAd.renderAdContainer(this.at_native_ad_view, null);
            pagNativeAd.prepare(this.at_native_ad_view, tUNativePrepareExInfo);
            return;
        }
        RelativeLayout relativeLayout = this.native_selfrender_view;
        if (relativeLayout != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TUNativeMaterial adMaterial = pagNativeAd.getAdMaterial();
            Intrinsics.checkNotNullExpressionValue(adMaterial, "getAdMaterial(...)");
            bindSelfRenderView(context, adMaterial, relativeLayout, tUNativePrepareExInfo);
            pagNativeAd.renderAdContainer(this.at_native_ad_view, this.native_selfrender_view);
            pagNativeAd.prepare(this.at_native_ad_view, tUNativePrepareExInfo);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeTopOnDialogAdView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(2131558746, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.at_native_ad_view = (TUNativeView) viewInflate.findViewById(2131361954);
        this.native_selfrender_view = (RelativeLayout) viewInflate.findViewById(2131363227);
        this.rl_native_ad_panglr = (RelativeLayout) viewInflate.findViewById(2131363490);
        this.native_icon_image = (FrameLayout) viewInflate.findViewById(R$id.native_icon_image);
        this.native_title = (TextView) viewInflate.findViewById(R$id.native_title);
        this.native_text = (TextView) viewInflate.findViewById(R$id.native_text);
        this.native_main_image = (FrameLayout) viewInflate.findViewById(R$id.native_main_image);
        this.native_cta = (Button) viewInflate.findViewById(R$id.native_cta);
        this.ad_options_view = (LinearLayout) viewInflate.findViewById(R$id.ad_options_view);
        this.advertiser_textView = (TextView) viewInflate.findViewById(R$id.advertiser_textView);
        this.native_ad_logo = (TUNativeImageView) viewInflate.findViewById(2131363215);
    }
}
