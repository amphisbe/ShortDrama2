package com.novelah;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.SaveTopOnAdvertisingValueReq;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.App$onCreate$6$uploadAdValueInfo$1$1$bean$3", f = "App.kt", i = {}, l = {TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME}, m = "invokeSuspend", n = {}, s = {})
public final class App$onCreate$6$uploadAdValueInfo$1$1$bean$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
    final /* synthetic */ JSONObject $adValue;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public App$onCreate$6$uploadAdValueInfo$1$1$bean$3(JSONObject jSONObject, Continuation<? super App$onCreate$6$uploadAdValueInfo$1$1$bean$3> continuation) {
        super(2, continuation);
        this.$adValue = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new App$onCreate$6$uploadAdValueInfo$1$1$bean$3(this.$adValue, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, (Continuation<Object>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((App$onCreate$6$uploadAdValueInfo$1$1$bean$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                JSONObject jSONObject = this.$adValue.getJSONObject("returnJson");
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                String string = this.$adValue.getString("currency");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = this.$adValue.getString("publisherRevenue");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = this.$adValue.getString("networkName");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = this.$adValue.getString("adCode");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String string5 = this.$adValue.getString("adPositionClass");
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String string6 = this.$adValue.getString("adgroupName");
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                String string7 = this.$adValue.getString("adunitId");
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                String string8 = this.$adValue.getString("impressionId");
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                SaveTopOnAdvertisingValueReq saveTopOnAdvertisingValueReq = new SaveTopOnAdvertisingValueReq(jSONObject, string, string2, string3, string4, string5, string6, string7, string8);
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                this.label = 1;
                obj = apiService.saveTopOnAdvertisingValue(saveTopOnAdvertisingValueReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return ((BaseResponse) obj).getResponseData();
        } catch (Exception unused) {
            return null;
        }
    }
}
