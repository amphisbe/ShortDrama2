package com.novelah.page.subscribe;

import android.text.TextUtils;
import com.android.billingclient.api.ProductDetails;
import com.novelah.net.response.BuyPointResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/novelah/net/response/BuyPointResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.subscribe.SubscribeVM$queryCardClassInfo$1$beanInfo$1", f = "SubscribeVM.kt", i = {0}, l = {66}, m = "invokeSuspend", n = {"subList"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nSubscribeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubscribeVM.kt\ncom/novelah/page/subscribe/SubscribeVM$queryCardClassInfo$1$beanInfo$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,236:1\n1863#2:237\n1755#2,3:239\n1864#2:242\n1#3:238\n*S KotlinDebug\n*F\n+ 1 SubscribeVM.kt\ncom/novelah/page/subscribe/SubscribeVM$queryCardClassInfo$1$beanInfo$1\n*L\n67#1:237\n74#1:239,3\n67#1:242\n*E\n"})
public final class SubscribeVM$queryCardClassInfo$1$beanInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BuyPointResponse>, Object> {
    final /* synthetic */ Ref.ObjectRef<BuyPointResponse> $buyPointResponse;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SubscribeVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeVM$queryCardClassInfo$1$beanInfo$1(Ref.ObjectRef<BuyPointResponse> objectRef, SubscribeVM subscribeVM, Continuation<? super SubscribeVM$queryCardClassInfo$1$beanInfo$1> continuation) {
        super(2, continuation);
        this.$buyPointResponse = objectRef;
        this.this$0 = subscribeVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubscribeVM$queryCardClassInfo$1$beanInfo$1(this.$buyPointResponse, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BuyPointResponse> continuation) {
        return ((SubscribeVM$queryCardClassInfo$1$beanInfo$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        T t;
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    objectRef2 = (Ref.ObjectRef) this.L$1;
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t = obj;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                for (BuyPointResponse.BuyPoint buyPoint : this.$buyPointResponse.element.cardList) {
                    if (!TextUtils.isEmpty(buyPoint.paymentPlatformProductCode)) {
                        arrayList.add(buyPoint.paymentPlatformProductCode);
                    }
                }
                objectRef = new Ref.ObjectRef();
                SubscribeVM subscribeVM = this.this$0;
                this.L$0 = objectRef;
                this.L$1 = objectRef;
                this.label = 1;
                Object subscriptionsListingDetailsAsync = subscribeVM.getSubscriptionsListingDetailsAsync(arrayList, this);
                if (subscriptionsListingDetailsAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef2 = objectRef;
                t = subscriptionsListingDetailsAsync;
            }
            objectRef2.element = t;
            List<BuyPointResponse.BuyPoint> cardList = this.$buyPointResponse.element.cardList;
            Intrinsics.checkNotNullExpressionValue(cardList, "cardList");
            SubscribeVM subscribeVM2 = this.this$0;
            Ref.ObjectRef<BuyPointResponse> objectRef3 = this.$buyPointResponse;
            for (BuyPointResponse.BuyPoint buyPoint2 : cardList) {
                List list = (List) objectRef.element;
                ProductDetails productDetails = null;
                Object obj2 = null;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((ProductDetails) next).getProductId(), buyPoint2.paymentPlatformProductCode)) {
                            obj2 = next;
                            break;
                        }
                    }
                    productDetails = (ProductDetails) obj2;
                }
                if (productDetails != null && (subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails()) != null && ((ProductDetails.SubscriptionOfferDetails) CollectionsKt.firstOrNull((List) subscriptionOfferDetails)) != null) {
                    List<ProductDetails.SubscriptionOfferDetails> list2 = subscriptionOfferDetails;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            String offerId = ((ProductDetails.SubscriptionOfferDetails) it2.next()).getOfferId();
                            if (offerId != null && offerId.length() != 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (!z) {
                                Intrinsics.checkNotNull(buyPoint2);
                                subscribeVM2.applyIntroOffer(buyPoint2, subscriptionOfferDetails, objectRef3.element.isKeepDecimal);
                                break;
                            }
                        }
                    }
                    Intrinsics.checkNotNull(buyPoint2);
                    subscribeVM2.applyNormalOffer(buyPoint2, subscriptionOfferDetails, objectRef3.element.isKeepDecimal);
                }
            }
            return this.$buyPointResponse.element;
        } catch (Exception e) {
            e.printStackTrace();
            return this.$buyPointResponse.element;
        }
    }
}
