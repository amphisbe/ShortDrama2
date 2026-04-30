package com.example.mvvm.base;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJf\u0010\u000b\u001a\u00020\f2\u001c\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000e2;\b\u0002\u0010\u0011\u001a5\b\u0001\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0012j\u0004\u0018\u0001`\u0017¢\u0006\u0002\u0010\u0018Jf\u0010\u0019\u001a\u00020\f2\u001c\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000e2;\b\u0002\u0010\u0011\u001a5\b\u0001\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0012j\u0004\u0018\u0001`\u0017¢\u0006\u0002\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u001b\u001a\u00020\nH\u0014JA\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001e0\u001d\"\u0004\b\u0000\u0010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\u001c\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001e0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0004¢\u0006\u0002\u0010!JA\u0010\"\u001a\b\u0012\u0004\u0012\u0002H\u001e0\u001d\"\u0004\b\u0000\u0010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\u001c\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001e0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0004¢\u0006\u0002\u0010!R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006#"}, d2 = {"Lcom/example/mvvm/base/BaseViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "vmDataState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/example/mvvm/base/DataState;", "getVmDataState", "()Landroidx/lifecycle/MutableLiveData;", "cancelAllJob", "", "launch", "Lkotlinx/coroutines/Job;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "error", "Lkotlin/Function2;", "Ljava/lang/Exception;", "Lkotlin/ParameterName;", "name", "e", "Lcom/example/mvvm/base/Error;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;", "launchWithLoading", "parseError", "onError", "async", "Lkotlinx/coroutines/Deferred;", "T", AdminPermission.CONTEXT, "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/Deferred;", "asyncByDispatchers", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseViewModel.kt\ncom/example/mvvm/base/BaseViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
public class BaseViewModel extends ViewModel {

    @NotNull
    private final MutableLiveData<DataState> vmDataState = new MutableLiveData<>();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.example.mvvm.base.BaseViewModel$async$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.example.mvvm.base.BaseViewModel$async$1", f = "BaseViewModel.kt", i = {}, l = {Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<? super T>, Object> function1 = this.$block;
            this.label = 1;
            Object objInvoke = function1.invoke(this);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objInvoke;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.example.mvvm.base.BaseViewModel$asyncByDispatchers$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.example.mvvm.base.BaseViewModel$asyncByDispatchers$1", f = "BaseViewModel.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
    public static final class C18561<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C18561(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super C18561> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18561(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((C18561) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<? super T>, Object> function1 = this.$block;
            this.label = 1;
            Object objInvoke = function1.invoke(this);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objInvoke;
        }
    }

    /* JADX INFO: renamed from: com.example.mvvm.base.BaseViewModel$launch$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.example.mvvm.base.BaseViewModel$launch$1", f = "BaseViewModel.kt", i = {}, l = {37, 42}, m = "invokeSuspend", n = {}, s = {})
    public static final class C18571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
        final /* synthetic */ Function2<Exception, Continuation<? super Unit>, Object> $error;
        int label;
        final /* synthetic */ BaseViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C18571(Function1<? super Continuation<? super Unit>, ? extends Object> function1, BaseViewModel baseViewModel, Function2<? super Exception, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C18571> continuation) {
            super(2, continuation);
            this.$block = function1;
            this.this$0 = baseViewModel;
            this.$error = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18571(this.$block, this.this$0, this.$error, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18571) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
        
            if (r5.invoke(r4) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
        
            if (r1.invoke(r5, r4) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L48
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L1e
                goto L48
            L1e:
                r5 = move-exception
                goto L2e
            L20:
                kotlin.ResultKt.throwOnFailure(r5)
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r5 = r4.$block     // Catch: java.lang.Exception -> L1e
                r4.label = r3     // Catch: java.lang.Exception -> L1e
                java.lang.Object r5 = r5.invoke(r4)     // Catch: java.lang.Exception -> L1e
                if (r5 != r0) goto L48
                goto L47
            L2e:
                r5.getLocalizedMessage()
                com.example.mvvm.base.BaseViewModel r1 = r4.this$0
                r1.onError()
                com.example.mvvm.base.BaseViewModel r1 = r4.this$0
                r1.parseError(r5)
                kotlin.jvm.functions.Function2<java.lang.Exception, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r4.$error
                if (r1 == 0) goto L48
                r4.label = r2
                java.lang.Object r5 = r1.invoke(r5, r4)
                if (r5 != r0) goto L48
            L47:
                return r0
            L48:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.mvvm.base.BaseViewModel.C18571.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.example.mvvm.base.BaseViewModel$launchWithLoading$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.example.mvvm.base.BaseViewModel$launchWithLoading$1", f = "BaseViewModel.kt", i = {}, l = {54, 61}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBaseViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseViewModel.kt\ncom/example/mvvm/base/BaseViewModel$launchWithLoading$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,147:1\n10#2,2:148\n10#2,2:150\n10#2,2:152\n*S KotlinDebug\n*F\n+ 1 BaseViewModel.kt\ncom/example/mvvm/base/BaseViewModel$launchWithLoading$1\n*L\n53#1:148,2\n55#1:150,2\n57#1:152,2\n*E\n"})
    public static final class C18581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
        final /* synthetic */ Function2<Exception, Continuation<? super Unit>, Object> $error;
        int label;
        final /* synthetic */ BaseViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C18581(Function1<? super Continuation<? super Unit>, ? extends Object> function1, BaseViewModel baseViewModel, Function2<? super Exception, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C18581> continuation) {
            super(2, continuation);
            this.$block = function1;
            this.this$0 = baseViewModel;
            this.$error = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18581(this.$block, this.this$0, this.$error, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
        
            if (r1.invoke(r7, r6) == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 0
                r3 = 2
                java.lang.Class<java.lang.Boolean> r4 = java.lang.Boolean.class
                r5 = 1
                if (r1 == 0) goto L23
                if (r1 == r5) goto L1d
                if (r1 != r3) goto L15
                kotlin.ResultKt.throwOnFailure(r7)
                goto L7f
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1d:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L21
                goto L42
            L21:
                r7 = move-exception
                goto L54
            L23:
                kotlin.ResultKt.throwOnFailure(r7)
                com.example.mvvm.bus.Bus r7 = com.example.mvvm.bus.Bus.INSTANCE     // Catch: java.lang.Exception -> L21
                java.lang.String r7 = r7.getLoadingState()     // Catch: java.lang.Exception -> L21
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)     // Catch: java.lang.Exception -> L21
                丨L1I1Ll.I1I r7 = p2691lIii.IL1Iii.ILil(r7, r4)     // Catch: java.lang.Exception -> L21
                r7.I1I(r1)     // Catch: java.lang.Exception -> L21
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r7 = r6.$block     // Catch: java.lang.Exception -> L21
                r6.label = r5     // Catch: java.lang.Exception -> L21
                java.lang.Object r7 = r7.invoke(r6)     // Catch: java.lang.Exception -> L21
                if (r7 != r0) goto L42
                goto L7e
            L42:
                com.example.mvvm.bus.Bus r7 = com.example.mvvm.bus.Bus.INSTANCE     // Catch: java.lang.Exception -> L21
                java.lang.String r7 = r7.getLoadingState()     // Catch: java.lang.Exception -> L21
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)     // Catch: java.lang.Exception -> L21
                丨L1I1Ll.I1I r7 = p2691lIii.IL1Iii.ILil(r7, r4)     // Catch: java.lang.Exception -> L21
                r7.I1I(r1)     // Catch: java.lang.Exception -> L21
                goto L7f
            L54:
                com.example.mvvm.bus.Bus r1 = com.example.mvvm.bus.Bus.INSTANCE
                java.lang.String r1 = r1.getLoadingState()
                java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                丨L1I1Ll.I1I r1 = p2691lIii.IL1Iii.ILil(r1, r4)
                r1.I1I(r2)
                r7.getLocalizedMessage()
                com.example.mvvm.base.BaseViewModel r1 = r6.this$0
                r1.onError()
                com.example.mvvm.base.BaseViewModel r1 = r6.this$0
                r1.parseError(r7)
                kotlin.jvm.functions.Function2<java.lang.Exception, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r6.$error
                if (r1 == 0) goto L7f
                r6.label = r3
                java.lang.Object r7 = r1.invoke(r7, r6)
                if (r7 != r0) goto L7f
            L7e:
                return r0
            L7f:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.mvvm.base.BaseViewModel.C18581.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public void onError() {
    }

    public static /* synthetic */ Deferred async$default(BaseViewModel baseViewModel, CoroutineContext coroutineContext, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: async");
        }
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getDefault();
        }
        return baseViewModel.async(coroutineContext, function1);
    }

    public static /* synthetic */ Deferred asyncByDispatchers$default(BaseViewModel baseViewModel, CoroutineContext coroutineContext, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: asyncByDispatchers");
        }
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getIO();
        }
        return baseViewModel.asyncByDispatchers(coroutineContext, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Job launch$default(BaseViewModel baseViewModel, Function1 function1, Function2 function2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launch");
        }
        if ((i & 2) != 0) {
            function2 = null;
        }
        return baseViewModel.launch(function1, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Job launchWithLoading$default(BaseViewModel baseViewModel, Function1 function1, Function2 function2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchWithLoading");
        }
        if ((i & 2) != 0) {
            function2 = null;
        }
        return baseViewModel.launchWithLoading(function1, function2);
    }

    @NotNull
    public final <T> Deferred<T> async(@NotNull CoroutineContext context, @NotNull Function1<? super Continuation<? super T>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        return BuildersKt__Builders_commonKt.async$default(ViewModelKt.getViewModelScope(this), context, null, new AnonymousClass1(block, null), 2, null);
    }

    @NotNull
    public final <T> Deferred<T> asyncByDispatchers(@NotNull CoroutineContext context, @NotNull Function1<? super Continuation<? super T>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        return BuildersKt__Builders_commonKt.async$default(ViewModelKt.getViewModelScope(this), context, null, new C18561(block, null), 2, null);
    }

    @NotNull
    public final MutableLiveData<DataState> getVmDataState() {
        return this.vmDataState;
    }

    @NotNull
    public final Job launch(@NotNull Function1<? super Continuation<? super Unit>, ? extends Object> block, @Nullable Function2<? super Exception, ? super Continuation<? super Unit>, ? extends Object> error) {
        Intrinsics.checkNotNullParameter(block, "block");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C18571(block, this, error, null), 3, null);
    }

    @NotNull
    public final Job launchWithLoading(@NotNull Function1<? super Continuation<? super Unit>, ? extends Object> block, @Nullable Function2<? super Exception, ? super Continuation<? super Unit>, ? extends Object> error) {
        Intrinsics.checkNotNullParameter(block, "block");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C18581(block, this, error, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void parseError(@org.jetbrains.annotations.NotNull java.lang.Exception r10) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.mvvm.base.BaseViewModel.parseError(java.lang.Exception):void");
    }

    public final void cancelAllJob() {
        JobKt__JobKt.cancelChildren$default(ViewModelKt.getViewModelScope(this).getCoroutineContext(), (CancellationException) null, 1, (Object) null);
    }
}
