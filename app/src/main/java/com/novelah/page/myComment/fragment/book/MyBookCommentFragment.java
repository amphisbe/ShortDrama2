package com.novelah.page.myComment.fragment.book;

import LlIILI.IL1Iii;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.novelah.page.myComment.entity.MyNovelComment;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$mipmap;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FrgMyCommentLayoutBinding;
import com.novelah.util.LoginUtil;
import com.novelah.widget.MyRatingBar;
import com.novelah.widget.dialog.BottomDeleteCommentDialog;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0014J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/novelah/page/myComment/fragment/book/MyBookCommentFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/myComment/fragment/book/MyBookCommentVM;", "Lcom/novelah/storyon/databinding/FrgMyCommentLayoutBinding;", "<init>", "()V", "myCommentList", "", "Lcom/novelah/page/myComment/entity/MyNovelComment;", "getMyCommentList", "()Ljava/util/List;", "setMyCommentList", "(Ljava/util/List;)V", "getLayoutRes", "", "initView", "", "lazyInitData", "observe", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyBookCommentFragment extends BaseRecyclerViewModelFragment<MyBookCommentVM, FrgMyCommentLayoutBinding> {
    private List<MyNovelComment> myCommentList = new ArrayList();

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.frg_my_comment_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(MyBookCommentFragment myBookCommentFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((MyBookCommentVM) myBookCommentFragment.getMViewModel()).loadData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$7(final MyBookCommentFragment myBookCommentFragment, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(MyNovelComment.class.getModifiers());
        final int i = R$layout.item_my_novel_comment_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(MyNovelComment.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.myComment.fragment.book.MyBookCommentFragment$initView$lambda$7$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final Integer invoke(Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(MyNovelComment.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.myComment.fragment.book.MyBookCommentFragment$initView$lambda$7$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final Integer invoke(Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.myComment.fragment.book.丨il
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyBookCommentFragment.initView$lambda$7$lambda$6(this.f9024ill, setup, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$7$lambda$6(final MyBookCommentFragment myBookCommentFragment, final BindingAdapter bindingAdapter, final BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        MyRatingBar myRatingBar = (MyRatingBar) onBind.findView(R$id.star_bar);
        TextView textView = (TextView) onBind.findView(R$id.tv_goodCount);
        ImageView imageView = (ImageView) onBind.findView(R$id.iv_comment_praise);
        ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((MyNovelComment) objectRef.element).getNovelPhoto()).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4194iLI((ImageView) onBind.findView(R$id.iv_book));
        ((TextView) onBind.findView(R$id.tv_novelName)).setText(((MyNovelComment) objectRef.element).novelName);
        ((TextView) onBind.findView(R$id.tv_comment_nikename)).setText(((MyNovelComment) objectRef.element).commendNickName);
        ((TextView) onBind.findView(R$id.tv_comment_content)).setText(((MyNovelComment) objectRef.element).commendContent);
        ((TextView) onBind.findView(2131364437)).setText(((MyNovelComment) objectRef.element).commendTime);
        myRatingBar.setStar(((MyNovelComment) objectRef.element).getNovelScore());
        ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((MyNovelComment) objectRef.element).commendPic).m139951(2131231472)).Lil(2131231472)).m4194iLI((ImageView) onBind.findView(R$id.civ_comment_pic));
        T t = objectRef.element;
        if (((MyNovelComment) t).pickNum > 0) {
            textView.setText(String.valueOf(((MyNovelComment) t).getPickNum()));
            textView.setVisibility(0);
        } else {
            textView.setText("");
            textView.setVisibility(8);
        }
        if (((MyNovelComment) objectRef.element).authonIsReply == 1) {
            ((RelativeLayout) onBind.findView(R$id.rl_author_reply)).setVisibility(0);
            ((TextView) onBind.findView(R$id.tv_author_penname)).setText(((MyNovelComment) objectRef.element).penName);
            ((TextView) onBind.findView(R$id.tv_author_edit_time)).setText(((MyNovelComment) objectRef.element).replyTime);
            ((TextView) onBind.findView(R$id.tv_author_reply_content)).setText(((MyNovelComment) objectRef.element).replyContent);
            String str = ((MyNovelComment) objectRef.element).photo;
            Intrinsics.checkNotNull((str == null || str.length() <= 0) ? ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((MyNovelComment) objectRef.element).photo).Lil(R$drawable.icon_default_menu)).m4194iLI((ImageView) onBind.findView(R$id.civ_author_pic)) : com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((MyNovelComment) objectRef.element).photo).m4194iLI((ImageView) onBind.findView(R$id.civ_author_pic)));
        } else {
            ((RelativeLayout) onBind.findView(R$id.rl_author_reply)).setVisibility(8);
        }
        onBind.findView(R$id.iv_comment_report_or_delete).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.myComment.fragment.book.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyBookCommentFragment.initView$lambda$7$lambda$6$lambda$3(onBind, myBookCommentFragment, objectRef, view);
            }
        });
        if (1 == ((MyNovelComment) objectRef.element).isPick) {
            textView.setTextColor(onBind.getContext().getResources().getColor(2131099875));
            imageView.setImageResource(R$mipmap.icon_givealike);
        } else {
            textView.setTextColor(onBind.getContext().getResources().getColor(2131100012));
            imageView.setImageResource(R$mipmap.icon_dis_givealike);
        }
        onBind.findView(R$id.ll_give_a_like).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.myComment.fragment.book.I丨L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyBookCommentFragment.initView$lambda$7$lambda$6$lambda$4(onBind, objectRef, bindingAdapter, myBookCommentFragment, view);
            }
        });
        onBind.findView(R$id.ll_book_info).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.myComment.fragment.book.l丨Li1LL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyBookCommentFragment.initView$lambda$7$lambda$6$lambda$5(onBind, objectRef, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$7$lambda$6$lambda$3(BindingAdapter.BindingViewHolder bindingViewHolder, final MyBookCommentFragment myBookCommentFragment, Ref.ObjectRef objectRef, View view) {
        IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(bindingViewHolder.getContext());
        FragmentActivity activity = myBookCommentFragment.getActivity();
        c0067IL1Iii.ILil(activity != null ? new BottomDeleteCommentDialog(activity, String.valueOf(((MyNovelComment) objectRef.element).novelId), String.valueOf(((MyNovelComment) objectRef.element).commendId), new p183lll.IL1Iii() { // from class: com.novelah.page.myComment.fragment.book.IL1Iii
            @Override // p183lll.IL1Iii
            public final void IL1Iii() {
                MyBookCommentFragment.initView$lambda$7$lambda$6$lambda$3$lambda$2$lambda$1(this.f27902IL1Iii);
            }
        }) : null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$7$lambda$6$lambda$4(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, BindingAdapter bindingAdapter, MyBookCommentFragment myBookCommentFragment, View view) {
        if (LoginUtil.INSTANCE.isLogin(bindingViewHolder.getContext())) {
            T t = objectRef.element;
            ((MyNovelComment) t).setIsPick(1 == ((MyNovelComment) t).getIsPick() ? 2 : 1);
            if (((MyNovelComment) objectRef.element).getIsPick() == 1) {
                T t2 = objectRef.element;
                ((MyNovelComment) t2).setPickNum(((MyNovelComment) t2).getPickNum() + 1);
            } else {
                T t3 = objectRef.element;
                ((MyNovelComment) t3).setPickNum(((MyNovelComment) t3).getPickNum() - 1);
            }
            bindingAdapter.notifyItemChanged(bindingViewHolder.getModelPosition());
            MyBookCommentVM myBookCommentVM = (MyBookCommentVM) myBookCommentFragment.getMViewModel();
            T t4 = objectRef.element;
            myBookCommentVM.updateCommendZan(((MyNovelComment) t4).commendId, ((MyNovelComment) t4).isPick);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$7$lambda$6$lambda$5(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, View view) {
        NovelDetailActivity.INSTANCE.open(bindingViewHolder.getContext(), String.valueOf(((MyNovelComment) objectRef.element).novelId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$8(View onEmpty, Object obj) {
        Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
        ((TextView) onEmpty.findViewById(R$id.tv_null)).setText(onEmpty.getResources().getString(R$string.no_comments));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$9(MyBookCommentFragment myBookCommentFragment, List list) {
        RecyclerView recyclerView;
        myBookCommentFragment.myCommentList.clear();
        List<MyNovelComment> list2 = myBookCommentFragment.myCommentList;
        Intrinsics.checkNotNull(list);
        list2.addAll(list);
        FrgMyCommentLayoutBinding frgMyCommentLayoutBinding = (FrgMyCommentLayoutBinding) myBookCommentFragment.getBinding();
        if (frgMyCommentLayoutBinding != null && (recyclerView = frgMyCommentLayoutBinding.f11582) != null) {
            RecyclerUtilsKt.setModels(recyclerView, myBookCommentFragment.myCommentList);
        }
        return Unit.INSTANCE;
    }

    public final List<MyNovelComment> getMyCommentList() {
        return this.myCommentList;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public Class<MyBookCommentVM> getViewModelClass() {
        return MyBookCommentVM.class;
    }

    public final void setMyCommentList(List<MyNovelComment> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.myCommentList = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$7$lambda$6$lambda$3$lambda$2$lambda$1(MyBookCommentFragment myBookCommentFragment) {
        ((MyBookCommentVM) myBookCommentFragment.getMViewModel()).loadData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    public PageRefreshLayout getPageRefreshLayout() {
        FrgMyCommentLayoutBinding frgMyCommentLayoutBinding = (FrgMyCommentLayoutBinding) getBinding();
        if (frgMyCommentLayoutBinding != null) {
            return frgMyCommentLayoutBinding.f11581ill;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    public RecyclerView getRecycleView() {
        FrgMyCommentLayoutBinding frgMyCommentLayoutBinding = (FrgMyCommentLayoutBinding) getBinding();
        if (frgMyCommentLayoutBinding != null) {
            return frgMyCommentLayoutBinding.f11582;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        PageRefreshLayout pageRefreshLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerViewLinear$default;
        PageRefreshLayout pageRefreshLayout2;
        FrgMyCommentLayoutBinding frgMyCommentLayoutBinding = (FrgMyCommentLayoutBinding) getBinding();
        if (frgMyCommentLayoutBinding != null && (pageRefreshLayout2 = frgMyCommentLayoutBinding.f11581ill) != null) {
            pageRefreshLayout2.onRefresh(new Function1() { // from class: com.novelah.page.myComment.fragment.book.iI丨LLL1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MyBookCommentFragment.initView$lambda$0(this.f9021ill, (PageRefreshLayout) obj);
                }
            });
        }
        FrgMyCommentLayoutBinding frgMyCommentLayoutBinding2 = (FrgMyCommentLayoutBinding) getBinding();
        if (frgMyCommentLayoutBinding2 != null && (recyclerView2 = frgMyCommentLayoutBinding2.f11582) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView2, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.myComment.fragment.book.I丨iL
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyBookCommentFragment.initView$lambda$7(this.f9020ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FrgMyCommentLayoutBinding frgMyCommentLayoutBinding3 = (FrgMyCommentLayoutBinding) getBinding();
        if (frgMyCommentLayoutBinding3 != null && (recyclerView = frgMyCommentLayoutBinding3.f11582) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        }
        FrgMyCommentLayoutBinding frgMyCommentLayoutBinding4 = (FrgMyCommentLayoutBinding) getBinding();
        if (frgMyCommentLayoutBinding4 != null && (pageRefreshLayout = frgMyCommentLayoutBinding4.f11581ill) != null) {
            pageRefreshLayout.onEmpty(new Function2() { // from class: com.novelah.page.myComment.fragment.book.L丨1丨1丨I
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyBookCommentFragment.initView$lambda$8((View) obj, obj2);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        ((MyBookCommentVM) getMViewModel()).loadData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        ((MyBookCommentVM) getMViewModel()).getMyNovelCommentList().observe(this, new MyBookCommentFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.myComment.fragment.book.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyBookCommentFragment.observe$lambda$9(this.f9015ill, (List) obj);
            }
        }));
    }
}
