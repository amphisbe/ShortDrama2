package com.novelah.widget.dialog;

import android.content.Context;
import com.example.mvvm.bus.Bus;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.ReceiveEarnPointRewardResp;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.widget.dialog.RepeatEarnPointAdRewardDialog$1$playSuccess$1", f = "RepeatEarnPointAdRewardPointDialog.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nRepeatEarnPointAdRewardPointDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatEarnPointAdRewardPointDialog.kt\ncom/novelah/widget/dialog/RepeatEarnPointAdRewardDialog$1$playSuccess$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,190:1\n10#2,2:191\n10#2,2:193\n10#2,2:195\n*S KotlinDebug\n*F\n+ 1 RepeatEarnPointAdRewardPointDialog.kt\ncom/novelah/widget/dialog/RepeatEarnPointAdRewardDialog$1$playSuccess$1\n*L\n55#1:191,2\n65#1:193,2\n67#1:195,2\n*E\n"})
public final class RepeatEarnPointAdRewardDialog$1$playSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WeakReference<RepeatEarnPointAdRewardDialog> $dialogRef;
    final /* synthetic */ Context $mContext;
    int label;
    final /* synthetic */ RepeatEarnPointAdRewardDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatEarnPointAdRewardDialog$1$playSuccess$1(WeakReference<RepeatEarnPointAdRewardDialog> weakReference, RepeatEarnPointAdRewardDialog repeatEarnPointAdRewardDialog, Context context, Continuation<? super RepeatEarnPointAdRewardDialog$1$playSuccess$1> continuation) {
        super(2, continuation);
        this.$dialogRef = weakReference;
        this.this$0 = repeatEarnPointAdRewardDialog;
        this.$mContext = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RepeatEarnPointAdRewardDialog$1$playSuccess$1(this.$dialogRef, this.this$0, this.$mContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RepeatEarnPointAdRewardDialog$1$playSuccess$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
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
            String loadingState = Bus.INSTANCE.getLoadingState();
            p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(true));
            CoroutineDispatcher io2 = Dispatchers.getIO();
            RepeatEarnPointAdRewardDialog$1$playSuccess$1$receiveEarnPointRewardReq$1 repeatEarnPointAdRewardDialog$1$playSuccess$1$receiveEarnPointRewardReq$1 = new RepeatEarnPointAdRewardDialog$1$playSuccess$1$receiveEarnPointRewardReq$1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, repeatEarnPointAdRewardDialog$1$playSuccess$1$receiveEarnPointRewardReq$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ReceiveEarnPointRewardResp receiveEarnPointRewardResp = (ReceiveEarnPointRewardResp) obj;
        String loadingState2 = Bus.INSTANCE.getLoadingState();
        p2691lIii.IL1Iii.ILil(loadingState2, Boolean.class).I1I(Boxing.boxBoolean(false));
        if (receiveEarnPointRewardResp != null) {
            Context context = this.$mContext;
            RepeatEarnPointAdRewardDialog repeatEarnPointAdRewardDialog = this.this$0;
            p2691lIii.IL1Iii.ILil(BusKeyKt.GET_BOX_REFRESH_POINT_MORE, String.class).I1I("");
            RepeatEarnPointAdRewardDialog.INSTANCE.showEarnPointAdRewardDialog(context, repeatEarnPointAdRewardDialog.getTaskId(), repeatEarnPointAdRewardDialog.getRewardId(), repeatEarnPointAdRewardDialog.getMulRewardGold(), receiveEarnPointRewardResp.getMulRewardGold(), receiveEarnPointRewardResp.getMulRemainNum(), repeatEarnPointAdRewardDialog.getType(), repeatEarnPointAdRewardDialog.getPosition());
        }
        RepeatEarnPointAdRewardDialog repeatEarnPointAdRewardDialog2 = this.$dialogRef.get();
        if (repeatEarnPointAdRewardDialog2 != null) {
            repeatEarnPointAdRewardDialog2.dismiss();
        }
        return Unit.INSTANCE;
    }
}
