package com.novelah.page.recommend;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.example.mvvm.base.BaseViewModelFragment;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.tools.LogUtil;
import com.example.mvvm.utils.MainConstant;
import com.lzx.starrysky.StarrySky;
import com.novelah.key.BusKeyKt;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.net.response.GuessLikeNovelsResp;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.page.recommend.HomeReadMoreDialog;
import com.novelah.page.recommend.widget.CustomRelativeLayout;
import com.novelah.page.recommend.widget.VerticalScrollView;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.ItemHomeBookBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.AdJustUtil;
import com.novelah.util.EventUtils;
import com.novelah.util.databinding.BindingHelper;
import com.novelah.util.databinding.DataBindingComponent;
import com.novelah.widget.CircleImageView;
import com.novelah.widget.CollectView;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.IExposureCallback;
import com.novelah.widget.LikeView;
import com.novelah.widget.MusicView;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0014J\b\u0010\u0016\u001a\u00020\rH\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0014J\b\u0010\u0018\u001a\u00020\u0013H\u0002J\b\u0010\u0019\u001a\u00020\u0013H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/novelah/page/recommend/HomeBookItemFragment;", "Lcom/example/mvvm/base/BaseViewModelFragment;", "Lcom/novelah/page/recommend/HomeBookVm;", "Lcom/novelah/storyon/databinding/ItemHomeBookBinding;", "<init>", "()V", LandscapeVideoActivity.EXTRA_ITEM, "Lcom/novelah/net/response/GuessLikeNovelsResp;", "getItem", "()Lcom/novelah/net/response/GuessLikeNovelsResp;", "setItem", "(Lcom/novelah/net/response/GuessLikeNovelsResp;)V", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "getIndex", "()I", "setIndex", "(I)V", "observe", "", "getViewModelClass", "Ljava/lang/Class;", "getLayoutRes", "initView", "notifyView", "lazyInitData", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeBookItemFragment extends BaseViewModelFragment<HomeBookVm, ItemHomeBookBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int index;
    public GuessLikeNovelsResp item;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/novelah/page/recommend/HomeBookItemFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/novelah/page/recommend/HomeBookItemFragment;", LandscapeVideoActivity.EXTRA_ITEM, "Lcom/novelah/net/response/GuessLikeNovelsResp;", "pos", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HomeBookItemFragment newInstance(GuessLikeNovelsResp item, int pos) {
            Intrinsics.checkNotNullParameter(item, "item");
            HomeBookItemFragment homeBookItemFragment = new HomeBookItemFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("entity", item);
            bundle.putInt(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, pos);
            homeBookItemFragment.setArguments(bundle);
            return homeBookItemFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void notifyView$lambda$16(HomeBookItemFragment homeBookItemFragment, View view) {
        CollectView collectView;
        if (homeBookItemFragment.getItem().getInBookshelf() != 0) {
            Context context = homeBookItemFragment.getContext();
            if (context != null) {
                NovelDetailActivity.INSTANCE.open(context, String.valueOf(homeBookItemFragment.getItem().getNovelId()));
                ItemHomeBookBinding itemHomeBookBinding = (ItemHomeBookBinding) homeBookItemFragment.getBinding();
                CollectView collectView2 = itemHomeBookBinding != null ? itemHomeBookBinding.f11862lliiI1 : null;
                Intrinsics.checkNotNull(collectView2);
                DataBindingComponent.setVisibleOrGone(collectView2, homeBookItemFragment.getItem().getInBookshelf() == 0);
                return;
            }
            return;
        }
        homeBookItemFragment.getItem().setInBookshelf(1);
        ItemHomeBookBinding itemHomeBookBinding2 = (ItemHomeBookBinding) homeBookItemFragment.getBinding();
        if (itemHomeBookBinding2 != null && (collectView = itemHomeBookBinding2.f11862lliiI1) != null) {
            collectView.animationOn();
        }
        homeBookItemFragment.getMViewModel().addMyCollect(String.valueOf(homeBookItemFragment.getItem().getNovelId()));
        AdJustUtil.INSTANCE.postEvent(AdJustUtil.HOME_FOLLOW, MapsKt.mutableMapOf(TuplesKt.to("home_follow", String.valueOf(homeBookItemFragment.getItem().getNovelId()))));
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Book_Rack, String.class).I1I("");
        EventUtils.sendEvent$default(EventUtils.INSTANCE, "click", "Home_book_lib_click_" + homeBookItemFragment.getItem().getNovelId(), String.valueOf(homeBookItemFragment.getItem().getNovelId()), homeBookItemFragment.getItem().getRecommend(), 0, 16, null);
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.item_home_book;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyView$lambda$13(HomeBookItemFragment homeBookItemFragment, View view) {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.START_READING, GuessLikeNovelsResp.class).I1I(homeBookItemFragment.getItem());
        AdJustUtil.INSTANCE.postEvent(AdJustUtil.HOME_READING, MapsKt.mutableMapOf(TuplesKt.to("home_reading", String.valueOf(homeBookItemFragment.getItem().getNovelId()))));
        EventUtils.sendEvent$default(EventUtils.INSTANCE, "click", "Home_book_start_reading_click_" + homeBookItemFragment.getItem().getNovelId(), String.valueOf(homeBookItemFragment.getItem().getNovelId()), homeBookItemFragment.getItem().getRecommend(), 0, 16, null);
    }

    public final int getIndex() {
        return this.index;
    }

    public final GuessLikeNovelsResp getItem() {
        GuessLikeNovelsResp guessLikeNovelsResp = this.item;
        if (guessLikeNovelsResp != null) {
            return guessLikeNovelsResp;
        }
        Intrinsics.throwUninitializedPropertyAccessException(LandscapeVideoActivity.EXTRA_ITEM);
        return null;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public Class<HomeBookVm> getViewModelClass() {
        return HomeBookVm.class;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(SpKeyConstantKt.Remove_To_Book_Home, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeBookItemFragment$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                CollectView collectView;
                String str = (String) t;
                if (str == null || str.length() <= 0 || !Intrinsics.areEqual(String.valueOf(this.this$0.getItem().getNovelId()), str)) {
                    return;
                }
                this.this$0.getItem().setInBookshelf(0);
                ItemHomeBookBinding itemHomeBookBindingAccess$getBinding = HomeBookItemFragment.access$getBinding(this.this$0);
                if (itemHomeBookBindingAccess$getBinding == null || (collectView = itemHomeBookBindingAccess$getBinding.f11862lliiI1) == null) {
                    return;
                }
                DataBindingComponent.setVisibleOrGone(collectView, this.this$0.getItem().getInBookshelf() == 0);
            }
        });
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(SpKeyConstantKt.Add_To_Book_Home, String.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.recommend.HomeBookItemFragment$observe$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                CollectView collectView;
                String str = (String) t;
                if (str == null || str.length() <= 0 || !Intrinsics.areEqual(String.valueOf(this.this$0.getItem().getNovelId()), str)) {
                    return;
                }
                this.this$0.getItem().setInBookshelf(1);
                ItemHomeBookBinding itemHomeBookBindingAccess$getBinding = HomeBookItemFragment.access$getBinding(this.this$0);
                if (itemHomeBookBindingAccess$getBinding == null || (collectView = itemHomeBookBindingAccess$getBinding.f11862lliiI1) == null) {
                    return;
                }
                DataBindingComponent.setVisibleOrGone(collectView, this.this$0.getItem().getInBookshelf() == 0);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Font_Size, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeBookItemFragment$observe$$inlined$observe$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                if (this.this$0.isAdded()) {
                    this.this$0.notifyView();
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.BOOK_ITEM_NOTIFY, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeBookItemFragment$observe$$inlined$observe$4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                LikeView likeView;
                VerticalScrollView verticalScrollView;
                VerticalScrollView verticalScrollView2;
                int iIntValue = ((Number) t).intValue();
                this.this$0.getItem().setShowing(iIntValue == this.this$0.getIndex());
                if (this.this$0.getIndex() == iIntValue) {
                    ItemHomeBookBinding itemHomeBookBindingAccess$getBinding = HomeBookItemFragment.access$getBinding(this.this$0);
                    if (itemHomeBookBindingAccess$getBinding != null && (verticalScrollView2 = itemHomeBookBindingAccess$getBinding.f28615i1) != null) {
                        verticalScrollView2.scrollTo(0, 0);
                    }
                    ItemHomeBookBinding itemHomeBookBindingAccess$getBinding2 = HomeBookItemFragment.access$getBinding(this.this$0);
                    if (itemHomeBookBindingAccess$getBinding2 != null && (verticalScrollView = itemHomeBookBindingAccess$getBinding2.f28615i1) != null) {
                        verticalScrollView.m8146lIiI();
                    }
                    ItemHomeBookBinding itemHomeBookBindingAccess$getBinding3 = HomeBookItemFragment.access$getBinding(this.this$0);
                    if (itemHomeBookBindingAccess$getBinding3 == null || (likeView = itemHomeBookBindingAccess$getBinding3.f11861ill) == null) {
                        return;
                    }
                    BindingHelper.INSTANCE.finishAnimation(likeView, Intrinsics.areEqual("like", this.this$0.getItem().getNovelFeelCode()) && this.this$0.getItem().getShowing());
                }
            }
        });
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setItem(GuessLikeNovelsResp guessLikeNovelsResp) {
        Intrinsics.checkNotNullParameter(guessLikeNovelsResp, "<set-?>");
        this.item = guessLikeNovelsResp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ItemHomeBookBinding access$getBinding(HomeBookItemFragment homeBookItemFragment) {
        return (ItemHomeBookBinding) homeBookItemFragment.getBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void notifyView() {
        ImageView imageView;
        LikeView likeView;
        CircleImageView circleImageView;
        CircleImageView circleImageView2;
        VerticalScrollView verticalScrollView;
        VerticalScrollView verticalScrollView2;
        RelativeLayout relativeLayout;
        ImageView imageView2;
        CustomRelativeLayout customRelativeLayout;
        ExposureLayout exposureLayout;
        ExposureLayout exposureLayout2;
        ExposureLayout exposureLayout3;
        TextView textView;
        TextView textView2;
        TextView textView3;
        CollectView collectView;
        boolean z;
        LikeView likeView2;
        boolean z2;
        CircleImageView circleImageView3;
        getItem().setSummaryTemp(getItem().getSummary());
        LogUtil.INSTANCE.e("convert " + this.index + "-" + getItem().getName());
        ItemHomeBookBinding itemHomeBookBinding = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding != null && (circleImageView3 = itemHomeBookBinding.f11858LlIl) != null) {
            BindingHelper.INSTANCE.loadImageUrl(circleImageView3, getItem().getPhoto());
        }
        ItemHomeBookBinding itemHomeBookBinding2 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding2 != null && (likeView2 = itemHomeBookBinding2.f11861ill) != null) {
            BindingHelper.Companion companion = BindingHelper.INSTANCE;
            if (Intrinsics.areEqual("like", getItem().getNovelFeelCode()) && getItem().getShowing()) {
                z2 = true;
            } else {
                z2 = false;
            }
            companion.finishAnimation(likeView2, z2);
        }
        ItemHomeBookBinding itemHomeBookBinding3 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding3 != null && (collectView = itemHomeBookBinding3.f11862lliiI1) != null) {
            if (getItem().getInBookshelf() == 0) {
                z = true;
            } else {
                z = false;
            }
            DataBindingComponent.setVisibleOrGone(collectView, z);
        }
        ItemHomeBookBinding itemHomeBookBinding4 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding4 != null) {
            itemHomeBookBinding4.executePendingBindings();
        }
        ItemHomeBookBinding itemHomeBookBinding5 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding5 != null && (textView3 = itemHomeBookBinding5.f28616iIilII1) != null) {
            BindingHelper.INSTANCE.fontSize(textView3, MMKVUtils.INSTANCE.getInt(MainConstant.HomeReadSizeKey, 18));
        }
        ItemHomeBookBinding itemHomeBookBinding6 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding6 != null && (textView2 = itemHomeBookBinding6.f11863li11) != null) {
            textView2.setText(getItem().getName());
        }
        ItemHomeBookBinding itemHomeBookBinding7 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding7 != null && (textView = itemHomeBookBinding7.f28616iIilII1) != null) {
            textView.setText(getItem().getSummaryTemp());
        }
        ItemHomeBookBinding itemHomeBookBinding8 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding8 != null && (exposureLayout3 = itemHomeBookBinding8.f11857L11) != null) {
            exposureLayout3.setTimeLimit(2000);
        }
        ItemHomeBookBinding itemHomeBookBinding9 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding9 != null && (exposureLayout2 = itemHomeBookBinding9.f11857L11) != null) {
            exposureLayout2.setShowRatio(1.0f);
        }
        ItemHomeBookBinding itemHomeBookBinding10 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding10 != null && (exposureLayout = itemHomeBookBinding10.f11857L11) != null) {
            exposureLayout.setExposureCallback(new IExposureCallback() { // from class: com.novelah.page.recommend.HomeBookItemFragment.notifyView.5
                @Override // com.novelah.widget.IExposureCallback
                public void show() {
                    EventUtils.sendEvent$default(EventUtils.INSTANCE, "show", "Home_book_show_" + HomeBookItemFragment.this.getItem().getNovelId(), String.valueOf(HomeBookItemFragment.this.getItem().getNovelId()), HomeBookItemFragment.this.getItem().getRecommend(), 0, 16, null);
                }
            });
        }
        ItemHomeBookBinding itemHomeBookBinding11 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding11 != null && (customRelativeLayout = itemHomeBookBinding11.f11864) != null) {
            customRelativeLayout.setCallback(new CustomRelativeLayout.Callback() { // from class: com.novelah.page.recommend.HomeBookItemFragment.notifyView.6
                @Override // com.novelah.page.recommend.widget.CustomRelativeLayout.Callback
                public void scrollBottom() {
                }

                @Override // com.novelah.page.recommend.widget.CustomRelativeLayout.Callback
                public void scrollTop() {
                }

                @Override // com.novelah.page.recommend.widget.CustomRelativeLayout.Callback
                public void scrollLeft() {
                    Context context = HomeBookItemFragment.this.getContext();
                    if (context != null) {
                        HomeBookItemFragment homeBookItemFragment = HomeBookItemFragment.this;
                        NovelDetailActivity.INSTANCE.open(context, String.valueOf(homeBookItemFragment.getItem().getNovelId()), "Home_book_scroll_left", homeBookItemFragment.getItem().getRecommend());
                    }
                    AdJustUtil.INSTANCE.postEvent(AdJustUtil.HOME_READING_SUMMARY, MapsKt.mutableMapOf(TuplesKt.to("home_reading_summary", String.valueOf(HomeBookItemFragment.this.getItem().getNovelId()))));
                    EventUtils.sendEvent$default(EventUtils.INSTANCE, "show", "Home_book_preview_show_" + HomeBookItemFragment.this.getItem().getNovelId(), String.valueOf(HomeBookItemFragment.this.getItem().getNovelId()), HomeBookItemFragment.this.getItem().getRecommend(), 0, 16, null);
                }
            });
        }
        ItemHomeBookBinding itemHomeBookBinding12 = (ItemHomeBookBinding) getBinding();
        final MusicView musicView = null;
        if (itemHomeBookBinding12 != null && (imageView2 = itemHomeBookBinding12.f11855IIiI) != null) {
            imageView2.setImageBitmap(null);
        }
        Context context = getContext();
        if (context != null) {
        }
        ItemHomeBookBinding itemHomeBookBinding13 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding13 != null && (relativeLayout = itemHomeBookBinding13.f11856ILLIi) != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.iIlLiL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeBookItemFragment.notifyView$lambda$13(this.f9691ill, view);
                }
            });
        }
        ItemHomeBookBinding itemHomeBookBinding14 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding14 != null && (verticalScrollView2 = itemHomeBookBinding14.f28615i1) != null) {
            verticalScrollView2.setNovelBean(getItem());
        }
        ItemHomeBookBinding itemHomeBookBinding15 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding15 != null && (verticalScrollView = itemHomeBookBinding15.f28615i1) != null) {
            verticalScrollView.setCallBack(new VerticalScrollView.iILLL1() { // from class: com.novelah.page.recommend.HomeBookItemFragment.notifyView.9
                public void autoScroll() {
                }

                @Override // com.novelah.page.recommend.widget.VerticalScrollView.iILLL1
                public void onClick(boolean statue) {
                    ImageView imageView3;
                    ImageView imageView4;
                    if (statue) {
                        ItemHomeBookBinding itemHomeBookBindingAccess$getBinding = HomeBookItemFragment.access$getBinding(HomeBookItemFragment.this);
                        if (itemHomeBookBindingAccess$getBinding == null || (imageView4 = itemHomeBookBindingAccess$getBinding.f11859iI1iI) == null) {
                            return;
                        }
                        imageView4.setVisibility(8);
                        return;
                    }
                    ItemHomeBookBinding itemHomeBookBindingAccess$getBinding2 = HomeBookItemFragment.access$getBinding(HomeBookItemFragment.this);
                    if (itemHomeBookBindingAccess$getBinding2 == null || (imageView3 = itemHomeBookBindingAccess$getBinding2.f11859iI1iI) == null) {
                        return;
                    }
                    imageView3.setVisibility(0);
                }

                @Override // com.novelah.page.recommend.widget.VerticalScrollView.iILLL1
                public void openDetail() {
                    Context context2 = HomeBookItemFragment.this.getContext();
                    if (context2 != null) {
                        HomeBookItemFragment homeBookItemFragment = HomeBookItemFragment.this;
                        NovelDetailActivity.INSTANCE.open(context2, String.valueOf(homeBookItemFragment.getItem().getNovelId()), "scroll_bottom", homeBookItemFragment.getItem().getRecommend());
                    }
                }

                @Override // com.novelah.page.recommend.widget.VerticalScrollView.iILLL1
                public void scrollBottom(boolean flag) {
                    RelativeLayout relativeLayout2;
                    RelativeLayout relativeLayout3;
                    if (!flag) {
                        ItemHomeBookBinding itemHomeBookBindingAccess$getBinding = HomeBookItemFragment.access$getBinding(HomeBookItemFragment.this);
                        if (itemHomeBookBindingAccess$getBinding == null || (relativeLayout2 = itemHomeBookBindingAccess$getBinding.f11856ILLIi) == null) {
                            return;
                        }
                        relativeLayout2.setVisibility(8);
                        return;
                    }
                    ItemHomeBookBinding itemHomeBookBindingAccess$getBinding2 = HomeBookItemFragment.access$getBinding(HomeBookItemFragment.this);
                    if (itemHomeBookBindingAccess$getBinding2 != null && (relativeLayout3 = itemHomeBookBindingAccess$getBinding2.f11856ILLIi) != null) {
                        relativeLayout3.setVisibility(0);
                    }
                    EventUtils.sendEvent$default(EventUtils.INSTANCE, "show", "Home_book_start_reading_show_" + HomeBookItemFragment.this.getItem().getNovelId(), String.valueOf(HomeBookItemFragment.this.getItem().getNovelId()), HomeBookItemFragment.this.getItem().getRecommend(), 0, 16, null);
                }
            });
        }
        ItemHomeBookBinding itemHomeBookBinding16 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding16 != null && (circleImageView2 = itemHomeBookBinding16.f11858LlIl) != null) {
            com.bumptech.glide.ILil.I11li1(circleImageView2.getContext()).m4203ILl(getItem().getPhoto()).m4194iLI(circleImageView2);
        }
        ItemHomeBookBinding itemHomeBookBinding17 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding17 != null && (circleImageView = itemHomeBookBinding17.f11858LlIl) != null) {
            circleImageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.I11li1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeBookItemFragment.notifyView$lambda$16(this.f9663ill, view);
                }
            });
        }
        ItemHomeBookBinding itemHomeBookBinding18 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding18 != null) {
            musicView = itemHomeBookBinding18.f11860ili11;
        }
        if (getItem().getMusicSrc().length() > 0 && com.novelah.util.IL1Iii.f13082il) {
            if (musicView != null) {
                musicView.setPlayState(true);
            }
            getItem().setPlaying(true);
        } else {
            if (musicView != null) {
                musicView.setPlayState(false);
            }
            getItem().setPlaying(false);
        }
        ItemHomeBookBinding itemHomeBookBinding19 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding19 != null && (likeView = itemHomeBookBinding19.f11861ill) != null) {
            likeView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.丨lL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeBookItemFragment.notifyView$lambda$17(this.f9730ill, view);
                }
            });
        }
        ItemHomeBookBinding itemHomeBookBinding20 = (ItemHomeBookBinding) getBinding();
        if (itemHomeBookBinding20 != null && (imageView = itemHomeBookBinding20.f28614LLL) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.I11L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeBookItemFragment.notifyView$lambda$18(this.f9662ill, view);
                }
            });
        }
        if (musicView != null) {
            musicView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.recommend.llliI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeBookItemFragment.notifyView$lambda$19(this.f9703ill, musicView, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void notifyView$lambda$17(HomeBookItemFragment homeBookItemFragment, View view) {
        LikeView likeView;
        boolean z;
        if (Intrinsics.areEqual(homeBookItemFragment.getItem().getNovelFeelCode(), "like")) {
            homeBookItemFragment.getItem().setNovelFeelCode("unlike");
            EventUtils.sendEvent$default(EventUtils.INSTANCE, "click", "Home_book_unlike_click_" + homeBookItemFragment.getItem().getNovelId(), String.valueOf(homeBookItemFragment.getItem().getNovelId()), homeBookItemFragment.getItem().getRecommend(), 0, 16, null);
        } else {
            homeBookItemFragment.getItem().setNovelFeelCode("like");
            EventUtils.sendEvent$default(EventUtils.INSTANCE, "click", "Home_book_like_click_" + homeBookItemFragment.getItem().getNovelId(), String.valueOf(homeBookItemFragment.getItem().getNovelId()), homeBookItemFragment.getItem().getRecommend(), 0, 16, null);
        }
        homeBookItemFragment.getMViewModel().likeNovel(String.valueOf(homeBookItemFragment.getItem().getNovelId()), homeBookItemFragment.getItem().getNovelFeelCode());
        BindingHelper.Companion companion = BindingHelper.INSTANCE;
        ItemHomeBookBinding itemHomeBookBinding = (ItemHomeBookBinding) homeBookItemFragment.getBinding();
        if (itemHomeBookBinding != null) {
            likeView = itemHomeBookBinding.f11861ill;
        } else {
            likeView = null;
        }
        Intrinsics.checkNotNull(likeView);
        if (Intrinsics.areEqual("like", homeBookItemFragment.getItem().getNovelFeelCode()) && homeBookItemFragment.getItem().getShowing()) {
            z = true;
        } else {
            z = false;
        }
        companion.finishAnimation(likeView, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyView$lambda$18(HomeBookItemFragment homeBookItemFragment, View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            try {
                HomeReadMoreDialog.Companion companion = HomeReadMoreDialog.INSTANCE;
                Context context = homeBookItemFragment.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                companion.open((Activity) context, String.valueOf(homeBookItemFragment.getItem().getNovelId()), homeBookItemFragment.getItem());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyView$lambda$19(HomeBookItemFragment homeBookItemFragment, MusicView musicView, View view) {
        if (homeBookItemFragment.getItem().getMusicSrc().length() > 0) {
            if (musicView.getMIsplay()) {
                StarrySky.with().pauseMusic();
                EventUtils.sendEvent$default(EventUtils.INSTANCE, "click", "Home_book_music_pause_click_" + homeBookItemFragment.getItem().getNovelId(), String.valueOf(homeBookItemFragment.getItem().getNovelId()), homeBookItemFragment.getItem().getRecommend(), 0, 16, null);
                homeBookItemFragment.getItem().setPlaying(false);
                com.novelah.util.IL1Iii.f13082il = false;
            } else {
                String nowPlayingSongUrl = StarrySky.with().getNowPlayingSongUrl();
                if (nowPlayingSongUrl != null && Intrinsics.areEqual(nowPlayingSongUrl, homeBookItemFragment.getItem().getMusicSrc())) {
                    StarrySky.with().restoreMusic();
                } else {
                    StarrySky.with().playMusicByUrl(homeBookItemFragment.getItem().getMusicSrc());
                }
                homeBookItemFragment.getItem().setPlaying(true);
                com.novelah.util.IL1Iii.f13082il = true;
                EventUtils.sendEvent$default(EventUtils.INSTANCE, "click", "Home_book_music_play_click_" + homeBookItemFragment.getItem().getNovelId(), String.valueOf(homeBookItemFragment.getItem().getNovelId()), homeBookItemFragment.getItem().getRecommend(), 0, 16, null);
            }
            musicView.setPlayState(!musicView.getMIsplay());
        }
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("entity");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.novelah.net.response.GuessLikeNovelsResp");
            setItem((GuessLikeNovelsResp) serializable);
            this.index = arguments.getInt(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        }
        notifyView();
    }
}
