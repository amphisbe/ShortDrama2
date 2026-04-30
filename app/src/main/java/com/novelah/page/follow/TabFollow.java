package com.novelah.page.follow;

import LlIILI.IL1Iii;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.example.mvvm.base.BaseFragment;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.enums.PopupPosition;
import com.novelah.adapter.VP2Adapter;
import com.novelah.dialog.ImportLocalBooksDialog;
import com.novelah.key.AppConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.PointsRatioResp;
import com.novelah.page.history.ViewHistoryActivity;
import com.novelah.page.home.HomeActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentTabFollowBinding;
import com.novelah.util.LoginUtil;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.banner.BannerADUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0019H\u0014J\b\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u0019H\u0016J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\rH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011¨\u0006!"}, d2 = {"Lcom/novelah/page/follow/TabFollow;", "Lcom/example/mvvm/base/BaseFragment;", "Lcom/novelah/storyon/databinding/FragmentTabFollowBinding;", "<init>", "()V", "isShowVideo", "", "mPointsRatioResp", "Lcom/novelah/net/response/PointsRatioResp;", "bannerADUtil", "Lcom/ruite/ad/banner/BannerADUtil;", "texts", "", "", "getTexts", "()Ljava/util/List;", "setTexts", "(Ljava/util/List;)V", "fragments", "Landroidx/fragment/app/Fragment;", "getFragments", "setFragments", "getLayoutRes", "", "initView", "", "lazyInitData", "initObserver", "onResume", "onPause", "initAd", "adPositionCode", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabFollow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabFollow.kt\ncom/novelah/page/follow/TabFollow\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,351:1\n19#2,4:352\n19#2,4:356\n19#2,4:360\n19#2,4:364\n1#3:368\n*S KotlinDebug\n*F\n+ 1 TabFollow.kt\ncom/novelah/page/follow/TabFollow\n*L\n222#1:352,4\n225#1:356,4\n230#1:360,4\n235#1:364,4\n*E\n"})
public final class TabFollow extends BaseFragment<FragmentTabFollowBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static int fragmentCount = 1;
    private static int selectPosition;

    @Nullable
    private BannerADUtil bannerADUtil;
    private boolean isShowVideo;

    @Nullable
    private PointsRatioResp mPointsRatioResp;

    @NotNull
    private List<String> texts = new ArrayList();

    @NotNull
    private List<Fragment> fragments = new ArrayList();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/novelah/page/follow/TabFollow$Companion;", "", "<init>", "()V", "selectPosition", "", "getSelectPosition", "()I", "setSelectPosition", "(I)V", "fragmentCount", "getFragmentCount", "setFragmentCount", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getFragmentCount() {
            return TabFollow.fragmentCount;
        }

        public final int getSelectPosition() {
            return TabFollow.selectPosition;
        }

        public final void setFragmentCount(int i) {
            TabFollow.fragmentCount = i;
        }

        public final void setSelectPosition(int i) {
            TabFollow.selectPosition = i;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.TabFollow$onResume$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.TabFollow$onResume$1", f = "TabFollow.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C27201(Continuation<? super C27201> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TabFollow.this.new C27201(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ViewPager2 viewPager2;
            ImageView imageView;
            TextView textView;
            LinearLayout linearLayout;
            LinearLayout linearLayout2;
            ImageView imageView2;
            TextView textView2;
            LinearLayout linearLayout3;
            LinearLayout linearLayout4;
            ImageView imageView3;
            TextView textView3;
            LinearLayout linearLayout5;
            LinearLayout linearLayout6;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                TabFollow$onResume$1$bean$1 tabFollow$onResume$1$bean$1 = new TabFollow$onResume$1$bean$1(null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, tabFollow$onResume$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PointsRatioResp pointsRatioResp = (PointsRatioResp) obj;
            if (pointsRatioResp != null) {
                TabFollow.this.mPointsRatioResp = pointsRatioResp;
                FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding = TabFollow.access$getBinding(TabFollow.this);
                if (fragmentTabFollowBindingAccess$getBinding != null && (viewPager2 = fragmentTabFollowBindingAccess$getBinding.f28569iIilII1) != null) {
                    TabFollow tabFollow = TabFollow.this;
                    int currentItem = viewPager2.getCurrentItem();
                    int i2 = R$drawable.ic_follow_book;
                    if (currentItem == 0) {
                        FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding2 = TabFollow.access$getBinding(tabFollow);
                        if (fragmentTabFollowBindingAccess$getBinding2 != null && (linearLayout = fragmentTabFollowBindingAccess$getBinding2.f11547lliiI1) != null) {
                            linearLayout.setVisibility(0);
                        }
                        FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding3 = TabFollow.access$getBinding(tabFollow);
                        if (fragmentTabFollowBindingAccess$getBinding3 != null && (textView = fragmentTabFollowBindingAccess$getBinding3.f11548li11) != null) {
                            textView.setText(tabFollow.getString(R$string.read_minute, tabFollow.isShowVideo ? String.valueOf(pointsRatioResp.getReadMinutesNovel() + pointsRatioResp.getReadMinutesPlaylet()) : String.valueOf(pointsRatioResp.getReadMinutesNovel())));
                        }
                        FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding4 = TabFollow.access$getBinding(tabFollow);
                        if (fragmentTabFollowBindingAccess$getBinding4 != null && (imageView = fragmentTabFollowBindingAccess$getBinding4.f11544LlIl) != null) {
                            if (tabFollow.isShowVideo) {
                                i2 = R$drawable.ic_follow_all;
                            }
                            imageView.setImageResource(i2);
                        }
                    } else if (currentItem != 1) {
                        if (currentItem != 2) {
                            FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding5 = TabFollow.access$getBinding(tabFollow);
                            if (fragmentTabFollowBindingAccess$getBinding5 != null && (linearLayout6 = fragmentTabFollowBindingAccess$getBinding5.f11547lliiI1) != null) {
                                linearLayout6.setVisibility(4);
                            }
                        } else if (tabFollow.isShowVideo) {
                            FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding6 = TabFollow.access$getBinding(tabFollow);
                            if (fragmentTabFollowBindingAccess$getBinding6 != null && (linearLayout5 = fragmentTabFollowBindingAccess$getBinding6.f11547lliiI1) != null) {
                                linearLayout5.setVisibility(0);
                            }
                            FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding7 = TabFollow.access$getBinding(tabFollow);
                            if (fragmentTabFollowBindingAccess$getBinding7 != null && (textView3 = fragmentTabFollowBindingAccess$getBinding7.f11548li11) != null) {
                                textView3.setText(tabFollow.getString(R$string.read_minute, String.valueOf(pointsRatioResp.getReadMinutesNovel())));
                            }
                            FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding8 = TabFollow.access$getBinding(tabFollow);
                            if (fragmentTabFollowBindingAccess$getBinding8 != null && (imageView3 = fragmentTabFollowBindingAccess$getBinding8.f11544LlIl) != null) {
                                imageView3.setImageResource(R$drawable.ic_follow_book);
                            }
                        } else {
                            FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding9 = TabFollow.access$getBinding(tabFollow);
                            if (fragmentTabFollowBindingAccess$getBinding9 != null && (linearLayout4 = fragmentTabFollowBindingAccess$getBinding9.f11547lliiI1) != null) {
                                linearLayout4.setVisibility(4);
                            }
                        }
                    } else if (tabFollow.isShowVideo) {
                        FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding10 = TabFollow.access$getBinding(tabFollow);
                        if (fragmentTabFollowBindingAccess$getBinding10 != null && (linearLayout3 = fragmentTabFollowBindingAccess$getBinding10.f11547lliiI1) != null) {
                            linearLayout3.setVisibility(0);
                        }
                        FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding11 = TabFollow.access$getBinding(tabFollow);
                        if (fragmentTabFollowBindingAccess$getBinding11 != null && (textView2 = fragmentTabFollowBindingAccess$getBinding11.f11548li11) != null) {
                            textView2.setText(tabFollow.getString(R$string.read_minute, String.valueOf(pointsRatioResp.getReadMinutesPlaylet())));
                        }
                        FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding12 = TabFollow.access$getBinding(tabFollow);
                        if (fragmentTabFollowBindingAccess$getBinding12 != null && (imageView2 = fragmentTabFollowBindingAccess$getBinding12.f11544LlIl) != null) {
                            imageView2.setImageResource(R$drawable.ic_follow_video);
                        }
                    } else {
                        FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding13 = TabFollow.access$getBinding(tabFollow);
                        if (fragmentTabFollowBindingAccess$getBinding13 != null && (linearLayout2 = fragmentTabFollowBindingAccess$getBinding13.f11547lliiI1) != null) {
                            linearLayout2.setVisibility(4);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C27201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_tab_follow;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        RelativeLayout relativeLayout;
        LinearLayout linearLayout;
        TextView textView;
        ImageView imageView;
        ImageView imageView2;
        ViewPager2 viewPager2;
        MagicIndicator magicIndicator;
        ViewPager2 viewPager22;
        RelativeLayout relativeLayout2;
        this.isShowVideo = true;
        if (MMKVUtils.INSTANCE.getInt(AppConstant.NOVEL_IS_SHOW, 0) == 1) {
            if (this.isShowVideo) {
                List<String> list = this.texts;
                String string = getString(R$string.key41_finovel);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                list.add(string);
                List<String> list2 = this.texts;
                String string2 = getString(R$string.tab_short);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                list2.add(string2);
            }
            List<String> list3 = this.texts;
            String string3 = getResources().getString(R$string.tab_bookrack);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            list3.add(string3);
            List<String> list4 = this.texts;
            String string4 = getResources().getString(R$string.author);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            list4.add(string4);
            if (this.isShowVideo) {
                this.fragments.add(new AllFollowFragment());
                this.fragments.add(new VideoFollowFragment());
            }
            this.fragments.add(new BookRackFragment());
            this.fragments.add(new AuthorFollowFragment());
            FragmentTabFollowBinding binding = getBinding();
            if (binding != null && (relativeLayout2 = binding.f11545iI1iI) != null) {
                relativeLayout2.setVisibility(0);
            }
            fragmentCount = 4;
        } else {
            List<String> list5 = this.texts;
            String string5 = getString(R$string.tab_short);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            list5.add(string5);
            this.fragments.add(new VideoFollowFragment());
            FragmentTabFollowBinding binding2 = getBinding();
            if (binding2 != null && (relativeLayout = binding2.f11545iI1iI) != null) {
                relativeLayout.setVisibility(8);
            }
            fragmentCount = 1;
        }
        FragmentTabFollowBinding binding3 = getBinding();
        if (binding3 != null && (viewPager22 = binding3.f28569iIilII1) != null) {
            viewPager22.setAdapter(new VP2Adapter(this, this.fragments));
        }
        CommonNavigator commonNavigator = new CommonNavigator(requireContext());
        commonNavigator.setAdjustMode(false);
        Context contextRequireContext = requireContext();
        List<String> list6 = this.texts;
        FragmentTabFollowBinding binding4 = getBinding();
        commonNavigator.setAdapter(new com.novelah.adapter.ILil(contextRequireContext, list6, binding4 != null ? binding4.f28569iIilII1 : null));
        FragmentTabFollowBinding binding5 = getBinding();
        if (binding5 != null && (magicIndicator = binding5.f28567LLL) != null) {
            magicIndicator.setNavigator(commonNavigator);
        }
        FragmentTabFollowBinding binding6 = getBinding();
        if (binding6 != null && (viewPager2 = binding6.f28569iIilII1) != null) {
            viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.novelah.page.follow.TabFollow.initView.1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageSelected(int position) {
                    TextView textView2;
                    ImageView imageView3;
                    TextView textView3;
                    LinearLayout linearLayout2;
                    LinearLayout linearLayout3;
                    TextView textView4;
                    ImageView imageView4;
                    TextView textView5;
                    LinearLayout linearLayout4;
                    LinearLayout linearLayout5;
                    TextView textView6;
                    ImageView imageView5;
                    TextView textView7;
                    LinearLayout linearLayout6;
                    LinearLayout linearLayout7;
                    Context context;
                    MagicIndicator magicIndicator2;
                    super.onPageSelected(position);
                    TabFollow.INSTANCE.setSelectPosition(position);
                    FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding = TabFollow.access$getBinding(TabFollow.this);
                    if (fragmentTabFollowBindingAccess$getBinding != null && (magicIndicator2 = fragmentTabFollowBindingAccess$getBinding.f28567LLL) != null) {
                        magicIndicator2.I1I(position);
                    }
                    if (position == TabFollow.this.getFragments().size() - 1 && TabFollow.this.getFragments().size() == 4 && (context = TabFollow.this.getContext()) != null) {
                        LoginUtil.INSTANCE.isLogin(context);
                    }
                    int i = R$drawable.ic_follow_book;
                    if (position == 0) {
                        FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding2 = TabFollow.access$getBinding(TabFollow.this);
                        if (fragmentTabFollowBindingAccess$getBinding2 != null && (linearLayout2 = fragmentTabFollowBindingAccess$getBinding2.f11547lliiI1) != null) {
                            linearLayout2.setVisibility(0);
                        }
                        PointsRatioResp pointsRatioResp = TabFollow.this.mPointsRatioResp;
                        if (pointsRatioResp != null) {
                            TabFollow tabFollow = TabFollow.this;
                            FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding3 = TabFollow.access$getBinding(tabFollow);
                            if (fragmentTabFollowBindingAccess$getBinding3 != null && (textView3 = fragmentTabFollowBindingAccess$getBinding3.f11548li11) != null) {
                                textView3.setText(tabFollow.getString(R$string.read_minute, tabFollow.isShowVideo ? String.valueOf(pointsRatioResp.getReadMinutesNovel() + pointsRatioResp.getReadMinutesPlaylet()) : String.valueOf(pointsRatioResp.getReadMinutesNovel())));
                            }
                        } else {
                            TabFollow tabFollow2 = TabFollow.this;
                            FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding4 = TabFollow.access$getBinding(tabFollow2);
                            if (fragmentTabFollowBindingAccess$getBinding4 != null && (textView2 = fragmentTabFollowBindingAccess$getBinding4.f11548li11) != null) {
                                textView2.setText(tabFollow2.getString(R$string.read_minute, "0"));
                            }
                        }
                        FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding5 = TabFollow.access$getBinding(TabFollow.this);
                        if (fragmentTabFollowBindingAccess$getBinding5 == null || (imageView3 = fragmentTabFollowBindingAccess$getBinding5.f11544LlIl) == null) {
                            return;
                        }
                        if (TabFollow.this.isShowVideo) {
                            i = R$drawable.ic_follow_all;
                        }
                        imageView3.setImageResource(i);
                        return;
                    }
                    if (position == 1) {
                        if (!TabFollow.this.isShowVideo) {
                            FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding6 = TabFollow.access$getBinding(TabFollow.this);
                            if (fragmentTabFollowBindingAccess$getBinding6 == null || (linearLayout3 = fragmentTabFollowBindingAccess$getBinding6.f11547lliiI1) == null) {
                                return;
                            }
                            linearLayout3.setVisibility(4);
                            return;
                        }
                        FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding7 = TabFollow.access$getBinding(TabFollow.this);
                        if (fragmentTabFollowBindingAccess$getBinding7 != null && (linearLayout4 = fragmentTabFollowBindingAccess$getBinding7.f11547lliiI1) != null) {
                            linearLayout4.setVisibility(0);
                        }
                        PointsRatioResp pointsRatioResp2 = TabFollow.this.mPointsRatioResp;
                        if (pointsRatioResp2 != null) {
                            TabFollow tabFollow3 = TabFollow.this;
                            FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding8 = TabFollow.access$getBinding(tabFollow3);
                            if (fragmentTabFollowBindingAccess$getBinding8 != null && (textView5 = fragmentTabFollowBindingAccess$getBinding8.f11548li11) != null) {
                                textView5.setText(tabFollow3.getString(R$string.read_minute, String.valueOf(pointsRatioResp2.getReadMinutesPlaylet())));
                            }
                        } else {
                            TabFollow tabFollow4 = TabFollow.this;
                            FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding9 = TabFollow.access$getBinding(tabFollow4);
                            if (fragmentTabFollowBindingAccess$getBinding9 != null && (textView4 = fragmentTabFollowBindingAccess$getBinding9.f11548li11) != null) {
                                textView4.setText(tabFollow4.getString(R$string.read_minute, "0"));
                            }
                        }
                        FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding10 = TabFollow.access$getBinding(TabFollow.this);
                        if (fragmentTabFollowBindingAccess$getBinding10 == null || (imageView4 = fragmentTabFollowBindingAccess$getBinding10.f11544LlIl) == null) {
                            return;
                        }
                        imageView4.setImageResource(R$drawable.ic_follow_video);
                        return;
                    }
                    if (position != 2) {
                        FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding11 = TabFollow.access$getBinding(TabFollow.this);
                        if (fragmentTabFollowBindingAccess$getBinding11 == null || (linearLayout7 = fragmentTabFollowBindingAccess$getBinding11.f11547lliiI1) == null) {
                            return;
                        }
                        linearLayout7.setVisibility(4);
                        return;
                    }
                    if (!TabFollow.this.isShowVideo) {
                        FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding12 = TabFollow.access$getBinding(TabFollow.this);
                        if (fragmentTabFollowBindingAccess$getBinding12 == null || (linearLayout5 = fragmentTabFollowBindingAccess$getBinding12.f11547lliiI1) == null) {
                            return;
                        }
                        linearLayout5.setVisibility(4);
                        return;
                    }
                    FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding13 = TabFollow.access$getBinding(TabFollow.this);
                    if (fragmentTabFollowBindingAccess$getBinding13 != null && (linearLayout6 = fragmentTabFollowBindingAccess$getBinding13.f11547lliiI1) != null) {
                        linearLayout6.setVisibility(0);
                    }
                    PointsRatioResp pointsRatioResp3 = TabFollow.this.mPointsRatioResp;
                    if (pointsRatioResp3 != null) {
                        TabFollow tabFollow5 = TabFollow.this;
                        FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding14 = TabFollow.access$getBinding(tabFollow5);
                        if (fragmentTabFollowBindingAccess$getBinding14 != null && (textView7 = fragmentTabFollowBindingAccess$getBinding14.f11548li11) != null) {
                            textView7.setText(tabFollow5.getString(R$string.read_minute, String.valueOf(pointsRatioResp3.getReadMinutesNovel())));
                        }
                    } else {
                        TabFollow tabFollow6 = TabFollow.this;
                        FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding15 = TabFollow.access$getBinding(tabFollow6);
                        if (fragmentTabFollowBindingAccess$getBinding15 != null && (textView6 = fragmentTabFollowBindingAccess$getBinding15.f11548li11) != null) {
                            textView6.setText(tabFollow6.getString(R$string.read_minute, "0"));
                        }
                    }
                    FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding16 = TabFollow.access$getBinding(TabFollow.this);
                    if (fragmentTabFollowBindingAccess$getBinding16 == null || (imageView5 = fragmentTabFollowBindingAccess$getBinding16.f11544LlIl) == null) {
                        return;
                    }
                    imageView5.setImageResource(R$drawable.ic_follow_book);
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageScrollStateChanged(int state) {
                    MagicIndicator magicIndicator2;
                    super.onPageScrollStateChanged(state);
                    FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding = TabFollow.access$getBinding(TabFollow.this);
                    if (fragmentTabFollowBindingAccess$getBinding != null && (magicIndicator2 = fragmentTabFollowBindingAccess$getBinding.f28567LLL) != null) {
                        magicIndicator2.IL1Iii(state);
                    }
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                    MagicIndicator magicIndicator2;
                    super.onPageScrolled(position, positionOffset, positionOffsetPixels);
                    FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding = TabFollow.access$getBinding(TabFollow.this);
                    if (fragmentTabFollowBindingAccess$getBinding != null && (magicIndicator2 = fragmentTabFollowBindingAccess$getBinding.f28567LLL) != null) {
                        magicIndicator2.ILil(position, positionOffset, positionOffsetPixels);
                    }
                }
            });
        }
        FragmentTabFollowBinding binding7 = getBinding();
        if (binding7 != null && (imageView2 = binding7.f11543L11) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.follow.iI1i丨I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TabFollow.initView$lambda$1(this.f8672ill, view);
                }
            });
        }
        FragmentTabFollowBinding binding8 = getBinding();
        if (binding8 != null && (imageView = binding8.f11549) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.follow.I1L丨11L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TabFollow.initView$lambda$3(this.f8650ill, view);
                }
            });
        }
        initObserver();
        FragmentTabFollowBinding binding9 = getBinding();
        if (binding9 != null && (textView = binding9.f11548li11) != null) {
            textView.setText(getString(R$string.read_minute, "0"));
        }
        FragmentTabFollowBinding binding10 = getBinding();
        if (binding10 == null || (linearLayout = binding10.f11547lliiI1) == null) {
            return;
        }
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.follow.ILL丨Ii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TabFollow.initView$lambda$5(this.f8652ill, view);
            }
        });
    }

    private final void initObserver() {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Move_To_Tab_0, Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.follow.TabFollow$initObserver$$inlined$observe$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ViewPager2 viewPager2;
                FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding = TabFollow.access$getBinding(this.this$0);
                if (fragmentTabFollowBindingAccess$getBinding == null || (viewPager2 = fragmentTabFollowBindingAccess$getBinding.f28569iIilII1) == null) {
                    return;
                }
                viewPager2.setCurrentItem(0);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.Follow_Tab_Change, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.follow.TabFollow$initObserver$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding;
                ViewPager2 viewPager2;
                int iIntValue = ((Number) t).intValue();
                if (this.this$0.getFragments().size() <= iIntValue || (fragmentTabFollowBindingAccess$getBinding = TabFollow.access$getBinding(this.this$0)) == null || (viewPager2 = fragmentTabFollowBindingAccess$getBinding.f28569iIilII1) == null) {
                    return;
                }
                viewPager2.setCurrentItem(iIntValue);
            }
        });
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.SHOW_SELECT_DELETE_VIEW, Object.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.follow.TabFollow$initObserver$$inlined$observe$3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ViewPager2 viewPager2;
                RelativeLayout relativeLayout;
                RelativeLayout relativeLayout2;
                FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding = TabFollow.access$getBinding(this.this$0);
                if (fragmentTabFollowBindingAccess$getBinding != null && (relativeLayout2 = fragmentTabFollowBindingAccess$getBinding.f11542ILLIi) != null) {
                    relativeLayout2.setVisibility(8);
                }
                FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding2 = TabFollow.access$getBinding(this.this$0);
                if (fragmentTabFollowBindingAccess$getBinding2 != null && (relativeLayout = fragmentTabFollowBindingAccess$getBinding2.f11545iI1iI) != null) {
                    relativeLayout.setVisibility(8);
                }
                FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding3 = TabFollow.access$getBinding(this.this$0);
                if (fragmentTabFollowBindingAccess$getBinding3 == null || (viewPager2 = fragmentTabFollowBindingAccess$getBinding3.f28569iIilII1) == null) {
                    return;
                }
                viewPager2.setUserInputEnabled(false);
            }
        });
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.DISSHOW_SELECT_DELETE_VIEW, Object.class).mo15763IL(viewLifecycleOwner2, new Observer() { // from class: com.novelah.page.follow.TabFollow$initObserver$$inlined$observe$4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                RelativeLayout relativeLayout;
                ViewPager2 viewPager2;
                RelativeLayout relativeLayout2;
                RelativeLayout relativeLayout3;
                FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding = TabFollow.access$getBinding(this.this$0);
                if (fragmentTabFollowBindingAccess$getBinding != null && (relativeLayout3 = fragmentTabFollowBindingAccess$getBinding.f11542ILLIi) != null) {
                    relativeLayout3.setVisibility(0);
                }
                if (TabFollow.fragmentCount > 1) {
                    FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding2 = TabFollow.access$getBinding(this.this$0);
                    if (fragmentTabFollowBindingAccess$getBinding2 != null && (relativeLayout2 = fragmentTabFollowBindingAccess$getBinding2.f11545iI1iI) != null) {
                        relativeLayout2.setVisibility(0);
                    }
                } else {
                    FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding3 = TabFollow.access$getBinding(this.this$0);
                    if (fragmentTabFollowBindingAccess$getBinding3 != null && (relativeLayout = fragmentTabFollowBindingAccess$getBinding3.f11545iI1iI) != null) {
                        relativeLayout.setVisibility(8);
                    }
                }
                FragmentTabFollowBinding fragmentTabFollowBindingAccess$getBinding4 = TabFollow.access$getBinding(this.this$0);
                if (fragmentTabFollowBindingAccess$getBinding4 == null || (viewPager2 = fragmentTabFollowBindingAccess$getBinding4.f28569iIilII1) == null) {
                    return;
                }
                viewPager2.setUserInputEnabled(true);
            }
        });
    }

    @NotNull
    public final List<Fragment> getFragments() {
        return this.fragments;
    }

    @NotNull
    public final List<String> getTexts() {
        return this.texts;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        initAd(GoogleADConstant.NOVEL_FOLLOW_PAGE_TOP);
    }

    public final void setFragments(@NotNull List<Fragment> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.fragments = list;
    }

    public final void setTexts(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.texts = list;
    }

    public static final /* synthetic */ FragmentTabFollowBinding access$getBinding(TabFollow tabFollow) {
        return tabFollow.getBinding();
    }

    private final void initAd(String adPositionCode) {
        FragmentActivity activity;
        LinearLayout linearLayout;
        try {
            if (ADUtil.isShowAdViewByCode(adPositionCode)) {
                AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(adPositionCode);
                if (this.bannerADUtil == null && (activity = getActivity()) != null) {
                    FragmentTabFollowBinding binding = getBinding();
                    if (binding != null) {
                        linearLayout = binding.f11541IIiI;
                    } else {
                        linearLayout = null;
                    }
                    this.bannerADUtil = new BannerADUtil(activity, linearLayout);
                }
                BannerADUtil bannerADUtil = this.bannerADUtil;
                if (bannerADUtil != null) {
                    bannerADUtil.initBannerAd(adPositionCode, adListPositionResponse);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(TabFollow tabFollow, View view) {
        Context context = tabFollow.getContext();
        if (context != null) {
            ViewHistoryActivity.INSTANCE.open(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(TabFollow tabFollow, View view) {
        ImageView imageView;
        Context context = tabFollow.getContext();
        if (context != null) {
            if (MMKVUtils.INSTANCE.getInt(MainConstant.READTOOL_MENU_DISPLAYED, 0) == 1) {
                IL1Iii.C0067IL1Iii c0067IL1IiiM2544llL1ii = new IL1Iii.C0067IL1Iii(context).m2544llL1ii(PopupPosition.Bottom);
                FragmentTabFollowBinding binding = tabFollow.getBinding();
                if (binding != null) {
                    imageView = binding.f11549;
                } else {
                    imageView = null;
                }
                c0067IL1IiiM2544llL1ii.I1I(imageView).m2536ILl(-tabFollow.getResources().getDimensionPixelOffset(2131165630)).Lil(tabFollow.getResources().getDimensionPixelOffset(2131165518)).ILil(new ImportLocalBooksDialog(context)).show();
                return;
            }
            HomeActivity.INSTANCE.openWithTag(context, HomeActivity.Tab_Book_City);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(TabFollow tabFollow, View view) {
        Context context = tabFollow.getContext();
        if (context != null && LoginUtil.INSTANCE.isLogin(context)) {
            com.novelah.util.llliI.m8552IiL(context);
        }
    }

    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        BannerADUtil bannerADUtil = this.bannerADUtil;
        if (bannerADUtil != null && bannerADUtil != null) {
            bannerADUtil.setAutoRefreshEnabled(false);
        }
    }

    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        BannerADUtil bannerADUtil = this.bannerADUtil;
        if (bannerADUtil != null && bannerADUtil != null) {
            bannerADUtil.setAutoRefreshEnabled(true);
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C27201(null), 3, null);
    }
}
