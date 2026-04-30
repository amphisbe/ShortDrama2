package com.novelah.widget;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.novelah.key.AppConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.RandomPlayletListResp;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.page.video.VideoActivity;
import com.novelah.page.video.adapter.SampleCoverVideo;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.ViewPlayGalleryLayoutBinding;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.smartdigimkt.q0.b;
import com.youth.banner.Banner;
import com.youth.banner.adapter.BannerAdapter;
import com.youth.banner.listener.OnPageChangeListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.osgi.framework.AdminPermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002)*B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u000fJ\u0018\u0010%\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\nH\u0007J\b\u0010'\u001a\u00020\"H\u0007J\u0006\u0010(\u001a\u00020\"R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006+"}, d2 = {"Lcom/novelah/widget/PlayGalleryView;", "Landroid/widget/RelativeLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/novelah/storyon/databinding/ViewPlayGalleryLayoutBinding;", "viewRandomPlayletListResp", "Lcom/novelah/net/response/RandomPlayletListResp;", "selectPos", "getSelectPos", "()I", "setSelectPos", "(I)V", "scaleAnimation", "Landroid/view/animation/ScaleAnimation;", "getScaleAnimation", "()Landroid/view/animation/ScaleAnimation;", "setScaleAnimation", "(Landroid/view/animation/ScaleAnimation;)V", "animationSet", "Landroid/view/animation/AnimationSet;", "getAnimationSet", "()Landroid/view/animation/AnimationSet;", "setAnimationSet", "(Landroid/view/animation/AnimationSet;)V", "initView", "", "setRandomPlayletListResp", "mRandomPlayletListResp", "playPostion", b.b0, "stopAll", "playByAdClose", "BannerShortPlayAdapter", "BannerShortPlayHolder", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayGalleryView extends RelativeLayout {
    private AnimationSet animationSet;
    private ViewPlayGalleryLayoutBinding binding;
    private Context context;
    private ScaleAnimation scaleAnimation;
    private int selectPos;
    private RandomPlayletListResp viewRandomPlayletListResp;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0017J(\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0017J\u0010\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/novelah/widget/PlayGalleryView$BannerShortPlayAdapter;", "Lcom/youth/banner/adapter/BannerAdapter;", "Lcom/novelah/net/response/ShortVideoPlay;", "Lcom/novelah/widget/PlayGalleryView$BannerShortPlayHolder;", "datas", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "<init>", "(Ljava/util/List;Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "onCreateHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindView", "", "holder", "data", b.b0, "size", "resolveFullBtn", "standardGSYVideoPlayer", "Lcom/shuyu/gsyvideoplayer/video/StandardGSYVideoPlayer;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BannerShortPlayAdapter extends BannerAdapter<ShortVideoPlay, BannerShortPlayHolder> {
        private Context context;
        private final FragmentManager fragmentManager;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BannerShortPlayAdapter(List<ShortVideoPlay> datas, Context context, FragmentManager fragmentManager) {
            super(datas);
            Intrinsics.checkNotNullParameter(datas, "datas");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            this.context = context;
            this.fragmentManager = fragmentManager;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBindView$lambda$3(int i) {
            if (i == 2) {
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEOSTATE_ACTIVITY, Integer.class).I1I(1);
            } else {
                Bus bus2 = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEOSTATE_ACTIVITY, Integer.class).I1I(2);
            }
        }

        private final void resolveFullBtn(StandardGSYVideoPlayer standardGSYVideoPlayer) {
            standardGSYVideoPlayer.startWindowFullscreen(this.context, true, true);
        }

        public final Context getContext() {
            return this.context;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x010e  */
        @Override // com.youth.banner.holder.IViewHolder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onBindView(final com.novelah.widget.PlayGalleryView.BannerShortPlayHolder r7, final com.novelah.net.response.ShortVideoPlay r8, int r9, int r10) {
            /*
                Method dump skipped, instruction units count: 442
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.PlayGalleryView.BannerShortPlayAdapter.onBindView(com.novelah.widget.PlayGalleryView$BannerShortPlayHolder, com.novelah.net.response.ShortVideoPlay, int, int):void");
        }

        @Override // com.youth.banner.holder.IViewHolder
        public BannerShortPlayHolder onCreateHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_banner_short_play_layout, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new BannerShortPlayHolder(viewInflate);
        }

        public final void setContext(Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            this.context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBindView$lambda$0(ShortVideoPlay shortVideoPlay, BannerShortPlayAdapter bannerShortPlayAdapter, View view) {
            if (Intrinsics.areEqual(shortVideoPlay.getFromChannel(), "fameink")) {
                VideoActivity.Companion.open$default(VideoActivity.INSTANCE, bannerShortPlayAdapter.context, shortVideoPlay.getPlayletId(), false, 4, null);
            }
            Context context = bannerShortPlayAdapter.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).finish();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBindView$lambda$2(BannerShortPlayHolder bannerShortPlayHolder, ShortVideoPlay shortVideoPlay, long j, long j2, long j3, long j4) {
            bannerShortPlayHolder.getGsyVideoPlayer().getBottomContainer().setVisibility(8);
            bannerShortPlayHolder.getGsyVideoPlayer().getSeekBar().setProgress((int) j);
            if (!shortVideoPlay.getSaveWatch().booleanValue() && j3 >= 20000) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new PlayGalleryView$BannerShortPlayAdapter$onBindView$3$1(shortVideoPlay, null), 3, null);
                shortVideoPlay.setSaveWatch(Boolean.TRUE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBindView$lambda$4(BannerShortPlayAdapter bannerShortPlayAdapter, BannerShortPlayHolder bannerShortPlayHolder, View view) {
            bannerShortPlayAdapter.resolveFullBtn(bannerShortPlayHolder.getGsyVideoPlayer());
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\"\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\u0005R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/novelah/widget/PlayGalleryView$BannerShortPlayHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Landroid/widget/FrameLayout;", "flShort", "Landroid/widget/FrameLayout;", "getFlShort", "()Landroid/widget/FrameLayout;", "setFlShort", "(Landroid/widget/FrameLayout;)V", "Lcom/novelah/page/video/adapter/SampleCoverVideo;", "gsyVideoPlayer", "Lcom/novelah/page/video/adapter/SampleCoverVideo;", "getGsyVideoPlayer", "()Lcom/novelah/page/video/adapter/SampleCoverVideo;", "setGsyVideoPlayer", "(Lcom/novelah/page/video/adapter/SampleCoverVideo;)V", "Landroid/widget/ImageView;", "bannerImage", "Landroid/widget/ImageView;", "getBannerImage", "()Landroid/widget/ImageView;", "setBannerImage", "(Landroid/widget/ImageView;)V", "Landroid/widget/RelativeLayout;", "cardImage", "Landroid/widget/RelativeLayout;", "getCardImage", "()Landroid/widget/RelativeLayout;", "setCardImage", "(Landroid/widget/RelativeLayout;)V", "view_root", "Landroid/view/View;", "getView_root", "()Landroid/view/View;", "setView_root", "L丨i丨i1/IL1Iii;", "gsyVideoOptionBuilder", "L丨i丨i1/IL1Iii;", "getGsyVideoOptionBuilder", "()L丨i丨i1/IL1Iii;", "setGsyVideoOptionBuilder", "(L丨i丨i1/IL1Iii;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BannerShortPlayHolder extends RecyclerView.ViewHolder {
        private ImageView bannerImage;
        private RelativeLayout cardImage;
        private FrameLayout flShort;
        private p250ii1.IL1Iii gsyVideoOptionBuilder;
        private SampleCoverVideo gsyVideoPlayer;
        private View view_root;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BannerShortPlayHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R$id.fl_short);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.flShort = (FrameLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.video_item_player);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.gsyVideoPlayer = (SampleCoverVideo) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.banner_image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.bannerImage = (ImageView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R$id.card_image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.cardImage = (RelativeLayout) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R$id.view_root);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.view_root = viewFindViewById5;
            this.gsyVideoOptionBuilder = new p250ii1.IL1Iii();
        }

        public final ImageView getBannerImage() {
            return this.bannerImage;
        }

        public final RelativeLayout getCardImage() {
            return this.cardImage;
        }

        public final FrameLayout getFlShort() {
            return this.flShort;
        }

        public final p250ii1.IL1Iii getGsyVideoOptionBuilder() {
            return this.gsyVideoOptionBuilder;
        }

        public final SampleCoverVideo getGsyVideoPlayer() {
            return this.gsyVideoPlayer;
        }

        public final View getView_root() {
            return this.view_root;
        }

        public final void setBannerImage(ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.bannerImage = imageView;
        }

        public final void setCardImage(RelativeLayout relativeLayout) {
            Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
            this.cardImage = relativeLayout;
        }

        public final void setFlShort(FrameLayout frameLayout) {
            Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
            this.flShort = frameLayout;
        }

        public final void setGsyVideoOptionBuilder(p250ii1.IL1Iii iL1Iii) {
            Intrinsics.checkNotNullParameter(iL1Iii, "<set-?>");
            this.gsyVideoOptionBuilder = iL1Iii;
        }

        public final void setGsyVideoPlayer(SampleCoverVideo sampleCoverVideo) {
            Intrinsics.checkNotNullParameter(sampleCoverVideo, "<set-?>");
            this.gsyVideoPlayer = sampleCoverVideo;
        }

        public final void setView_root(View view) {
            Intrinsics.checkNotNullParameter(view, "<set-?>");
            this.view_root = view;
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.PlayGalleryView$setRandomPlayletListResp$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/novelah/widget/PlayGalleryView$setRandomPlayletListResp$2", "Lcom/youth/banner/listener/OnPageChangeListener;", "onPageScrolled", "", b.b0, "", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "onPageScrollStateChanged", "state", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements OnPageChangeListener {
        final /* synthetic */ RandomPlayletListResp $mRandomPlayletListResp;

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }

        public AnonymousClass2(RandomPlayletListResp randomPlayletListResp) {
            this.$mRandomPlayletListResp = randomPlayletListResp;
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageSelected(final int position) {
            PlayGalleryView.this.setSelectPos(position);
            ViewPlayGalleryLayoutBinding viewPlayGalleryLayoutBinding = null;
            if (this.$mRandomPlayletListResp.getShowShortSeriesList().size() > position && position >= 0) {
                ViewPlayGalleryLayoutBinding viewPlayGalleryLayoutBinding2 = PlayGalleryView.this.binding;
                if (viewPlayGalleryLayoutBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    viewPlayGalleryLayoutBinding2 = null;
                }
                viewPlayGalleryLayoutBinding2.f28852LLL.setText(this.$mRandomPlayletListResp.getShowShortSeriesList().get(position).getPlayletName());
            }
            ViewPlayGalleryLayoutBinding viewPlayGalleryLayoutBinding3 = PlayGalleryView.this.binding;
            if (viewPlayGalleryLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                viewPlayGalleryLayoutBinding = viewPlayGalleryLayoutBinding3;
            }
            Banner banner = viewPlayGalleryLayoutBinding.f13019;
            final PlayGalleryView playGalleryView = PlayGalleryView.this;
            final RandomPlayletListResp randomPlayletListResp = this.$mRandomPlayletListResp;
            banner.postDelayed(new Runnable() { // from class: com.novelah.widget.I1L丨11L
                @Override // java.lang.Runnable
                public final void run() {
                    playGalleryView.playPostion(randomPlayletListResp, position);
                }
            }, 500L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayGalleryView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.scaleAnimation = new ScaleAnimation(1.0f, 0.2f, 1.0f, 0.2f, 1, 0.0f, 1, 1.0f);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(this.scaleAnimation);
        animationSet.setDuration(500L);
        animationSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animationSet.setFillAfter(true);
        this.animationSet = animationSet;
        this.context = context;
        initView(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(Context context, View view) {
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
    }

    public final AnimationSet getAnimationSet() {
        return this.animationSet;
    }

    public final ScaleAnimation getScaleAnimation() {
        return this.scaleAnimation;
    }

    public final int getSelectPos() {
        return this.selectPos;
    }

    public final void playByAdClose() {
        int i;
        RandomPlayletListResp randomPlayletListResp = this.viewRandomPlayletListResp;
        if (randomPlayletListResp == null || (i = this.selectPos) < 0 || i >= randomPlayletListResp.getShowShortSeriesList().size()) {
            return;
        }
        playPostion(randomPlayletListResp, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0122 A[Catch: Exception -> 0x0064, TryCatch #0 {Exception -> 0x0064, blocks: (B:19:0x005b, B:21:0x005f, B:24:0x0067, B:26:0x007c, B:28:0x0080, B:31:0x00c1, B:34:0x00d8, B:36:0x00e2, B:38:0x0118, B:39:0x0122, B:41:0x0162, B:42:0x016f), top: B:47:0x005b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void playPostion(com.novelah.net.response.RandomPlayletListResp r17, int r18) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.PlayGalleryView.playPostion(com.novelah.net.response.RandomPlayletListResp, int):void");
    }

    public final void setAnimationSet(AnimationSet animationSet) {
        Intrinsics.checkNotNullParameter(animationSet, "<set-?>");
        this.animationSet = animationSet;
    }

    public final void setRandomPlayletListResp(final RandomPlayletListResp mRandomPlayletListResp) {
        Intrinsics.checkNotNullParameter(mRandomPlayletListResp, "mRandomPlayletListResp");
        this.viewRandomPlayletListResp = mRandomPlayletListResp;
        if (!Intrinsics.areEqual(mRandomPlayletListResp.getLikeTitle(), mRandomPlayletListResp.getShowTitle())) {
            MMKVUtils.INSTANCE.putLong(AppConstant.PLAY_INTERVAL_TIME, Long.valueOf(System.currentTimeMillis()));
        }
        if (mRandomPlayletListResp.getShowShortSeriesList().isEmpty()) {
            return;
        }
        ViewPlayGalleryLayoutBinding viewPlayGalleryLayoutBinding = this.binding;
        ViewPlayGalleryLayoutBinding viewPlayGalleryLayoutBinding2 = null;
        if (viewPlayGalleryLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            viewPlayGalleryLayoutBinding = null;
        }
        viewPlayGalleryLayoutBinding.f13013IIiI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.il丨l丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlayGalleryView.setRandomPlayletListResp$lambda$3(mRandomPlayletListResp, this, view);
            }
        });
        setVisibility(0);
        ViewPlayGalleryLayoutBinding viewPlayGalleryLayoutBinding3 = this.binding;
        if (viewPlayGalleryLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            viewPlayGalleryLayoutBinding3 = null;
        }
        viewPlayGalleryLayoutBinding3.f13016iI1iI.setText(mRandomPlayletListResp.getShowTitle());
        ViewPlayGalleryLayoutBinding viewPlayGalleryLayoutBinding4 = this.binding;
        if (viewPlayGalleryLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            viewPlayGalleryLayoutBinding4 = null;
        }
        viewPlayGalleryLayoutBinding4.f28852LLL.setText(mRandomPlayletListResp.getShowShortSeriesList().get(0).getPlayletName());
        ViewPlayGalleryLayoutBinding viewPlayGalleryLayoutBinding5 = this.binding;
        if (viewPlayGalleryLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            viewPlayGalleryLayoutBinding5 = null;
        }
        viewPlayGalleryLayoutBinding5.f13019.setBannerGalleryEffect(40, 20, 0.85f);
        ViewPlayGalleryLayoutBinding viewPlayGalleryLayoutBinding6 = this.binding;
        if (viewPlayGalleryLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            viewPlayGalleryLayoutBinding6 = null;
        }
        viewPlayGalleryLayoutBinding6.f13019.addOnPageChangeListener(new AnonymousClass2(mRandomPlayletListResp));
        ViewPlayGalleryLayoutBinding viewPlayGalleryLayoutBinding7 = this.binding;
        if (viewPlayGalleryLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            viewPlayGalleryLayoutBinding7 = null;
        }
        Banner banner = viewPlayGalleryLayoutBinding7.f13019;
        List<ShortVideoPlay> showShortSeriesList = mRandomPlayletListResp.getShowShortSeriesList();
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        banner.setAdapter(new BannerShortPlayAdapter(showShortSeriesList, context, supportFragmentManager));
        ViewPlayGalleryLayoutBinding viewPlayGalleryLayoutBinding8 = this.binding;
        if (viewPlayGalleryLayoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            viewPlayGalleryLayoutBinding2 = viewPlayGalleryLayoutBinding8;
        }
        viewPlayGalleryLayoutBinding2.f13019.postDelayed(new Runnable() { // from class: com.novelah.widget.丨丨丨丨
            @Override // java.lang.Runnable
            public final void run() {
                this.f13857ill.playPostion(mRandomPlayletListResp, 0);
            }
        }, 500L);
    }

    public final void setScaleAnimation(ScaleAnimation scaleAnimation) {
        Intrinsics.checkNotNullParameter(scaleAnimation, "<set-?>");
        this.scaleAnimation = scaleAnimation;
    }

    public final void setSelectPos(int i) {
        this.selectPos = i;
    }

    public final void stopAll() {
        RecyclerView.LayoutManager layoutManager;
        int childCount;
        ViewPlayGalleryLayoutBinding viewPlayGalleryLayoutBinding = this.binding;
        if (viewPlayGalleryLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            viewPlayGalleryLayoutBinding = null;
        }
        View childAt = viewPlayGalleryLayoutBinding.f13019.getViewPager2().getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (childCount = layoutManager.getChildCount()) == 0) {
            return;
        }
        for (int i = 0; i < childCount; i++) {
            View childAt2 = layoutManager.getChildAt(i);
            if (childAt2 != null) {
                try {
                    RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(childAt2);
                    if ((childViewHolder instanceof BannerShortPlayHolder) && ((BannerShortPlayHolder) childViewHolder).getGsyVideoPlayer().getVisibility() == 0) {
                        ((BannerShortPlayHolder) childViewHolder).getGsyVideoPlayer().getGSYVideoManager().m13168IIiI();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private final void initView(final Context context) {
        ViewPlayGalleryLayoutBinding viewPlayGalleryLayoutBindingBind = ViewPlayGalleryLayoutBinding.bind(LayoutInflater.from(context).inflate(R$layout.view_play_gallery_layout, (ViewGroup) this, true));
        this.binding = viewPlayGalleryLayoutBindingBind;
        ViewPlayGalleryLayoutBinding viewPlayGalleryLayoutBinding = null;
        if (viewPlayGalleryLayoutBindingBind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            viewPlayGalleryLayoutBindingBind = null;
        }
        viewPlayGalleryLayoutBindingBind.f13015LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.L11丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlayGalleryView.initView$lambda$1(context, view);
            }
        });
        setVisibility(8);
        ViewPlayGalleryLayoutBinding viewPlayGalleryLayoutBinding2 = this.binding;
        if (viewPlayGalleryLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            viewPlayGalleryLayoutBinding = viewPlayGalleryLayoutBinding2;
        }
        viewPlayGalleryLayoutBinding.f13018lliiI1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.LlIl丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlayGalleryView.initView$lambda$2(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRandomPlayletListResp$lambda$3(RandomPlayletListResp randomPlayletListResp, PlayGalleryView playGalleryView, View view) {
        int size = randomPlayletListResp.getShowShortSeriesList().size();
        int i = playGalleryView.selectPos;
        if (size > i && i >= 0) {
            ShortVideoPlay shortVideoPlay = randomPlayletListResp.getShowShortSeriesList().get(playGalleryView.selectPos);
            if (Intrinsics.areEqual(shortVideoPlay.getFromChannel(), "fameink")) {
                VideoActivity.Companion.open$default(VideoActivity.INSTANCE, playGalleryView.context, shortVideoPlay.getPlayletId(), false, 4, null);
            }
            Context context = playGalleryView.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).finish();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayGalleryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.scaleAnimation = new ScaleAnimation(1.0f, 0.2f, 1.0f, 0.2f, 1, 0.0f, 1, 1.0f);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(this.scaleAnimation);
        animationSet.setDuration(500L);
        animationSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animationSet.setFillAfter(true);
        this.animationSet = animationSet;
        this.context = context;
        initView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayGalleryView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.scaleAnimation = new ScaleAnimation(1.0f, 0.2f, 1.0f, 0.2f, 1, 0.0f, 1, 1.0f);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(this.scaleAnimation);
        animationSet.setDuration(500L);
        animationSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animationSet.setFillAfter(true);
        this.animationSet = animationSet;
        this.context = context;
        initView(context);
    }
}
