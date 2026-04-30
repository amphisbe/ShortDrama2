package com.novelah.page.splash;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.novelah.page.home.HomeActivity;
import com.safedk.android.utils.Logger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.splash.SplashActivity$observe$1$1", f = "SplashActivity.kt", i = {}, l = {285}, m = "invokeSuspend", n = {}, s = {})
public final class SplashActivity$observe$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashActivity$observe$1$1(SplashActivity splashActivity, Continuation<? super SplashActivity$observe$1$1> continuation) {
        super(2, continuation);
        this.this$0 = splashActivity;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SplashActivity$observe$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SplashActivity$observe$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (this.this$0.jumpIntent != null) {
            SplashActivity splashActivity = this.this$0;
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(splashActivity, splashActivity.jumpIntent);
        } else {
            Intent intent = new Intent(this.this$0, (Class<?>) HomeActivity.class);
            Bundle bundle = this.this$0.bundle;
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            if (this.this$0.uri != null) {
                intent.setData(this.this$0.uri);
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.this$0, intent);
            this.this$0.setOpenedHome(true);
        }
        this.this$0.finish();
        return Unit.INSTANCE;
    }
}
