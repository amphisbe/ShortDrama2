package com.novelah.ext;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.novelah.net.response.PlayletTag;
import com.novelah.net.response.ShortVideoPlay;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001ah\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u000f0\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013\u001ah\u0010\u0014\u001a\u00020\u0006*\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u000f0\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013\u001aY\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00132!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u000f0\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013\u001a\u001a\u0010\u0017\u001a\u00020\u0001*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0011\u001a\n\u0010\u001b\u001a\u00020\u000f*\u00020\u001c\u001a\n\u0010\u001d\u001a\u00020\u000f*\u00020\u001c\u001a\n\u0010\u001e\u001a\u00020\u0004*\u00020\u001c\u001a\u0012\u0010\u001f\u001a\u00020\u000f*\u00020 2\u0006\u0010!\u001a\u00020\u0002\u001a8\u0010\"\u001a\u00020\u000f*\u00020\u00182\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00012\b\b\u0002\u0010%\u001a\u00020\u00012\b\b\u0002\u0010&\u001a\u00020\u00012\b\b\u0002\u0010'\u001a\u00020\u0001¨\u0006("}, d2 = {"dp2px", "", "Landroid/content/Context;", "dpValue", "", "countDown", "Lkotlinx/coroutines/Job;", "Landroidx/appcompat/app/AppCompatActivity;", "time", "start", "Lkotlin/Function1;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/ParameterName;", "name", "scop", "", "next", "", "end", "Lkotlin/Function0;", "countDownByLife", "countDownAll", "scope", "measureHeightForWidth", "Landroid/widget/TextView;", "width", "textStr", "animateHideLeftFull", "Landroid/view/View;", "animateShowRightFull", "getScreenWidth", "preMeasure", "Lcom/novelah/net/response/ShortVideoPlay;", AdminPermission.CONTEXT, "setEndIconText", "text", "iconRes", "maxLines", "iconSizeDp", "marginDp", "app_StoryMorphOnlineRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ConvertExtKt {

    /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDown$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDown$1", f = "ConvertExt.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $end;
        final /* synthetic */ Function1<String, Unit> $next;
        final /* synthetic */ Ref.IntRef $remainingTime;
        final /* synthetic */ Function1<CoroutineScope, Unit> $start;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDown$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDown$1$1", f = "ConvertExt.kt", i = {0, 0, 1}, l = {49, 50}, m = "invokeSuspend", n = {"$this$flow", "it", "$this$flow"}, s = {"L$0", "I$0", "L$0"})
        @SourceDebugExtension({"SMAP\nConvertExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConvertExt.kt\ncom/novelah/ext/ConvertExtKt$countDown$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,319:1\n1863#2,2:320\n*S KotlinDebug\n*F\n+ 1 ConvertExt.kt\ncom/novelah/ext/ConvertExtKt$countDown$1$1\n*L\n48#1:320,2\n*E\n"})
        public static final class C06211 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.IntRef $remainingTime;
            int I$0;
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06211(Ref.IntRef intRef, Continuation<? super C06211> continuation) {
                super(2, continuation);
                this.$remainingTime = intRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C06211 c06211 = new C06211(this.$remainingTime, continuation);
                c06211.L$0 = obj;
                return c06211;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
                return ((C06211) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0078 -> B:11:0x0046). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r8.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L32
                    if (r1 == r3) goto L23
                    if (r1 != r2) goto L1b
                    java.lang.Object r1 = r8.L$1
                    java.util.Iterator r1 = (java.util.Iterator) r1
                    java.lang.Object r4 = r8.L$0
                    kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                    kotlin.ResultKt.throwOnFailure(r9)
                    r9 = r4
                    goto L46
                L1b:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L23:
                    int r1 = r8.I$0
                    java.lang.Object r4 = r8.L$1
                    java.util.Iterator r4 = (java.util.Iterator) r4
                    java.lang.Object r5 = r8.L$0
                    kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                    kotlin.ResultKt.throwOnFailure(r9)
                    r9 = r5
                    goto L67
                L32:
                    kotlin.ResultKt.throwOnFailure(r9)
                    java.lang.Object r9 = r8.L$0
                    kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                    kotlin.jvm.internal.Ref$IntRef r1 = r8.$remainingTime
                    int r1 = r1.element
                    r4 = 0
                    kotlin.ranges.IntProgression r1 = kotlin.ranges.RangesKt.downTo(r1, r4)
                    java.util.Iterator r1 = r1.iterator()
                L46:
                    boolean r4 = r1.hasNext()
                    if (r4 == 0) goto L7a
                    r4 = r1
                    kotlin.collections.IntIterator r4 = (kotlin.collections.IntIterator) r4
                    int r4 = r4.nextInt()
                    r8.L$0 = r9
                    r8.L$1 = r1
                    r8.I$0 = r4
                    r8.label = r3
                    r5 = 1000(0x3e8, double:4.94E-321)
                    java.lang.Object r5 = kotlinx.coroutines.DelayKt.delay(r5, r8)
                    if (r5 != r0) goto L64
                    goto L77
                L64:
                    r7 = r4
                    r4 = r1
                    r1 = r7
                L67:
                    java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
                    r8.L$0 = r9
                    r8.L$1 = r4
                    r8.label = r2
                    java.lang.Object r1 = r9.emit(r1, r8)
                    if (r1 != r0) goto L78
                L77:
                    return r0
                L78:
                    r1 = r4
                    goto L46
                L7a:
                    kotlin.Unit r9 = kotlin.Unit.INSTANCE
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: com.novelah.ext.ConvertExtKt.AnonymousClass1.C06211.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDown$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDown$1$2", f = "ConvertExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
            final /* synthetic */ CoroutineScope $$this$launch;
            final /* synthetic */ Function1<CoroutineScope, Unit> $start;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(Function1<? super CoroutineScope, Unit> function1, CoroutineScope coroutineScope, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$start = function1;
                this.$$this$launch = coroutineScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$start, this.$$this$launch, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$start.invoke(this.$$this$launch);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDown$1$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDown$1$3", f = "ConvertExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function0<Unit> $end;
            final /* synthetic */ Ref.IntRef $remainingTime;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(Ref.IntRef intRef, Function0<Unit> function0, Continuation<? super AnonymousClass3> continuation) {
                super(3, continuation);
                this.$remainingTime = intRef;
                this.$end = function0;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return new AnonymousClass3(this.$remainingTime, this.$end, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$remainingTime.element <= 0) {
                        this.$end.invoke();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDown$1$4, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDown$1$4", f = "ConvertExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
                anonymousClass4.L$0 = th;
                return anonymousClass4.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    ((Throwable) this.L$0).getMessage();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Ref.IntRef intRef, Function1<? super CoroutineScope, Unit> function1, Function0<Unit> function0, Function1<? super String, Unit> function12, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$remainingTime = intRef;
            this.$start = function1;
            this.$end = function0;
            this.$next = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$remainingTime, this.$start, this.$end, this.$next, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                Flow flowM12697catch = FlowKt.m12697catch(FlowKt.onCompletion(FlowKt.onStart(FlowKt.flow(new C06211(this.$remainingTime, null)), new AnonymousClass2(this.$start, (CoroutineScope) this.L$0, null)), new AnonymousClass3(this.$remainingTime, this.$end, null)), new AnonymousClass4(null));
                final Function1<String, Unit> function1 = this.$next;
                final Ref.IntRef intRef = this.$remainingTime;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.novelah.ext.ConvertExtKt.countDown.1.5
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(int i2, Continuation<? super Unit> continuation) {
                        function1.invoke(String.valueOf(i2));
                        intRef.element = i2;
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowM12697catch.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDownAll$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDownAll$1", f = "ConvertExt.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $end;
        final /* synthetic */ Function1<String, Unit> $next;
        final /* synthetic */ Ref.IntRef $remainingTime;
        final /* synthetic */ Function0<Unit> $start;
        int label;

        /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDownAll$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDownAll$1$1", f = "ConvertExt.kt", i = {0, 0, 1, 1}, l = {116, 117}, m = "invokeSuspend", n = {"$this$flow", "i", "$this$flow", "i"}, s = {"L$0", "I$0", "L$0", "I$0"})
        public static final class C06221 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.IntRef $remainingTime;
            int I$0;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06221(Ref.IntRef intRef, Continuation<? super C06221> continuation) {
                super(2, continuation);
                this.$remainingTime = intRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C06221 c06221 = new C06221(this.$remainingTime, continuation);
                c06221.L$0 = obj;
                return c06221;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
                return ((C06221) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
            
                if (kotlinx.coroutines.DelayKt.delay(1000, r8) != r0) goto L7;
             */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0057 -> B:7:0x0018). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r8.label
                    r2 = -1
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L2c
                    if (r1 == r4) goto L22
                    if (r1 != r3) goto L1a
                    int r1 = r8.I$0
                    java.lang.Object r5 = r8.L$0
                    kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                    kotlin.ResultKt.throwOnFailure(r9)
                L18:
                    r9 = r5
                    goto L5a
                L1a:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L22:
                    int r1 = r8.I$0
                    java.lang.Object r5 = r8.L$0
                    kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L4b
                L2c:
                    kotlin.ResultKt.throwOnFailure(r9)
                    java.lang.Object r9 = r8.L$0
                    kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                    kotlin.jvm.internal.Ref$IntRef r1 = r8.$remainingTime
                    int r1 = r1.element
                L37:
                    if (r2 >= r1) goto L5c
                    java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
                    r8.L$0 = r9
                    r8.I$0 = r1
                    r8.label = r4
                    java.lang.Object r5 = r9.emit(r5, r8)
                    if (r5 != r0) goto L4a
                    goto L59
                L4a:
                    r5 = r9
                L4b:
                    r8.L$0 = r5
                    r8.I$0 = r1
                    r8.label = r3
                    r6 = 1000(0x3e8, double:4.94E-321)
                    java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r6, r8)
                    if (r9 != r0) goto L18
                L59:
                    return r0
                L5a:
                    int r1 = r1 + r2
                    goto L37
                L5c:
                    kotlin.Unit r9 = kotlin.Unit.INSTANCE
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: com.novelah.ext.ConvertExtKt.C25441.C06221.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDownAll$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDownAll$1$2", f = "ConvertExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function0<Unit> $start;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$start = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$start, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$start.invoke();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDownAll$1$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDownAll$1$3", f = "ConvertExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function0<Unit> $end;
            final /* synthetic */ Ref.IntRef $remainingTime;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(Ref.IntRef intRef, Function0<Unit> function0, Continuation<? super AnonymousClass3> continuation) {
                super(3, continuation);
                this.$remainingTime = intRef;
                this.$end = function0;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return new AnonymousClass3(this.$remainingTime, this.$end, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$remainingTime.element <= 0) {
                        this.$end.invoke();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDownAll$1$4, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "e", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDownAll$1$4", f = "ConvertExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
                anonymousClass4.L$0 = th;
                return anonymousClass4.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    ((Throwable) this.L$0).getMessage();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C25441(Ref.IntRef intRef, Function0<Unit> function0, Function0<Unit> function02, Function1<? super String, Unit> function1, Continuation<? super C25441> continuation) {
            super(2, continuation);
            this.$remainingTime = intRef;
            this.$start = function0;
            this.$end = function02;
            this.$next = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25441(this.$remainingTime, this.$start, this.$end, this.$next, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25441) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                Flow flowM12697catch = FlowKt.m12697catch(FlowKt.onCompletion(FlowKt.onStart(FlowKt.flow(new C06221(this.$remainingTime, null)), new AnonymousClass2(this.$start, null)), new AnonymousClass3(this.$remainingTime, this.$end, null)), new AnonymousClass4(null));
                final Function1<String, Unit> function1 = this.$next;
                final Ref.IntRef intRef = this.$remainingTime;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.novelah.ext.ConvertExtKt.countDownAll.1.5
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(int i2, Continuation<? super Unit> continuation) {
                        function1.invoke(String.valueOf(i2));
                        intRef.element = i2;
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowM12697catch.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDownByLife$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDownByLife$1", f = "ConvertExt.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $end;
        final /* synthetic */ Function1<String, Unit> $next;
        final /* synthetic */ Function1<CoroutineScope, Unit> $start;
        final /* synthetic */ AppCompatActivity $this_countDownByLife;
        final /* synthetic */ int $time;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDownByLife$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDownByLife$1$1", f = "ConvertExt.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CoroutineScope $$this$launch;
            final /* synthetic */ Function0<Unit> $end;
            final /* synthetic */ Function1<String, Unit> $next;
            final /* synthetic */ Ref.IntRef $remainingTime;
            final /* synthetic */ Function1<CoroutineScope, Unit> $start;
            int label;

            /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDownByLife$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDownByLife$1$1$1", f = "ConvertExt.kt", i = {0, 0, 1}, l = {83, 84}, m = "invokeSuspend", n = {"$this$flow", "it", "$this$flow"}, s = {"L$0", "I$0", "L$0"})
            @SourceDebugExtension({"SMAP\nConvertExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConvertExt.kt\ncom/novelah/ext/ConvertExtKt$countDownByLife$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,319:1\n1863#2,2:320\n*S KotlinDebug\n*F\n+ 1 ConvertExt.kt\ncom/novelah/ext/ConvertExtKt$countDownByLife$1$1$1\n*L\n82#1:320,2\n*E\n"})
            public static final class C06241 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
                final /* synthetic */ Ref.IntRef $remainingTime;
                int I$0;
                private /* synthetic */ Object L$0;
                Object L$1;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C06241(Ref.IntRef intRef, Continuation<? super C06241> continuation) {
                    super(2, continuation);
                    this.$remainingTime = intRef;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C06241 c06241 = new C06241(this.$remainingTime, continuation);
                    c06241.L$0 = obj;
                    return c06241;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
                    return ((C06241) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0078 -> B:11:0x0046). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                    /*
                        r8 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r8.label
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L32
                        if (r1 == r3) goto L23
                        if (r1 != r2) goto L1b
                        java.lang.Object r1 = r8.L$1
                        java.util.Iterator r1 = (java.util.Iterator) r1
                        java.lang.Object r4 = r8.L$0
                        kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                        kotlin.ResultKt.throwOnFailure(r9)
                        r9 = r4
                        goto L46
                    L1b:
                        java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r9.<init>(r0)
                        throw r9
                    L23:
                        int r1 = r8.I$0
                        java.lang.Object r4 = r8.L$1
                        java.util.Iterator r4 = (java.util.Iterator) r4
                        java.lang.Object r5 = r8.L$0
                        kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                        kotlin.ResultKt.throwOnFailure(r9)
                        r9 = r5
                        goto L67
                    L32:
                        kotlin.ResultKt.throwOnFailure(r9)
                        java.lang.Object r9 = r8.L$0
                        kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                        kotlin.jvm.internal.Ref$IntRef r1 = r8.$remainingTime
                        int r1 = r1.element
                        r4 = 0
                        kotlin.ranges.IntProgression r1 = kotlin.ranges.RangesKt.downTo(r1, r4)
                        java.util.Iterator r1 = r1.iterator()
                    L46:
                        boolean r4 = r1.hasNext()
                        if (r4 == 0) goto L7a
                        r4 = r1
                        kotlin.collections.IntIterator r4 = (kotlin.collections.IntIterator) r4
                        int r4 = r4.nextInt()
                        r8.L$0 = r9
                        r8.L$1 = r1
                        r8.I$0 = r4
                        r8.label = r3
                        r5 = 1000(0x3e8, double:4.94E-321)
                        java.lang.Object r5 = kotlinx.coroutines.DelayKt.delay(r5, r8)
                        if (r5 != r0) goto L64
                        goto L77
                    L64:
                        r7 = r4
                        r4 = r1
                        r1 = r7
                    L67:
                        java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
                        r8.L$0 = r9
                        r8.L$1 = r4
                        r8.label = r2
                        java.lang.Object r1 = r9.emit(r1, r8)
                        if (r1 != r0) goto L78
                    L77:
                        return r0
                    L78:
                        r1 = r4
                        goto L46
                    L7a:
                        kotlin.Unit r9 = kotlin.Unit.INSTANCE
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.novelah.ext.ConvertExtKt.C25451.C06231.C06241.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDownByLife$1$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDownByLife$1$1$2", f = "ConvertExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
                final /* synthetic */ CoroutineScope $$this$launch;
                final /* synthetic */ Function1<CoroutineScope, Unit> $start;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public AnonymousClass2(Function1<? super CoroutineScope, Unit> function1, CoroutineScope coroutineScope, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.$start = function1;
                    this.$$this$launch = coroutineScope;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.$start, this.$$this$launch, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.$start.invoke(this.$$this$launch);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDownByLife$1$1$3, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDownByLife$1$1$3", f = "ConvertExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
                final /* synthetic */ Function0<Unit> $end;
                final /* synthetic */ Ref.IntRef $remainingTime;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(Ref.IntRef intRef, Function0<Unit> function0, Continuation<? super AnonymousClass3> continuation) {
                    super(3, continuation);
                    this.$remainingTime = intRef;
                    this.$end = function0;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                    return new AnonymousClass3(this.$remainingTime, this.$end, continuation).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (this.$remainingTime.element <= 0) {
                            this.$end.invoke();
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: renamed from: com.novelah.ext.ConvertExtKt$countDownByLife$1$1$4, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.novelah.ext.ConvertExtKt$countDownByLife$1$1$4", f = "ConvertExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;

                public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
                    super(3, continuation);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
                    anonymousClass4.L$0 = th;
                    return anonymousClass4.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        ((Throwable) this.L$0).getMessage();
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C06231(Ref.IntRef intRef, Function1<? super CoroutineScope, Unit> function1, CoroutineScope coroutineScope, Function0<Unit> function0, Function1<? super String, Unit> function12, Continuation<? super C06231> continuation) {
                super(2, continuation);
                this.$remainingTime = intRef;
                this.$start = function1;
                this.$$this$launch = coroutineScope;
                this.$end = function0;
                this.$next = function12;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C06231(this.$remainingTime, this.$start, this.$$this$launch, this.$end, this.$next, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C06231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                    Flow flowM12697catch = FlowKt.m12697catch(FlowKt.onCompletion(FlowKt.onStart(FlowKt.flow(new C06241(this.$remainingTime, null)), new AnonymousClass2(this.$start, this.$$this$launch, null)), new AnonymousClass3(this.$remainingTime, this.$end, null)), new AnonymousClass4(null));
                    final Function1<String, Unit> function1 = this.$next;
                    final Ref.IntRef intRef = this.$remainingTime;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.novelah.ext.ConvertExtKt.countDownByLife.1.1.5
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(int i2, Continuation<? super Unit> continuation) {
                            function1.invoke(String.valueOf(i2));
                            intRef.element = i2;
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (flowM12697catch.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C25451(int i, AppCompatActivity appCompatActivity, Function1<? super CoroutineScope, Unit> function1, Function0<Unit> function0, Function1<? super String, Unit> function12, Continuation<? super C25451> continuation) {
            super(2, continuation);
            this.$time = i;
            this.$this_countDownByLife = appCompatActivity;
            this.$start = function1;
            this.$end = function0;
            this.$next = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C25451 c25451 = new C25451(this.$time, this.$this_countDownByLife, this.$start, this.$end, this.$next, continuation);
            c25451.L$0 = obj;
            return c25451;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = this.$time;
                Lifecycle lifecycle = this.$this_countDownByLife.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                Lifecycle.State state = Lifecycle.State.RESUMED;
                C06231 c06231 = new C06231(intRef, this.$start, coroutineScope, this.$end, this.$next, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c06231, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public static final void animateHideLeftFull(@NotNull final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.animate().translationY(getScreenWidth(view) / 3).scaleX(0.8f).scaleY(0.8f).alpha(0.0f).setDuration(250L).withEndAction(new Runnable() { // from class: com.novelah.ext.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                view.setVisibility(4);
            }
        }).start();
    }

    public static final void animateShowRightFull(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
        view.animate().translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(400L).start();
    }

    @NotNull
    public static final Job countDown(@NotNull AppCompatActivity appCompatActivity, int i, @NotNull Function1<? super CoroutineScope, Unit> start, @NotNull Function1<? super String, Unit> next, @NotNull Function0<Unit> end) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(end, "end");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        return BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(appCompatActivity), null, null, new AnonymousClass1(intRef, start, end, next, null), 3, null);
    }

    public static /* synthetic */ Job countDown$default(AppCompatActivity appCompatActivity, int i, Function1 function1, Function1 function12, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 30;
        }
        return countDown(appCompatActivity, i, function1, function12, function0);
    }

    @NotNull
    public static final Job countDownAll(int i, @NotNull CoroutineScope scope, @NotNull Function0<Unit> start, @NotNull Function1<? super String, Unit> next, @NotNull Function0<Unit> end) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(end, "end");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        return BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C25441(intRef, start, end, next, null), 3, null);
    }

    public static /* synthetic */ Job countDownAll$default(int i, CoroutineScope coroutineScope, Function0 function0, Function1 function1, Function0 function02, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 30;
        }
        if ((i2 & 2) != 0) {
            coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
        }
        return countDownAll(i, coroutineScope, function0, function1, function02);
    }

    @NotNull
    public static final Job countDownByLife(@NotNull AppCompatActivity appCompatActivity, int i, @NotNull Function1<? super CoroutineScope, Unit> start, @NotNull Function1<? super String, Unit> next, @NotNull Function0<Unit> end) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(end, "end");
        return BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(appCompatActivity), null, null, new C25451(i, appCompatActivity, start, end, next, null), 3, null);
    }

    public static /* synthetic */ Job countDownByLife$default(AppCompatActivity appCompatActivity, int i, Function1 function1, Function1 function12, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 30;
        }
        return countDownByLife(appCompatActivity, i, function1, function12, function0);
    }

    public static final int dp2px(@NotNull Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final float getScreenWidth(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getResources().getDisplayMetrics().widthPixels;
    }

    public static final int measureHeightForWidth(@NotNull TextView textView, int i, @NotNull String textStr) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(textStr, "textStr");
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        textView.setText(textStr);
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        return textView.getMeasuredHeight();
    }

    public static final void preMeasure(@NotNull ShortVideoPlay shortVideoPlay, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(shortVideoPlay, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (shortVideoPlay.measureHeight > 0) {
            return;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(2131165546);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(2131165457);
        TextView textView = new TextView(context);
        textView.setTextSize(resources.getDimension(2131166691) / resources.getDisplayMetrics().scaledDensity);
        textView.setMaxLines(2);
        String playletName = shortVideoPlay.getPlayletName();
        if (playletName == null) {
            playletName = "";
        }
        int iMeasureHeightForWidth = measureHeightForWidth(textView, dimensionPixelSize2, playletName);
        List<PlayletTag> playletTagList = shortVideoPlay.getPlayletTagList();
        shortVideoPlay.measureHeight = dimensionPixelSize + iMeasureHeightForWidth + ((playletTagList == null || !(playletTagList.isEmpty() ^ true)) ? 0 : resources.getDimensionPixelSize(2131165563)) + resources.getDimensionPixelSize(2131165607);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void setEndIconText(@org.jetbrains.annotations.NotNull final android.widget.TextView r9, @org.jetbrains.annotations.NotNull final java.lang.String r10, final int r11, final int r12, final int r13, final int r14) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.ext.ConvertExtKt.setEndIconText(android.widget.TextView, java.lang.String, int, int, int, int):void");
    }

    public static /* synthetic */ void setEndIconText$default(TextView textView, String str, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            i2 = 2;
        }
        int i6 = i2;
        int i7 = (i5 & 8) != 0 ? 16 : i3;
        if ((i5 & 16) != 0) {
            i4 = 4;
        }
        setEndIconText(textView, str, i, i6, i7, i4);
    }
}
