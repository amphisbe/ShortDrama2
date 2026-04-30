package com.novelah.page.pay;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/novelah/page/pay/PayRepository;", "", "<init>", "()V", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PayRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/novelah/page/pay/PayRepository$Companion;", "", "<init>", "()V", "consumeCoupon", "Lcom/novelah/net/response/ConsumeCouponResponse;", "req", "Lcom/novelah/page/pay/entity/ConsumeCouponRequest;", "(Lcom/novelah/page/pay/entity/ConsumeCouponRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBuyPointData", "Lcom/novelah/net/response/BuyPointResponse;", "Lcom/novelah/net/request/BuyPointDataReq;", "(Lcom/novelah/net/request/BuyPointDataReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkInAppPurchase", "", "Lcom/novelah/page/pay/entity/CheckInAppPurchaseRequest;", "(Lcom/novelah/page/pay/entity/CheckInAppPurchaseRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportAppPurchase", "Lcom/novelah/page/pay/entity/ReportAppPurchaseRequest;", "(Lcom/novelah/page/pay/entity/ReportAppPurchaseRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object checkInAppPurchase(@org.jetbrains.annotations.NotNull com.novelah.page.pay.entity.CheckInAppPurchaseRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.novelah.page.pay.PayRepository$Companion$checkInAppPurchase$1
                if (r0 == 0) goto L13
                r0 = r6
                com.novelah.page.pay.PayRepository$Companion$checkInAppPurchase$1 r0 = (com.novelah.page.pay.PayRepository$Companion$checkInAppPurchase$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.novelah.page.pay.PayRepository$Companion$checkInAppPurchase$1 r0 = new com.novelah.page.pay.PayRepository$Companion$checkInAppPurchase$1
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                kotlin.ResultKt.throwOnFailure(r6)
                goto L43
            L29:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L31:
                kotlin.ResultKt.throwOnFailure(r6)
                com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
                com.novelah.net.ApiService r6 = r6.getApiService()
                r0.label = r3
                java.lang.Object r6 = r6.checkInAppPurchase(r5, r0)
                if (r6 != r1) goto L43
                return r1
            L43:
                com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
                java.lang.Object r5 = r6.getResponseData()
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.pay.PayRepository.Companion.checkInAppPurchase(com.novelah.page.pay.entity.CheckInAppPurchaseRequest, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object consumeCoupon(@org.jetbrains.annotations.NotNull com.novelah.page.pay.entity.ConsumeCouponRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.ConsumeCouponResponse> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.novelah.page.pay.PayRepository$Companion$consumeCoupon$1
                if (r0 == 0) goto L13
                r0 = r6
                com.novelah.page.pay.PayRepository$Companion$consumeCoupon$1 r0 = (com.novelah.page.pay.PayRepository$Companion$consumeCoupon$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.novelah.page.pay.PayRepository$Companion$consumeCoupon$1 r0 = new com.novelah.page.pay.PayRepository$Companion$consumeCoupon$1
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                kotlin.ResultKt.throwOnFailure(r6)
                goto L43
            L29:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L31:
                kotlin.ResultKt.throwOnFailure(r6)
                com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
                com.novelah.net.ApiService r6 = r6.getApiService()
                r0.label = r3
                java.lang.Object r6 = r6.consumeCoupon(r5, r0)
                if (r6 != r1) goto L43
                return r1
            L43:
                com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
                java.lang.Object r5 = r6.getResponseData()
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.pay.PayRepository.Companion.consumeCoupon(com.novelah.page.pay.entity.ConsumeCouponRequest, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object getBuyPointData(@org.jetbrains.annotations.NotNull com.novelah.net.request.BuyPointDataReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.BuyPointResponse> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.novelah.page.pay.PayRepository$Companion$getBuyPointData$1
                if (r0 == 0) goto L13
                r0 = r6
                com.novelah.page.pay.PayRepository$Companion$getBuyPointData$1 r0 = (com.novelah.page.pay.PayRepository$Companion$getBuyPointData$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.novelah.page.pay.PayRepository$Companion$getBuyPointData$1 r0 = new com.novelah.page.pay.PayRepository$Companion$getBuyPointData$1
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                kotlin.ResultKt.throwOnFailure(r6)
                goto L43
            L29:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L31:
                kotlin.ResultKt.throwOnFailure(r6)
                com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
                com.novelah.net.ApiService r6 = r6.getApiService()
                r0.label = r3
                java.lang.Object r6 = r6.getBuyPointData(r5, r0)
                if (r6 != r1) goto L43
                return r1
            L43:
                com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
                java.lang.Object r5 = r6.getResponseData()
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.pay.PayRepository.Companion.getBuyPointData(com.novelah.net.request.BuyPointDataReq, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object reportAppPurchase(@org.jetbrains.annotations.NotNull com.novelah.page.pay.entity.ReportAppPurchaseRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.novelah.page.pay.PayRepository$Companion$reportAppPurchase$1
                if (r0 == 0) goto L13
                r0 = r6
                com.novelah.page.pay.PayRepository$Companion$reportAppPurchase$1 r0 = (com.novelah.page.pay.PayRepository$Companion$reportAppPurchase$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.novelah.page.pay.PayRepository$Companion$reportAppPurchase$1 r0 = new com.novelah.page.pay.PayRepository$Companion$reportAppPurchase$1
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                kotlin.ResultKt.throwOnFailure(r6)
                goto L43
            L29:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L31:
                kotlin.ResultKt.throwOnFailure(r6)
                com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
                com.novelah.net.ApiService r6 = r6.getApiService()
                r0.label = r3
                java.lang.Object r6 = r6.checkInAppPurchaseFailure(r5, r0)
                if (r6 != r1) goto L43
                return r1
            L43:
                com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
                java.lang.Object r5 = r6.getResponseData()
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.pay.PayRepository.Companion.reportAppPurchase(com.novelah.page.pay.entity.ReportAppPurchaseRequest, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
