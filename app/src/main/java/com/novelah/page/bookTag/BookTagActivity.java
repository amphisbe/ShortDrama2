package com.novelah.page.bookTag;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelActivity;
import com.novelah.net.response.BookTagResp;
import com.novelah.net.response.NovelBean;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.ActivityBookTypeLayoutBinding;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.TagView;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\u000bH\u0014J\b\u0010\r\u001a\u00020\u000bH\u0014J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/novelah/page/bookTag/BookTagActivity;", "Lcom/example/mvvm/base/BaseRecyclerViewModelActivity;", "Lcom/novelah/page/bookTag/BookTagVM;", "Lcom/novelah/storyon/databinding/ActivityBookTypeLayoutBinding;", "<init>", "()V", "labelId", "", "getLayoutRes", "", "initView", "", "initData", "observe", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBookTagActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookTagActivity.kt\ncom/novelah/page/bookTag/BookTagActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n257#2,2:141\n243#3,6:143\n1#4:149\n*S KotlinDebug\n*F\n+ 1 BookTagActivity.kt\ncom/novelah/page/bookTag/BookTagActivity\n*L\n55#1:141,2\n43#1:143,6\n*E\n"})
public final class BookTagActivity extends BaseRecyclerViewModelActivity<BookTagVM, ActivityBookTypeLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private String labelId;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/novelah/page/bookTag/BookTagActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "labelId", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final void open(@NotNull Context context, @Nullable String labelId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) BookTagActivity.class);
            intent.putExtra("labelId", labelId);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$8$lambda$7(BookTagActivity bookTagActivity, BookTagResp bookTagResp) {
        if (bookTagResp != null) {
            String tagName = bookTagResp.getTagName();
            if (tagName != null) {
                ((ActivityBookTypeLayoutBinding) bookTagActivity.getBinding()).f10193IIiI.f12643ILLIi.setText(tagName);
            }
            if (bookTagResp.getNovelTagList().isEmpty()) {
                PageRefreshLayout.showEmpty$default(((ActivityBookTypeLayoutBinding) bookTagActivity.getBinding()).f10198, null, 1, null);
            } else {
                PageRefreshLayout.showContent$default(((ActivityBookTypeLayoutBinding) bookTagActivity.getBinding()).f10198, false, null, 3, null);
                RecyclerView rvBookType = ((ActivityBookTypeLayoutBinding) bookTagActivity.getBinding()).f10195LlIl;
                Intrinsics.checkNotNullExpressionValue(rvBookType, "rvBookType");
                RecyclerUtilsKt.setModels(rvBookType, bookTagResp.getNovelTagList());
            }
        } else {
            PageRefreshLayout.showEmpty$default(((ActivityBookTypeLayoutBinding) bookTagActivity.getBinding()).f10198, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_book_type_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3(BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(NovelBean.class.getModifiers());
        final int i = R$layout.item_new_list_main_new;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookTag.BookTagActivity$initView$lambda$3$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(NovelBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.bookTag.BookTagActivity$initView$lambda$3$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.bookTag.IL1Iii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookTagActivity.initView$lambda$3$lambda$1((BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.ll_book_item, new Function2() { // from class: com.novelah.page.bookTag.ILil
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BookTagActivity.initView$lambda$3$lambda$2((BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3$lambda$1(BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        NovelBean novelBean = (NovelBean) onBind.getModel();
        ((TextView) onBind.findView(R$id.tv_bookname)).setText(novelBean.name);
        ((TextView) onBind.findView(R$id.tv_bookauthor)).setText(novelBean.getAuthor());
        TextView textView = (TextView) onBind.findView(R$id.tv_bookdesc);
        String summary = novelBean.getSummary();
        textView.setText(summary != null ? StringsKt.trim((CharSequence) summary).toString() : null);
        TextView textView2 = (TextView) onBind.findView(R$id.tv_state_serialization);
        TextView textView3 = (TextView) onBind.findView(R$id.tv_state_free);
        TextView textView4 = (TextView) onBind.findView(R$id.tv_state_end);
        RoundImageView roundImageView = (RoundImageView) onBind.findView(R$id.iv_book);
        TagView tagView = (TagView) onBind.findView(R$id.tagView);
        textView3.setVisibility(8);
        int status = novelBean.getStatus();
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
        ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(novelBean.getPhoto()).m139951(R$drawable.ic_book_list_default)).m4194iLI(roundImageView);
        roundImageView.m8599iILLL1(novelBean.contractOnlyOne == 1);
        tagView.setData(novelBean.labelList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3$lambda$2(BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        NovelDetailActivity.INSTANCE.open(onClick.getContext(), String.valueOf(((NovelBean) onClick.getModel()).novelId));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$5(BookTagActivity bookTagActivity, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        String str = bookTagActivity.labelId;
        if (str != null) {
            ((BookTagVM) bookTagActivity.getMViewModel()).initData(str);
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<BookTagVM> getViewModelClass() {
        return BookTagVM.class;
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
        String stringExtra = getIntent().getStringExtra("labelId");
        this.labelId = stringExtra;
        if (stringExtra != null && stringExtra.length() != 0) {
            BookTagVM bookTagVM = (BookTagVM) getMViewModel();
            String str = this.labelId;
            Intrinsics.checkNotNull(str);
            bookTagVM.initData(str);
            return;
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        ImageView imageView = ((ActivityBookTypeLayoutBinding) getBinding()).f10193IIiI.f12645LlIl;
        if (imageView != null) {
            imageView.setImageResource(R$drawable.back);
        }
        ImageView imageView2 = ((ActivityBookTypeLayoutBinding) getBinding()).f10193IIiI.f12645LlIl;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        ImageView imageView3 = ((ActivityBookTypeLayoutBinding) getBinding()).f10193IIiI.f12645LlIl;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.bookTag.I丨L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f8617ill.finish();
                }
            });
        }
        RecyclerView rvBookType = ((ActivityBookTypeLayoutBinding) getBinding()).f10195LlIl;
        Intrinsics.checkNotNullExpressionValue(rvBookType, "rvBookType");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(rvBookType, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.bookTag.l丨Li1LL
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BookTagActivity.initView$lambda$3((BindingAdapter) obj, (RecyclerView) obj2);
            }
        });
        ((ActivityBookTypeLayoutBinding) getBinding()).f10195LlIl.setLayoutManager(new LinearLayoutManager(this));
        ((ActivityBookTypeLayoutBinding) getBinding()).f10198.onRefresh(new Function1() { // from class: com.novelah.page.bookTag.iI丨LLL1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookTagActivity.initView$lambda$5(this.f8618ill, (PageRefreshLayout) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelActivity, com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        super.observe();
        ((BookTagVM) getMViewModel()).getVmBookTagResp().observe(this, new BookTagActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.bookTag.I1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookTagActivity.observe$lambda$8$lambda$7(this.f8616ill, (BookTagResp) obj);
            }
        }));
    }
}
