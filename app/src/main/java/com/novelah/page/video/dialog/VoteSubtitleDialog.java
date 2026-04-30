package com.novelah.page.video.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseActivity;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.key.BusKeyKt;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.VoteCooldownStartReq;
import com.novelah.net.response.SubtitleInfo;
import com.novelah.net.response.VoteSubtitleInfo;
import com.novelah.page.video.VideoActivity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.DialogVoteSubtitleLayoutBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.llL1ii;
import com.novelah.widget.dialog.BaseBottomPopupView;
import com.novelah.widget.dialog.RewardPointDialog;
import com.thinkup.core.common.n.mo;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 42\u00020\u0001:\u00014B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010!\u001a\u00020\"H\u0014J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002J\"\u0010'\u001a\u00020(2\u0006\u0010\u0002\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\b\b\u0001\u0010+\u001a\u00020&H\u0002J\b\u0010,\u001a\u00020&H\u0014J\b\u0010-\u001a\u00020&H\u0014J\b\u0010.\u001a\u00020\"H\u0016J\b\u0010/\u001a\u00020\"H\u0014J\b\u00100\u001a\u00020\"H\u0014J\b\u00101\u001a\u00020\"H\u0002J\u0018\u00102\u001a\u00020\"2\u0006\u00103\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00065"}, d2 = {"Lcom/novelah/page/video/dialog/VoteSubtitleDialog;", "Lcom/novelah/widget/dialog/BaseBottomPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "playletId", "", "playletEpisodesId", "voteSubtitleInfo", "Lcom/novelah/net/response/VoteSubtitleInfo;", "voteInterval", "<init>", "(Landroid/app/Activity;JJLcom/novelah/net/response/VoteSubtitleInfo;J)V", "getContext", "()Landroid/app/Activity;", "getPlayletId", "()J", "setPlayletId", "(J)V", "getPlayletEpisodesId", "setPlayletEpisodesId", "getVoteSubtitleInfo", "()Lcom/novelah/net/response/VoteSubtitleInfo;", "setVoteSubtitleInfo", "(Lcom/novelah/net/response/VoteSubtitleInfo;)V", "getVoteInterval", "setVoteInterval", "binding", "Lcom/novelah/storyon/databinding/DialogVoteSubtitleLayoutBinding;", "isNotShowToday", "", "()Z", "setNotShowToday", "(Z)V", "onCreate", "", "indexToLetters", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "getColoredLocalizedText", "Landroid/text/SpannableString;", "Landroid/content/Context;", "scoreStr", "color", "getMaxHeight", "getImplLayoutId", "dismiss", "onShow", "onDismiss", "voteCooldownStart", "voteSubmit", "subtitleId", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVoteSubtitleDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoteSubtitleDialog.kt\ncom/novelah/page/video/dialog/VoteSubtitleDialog\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,280:1\n10#2,2:281\n10#2,2:283\n10#2,2:285\n10#2,2:287\n243#3,6:289\n*S KotlinDebug\n*F\n+ 1 VoteSubtitleDialog.kt\ncom/novelah/page/video/dialog/VoteSubtitleDialog\n*L\n183#1:281,2\n184#1:283,2\n192#1:285,2\n193#1:287,2\n75#1:289,6\n*E\n"})
public final class VoteSubtitleDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private DialogVoteSubtitleLayoutBinding binding;

    @NotNull
    private final Activity context;
    private boolean isNotShowToday;
    private long playletEpisodesId;
    private long playletId;
    private long voteInterval;

    @NotNull
    private VoteSubtitleInfo voteSubtitleInfo;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t¨\u0006\u000e"}, d2 = {"Lcom/novelah/page/video/dialog/VoteSubtitleDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", "playletId", "", "playletEpisodesId", "voteSubtitleInfo", "Lcom/novelah/net/response/VoteSubtitleInfo;", "voteInterval", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Activity context, long playletId, long playletEpisodesId, @NotNull VoteSubtitleInfo voteSubtitleInfo, long voteInterval) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(voteSubtitleInfo, "voteSubtitleInfo");
            String strILil = llL1ii.ILil();
            MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
            if (Intrinsics.areEqual(strILil, mMKVUtils.getString(SpKeyConstantKt.VOTE_NOT_SHOW_TIME, ""))) {
                VideoActivity.INSTANCE.setShowVoteToday(false);
            } else {
                if (System.currentTimeMillis() - mMKVUtils.getLong(SpKeyConstantKt.VOTE_LAST_SHOW_TIME, 0L) < (voteInterval - 1) * ((long) 1000)) {
                    return;
                }
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
                Boolean bool = Boolean.FALSE;
                c0067IL1Iii.m2537IL(bool).Ilil(bool).m2545lLi1LL(false).m2538IiL(bool).ILil(new VoteSubtitleDialog(context, playletId, playletEpisodesId, voteSubtitleInfo, voteInterval)).show();
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.VoteSubtitleDialog$voteCooldownStart$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.VoteSubtitleDialog$voteCooldownStart$1", f = "VoteSubtitleDialog.kt", i = {}, l = {200}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoteSubtitleDialog.this.new AnonymousClass1(continuation);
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
                    VoteCooldownStartReq voteCooldownStartReq = new VoteCooldownStartReq(VoteSubtitleDialog.this.getPlayletId());
                    this.label = 1;
                    obj = apiService.voteCooldownStart(voteCooldownStartReq, this);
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

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.VoteSubtitleDialog$voteSubmit$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.VoteSubtitleDialog$voteSubmit$1", f = "VoteSubtitleDialog.kt", i = {}, l = {212}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletEpisodesId;
        final /* synthetic */ long $subtitleId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31151(long j, long j2, Continuation<? super C31151> continuation) {
            super(2, continuation);
            this.$subtitleId = j;
            this.$playletEpisodesId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoteSubtitleDialog.this.new C31151(this.$subtitleId, this.$playletEpisodesId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C31151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            RewardPointDialog rewardPointDialog;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                if (VoteSubtitleDialog.this.getContext() instanceof BaseActivity) {
                    ((BaseActivity) VoteSubtitleDialog.this.getContext()).showLoading();
                }
                CoroutineDispatcher io2 = Dispatchers.getIO();
                VoteSubtitleDialog$voteSubmit$1$bean$1 voteSubtitleDialog$voteSubmit$1$bean$1 = new VoteSubtitleDialog$voteSubmit$1$bean$1(VoteSubtitleDialog.this, this.$subtitleId, this.$playletEpisodesId, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, voteSubtitleDialog$voteSubmit$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str = (String) obj;
            if (VoteSubtitleDialog.this.getContext() instanceof BaseActivity) {
                ((BaseActivity) VoteSubtitleDialog.this.getContext()).dismissLoading();
            }
            if (!Intrinsics.areEqual(str, JavaToKotlinNet.ServiceFail)) {
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(VoteSubtitleDialog.this.getContext());
                Activity context = VoteSubtitleDialog.this.getContext();
                if (context != null) {
                    rewardPointDialog = new RewardPointDialog(context, String.valueOf(VoteSubtitleDialog.this.getVoteSubtitleInfo().getReward()));
                } else {
                    rewardPointDialog = null;
                }
                c0067IL1Iii.ILil(rewardPointDialog).show();
                VoteSubtitleDialog.this.dismiss();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_vote_subtitle_layout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteSubtitleDialog(@NotNull Activity context, long j, long j2, @NotNull VoteSubtitleInfo voteSubtitleInfo, long j3) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(voteSubtitleInfo, "voteSubtitleInfo");
        this.context = context;
        this.playletId = j;
        this.playletEpisodesId = j2;
        this.voteSubtitleInfo = voteSubtitleInfo;
        this.voteInterval = j3;
    }

    private final String indexToLetters(int index) {
        StringBuilder sb = new StringBuilder();
        do {
            sb.insert(0, (char) ((index % 26) + 65));
            index = (index / 26) - 1;
        } while (index >= 0);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$5$lambda$2(final VoteSubtitleDialog voteSubtitleDialog, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(SubtitleInfo.class.getModifiers());
        final int i = R$layout.item_vote_subtitle_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(SubtitleInfo.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.video.dialog.VoteSubtitleDialog$onCreate$lambda$5$lambda$2$$inlined$addType$1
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
            setup.getTypePool().put(Reflection.typeOf(SubtitleInfo.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.video.dialog.VoteSubtitleDialog$onCreate$lambda$5$lambda$2$$inlined$addType$2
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
        setup.onBind(new Function1() { // from class: com.novelah.page.video.dialog.lI丨lii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoteSubtitleDialog.onCreate$lambda$5$lambda$2$lambda$1(this.f10043ill, setup, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Unit onCreate$lambda$5$lambda$2$lambda$1(final VoteSubtitleDialog voteSubtitleDialog, final BindingAdapter bindingAdapter, BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        LinearLayout linearLayout = (LinearLayout) onBind.findView(R$id.ll_vote);
        linearLayout.setBackground(ContextCompat.getDrawable(onBind.getContext(), ((SubtitleInfo) objectRef.element).isSelect() ? R$drawable.bg_vote_subtitle_select_yes : R$drawable.bg_vote_subtitle_select_no));
        TextView textView = (TextView) onBind.findView(R$id.tv_vote_num);
        TextView textView2 = (TextView) onBind.findView(R$id.tv_subtitle);
        ((ImageView) onBind.findView(R$id.iv_subtitle_select)).setVisibility(((SubtitleInfo) objectRef.element).isSelect() ? 0 : 4);
        textView.setText(voteSubtitleDialog.indexToLetters(onBind.getModelPosition()) + mo.ono);
        Context context = onBind.getContext();
        boolean zIsSelect = ((SubtitleInfo) objectRef.element).isSelect();
        int i = R$color.color_DDDDDD;
        textView.setTextColor(ContextCompat.getColor(context, zIsSelect ? 2131099854 : 2131099937));
        textView2.setText(((SubtitleInfo) objectRef.element).getSubtitleText());
        Context context2 = onBind.getContext();
        if (((SubtitleInfo) objectRef.element).isSelect()) {
            i = 2131099854;
        }
        textView2.setTextColor(ContextCompat.getColor(context2, i));
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.ll丨L1ii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VoteSubtitleDialog.onCreate$lambda$5$lambda$2$lambda$1$lambda$0(this.f10046ill, objectRef, bindingAdapter, view);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(this.context) * 0.98f);
    }

    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    public final long getVoteInterval() {
        return this.voteInterval;
    }

    @NotNull
    public final VoteSubtitleInfo getVoteSubtitleInfo() {
        return this.voteSubtitleInfo;
    }

    /* JADX INFO: renamed from: isNotShowToday, reason: from getter */
    public final boolean getIsNotShowToday() {
        return this.isNotShowToday;
    }

    public final void setNotShowToday(boolean z) {
        this.isNotShowToday = z;
    }

    public final void setPlayletEpisodesId(long j) {
        this.playletEpisodesId = j;
    }

    public final void setPlayletId(long j) {
        this.playletId = j;
    }

    public final void setVoteInterval(long j) {
        this.voteInterval = j;
    }

    public final void setVoteSubtitleInfo(@NotNull VoteSubtitleInfo voteSubtitleInfo) {
        Intrinsics.checkNotNullParameter(voteSubtitleInfo, "<set-?>");
        this.voteSubtitleInfo = voteSubtitleInfo;
    }

    private final SpannableString getColoredLocalizedText(Context context, String scoreStr, @ColorInt int color) {
        String string = context.getString(R$string.key21_fd, scoreStr);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, scoreStr, 0, false, 6, (Object) null);
        int length = scoreStr.length() + iIndexOf$default;
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new ForegroundColorSpan(color), iIndexOf$default, length, 33);
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onCreate$lambda$5$lambda$2$lambda$1$lambda$0(VoteSubtitleDialog voteSubtitleDialog, Ref.ObjectRef objectRef, BindingAdapter bindingAdapter, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        Iterator<SubtitleInfo> it = voteSubtitleDialog.voteSubtitleInfo.getOptions().iterator();
        while (it.hasNext()) {
            it.next().setSelect(false);
        }
        ((SubtitleInfo) objectRef.element).setSelect(true);
        bindingAdapter.notifyDataSetChanged();
        voteSubtitleDialog.voteSubmit(((SubtitleInfo) objectRef.element).getSubtitleId(), voteSubtitleDialog.playletEpisodesId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5$lambda$4(VoteSubtitleDialog voteSubtitleDialog, DialogVoteSubtitleLayoutBinding dialogVoteSubtitleLayoutBinding, View view) {
        int i;
        String strILil;
        if (AbstractC3169il.m8567IL(view.getId(), 500L)) {
            return;
        }
        boolean z = voteSubtitleDialog.isNotShowToday;
        voteSubtitleDialog.isNotShowToday = !z;
        ImageView imageView = dialogVoteSubtitleLayoutBinding.f11270L11;
        Activity activity = voteSubtitleDialog.context;
        if (!z) {
            i = R$drawable.icon_follow_select_yes;
        } else {
            i = R$drawable.icon_follow_select_all_no;
        }
        imageView.setImageDrawable(ContextCompat.getDrawable(activity, i));
        MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
        if (voteSubtitleDialog.isNotShowToday) {
            strILil = llL1ii.ILil();
        } else {
            strILil = "";
        }
        mMKVUtils.putString(SpKeyConstantKt.VOTE_NOT_SHOW_TIME, strILil);
        VideoActivity.INSTANCE.setShowVoteToday(!voteSubtitleDialog.isNotShowToday);
    }

    private final void voteCooldownStart() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(null), 3, null);
    }

    private final void voteSubmit(long subtitleId, long playletEpisodesId) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C31151(subtitleId, playletEpisodesId, null), 3, null);
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        final DialogVoteSubtitleLayoutBinding dialogVoteSubtitleLayoutBindingBind = DialogVoteSubtitleLayoutBinding.bind(getPopupContentView());
        this.binding = dialogVoteSubtitleLayoutBindingBind;
        if (dialogVoteSubtitleLayoutBindingBind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogVoteSubtitleLayoutBindingBind = null;
        }
        dialogVoteSubtitleLayoutBindingBind.f11273lliiI1.setText(getColoredLocalizedText(this.context, "+ " + this.voteSubtitleInfo.getReward(), ContextCompat.getColor(this.context, R$color.color_FFCA12)));
        RecyclerView recyclerView = dialogVoteSubtitleLayoutBindingBind.f11269IIiI;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null), new Function2() { // from class: com.novelah.page.video.dialog.iIi1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VoteSubtitleDialog.onCreate$lambda$5$lambda$2(this.f10039ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        }).setModels(this.voteSubtitleInfo.getOptions());
        dialogVoteSubtitleLayoutBindingBind.f11274.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.iIlLiL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f10040ill.dismiss();
            }
        });
        dialogVoteSubtitleLayoutBindingBind.f11271LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.I11li1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VoteSubtitleDialog.onCreate$lambda$5$lambda$4(this.f9999ill, dialogVoteSubtitleLayoutBindingBind, view);
            }
        });
    }

    @Override // com.novelah.widget.dialog.BaseBottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        long jCurrentTimeMillis = System.currentTimeMillis();
        VideoActivity.INSTANCE.setVoteLastShowTime(jCurrentTimeMillis);
        MMKVUtils.INSTANCE.putLong(SpKeyConstantKt.VOTE_LAST_SHOW_TIME, Long.valueOf(jCurrentTimeMillis));
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.TASK_DIALOG_SHOW_PAUSE_START_PLAY, Integer.class).I1I(1);
        p2691lIii.IL1Iii.ILil(BusKeyKt.VOTE_DIALOG_STATE, Boolean.class).I1I(Boolean.FALSE);
        voteCooldownStart();
    }

    @Override // com.novelah.widget.dialog.BaseBottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.TASK_DIALOG_SHOW_PAUSE_START_PLAY, Integer.class).I1I(2);
        p2691lIii.IL1Iii.ILil(BusKeyKt.VOTE_DIALOG_STATE, Boolean.class).I1I(Boolean.TRUE);
    }
}
