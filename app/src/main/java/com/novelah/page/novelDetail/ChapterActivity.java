package com.novelah.page.novelDetail;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseActivity;
import com.example.mvvm.bus.Bus;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.NovelBean;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.read.errorRewarded.ErrorRewardedActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.ActivityChapterBinding;
import com.safedk.android.utils.Logger;
import iLl.IiL;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\b\u0010\u0013\u001a\u00020\u0011H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/novelah/page/novelDetail/ChapterActivity;", "Lcom/example/mvvm/base/BaseActivity;", "Lcom/novelah/storyon/databinding/ActivityChapterBinding;", "<init>", "()V", "selectPosition", "", ErrorRewardedActivity.CHAPTERBEAN, "Lcom/novelah/net/response/ChapterBean;", "mHistoryChapterId", "", "novelBean", "Lcom/novelah/net/response/NovelBean;", "chapterListData", "", "getLayoutRes", "initView", "", "initData", "onRestart", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChapterActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChapterActivity.kt\ncom/novelah/page/novelDetail/ChapterActivity\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,219:1\n10#2,2:220\n257#3,6:222\n*S KotlinDebug\n*F\n+ 1 ChapterActivity.kt\ncom/novelah/page/novelDetail/ChapterActivity\n*L\n182#1:220,2\n70#1:222,6\n*E\n"})
public final class ChapterActivity extends BaseActivity<ActivityChapterBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String HistoryChapter = "HistoryChapter";

    @NotNull
    public static final String NOVELBEAN = "NOVELBEAN";

    @Nullable
    private ChapterBean chapterBean;
    private long mHistoryChapterId;

    @Nullable
    private NovelBean novelBean;
    private int selectPosition = -1;

    @NotNull
    private List<ChapterBean> chapterListData = new ArrayList();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/novelah/page/novelDetail/ChapterActivity$Companion;", "", "<init>", "()V", ChapterActivity.HistoryChapter, "", ChapterActivity.NOVELBEAN, "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "mHistoryChapterId", "", "novelBean", "Lcom/novelah/net/response/NovelBean;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final void open(@NotNull Context context, long mHistoryChapterId, @NotNull NovelBean novelBean) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(novelBean, "novelBean");
            Intent intent = new Intent(context, (Class<?>) ChapterActivity.class);
            intent.putExtra(ChapterActivity.HistoryChapter, mHistoryChapterId);
            intent.putExtra(ChapterActivity.NOVELBEAN, novelBean);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$3$lambda$0(ChapterBean addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_chaper_list;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_chapter;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3(final ChapterActivity chapterActivity, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.page.novelDetail.IL1Iii
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ChapterActivity.initView$lambda$3$lambda$0((ChapterBean) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(ChapterBean.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(ChapterBean.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(ChapterBean.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.novelDetail.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChapterActivity.initView$lambda$3$lambda$1(this.f9048ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.rl_root, new Function2() { // from class: com.novelah.page.novelDetail.I1I
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ChapterActivity.initView$lambda$3$lambda$2(this.f9043ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3$lambda$1(ChapterActivity chapterActivity, BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        ChapterBean chapterBean = (ChapterBean) onBind.getModel();
        TextView textView = (TextView) onBind.findView(R$id.tv_chaptername);
        ImageView imageView = (ImageView) onBind.findView(R$id.iv_lock);
        textView.setText(chapterBean.getChapterTitle());
        if (chapterActivity.selectPosition == onBind.getModelPosition()) {
            textView.setTextSize(0, chapterActivity.getResources().getDimensionPixelOffset(2131165506));
        } else {
            textView.setTextSize(0, chapterActivity.getResources().getDimensionPixelOffset(2131165462));
        }
        if (chapterActivity.selectPosition == onBind.getModelPosition()) {
            textView.setTextColor(chapterActivity.getResources().getColor(2131099875));
        } else {
            textView.setTextColor(chapterActivity.getResources().getColor(2131100012));
        }
        textView.setTextColor(ContextCompat.getColor(onBind.getContext(), chapterActivity.selectPosition != onBind.getPosition() ? (chapterBean.isReaded != 1 && IiL.m10293IiL().m10297lLi1LL(chapterBean.getNovelChapterId()) == null) ? 2131101199 : 2131100012 : 2131099875));
        imageView.setVisibility(0);
        if (IiL.m10293IiL().Ilil(chapterBean.getNovelChapterId()) != null) {
            imageView.setImageResource(R$drawable.ic_select);
        } else {
            imageView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3$lambda$2(ChapterActivity chapterActivity, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        List<ChapterBean> list = chapterActivity.chapterListData;
        if (list != null && list.size() > onClick.getModelPosition()) {
            chapterActivity.selectPosition = onClick.getModelPosition();
            onClick.getAdapter().notifyDataSetChanged();
            com.novelah.util.IiL.ILil().I1I("chapterBeans", chapterActivity.chapterListData);
            ChapterBean chapterBean = chapterActivity.chapterListData.get(onClick.getModelPosition());
            NovelBean novelBean = chapterActivity.novelBean;
            Intrinsics.checkNotNull(novelBean);
            novelBean.setHistoryChapterId(chapterBean.getNovelChapterId());
            NovelBean novelBean2 = chapterActivity.novelBean;
            Intrinsics.checkNotNull(novelBean2);
            novelBean2.setHisttoryChapterNum(chapterBean.getChapterNo());
            Bus bus = Bus.INSTANCE;
            NovelBean novelBean3 = chapterActivity.novelBean;
            Intrinsics.checkNotNull(novelBean3);
            p2691lIii.IL1Iii.ILil(BusKeyKt.Remove_Read_Activity, Long.class).I1I(Long.valueOf(novelBean3.getNovelId()));
            ReadActivity.INSTANCE.open(chapterActivity, chapterActivity.novelBean);
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        ChapterBean chapterBean;
        Object next;
        try {
            this.mHistoryChapterId = getIntent().getLongExtra(HistoryChapter, 0L);
            Serializable serializableExtra = getIntent().getSerializableExtra(NOVELBEAN);
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.novelah.net.response.NovelBean");
            this.novelBean = (NovelBean) serializableExtra;
            List list = (List) com.novelah.util.IiL.ILil().IL1Iii("chapterBeans");
            List list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                this.chapterListData.addAll(list);
            }
            RecyclerView rcv = getBinding().f10211L11;
            Intrinsics.checkNotNullExpressionValue(rcv, "rcv");
            RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(rcv, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.novelDetail.I丨L
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChapterActivity.initView$lambda$3(this.f9052ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            }).setModels(this.chapterListData);
            getBinding().f10216.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.novelDetail.l丨Li1LL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f9109ill.finish();
                }
            });
            TextView textView = getBinding().f10213iI1iI;
            NovelBean novelBean = this.novelBean;
            Unit unit = null;
            textView.setText(novelBean != null ? novelBean.name : null);
            List<ChapterBean> list3 = this.chapterListData;
            if (list3 != null) {
                Iterator<T> it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((ChapterBean) next).getNovelChapterId() == this.mHistoryChapterId) {
                            break;
                        }
                    }
                }
                chapterBean = (ChapterBean) next;
            } else {
                chapterBean = null;
            }
            this.chapterBean = chapterBean;
            if (chapterBean != null) {
                this.selectPosition = CollectionsKt.indexOf((List<? extends ChapterBean>) this.chapterListData, chapterBean);
                RecyclerView rcv2 = getBinding().f10211L11;
                Intrinsics.checkNotNullExpressionValue(rcv2, "rcv");
                RecyclerUtilsKt.getBindingAdapter(rcv2).notifyDataSetChanged();
                RecyclerView.LayoutManager layoutManager = getBinding().f10211L11.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.scrollToPosition(this.selectPosition);
                    unit = Unit.INSTANCE;
                }
                if (unit != null) {
                    return;
                }
            }
            if (this.chapterListData.isEmpty()) {
                return;
            }
            this.selectPosition = 0;
            RecyclerView rcv3 = getBinding().f10211L11;
            Intrinsics.checkNotNullExpressionValue(rcv3, "rcv");
            RecyclerUtilsKt.getBindingAdapter(rcv3).notifyDataSetChanged();
            RecyclerView.LayoutManager layoutManager2 = getBinding().f10211L11.getLayoutManager();
            if (layoutManager2 != null) {
                layoutManager2.scrollToPosition(0);
                Unit unit2 = Unit.INSTANCE;
            }
        } catch (Exception unused) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        RecyclerView.Adapter adapter;
        super.onRestart();
        RecyclerView recyclerView = getBinding().f10211L11;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
    }
}
