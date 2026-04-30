package com.novelah.page.bookType;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelActivity;
import com.novelah.App;
import com.novelah.net.response.NovelBean;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityBookTypeLayoutBinding;
import com.novelah.util.EventUtils;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.IExposureCallback;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.TagView;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0014J\b\u0010\u0010\u001a\u00020\u000eH\u0014J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0014J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00070\tj\b\u0012\u0004\u0012\u00020\u0007`\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/novelah/page/bookType/BookTypeActivity;", "Lcom/example/mvvm/base/BaseRecyclerViewModelActivity;", "Lcom/novelah/page/bookType/BookTypeActivityVM;", "Lcom/novelah/storyon/databinding/ActivityBookTypeLayoutBinding;", "<init>", "()V", "recommendCode", "", "novelIdArray", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getLayoutRes", "", "initView", "", "initData", "observe", "getViewModelClass", "Ljava/lang/Class;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBookTypeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookTypeActivity.kt\ncom/novelah/page/bookType/BookTypeActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,236:1\n257#2,2:237\n243#3,6:239\n*S KotlinDebug\n*F\n+ 1 BookTypeActivity.kt\ncom/novelah/page/bookType/BookTypeActivity\n*L\n61#1:237,2\n49#1:239,6\n*E\n"})
public final class BookTypeActivity extends BaseRecyclerViewModelActivity<BookTypeActivityVM, ActivityBookTypeLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private ArrayList<String> novelIdArray;

    @Nullable
    private String recommendCode;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\t0\u000bj\b\u0012\u0004\u0012\u00020\t`\f¨\u0006\r"}, d2 = {"Lcom/novelah/page/bookType/BookTypeActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "code", "", "novelIdArray", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final void open(@NotNull Context context, @Nullable String code, @NotNull ArrayList<String> novelIdArray) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(novelIdArray, "novelIdArray");
            Intent intent = new Intent(context, (Class<?>) BookTypeActivity.class);
            intent.putExtra("code", code);
            intent.putStringArrayListExtra("novelIdArray", novelIdArray);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_book_type_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3(final BookTypeActivity bookTypeActivity, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(NovelBean.class.getModifiers());
        final int i = R$layout.item_new_list_main_new;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookType.BookTypeActivity$initView$lambda$3$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookType.BookTypeActivity$initView$lambda$3$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.bookType.IL1Iii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookTypeActivity.initView$lambda$3$lambda$1(this.f8620ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.ll_book_item, new Function2() { // from class: com.novelah.page.bookType.ILil
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BookTypeActivity.initView$lambda$3$lambda$2(this.f8621ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$3$lambda$1(final BookTypeActivity bookTypeActivity, BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_bookname)).setText(((NovelBean) objectRef.element).name);
        ((TextView) onBind.findView(R$id.tv_bookauthor)).setText(((NovelBean) objectRef.element).getAuthor());
        TextView textView = (TextView) onBind.findView(R$id.tv_bookdesc);
        String summary = ((NovelBean) objectRef.element).getSummary();
        textView.setText(summary != null ? StringsKt.trim((CharSequence) summary).toString() : null);
        TextView textView2 = (TextView) onBind.findView(R$id.tv_state_serialization);
        TextView textView3 = (TextView) onBind.findView(R$id.tv_state_free);
        TextView textView4 = (TextView) onBind.findView(R$id.tv_state_end);
        RoundImageView roundImageView = (RoundImageView) onBind.findView(R$id.iv_book);
        TagView tagView = (TagView) onBind.findView(R$id.tagView);
        textView3.setVisibility(8);
        int status = ((NovelBean) objectRef.element).getStatus();
        if (status == 1) {
            textView2.setVisibility(0);
            textView4.setVisibility(8);
        } else if (status != 2) {
            textView2.setVisibility(8);
            textView4.setVisibility(8);
        } else {
            textView2.setVisibility(8);
            textView4.setVisibility(0);
        }
        ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((NovelBean) objectRef.element).getPhoto()).m139951(R$drawable.ic_book_list_default)).m4194iLI(roundImageView);
        roundImageView.m8599iILLL1(((NovelBean) objectRef.element).contractOnlyOne == 1);
        tagView.setData(((NovelBean) objectRef.element).labelList);
        ExposureLayout exposureLayout = (ExposureLayout) onBind.findView(R$id.exposureLayout);
        exposureLayout.setTimeLimit(2000);
        exposureLayout.setShowRatio(0.5f);
        exposureLayout.setExposureCallback(new IExposureCallback() { // from class: com.novelah.page.bookType.BookTypeActivity$initView$2$1$1
            @Override // com.novelah.widget.IExposureCallback
            public void show() {
                String str = this.this$0.recommendCode;
                if (Intrinsics.areEqual(str, BookTypeActivity.access$getMViewModel(this.this$0).getRecentlyList())) {
                    EventUtils.sendEvent$default(EventUtils.INSTANCE, "show", "Home_newbook_show_" + objectRef.element.novelId, String.valueOf(objectRef.element.novelId), objectRef.element.recommend, 0, 16, null);
                    App.INSTANCE.getFireBaseInstance().IL1Iii("Home_newbook_show_" + objectRef.element.novelId, new Bundle());
                    return;
                }
                if (Intrinsics.areEqual(str, BookTypeActivity.access$getMViewModel(this.this$0).getLimitFreeList())) {
                    EventUtils.sendEvent$default(EventUtils.INSTANCE, "show", "Home_limitfree_show_" + objectRef.element.novelId, String.valueOf(objectRef.element.novelId), objectRef.element.recommend, 0, 16, null);
                    App.INSTANCE.getFireBaseInstance().IL1Iii("Home_limitfree_show_" + objectRef.element.novelId, new Bundle());
                }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$3$lambda$2(BookTypeActivity bookTypeActivity, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        NovelBean novelBean = (NovelBean) onClick.getModel();
        String str = bookTypeActivity.recommendCode;
        if (Intrinsics.areEqual(str, ((BookTypeActivityVM) bookTypeActivity.getMViewModel()).getRecentlyList())) {
            EventUtils.sendEvent$default(EventUtils.INSTANCE, "click", "Home_newbook_click_" + novelBean.novelId, String.valueOf(novelBean.novelId), novelBean.recommend, 0, 16, null);
            App.INSTANCE.getFireBaseInstance().IL1Iii("Home_newbook_click_" + novelBean.novelId, new Bundle());
            NovelDetailActivity.INSTANCE.open(onClick.getContext(), String.valueOf(((NovelBean) onClick.getModel()).novelId), "Home_newbook", novelBean.recommend);
        } else if (Intrinsics.areEqual(str, ((BookTypeActivityVM) bookTypeActivity.getMViewModel()).getLimitFreeList())) {
            EventUtils.sendEvent$default(EventUtils.INSTANCE, "click", "Home_limitfree_click_" + novelBean.novelId, String.valueOf(novelBean.novelId), novelBean.recommend, 0, 16, null);
            App.INSTANCE.getFireBaseInstance().IL1Iii("Home_limitfree_click_" + novelBean.novelId, new Bundle());
            NovelDetailActivity.INSTANCE.open(onClick.getContext(), String.valueOf(((NovelBean) onClick.getModel()).novelId), "Home_limitfree", novelBean.recommend);
        } else {
            NovelDetailActivity.INSTANCE.open(onClick.getContext(), String.valueOf(((NovelBean) onClick.getModel()).novelId));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$5(BookTypeActivity bookTypeActivity, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        if (bookTypeActivity.recommendCode != null) {
            BookTypeActivityVM bookTypeActivityVM = (BookTypeActivityVM) bookTypeActivity.getMViewModel();
            String str = bookTypeActivity.recommendCode;
            Intrinsics.checkNotNull(str);
            ArrayList<String> arrayList = bookTypeActivity.novelIdArray;
            if (arrayList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("novelIdArray");
                arrayList = null;
            }
            bookTypeActivityVM.initData(str, arrayList);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$7(BookTypeActivity bookTypeActivity, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        if (bookTypeActivity.recommendCode != null) {
            BookTypeActivityVM bookTypeActivityVM = (BookTypeActivityVM) bookTypeActivity.getMViewModel();
            String str = bookTypeActivity.recommendCode;
            Intrinsics.checkNotNull(str);
            ArrayList<String> arrayList = bookTypeActivity.novelIdArray;
            if (arrayList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("novelIdArray");
                arrayList = null;
            }
            bookTypeActivityVM.loadMore(str, arrayList);
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<BookTypeActivityVM> getViewModelClass() {
        return BookTypeActivityVM.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ BookTypeActivityVM access$getMViewModel(BookTypeActivity bookTypeActivity) {
        return (BookTypeActivityVM) bookTypeActivity.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$9$lambda$8(BookTypeActivity bookTypeActivity, List list) {
        Intrinsics.checkNotNull(list);
        if (!list.isEmpty()) {
            RecyclerView rvBookType = ((ActivityBookTypeLayoutBinding) bookTypeActivity.getBinding()).f10195LlIl;
            Intrinsics.checkNotNullExpressionValue(rvBookType, "rvBookType");
            RecyclerUtilsKt.setModels(rvBookType, list);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity
    @NotNull
    public PageRefreshLayout getPageRefreshLayout() {
        PageRefreshLayout prlRoot = ((ActivityBookTypeLayoutBinding) getBinding()).f10198;
        Intrinsics.checkNotNullExpressionValue(prlRoot, "prlRoot");
        return prlRoot;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity
    @Nullable
    public RecyclerView getRecycleView() {
        return ((ActivityBookTypeLayoutBinding) getBinding()).f10195LlIl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        this.recommendCode = getIntent().getStringExtra("code");
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("novelIdArray");
        Intrinsics.checkNotNull(stringArrayListExtra, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
        this.novelIdArray = stringArrayListExtra;
        String str = this.recommendCode;
        if (str != null && str.length() != 0) {
            ArrayList<String> arrayList = this.novelIdArray;
            ArrayList<String> arrayList2 = null;
            if (arrayList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("novelIdArray");
                arrayList = null;
            }
            if (!arrayList.isEmpty()) {
                String str2 = this.recommendCode;
                if (Intrinsics.areEqual(str2, ((BookTypeActivityVM) getMViewModel()).getCorrectionList())) {
                    ((ActivityBookTypeLayoutBinding) getBinding()).f10193IIiI.f12643ILLIi.setText(R$string.error_correction1);
                } else if (Intrinsics.areEqual(str2, ((BookTypeActivityVM) getMViewModel()).getRecentlyList())) {
                    ((ActivityBookTypeLayoutBinding) getBinding()).f10193IIiI.f12643ILLIi.setText(R$string.recently_1);
                } else if (Intrinsics.areEqual(str2, ((BookTypeActivityVM) getMViewModel()).getLimitFreeList())) {
                    ((ActivityBookTypeLayoutBinding) getBinding()).f10193IIiI.f12643ILLIi.setText(R$string.limit_free);
                }
                BookTypeActivityVM bookTypeActivityVM = (BookTypeActivityVM) getMViewModel();
                String str3 = this.recommendCode;
                Intrinsics.checkNotNull(str3);
                ArrayList<String> arrayList3 = this.novelIdArray;
                if (arrayList3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("novelIdArray");
                } else {
                    arrayList2 = arrayList3;
                }
                bookTypeActivityVM.initData(str3, arrayList2);
                return;
            }
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        ((ActivityBookTypeLayoutBinding) getBinding()).f10193IIiI.f12645LlIl.setImageResource(R$drawable.back);
        ((ActivityBookTypeLayoutBinding) getBinding()).f10193IIiI.f12645LlIl.setVisibility(0);
        ((ActivityBookTypeLayoutBinding) getBinding()).f10193IIiI.f12645LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.bookType.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8619ill.finish();
            }
        });
        RecyclerView rvBookType = ((ActivityBookTypeLayoutBinding) getBinding()).f10195LlIl;
        Intrinsics.checkNotNullExpressionValue(rvBookType, "rvBookType");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(rvBookType, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.bookType.I丨L
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BookTypeActivity.initView$lambda$3(this.f8622ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        ((ActivityBookTypeLayoutBinding) getBinding()).f10195LlIl.setLayoutManager(new LinearLayoutManager(this));
        ((ActivityBookTypeLayoutBinding) getBinding()).f10198.onRefresh(new Function1() { // from class: com.novelah.page.bookType.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookTypeActivity.initView$lambda$5(this.f8625ill, (PageRefreshLayout) obj);
            }
        });
        ((ActivityBookTypeLayoutBinding) getBinding()).f10198.onLoadMore(new Function1() { // from class: com.novelah.page.bookType.iI丨LLL1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookTypeActivity.initView$lambda$7(this.f8624ill, (PageRefreshLayout) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity, com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        super.observe();
        ((BookTypeActivityVM) getMViewModel()).getVmBookResp().observe(this, new BookTypeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookType.I丨iL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookTypeActivity.observe$lambda$9$lambda$8(this.f8623ill, (List) obj);
            }
        }));
    }
}
