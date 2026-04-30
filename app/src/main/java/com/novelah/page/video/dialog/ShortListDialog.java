package com.novelah.page.video.dialog;

import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.mediarouter.media.MediaRouter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.IiL;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.bus.Bus;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.ext.ConvertExtKt;
import com.novelah.key.BusKeyKt;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.AddPlayletFavoritesReq;
import com.novelah.net.request.RemovePlayletFavoritesReq;
import com.novelah.net.response.DetailShortSeriesResp;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.PlayletTag;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.page.video.adapter.L11I;
import com.novelah.page.video.adapter.ShortAdapter;
import com.novelah.page.video.adapter.ShortSortAdapter;
import com.novelah.page.video.dialog.ShortListDialog;
import com.novelah.page.videoInfo.VideoInfoActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.DialogShortListBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.novelah.util.NovelUtils;
import com.novelah.widget.dialog.BaseBottomPopupView;
import com.novelah.widget.expandText.ExpandTextView;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0014\u001a\u00020\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\b\u0010\u0017\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/novelah/page/video/dialog/ShortListDialog;", "Lcom/novelah/widget/dialog/BaseBottomPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "bean", "Lcom/novelah/net/response/DetailShortSeriesResp;", "<init>", "(Landroid/app/Activity;Lcom/novelah/net/response/DetailShortSeriesResp;)V", "getContext", "()Landroid/app/Activity;", "getBean", "()Lcom/novelah/net/response/DetailShortSeriesResp;", "binding", "Lcom/novelah/storyon/databinding/DialogShortListBinding;", "onCreate", "", "addMyCollect", "playletId", "", "removePlayletFavorites", "getMaxHeight", "", "getImplLayoutId", "dismiss", "PageAdapter", "PageModel", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShortListDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortListDialog.kt\ncom/novelah/page/video/dialog/ShortListDialog\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,429:1\n10#2,2:430\n10#2,2:432\n*S KotlinDebug\n*F\n+ 1 ShortListDialog.kt\ncom/novelah/page/video/dialog/ShortListDialog\n*L\n157#1:430,2\n166#1:432,2\n*E\n"})
public final class ShortListDialog extends BaseBottomPopupView {

    @NotNull
    private final DetailShortSeriesResp bean;
    private DialogShortListBinding binding;

    @NotNull
    private final Activity context;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0002H\u0014R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/novelah/page/video/dialog/ShortListDialog$PageAdapter;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/novelah/page/video/dialog/ShortListDialog$PageModel;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "pageList", "", "shortListDialog", "Lcom/novelah/page/video/dialog/ShortListDialog;", "lifecycleScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Ljava/util/List;Lcom/novelah/page/video/dialog/ShortListDialog;Lkotlinx/coroutines/CoroutineScope;)V", "getPageList", "()Ljava/util/List;", "setPageList", "(Ljava/util/List;)V", "getShortListDialog", "()Lcom/novelah/page/video/dialog/ShortListDialog;", "setShortListDialog", "(Lcom/novelah/page/video/dialog/ShortListDialog;)V", "getLifecycleScope", "()Lkotlinx/coroutines/CoroutineScope;", "setLifecycleScope", "(Lkotlinx/coroutines/CoroutineScope;)V", "convert", "", "holder", LandscapeVideoActivity.EXTRA_ITEM, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nShortListDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortListDialog.kt\ncom/novelah/page/video/dialog/ShortListDialog$PageAdapter\n+ 2 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,429:1\n243#2,6:430\n*S KotlinDebug\n*F\n+ 1 ShortListDialog.kt\ncom/novelah/page/video/dialog/ShortListDialog$PageAdapter\n*L\n315#1:430,6\n*E\n"})
    public static final class PageAdapter extends BaseMultiItemQuickAdapter<PageModel, BaseViewHolder> {

        @NotNull
        private CoroutineScope lifecycleScope;

        @NotNull
        private List<PageModel> pageList;

        @NotNull
        private ShortListDialog shortListDialog;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PageAdapter(@NotNull List<PageModel> pageList, @NotNull ShortListDialog shortListDialog, @NotNull CoroutineScope lifecycleScope) {
            super(pageList);
            Intrinsics.checkNotNullParameter(pageList, "pageList");
            Intrinsics.checkNotNullParameter(shortListDialog, "shortListDialog");
            Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
            this.pageList = pageList;
            this.shortListDialog = shortListDialog;
            this.lifecycleScope = lifecycleScope;
            addItemType(0, R$layout.item_short_list_page_layout);
            addItemType(1, R$layout.item_short_list_ep_page_layout);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit convert$lambda$2$lambda$1(BindingAdapter setup, RecyclerView it) {
            Intrinsics.checkNotNullParameter(setup, "$this$setup");
            Intrinsics.checkNotNullParameter(it, "it");
            boolean zIsInterface = Modifier.isInterface(PlayletTag.class.getModifiers());
            final int i = R$layout.item_short_tag_layout;
            if (zIsInterface) {
                setup.getInterfacePool().put(Reflection.typeOf(PlayletTag.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.video.dialog.ShortListDialog$PageAdapter$convert$lambda$2$lambda$1$$inlined$addType$1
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
                setup.getTypePool().put(Reflection.typeOf(PlayletTag.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.video.dialog.ShortListDialog$PageAdapter$convert$lambda$2$lambda$1$$inlined$addType$2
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
            setup.onBind(new Function1() { // from class: com.novelah.page.video.dialog.IL丨丨l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ShortListDialog.PageAdapter.convert$lambda$2$lambda$1$lambda$0((BindingAdapter.BindingViewHolder) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit convert$lambda$2$lambda$1$lambda$0(BindingAdapter.BindingViewHolder onBind) {
            Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
            PlayletTag playletTag = (PlayletTag) onBind.getModel();
            TextView textView = (TextView) onBind.findView(R$id.tv_tag);
            textView.setText(playletTag.getTagName());
            textView.setTextColor(Color.parseColor("#FF8137"));
            textView.setBackground(ContextCompat.getDrawable(onBind.getContext(), R$drawable.bg_short_tag_dialog));
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference failed for: r1v7, types: [T, java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r1v8, types: [T, java.util.ArrayList] */
        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        public void convert(@NotNull BaseViewHolder holder, @NotNull PageModel item) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(item, "item");
            int type = item.getType();
            if (type == 0) {
                ExpandTextView expandTextView = (ExpandTextView) holder.getView(R$id.video_intro);
                RecyclerView recyclerView = (RecyclerView) holder.getView(R$id.tag_recyclerview);
                expandTextView.setText(item.getBean().getPlayletIntro());
                DetailShortSeriesResp bean = item.getBean();
                if (bean.getPlayletTagList().isEmpty()) {
                    return;
                }
                RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 14, null), new Function2() { // from class: com.novelah.page.video.dialog.Lil
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ShortListDialog.PageAdapter.convert$lambda$2$lambda$1((BindingAdapter) obj, (RecyclerView) obj2);
                    }
                }).setModels(bean.getPlayletTagList());
                return;
            }
            if (type != 1) {
                return;
            }
            final MagicIndicator magicIndicator = (MagicIndicator) holder.getView(R$id.magic_indicator);
            ViewPager2 viewPager2 = (ViewPager2) holder.getView(R$id.vp_video);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new ArrayList();
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = new ArrayList();
            Ref.IntRef intRef = new Ref.IntRef();
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdapter(new L11I(getContext(), (List) objectRef.element, viewPager2, false));
            if (magicIndicator != null) {
                magicIndicator.setNavigator(commonNavigator);
            }
            viewPager2.setAdapter(new ShortSortAdapter((List) objectRef2.element, item.getBean(), new ShortAdapter.CallBack() { // from class: com.novelah.page.video.dialog.ShortListDialog$PageAdapter$convert$2
                @Override // com.novelah.page.video.adapter.ShortAdapter.CallBack
                public void dis(int episodesNo, int index) {
                    this.this$0.getShortListDialog().dismiss();
                    Bus bus = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.PLAY_SHORT, Integer.class).I1I(Integer.valueOf(index));
                }
            }));
            viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.novelah.page.video.dialog.ShortListDialog$PageAdapter$convert$3
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageScrollStateChanged(int state) {
                    MagicIndicator magicIndicator2 = magicIndicator;
                    if (magicIndicator2 != null) {
                        magicIndicator2.IL1Iii(state);
                    }
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                    MagicIndicator magicIndicator2 = magicIndicator;
                    if (magicIndicator2 != null) {
                        magicIndicator2.ILil(position, positionOffset, positionOffsetPixels);
                    }
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageSelected(int position) {
                    MagicIndicator magicIndicator2 = magicIndicator;
                    if (magicIndicator2 != null) {
                        magicIndicator2.I1I(position);
                    }
                }
            });
            BuildersKt__Builders_commonKt.launch$default(this.lifecycleScope, Dispatchers.getMain(), null, new ShortListDialog$PageAdapter$convert$4(magicIndicator, viewPager2, intRef, item, objectRef, objectRef2, null), 2, null);
        }

        @NotNull
        public final CoroutineScope getLifecycleScope() {
            return this.lifecycleScope;
        }

        @NotNull
        public final List<PageModel> getPageList() {
            return this.pageList;
        }

        @NotNull
        public final ShortListDialog getShortListDialog() {
            return this.shortListDialog;
        }

        public final void setLifecycleScope(@NotNull CoroutineScope coroutineScope) {
            Intrinsics.checkNotNullParameter(coroutineScope, "<set-?>");
            this.lifecycleScope = coroutineScope;
        }

        public final void setPageList(@NotNull List<PageModel> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.pageList = list;
        }

        public final void setShortListDialog(@NotNull ShortListDialog shortListDialog) {
            Intrinsics.checkNotNullParameter(shortListDialog, "<set-?>");
            this.shortListDialog = shortListDialog;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/novelah/page/video/dialog/ShortListDialog$PageModel;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "type", "", "bean", "Lcom/novelah/net/response/DetailShortSeriesResp;", "<init>", "(ILcom/novelah/net/response/DetailShortSeriesResp;)V", "getType", "()I", "setType", "(I)V", "getBean", "()Lcom/novelah/net/response/DetailShortSeriesResp;", "setBean", "(Lcom/novelah/net/response/DetailShortSeriesResp;)V", "itemType", "getItemType", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PageModel implements MultiItemEntity {

        @NotNull
        private DetailShortSeriesResp bean;
        private int type;

        public static /* synthetic */ PageModel copy$default(PageModel pageModel, int i, DetailShortSeriesResp detailShortSeriesResp, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = pageModel.type;
            }
            if ((i2 & 2) != 0) {
                detailShortSeriesResp = pageModel.bean;
            }
            return pageModel.copy(i, detailShortSeriesResp);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getType() {
            return this.type;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DetailShortSeriesResp getBean() {
            return this.bean;
        }

        @NotNull
        public final PageModel copy(int type, @NotNull DetailShortSeriesResp bean) {
            Intrinsics.checkNotNullParameter(bean, "bean");
            return new PageModel(type, bean);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PageModel)) {
                return false;
            }
            PageModel pageModel = (PageModel) other;
            return this.type == pageModel.type && Intrinsics.areEqual(this.bean, pageModel.bean);
        }

        public int hashCode() {
            return (this.type * 31) + this.bean.hashCode();
        }

        @NotNull
        public String toString() {
            return "PageModel(type=" + this.type + ", bean=" + this.bean + ")";
        }

        public PageModel(int i, @NotNull DetailShortSeriesResp bean) {
            Intrinsics.checkNotNullParameter(bean, "bean");
            this.type = i;
            this.bean = bean;
        }

        @NotNull
        public final DetailShortSeriesResp getBean() {
            return this.bean;
        }

        @Override // com.chad.library.adapter.base.entity.MultiItemEntity
        public int getItemType() {
            return this.type;
        }

        public final int getType() {
            return this.type;
        }

        public final void setBean(@NotNull DetailShortSeriesResp detailShortSeriesResp) {
            Intrinsics.checkNotNullParameter(detailShortSeriesResp, "<set-?>");
            this.bean = detailShortSeriesResp;
        }

        public final void setType(int i) {
            this.type = i;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.ShortListDialog$addMyCollect$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.ShortListDialog$addMyCollect$1", f = "ShortListDialog.kt", i = {}, l = {MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_SELECTED}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$playletId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$playletId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    ApiService apiService = ApiEngine.INSTANCE.getApiService();
                    AddPlayletFavoritesReq addPlayletFavoritesReq = new AddPlayletFavoritesReq(this.$playletId);
                    this.label = 1;
                    obj = apiService.addPlayletFavorites(addPlayletFavoritesReq, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                ((BaseResponse) obj).getResponseData();
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.ShortListDialog$removePlayletFavorites$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.ShortListDialog$removePlayletFavorites$1", f = "ShortListDialog.kt", i = {}, l = {274}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31141(long j, Continuation<? super C31141> continuation) {
            super(2, continuation);
            this.$playletId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C31141(this.$playletId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C31141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    ApiService apiService = ApiEngine.INSTANCE.getApiService();
                    RemovePlayletFavoritesReq removePlayletFavoritesReq = new RemovePlayletFavoritesReq(this.$playletId, null, 2, null);
                    this.label = 1;
                    obj = apiService.removePlayletFavorites(removePlayletFavoritesReq, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                ((BaseResponse) obj).getResponseData();
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_short_list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortListDialog(@NotNull Activity context, @NotNull DetailShortSeriesResp bean) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.context = context;
        this.bean = bean;
    }

    @NotNull
    public final DetailShortSeriesResp getBean() {
        return this.bean;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7383llL1ii(this.context) * 0.96f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        LlLL.IL1Iii navigator;
        super.onCreate();
        this.binding = DialogShortListBinding.bind(getPopupContentView());
        ArrayList arrayList = new ArrayList();
        String string = this.context.getString(R$string.key2_sm);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        arrayList.add(string);
        String string2 = this.context.getString(R$string.select_episode);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        arrayList.add(string2);
        CommonNavigator commonNavigator = new CommonNavigator(this.context);
        Activity activity = this.context;
        DialogShortListBinding dialogShortListBinding = this.binding;
        DialogShortListBinding dialogShortListBinding2 = null;
        if (dialogShortListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListBinding = null;
        }
        commonNavigator.setAdapter(new L11I(activity, arrayList, dialogShortListBinding.f28491i1, true));
        DialogShortListBinding dialogShortListBinding3 = this.binding;
        if (dialogShortListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListBinding3 = null;
        }
        MagicIndicator magicIndicator = dialogShortListBinding3.f28490LLL;
        if (magicIndicator != null) {
            magicIndicator.setNavigator(commonNavigator);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new PageModel(0, this.bean));
        arrayList2.add(new PageModel(1, this.bean));
        DialogShortListBinding dialogShortListBinding4 = this.binding;
        if (dialogShortListBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListBinding4 = null;
        }
        dialogShortListBinding4.f28491i1.setAdapter(new PageAdapter(arrayList2, this, LifecycleOwnerKt.getLifecycleScope(this)));
        DialogShortListBinding dialogShortListBinding5 = this.binding;
        if (dialogShortListBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListBinding5 = null;
        }
        dialogShortListBinding5.f28491i1.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.novelah.page.video.dialog.ShortListDialog.onCreate.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int state) {
                DialogShortListBinding dialogShortListBinding6 = ShortListDialog.this.binding;
                if (dialogShortListBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogShortListBinding6 = null;
                }
                MagicIndicator magicIndicator2 = dialogShortListBinding6.f28490LLL;
                if (magicIndicator2 != null) {
                    magicIndicator2.IL1Iii(state);
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                DialogShortListBinding dialogShortListBinding6 = ShortListDialog.this.binding;
                if (dialogShortListBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogShortListBinding6 = null;
                }
                MagicIndicator magicIndicator2 = dialogShortListBinding6.f28490LLL;
                if (magicIndicator2 != null) {
                    magicIndicator2.ILil(position, positionOffset, positionOffsetPixels);
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                DialogShortListBinding dialogShortListBinding6 = ShortListDialog.this.binding;
                if (dialogShortListBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogShortListBinding6 = null;
                }
                MagicIndicator magicIndicator2 = dialogShortListBinding6.f28490LLL;
                if (magicIndicator2 != null) {
                    magicIndicator2.I1I(position);
                }
            }
        });
        DialogShortListBinding dialogShortListBinding6 = this.binding;
        if (dialogShortListBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListBinding6 = null;
        }
        MagicIndicator magicIndicator2 = dialogShortListBinding6.f28490LLL;
        if (magicIndicator2 != null && (navigator = magicIndicator2.getNavigator()) != null) {
            navigator.Ilil();
        }
        DialogShortListBinding dialogShortListBinding7 = this.binding;
        if (dialogShortListBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListBinding7 = null;
        }
        RecyclerView.Adapter adapter = dialogShortListBinding7.f28491i1.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        DialogShortListBinding dialogShortListBinding8 = this.binding;
        if (dialogShortListBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListBinding8 = null;
        }
        dialogShortListBinding8.f28491i1.setCurrentItem(1);
        DialogShortListBinding dialogShortListBinding9 = this.binding;
        if (dialogShortListBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListBinding9 = null;
        }
        dialogShortListBinding9.f11204L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.丨il
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f10049ill.dismiss();
            }
        });
        DialogShortListBinding dialogShortListBinding10 = this.binding;
        if (dialogShortListBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListBinding10 = null;
        }
        TextView tvTitle = dialogShortListBinding10.f28492iIilII1;
        Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
        ConvertExtKt.setEndIconText$default(tvTitle, this.bean.getPlayletName(), R$drawable.icon_right_arrow_white, 2, 10, 0, 16, null);
        DialogShortListBinding dialogShortListBinding11 = this.binding;
        if (dialogShortListBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListBinding11 = null;
        }
        dialogShortListBinding11.f11201I1L11L.setText(this.context.getString(R$string.total_episode, String.valueOf(this.bean.getPlayletSum())));
        IiL iiL = (IiL) ((IiL) com.bumptech.glide.ILil.I11li1(this.context.getApplicationContext()).m4203ILl(this.bean.getPhoto()).Lil(R$drawable.ic_book_list_default)).m139951(R$drawable.ic_book_list_default);
        DialogShortListBinding dialogShortListBinding12 = this.binding;
        if (dialogShortListBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListBinding12 = null;
        }
        iiL.m4194iLI(dialogShortListBinding12.f11210);
        DialogShortListBinding dialogShortListBinding13 = this.binding;
        if (dialogShortListBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListBinding13 = null;
        }
        dialogShortListBinding13.f28492iIilII1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.ILL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortListDialog.onCreate$lambda$2(this.f10004ill, view);
            }
        });
        DialogShortListBinding dialogShortListBinding14 = this.binding;
        if (dialogShortListBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListBinding14 = null;
        }
        ImageView imageView = dialogShortListBinding14.f11205LlIl;
        if (this.bean.getPlayletCollect() == 0) {
            imageView.setImageResource(R$drawable.ic_video_unflollow);
            DialogShortListBinding dialogShortListBinding15 = this.binding;
            if (dialogShortListBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogShortListBinding15 = null;
            }
            dialogShortListBinding15.f11203ILLIi.setText(this.context.getString(R$string.save));
            DialogShortListBinding dialogShortListBinding16 = this.binding;
            if (dialogShortListBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogShortListBinding16 = null;
            }
            dialogShortListBinding16.f11202IIiI.setBackground(ContextCompat.getDrawable(this.context, R$drawable.bg_video_info_continue));
        } else {
            imageView.setImageResource(R$drawable.ic_video_flollowed);
            DialogShortListBinding dialogShortListBinding17 = this.binding;
            if (dialogShortListBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogShortListBinding17 = null;
            }
            dialogShortListBinding17.f11203ILLIi.setText(this.context.getString(R$string.saved));
            DialogShortListBinding dialogShortListBinding18 = this.binding;
            if (dialogShortListBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogShortListBinding18 = null;
            }
            dialogShortListBinding18.f11202IIiI.setBackground(ContextCompat.getDrawable(this.context, R$drawable.bg_video_follow));
        }
        DialogShortListBinding dialogShortListBinding19 = this.binding;
        if (dialogShortListBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogShortListBinding19 = null;
        }
        dialogShortListBinding19.f11202IIiI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.Ll丨1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortListDialog.onCreate$lambda$5(this.f10009ill, view);
            }
        });
        if (this.bean.getNovelInfo() != null) {
            DialogShortListBinding dialogShortListBinding20 = this.binding;
            if (dialogShortListBinding20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogShortListBinding20 = null;
            }
            dialogShortListBinding20.f11208lliiI1.setVisibility(0);
            DialogShortListBinding dialogShortListBinding21 = this.binding;
            if (dialogShortListBinding21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogShortListBinding21 = null;
            }
            TextView textView = dialogShortListBinding21.f11209li11;
            String string3 = this.context.getString(R$string.key1_sm);
            NovelBean novelInfo = this.bean.getNovelInfo();
            textView.setText(string3 + "《" + (novelInfo != null ? novelInfo.name : null) + "》");
        } else {
            DialogShortListBinding dialogShortListBinding22 = this.binding;
            if (dialogShortListBinding22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogShortListBinding22 = null;
            }
            dialogShortListBinding22.f11208lliiI1.setVisibility(8);
        }
        DialogShortListBinding dialogShortListBinding23 = this.binding;
        if (dialogShortListBinding23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogShortListBinding2 = dialogShortListBinding23;
        }
        dialogShortListBinding2.f11208lliiI1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.lIi丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortListDialog.onCreate$lambda$7(this.f10042ill, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(ShortListDialog shortListDialog, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        VideoInfoActivity.INSTANCE.open(shortListDialog.context, shortListDialog.bean.getPlayletId());
        shortListDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5(ShortListDialog shortListDialog, View view) {
        DetailShortSeriesResp detailShortSeriesResp;
        if (!AbstractC3169il.I1I(view.getId()) && (detailShortSeriesResp = shortListDialog.bean) != null) {
            DialogShortListBinding dialogShortListBinding = null;
            if (detailShortSeriesResp.getPlayletCollect() == 0) {
                detailShortSeriesResp.setPlayletCollect(1);
                shortListDialog.addMyCollect(detailShortSeriesResp.getPlayletId());
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_ADD_STATE, Long.class).I1I(Long.valueOf(detailShortSeriesResp.getPlayletId()));
                DialogShortListBinding dialogShortListBinding2 = shortListDialog.binding;
                if (dialogShortListBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogShortListBinding2 = null;
                }
                dialogShortListBinding2.f11205LlIl.setImageResource(R$drawable.ic_video_flollowed);
                DialogShortListBinding dialogShortListBinding3 = shortListDialog.binding;
                if (dialogShortListBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogShortListBinding3 = null;
                }
                dialogShortListBinding3.f11203ILLIi.setText(shortListDialog.context.getString(R$string.saved));
                DialogShortListBinding dialogShortListBinding4 = shortListDialog.binding;
                if (dialogShortListBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    dialogShortListBinding = dialogShortListBinding4;
                }
                dialogShortListBinding.f11202IIiI.setBackground(ContextCompat.getDrawable(shortListDialog.context, R$drawable.bg_video_follow));
                Activity activity = shortListDialog.context;
                ILLIi.I1I(activity, activity.getString(R$string.key5_dg));
                return;
            }
            detailShortSeriesResp.setPlayletCollect(0);
            shortListDialog.removePlayletFavorites(detailShortSeriesResp.getPlayletId());
            Bus bus2 = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_REMOVE_STATE, Long.class).I1I(Long.valueOf(detailShortSeriesResp.getPlayletId()));
            DialogShortListBinding dialogShortListBinding5 = shortListDialog.binding;
            if (dialogShortListBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogShortListBinding5 = null;
            }
            dialogShortListBinding5.f11205LlIl.setImageResource(R$drawable.ic_video_unflollow);
            DialogShortListBinding dialogShortListBinding6 = shortListDialog.binding;
            if (dialogShortListBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogShortListBinding6 = null;
            }
            dialogShortListBinding6.f11203ILLIi.setText(shortListDialog.context.getString(R$string.save));
            DialogShortListBinding dialogShortListBinding7 = shortListDialog.binding;
            if (dialogShortListBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                dialogShortListBinding = dialogShortListBinding7;
            }
            dialogShortListBinding.f11202IIiI.setBackground(ContextCompat.getDrawable(shortListDialog.context, R$drawable.bg_video_info_continue));
            Activity activity2 = shortListDialog.context;
            ILLIi.I1I(activity2, activity2.getString(R$string.key6_dg));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$7(ShortListDialog shortListDialog, View view) {
        NovelBean novelInfo;
        if (!AbstractC3169il.I1I(view.getId()) && (novelInfo = shortListDialog.bean.getNovelInfo()) != null) {
            NovelUtils novelUtils = NovelUtils.INSTANCE;
            Activity activity = shortListDialog.context;
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            novelUtils.goReading((AppCompatActivity) activity, String.valueOf(novelInfo.novelId));
            shortListDialog.dismiss();
        }
    }

    public final void addMyCollect(long playletId) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new AnonymousClass1(playletId, null), 2, null);
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
    }

    public final void removePlayletFavorites(long playletId) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new C31141(playletId, null), 2, null);
    }
}
