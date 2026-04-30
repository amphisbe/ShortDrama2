package com.novelah.page.me;

import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.baseNet.UserInfo;
import com.novelah.net.request.FacebookGoogleBindleReq;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.me.UserInfoVM$googleBindle$1$1", f = "UserInfoVM.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
public final class UserInfoVM$googleBindle$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ String $OpenId;
    final /* synthetic */ String $authtype;
    final /* synthetic */ Ref.ObjectRef<String> $nickname;
    final /* synthetic */ Ref.ObjectRef<String> $photo;
    int label;
    final /* synthetic */ UserInfoVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoVM$googleBindle$1$1(UserInfoVM userInfoVM, String str, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, String str2, Continuation<? super UserInfoVM$googleBindle$1$1> continuation) {
        super(1, continuation);
        this.this$0 = userInfoVM;
        this.$OpenId = str;
        this.$photo = objectRef;
        this.$nickname = objectRef2;
        this.$authtype = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UserInfoVM$googleBindle$1$1(this.this$0, this.$OpenId, this.$photo, this.$nickname, this.$authtype, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((UserInfoVM$googleBindle$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            MeRepository meRepository = this.this$0.getMeRepository();
            FacebookGoogleBindleReq facebookGoogleBindleReq = new FacebookGoogleBindleReq(this.$OpenId, this.$photo.element, this.$nickname.element, this.$authtype);
            this.label = 1;
            obj = meRepository.facebookGoogleBindle(facebookGoogleBindleReq, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((BaseResponse) obj).getCode() == 1000) {
            UserInfo value = this.this$0.getVmUserInfo().getValue();
            if (value != null) {
                value.setGoogleopenid(this.$OpenId);
            }
            UserInfo value2 = this.this$0.getVmUserInfo().getValue();
            if (value2 != null) {
                value2.setGooglename(this.$nickname.element);
            }
            this.this$0.getVmUserInfo().postValue(this.this$0.getVmUserInfo().getValue());
        }
        return Unit.INSTANCE;
    }
}
