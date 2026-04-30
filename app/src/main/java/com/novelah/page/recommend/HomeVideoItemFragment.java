package com.novelah.page.recommend;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.activity.Ll1;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.statelayout.StateLayout;
import com.example.mvvm.base.BaseStateLayoutModelFragment;
import com.example.mvvm.bus.Bus;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.GuessLikeNovelsResp;
import com.novelah.net.response.PlayletTag;
import com.novelah.net.response.QueryCommentNumResp;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.recommend.HomeReadVideoMoreDialog;
import com.novelah.page.video.FullscreenLandscapeVideo;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.page.video.PreloadManager;
import com.novelah.page.video.VideoActivity;
import com.novelah.page.video.dialog.comment.PlayLetCommentDiaolg;
import com.novelah.page.videoInfo.VideoInfoActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ItemHomeVideoBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.novelah.util.SelfActivityManager;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 <2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001f\u0010\u0005R\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00105\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001d\"\u0004\b8\u00109R\"\u0010:\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010)\u001a\u0004\b:\u0010+\"\u0004\b;\u0010-¨\u0006="}, d2 = {"Lcom/novelah/page/recommend/HomeVideoItemFragment;", "Lcom/example/mvvm/base/BaseStateLayoutModelFragment;", "Lcom/novelah/page/recommend/HomeVideoItemViewModel;", "Lcom/novelah/storyon/databinding/ItemHomeVideoBinding;", "<init>", "()V", "", "openLandscapeVideo", "Landroid/view/View;", "maskView", "showMask", "(Landroid/view/View;)V", "hideMask", "", "url", "stopDownload", "(Ljava/lang/String;)V", "Lcom/drake/statelayout/StateLayout;", "getStateLayout", "()Lcom/drake/statelayout/StateLayout;", "observe", "onResume", "onPause", "onDestroy", "Ljava/lang/Class;", "getViewModelClass", "()Ljava/lang/Class;", "", "getLayoutRes", "()I", "initView", "lazyInitData", "L丨i丨i1/IL1Iii;", "gsyVideoOptionBuilder", "L丨i丨i1/IL1Iii;", "getGsyVideoOptionBuilder", "()L丨i丨i1/IL1Iii;", "setGsyVideoOptionBuilder", "(L丨i丨i1/IL1Iii;)V", "", "layoutShow", "Z", "getLayoutShow", "()Z", "setLayoutShow", "(Z)V", "Lcom/novelah/net/response/GuessLikeNovelsResp;", LandscapeVideoActivity.EXTRA_ITEM, "Lcom/novelah/net/response/GuessLikeNovelsResp;", "getItem", "()Lcom/novelah/net/response/GuessLikeNovelsResp;", "setItem", "(Lcom/novelah/net/response/GuessLikeNovelsResp;)V", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "I", "getIndex", "setIndex", "(I)V", "isSaveWatch", "setSaveWatch", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeVideoItemFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeVideoItemFragment.kt\ncom/novelah/page/recommend/HomeVideoItemFragment\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,523:1\n19#2,4:524\n19#2,4:528\n19#2,4:532\n19#2,4:536\n19#2,4:540\n10#2,2:548\n10#2,2:550\n10#2,2:552\n10#2,2:560\n10#2,2:562\n774#3:544\n865#3,2:545\n1#4:547\n243#5,6:554\n*S KotlinDebug\n*F\n+ 1 HomeVideoItemFragment.kt\ncom/novelah/page/recommend/HomeVideoItemFragment\n*L\n87#1:524,4\n99#1:528,4\n106#1:532,4\n114#1:536,4\n127#1:540,4\n225#1:548,2\n230#1:550,2\n235#1:552,2\n383#1:560,2\n385#1:562,2\n346#1:544\n346#1:545,2\n317#1:554,6\n*E\n"})
public final class HomeVideoItemFragment extends BaseStateLayoutModelFragment<HomeVideoItemViewModel, ItemHomeVideoBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public p250ii1.IL1Iii gsyVideoOptionBuilder;
    private int index;
    private boolean isSaveWatch;
    public GuessLikeNovelsResp item;
    private boolean layoutShow = true;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/novelah/page/recommend/HomeVideoItemFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/novelah/page/recommend/HomeVideoItemFragment;", LandscapeVideoActivity.EXTRA_ITEM, "Lcom/novelah/net/response/GuessLikeNovelsResp;", "pos", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final HomeVideoItemFragment newInstance(@NotNull GuessLikeNovelsResp item, int pos) {
            Intrinsics.checkNotNullParameter(item, "item");
            HomeVideoItemFragment homeVideoItemFragment = new HomeVideoItemFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("entity", item);
            bundle.putInt(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, pos);
            homeVideoItemFragment.setArguments(bundle);
            return homeVideoItemFragment;
        }
    }

    private final void showMask(View maskView) {
        maskView.setAlpha(0.0f);
        maskView.setVisibility(0);
        maskView.animate().alpha(1.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.item_home_video;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02d6  */
    @Override // com.example.mvvm.base.BaseFragment
    @androidx.annotation.OptIn(markerClass = {androidx.media3.common.util.UnstableApi.class})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instruction units count: 1111
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeVideoItemFragment.initView():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$10(HomeVideoItemFragment homeVideoItemFragment, StateLayout onRefresh, Object obj) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        HomeVideoItemViewModel.initData$default((HomeVideoItemViewModel) homeVideoItemFragment.getMViewModel(), homeVideoItemFragment.getItem().getThirdPlayletId(), 0L, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$22(BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(PlayletTag.class.getModifiers());
        final int i = R$layout.item_short_tag_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(PlayletTag.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.recommend.HomeVideoItemFragment$initView$lambda$22$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(PlayletTag.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.recommend.HomeVideoItemFragment$initView$lambda$22$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.recommend.I丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeVideoItemFragment.initView$lambda$22$lambda$21((BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$22$lambda$21(BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        ((TextView) onBind.findView(R$id.tv_tag)).setText(((PlayletTag) onBind.getModel()).getTagName());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$24(int i) {
        if (i == 2) {
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEOSTATE, Integer.class).I1I(1);
        } else {
            Bus bus2 = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEOSTATE, Integer.class).I1I(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$25(HomeVideoItemFragment homeVideoItemFragment, long j, long j2, long j3, long j4) {
        FullscreenLandscapeVideo fullscreenLandscapeVideo;
        SeekBar seekBar;
        if (!HomeActivity.INSTANCE.isHomeTab() || !homeVideoItemFragment.isVisible()) {
            p236i1iIiI.I1I.m16315iI1iI();
        }
        ItemHomeVideoBinding itemHomeVideoBinding = (ItemHomeVideoBinding) homeVideoItemFragment.getBinding();
        if (itemHomeVideoBinding != null && (fullscreenLandscapeVideo = itemHomeVideoBinding.f11896L11) != null && (seekBar = fullscreenLandscapeVideo.getSeekBar()) != null) {
            seekBar.setProgress((int) j);
        }
        if (homeVideoItemFragment.isSaveWatch || j4 * (j / 100.0f) < 20000.0f) {
            return;
        }
        ((HomeVideoItemViewModel) homeVideoItemFragment.getMViewModel()).saveWatchHistoryReq(homeVideoItemFragment.getItem());
        ((HomeVideoItemViewModel) homeVideoItemFragment.getMViewModel()).effectivelyWatchedRecord(homeVideoItemFragment.getItem());
        homeVideoItemFragment.isSaveWatch = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$8$lambda$7(HomeVideoItemFragment homeVideoItemFragment, QueryCommentNumResp queryCommentNumResp) {
        ItemHomeVideoBinding itemHomeVideoBinding;
        TextView textView;
        String string;
        if (queryCommentNumResp != null && (itemHomeVideoBinding = (ItemHomeVideoBinding) homeVideoItemFragment.getBinding()) != null && (textView = itemHomeVideoBinding.f11897LIl) != null) {
            if (queryCommentNumResp.getCommentNum() > 0) {
                string = String.valueOf(queryCommentNumResp.getCommentNum());
            } else {
                string = homeVideoItemFragment.getString(R$string.comment);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView.setText(string);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopDownload(String url) {
        PreloadManager.INSTANCE.stopPreload(url);
    }

    @NotNull
    public final p250ii1.IL1Iii getGsyVideoOptionBuilder() {
        p250ii1.IL1Iii iL1Iii = this.gsyVideoOptionBuilder;
        if (iL1Iii != null) {
            return iL1Iii;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gsyVideoOptionBuilder");
        return null;
    }

    public final int getIndex() {
        return this.index;
    }

    @NotNull
    public final GuessLikeNovelsResp getItem() {
        GuessLikeNovelsResp guessLikeNovelsResp = this.item;
        if (guessLikeNovelsResp != null) {
            return guessLikeNovelsResp;
        }
        Intrinsics.throwUninitializedPropertyAccessException(LandscapeVideoActivity.EXTRA_ITEM);
        return null;
    }

    public final boolean getLayoutShow() {
        return this.layoutShow;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<HomeVideoItemViewModel> getViewModelClass() {
        return HomeVideoItemViewModel.class;
    }

    /* JADX INFO: renamed from: isSaveWatch, reason: from getter */
    public final boolean getIsSaveWatch() {
        return this.isSaveWatch;
    }

    public final void setGsyVideoOptionBuilder(@NotNull p250ii1.IL1Iii iL1Iii) {
        Intrinsics.checkNotNullParameter(iL1Iii, "<set-?>");
        this.gsyVideoOptionBuilder = iL1Iii;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setItem(@NotNull GuessLikeNovelsResp guessLikeNovelsResp) {
        Intrinsics.checkNotNullParameter(guessLikeNovelsResp, "<set-?>");
        this.item = guessLikeNovelsResp;
    }

    public final void setLayoutShow(boolean z) {
        this.layoutShow = z;
    }

    public final void setSaveWatch(boolean z) {
        this.isSaveWatch = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ItemHomeVideoBinding access$getBinding(HomeVideoItemFragment homeVideoItemFragment) {
        return (ItemHomeVideoBinding) homeVideoItemFragment.getBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ HomeVideoItemViewModel access$getMViewModel(HomeVideoItemFragment homeVideoItemFragment) {
        return (HomeVideoItemViewModel) homeVideoItemFragment.getMViewModel();
    }

    private final void hideMask(final View maskView) {
        maskView.animate().alpha(0.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator()).withEndAction(new Runnable() { // from class: com.novelah.page.recommend.LlLiL丨L丨
            @Override // java.lang.Runnable
            public final void run() {
                maskView.setVisibility(8);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$11(HomeVideoItemFragment homeVideoItemFragment, View view) {
        TextView textView;
        ImageView imageView;
        TextView textView2;
        ImageView imageView2;
        if (homeVideoItemFragment.getItem().getPlayletCollect() == 0) {
            homeVideoItemFragment.getItem().setPlayletCollect(1);
            ((HomeVideoItemViewModel) homeVideoItemFragment.getMViewModel()).addMyCollect(homeVideoItemFragment.getItem().getPlayletId());
            ItemHomeVideoBinding itemHomeVideoBinding = (ItemHomeVideoBinding) homeVideoItemFragment.getBinding();
            if (itemHomeVideoBinding != null && (imageView2 = itemHomeVideoBinding.f11893IIiI) != null) {
                imageView2.setImageResource(R$drawable.icon_follow_yes);
            }
            ItemHomeVideoBinding itemHomeVideoBinding2 = (ItemHomeVideoBinding) homeVideoItemFragment.getBinding();
            if (itemHomeVideoBinding2 != null && (textView2 = itemHomeVideoBinding2.f28628iI) != null) {
                textView2.setText(homeVideoItemFragment.getString(R$string.saved));
            }
            ILLIi.I1I(homeVideoItemFragment.requireContext(), homeVideoItemFragment.getString(R$string.key5_dg));
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_ADD_STATE, Long.class).I1I(Long.valueOf(homeVideoItemFragment.getItem().getPlayletId()));
            return;
        }
        homeVideoItemFragment.getItem().setPlayletCollect(0);
        ((HomeVideoItemViewModel) homeVideoItemFragment.getMViewModel()).removePlayletFavorites(homeVideoItemFragment.getItem().getPlayletId());
        Bus bus2 = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_REMOVE_STATE, Long.class).I1I(Long.valueOf(homeVideoItemFragment.getItem().getPlayletId()));
        ItemHomeVideoBinding itemHomeVideoBinding3 = (ItemHomeVideoBinding) homeVideoItemFragment.getBinding();
        if (itemHomeVideoBinding3 != null && (imageView = itemHomeVideoBinding3.f11893IIiI) != null) {
            imageView.setImageResource(R$drawable.icon_follow_no);
        }
        ItemHomeVideoBinding itemHomeVideoBinding4 = (ItemHomeVideoBinding) homeVideoItemFragment.getBinding();
        if (itemHomeVideoBinding4 != null && (textView = itemHomeVideoBinding4.f28628iI) != null) {
            textView.setText(homeVideoItemFragment.getString(R$string.save));
        }
        ILLIi.I1I(homeVideoItemFragment.requireContext(), homeVideoItemFragment.getString(R$string.key6_dg));
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_REMOVE_STATE, Long.class).I1I(Long.valueOf(homeVideoItemFragment.getItem().getPlayletId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$12(HomeVideoItemFragment homeVideoItemFragment, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        PlayLetCommentDiaolg.Companion companion = PlayLetCommentDiaolg.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = homeVideoItemFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        companion.open(fragmentActivityRequireActivity, homeVideoItemFragment.getItem().getPlayletId(), homeVideoItemFragment.getItem().getPlayletEpisodesId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$13(HomeVideoItemFragment homeVideoItemFragment, View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            try {
                HomeReadVideoMoreDialog.Companion companion = HomeReadVideoMoreDialog.INSTANCE;
                Context context = homeVideoItemFragment.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                companion.open((Activity) context, homeVideoItemFragment.getItem().getPlayletId(), homeVideoItemFragment.getItem().getPlayletEpisodesId());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$15(HomeVideoItemFragment homeVideoItemFragment, View view) {
        Context context;
        if (!AbstractC3169il.I1I(view.getId()) && (context = homeVideoItemFragment.getContext()) != null) {
            homeVideoItemFragment.getItem().setShowing(false);
            VideoInfoActivity.INSTANCE.open(context, homeVideoItemFragment.getItem().getPlayletId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$17(HomeVideoItemFragment homeVideoItemFragment, Boolean bool) {
        FrameLayout frameLayout;
        ItemHomeVideoBinding itemHomeVideoBinding = (ItemHomeVideoBinding) homeVideoItemFragment.getBinding();
        if (itemHomeVideoBinding != null && (frameLayout = itemHomeVideoBinding.f11904ill) != null) {
            if (bool.booleanValue()) {
                homeVideoItemFragment.showMask(frameLayout);
            } else {
                homeVideoItemFragment.hideMask(frameLayout);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$18(HomeVideoItemFragment homeVideoItemFragment, View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            try {
                HomeReadVideoMoreDialog.Companion companion = HomeReadVideoMoreDialog.INSTANCE;
                Context context = homeVideoItemFragment.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                companion.open((Activity) context, homeVideoItemFragment.getItem().getPlayletId(), homeVideoItemFragment.getItem().getPlayletEpisodesId());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$20(HomeVideoItemFragment homeVideoItemFragment, View view) {
        Context context;
        if (!AbstractC3169il.I1I(view.getId()) && (context = homeVideoItemFragment.getContext()) != null) {
            homeVideoItemFragment.getItem().setShowing(false);
            VideoActivity.INSTANCE.open(context, homeVideoItemFragment.getItem().getPlayletId(), homeVideoItemFragment.getItem().getEpisodesNo());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$27(final HomeVideoItemFragment homeVideoItemFragment, View view) {
        FullscreenLandscapeVideo fullscreenLandscapeVideo;
        if (!AbstractC3169il.I1I(view.getId())) {
            homeVideoItemFragment.openLandscapeVideo();
            ItemHomeVideoBinding itemHomeVideoBinding = (ItemHomeVideoBinding) homeVideoItemFragment.getBinding();
            if (itemHomeVideoBinding != null && (fullscreenLandscapeVideo = itemHomeVideoBinding.f11896L11) != null) {
                fullscreenLandscapeVideo.post(new Runnable() { // from class: com.novelah.page.recommend.iiIIi丨11
                    @Override // java.lang.Runnable
                    public final void run() {
                        HomeVideoItemFragment.initView$lambda$27$lambda$26(this.f9694ill);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$27$lambda$26(HomeVideoItemFragment homeVideoItemFragment) {
        FullscreenLandscapeVideo fullscreenLandscapeVideo;
        ItemHomeVideoBinding itemHomeVideoBinding = (ItemHomeVideoBinding) homeVideoItemFragment.getBinding();
        if (itemHomeVideoBinding != null && (fullscreenLandscapeVideo = itemHomeVideoBinding.f11896L11) != null) {
            fullscreenLandscapeVideo.setSubtitleBottomHeight(110.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$28(HomeVideoItemFragment homeVideoItemFragment, View view) {
        Context context = homeVideoItemFragment.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void openLandscapeVideo() {
        FullscreenLandscapeVideo fullscreenLandscapeVideo;
        ItemHomeVideoBinding itemHomeVideoBinding = (ItemHomeVideoBinding) getBinding();
        FullscreenLandscapeVideo fullscreenLandscapeVideo2 = null;
        if (itemHomeVideoBinding != null) {
            fullscreenLandscapeVideo = itemHomeVideoBinding.f11896L11;
        } else {
            fullscreenLandscapeVideo = null;
        }
        if (Ll1.IL1Iii(fullscreenLandscapeVideo)) {
            fullscreenLandscapeVideo2 = fullscreenLandscapeVideo;
        }
        if (fullscreenLandscapeVideo2 == null) {
            return;
        }
        fullscreenLandscapeVideo2.setTag(R$id.tag_is_moving_to_fullscreen, Boolean.TRUE);
        LandscapeVideoActivity.Companion companion = LandscapeVideoActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.open(contextRequireContext, fullscreenLandscapeVideo2, getItem());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelFragment
    @Nullable
    public StateLayout getStateLayout() {
        ItemHomeVideoBinding itemHomeVideoBinding = (ItemHomeVideoBinding) getBinding();
        if (itemHomeVideoBinding != null) {
            return itemHomeVideoBinding.f28627i1;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        ((HomeVideoItemViewModel) getMViewModel()).queryCommentNum(getItem().getPlayletId(), getItem().getPlayletEpisodesId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.TASK_DIALOG_SHOW_PAUSE_START_PLAY, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeVideoItemFragment$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                int iIntValue = ((Number) t).intValue();
                if (HomeBookFragment.INSTANCE.getSelectPos() == this.this$0.getIndex() && (SelfActivityManager.INSTANCE.getTopActivity() instanceof HomeActivity)) {
                    if (iIntValue == 1) {
                        p236i1iIiI.I1I.m16313I1L11L();
                    } else {
                        p236i1iIiI.I1I.m16315iI1iI();
                    }
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_ADD_STATE, Long.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeVideoItemFragment$observe$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                TextView textView;
                ImageView imageView;
                if (this.this$0.getItem().getPlayletId() == ((Number) t).longValue()) {
                    this.this$0.getItem().setPlayletCollect(1);
                    ItemHomeVideoBinding itemHomeVideoBindingAccess$getBinding = HomeVideoItemFragment.access$getBinding(this.this$0);
                    if (itemHomeVideoBindingAccess$getBinding != null && (imageView = itemHomeVideoBindingAccess$getBinding.f11893IIiI) != null) {
                        imageView.setImageResource(R$drawable.icon_follow_yes);
                    }
                    ItemHomeVideoBinding itemHomeVideoBindingAccess$getBinding2 = HomeVideoItemFragment.access$getBinding(this.this$0);
                    if (itemHomeVideoBindingAccess$getBinding2 == null || (textView = itemHomeVideoBindingAccess$getBinding2.f28628iI) == null) {
                        return;
                    }
                    textView.setText(this.this$0.getString(R$string.saved));
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_REMOVE_STATE, Long.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeVideoItemFragment$observe$$inlined$observe$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                TextView textView;
                ImageView imageView;
                if (this.this$0.getItem().getPlayletId() == ((Number) t).longValue()) {
                    this.this$0.getItem().setPlayletCollect(0);
                    ItemHomeVideoBinding itemHomeVideoBindingAccess$getBinding = HomeVideoItemFragment.access$getBinding(this.this$0);
                    if (itemHomeVideoBindingAccess$getBinding != null && (imageView = itemHomeVideoBindingAccess$getBinding.f11893IIiI) != null) {
                        imageView.setImageResource(R$drawable.icon_follow_no);
                    }
                    ItemHomeVideoBinding itemHomeVideoBindingAccess$getBinding2 = HomeVideoItemFragment.access$getBinding(this.this$0);
                    if (itemHomeVideoBindingAccess$getBinding2 == null || (textView = itemHomeVideoBindingAccess$getBinding2.f28628iI) == null) {
                        return;
                    }
                    textView.setText(this.this$0.getString(R$string.save));
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.BOOK_ITEM_NOTIFY, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeVideoItemFragment$observe$$inlined$observe$4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                FullscreenLandscapeVideo fullscreenLandscapeVideo;
                FullscreenLandscapeVideo fullscreenLandscapeVideo2;
                String url;
                FullscreenLandscapeVideo fullscreenLandscapeVideo3;
                int iIntValue = ((Number) t).intValue();
                if (iIntValue == this.this$0.getIndex()) {
                    if (this.this$0.getItem().getShowing()) {
                        ItemHomeVideoBinding itemHomeVideoBindingAccess$getBinding = HomeVideoItemFragment.access$getBinding(this.this$0);
                        if (itemHomeVideoBindingAccess$getBinding != null && (fullscreenLandscapeVideo3 = itemHomeVideoBindingAccess$getBinding.f11896L11) != null) {
                            fullscreenLandscapeVideo3.onVideoResume();
                        }
                    } else {
                        ItemHomeVideoBinding itemHomeVideoBindingAccess$getBinding2 = HomeVideoItemFragment.access$getBinding(this.this$0);
                        if (itemHomeVideoBindingAccess$getBinding2 != null && (fullscreenLandscapeVideo2 = itemHomeVideoBindingAccess$getBinding2.f11896L11) != null && (url = fullscreenLandscapeVideo2.getUrl()) != null) {
                            this.this$0.stopDownload(url);
                        }
                        ItemHomeVideoBinding itemHomeVideoBindingAccess$getBinding3 = HomeVideoItemFragment.access$getBinding(this.this$0);
                        if (itemHomeVideoBindingAccess$getBinding3 != null && (fullscreenLandscapeVideo = itemHomeVideoBindingAccess$getBinding3.f11896L11) != null) {
                            fullscreenLandscapeVideo.startPlayLogic();
                        }
                    }
                }
                this.this$0.getItem().setShowing(iIntValue == this.this$0.getIndex());
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.PLAYLET_COMMENT_COUNT, Long.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.recommend.HomeVideoItemFragment$observe$$inlined$observe$5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                if (this.this$0.getItem().getPlayletId() == ((Number) t).longValue()) {
                    HomeVideoItemFragment.access$getMViewModel(this.this$0).queryCommentNum(this.this$0.getItem().getPlayletId(), this.this$0.getItem().getPlayletEpisodesId());
                }
            }
        });
        ((HomeVideoItemViewModel) getMViewModel()).getVmQueryCommentNumResp().observe(getViewLifecycleOwner(), new HomeVideoItemFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.recommend.I1L丨11L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeVideoItemFragment.observe$lambda$8$lambda$7(this.f9666ill, (QueryCommentNumResp) obj);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        FullscreenLandscapeVideo fullscreenLandscapeVideo;
        ItemHomeVideoBinding itemHomeVideoBinding;
        FullscreenLandscapeVideo fullscreenLandscapeVideo2;
        super.onDestroy();
        ItemHomeVideoBinding itemHomeVideoBinding2 = (ItemHomeVideoBinding) getBinding();
        if (itemHomeVideoBinding2 != null && (fullscreenLandscapeVideo = itemHomeVideoBinding2.f11896L11) != null && !Intrinsics.areEqual(fullscreenLandscapeVideo.getTag(R$id.tag_is_moving_to_fullscreen), Boolean.TRUE) && (itemHomeVideoBinding = (ItemHomeVideoBinding) getBinding()) != null && (fullscreenLandscapeVideo2 = itemHomeVideoBinding.f11896L11) != null) {
            fullscreenLandscapeVideo2.release();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        FullscreenLandscapeVideo fullscreenLandscapeVideo;
        super.onPause();
        ItemHomeVideoBinding itemHomeVideoBinding = (ItemHomeVideoBinding) getBinding();
        if (itemHomeVideoBinding != null && (fullscreenLandscapeVideo = itemHomeVideoBinding.f11896L11) != null && !Intrinsics.areEqual(fullscreenLandscapeVideo.getTag(R$id.tag_is_moving_to_fullscreen), Boolean.TRUE)) {
            p236i1iIiI.I1I.m16315iI1iI();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        FullscreenLandscapeVideo fullscreenLandscapeVideo;
        super.onResume();
        ItemHomeVideoBinding itemHomeVideoBinding = (ItemHomeVideoBinding) getBinding();
        if (itemHomeVideoBinding != null && (fullscreenLandscapeVideo = itemHomeVideoBinding.f11896L11) != null) {
            if (Intrinsics.areEqual(fullscreenLandscapeVideo.getTag(R$id.tag_is_moving_to_portrait), Boolean.TRUE)) {
                fullscreenLandscapeVideo.setTag(R$id.tag_is_moving_to_portrait, Boolean.FALSE);
            } else {
                p236i1iIiI.I1I.m16313I1L11L();
            }
        }
    }
}
