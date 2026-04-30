package com.novelah.page.download;

import LlIILI.IL1Iii;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.drake.statelayout.StateLayout;
import com.example.mvvm.base.BaseActivity;
import com.example.mvvm.base.BaseStateLayoutModelActivity;
import com.example.mvvm.bus.Bus;
import com.novelah.key.BusKeyKt;
import com.novelah.key.PurchaseConstant;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.ChapterListResp;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.subscribe.SubscribeActivity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityDownloadBinding;
import com.novelah.util.ILLIi;
import com.novelah.util.LoginUtil;
import com.novelah.widget.dialog.GetVipDialog;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 /2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010#\u001a\u00020\u0017H\u0016J\b\u0010$\u001a\u00020%H\u0014J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020%H\u0014J\b\u0010(\u001a\u00020%H\u0014J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0014J\b\u0010+\u001a\u00020%H\u0014J\b\u0010,\u001a\u00020%H\u0016J\n\u0010-\u001a\u0004\u0018\u00010.H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/novelah/page/download/DownloadActivity;", "Lcom/example/mvvm/base/BaseStateLayoutModelActivity;", "Lcom/novelah/page/download/DownloadViewModel;", "Lcom/novelah/storyon/databinding/ActivityDownloadBinding;", "<init>", "()V", "novelId", "", "selectAll", "", "total", "getTotal", "()J", "setTotal", "(J)V", "selectedList", "", "Lcom/novelah/net/response/ChapterListResp$ChapterChild;", "getSelectedList", "()Ljava/util/List;", "setSelectedList", "(Ljava/util/List;)V", "downloadedCounter", "", "getDownloadedCounter", "()I", "setDownloadedCounter", "(I)V", "cacheCollectNovelList", "getCacheCollectNovelList", "()Z", "setCacheCollectNovelList", "(Z)V", "balancePoints", "balanceDiamonds", "getLayoutRes", "initView", "", "updateSelectInfo", "initData", "onResume", "getViewModelClass", "Ljava/lang/Class;", "observe", "finish", "getStateLayout", "Lcom/drake/statelayout/StateLayout;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownloadActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadActivity.kt\ncom/novelah/page/download/DownloadActivity\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,439:1\n10#2,2:440\n10#2,2:465\n10#2,2:467\n10#2,2:469\n257#3,2:442\n257#3,2:444\n257#3,2:446\n257#3,2:448\n257#3,2:450\n257#3,2:452\n257#4,6:454\n1734#5,3:460\n1863#5,2:463\n*S KotlinDebug\n*F\n+ 1 DownloadActivity.kt\ncom/novelah/page/download/DownloadActivity\n*L\n391#1:440,2\n341#1:465,2\n357#1:467,2\n358#1:469,2\n83#1:442,2\n84#1:444,2\n85#1:446,2\n93#1:448,2\n94#1:450,2\n95#1:452,2\n70#1:454,6\n111#1:460,3\n118#1:463,2\n*E\n"})
public final class DownloadActivity extends BaseStateLayoutModelActivity<DownloadViewModel, ActivityDownloadBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private long balanceDiamonds;
    private long balancePoints;
    private boolean cacheCollectNovelList;
    private int downloadedCounter;
    private long novelId;
    private boolean selectAll;

    @NotNull
    private List<ChapterListResp.ChapterChild> selectedList = new ArrayList();
    private long total;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ>\u0010\n\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011¨\u0006\u0013"}, d2 = {"Lcom/novelah/page/download/DownloadActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "novelId", "", "highlight", "Landroid/text/SpannableString;", "text", "", TypedValues.AttributesType.S_TARGET, "color", "start", "", "end", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        private Companion() {
        }

        @NotNull
        public final SpannableString highlight(@Nullable Context context, @Nullable String text, @Nullable String target, @Nullable String color, int start, int end) {
            SpannableString spannableString = new SpannableString(text);
            Matcher matcher = Pattern.compile(target).matcher(text);
            while (matcher.find()) {
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(color)), matcher.start() - start, matcher.end() + end, 33);
            }
            return spannableString;
        }

        public final void open(@NotNull Context context, long novelId) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (LoginUtil.INSTANCE.isLogin(context)) {
                Intent intent = new Intent(context, (Class<?>) DownloadActivity.class);
                intent.putExtra("novelId", novelId);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DownloadState.values().length];
            try {
                iArr[DownloadState.Fail.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DownloadState.Success.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DownloadState.Downloading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$3$lambda$0(ChapterListResp.ChapterChild addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_download;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$15$lambda$14(DownloadActivity downloadActivity, DownloadState downloadState) {
        int i = downloadState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[downloadState.ordinal()];
        if (i == 1) {
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Book_Rack, String.class).I1I("");
            ILLIi.Ilil(downloadActivity, downloadActivity.getString(R$string.downloaded_successfully, String.valueOf(downloadActivity.downloadedCounter)));
            downloadActivity.selectAll = false;
            downloadActivity.updateSelectInfo();
            downloadActivity.dismissLoading();
            ((ActivityDownloadBinding) downloadActivity.getBinding()).f10236ILLIi.setText(String.valueOf(downloadActivity.getString(R$string.download)));
        } else if (i == 2) {
            Bus bus2 = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Book_Rack, String.class).I1I("");
            p2691lIii.IL1Iii.ILil(BusKeyKt.Request_Try_Coupon, String.class).I1I("");
            int size = downloadActivity.selectedList.size();
            StringBuilder sb = new StringBuilder();
            sb.append(size);
            ILLIi.Ilil(downloadActivity, downloadActivity.getString(R$string.downloaded_successfully, sb.toString()));
            downloadActivity.updateSelectInfo();
            downloadActivity.dismissLoading();
            ((ActivityDownloadBinding) downloadActivity.getBinding()).f10236ILLIi.setText(String.valueOf(downloadActivity.getString(R$string.download)));
        } else if (i != 3) {
            downloadActivity.dismissLoading();
            downloadActivity.selectAll = false;
        } else {
            downloadActivity.selectAll = false;
            BaseActivity.showLoading$default(downloadActivity, downloadActivity.getResources().getString(R$string.download), false, 2, null);
        }
        ((ActivityDownloadBinding) downloadActivity.getBinding()).f28263iIilII1.setText(downloadActivity.getResources().getText(downloadActivity.selectAll ? 2131951815 : R$string.select_all));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateSelectInfo() {
        this.selectedList.clear();
        this.total = 0L;
        RecyclerView recyclerView = ((ActivityDownloadBinding) getBinding()).f10237L11;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        List<Object> models = RecyclerUtilsKt.getModels(recyclerView);
        Intrinsics.checkNotNull(models, "null cannot be cast to non-null type kotlin.collections.List<com.novelah.net.response.ChapterListResp.ChapterChild>");
        int size = models.size();
        for (int i = 0; i < size; i++) {
            if (((ChapterListResp.ChapterChild) models.get(i)).isSelect && !((ChapterListResp.ChapterChild) models.get(i)).isDownload) {
                this.selectedList.add((ChapterListResp.ChapterChild) models.get(i));
                long j = this.total;
                String downLoadGold = ((ChapterListResp.ChapterChild) models.get(i)).downLoadGold;
                Intrinsics.checkNotNullExpressionValue(downLoadGold, "downLoadGold");
                this.total = j + Long.parseLong(downLoadGold);
            }
        }
        Companion companion = INSTANCE;
        long j2 = this.total;
        StringBuilder sb = new StringBuilder();
        sb.append(j2);
        String string = getString(R$string.spend_points, sb.toString());
        long j3 = this.total;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(j3);
        ((ActivityDownloadBinding) getBinding()).f28262i1.setText(companion.highlight(this, string, sb2.toString(), "#FF6C1C", 0, 0));
        if (this.selectedList.size() <= 0) {
            ((ActivityDownloadBinding) getBinding()).f10239iI1iI.setText(getString(R$string.chapter_selected, "0"));
            return;
        }
        TextView textView = ((ActivityDownloadBinding) getBinding()).f10239iI1iI;
        int size2 = this.selectedList.size();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(size2);
        textView.setText(getString(R$string.chapter_selected, sb3.toString()));
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_download;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$10(DownloadActivity downloadActivity, View view) {
        if (LoginUtil.INSTANCE.isLogin(downloadActivity)) {
            HomeActivity.Companion companion = HomeActivity.INSTANCE;
            companion.setNovelId(String.valueOf(downloadActivity.novelId));
            companion.setNovelChapterId("");
            companion.setSource(PurchaseConstant.DOWNLOAD_GET_PURCHASE_DIAMOND);
            SubscribeActivity.INSTANCE.open(downloadActivity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3(final DownloadActivity downloadActivity, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.page.download.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(DownloadActivity.initView$lambda$3$lambda$0((ChapterListResp.ChapterChild) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(ChapterListResp.ChapterChild.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(ChapterListResp.ChapterChild.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(ChapterListResp.ChapterChild.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.download.丨il
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DownloadActivity.initView$lambda$3$lambda$1(this.f8645ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.ll_root, new Function2() { // from class: com.novelah.page.download.ILL
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DownloadActivity.initView$lambda$3$lambda$2(setup, downloadActivity, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3$lambda$1(DownloadActivity downloadActivity, BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        ChapterListResp.ChapterChild chapterChild = (ChapterListResp.ChapterChild) onBind.getModel();
        TextView textView = (TextView) onBind.findView(R$id.tv_chapterName);
        TextView textView2 = (TextView) onBind.findView(R$id.tv_jifen);
        ImageView imageView = (ImageView) onBind.findView(R$id.iv_select);
        ImageView imageView2 = (ImageView) onBind.findView(R$id.iv_donwloaded);
        textView.setText(chapterChild.chapterTitle);
        textView2.setText(chapterChild.downLoadGold + downloadActivity.getResources().getString(R$string.point));
        if (chapterChild.isDownload) {
            imageView.setVisibility(8);
            textView2.setVisibility(8);
            imageView2.setVisibility(0);
            textView.setTextColor(downloadActivity.getResources().getColor(2131099822));
        } else {
            if (chapterChild.isSelect) {
                imageView.setImageResource(2131231412);
            } else {
                imageView.setImageResource(R$drawable.ic_unselect);
            }
            imageView.setVisibility(0);
            textView2.setVisibility(0);
            imageView2.setVisibility(8);
            textView.setTextColor(downloadActivity.getResources().getColor(R$color.color333333));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3$lambda$2(BindingAdapter bindingAdapter, DownloadActivity downloadActivity, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        ChapterListResp.ChapterChild chapterChild = (ChapterListResp.ChapterChild) onClick.getModel();
        if (chapterChild.canClick) {
            chapterChild.isSelect = !chapterChild.isSelect;
            bindingAdapter.notifyDataSetChanged();
            downloadActivity.updateSelectInfo();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$8(final DownloadActivity downloadActivity, View view) {
        if (downloadActivity.selectedList.isEmpty()) {
            return;
        }
        if (downloadActivity.total > downloadActivity.balanceDiamonds + downloadActivity.balancePoints) {
            new IL1Iii.C0067IL1Iii(downloadActivity).Ilil(Boolean.FALSE).m2545lLi1LL(false).m2538IiL(Boolean.TRUE).ILil(new GetVipDialog(downloadActivity, new GetVipDialog.IL1Iii() { // from class: com.novelah.page.download.I1I
                @Override // com.novelah.widget.dialog.GetVipDialog.IL1Iii
                public final void ok() {
                    DownloadActivity.initView$lambda$8$lambda$7(this.f27840IL1Iii);
                }
            })).show();
            return;
        }
        ((DownloadViewModel) downloadActivity.getMViewModel()).downloadFile(downloadActivity.novelId, downloadActivity.selectedList);
        downloadActivity.downloadedCounter = 0;
        ((ActivityDownloadBinding) downloadActivity.getBinding()).f10236ILLIi.setText(downloadActivity.getString(R$string.download) + "(" + downloadActivity.downloadedCounter + "/" + downloadActivity.selectedList.size() + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8$lambda$7(DownloadActivity downloadActivity) {
        if (LoginUtil.INSTANCE.isLogin(downloadActivity)) {
            HomeActivity.Companion companion = HomeActivity.INSTANCE;
            companion.setNovelId(String.valueOf(downloadActivity.novelId));
            companion.setNovelChapterId("");
            companion.setSource(PurchaseConstant.DOWNLOAD_GET_PURCHASE_DIAMOND);
            SubscribeActivity.INSTANCE.open(downloadActivity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$15$lambda$11(DownloadActivity downloadActivity, ChapterListResp chapterListResp) {
        if ((chapterListResp != null ? chapterListResp.chapterMsg : null) == null || chapterListResp.chapterMsg.isEmpty()) {
            return Unit.INSTANCE;
        }
        RecyclerView recyclerView = ((ActivityDownloadBinding) downloadActivity.getBinding()).f10237L11;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setModels(recyclerView, chapterListResp.chapterMsg);
        Companion companion = INSTANCE;
        ((ActivityDownloadBinding) downloadActivity.getBinding()).f10243li11.setText(companion.highlight(downloadActivity, chapterListResp.userGold + downloadActivity.getString(R$string.points), chapterListResp.userGold, "#FF6C1C", 0, 0));
        String userGold = chapterListResp.userGold;
        Intrinsics.checkNotNullExpressionValue(userGold, "userGold");
        downloadActivity.balancePoints = Long.parseLong(userGold);
        ((ActivityDownloadBinding) downloadActivity.getBinding()).f10234I1L11L.setText(companion.highlight(downloadActivity, chapterListResp.balanceDiamonds + downloadActivity.getString(R$string.diamond), chapterListResp.balanceDiamonds, "#FF6C1C", 0, 0));
        String balanceDiamonds = chapterListResp.balanceDiamonds;
        Intrinsics.checkNotNullExpressionValue(balanceDiamonds, "balanceDiamonds");
        downloadActivity.balanceDiamonds = Long.parseLong(balanceDiamonds);
        int size = chapterListResp.chapterMsg.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            if (chapterListResp.chapterMsg.get(i2).chapterId == chapterListResp.lastNovelChapterId) {
                i = i2;
                break;
            }
            i2++;
        }
        ((ActivityDownloadBinding) downloadActivity.getBinding()).f10237L11.scrollToPosition(i);
        downloadActivity.updateSelectInfo();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$15$lambda$13(DownloadActivity downloadActivity, DownloadViewModel downloadViewModel, ChapterBean chapterBean) {
        if (chapterBean != null) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(downloadActivity), null, null, new DownloadActivity$observe$1$2$1$1(downloadActivity, downloadViewModel, chapterBean, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public final boolean getCacheCollectNovelList() {
        return this.cacheCollectNovelList;
    }

    public final int getDownloadedCounter() {
        return this.downloadedCounter;
    }

    @NotNull
    public final List<ChapterListResp.ChapterChild> getSelectedList() {
        return this.selectedList;
    }

    public final long getTotal() {
        return this.total;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<DownloadViewModel> getViewModelClass() {
        return DownloadViewModel.class;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        if (this.novelId == 0) {
            finish();
        }
    }

    public final void setCacheCollectNovelList(boolean z) {
        this.cacheCollectNovelList = z;
    }

    public final void setDownloadedCounter(int i) {
        this.downloadedCounter = i;
    }

    public final void setSelectedList(@NotNull List<ChapterListResp.ChapterChild> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selectedList = list;
    }

    public final void setTotal(long j) {
        this.total = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ DownloadViewModel access$getMViewModel(DownloadActivity downloadActivity) {
        return (DownloadViewModel) downloadActivity.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$6(DownloadActivity downloadActivity, View view) {
        List<Object> models;
        Resources resources;
        int i;
        RecyclerView recyclerView = ((ActivityDownloadBinding) downloadActivity.getBinding()).f10237L11;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        if (RecyclerUtilsKt.getModels(recyclerView) != null) {
            RecyclerView recyclerView2 = ((ActivityDownloadBinding) downloadActivity.getBinding()).f10237L11;
            if (recyclerView2 != null) {
                models = RecyclerUtilsKt.getModels(recyclerView2);
            } else {
                models = null;
            }
            Intrinsics.checkNotNull(models);
            if (!models.isEmpty()) {
                RecyclerView recyclerView3 = ((ActivityDownloadBinding) downloadActivity.getBinding()).f10237L11;
                Intrinsics.checkNotNullExpressionValue(recyclerView3, "recyclerView");
                List<Object> models2 = RecyclerUtilsKt.getModels(recyclerView3);
                Intrinsics.checkNotNull(models2, "null cannot be cast to non-null type kotlin.collections.List<com.novelah.net.response.ChapterListResp.ChapterChild>");
                List<Object> list = models2;
                if ((list instanceof Collection) && list.isEmpty()) {
                    return;
                }
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (!((ChapterListResp.ChapterChild) it.next()).isDownload) {
                        downloadActivity.selectAll = !downloadActivity.selectAll;
                        TextView textView = ((ActivityDownloadBinding) downloadActivity.getBinding()).f28263iIilII1;
                        if (downloadActivity.selectAll) {
                            resources = downloadActivity.getResources();
                            i = 2131951815;
                        } else {
                            resources = downloadActivity.getResources();
                            i = R$string.select_all;
                        }
                        textView.setText(resources.getText(i));
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((ChapterListResp.ChapterChild) it2.next()).isSelect = downloadActivity.selectAll;
                        }
                        downloadActivity.updateSelectInfo();
                        RecyclerView recyclerView4 = ((ActivityDownloadBinding) downloadActivity.getBinding()).f10237L11;
                        Intrinsics.checkNotNullExpressionValue(recyclerView4, "recyclerView");
                        RecyclerUtilsKt.getBindingAdapter(recyclerView4).notifyDataSetChanged();
                        return;
                    }
                }
            }
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Reload_Book, String.class).I1I("");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelActivity
    @Nullable
    public StateLayout getStateLayout() {
        return ((ActivityDownloadBinding) getBinding()).f10242lliiI1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        this.novelId = getIntent().getLongExtra("novelId", 0L);
        RecyclerView recyclerView = ((ActivityDownloadBinding) getBinding()).f10237L11;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.download.IL1Iii
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DownloadActivity.initView$lambda$3(this.f8634ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        ((ActivityDownloadBinding) getBinding()).f28263iIilII1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.download.I丨L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownloadActivity.initView$lambda$6(this.f8638ill, view);
            }
        });
        ((ActivityDownloadBinding) getBinding()).f10236ILLIi.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.download.l丨Li1LL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownloadActivity.initView$lambda$8(this.f8644ill, view);
            }
        });
        ((ActivityDownloadBinding) getBinding()).f28261LLL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.download.iI丨LLL1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8641ill.finish();
            }
        });
        ((ActivityDownloadBinding) getBinding()).f10239iI1iI.setText(getString(R$string.chapter_selected, "0"));
        ((ActivityDownloadBinding) getBinding()).f10241ill.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.download.I丨iL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownloadActivity.initView$lambda$10(this.f8639ill, view);
            }
        });
        Companion companion = INSTANCE;
        long j = this.total;
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        String string = getString(R$string.spend_points, sb.toString());
        long j2 = this.total;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(j2);
        ((ActivityDownloadBinding) getBinding()).f28262i1.setText(companion.highlight(this, string, sb2.toString(), "#FF6C1C", 0, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelActivity, com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        super.observe();
        final DownloadViewModel downloadViewModel = (DownloadViewModel) getMViewModel();
        downloadViewModel.getVmChapterListResp().observe(this, new DownloadActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.download.Ll丨1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DownloadActivity.observe$lambda$15$lambda$11(this.f8640ill, (ChapterListResp) obj);
            }
        }));
        downloadViewModel.getVmDownloadBean().observe(this, new DownloadActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.download.lIi丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DownloadActivity.observe$lambda$15$lambda$13(this.f8642ill, downloadViewModel, (ChapterBean) obj);
            }
        }));
        downloadViewModel.getVmDownloadState().observe(this, new DownloadActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.download.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DownloadActivity.observe$lambda$15$lambda$14(this.f8637ill, (DownloadState) obj);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((DownloadViewModel) getMViewModel()).getList(this.novelId);
        TextView textView = ((ActivityDownloadBinding) getBinding()).f10239iI1iI;
        if (textView != null) {
            textView.setText(getString(R$string.chapter_selected, "0"));
        }
        TextView textView2 = ((ActivityDownloadBinding) getBinding()).f28263iIilII1;
        if (textView2 != null) {
            textView2.setText(getResources().getText(R$string.select_all));
        }
    }
}
