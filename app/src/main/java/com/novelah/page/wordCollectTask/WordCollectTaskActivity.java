package com.novelah.page.wordCollectTask;

import LlIILI.IL1Iii;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.drake.brv.PageRefreshLayout;
import com.example.mvvm.base.BaseViewModelActivity;
import com.example.mvvm.utils.MainConstant;
import com.novelah.adapter.WordCollectTaskAdapter;
import com.novelah.adapter.WordPackageTaskAdapter;
import com.novelah.key.BusKeyKt;
import com.novelah.net.J2KCallBack;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.CardOverTurnRequest;
import com.novelah.net.request.DescriptionEventReq;
import com.novelah.net.request.GetLackCardNameListReq;
import com.novelah.net.request.SynthesisCardRequest;
import com.novelah.net.response.CountAllTaskCardResp;
import com.novelah.net.response.DescriptionEventResp;
import com.novelah.net.response.GetLackCardNameListResp;
import com.novelah.net.response.QueryHeChengTaskDetailResp;
import com.novelah.net.response.QueryTaskCardListResp;
import com.novelah.net.response.SynthesisCardResp;
import com.novelah.net.response.WordCard;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.wordCollectTask.WordCollectTaskActivity;
import com.novelah.page.wordCollectTask.record.CardRecordActivity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityWordCollectTaskLayoutBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LL1IL;
import com.novelah.widget.dialog.CollectCardExplainDialog;
import com.novelah.widget.dialog.ComposedCardDialog;
import com.novelah.widget.dialog.InviteAndAskCardDialog;
import com.novelah.widget.discretescrollview.DSVOrientation;
import com.novelah.widget.discretescrollview.DiscreteScrollView;
import com.novelah.widget.discretescrollview.transform.IL1Iii;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.q0.b;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p025I.IiL;
import p251l.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 e2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001eB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0006J'\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0014¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\nH\u0014¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\nH\u0014¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\nH\u0014¢\u0006\u0004\b%\u0010\u0006J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020&H\u0014¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0014¢\u0006\u0004\b-\u0010\u0006J)\u00103\u001a\u0004\u0018\u0001022\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u00100\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u0007¢\u0006\u0004\b3\u00104R\u001a\u00105\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010!R\u001a\u00108\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b8\u00106\u001a\u0004\b9\u0010!R\u001a\u0010:\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u0010!R\u001a\u0010<\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b<\u00106\u001a\u0004\b=\u0010!R\u0016\u0010>\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00106R\"\u0010?\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u00106R\u0016\u0010P\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00106R \u0010S\u001a\f\u0012\b\u0012\u00060QR\u00020R0E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010HR\u0018\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010@R\u0014\u0010X\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\bX\u00106R\u0014\u0010Y\u001a\u00020.8\u0002X\u0082D¢\u0006\u0006\n\u0004\bY\u0010@R\u0016\u0010Z\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u00106R\u0014\u0010[\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b[\u00106R\u0016\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010_\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u00106R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006f"}, d2 = {"Lcom/novelah/page/wordCollectTask/WordCollectTaskActivity;", "Lcom/example/mvvm/base/BaseViewModelActivity;", "Lcom/novelah/page/wordCollectTask/WordCollectTaskViewModel;", "Lcom/novelah/storyon/databinding/ActivityWordCollectTaskLayoutBinding;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", b.b0, "oldSel", "", "clickPackListItem", "(II)V", "initObserver", "", "fraction", "c1", "c2", "interpolate", "(FII)I", "compoundCard", "toInviteAskDialog", "showExplainDialog", "Landroid/content/Context;", AdminPermission.CONTEXT, "openAllCard", "(Landroid/content/Context;)V", "", "isAppearanceLightStatusBars", "isJustPaddingBottom", "findBaseView", "(ZZ)V", "getLayoutRes", "()I", "initView", "initData", "onResume", "observe", "Ljava/lang/Class;", "getViewModelClass", "()Ljava/lang/Class;", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "onDestroy", "", "string", "startColor", "endColor", "Landroid/text/SpannableStringBuilder;", "getRadiusGradientSpan", "(Ljava/lang/String;II)Landroid/text/SpannableStringBuilder;", "BT_OPEN_ALL", "I", "getBT_OPEN_ALL", "BT_COMPOUND_CARD", "getBT_COMPOUND_CARD", "BT_GET_CARD", "getBT_GET_CARD", "BT_OK", "getBT_OK", "btType", "taskName", "Ljava/lang/String;", "getTaskName", "()Ljava/lang/String;", "setTaskName", "(Ljava/lang/String;)V", "", "Lcom/novelah/net/response/WordCard;", "cardList", "Ljava/util/List;", "Lcom/novelah/adapter/WordCollectTaskAdapter;", "cardAdapter", "Lcom/novelah/adapter/WordCollectTaskAdapter;", "Landroid/animation/ArgbEvaluator;", "evaluator", "Landroid/animation/ArgbEvaluator;", "currentOverlayColor", "overlayColor", "Lcom/novelah/net/response/CountAllTaskCardResp$CardPackage;", "Lcom/novelah/net/response/CountAllTaskCardResp;", "packList", "Lcom/novelah/adapter/WordPackageTaskAdapter;", "packageTaskAdapter", "Lcom/novelah/adapter/WordPackageTaskAdapter;", "mTaskId", "mCardType", "mCardName", "pageIndex", "pageSize", "", "queryTime", "J", "mCompoundCount", "Lcom/novelah/util/LL1IL;", "mTimeCount", "Lcom/novelah/util/LL1IL;", "flag", "Z", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WordCollectTaskActivity extends BaseViewModelActivity<WordCollectTaskViewModel, ActivityWordCollectTaskLayoutBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private WordCollectTaskAdapter cardAdapter;
    private int currentOverlayColor;

    @Nullable
    private ArgbEvaluator evaluator;
    private final int mCardType;
    private int mCompoundCount;

    @Nullable
    private LL1IL mTimeCount;
    private int overlayColor;

    @Nullable
    private WordPackageTaskAdapter packageTaskAdapter;
    private long queryTime;
    private final int BT_OPEN_ALL = 1;
    private final int BT_COMPOUND_CARD = 2;
    private final int BT_GET_CARD = 3;
    private final int BT_OK = 4;
    private int btType = 2;

    @NotNull
    private String taskName = "";

    @NotNull
    private List<WordCard> cardList = new ArrayList();

    @NotNull
    private List<CountAllTaskCardResp.CardPackage> packList = new ArrayList();

    @NotNull
    private String mTaskId = "";

    @NotNull
    private final String mCardName = "";
    private int pageIndex = 1;
    private final int pageSize = 100;
    private boolean flag = true;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\n"}, d2 = {"Lcom/novelah/page/wordCollectTask/WordCollectTaskActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "getIntent", "Landroid/content/Intent;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        @Nullable
        public final Intent getIntent(@Nullable Context context) {
            return new Intent(context, (Class<?>) WordCollectTaskActivity.class);
        }

        public final void open(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent(context, (Class<?>) WordCollectTaskActivity.class));
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.WordCollectTaskActivity$openAllCard$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/novelah/page/wordCollectTask/WordCollectTaskActivity$openAllCard$1", "Lcom/novelah/net/J2KCallBack;", "backT", "", "any", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C31471 implements J2KCallBack {
        public C31471() {
        }

        @Override // com.novelah.net.J2KCallBack
        public void backT(Object any) {
            if (WordCollectTaskActivity.this.isDestroyed() || WordCollectTaskActivity.this.isFinishing()) {
                return;
            }
            if (any == null) {
                WordCollectTaskActivity.this.dismissLoading();
                return;
            }
            WordCollectTaskAdapter wordCollectTaskAdapter = WordCollectTaskActivity.this.cardAdapter;
            Intrinsics.checkNotNull(wordCollectTaskAdapter);
            int selectPos = wordCollectTaskAdapter.getSelectPos();
            if (selectPos > 0) {
                WordCollectTaskAdapter wordCollectTaskAdapter2 = WordCollectTaskActivity.this.cardAdapter;
                Intrinsics.checkNotNull(wordCollectTaskAdapter2);
                Button button = (Button) wordCollectTaskAdapter2.getViewByPosition(selectPos - 1, R$id.bt_open_all);
                if (button != null) {
                    button.performClick();
                }
            }
            WordCollectTaskAdapter wordCollectTaskAdapter3 = WordCollectTaskActivity.this.cardAdapter;
            Intrinsics.checkNotNull(wordCollectTaskAdapter3);
            Button button2 = (Button) wordCollectTaskAdapter3.getViewByPosition(selectPos, R$id.bt_open_all);
            if (button2 != null) {
                button2.performClick();
            }
            if (selectPos < WordCollectTaskActivity.this.cardList.size() - 1) {
                WordCollectTaskAdapter wordCollectTaskAdapter4 = WordCollectTaskActivity.this.cardAdapter;
                Intrinsics.checkNotNull(wordCollectTaskAdapter4);
                Button button3 = (Button) wordCollectTaskAdapter4.getViewByPosition(selectPos + 1, R$id.bt_open_all);
                if (button3 != null) {
                    button3.performClick();
                }
            }
            Iterator it = WordCollectTaskActivity.this.cardList.iterator();
            while (it.hasNext()) {
                ((WordCard) it.next()).mIsShowBack = true;
            }
            WordCollectTaskActivity.access$getMViewModel(WordCollectTaskActivity.this).countAllTaskCard();
            Handler handler = new Handler();
            final WordCollectTaskActivity wordCollectTaskActivity = WordCollectTaskActivity.this;
            handler.postDelayed(new Runnable() { // from class: com.novelah.page.wordCollectTask.Lil
                @Override // java.lang.Runnable
                public final void run() {
                    WordCollectTaskActivity.C31471.backT$lambda$0(wordCollectTaskActivity);
                }
            }, 1000L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final void backT$lambda$0(WordCollectTaskActivity wordCollectTaskActivity) {
            WordCollectTaskAdapter wordCollectTaskAdapter = wordCollectTaskActivity.cardAdapter;
            Intrinsics.checkNotNull(wordCollectTaskAdapter);
            wordCollectTaskAdapter.notifyDataSetChanged();
            wordCollectTaskActivity.btType = wordCollectTaskActivity.getBT_OK();
            ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10607iILilI.setText(R$string.confirm);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Unit observe$lambda$8$lambda$5(final com.novelah.page.wordCollectTask.WordCollectTaskActivity r9, com.novelah.net.response.QueryHeChengTaskDetailResp r10) {
        /*
            Method dump skipped, instruction units count: 517
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.wordCollectTask.WordCollectTaskActivity.observe$lambda$8$lambda$5(com.novelah.page.wordCollectTask.WordCollectTaskActivity, com.novelah.net.response.QueryHeChengTaskDetailResp):kotlin.Unit");
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void findBaseView(boolean isAppearanceLightStatusBars, boolean isJustPaddingBottom) {
        super.findBaseView(false, isJustPaddingBottom);
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_word_collect_task_layout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void clickPackListItem(int position, int oldSel) {
        if (position < 0 || position >= this.packList.size()) {
            return;
        }
        if (this.packList.get(position).cardType == 1) {
            ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10601I.setVisibility(0);
            if (this.mCompoundCount > 0) {
                ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10605LlLiLL.setVisibility(0);
            }
        } else {
            ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10605LlLiLL.setVisibility(8);
            ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10601I.setVisibility(8);
        }
        WordPackageTaskAdapter wordPackageTaskAdapter = this.packageTaskAdapter;
        Intrinsics.checkNotNull(wordPackageTaskAdapter);
        wordPackageTaskAdapter.setSelectPos(position);
        WordPackageTaskAdapter wordPackageTaskAdapter2 = this.packageTaskAdapter;
        Intrinsics.checkNotNull(wordPackageTaskAdapter2);
        wordPackageTaskAdapter2.notifyItemChanged(oldSel);
        WordPackageTaskAdapter wordPackageTaskAdapter3 = this.packageTaskAdapter;
        Intrinsics.checkNotNull(wordPackageTaskAdapter3);
        wordPackageTaskAdapter3.notifyItemChanged(position);
        CountAllTaskCardResp.CardPackage cardPackage = this.packList.get(position);
        this.pageIndex = 1;
        this.queryTime = 0L;
        getMViewModel().queryTaskCardList(this.mTaskId, cardPackage.cardType, cardPackage.cardName, this.pageIndex, this.pageSize, this.queryTime);
    }

    private final void compoundCard() {
        String str = this.mTaskId;
        if (str == null || str.length() == 0) {
            return;
        }
        showLoading();
        JavaToKotlinNet.INSTANCE.synthesisCard(new SynthesisCardRequest(this.mTaskId), new J2KCallBackWithT<SynthesisCardResp>() { // from class: com.novelah.page.wordCollectTask.WordCollectTaskActivity.compoundCard.1
            @Override // com.novelah.net.J2KCallBackWithT
            public void backT(SynthesisCardResp any) {
                if (WordCollectTaskActivity.this.isDestroyed() || WordCollectTaskActivity.this.isFinishing()) {
                    return;
                }
                WordCollectTaskActivity.this.dismissLoading();
                if (any != null) {
                    WordCollectTaskActivity wordCollectTaskActivity = WordCollectTaskActivity.this;
                    if (Intrinsics.areEqual("success", any.type)) {
                        WordCollectTaskActivity.access$getMViewModel(wordCollectTaskActivity).countAllTaskCard();
                        new IL1Iii.C0067IL1Iii(wordCollectTaskActivity).ILil(new ComposedCardDialog(wordCollectTaskActivity, any)).show();
                    } else {
                        IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(wordCollectTaskActivity);
                        Boolean bool = Boolean.TRUE;
                        c0067IL1Iii.Ilil(bool).m2545lLi1LL(false).m2538IiL(bool).ILil(new InviteAndAskCardDialog(wordCollectTaskActivity, InviteAndAskCardDialog.SHOW_TYPE.Ask, wordCollectTaskActivity.mTaskId)).show();
                    }
                }
            }
        });
    }

    private final void initObserver() {
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.OPEN_ONE_CARD).mo15763IL(this, new Observer() { // from class: com.novelah.page.wordCollectTask.IL1Iii
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WordCollectTaskActivity.initObserver$lambda$9(this.f28207IL1Iii, obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii("ComposedCardDialogDismiss").mo15763IL(this, new Observer() { // from class: com.novelah.page.wordCollectTask.l丨Li1LL
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WordCollectTaskActivity.initObserver$lambda$10(this.f28213IL1Iii, obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.PRESENT_CARD).mo15763IL(this, new Observer() { // from class: com.novelah.page.wordCollectTask.iI丨LLL1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WordCollectTaskActivity.initObserver$lambda$11(this.f28212IL1Iii, obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii("CardAnimationRunning").mo15763IL(this, new Observer() { // from class: com.novelah.page.wordCollectTask.I丨iL
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WordCollectTaskActivity.initObserver$lambda$12(this.f28210IL1Iii, obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii("CardAnimationFinish").mo15763IL(this, new Observer() { // from class: com.novelah.page.wordCollectTask.L丨1丨1丨I
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WordCollectTaskActivity.initObserver$lambda$13(this.f28211IL1Iii, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initObserver$lambda$10(WordCollectTaskActivity wordCollectTaskActivity, Object obj) {
        if (obj == null || !(obj instanceof Integer)) {
            return;
        }
        if (((Integer) obj).intValue() == 1) {
            ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10598I1L11L.scrollToPosition(1);
            WordPackageTaskAdapter wordPackageTaskAdapter = wordCollectTaskActivity.packageTaskAdapter;
            Intrinsics.checkNotNull(wordPackageTaskAdapter);
            wordCollectTaskActivity.clickPackListItem(1, wordPackageTaskAdapter.getSelectPos());
            return;
        }
        WordPackageTaskAdapter wordPackageTaskAdapter2 = wordCollectTaskActivity.packageTaskAdapter;
        Intrinsics.checkNotNull(wordPackageTaskAdapter2);
        int selectPos = wordPackageTaskAdapter2.getSelectPos();
        WordPackageTaskAdapter wordPackageTaskAdapter3 = wordCollectTaskActivity.packageTaskAdapter;
        Intrinsics.checkNotNull(wordPackageTaskAdapter3);
        wordPackageTaskAdapter3.setSelectPos(selectPos);
        WordPackageTaskAdapter wordPackageTaskAdapter4 = wordCollectTaskActivity.packageTaskAdapter;
        Intrinsics.checkNotNull(wordPackageTaskAdapter4);
        wordPackageTaskAdapter4.notifyItemChanged(selectPos);
        CountAllTaskCardResp.CardPackage cardPackage = wordCollectTaskActivity.packList.get(selectPos);
        wordCollectTaskActivity.pageIndex = 1;
        wordCollectTaskActivity.queryTime = 0L;
        wordCollectTaskActivity.getMViewModel().queryTaskCardList(wordCollectTaskActivity.mTaskId, cardPackage.cardType, cardPackage.cardName, wordCollectTaskActivity.pageIndex, wordCollectTaskActivity.pageSize, wordCollectTaskActivity.queryTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initObserver$lambda$11(WordCollectTaskActivity wordCollectTaskActivity, Object o) {
        Intrinsics.checkNotNullParameter(o, "o");
        if (o instanceof WordCard) {
            WordCard wordCard = (WordCard) o;
            if (wordCollectTaskActivity.cardList.size() > 0) {
                if (!wordCollectTaskActivity.cardList.contains(wordCard)) {
                    List<CountAllTaskCardResp.CardPackage> list = wordCollectTaskActivity.packList;
                    WordPackageTaskAdapter wordPackageTaskAdapter = wordCollectTaskActivity.packageTaskAdapter;
                    Intrinsics.checkNotNull(wordPackageTaskAdapter);
                    CountAllTaskCardResp.CardPackage cardPackage = list.get(wordPackageTaskAdapter.getSelectPos());
                    wordCollectTaskActivity.pageIndex = 1;
                    wordCollectTaskActivity.queryTime = 0L;
                    wordCollectTaskActivity.getMViewModel().queryTaskCardList(wordCollectTaskActivity.mTaskId, cardPackage.cardType, cardPackage.cardName, wordCollectTaskActivity.pageIndex, wordCollectTaskActivity.pageSize, wordCollectTaskActivity.queryTime);
                    return;
                }
                wordCollectTaskActivity.cardList.remove(wordCard);
                if (wordCollectTaskActivity.cardList.size() == 0) {
                    int i = wordCard.cardType;
                    if (i == 0) {
                        wordCollectTaskActivity.cardList.add(new WordCard(-1));
                        wordCollectTaskActivity.btType = wordCollectTaskActivity.BT_GET_CARD;
                        ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10607iILilI.setText(R$string.get_cards);
                    } else if (i == 1) {
                        wordCollectTaskActivity.cardList.add(new WordCard(-2, wordCollectTaskActivity.taskName));
                        wordCollectTaskActivity.btType = wordCollectTaskActivity.BT_COMPOUND_CARD;
                        ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10607iILilI.setText(wordCollectTaskActivity.getString(R$string.compound) + wordCollectTaskActivity.taskName);
                    } else if (i == 2) {
                        wordCollectTaskActivity.cardList.add(new WordCard(-3, wordCard.cardName));
                        wordCollectTaskActivity.btType = wordCollectTaskActivity.BT_GET_CARD;
                        ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10607iILilI.setText(R$string.get_cards);
                    }
                }
                WordCollectTaskAdapter wordCollectTaskAdapter = wordCollectTaskActivity.cardAdapter;
                Intrinsics.checkNotNull(wordCollectTaskAdapter);
                wordCollectTaskAdapter.notifyDataSetChanged();
                wordCollectTaskActivity.getMViewModel().countAllTaskCard();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserver$lambda$9(WordCollectTaskActivity wordCollectTaskActivity, Object obj) {
        if (obj == null || !(obj instanceof WordCard)) {
            return;
        }
        WordCard wordCard = (WordCard) obj;
        if (!TextUtils.isEmpty(wordCard.cardName) && wordCollectTaskActivity.packList.size() > 0) {
            int size = wordCollectTaskActivity.packList.size();
            for (int i = 0; i < size; i++) {
                if (wordCollectTaskActivity.packList.get(i).cardType == 0) {
                    wordCollectTaskActivity.packList.get(i).count--;
                    if (wordCollectTaskActivity.packList.get(i).count < 0) {
                        wordCollectTaskActivity.packList.get(i).count = 0;
                    }
                    WordPackageTaskAdapter wordPackageTaskAdapter = wordCollectTaskActivity.packageTaskAdapter;
                    Intrinsics.checkNotNull(wordPackageTaskAdapter);
                    wordPackageTaskAdapter.notifyItemChanged(0);
                    if (!TextUtils.isEmpty(wordCard.cardCode)) {
                        WordPackageTaskAdapter wordPackageTaskAdapter2 = wordCollectTaskActivity.packageTaskAdapter;
                        Intrinsics.checkNotNull(wordPackageTaskAdapter2);
                        if (wordPackageTaskAdapter2.getSelectPos() == 0) {
                            int size2 = wordCollectTaskActivity.cardList.size();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= size2) {
                                    break;
                                }
                                if (!TextUtils.isEmpty(wordCollectTaskActivity.cardList.get(i2).cardCode) && wordCollectTaskActivity.cardList.get(i2).cardCode.equals(wordCard.cardCode)) {
                                    wordCollectTaskActivity.cardList.get(i2).mIsShowBack = true;
                                    WordCollectTaskAdapter wordCollectTaskAdapter = wordCollectTaskActivity.cardAdapter;
                                    Intrinsics.checkNotNull(wordCollectTaskAdapter);
                                    wordCollectTaskAdapter.notifyDataSetChanged();
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                } else if (!TextUtils.isEmpty(wordCollectTaskActivity.packList.get(i).cardName) && wordCollectTaskActivity.packList.get(i).cardName.equals(wordCard.cardName)) {
                    wordCollectTaskActivity.packList.get(i).count++;
                    if (TextUtils.isEmpty(wordCollectTaskActivity.packList.get(i).itemImage) && !TextUtils.isEmpty(wordCard.itemImage)) {
                        wordCollectTaskActivity.packList.get(i).itemImage = wordCard.itemImage;
                    }
                    WordPackageTaskAdapter wordPackageTaskAdapter3 = wordCollectTaskActivity.packageTaskAdapter;
                    Intrinsics.checkNotNull(wordPackageTaskAdapter3);
                    wordPackageTaskAdapter3.notifyItemChanged(i);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$0(WordCollectTaskActivity wordCollectTaskActivity, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        wordCollectTaskActivity.getMViewModel().queryHeChengTaskDetail();
        wordCollectTaskActivity.getMViewModel().countAllTaskCard();
        WordPackageTaskAdapter wordPackageTaskAdapter = wordCollectTaskActivity.packageTaskAdapter;
        if (wordPackageTaskAdapter != null) {
            Intrinsics.checkNotNull(wordPackageTaskAdapter);
            int selectPos = wordPackageTaskAdapter.getSelectPos();
            if (wordCollectTaskActivity.packList.size() > selectPos) {
                CountAllTaskCardResp.CardPackage cardPackage = wordCollectTaskActivity.packList.get(selectPos);
                wordCollectTaskActivity.pageIndex = 1;
                wordCollectTaskActivity.queryTime = 0L;
                if (wordCollectTaskActivity.getMViewModel() != null) {
                    wordCollectTaskActivity.getMViewModel().queryTaskCardList(wordCollectTaskActivity.mTaskId, cardPackage.cardType, cardPackage.cardName, wordCollectTaskActivity.pageIndex, wordCollectTaskActivity.pageSize, wordCollectTaskActivity.queryTime);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(WordCollectTaskActivity wordCollectTaskActivity, WordCollectTaskAdapter.CardViewHolder cardViewHolder, int i) {
        WordCollectTaskAdapter wordCollectTaskAdapter = wordCollectTaskActivity.cardAdapter;
        if (wordCollectTaskAdapter != null) {
            Intrinsics.checkNotNull(wordCollectTaskAdapter);
            wordCollectTaskAdapter.setSelectPos(i);
        }
        if (cardViewHolder != null) {
            cardViewHolder.setOverlayColor(wordCollectTaskActivity.currentOverlayColor);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(WordCollectTaskActivity wordCollectTaskActivity, float f, int i, int i2, WordCollectTaskAdapter.CardViewHolder cardViewHolder, WordCollectTaskAdapter.CardViewHolder cardViewHolder2) {
        if (cardViewHolder == null || cardViewHolder2 == null) {
            return;
        }
        float fAbs = Math.abs(f);
        cardViewHolder.setOverlayColor(wordCollectTaskActivity.interpolate(fAbs, wordCollectTaskActivity.currentOverlayColor, wordCollectTaskActivity.overlayColor));
        cardViewHolder2.setOverlayColor(wordCollectTaskActivity.interpolate(fAbs, wordCollectTaskActivity.overlayColor, wordCollectTaskActivity.currentOverlayColor));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(WordCollectTaskActivity wordCollectTaskActivity, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        WordPackageTaskAdapter wordPackageTaskAdapter = wordCollectTaskActivity.packageTaskAdapter;
        Intrinsics.checkNotNull(wordPackageTaskAdapter);
        int selectPos = wordPackageTaskAdapter.getSelectPos();
        if (selectPos == i) {
            return;
        }
        wordCollectTaskActivity.clickPackListItem(i, selectPos);
    }

    private final int interpolate(float fraction, int c1, int c2) {
        ArgbEvaluator argbEvaluator = this.evaluator;
        Intrinsics.checkNotNull(argbEvaluator);
        Object objEvaluate = argbEvaluator.evaluate(fraction, Integer.valueOf(c1), Integer.valueOf(c2));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objEvaluate).intValue();
    }

    private final void showExplainDialog() {
        String str = this.mTaskId;
        if (str == null || str.length() == 0 || !this.flag) {
            return;
        }
        this.flag = false;
        JavaToKotlinNet.INSTANCE.descriptionEvent(new DescriptionEventReq(this.mTaskId), new J2KCallBackWithT<DescriptionEventResp>() { // from class: com.novelah.page.wordCollectTask.WordCollectTaskActivity.showExplainDialog.1
            @Override // com.novelah.net.J2KCallBackWithT
            public void backT(DescriptionEventResp any) {
                WordCollectTaskActivity.this.flag = true;
                if (any == null || WordCollectTaskActivity.this.isDestroyed() || WordCollectTaskActivity.this.isFinishing() || TextUtils.isEmpty(any.textContent)) {
                    return;
                }
                new IL1Iii.C0067IL1Iii(WordCollectTaskActivity.this).Ilil(Boolean.FALSE).m2545lLi1LL(false).m2538IiL(Boolean.TRUE).ILil(new CollectCardExplainDialog(WordCollectTaskActivity.this, any.textContent)).show();
            }
        });
    }

    private final void toInviteAskDialog() {
        if (TextUtils.isEmpty(this.mTaskId)) {
            return;
        }
        showLoading();
        JavaToKotlinNet.INSTANCE.getLackCardNameList(new GetLackCardNameListReq(this.mTaskId), new J2KCallBackWithT<GetLackCardNameListResp>() { // from class: com.novelah.page.wordCollectTask.WordCollectTaskActivity.toInviteAskDialog.1
            @Override // com.novelah.net.J2KCallBackWithT
            public void backT(GetLackCardNameListResp any) {
                WordCollectTaskActivity.this.dismissLoading();
                if (any == null) {
                    return;
                }
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(WordCollectTaskActivity.this);
                Boolean bool = Boolean.TRUE;
                c0067IL1Iii.Ilil(bool).m2545lLi1LL(false).m2538IiL(bool).ILil(new InviteAndAskCardDialog(WordCollectTaskActivity.this, InviteAndAskCardDialog.SHOW_TYPE.Invite, any.getLackCardNameList().isEmpty(), WordCollectTaskActivity.this.mTaskId)).show();
            }
        });
    }

    public final int getBT_COMPOUND_CARD() {
        return this.BT_COMPOUND_CARD;
    }

    public final int getBT_GET_CARD() {
        return this.BT_GET_CARD;
    }

    public final int getBT_OK() {
        return this.BT_OK;
    }

    public final int getBT_OPEN_ALL() {
        return this.BT_OPEN_ALL;
    }

    @Nullable
    public final SpannableStringBuilder getRadiusGradientSpan(@Nullable String string, int startColor, int endColor) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.setSpan(new lLi1LL(startColor, endColor), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @NotNull
    public final String getTaskName() {
        return this.taskName;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<WordCollectTaskViewModel> getViewModelClass() {
        return WordCollectTaskViewModel.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        this.evaluator = new ArgbEvaluator();
        this.currentOverlayColor = ContextCompat.getColor(this, R$color.galleryCurrentItemOverlay);
        this.overlayColor = ContextCompat.getColor(this, R$color.galleryItemOverlay);
        this.cardAdapter = new WordCollectTaskAdapter(this, this.cardList);
        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10610ill.setOrientation(DSVOrientation.HORIZONTAL);
        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10610ill.setAdapter(this.cardAdapter);
        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10610ill.setItemTransitionTimeMillis(150);
        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10610ill.setItemTransformer(new IL1Iii.C0679IL1Iii().ILil(0.7f).IL1Iii());
        this.packageTaskAdapter = new WordPackageTaskAdapter(this.packList);
        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10598I1L11L.setLayoutManager(new LinearLayoutManager(this, 0, false));
        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10598I1L11L.setAdapter(this.packageTaskAdapter);
        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10606iI1iI.onRefresh(new Function1() { // from class: com.novelah.page.wordCollectTask.lIi丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WordCollectTaskActivity.initView$lambda$0(this.f10113ill, (PageRefreshLayout) obj);
            }
        });
        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10614.setOnClickListener(this);
        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10602L11.setOnClickListener(this);
        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10608iiIIi11.setOnClickListener(this);
        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10607iILilI.setOnClickListener(this);
        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10604LlIl.setOnClickListener(this);
        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10610ill.addOnItemChangedListener(new DiscreteScrollView.ILil() { // from class: com.novelah.page.wordCollectTask.IL丨丨l
            @Override // com.novelah.widget.discretescrollview.DiscreteScrollView.ILil
            public final void IL1Iii(RecyclerView.ViewHolder viewHolder, int i) {
                WordCollectTaskActivity.initView$lambda$1(this.f28209IL1Iii, (WordCollectTaskAdapter.CardViewHolder) viewHolder, i);
            }
        });
        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10610ill.ILL(new DiscreteScrollView.I1I() { // from class: com.novelah.page.wordCollectTask.ILil
            @Override // com.novelah.widget.discretescrollview.DiscreteScrollView.I1I
            public final void IL1Iii(float f, int i, int i2, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
                WordCollectTaskActivity.initView$lambda$2(this.f28208IL1Iii, f, i, i2, (WordCollectTaskAdapter.CardViewHolder) viewHolder, (WordCollectTaskAdapter.CardViewHolder) viewHolder2);
            }
        });
        WordPackageTaskAdapter wordPackageTaskAdapter = this.packageTaskAdapter;
        Intrinsics.checkNotNull(wordPackageTaskAdapter);
        wordPackageTaskAdapter.setOnItemClickListener(new IiL() { // from class: com.novelah.page.wordCollectTask.I1I
            @Override // p025I.IiL
            public final void IL1Iii(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                WordCollectTaskActivity.initView$lambda$3(this.f28206IL1Iii, baseQuickAdapter, view, i);
            }
        });
        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f28410i1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.wordCollectTask.I丨L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordCollectTaskActivity.initView$lambda$4(this.f10110ill, view);
            }
        });
    }

    public final void setTaskName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.taskName = str;
    }

    public static final /* synthetic */ WordCollectTaskViewModel access$getMViewModel(WordCollectTaskActivity wordCollectTaskActivity) {
        return wordCollectTaskActivity.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initObserver$lambda$12(WordCollectTaskActivity wordCollectTaskActivity, Object obj) {
        if (((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10612li11 != null) {
            ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10612li11.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initObserver$lambda$13(WordCollectTaskActivity wordCollectTaskActivity, Object obj) {
        if (((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10612li11 != null) {
            ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10612li11.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(WordCollectTaskActivity wordCollectTaskActivity, View view) {
        if (wordCollectTaskActivity.getMViewModel().getVmQueryHeChengTaskDetailResp().getValue() != null) {
            QueryHeChengTaskDetailResp value = wordCollectTaskActivity.getMViewModel().getVmQueryHeChengTaskDetailResp().getValue();
            Intrinsics.checkNotNull(value);
            if (value.isShowRankingList()) {
                H5Activity.Companion companion = H5Activity.INSTANCE;
                String strILil = AbstractC0675.ILil(MainConstant.LEADERBOARD_PAGE);
                QueryHeChengTaskDetailResp value2 = wordCollectTaskActivity.getMViewModel().getVmQueryHeChengTaskDetailResp().getValue();
                Intrinsics.checkNotNull(value2);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(wordCollectTaskActivity, companion.getIntent(wordCollectTaskActivity, strILil + "taskid=" + value2.getTaskId() + "&"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$8$lambda$6(WordCollectTaskActivity wordCollectTaskActivity, CountAllTaskCardResp countAllTaskCardResp) {
        String string;
        wordCollectTaskActivity.dismissLoading();
        if (countAllTaskCardResp != null) {
            List<CountAllTaskCardResp.CardPackage> list = countAllTaskCardResp.list;
            if (list != null && list.size() > 0) {
                wordCollectTaskActivity.packList.clear();
                List<CountAllTaskCardResp.CardPackage> list2 = wordCollectTaskActivity.packList;
                List<CountAllTaskCardResp.CardPackage> list3 = countAllTaskCardResp.list;
                Intrinsics.checkNotNullExpressionValue(list3, "list");
                list2.addAll(list3);
                WordPackageTaskAdapter wordPackageTaskAdapter = wordCollectTaskActivity.packageTaskAdapter;
                Intrinsics.checkNotNull(wordPackageTaskAdapter);
                wordPackageTaskAdapter.notifyDataSetChanged();
                Iterator<CountAllTaskCardResp.CardPackage> it = countAllTaskCardResp.list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    CountAllTaskCardResp.CardPackage next = it.next();
                    if (next.cardType == 1) {
                        int i = next.count;
                        wordCollectTaskActivity.mCompoundCount = i;
                        if (i > 0) {
                            WordPackageTaskAdapter wordPackageTaskAdapter2 = wordCollectTaskActivity.packageTaskAdapter;
                            Intrinsics.checkNotNull(wordPackageTaskAdapter2);
                            if (wordPackageTaskAdapter2.getSelectPos() == wordCollectTaskActivity.packList.indexOf(next)) {
                                ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10605LlLiLL.setVisibility(0);
                            }
                        }
                        try {
                            string = NumberFormat.getInstance().format(Integer.valueOf(next.count));
                            Intrinsics.checkNotNull(string);
                        } catch (Exception unused) {
                            int i2 = next.count;
                            StringBuilder sb = new StringBuilder();
                            sb.append(i2);
                            string = sb.toString();
                        }
                        ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10605LlLiLL.setText(wordCollectTaskActivity.getString(R$string.already_have_compound_card) + string);
                    }
                }
            } else if (wordCollectTaskActivity.packList.size() <= 0) {
                wordCollectTaskActivity.finish();
            }
        } else if (wordCollectTaskActivity.packList.isEmpty()) {
            wordCollectTaskActivity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$8$lambda$7(WordCollectTaskActivity wordCollectTaskActivity, QueryTaskCardListResp queryTaskCardListResp) {
        wordCollectTaskActivity.dismissLoading();
        if (queryTaskCardListResp != null) {
            if (wordCollectTaskActivity.pageIndex == 1) {
                ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10610ill.scrollToPosition(0);
                wordCollectTaskActivity.cardList.clear();
            }
            if (queryTaskCardListResp.getList() != null && queryTaskCardListResp.getList().size() > 0) {
                wordCollectTaskActivity.cardList.addAll(queryTaskCardListResp.getList());
            }
            if (wordCollectTaskActivity.cardList.size() == 0) {
                int cardType = queryTaskCardListResp.getCardType();
                if (cardType != 0) {
                    if (cardType != 1) {
                        if (cardType == 2) {
                            wordCollectTaskActivity.cardList.add(new WordCard(-3, queryTaskCardListResp.getCardName()));
                            wordCollectTaskActivity.btType = wordCollectTaskActivity.BT_GET_CARD;
                            ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10607iILilI.setText(R$string.get_cards);
                        }
                    } else {
                        wordCollectTaskActivity.cardList.add(new WordCard(-2, wordCollectTaskActivity.taskName));
                        wordCollectTaskActivity.btType = wordCollectTaskActivity.BT_COMPOUND_CARD;
                        ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10607iILilI.setText(wordCollectTaskActivity.getString(R$string.compound) + wordCollectTaskActivity.taskName);
                    }
                } else {
                    wordCollectTaskActivity.cardList.add(new WordCard(-1));
                    wordCollectTaskActivity.btType = wordCollectTaskActivity.BT_GET_CARD;
                    ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10607iILilI.setText(R$string.get_cards);
                }
            } else {
                int cardType2 = queryTaskCardListResp.getCardType();
                if (cardType2 != 0) {
                    if (cardType2 != 1) {
                        if (cardType2 == 2) {
                            wordCollectTaskActivity.btType = wordCollectTaskActivity.BT_COMPOUND_CARD;
                            ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10607iILilI.setText(wordCollectTaskActivity.getString(R$string.compound) + wordCollectTaskActivity.taskName);
                        }
                    } else {
                        wordCollectTaskActivity.btType = wordCollectTaskActivity.BT_COMPOUND_CARD;
                        ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10607iILilI.setText(wordCollectTaskActivity.getString(R$string.compound) + wordCollectTaskActivity.taskName);
                    }
                } else {
                    wordCollectTaskActivity.btType = wordCollectTaskActivity.BT_OPEN_ALL;
                    ((ActivityWordCollectTaskLayoutBinding) wordCollectTaskActivity.getBinding()).f10607iILilI.setText(R$string.open_all_cards);
                }
            }
            WordCollectTaskAdapter wordCollectTaskAdapter = wordCollectTaskActivity.cardAdapter;
            Intrinsics.checkNotNull(wordCollectTaskAdapter);
            wordCollectTaskAdapter.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    private final void openAllCard(Context context) {
        showLoading();
        JavaToKotlinNet.INSTANCE.cardOverTurn(new CardOverTurnRequest(this.mTaskId, CardOverTurnRequest.MULTIPLE, null), new C31471());
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        getMViewModel().queryHeChengTaskDetail();
        getMViewModel().queryTaskCardList(this.mTaskId, this.mCardType, this.mCardName, this.pageIndex, this.pageSize, this.queryTime);
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        WordCollectTaskViewModel mViewModel = getMViewModel();
        mViewModel.getVmQueryHeChengTaskDetailResp().observe(this, new WordCollectTaskActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.wordCollectTask.丨il
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WordCollectTaskActivity.observe$lambda$8$lambda$5(this.f10138ill, (QueryHeChengTaskDetailResp) obj);
            }
        }));
        mViewModel.getVmCountAllTaskCardResp().observe(this, new WordCollectTaskActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.wordCollectTask.ILL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WordCollectTaskActivity.observe$lambda$8$lambda$6(this.f10109ill, (CountAllTaskCardResp) obj);
            }
        }));
        mViewModel.getVmQueryTaskCardListResp().observe(this, new WordCollectTaskActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.wordCollectTask.Ll丨1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WordCollectTaskActivity.observe$lambda$8$lambda$7(this.f10112ill, (QueryTaskCardListResp) obj);
            }
        }));
        initObserver();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        Intrinsics.checkNotNull(v);
        if (AbstractC3169il.I1I(v.getId())) {
            return;
        }
        switch (v.getId()) {
            case R$id.iv_back /* 2131362466 */:
                finish();
                break;
            case R$id.iv_card_record /* 2131362479 */:
                String str = this.mTaskId;
                if (str != null && str.length() != 0) {
                    CardRecordActivity.m8430lIiI(this, this.mTaskId);
                    break;
                }
                break;
            case R$id.iv_help /* 2131362539 */:
                showExplainDialog();
                break;
            case R$id.tv_get_now /* 2131364520 */:
                toInviteAskDialog();
                break;
            case R$id.tv_open_all_card /* 2131364649 */:
                int i = this.btType;
                if (i == this.BT_GET_CARD) {
                    WordPackageTaskAdapter wordPackageTaskAdapter = this.packageTaskAdapter;
                    Intrinsics.checkNotNull(wordPackageTaskAdapter);
                    if (wordPackageTaskAdapter.getSelectPos() == 0) {
                        toInviteAskDialog();
                        break;
                    } else {
                        WordPackageTaskAdapter wordPackageTaskAdapter2 = this.packageTaskAdapter;
                        Intrinsics.checkNotNull(wordPackageTaskAdapter2);
                        if (wordPackageTaskAdapter2.getSelectPos() < this.packList.size()) {
                            List<CountAllTaskCardResp.CardPackage> list = this.packList;
                            WordPackageTaskAdapter wordPackageTaskAdapter3 = this.packageTaskAdapter;
                            Intrinsics.checkNotNull(wordPackageTaskAdapter3);
                            if (!TextUtils.isEmpty(list.get(wordPackageTaskAdapter3.getSelectPos()).cardName) && !TextUtils.isEmpty(this.mTaskId)) {
                                showLoading();
                                JavaToKotlinNet.INSTANCE.getLackCardNameList(new GetLackCardNameListReq(this.mTaskId), new J2KCallBackWithT<GetLackCardNameListResp>() { // from class: com.novelah.page.wordCollectTask.WordCollectTaskActivity.onClick.1
                                    @Override // com.novelah.net.J2KCallBackWithT
                                    public void backT(GetLackCardNameListResp any) {
                                        WordCollectTaskActivity.this.dismissLoading();
                                        if (any == null) {
                                            return;
                                        }
                                        WordCollectTaskActivity wordCollectTaskActivity = WordCollectTaskActivity.this;
                                        InviteAndAskCardDialog.SHOW_TYPE show_type = InviteAndAskCardDialog.SHOW_TYPE.Ask;
                                        List list2 = wordCollectTaskActivity.packList;
                                        WordPackageTaskAdapter wordPackageTaskAdapter4 = WordCollectTaskActivity.this.packageTaskAdapter;
                                        Intrinsics.checkNotNull(wordPackageTaskAdapter4);
                                        InviteAndAskCardDialog inviteAndAskCardDialog = new InviteAndAskCardDialog(wordCollectTaskActivity, show_type, ((CountAllTaskCardResp.CardPackage) list2.get(wordPackageTaskAdapter4.getSelectPos())).cardName, WordCollectTaskActivity.this.mTaskId);
                                        IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(WordCollectTaskActivity.this);
                                        Boolean bool = Boolean.TRUE;
                                        c0067IL1Iii.Ilil(bool).m2545lLi1LL(false).m2538IiL(bool).ILil(inviteAndAskCardDialog).show();
                                    }
                                });
                            }
                            break;
                        }
                    }
                } else {
                    if (i == this.BT_COMPOUND_CARD) {
                        compoundCard();
                    } else if (i == this.BT_OPEN_ALL) {
                        if (!this.cardList.isEmpty()) {
                            openAllCard(this);
                        }
                    } else if (i == this.BT_OK) {
                        int size = this.cardList.size();
                        WordCollectTaskAdapter wordCollectTaskAdapter = this.cardAdapter;
                        Intrinsics.checkNotNull(wordCollectTaskAdapter);
                        int i2 = 0;
                        if (size > wordCollectTaskAdapter.getSelectPos() && !this.packList.isEmpty()) {
                            List<WordCard> list2 = this.cardList;
                            WordCollectTaskAdapter wordCollectTaskAdapter2 = this.cardAdapter;
                            Intrinsics.checkNotNull(wordCollectTaskAdapter2);
                            WordCard wordCard = list2.get(wordCollectTaskAdapter2.getSelectPos());
                            if (!TextUtils.isEmpty(wordCard.cardName)) {
                                int size2 = this.packList.size();
                                int i3 = 0;
                                while (true) {
                                    if (i3 < size2) {
                                        if (!TextUtils.isEmpty(this.packList.get(i3).cardName) && wordCard.cardName.equals(this.packList.get(i3).cardName)) {
                                            i2 = i3;
                                        } else {
                                            i3++;
                                        }
                                    }
                                }
                            }
                        }
                        WordPackageTaskAdapter wordPackageTaskAdapter4 = this.packageTaskAdapter;
                        Intrinsics.checkNotNull(wordPackageTaskAdapter4);
                        int selectPos = wordPackageTaskAdapter4.getSelectPos();
                        ((ActivityWordCollectTaskLayoutBinding) getBinding()).f10598I1L11L.scrollToPosition(i2);
                        clickPackListItem(i2, selectPos);
                    }
                    break;
                }
                break;
        }
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        LL1IL ll1il = this.mTimeCount;
        if (ll1il != null) {
            ll1il.onFinish();
        }
        this.mTimeCount = null;
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getMViewModel().countAllTaskCard();
    }
}
