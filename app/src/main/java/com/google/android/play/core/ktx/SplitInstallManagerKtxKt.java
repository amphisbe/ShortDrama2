package com.google.android.play.core.ktx;

import LI1.I1I;
import LI1.IL;
import LI1.IL1Iii;
import LI1.ILil;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import androidx.core.os.LocaleListCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.smartdigimkt.x.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ContextKt;
import org.greenrobot.osgi.framework.BundlePermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\f\u001a+\u0010\u0005\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001aû\u0001\u0010\u0016\u001a\u00020\u00152\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001b\u001a\u00020\t*\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a%\u0010\u001e\u001a\u00020\t*\u00020\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a%\u0010!\u001a\u00020\t*\u00020\u00182\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020 0\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b!\u0010\u001f\u001a%\u0010\"\u001a\u00020\t*\u00020\u00182\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020 0\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\"\u0010\u001f\u001a%\u0010#\u001a\u00020\t*\u00020\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b#\u0010\u001f\u001a7\u0010$\u001a\u00020\u0019*\u00020\u00182\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010&\u001a\u00020\b*\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\b&\u0010\u001c\u001a\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\u0000*\u00020\u0018H\u0086@ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a7\u0010-\u001a\u00028\u0000\"\u0004\b\u0000\u0010)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0,H\u0080@ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001a\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\b0/*\u00020\u0018¢\u0006\u0004\b0\u00101\u001a)\u00107\u001a\u000206*\u00020\u00182\u0006\u00102\u001a\u00020\b2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u0019¢\u0006\u0004\b7\u00108\u001a'\u0010<\u001a\u000206\"\u0004\b\u0000\u00109*\b\u0012\u0004\u0012\u00028\u00000:2\u0006\u0010;\u001a\u00028\u0000H\u0000¢\u0006\u0004\b<\u0010=\"\u0016\u0010@\u001a\u00020\u0019*\u00020\b8Ç\u0002¢\u0006\u0006\u001a\u0004\b>\u0010?\"\u0016\u0010\u001a\u001a\u00020\u0019*\u00020\b8Æ\u0002¢\u0006\u0006\u001a\u0004\bA\u0010?\"\u0016\u0010C\u001a\u00020\u0019*\u00020\b8Ç\u0002¢\u0006\u0006\u001a\u0004\bB\u0010?\"\u0016\u0010G\u001a\u00020D*\u00020\b8Æ\u0002¢\u0006\u0006\u001a\u0004\bE\u0010F\"\u0016\u0010I\u001a\u00020D*\u00020\b8Æ\u0002¢\u0006\u0006\u001a\u0004\bH\u0010F\"\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\u00020\b8Æ\u0002¢\u0006\u0006\u001a\u0004\bJ\u0010K\"\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\u00020\b8Æ\u0002¢\u0006\u0006\u001a\u0004\bL\u0010K\"\u0016\u0010O\u001a\u000206*\u00020\b8Æ\u0002¢\u0006\u0006\u001a\u0004\bM\u0010N\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006P"}, d2 = {"", "", "modules", "languages", "LLI1/ILil;", "buildSplitInstallRequest", "(Ljava/util/List;Ljava/util/List;)LLI1/ILil;", "Lkotlin/Function1;", "LLI1/I1I;", "", "onRequiresConfirmation", "onInstalled", "onFailed", "onPending", "onDownloaded", "onDownloading", "onInstalling", "onCanceling", "onCanceled", "onNonTerminalStatus", "onTerminalStatus", "LLI1/I丨L;", "SplitInstallStateUpdatedListener", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LLI1/I丨L;", "LLI1/IL1Iii;", "", "sessionId", "requestCancelInstall", "(LLI1/IL1Iii;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "moduleNames", "requestDeferredInstall", "(LLI1/IL1Iii;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/Locale;", "requestDeferredLanguageInstall", "requestDeferredLanguageUninstall", "requestDeferredUninstall", "requestInstall", "(LLI1/IL1Iii;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestSessionState", "requestSessionStates", "(LLI1/IL1Iii;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lcom/google/android/gms/tasks/Task;", "task", "Lkotlin/Function0;", "runTask", "(Lcom/google/android/gms/tasks/Task;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/Flow;", "requestProgressFlow", "(LLI1/IL1Iii;)Lkotlinx/coroutines/flow/Flow;", "sessionState", "Landroidx/fragment/app/Fragment;", BundlePermission.FRAGMENT, "requestCode", "", "startConfirmationDialogForResult", "(LLI1/IL1Iii;LLI1/I1I;Landroidx/fragment/app/Fragment;I)Z", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/SendChannel;", "element", "tryOffer", "(Lkotlinx/coroutines/channels/SendChannel;Ljava/lang/Object;)Z", "getErrorCode", "(LLI1/I1I;)I", "errorCode", "getSessionId", "getStatus", "status", "", "getBytesDownloaded", "(LLI1/I1I;)J", "bytesDownloaded", "getTotalBytesToDownload", "totalBytesToDownload", "getLanguages", "(LLI1/I1I;)Ljava/util/List;", "getModuleNames", "getHasTerminalStatus", "(LLI1/I1I;)Z", "hasTerminalStatus", "java.com.google.android.apps.play.store.sdk.playcore.ktx_playcore_feature_delivery_ktx"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SplitInstallManagerKtxKt {

    /* JADX INFO: renamed from: com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestInstall$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.google.android.play.core.ktx.SplitInstallManagerKtxKt", f = "SplitInstallManagerKtx.kt", i = {}, l = {46}, m = "requestInstall", n = {}, s = {})
    public static final class C19841 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C19841(Continuation<? super C19841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SplitInstallManagerKtxKt.requestInstall(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestProgressFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/ProducerScope;", "LLI1/I1I;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/ProducerScope;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestProgressFlow$1", f = "SplitInstallManagerKtx.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    public static final class C19851 extends SuspendLambda implements Function2<ProducerScope<? super I1I>, Continuation<? super Unit>, Object> {
        final /* synthetic */ IL1Iii $this_requestProgressFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestProgressFlow$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "LLI1/I1I;", "sessionList", "", "onSuccess", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public static final class C03971<TResult> implements OnSuccessListener {
            final /* synthetic */ ProducerScope<I1I> $$this$callbackFlow;
            final /* synthetic */ Set<Integer> $sessionsAlreadyOffered;

            /* JADX WARN: Multi-variable type inference failed */
            public C03971(Set<Integer> set, ProducerScope<? super I1I> producerScope) {
                this.$sessionsAlreadyOffered = set;
                this.$$this$callbackFlow = producerScope;
            }

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(@NotNull List<? extends I1I> sessionList) {
                Intrinsics.checkNotNullParameter(sessionList, "sessionList");
                Set<Integer> set = this.$sessionsAlreadyOffered;
                ArrayList arrayList = new ArrayList();
                for (Object obj : sessionList) {
                    if (!set.contains(Integer.valueOf(((I1I) obj).mo1811iILLL1()))) {
                        arrayList.add(obj);
                    }
                }
                ProducerScope<I1I> producerScope = this.$$this$callbackFlow;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    SplitInstallManagerKtxKt.tryOffer(producerScope, (I1I) it.next());
                }
            }
        }

        /* JADX INFO: renamed from: com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestProgressFlow$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", g.A, "Ljava/lang/Exception;", "onFailure"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class AnonymousClass2 implements OnFailureListener {
            final /* synthetic */ ProducerScope<I1I> $$this$callbackFlow;

            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(ProducerScope<? super I1I> producerScope) {
                this.$$this$callbackFlow = producerScope;
            }

            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(@NotNull Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.$$this$callbackFlow.close(exception);
            }
        }

        /* JADX INFO: renamed from: com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestProgressFlow$1$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class AnonymousClass3 extends Lambda implements Function0<Unit> {
            final /* synthetic */ IL $globalSessionListener;
            final /* synthetic */ IL1Iii $this_requestProgressFlow;

            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(IL1Iii iL1Iii, IL il2) {
                super(0);
                this.$globalSessionListener = il2;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                throw null;
            }
        }

        public C19851(IL1Iii iL1Iii, Continuation<? super C19851> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C19851 c19851 = new C19851(null, continuation);
            c19851.L$0 = obj;
            return c19851;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull ProducerScope<? super I1I> producerScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C19851) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            new IL() { // from class: com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestProgressFlow$1$globalSessionListener$1
                @Override // I1i1LL1.iILLL1
                public final void onStateUpdate(@NotNull I1I state) {
                    Intrinsics.checkNotNullParameter(state, "state");
                    linkedHashSet.add(Integer.valueOf(state.mo1811iILLL1()));
                    SplitInstallManagerKtxKt.tryOffer(producerScope, state);
                }
            };
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestSessionState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.google.android.play.core.ktx.SplitInstallManagerKtxKt", f = "SplitInstallManagerKtx.kt", i = {}, l = {120}, m = "requestSessionState", n = {}, s = {})
    public static final class C19861 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C19861(Continuation<? super C19861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SplitInstallManagerKtxKt.requestSessionState(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestSessionStates$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.google.android.play.core.ktx.SplitInstallManagerKtxKt", f = "SplitInstallManagerKtx.kt", i = {}, l = {94}, m = "requestSessionStates", n = {}, s = {})
    public static final class C19871 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C19871(Continuation<? super C19871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SplitInstallManagerKtxKt.requestSessionStates(null, this);
        }
    }

    @NotNull
    public static final IL SplitInstallStateUpdatedListener(@NotNull final Function1<? super I1I, Unit> onRequiresConfirmation, @NotNull final Function1<? super I1I, Unit> onInstalled, @NotNull final Function1<? super I1I, Unit> onFailed, @NotNull final Function1<? super I1I, Unit> onPending, @NotNull final Function1<? super I1I, Unit> onDownloaded, @NotNull final Function1<? super I1I, Unit> onDownloading, @NotNull final Function1<? super I1I, Unit> onInstalling, @NotNull final Function1<? super I1I, Unit> onCanceling, @NotNull final Function1<? super I1I, Unit> onCanceled, @NotNull final Function1<? super I1I, Unit> onNonTerminalStatus, @NotNull final Function1<? super I1I, Unit> onTerminalStatus) {
        Intrinsics.checkNotNullParameter(onRequiresConfirmation, "onRequiresConfirmation");
        Intrinsics.checkNotNullParameter(onInstalled, "onInstalled");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Intrinsics.checkNotNullParameter(onPending, "onPending");
        Intrinsics.checkNotNullParameter(onDownloaded, "onDownloaded");
        Intrinsics.checkNotNullParameter(onDownloading, "onDownloading");
        Intrinsics.checkNotNullParameter(onInstalling, "onInstalling");
        Intrinsics.checkNotNullParameter(onCanceling, "onCanceling");
        Intrinsics.checkNotNullParameter(onCanceled, "onCanceled");
        Intrinsics.checkNotNullParameter(onNonTerminalStatus, "onNonTerminalStatus");
        Intrinsics.checkNotNullParameter(onTerminalStatus, "onTerminalStatus");
        return new IL() { // from class: com.google.android.play.core.ktx.SplitInstallManagerKtxKt.SplitInstallStateUpdatedListener.10
            @Override // I1i1LL1.iILLL1
            public final void onStateUpdate(@NotNull I1I state) {
                Intrinsics.checkNotNullParameter(state, "state");
                switch (state.mo1808IiL()) {
                    case 0:
                    case 6:
                        onFailed.invoke(state);
                        break;
                    case 1:
                        onPending.invoke(state);
                        break;
                    case 2:
                        onDownloading.invoke(state);
                        break;
                    case 3:
                        onDownloaded.invoke(state);
                        break;
                    case 4:
                        onInstalling.invoke(state);
                        break;
                    case 5:
                        onInstalled.invoke(state);
                        break;
                    case 7:
                        onCanceled.invoke(state);
                        break;
                    case 8:
                        onRequiresConfirmation.invoke(state);
                        break;
                    case 9:
                        onCanceling.invoke(state);
                        break;
                }
                if (state.I1I()) {
                    onTerminalStatus.invoke(state);
                } else {
                    onNonTerminalStatus.invoke(state);
                }
            }
        };
    }

    public static final long getBytesDownloaded(@NotNull I1I i1i) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        return i1i.IL1Iii();
    }

    public static final int getErrorCode(@NotNull I1I i1i) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        return i1i.ILil();
    }

    public static final boolean getHasTerminalStatus(@NotNull I1I i1i) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        return i1i.I1I();
    }

    @NotNull
    public static final List<String> getLanguages(@NotNull I1I i1i) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        List<String> listM1807IL = i1i.m1807IL();
        Intrinsics.checkNotNullExpressionValue(listM1807IL, "languages()");
        return listM1807IL;
    }

    @NotNull
    public static final List<String> getModuleNames(@NotNull I1I i1i) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        List<String> listIlil = i1i.Ilil();
        Intrinsics.checkNotNullExpressionValue(listIlil, "moduleNames()");
        return listIlil;
    }

    public static final int getSessionId(@NotNull I1I i1i) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        return i1i.mo1811iILLL1();
    }

    public static final int getStatus(@NotNull I1I i1i) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        return i1i.mo1808IiL();
    }

    public static final long getTotalBytesToDownload(@NotNull I1I i1i) {
        Intrinsics.checkNotNullParameter(i1i, "<this>");
        return i1i.mo1810L11I();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object requestInstall(@org.jetbrains.annotations.NotNull LI1.IL1Iii r4, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r5, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Integer> r7) {
        /*
            boolean r0 = r7 instanceof com.google.android.play.core.ktx.SplitInstallManagerKtxKt.C19841
            if (r0 == 0) goto L13
            r0 = r7
            com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestInstall$1 r0 = (com.google.android.play.core.ktx.SplitInstallManagerKtxKt.C19841) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestInstall$1 r0 = new com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestInstall$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4c
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            LI1.ILil r5 = buildSplitInstallRequest(r5, r6)
            com.google.android.gms.tasks.Task r4 = r4.m1815IiL(r5)
            java.lang.String r5 = "startInstall(buildSplitI…uest(modules, languages))"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            r0.label = r3
            r5 = 0
            r6 = 2
            java.lang.Object r7 = runTask$default(r4, r5, r0, r6, r5)
            if (r7 != r1) goto L4c
            return r1
        L4c:
            java.lang.String r4 = "runTask(startInstall(bui…est(modules, languages)))"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.ktx.SplitInstallManagerKtxKt.requestInstall(LI1.IL1Iii, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object requestInstall$default(IL1Iii iL1Iii, List list, List list2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return requestInstall(iL1Iii, list, list2, continuation);
    }

    @NotNull
    public static final Flow<I1I> requestProgressFlow(@NotNull IL1Iii iL1Iii) {
        Intrinsics.checkNotNullParameter(iL1Iii, "<this>");
        return FlowKt__ContextKt.buffer$default(FlowKt.callbackFlow(new C19851(iL1Iii, null)), Integer.MAX_VALUE, null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object requestSessionState(@org.jetbrains.annotations.NotNull LI1.IL1Iii r4, int r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super LI1.I1I> r6) {
        /*
            boolean r0 = r6 instanceof com.google.android.play.core.ktx.SplitInstallManagerKtxKt.C19861
            if (r0 == 0) goto L13
            r0 = r6
            com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestSessionState$1 r0 = (com.google.android.play.core.ktx.SplitInstallManagerKtxKt.C19861) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestSessionState$1 r0 = new com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestSessionState$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L48
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.google.android.gms.tasks.Task r4 = r4.m1816iILLL1(r5)
            java.lang.String r5 = "getSessionState(sessionId)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            r0.label = r3
            r5 = 0
            r6 = 2
            java.lang.Object r6 = runTask$default(r4, r5, r0, r6, r5)
            if (r6 != r1) goto L48
            return r1
        L48:
            java.lang.String r4 = "runTask(getSessionState(sessionId))"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.ktx.SplitInstallManagerKtxKt.requestSessionState(LI1.IL1Iii, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object requestSessionStates(@org.jetbrains.annotations.NotNull LI1.IL1Iii r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<? extends LI1.I1I>> r5) {
        /*
            boolean r0 = r5 instanceof com.google.android.play.core.ktx.SplitInstallManagerKtxKt.C19871
            if (r0 == 0) goto L13
            r0 = r5
            com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestSessionStates$1 r0 = (com.google.android.play.core.ktx.SplitInstallManagerKtxKt.C19871) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestSessionStates$1 r0 = new com.google.android.play.core.ktx.SplitInstallManagerKtxKt$requestSessionStates$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L48
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.google.android.gms.tasks.Task r4 = r4.m1817lLi1LL()
            java.lang.String r5 = "sessionStates"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            r0.label = r3
            r5 = 0
            r2 = 2
            java.lang.Object r5 = runTask$default(r4, r5, r0, r2, r5)
            if (r5 != r1) goto L48
            return r1
        L48:
            java.lang.String r4 = "runTask(sessionStates)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.ktx.SplitInstallManagerKtxKt.requestSessionStates(LI1.IL1Iii, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public static final <T> Object runTask(@NotNull Task<T> task, @NotNull final Function0<Unit> function0, @NotNull Continuation<? super T> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.google.android.play.core.ktx.SplitInstallManagerKtxKt$runTask$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th) {
                function0.invoke();
            }
        });
        if (!task.isComplete()) {
            task.addOnSuccessListener(new OnSuccessListener() { // from class: com.google.android.play.core.ktx.SplitInstallManagerKtxKt$runTask$3$2
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(T t) {
                    cancellableContinuationImpl.resumeWith(Result.m11159constructorimpl(t));
                }
            });
            task.addOnFailureListener(new OnFailureListener() { // from class: com.google.android.play.core.ktx.SplitInstallManagerKtxKt$runTask$3$3
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(@NotNull Exception exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    cancellableContinuationImpl.resumeWith(Result.m11159constructorimpl(ResultKt.createFailure(exception)));
                }
            });
        } else if (task.isSuccessful()) {
            cancellableContinuationImpl.resumeWith(Result.m11159constructorimpl(task.getResult()));
        } else {
            Exception exception = task.getException();
            Intrinsics.checkNotNull(exception);
            cancellableContinuationImpl.resumeWith(Result.m11159constructorimpl(ResultKt.createFailure(exception)));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static /* synthetic */ Object runTask$default(Task task, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new Function0<Unit>() { // from class: com.google.android.play.core.ktx.SplitInstallManagerKtxKt.runTask.2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }
        return runTask(task, function0, continuation);
    }

    public static final boolean startConfirmationDialogForResult(@NotNull IL1Iii iL1Iii, @NotNull I1I sessionState, @NotNull final Fragment fragment, int i) {
        Intrinsics.checkNotNullParameter(iL1Iii, "<this>");
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return iL1Iii.ILil(sessionState, new illl.IL1Iii() { // from class: com.google.android.play.core.ktx.SplitInstallManagerKtxKt.startConfirmationDialogForResult.1
            public final void startIntentSenderForResult(@NotNull IntentSender p0, int i2, @Nullable Intent intent, int i3, int i4, int i5, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
                Intrinsics.checkNotNullParameter(p0, "p0");
                fragment.startIntentSenderForResult(p0, i2, intent, i3, i4, i5, bundle);
            }
        }, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <E> boolean tryOffer(@NotNull SendChannel<? super E> sendChannel, E e) {
        Intrinsics.checkNotNullParameter(sendChannel, "<this>");
        return ChannelResult.m12689isSuccessimpl(sendChannel.mo12668trySendJP2dKIU(e));
    }

    private static final ILil buildSplitInstallRequest(List<String> list, List<String> list2) {
        ILil.IL1Iii IL1Iii2 = ILil.IL1Iii();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            IL1Iii2.ILil((String) it.next());
        }
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            IL1Iii2.IL1Iii(LocaleListCompat.forLanguageTags((String) it2.next()).get(0));
        }
        ILil iLilI1I = IL1Iii2.I1I();
        Intrinsics.checkNotNullExpressionValue(iLilI1I, "newBuilder()\n    .apply …(0)) }\n    }\n    .build()");
        return iLilI1I;
    }

    @Nullable
    public static final Object requestCancelInstall(@NotNull IL1Iii iL1Iii, int i, @NotNull Continuation<? super Unit> continuation) {
        Task taskIlil = iL1Iii.Ilil(i);
        Intrinsics.checkNotNullExpressionValue(taskIlil, "cancelInstall(sessionId)");
        Object objRunTask$default = runTask$default(taskIlil, null, continuation, 2, null);
        if (objRunTask$default == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objRunTask$default;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public static final Object requestDeferredInstall(@NotNull IL1Iii iL1Iii, @NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
        Task taskI1I = iL1Iii.I1I(list);
        Intrinsics.checkNotNullExpressionValue(taskI1I, "deferredInstall(moduleNames)");
        Object objRunTask$default = runTask$default(taskI1I, null, continuation, 2, null);
        if (objRunTask$default == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objRunTask$default;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public static final Object requestDeferredLanguageInstall(@NotNull IL1Iii iL1Iii, @NotNull List<Locale> list, @NotNull Continuation<? super Unit> continuation) {
        Task taskM1814IL = iL1Iii.m1814IL(list);
        Intrinsics.checkNotNullExpressionValue(taskM1814IL, "deferredLanguageInstall(languages)");
        Object objRunTask$default = runTask$default(taskM1814IL, null, continuation, 2, null);
        if (objRunTask$default == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objRunTask$default;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public static final Object requestDeferredLanguageUninstall(@NotNull IL1Iii iL1Iii, @NotNull List<Locale> list, @NotNull Continuation<? super Unit> continuation) {
        Task taskIL1Iii = iL1Iii.IL1Iii(list);
        Intrinsics.checkNotNullExpressionValue(taskIL1Iii, "deferredLanguageUninstall(languages)");
        Object objRunTask$default = runTask$default(taskIL1Iii, null, continuation, 2, null);
        if (objRunTask$default == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objRunTask$default;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public static final Object requestDeferredUninstall(@NotNull IL1Iii iL1Iii, @NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
        Task taskI1I = iL1Iii.I1I(list);
        Intrinsics.checkNotNullExpressionValue(taskI1I, "deferredInstall(moduleNames)");
        Object objRunTask$default = runTask$default(taskI1I, null, continuation, 2, null);
        if (objRunTask$default == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objRunTask$default;
        }
        return Unit.INSTANCE;
    }
}
