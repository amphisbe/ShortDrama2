package com.novelah;

import com.example.mvvm.mmkv.MMKVUtils;
import com.ruite.ad.ADUtil;
import com.ruite.ad.SpConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.App$onCreate$5$observeExtraKey$3$1", f = "App.kt", i = {0}, l = {287}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
public final class App$onCreate$5$observeExtraKey$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;

    public App$onCreate$5$observeExtraKey$3$1(Continuation<? super App$onCreate$5$observeExtraKey$3$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new App$onCreate$5$observeExtraKey$3$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((App$onCreate$5$observeExtraKey$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            App$onCreate$5$observeExtraKey$3$1$bean$1 app$onCreate$5$observeExtraKey$3$1$bean$1 = new App$onCreate$5$observeExtraKey$3$1$bean$1(null);
            this.L$0 = objectRef3;
            this.L$1 = objectRef3;
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(io2, app$onCreate$5$observeExtraKey$3$1$bean$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef3;
            t = objWithContext;
            objectRef2 = objectRef;
        }
        objectRef.element = t;
        if (((List) objectRef2.element) != null) {
            MMKVUtils.INSTANCE.putString(SpConstant.ADLISTPOSITION, new com.google.gson.I1I().I11li1(objectRef2.element));
            ADUtil.cleanAdListPosition();
        }
        return Unit.INSTANCE;
    }
}
