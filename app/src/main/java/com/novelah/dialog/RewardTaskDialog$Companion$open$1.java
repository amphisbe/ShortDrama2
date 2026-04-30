package com.novelah.dialog;

import android.app.Activity;
import android.content.Context;
import com.novelah.key.EarnPointTaskPosition;
import com.novelah.net.response.QueryEarnPointTaskListResp;
import com.novelah.util.xpopUp.PopupBuilder;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.dialog.RewardTaskDialog$Companion$open$1", f = "RewardTaskDialog.kt", i = {0}, l = {199}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
public final class RewardTaskDialog$Companion$open$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $isFirstShortVideo;
    final /* synthetic */ EarnPointTaskPosition $position;
    final /* synthetic */ String $taskClassCode;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardTaskDialog$Companion$open$1(String str, Context context, EarnPointTaskPosition earnPointTaskPosition, boolean z, Continuation<? super RewardTaskDialog$Companion$open$1> continuation) {
        super(2, continuation);
        this.$taskClassCode = str;
        this.$context = context;
        this.$position = earnPointTaskPosition;
        this.$isFirstShortVideo = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardTaskDialog$Companion$open$1(this.$taskClassCode, this.$context, this.$position, this.$isFirstShortVideo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RewardTaskDialog$Companion$open$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref.ObjectRef objectRef;
        T t;
        Ref.ObjectRef objectRef2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$1;
                objectRef2 = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                t = obj;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            CoroutineDispatcher io2 = Dispatchers.getIO();
            RewardTaskDialog$Companion$open$1$bean$1 rewardTaskDialog$Companion$open$1$bean$1 = new RewardTaskDialog$Companion$open$1$bean$1(this.$taskClassCode, null);
            this.L$0 = objectRef3;
            this.L$1 = objectRef3;
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(io2, rewardTaskDialog$Companion$open$1$bean$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef3;
            t = objWithContext;
            objectRef2 = objectRef;
        }
        objectRef.element = t;
        if (((QueryEarnPointTaskListResp) objectRef2.element) != null) {
            Context context = this.$context;
            EarnPointTaskPosition earnPointTaskPosition = this.$position;
            boolean z = this.$isFirstShortVideo;
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity.isDestroyed() || activity.isFinishing()) {
                    return Unit.INSTANCE;
                }
            }
            PopupBuilder.INSTANCE.Builder(context).m2546il(true).m2537IL(Boxing.boxBoolean(true)).Ilil(Boxing.boxBoolean(true)).ILil(new RewardTaskDialog(context, (QueryEarnPointTaskListResp) objectRef2.element, earnPointTaskPosition, z)).show();
        }
        return Unit.INSTANCE;
    }
}
