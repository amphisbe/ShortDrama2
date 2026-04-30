package com.novelah.page.search;

import LlIILI.IL1Iii;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelActivity;
import com.example.mvvm.widget.EmptyView;
import com.google.android.gms.common.util.CollectionUtils;
import com.lxj.xpopup.util.KeyboardUtils;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.page.search.entity.QueryHistoryResponse;
import com.novelah.page.search.entity.QueryNovelTagResponse;
import com.novelah.page.video.VideoActivity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivitySearchDataBindingBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.widget.dialog.DeleteHistoryDialog;
import com.safedk.android.utils.Logger;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagFlowLayout;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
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
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 :2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0005J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0018\u0010\u0005J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!R\u001c\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R(\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020,0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010'R\u0016\u0010.\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010/R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00108¨\u0006;"}, d2 = {"Lcom/novelah/page/search/SearchActivity;", "Lcom/example/mvvm/base/BaseRecyclerViewModelActivity;", "Lcom/novelah/page/search/SearchVM;", "Lcom/novelah/storyon/databinding/ActivitySearchDataBindingBinding;", "<init>", "()V", "", "queryNovelTag", "queryHistory", "delHistory", "loadData", "", "color", "", "text", "keyword", "Landroid/text/SpannableString;", "findSearch", "(ILjava/lang/String;Ljava/lang/String;)Landroid/text/SpannableString;", "getLayoutRes", "()I", "initView", "initData", "showLayout", "observe", "Ljava/lang/Class;", "getViewModelClass", "()Ljava/lang/Class;", "Lcom/drake/brv/PageRefreshLayout;", "getPageRefreshLayout", "()Lcom/drake/brv/PageRefreshLayout;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecycleView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lcom/zhy/view/flowlayout/IL1Iii;", "tagAdapter", "Lcom/zhy/view/flowlayout/IL1Iii;", "", "mVals", "Ljava/util/List;", "getMVals", "()Ljava/util/List;", "setMVals", "(Ljava/util/List;)V", "Lcom/novelah/net/response/ShortVideoPlay;", "novelBeanList", "pageIndex", "I", "pageSize", "Lcom/example/mvvm/widget/EmptyView;", "emptyView", "Lcom/example/mvvm/widget/EmptyView;", "", "init", "Z", "defaultName", "Ljava/lang/String;", "lastSearchStr", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchActivity.kt\ncom/novelah/page/search/SearchActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,414:1\n257#2,2:415\n243#3,6:417\n*S KotlinDebug\n*F\n+ 1 SearchActivity.kt\ncom/novelah/page/search/SearchActivity\n*L\n155#1:415,2\n147#1:417,6\n*E\n"})
public final class SearchActivity extends BaseRecyclerViewModelActivity<SearchVM, ActivitySearchDataBindingBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String NOVEL_NAME = "novel_name";

    @Nullable
    private EmptyView emptyView;

    @Nullable
    private com.zhy.view.flowlayout.IL1Iii tagAdapter;

    @NotNull
    private List<String> mVals = new ArrayList();

    @NotNull
    private final List<ShortVideoPlay> novelBeanList = new ArrayList();
    private int pageIndex = 1;
    private final int pageSize = 10;
    private boolean init = true;

    @NotNull
    private String defaultName = "";

    @NotNull
    private String lastSearchStr = "";

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/novelah/page/search/SearchActivity$Companion;", "", "<init>", "()V", "NOVEL_NAME", "", "getNOVEL_NAME", "()Ljava/lang/String;", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "novelName", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final void open(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent(context, (Class<?>) SearchActivity.class));
        }

        private Companion() {
        }

        @NotNull
        public final String getNOVEL_NAME() {
            return SearchActivity.NOVEL_NAME;
        }

        public final void open(@NotNull Context context, @Nullable String novelName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) SearchActivity.class);
            if (novelName != null) {
                intent.putExtra(getNOVEL_NAME(), novelName);
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_search_data_binding;
    }

    private final void delHistory() {
        new IL1Iii.C0067IL1Iii(this).Ilil(Boolean.FALSE).m2545lLi1LL(false).m2538IiL(Boolean.TRUE).ILil(new DeleteHistoryDialog(this, new p183lll.ILil() { // from class: com.novelah.page.search.SearchActivity.delHistory.1
            @Override // p183lll.ILil
            public void dismiss() {
            }

            @Override // p183lll.ILil
            public void nothing() {
                SearchActivity.access$getMViewModel(SearchActivity.this).delHistory();
            }
        })).show();
    }

    private final SpannableString findSearch(int color, String text, String keyword) {
        SpannableString spannableString = new SpannableString(text);
        try {
            Matcher matcher = Pattern.compile(Pattern.quote(keyword), 2).matcher(spannableString);
            while (matcher.find()) {
                spannableString.setSpan(new ForegroundColorSpan(color), matcher.start(), matcher.end(), 33);
            }
        } catch (Exception unused) {
        }
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$6(final SearchActivity searchActivity, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(ShortVideoPlay.class.getModifiers());
        final int i = R$layout.item_search_book_by_keyword;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.search.SearchActivity$initView$lambda$6$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.search.SearchActivity$initView$lambda$6$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.search.IL1Iii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchActivity.initView$lambda$6$lambda$4(this.f9758ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.ll_book_item, new Function2() { // from class: com.novelah.page.search.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SearchActivity.initView$lambda$6$lambda$5((BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$6$lambda$4(SearchActivity searchActivity, BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        ShortVideoPlay shortVideoPlay = (ShortVideoPlay) onBind.getModel();
        TextView textView = (TextView) onBind.findView(R$id.tv_state_free);
        textView.setVisibility(8);
        ((TextView) onBind.findView(R$id.tv_bookdesc)).setText(shortVideoPlay.getPlayletIntro());
        ((TextView) onBind.findView(R$id.tv_bookauthor)).setText(searchActivity.getString(R$string.x_episodes, String.valueOf(shortVideoPlay.getPlayletSum())));
        ((TextView) onBind.findView(R$id.tv_bookname)).setText(searchActivity.findSearch(Color.parseColor("#EF322E"), shortVideoPlay.getPlayletName(), ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f28342iI.getText().toString()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$6$lambda$5(BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        ShortVideoPlay shortVideoPlay = (ShortVideoPlay) onClick.getModel();
        if (Intrinsics.areEqual(shortVideoPlay.getFromChannel(), "fameink")) {
            VideoActivity.Companion.open$default(VideoActivity.INSTANCE, onClick.getContext(), shortVideoPlay.getPlayletId(), false, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7(SearchActivity searchActivity, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        searchActivity.loadData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$8(SearchActivity searchActivity, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        ((SearchVM) searchActivity.getMViewModel()).querySearchLoadMore(((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f28342iI.getText().toString());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$9(View onEmpty, Object obj) {
        Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
        ((TextView) onEmpty.findViewById(R$id.tv_null)).setText(onEmpty.getResources().getString(R$string.search_empty));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void loadData() {
        if (!Intrinsics.areEqual(this.lastSearchStr, ((ActivitySearchDataBindingBinding) getBinding()).f28342iI.getText().toString())) {
            this.lastSearchStr = ((ActivitySearchDataBindingBinding) getBinding()).f28342iI.getText().toString();
            RecyclerView recyclerView = ((ActivitySearchDataBindingBinding) getBinding()).f10470li11;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
            RecyclerUtilsKt.setModels(recyclerView, null);
        }
        ((SearchVM) getMViewModel()).querySearch(((ActivitySearchDataBindingBinding) getBinding()).f28342iI.getText().toString());
    }

    @NotNull
    public final List<String> getMVals() {
        return this.mVals;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<SearchVM> getViewModelClass() {
        return SearchVM.class;
    }

    public final void setMVals(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mVals = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ SearchVM access$getMViewModel(SearchActivity searchActivity) {
        return (SearchVM) searchActivity.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(SearchActivity searchActivity, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        searchActivity.delHistory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$2(SearchActivity searchActivity, View view) {
        if (AbstractC3169il.m8567IL(view.getId(), 2000L)) {
            return;
        }
        if (TextUtils.isEmpty(((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f28342iI.getText().toString())) {
            ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f28342iI.setText(searchActivity.defaultName);
        }
        ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f28342iI.setSelection(((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f28342iI.getText().toString().length());
        searchActivity.loadData();
        searchActivity.showLayout();
        KeyboardUtils.I1I(((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f28342iI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$3(SearchActivity searchActivity, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        EditText editText = ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f28342iI;
        Intrinsics.checkNotNull(editText);
        editText.setText("");
        searchActivity.queryHistory();
        searchActivity.showLayout();
        KeyboardUtils.m7355lLi1LL(((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f28342iI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$18$lambda$11(SearchVM searchVM, SearchActivity searchActivity, QueryNovelTagResponse queryNovelTagResponse) {
        if (searchVM.getQueryNovelTagResponse().getValue() != null) {
            searchVM.getQueryNovelTagResponse().getValue();
            searchActivity.defaultName = queryNovelTagResponse.playletName;
            ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).mo8458iILLL1(queryNovelTagResponse.playletName);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$18$lambda$13(SearchVM searchVM, SearchActivity searchActivity, QueryHistoryResponse queryHistoryResponse) {
        MutableLiveData<QueryHistoryResponse> queryHistoryResponse2 = searchVM.getQueryHistoryResponse();
        if (queryHistoryResponse2.getValue() != null) {
            searchActivity.mVals.clear();
            QueryHistoryResponse value = queryHistoryResponse2.getValue();
            Intrinsics.checkNotNull(value);
            for (QueryHistoryResponse.Content content : value.contentList) {
                List<String> list = searchActivity.mVals;
                String content2 = content.content;
                Intrinsics.checkNotNullExpressionValue(content2, "content");
                list.add(content2);
            }
            com.zhy.view.flowlayout.IL1Iii iL1Iii = searchActivity.tagAdapter;
            if (iL1Iii != null) {
                iL1Iii.notifyDataChanged();
            }
            searchActivity.showLayout();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$18$lambda$14(SearchActivity searchActivity, SearchVM searchVM, List list) {
        try {
            RecyclerView recyclerView = ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f10470li11;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
            RecyclerUtilsKt.setModels(recyclerView, searchVM.getNovelList().getValue());
            KeyboardUtils.I1I(((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f28342iI);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$18$lambda$15(SearchVM searchVM, SearchActivity searchActivity, Boolean bool) {
        Boolean value = searchVM.getDelete().getValue();
        Intrinsics.checkNotNull(value);
        if (value.booleanValue()) {
            searchActivity.mVals.clear();
            com.zhy.view.flowlayout.IL1Iii iL1Iii = searchActivity.tagAdapter;
            if (iL1Iii != null) {
                iL1Iii.notifyDataChanged();
            }
            searchActivity.showLayout();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$18$lambda$16(SearchActivity searchActivity, List list) {
        ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f10471.setLayoutManager(new GridLayoutManager(searchActivity, 3));
        RecyclerView recyclerView = ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f10471;
        Intrinsics.checkNotNull(list);
        recyclerView.setAdapter(new TopSearchedNovelsAdapter(list));
        ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f10467ili11.setVisibility(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$18$lambda$17(SearchActivity searchActivity, Boolean bool) {
        if (bool.booleanValue()) {
            LinearLayout linearLayout = ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f10458I1L11L;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            TextView textView = ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f10465LlLiLL;
            if (textView != null) {
                textView.setVisibility(0);
            }
            LinearLayout linearLayout2 = ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f10466iI1iI;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            RelativeLayout relativeLayout = ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f28343iIilII1;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
        } else {
            LinearLayout linearLayout3 = ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f10458I1L11L;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            TextView textView2 = ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f10465LlLiLL;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            LinearLayout linearLayout4 = ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f10466iI1iI;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
            RelativeLayout relativeLayout2 = ((ActivitySearchDataBindingBinding) searchActivity.getBinding()).f28343iIilII1;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void queryHistory() {
        ((SearchVM) getMViewModel()).queryHistory();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void queryNovelTag() {
        ((SearchVM) getMViewModel()).queryNovelTag();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity
    @NotNull
    public PageRefreshLayout getPageRefreshLayout() {
        PageRefreshLayout prlRoot = ((ActivitySearchDataBindingBinding) getBinding()).f10460ILLIi;
        Intrinsics.checkNotNullExpressionValue(prlRoot, "prlRoot");
        return prlRoot;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity
    @Nullable
    public RecyclerView getRecycleView() {
        return ((ActivitySearchDataBindingBinding) getBinding()).f10470li11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        ((SearchVM) getMViewModel()).topSearchedNovels();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        ((ActivitySearchDataBindingBinding) getBinding()).f10459IIiI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.search.丨il
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9775ill.finish();
            }
        });
        this.tagAdapter = new com.zhy.view.flowlayout.IL1Iii(this.mVals) { // from class: com.novelah.page.search.SearchActivity.initView.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.zhy.view.flowlayout.IL1Iii
            public View getView(FlowLayout parent, int position, String s) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(s, "s");
                View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.f28223tv, (ViewGroup) ((ActivitySearchDataBindingBinding) SearchActivity.this.getBinding()).f10462L11, false);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) viewInflate;
                textView.setText(s);
                return textView;
            }
        };
        ((ActivitySearchDataBindingBinding) getBinding()).f10462L11.setAdapter(this.tagAdapter);
        ((ActivitySearchDataBindingBinding) getBinding()).f10462L11.setOnTagClickListener(new TagFlowLayout.I1I() { // from class: com.novelah.page.search.SearchActivity.initView.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.zhy.view.flowlayout.TagFlowLayout.I1I
            public boolean onTagClick(View view, int position, FlowLayout parent) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (AbstractC3169il.I1I(view.getId())) {
                    return true;
                }
                EditText editText = ((ActivitySearchDataBindingBinding) SearchActivity.this.getBinding()).f28342iI;
                Intrinsics.checkNotNull(editText);
                editText.setText(SearchActivity.this.getMVals().get(position));
                EditText editText2 = ((ActivitySearchDataBindingBinding) SearchActivity.this.getBinding()).f28342iI;
                Intrinsics.checkNotNull(editText2);
                editText2.setSelection(SearchActivity.this.getMVals().get(position).length());
                SearchActivity.this.loadData();
                SearchActivity.this.showLayout();
                KeyboardUtils.I1I(((ActivitySearchDataBindingBinding) SearchActivity.this.getBinding()).f28342iI);
                return true;
            }
        });
        ImageView imageView = ((ActivitySearchDataBindingBinding) getBinding()).f28340LLL;
        Intrinsics.checkNotNull(imageView);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.search.ILL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchActivity.initView$lambda$1(this.f9759ill, view);
            }
        });
        ((ActivitySearchDataBindingBinding) getBinding()).f10463LIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.search.Ll丨1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchActivity.initView$lambda$2(this.f9768ill, view);
            }
        });
        ((ActivitySearchDataBindingBinding) getBinding()).f10469lliiI1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.search.lIi丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchActivity.initView$lambda$3(this.f9770ill, view);
            }
        });
        ((ActivitySearchDataBindingBinding) getBinding()).f28342iI.addTextChangedListener(new TextWatcher() { // from class: com.novelah.page.search.SearchActivity.initView.7
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, "s");
                if (!TextUtils.isEmpty(s)) {
                    ((ActivitySearchDataBindingBinding) SearchActivity.this.getBinding()).f10469lliiI1.setVisibility(0);
                } else {
                    ((ActivitySearchDataBindingBinding) SearchActivity.this.getBinding()).f10469lliiI1.setVisibility(8);
                    SearchActivity.this.showLayout();
                }
            }
        });
        ((ActivitySearchDataBindingBinding) getBinding()).f28342iI.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.novelah.page.search.SearchActivity.initView.8
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId != 3) {
                    return false;
                }
                if (TextUtils.isEmpty(((ActivitySearchDataBindingBinding) SearchActivity.this.getBinding()).f28342iI.getText().toString())) {
                    ((ActivitySearchDataBindingBinding) SearchActivity.this.getBinding()).f28342iI.setText(SearchActivity.this.defaultName);
                }
                ((ActivitySearchDataBindingBinding) SearchActivity.this.getBinding()).f28342iI.setSelection(((ActivitySearchDataBindingBinding) SearchActivity.this.getBinding()).f28342iI.getText().toString().length());
                SearchActivity.this.loadData();
                SearchActivity.this.showLayout();
                KeyboardUtils.I1I(((ActivitySearchDataBindingBinding) SearchActivity.this.getBinding()).f28342iI);
                return true;
            }
        });
        queryHistory();
        RecyclerView recyclerView = ((ActivitySearchDataBindingBinding) getBinding()).f10470li11;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.search.IL丨丨l
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SearchActivity.initView$lambda$6(this.f9762ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        ((ActivitySearchDataBindingBinding) getBinding()).f10460ILLIi.onRefresh(new Function1() { // from class: com.novelah.page.search.Lil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchActivity.initView$lambda$7(this.f9766ill, (PageRefreshLayout) obj);
            }
        });
        ((ActivitySearchDataBindingBinding) getBinding()).f10460ILLIi.onLoadMore(new Function1() { // from class: com.novelah.page.search.LlLI1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchActivity.initView$lambda$8(this.f9767ill, (PageRefreshLayout) obj);
            }
        });
        ((ActivitySearchDataBindingBinding) getBinding()).f10460ILLIi.onEmpty(new Function2() { // from class: com.novelah.page.search.ll丨L1ii
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SearchActivity.initView$lambda$9((View) obj, obj2);
            }
        });
        Intent intent = getIntent();
        String str = NOVEL_NAME;
        if (intent.hasExtra(str)) {
            String stringExtra = getIntent().getStringExtra(str);
            Intrinsics.checkNotNull(stringExtra);
            this.defaultName = stringExtra;
            ((ActivitySearchDataBindingBinding) getBinding()).mo8458iILLL1(this.defaultName);
        }
        if (this.defaultName.length() == 0) {
            queryNovelTag();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity, com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        super.observe();
        final SearchVM searchVM = (SearchVM) getMViewModel();
        searchVM.getQueryNovelTagResponse().observe(this, new SearchActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.search.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchActivity.observe$lambda$18$lambda$11(searchVM, this, (QueryNovelTagResponse) obj);
            }
        }));
        searchVM.getQueryHistoryResponse().observe(this, new SearchActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.search.I1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchActivity.observe$lambda$18$lambda$13(searchVM, this, (QueryHistoryResponse) obj);
            }
        }));
        searchVM.getNovelList().observe(this, new SearchActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.search.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchActivity.observe$lambda$18$lambda$14(this.f9763ill, searchVM, (List) obj);
            }
        }));
        searchVM.getDelete().observe(this, new SearchActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.search.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchActivity.observe$lambda$18$lambda$15(searchVM, this, (Boolean) obj);
            }
        }));
        searchVM.getVmListNovelBean().observe(this, new SearchActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.search.iI丨LLL1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchActivity.observe$lambda$18$lambda$16(this.f9769ill, (List) obj);
            }
        }));
        searchVM.getVmEmpty().observe(this, new SearchActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.search.I丨iL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchActivity.observe$lambda$18$lambda$17(this.f9765ill, (Boolean) obj);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showLayout() {
        if (!TextUtils.isEmpty(((ActivitySearchDataBindingBinding) getBinding()).f28342iI.getText().toString()) && !this.init) {
            if (((ActivitySearchDataBindingBinding) getBinding()).f10466iI1iI != null) {
                ((ActivitySearchDataBindingBinding) getBinding()).f10466iI1iI.setVisibility(8);
            }
            if (((ActivitySearchDataBindingBinding) getBinding()).f28343iIilII1 != null) {
                ((ActivitySearchDataBindingBinding) getBinding()).f28343iIilII1.setVisibility(0);
                return;
            }
            return;
        }
        this.init = false;
        if (((ActivitySearchDataBindingBinding) getBinding()).f10466iI1iI != null) {
            if (CollectionUtils.isEmpty(this.mVals)) {
                ((ActivitySearchDataBindingBinding) getBinding()).f10466iI1iI.setVisibility(0);
                LinearLayout linearLayout = ((ActivitySearchDataBindingBinding) getBinding()).f10458I1L11L;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                TextView textView = ((ActivitySearchDataBindingBinding) getBinding()).f10465LlLiLL;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else {
                ((ActivitySearchDataBindingBinding) getBinding()).f10466iI1iI.setVisibility(0);
                LinearLayout linearLayout2 = ((ActivitySearchDataBindingBinding) getBinding()).f10458I1L11L;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                TextView textView2 = ((ActivitySearchDataBindingBinding) getBinding()).f10465LlLiLL;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            }
        }
        if (((ActivitySearchDataBindingBinding) getBinding()).f28343iIilII1 != null) {
            ((ActivitySearchDataBindingBinding) getBinding()).f28343iIilII1.setVisibility(8);
        }
    }
}
