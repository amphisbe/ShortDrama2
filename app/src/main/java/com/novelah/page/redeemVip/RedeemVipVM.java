package com.novelah.page.redeemVip;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.page.read.entity.QueryCardClassInfoReq;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/novelah/page/redeemVip/RedeemVipVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "vmBuyPointResponse", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/BuyPointResponse;", "getVmBuyPointResponse", "()Landroidx/lifecycle/MutableLiveData;", "setVmBuyPointResponse", "(Landroidx/lifecycle/MutableLiveData;)V", "queryCardClassInfo", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RedeemVipVM extends BaseRecyclerViewModel {

    @NotNull
    private MutableLiveData<BuyPointResponse> vmBuyPointResponse = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.redeemVip.RedeemVipVM$queryCardClassInfo$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.redeemVip.RedeemVipVM$queryCardClassInfo$1", f = "RedeemVipVM.kt", i = {}, l = {20}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nRedeemVipVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedeemVipVM.kt\ncom/novelah/page/redeemVip/RedeemVipVM$queryCardClassInfo$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n774#2:42\n865#2,2:43\n*S KotlinDebug\n*F\n+ 1 RedeemVipVM.kt\ncom/novelah/page/redeemVip/RedeemVipVM$queryCardClassInfo$1\n*L\n26#1:42\n26#1:43,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return RedeemVipVM.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                RedeemVipVM.this.setDataState(DataState.Loading);
                QueryCardClassInfoReq queryCardClassInfoReq = new QueryCardClassInfoReq("2");
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                this.label = 1;
                obj = apiService.queryCardClassInfo(queryCardClassInfoReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            BuyPointResponse buyPointResponse = (BuyPointResponse) ((BaseResponse) obj).getResponseData();
            if (buyPointResponse == null) {
                RedeemVipVM.this.setDataState(DataState.Error);
                RedeemVipVM.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            List<BuyPointResponse.BuyPoint> cardList = buyPointResponse.cardList;
            Intrinsics.checkNotNullExpressionValue(cardList, "cardList");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : cardList) {
                BuyPointResponse.BuyPoint buyPoint = (BuyPointResponse.BuyPoint) obj2;
                buyPoint.allowSubscribe = 0;
                if (buyPoint.isDiscount != 1) {
                    arrayList.add(obj2);
                }
            }
            buyPointResponse.cardList = CollectionsKt.toMutableList((Collection) arrayList);
            RedeemVipVM.this.setDataState(DataState.ShowContent);
            RedeemVipVM.this.getVmBuyPointResponse().setValue(buyPointResponse);
            RedeemVipVM.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.redeemVip.RedeemVipVM$queryCardClassInfo$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.redeemVip.RedeemVipVM$queryCardClassInfo$2", f = "RedeemVipVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RedeemVipVM.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                RedeemVipVM.this.setDataState(DataState.Error);
                RedeemVipVM.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @NotNull
    public final MutableLiveData<BuyPointResponse> getVmBuyPointResponse() {
        return this.vmBuyPointResponse;
    }

    public final void queryCardClassInfo() {
        launch(new AnonymousClass1(null), new AnonymousClass2(null));
    }

    public final void setVmBuyPointResponse(@NotNull MutableLiveData<BuyPointResponse> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmBuyPointResponse = mutableLiveData;
    }
}
