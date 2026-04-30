package com.novelah.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGViewBinder;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.novelah.storyon.R$id;
import com.ruite.ad.ADManage;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.utils.PangleAdInfoUtils;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0018\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/novelah/widget/NativePangleAdView;", "Landroid/widget/FrameLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "native_cta", "Landroid/widget/Button;", "native_main_image", "native_title", "Landroid/widget/TextView;", "native_text", "native_icon_image", "Landroid/widget/ImageView;", "rl_native_ad_panglr", "Landroid/widget/RelativeLayout;", "ad_options_view", "Landroid/widget/LinearLayout;", "setPangleNativeAd", "", "pagNativeAd", "Lcom/bytedance/sdk/openadsdk/api/nativeAd/PAGNativeAd;", "currentPLayAdResponse", "Lcom/ruite/ad/AdListPositionResponse;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNativePangleAdView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativePangleAdView.kt\ncom/novelah/widget/NativePangleAdView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
public final class NativePangleAdView extends FrameLayout {

    @Nullable
    private LinearLayout ad_options_view;

    @Nullable
    private Button native_cta;

    @Nullable
    private ImageView native_icon_image;

    @Nullable
    private FrameLayout native_main_image;

    @Nullable
    private TextView native_text;

    @Nullable
    private TextView native_title;

    @Nullable
    private RelativeLayout rl_native_ad_panglr;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativePangleAdView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativePangleAdView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setPangleNativeAd(@Nullable final PAGNativeAd pagNativeAd, @NotNull final AdListPositionResponse currentPLayAdResponse) {
        ImageView imageView;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(currentPLayAdResponse, "currentPLayAdResponse");
        if (pagNativeAd != null) {
            View adLogoView = pagNativeAd.getNativeAdData().getAdLogoView();
            if (adLogoView != null && (linearLayout = this.ad_options_view) != null) {
                linearLayout.addView(adLogoView);
            }
            TextView textView = this.native_title;
            if (textView != null) {
                textView.setText(pagNativeAd.getNativeAdData().getTitle());
            }
            TextView textView2 = this.native_text;
            if (textView2 != null) {
                textView2.setText(pagNativeAd.getNativeAdData().getDescription());
            }
            PAGImageItem icon = pagNativeAd.getNativeAdData().getIcon();
            Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
            if ((icon != null ? icon.getImageUrl() : null) != null && (imageView = this.native_icon_image) != null) {
                com.bumptech.glide.ILil.I11li1(getContext()).m4203ILl(icon.getImageUrl()).m4194iLI(imageView);
            }
            FrameLayout frameLayout = this.native_main_image;
            if (frameLayout != null) {
                frameLayout.addView(pagNativeAd.getNativeAdData().getMediaView());
            }
            Button button = this.native_cta;
            if (button != null) {
                button.setText(pagNativeAd.getNativeAdData().getButtonText());
            }
            ArrayList arrayList = new ArrayList();
            Button button2 = this.native_cta;
            if (button2 != null) {
                arrayList.add(button2);
            }
            TextView textView3 = this.native_text;
            if (textView3 != null) {
                arrayList.add(textView3);
            }
            ImageView imageView2 = this.native_icon_image;
            if (imageView2 != null) {
                arrayList.add(imageView2);
            }
            TextView textView4 = this.native_title;
            if (textView4 != null) {
                arrayList.add(textView4);
            }
            Button button3 = this.native_cta;
            if (button3 != null) {
                arrayList.add(button3);
            }
            RelativeLayout relativeLayout = this.rl_native_ad_panglr;
            if (relativeLayout != null) {
                PAGViewBinder pAGViewBinderBuild = new PAGViewBinder.Builder(relativeLayout).logoViewGroup(this.ad_options_view).iconImageView(this.native_icon_image).titleTextView(this.native_title).descriptionTextView(this.native_text).callToActionButtonView(this.native_cta).mediaContentViewGroup(this.native_main_image).build();
                Intrinsics.checkNotNullExpressionValue(pAGViewBinderBuild, "build(...)");
                pagNativeAd.registerViewForInteraction(pAGViewBinderBuild, arrayList, new PAGNativeAdInteractionCallback() { // from class: com.novelah.widget.NativePangleAdView$setPangleNativeAd$1$8$1
                    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                    public void onAdClicked() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                    public void onAdDismissed() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback
                    public void onAdReturnRevenue(PAGAdEcpmInfo pagAdEcpmInfo) {
                    }

                    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback
                    public void onAdShowFailed(PAGErrorModel pagErrorModel) {
                        Intrinsics.checkNotNullParameter(pagErrorModel, "pagErrorModel");
                    }

                    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                    public void onAdShowed() {
                        PAGAdEcpmInfo showEcpm;
                        PAGRevenueInfo pAGRevenueInfo = pagNativeAd.getPAGRevenueInfo();
                        if (pAGRevenueInfo == null || (showEcpm = pAGRevenueInfo.getShowEcpm()) == null) {
                            return;
                        }
                        showEcpm.getAdnName();
                        showEcpm.getCpm();
                        showEcpm.getCurrency();
                        showEcpm.getAdUnit();
                        showEcpm.getPlacement();
                        showEcpm.getCountry();
                        showEcpm.getABTest();
                        showEcpm.getAdFormat();
                        showEcpm.getBiddingType();
                        showEcpm.getRevenue();
                        showEcpm.getPrecision();
                        showEcpm.getSegmentID();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("returnJson", PangleAdInfoUtils.convertToJson(showEcpm));
                            jSONObject.put("currency", showEcpm.getCurrency());
                            jSONObject.put("publisherRevenue", showEcpm.getRevenue());
                            jSONObject.put("networkName", showEcpm.getAdnName());
                            jSONObject.put("adCode", currentPLayAdResponse.getAdpositioncode());
                            jSONObject.put("adPositionClass", "news_feed");
                            jSONObject.put("adgroupName", currentPLayAdResponse.adPositionName);
                            jSONObject.put("adunitId", currentPLayAdResponse.getAdrespositionid());
                            jSONObject.put("impressionId", showEcpm.getAdUnit());
                            jSONObject.put("adType", PAGMConst.ADN_NAME_PANGLE);
                            ADManage.getInstance().getRewardListener().uploadAdValueInfo(jSONObject);
                            ADManage.getInstance().getRewardListener().logPangleAdRevenue(pAGRevenueInfo);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativePangleAdView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(2131558742, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.rl_native_ad_panglr = (RelativeLayout) viewInflate.findViewById(2131363490);
        this.native_icon_image = (ImageView) viewInflate.findViewById(R$id.native_icon_image);
        this.native_title = (TextView) viewInflate.findViewById(R$id.native_title);
        this.native_text = (TextView) viewInflate.findViewById(R$id.native_text);
        this.native_main_image = (FrameLayout) viewInflate.findViewById(R$id.native_main_image);
        this.native_cta = (Button) viewInflate.findViewById(R$id.native_cta);
        this.ad_options_view = (LinearLayout) viewInflate.findViewById(R$id.ad_options_view);
    }
}
