package com.novelah;

import com.example.mvvm.bus.Bus;
import com.novelah.busEvent.PayEvent;
import com.novelah.key.BusKeyKt;
import com.novelah.page.pay.PayRepository;
import com.novelah.page.pay.PayUtil;
import com.novelah.page.pay.entity.CheckInAppPurchaseRequest;
import com.novelah.page.pay.entity.PaySuccessEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.App$checkInAppPurchase$1$bean$1", f = "App.kt", i = {}, l = {572}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/novelah/App$checkInAppPurchase$1$bean$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,980:1\n10#2,2:981\n10#2,2:983\n10#2,2:985\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/novelah/App$checkInAppPurchase$1$bean$1\n*L\n575#1:981,2\n579#1:983,2\n580#1:985,2\n*E\n"})
public final class App$checkInAppPurchase$1$bean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CheckInAppPurchaseRequest $req;
    int label;
    final /* synthetic */ App this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public App$checkInAppPurchase$1$bean$1(CheckInAppPurchaseRequest checkInAppPurchaseRequest, App app, Continuation<? super App$checkInAppPurchase$1$bean$1> continuation) {
        super(2, continuation);
        this.$req = checkInAppPurchaseRequest;
        this.this$0 = app;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new App$checkInAppPurchase$1$bean$1(this.$req, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((App$checkInAppPurchase$1$bean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                PayRepository.Companion companion = PayRepository.INSTANCE;
                CheckInAppPurchaseRequest checkInAppPurchaseRequest = this.$req;
                this.label = 1;
                if (companion.checkInAppPurchase(checkInAppPurchaseRequest, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            p254lL.ILil.Ilil().I1I(this.$req.priductId, null);
            Bus bus = Bus.INSTANCE;
            String unit = this.$req.unit;
            Intrinsics.checkNotNullExpressionValue(unit, "unit");
            p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay, PayEvent.class).I1I(new PayEvent(1, true, unit, PayUtil.INSTANCE.getPriceAmountMicros(this.this$0.getSkuDetails())));
            p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Diamond, String.class).I1I("");
            p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay_Event, PaySuccessEvent.class).I1I(new PaySuccessEvent(1, true));
            return Unit.INSTANCE;
        } catch (Exception unused) {
            return null;
        }
    }
}
