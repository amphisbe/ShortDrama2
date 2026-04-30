package com.novelah.page.login.email;

import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.baseNet.UserInfo;
import com.novelah.net.ApiEngine;
import com.novelah.net.request.EmailIsItRegisteredReq;
import com.novelah.net.request.EmailLoginReq;
import com.novelah.net.request.EmailRegisterByCheckCodeReq;
import com.novelah.net.request.EmailResetPasswordReq;
import com.novelah.net.request.EmailSentCheckCodeReq;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010\u001bJ\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001f¨\u0006 "}, d2 = {"Lcom/novelah/page/login/email/EmailRepository;", "", "<init>", "()V", "queryCountryByIpRequest", "Lcom/novelah/net/response/AvailableCountry;", "QueryCountryByReq", "Lcom/novelah/net/request/QueryCountryByReq;", "(Lcom/novelah/net/request/QueryCountryByReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emailLogin", "Lcom/example/mvvm/baseNet/BaseResponse;", "Lcom/example/mvvm/baseNet/UserInfo;", "emailLoginReq", "Lcom/novelah/net/request/EmailLoginReq;", "(Lcom/novelah/net/request/EmailLoginReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendVcode", "", "emailSentCheckCodeReq", "Lcom/novelah/net/request/EmailSentCheckCodeReq;", "(Lcom/novelah/net/request/EmailSentCheckCodeReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emailRegisterByCheckCode", "emailRegisterByCheckCodeReq", "Lcom/novelah/net/request/EmailRegisterByCheckCodeReq;", "(Lcom/novelah/net/request/EmailRegisterByCheckCodeReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkIsEmailRegister", "emailIsItRegisteredReq", "Lcom/novelah/net/request/EmailIsItRegisteredReq;", "(Lcom/novelah/net/request/EmailIsItRegisteredReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emailResetPassword", "emailResetPasswordReq", "Lcom/novelah/net/request/EmailResetPasswordReq;", "(Lcom/novelah/net/request/EmailResetPasswordReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmailRepository {

    /* JADX INFO: renamed from: com.novelah.page.login.email.EmailRepository$queryCountryByIpRequest$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.login.email.EmailRepository", f = "EmailRepository.kt", i = {}, l = {19}, m = "queryCountryByIpRequest", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EmailRepository.this.queryCountryByIpRequest(null, this);
        }
    }

    @Nullable
    public final Object checkIsEmailRegister(@NotNull EmailIsItRegisteredReq emailIsItRegisteredReq, @NotNull Continuation<? super BaseResponse<String>> continuation) {
        return ApiEngine.INSTANCE.getApiService().checkIsEmailRegister(emailIsItRegisteredReq, continuation);
    }

    @Nullable
    public final Object emailLogin(@NotNull EmailLoginReq emailLoginReq, @NotNull Continuation<? super BaseResponse<UserInfo>> continuation) {
        return ApiEngine.INSTANCE.getApiService().emailLogin(emailLoginReq, continuation);
    }

    @Nullable
    public final Object emailRegisterByCheckCode(@NotNull EmailRegisterByCheckCodeReq emailRegisterByCheckCodeReq, @NotNull Continuation<? super BaseResponse<Object>> continuation) {
        return ApiEngine.INSTANCE.getApiService().emailRegisterByCheckCode(emailRegisterByCheckCodeReq, continuation);
    }

    @Nullable
    public final Object emailResetPassword(@NotNull EmailResetPasswordReq emailResetPasswordReq, @NotNull Continuation<? super BaseResponse<String>> continuation) {
        return ApiEngine.INSTANCE.getApiService().emailResetPassword(emailResetPasswordReq, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object queryCountryByIpRequest(@org.jetbrains.annotations.NotNull com.novelah.net.request.QueryCountryByReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.AvailableCountry> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.login.email.EmailRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.login.email.EmailRepository$queryCountryByIpRequest$1 r0 = (com.novelah.page.login.email.EmailRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.login.email.EmailRepository$queryCountryByIpRequest$1 r0 = new com.novelah.page.login.email.EmailRepository$queryCountryByIpRequest$1
            r0.<init>(r6)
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
            java.lang.Object r6 = r6.queryCountry(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.login.email.EmailRepository.queryCountryByIpRequest(com.novelah.net.request.QueryCountryByReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final Object sendVcode(@NotNull EmailSentCheckCodeReq emailSentCheckCodeReq, @NotNull Continuation<? super BaseResponse<String>> continuation) {
        return ApiEngine.INSTANCE.getApiService().emailSentCheckCode(emailSentCheckCodeReq, continuation);
    }
}
