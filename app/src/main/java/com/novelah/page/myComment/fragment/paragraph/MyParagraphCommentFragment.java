package com.novelah.page.myComment.fragment.paragraph;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.example.mvvm.utils.MainConstant;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.NovelBean;
import com.novelah.page.myComment.entity.MyChapterComment;
import com.novelah.page.myComment.entity.UpdateNovelParagraphCommentZanStateRequest;
import com.novelah.page.read.ReadActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$mipmap;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FrgMyCommentLayoutBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LoginUtil;
import com.novelah.widget.dialog.BottomDeleteCommentDialog;
import com.ruite.ad.utils.SPUtils;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\u000bH\u0014J\b\u0010\r\u001a\u00020\u000bH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0014J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/novelah/page/myComment/fragment/paragraph/MyParagraphCommentFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/myComment/fragment/paragraph/MyParagraphCommentVM;", "Lcom/novelah/storyon/databinding/FrgMyCommentLayoutBinding;", "<init>", "()V", "tempBean", "Lcom/novelah/page/myComment/entity/MyChapterComment;", "getLayoutRes", "", "initView", "", "lazyInitData", "observe", "getViewModelClass", "Ljava/lang/Class;", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyParagraphCommentFragment extends BaseRecyclerViewModelFragment<MyParagraphCommentVM, FrgMyCommentLayoutBinding> {
    private MyChapterComment tempBean;

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.frg_my_comment_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$0(MyParagraphCommentFragment myParagraphCommentFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((MyParagraphCommentVM) myParagraphCommentFragment.getMViewModel()).loadData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$8(final MyParagraphCommentFragment myParagraphCommentFragment, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(MyChapterComment.class.getModifiers());
        final int i = R$layout.item_my_chapter_comment_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(MyChapterComment.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentFragment$initView$lambda$8$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(MyChapterComment.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentFragment$initView$lambda$8$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.myComment.fragment.paragraph.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyParagraphCommentFragment.initView$lambda$8$lambda$7(this.f9037ill, setup, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Object] */
    public static final Unit initView$lambda$8$lambda$7(final MyParagraphCommentFragment myParagraphCommentFragment, final BindingAdapter bindingAdapter, final BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        ImageView imageView = (ImageView) onBind.findView(R$id.iv_comment_report_or_delete);
        TextView textView = (TextView) onBind.findView(R$id.tv_goodCount);
        ImageView imageView2 = (ImageView) onBind.findView(R$id.iv_comment_praise);
        LinearLayout linearLayout = (LinearLayout) onBind.findView(R$id.ll_give_a_like);
        ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((MyChapterComment) objectRef.element).novelPhoto).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4194iLI((ImageView) onBind.findView(R$id.iv_book));
        String chapterContent = ((MyChapterComment) objectRef.element).getChapterContent();
        Intrinsics.checkNotNull(chapterContent);
        String strReplace$default = StringsKt.replace$default(chapterContent, (char) 12288, ' ', false, 4, (Object) null);
        int length = strReplace$default.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare((int) strReplace$default.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String string = strReplace$default.subSequence(i, length + 1).toString();
        ((TextView) onBind.findView(R$id.tv_novelName)).setText(((MyChapterComment) objectRef.element).getNovelName());
        ((TextView) onBind.findView(R$id.tv_comment_nikename)).setText(((MyChapterComment) objectRef.element).getCommendNickName());
        ((TextView) onBind.findView(R$id.tv_comment_content)).setText(((MyChapterComment) objectRef.element).getCommendContent());
        ((TextView) onBind.findView(2131364437)).setText(((MyChapterComment) objectRef.element).getCommendTime());
        ((TextView) onBind.findView(R$id.tv_chapter_content)).setText(string);
        ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(((MyChapterComment) objectRef.element).commendPic).m139951(2131231472)).Lil(2131231472)).m4194iLI((ImageView) onBind.findView(R$id.civ_comment_pic));
        if (((MyChapterComment) objectRef.element).getPickNum() > 0) {
            int pickNum = ((MyChapterComment) objectRef.element).getPickNum();
            StringBuilder sb = new StringBuilder();
            sb.append(pickNum);
            textView.setText(sb.toString());
            textView.setVisibility(0);
        } else {
            textView.setText("");
            textView.setVisibility(8);
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.myComment.fragment.paragraph.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyParagraphCommentFragment.initView$lambda$8$lambda$7$lambda$4(this.f9028ill, objectRef, view);
            }
        });
        if (1 == ((MyChapterComment) objectRef.element).isPick) {
            textView.setTextColor(onBind.getContext().getResources().getColor(2131099875));
            imageView2.setImageResource(R$mipmap.icon_givealike);
        } else {
            textView.setTextColor(onBind.getContext().getResources().getColor(2131100012));
            imageView2.setImageResource(R$mipmap.icon_dis_givealike);
        }
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.myComment.fragment.paragraph.ILil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyParagraphCommentFragment.initView$lambda$8$lambda$7$lambda$5(onBind, objectRef, bindingAdapter, myParagraphCommentFragment, view);
            }
        });
        onBind.findView(R$id.ll_chapter).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.myComment.fragment.paragraph.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyParagraphCommentFragment.initView$lambda$8$lambda$7$lambda$6(this.f9026ill, objectRef, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$8$lambda$7$lambda$4(final MyParagraphCommentFragment myParagraphCommentFragment, Ref.ObjectRef objectRef, View view) {
        IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(myParagraphCommentFragment.getActivity());
        FragmentActivity activity = myParagraphCommentFragment.getActivity();
        c0067IL1Iii.ILil(activity != null ? new BottomDeleteCommentDialog((Activity) activity, (MyChapterComment) objectRef.element, true, new p183lll.IL1Iii() { // from class: com.novelah.page.myComment.fragment.paragraph.I丨L
            @Override // p183lll.IL1Iii
            public final void IL1Iii() {
                MyParagraphCommentFragment.initView$lambda$8$lambda$7$lambda$4$lambda$3$lambda$2(this.f27903IL1Iii);
            }
        }) : null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$8$lambda$7$lambda$5(BindingAdapter.BindingViewHolder bindingViewHolder, Ref.ObjectRef objectRef, BindingAdapter bindingAdapter, MyParagraphCommentFragment myParagraphCommentFragment, View view) {
        if (LoginUtil.INSTANCE.isLogin(bindingViewHolder.getContext())) {
            T t = objectRef.element;
            ((MyChapterComment) t).setIsPick(1 == ((MyChapterComment) t).getIsPick() ? 2 : 1);
            if (((MyChapterComment) objectRef.element).getIsPick() == 1) {
                T t2 = objectRef.element;
                ((MyChapterComment) t2).setPickNum(((MyChapterComment) t2).getPickNum() + 1);
            } else {
                T t3 = objectRef.element;
                ((MyChapterComment) t3).setPickNum(((MyChapterComment) t3).getPickNum() - 1);
            }
            bindingAdapter.notifyItemChanged(bindingViewHolder.getModelPosition());
            long chapterId = ((MyChapterComment) objectRef.element).getChapterId();
            StringBuilder sb = new StringBuilder();
            sb.append(chapterId);
            String string = sb.toString();
            String str = ((MyChapterComment) objectRef.element).paragraphId;
            int i = ((MyChapterComment) objectRef.element).commendId;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            String string2 = sb2.toString();
            int isPick = ((MyChapterComment) objectRef.element).getIsPick();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(isPick);
            ((MyParagraphCommentVM) myParagraphCommentFragment.getMViewModel()).updateNovelParagraphCommentZanState(new UpdateNovelParagraphCommentZanStateRequest("", string, str, string2, sb3.toString()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$9(View onEmpty, Object obj) {
        Intrinsics.checkNotNullParameter(onEmpty, "$this$onEmpty");
        ((TextView) onEmpty.findViewById(R$id.tv_null)).setText(onEmpty.getResources().getString(R$string.no_comments));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$12(MyParagraphCommentFragment myParagraphCommentFragment, GetNovelDetailInfoResp getNovelDetailInfoResp) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(myParagraphCommentFragment), null, null, new MyParagraphCommentFragment$observe$2$1(getNovelDetailInfoResp, null), 3, null);
        SPUtils.putString(MainConstant.KEY_VIPTIME, getNovelDetailInfoResp.getVipTime());
        List<ChapterBean> chapterList = getNovelDetailInfoResp.getChapterList();
        com.novelah.util.IiL.ILil().I1I("chapterBeans", chapterList);
        NovelBean novelInfo = getNovelDetailInfoResp.getNovelInfo();
        FragmentActivity activity = myParagraphCommentFragment.getActivity();
        if (activity != null) {
            ReadActivity.Companion companion = ReadActivity.INSTANCE;
            MyChapterComment myChapterComment = myParagraphCommentFragment.tempBean;
            Long lValueOf = myChapterComment != null ? Long.valueOf(myChapterComment.chapterId) : null;
            MyChapterComment myChapterComment2 = myParagraphCommentFragment.tempBean;
            companion.open(activity, chapterList, novelInfo, lValueOf, false, false, myChapterComment2 != null ? myChapterComment2.paragraphId : null);
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public Class<MyParagraphCommentVM> getViewModelClass() {
        return MyParagraphCommentVM.class;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$8$lambda$7$lambda$4$lambda$3$lambda$2(MyParagraphCommentFragment myParagraphCommentFragment) {
        ((MyParagraphCommentVM) myParagraphCommentFragment.getMViewModel()).loadData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$8$lambda$7$lambda$6(MyParagraphCommentFragment myParagraphCommentFragment, Ref.ObjectRef objectRef, View view) {
        if (AbstractC3169il.I1I(myParagraphCommentFragment.getId())) {
            return;
        }
        myParagraphCommentFragment.tempBean = (MyChapterComment) objectRef.element;
        ((MyParagraphCommentVM) myParagraphCommentFragment.getMViewModel()).getNovelDetailInfo(String.valueOf(((MyChapterComment) objectRef.element).novelId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$10(MyParagraphCommentFragment myParagraphCommentFragment, List list) {
        RecyclerView recyclerView;
        FrgMyCommentLayoutBinding frgMyCommentLayoutBinding = (FrgMyCommentLayoutBinding) myParagraphCommentFragment.getBinding();
        if (frgMyCommentLayoutBinding != null && (recyclerView = frgMyCommentLayoutBinding.f11582) != null) {
            RecyclerUtilsKt.setModels(recyclerView, ((MyParagraphCommentVM) myParagraphCommentFragment.getMViewModel()).getChapterCommentList().getValue());
        }
        return Unit.INSTANCE;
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
            pageRefreshLayout2.onRefresh(new Function1() { // from class: com.novelah.page.myComment.fragment.paragraph.iI丨LLL1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MyParagraphCommentFragment.initView$lambda$0(this.f9036ill, (PageRefreshLayout) obj);
                }
            });
        }
        FrgMyCommentLayoutBinding frgMyCommentLayoutBinding2 = (FrgMyCommentLayoutBinding) getBinding();
        if (frgMyCommentLayoutBinding2 != null && (recyclerView2 = frgMyCommentLayoutBinding2.f11582) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView2, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.myComment.fragment.paragraph.I丨iL
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyParagraphCommentFragment.initView$lambda$8(this.f9035ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FrgMyCommentLayoutBinding frgMyCommentLayoutBinding3 = (FrgMyCommentLayoutBinding) getBinding();
        if (frgMyCommentLayoutBinding3 != null && (recyclerView = frgMyCommentLayoutBinding3.f11582) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        }
        FrgMyCommentLayoutBinding frgMyCommentLayoutBinding4 = (FrgMyCommentLayoutBinding) getBinding();
        if (frgMyCommentLayoutBinding4 != null && (pageRefreshLayout = frgMyCommentLayoutBinding4.f11581ill) != null) {
            pageRefreshLayout.onEmpty(new Function2() { // from class: com.novelah.page.myComment.fragment.paragraph.L丨1丨1丨I
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyParagraphCommentFragment.initView$lambda$9((View) obj, obj2);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        ((MyParagraphCommentVM) getMViewModel()).loadData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        ((MyParagraphCommentVM) getMViewModel()).getChapterCommentList().observe(this, new MyParagraphCommentFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.myComment.fragment.paragraph.丨il
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyParagraphCommentFragment.observe$lambda$10(this.f9039ill, (List) obj);
            }
        }));
        ((MyParagraphCommentVM) getMViewModel()).getVmNovelInfo().observe(this, new MyParagraphCommentFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.myComment.fragment.paragraph.ILL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyParagraphCommentFragment.observe$lambda$12(this.f9030ill, (GetNovelDetailInfoResp) obj);
            }
        }));
    }
}
