package com.google.firebase.firestore.ktx;

import com.google.firebase.firestore.C2065ILl;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.IL1Iii;
import com.google.firebase.firestore.ILL;
import com.google.firebase.firestore.ILil;
import com.google.firebase.firestore.IiL;
import com.google.firebase.firestore.LlLI1;
import com.google.firebase.firestore.MetadataChanges;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.iIi1;
import com.google.firebase.firestore.lIiI;
import com.google.firebase.firestore.lIlii;
import com.google.firebase.firestore.lLi1LL;
import com.google.firebase.firestore.llL1ii;
import com.google.firebase.ktx.Firebase;
import com.google.firebase.lLi1LL;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p221LIL1li.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\t\u001a\u001e\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\n\u0018\u0001*\u00020\u000bH\u0087\b¢\u0006\u0004\b\f\u0010\r\u001a&\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\n\u0018\u0001*\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0087\b¢\u0006\u0004\b\f\u0010\u0010\u001a&\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\n\u0018\u0001*\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a.\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\n\u0018\u0001*\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0087\b¢\u0006\u0004\b\u0012\u0010\u0014\u001a&\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\n\u0018\u0001*\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0087\b¢\u0006\u0004\b\u0012\u0010\u0017\u001a.\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\n\u0018\u0001*\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000eH\u0087\b¢\u0006\u0004\b\u0012\u0010\u0018\u001a \u0010\f\u001a\u00028\u0000\"\n\b\u0000\u0010\n\u0018\u0001*\u00020\u0019*\u00020\u001aH\u0087\b¢\u0006\u0004\b\f\u0010\u001b\u001a(\u0010\f\u001a\u00028\u0000\"\n\b\u0000\u0010\n\u0018\u0001*\u00020\u0019*\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u000eH\u0087\b¢\u0006\u0004\b\f\u0010\u001c\u001a&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e\"\n\b\u0000\u0010\n\u0018\u0001*\u00020\u0019*\u00020\u001dH\u0087\b¢\u0006\u0004\b\u001f\u0010 \u001a.\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e\"\n\b\u0000\u0010\n\u0018\u0001*\u00020\u0019*\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u000eH\u0087\b¢\u0006\u0004\b\u001f\u0010!\u001a(\u0010(\u001a\u00020'2\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\"¢\u0006\u0002\b%H\u0007¢\u0006\u0004\b(\u0010)\u001a&\u0010,\u001a\u00020+2\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020$0\"¢\u0006\u0002\b%¢\u0006\u0004\b,\u0010-\u001a&\u00100\u001a\u00020/2\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020$0\"¢\u0006\u0002\b%¢\u0006\u0004\b0\u00101\u001a&\u00104\u001a\u0002032\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020$0\"¢\u0006\u0002\b%¢\u0006\u0004\b4\u00105\u001a&\u00108\u001a\u0002072\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020$0\"¢\u0006\u0002\b%¢\u0006\u0004\b8\u00109\u001a#\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000b0=*\u00020:2\b\b\u0002\u0010<\u001a\u00020;H\u0007¢\u0006\u0004\b>\u0010?\u001a#\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001d0=*\u00020@2\b\b\u0002\u0010<\u001a\u00020;H\u0007¢\u0006\u0004\b>\u0010A\u001a6\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001e0=\"\n\b\u0000\u0010\n\u0018\u0001*\u00020\u0019*\u00020@2\b\b\u0002\u0010<\u001a\u00020;H\u0087\b¢\u0006\u0004\bB\u0010A\u001a2\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000=\"\n\b\u0000\u0010\n\u0018\u0001*\u00020\u0019*\u00020:2\b\b\u0002\u0010<\u001a\u00020;H\u0087\b¢\u0006\u0004\bB\u0010?\"\u0015\u0010\u0004\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lcom/google/firebase/ktx/Firebase;", "Lcom/google/firebase/l丨Li1LL;", "app", "Lcom/google/firebase/firestore/FirebaseFirestore;", "firestore", "(Lcom/google/firebase/ktx/Firebase;Lcom/google/firebase/l丨Li1LL;)Lcom/google/firebase/firestore/FirebaseFirestore;", "", "database", "(Lcom/google/firebase/ktx/Firebase;Lcom/google/firebase/l丨Li1LL;Ljava/lang/String;)Lcom/google/firebase/firestore/FirebaseFirestore;", "(Lcom/google/firebase/ktx/Firebase;Ljava/lang/String;)Lcom/google/firebase/firestore/FirebaseFirestore;", "T", "Lcom/google/firebase/firestore/DocumentSnapshot;", "toObject", "(Lcom/google/firebase/firestore/DocumentSnapshot;)Ljava/lang/Object;", "Lcom/google/firebase/firestore/DocumentSnapshot$ServerTimestampBehavior;", "serverTimestampBehavior", "(Lcom/google/firebase/firestore/DocumentSnapshot;Lcom/google/firebase/firestore/DocumentSnapshot$ServerTimestampBehavior;)Ljava/lang/Object;", "field", "getField", "(Lcom/google/firebase/firestore/DocumentSnapshot;Ljava/lang/String;)Ljava/lang/Object;", "(Lcom/google/firebase/firestore/DocumentSnapshot;Ljava/lang/String;Lcom/google/firebase/firestore/DocumentSnapshot$ServerTimestampBehavior;)Ljava/lang/Object;", "Lcom/google/firebase/firestore/ILil;", "fieldPath", "(Lcom/google/firebase/firestore/DocumentSnapshot;Lcom/google/firebase/firestore/ILil;)Ljava/lang/Object;", "(Lcom/google/firebase/firestore/DocumentSnapshot;Lcom/google/firebase/firestore/ILil;Lcom/google/firebase/firestore/DocumentSnapshot$ServerTimestampBehavior;)Ljava/lang/Object;", "", "Lcom/google/firebase/firestore/lI丨lii;", "(Lcom/google/firebase/firestore/lI丨lii;)Ljava/lang/Object;", "(Lcom/google/firebase/firestore/lI丨lii;Lcom/google/firebase/firestore/DocumentSnapshot$ServerTimestampBehavior;)Ljava/lang/Object;", "Lcom/google/firebase/firestore/iIi1;", "", "toObjects", "(Lcom/google/firebase/firestore/iIi1;)Ljava/util/List;", "(Lcom/google/firebase/firestore/iIi1;Lcom/google/firebase/firestore/DocumentSnapshot$ServerTimestampBehavior;)Ljava/util/List;", "Lkotlin/Function1;", "Lcom/google/firebase/firestore/l丨Li1LL$ILil;", "", "Lkotlin/ExtensionFunctionType;", "init", "Lcom/google/firebase/firestore/l丨Li1LL;", "firestoreSettings", "(Lkotlin/jvm/functions/Function1;)Lcom/google/firebase/firestore/l丨Li1LL;", "Lcom/google/firebase/firestore/lIi丨I$ILil;", "Lcom/google/firebase/firestore/lIi丨I;", "memoryCacheSettings", "(Lkotlin/jvm/functions/Function1;)Lcom/google/firebase/firestore/lIi丨I;", "Lcom/google/firebase/firestore/IL丨丨l$ILil;", "Lcom/google/firebase/firestore/IL丨丨l;", "memoryEagerGcSettings", "(Lkotlin/jvm/functions/Function1;)Lcom/google/firebase/firestore/IL丨丨l;", "Lcom/google/firebase/firestore/LlLI1$ILil;", "Lcom/google/firebase/firestore/LlLI1;", "memoryLruGcSettings", "(Lkotlin/jvm/functions/Function1;)Lcom/google/firebase/firestore/LlLI1;", "Lcom/google/firebase/firestore/ll丨L1ii$ILil;", "Lcom/google/firebase/firestore/ll丨L1ii;", "persistentCacheSettings", "(Lkotlin/jvm/functions/Function1;)Lcom/google/firebase/firestore/ll丨L1ii;", "Lcom/google/firebase/firestore/IL1Iii;", "Lcom/google/firebase/firestore/MetadataChanges;", "metadataChanges", "Lkotlinx/coroutines/flow/Flow;", "snapshots", "(Lcom/google/firebase/firestore/IL1Iii;Lcom/google/firebase/firestore/MetadataChanges;)Lkotlinx/coroutines/flow/Flow;", "Lcom/google/firebase/firestore/Query;", "(Lcom/google/firebase/firestore/Query;Lcom/google/firebase/firestore/MetadataChanges;)Lkotlinx/coroutines/flow/Flow;", "dataObjects", "getFirestore", "(Lcom/google/firebase/ktx/Firebase;)Lcom/google/firebase/firestore/FirebaseFirestore;", "com.google.firebase-firebase-firestore"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFirestore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firestore.kt\ncom/google/firebase/firestore/ktx/FirestoreKt\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,494:1\n53#2:495\n55#2:499\n53#2:500\n55#2:504\n53#2:505\n55#2:512\n50#3:496\n55#3:498\n50#3:501\n55#3:503\n50#3,6:506\n107#4:497\n107#4:502\n*S KotlinDebug\n*F\n+ 1 Firestore.kt\ncom/google/firebase/firestore/ktx/FirestoreKt\n*L\n470#1:495\n470#1:499\n493#1:500\n493#1:504\n493#1:505\n493#1:512\n470#1:496\n470#1:498\n493#1:501\n493#1:503\n493#1:506,6\n470#1:497\n493#1:502\n*E\n"})
public final class FirestoreKt {

    /* JADX INFO: renamed from: com.google.firebase.firestore.ktx.FirestoreKt$snapshots$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/google/firebase/firestore/DocumentSnapshot;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.google.firebase.firestore.ktx.FirestoreKt$snapshots$1", f = "Firestore.kt", i = {}, l = {412}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super DocumentSnapshot>, Continuation<? super Unit>, Object> {
        final /* synthetic */ MetadataChanges $metadataChanges;
        final /* synthetic */ IL1Iii $this_snapshots;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.google.firebase.firestore.ktx.FirestoreKt$snapshots$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class C04581 extends Lambda implements Function0<Unit> {
            final /* synthetic */ ILL $registration;

            public C04581(ILL ill) {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                throw null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IL1Iii iL1Iii, MetadataChanges metadataChanges, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$metadataChanges = metadataChanges;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.$metadataChanges, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        private static final void invokeSuspend$lambda$0(ProducerScope producerScope, DocumentSnapshot documentSnapshot, FirebaseFirestoreException firebaseFirestoreException) {
            if (firebaseFirestoreException != null) {
                CoroutineScopeKt.cancel(producerScope, "Error getting DocumentReference snapshot", firebaseFirestoreException);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull ProducerScope<? super DocumentSnapshot> producerScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Executor executor = IL.f33392IL1Iii;
            new IiL(producerScope);
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.firestore.ktx.FirestoreKt$snapshots$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/google/firebase/firestore/iIi1;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/ProducerScope;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.google.firebase.firestore.ktx.FirestoreKt$snapshots$2", f = "Firestore.kt", i = {}, l = {445}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ProducerScope<? super iIi1>, Continuation<? super Unit>, Object> {
        final /* synthetic */ MetadataChanges $metadataChanges;
        final /* synthetic */ Query $this_snapshots;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.google.firebase.firestore.ktx.FirestoreKt$snapshots$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
            final /* synthetic */ ILL $registration;

            public AnonymousClass1(ILL ill) {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                throw null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Query query, MetadataChanges metadataChanges, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$metadataChanges = metadataChanges;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(null, this.$metadataChanges, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        private static final void invokeSuspend$lambda$0(ProducerScope producerScope, iIi1 iii1, FirebaseFirestoreException firebaseFirestoreException) {
            if (firebaseFirestoreException != null) {
                CoroutineScopeKt.cancel(producerScope, "Error getting Query snapshot", firebaseFirestoreException);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull ProducerScope<? super iIi1> producerScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Executor executor = IL.f33392IL1Iii;
            new IiL(producerScope);
            throw null;
        }
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final /* synthetic */ <T> Flow<List<T>> dataObjects(Query query, MetadataChanges metadataChanges) {
        Intrinsics.checkNotNullParameter(query, "<this>");
        Intrinsics.checkNotNullParameter(metadataChanges, "metadataChanges");
        Flow<iIi1> flowSnapshots = snapshots(query, metadataChanges);
        Intrinsics.needClassReification();
        return new FirestoreKt$dataObjects$$inlined$map$1(flowSnapshots);
    }

    public static /* synthetic */ Flow dataObjects$default(Query query, MetadataChanges metadataChanges, int i, Object obj) {
        if ((i & 1) != 0) {
            metadataChanges = MetadataChanges.EXCLUDE;
        }
        Intrinsics.checkNotNullParameter(query, "<this>");
        Intrinsics.checkNotNullParameter(metadataChanges, "metadataChanges");
        Flow<iIi1> flowSnapshots = snapshots(query, metadataChanges);
        Intrinsics.needClassReification();
        return new FirestoreKt$dataObjects$$inlined$map$1(flowSnapshots);
    }

    @NotNull
    public static final FirebaseFirestore firestore(@NotNull Firebase firebase, @NotNull lLi1LL app) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Intrinsics.checkNotNullParameter(app, "app");
        FirebaseFirestore firebaseFirestoreI1I = FirebaseFirestore.I1I(app);
        Intrinsics.checkNotNullExpressionValue(firebaseFirestoreI1I, "getInstance(app)");
        return firebaseFirestoreI1I;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final /* synthetic */ <T> T getField(DocumentSnapshot documentSnapshot, String field) {
        Intrinsics.checkNotNullParameter(documentSnapshot, "<this>");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.reifiedOperationMarker(4, "T");
        throw null;
    }

    @Deprecated(message = "com.google.firebase.fires", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @NotNull
    public static final Flow<DocumentSnapshot> snapshots(@NotNull IL1Iii iL1Iii, @NotNull MetadataChanges metadataChanges) {
        Intrinsics.checkNotNullParameter(iL1Iii, "<this>");
        Intrinsics.checkNotNullParameter(metadataChanges, "metadataChanges");
        return FlowKt.callbackFlow(new AnonymousClass1(iL1Iii, metadataChanges, null));
    }

    public static /* synthetic */ Flow snapshots$default(IL1Iii iL1Iii, MetadataChanges metadataChanges, int i, Object obj) {
        if ((i & 1) != 0) {
            metadataChanges = MetadataChanges.EXCLUDE;
        }
        return snapshots(iL1Iii, metadataChanges);
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final /* synthetic */ <T> T toObject(DocumentSnapshot documentSnapshot) {
        Intrinsics.checkNotNullParameter(documentSnapshot, "<this>");
        Intrinsics.reifiedOperationMarker(4, "T");
        throw null;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final /* synthetic */ <T> List<T> toObjects(iIi1 iii1) {
        Intrinsics.checkNotNullParameter(iii1, "<this>");
        Intrinsics.reifiedOperationMarker(4, "T");
        throw null;
    }

    @NotNull
    public static final FirebaseFirestore firestore(@NotNull Firebase firebase, @NotNull lLi1LL app, @NotNull String database) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(database, "database");
        FirebaseFirestore firebaseFirestoreM6688IL = FirebaseFirestore.m6688IL(app, database);
        Intrinsics.checkNotNullExpressionValue(firebaseFirestoreM6688IL, "getInstance(app, database)");
        return firebaseFirestoreM6688IL;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @NotNull
    public static final com.google.firebase.firestore.lLi1LL firestoreSettings(@NotNull Function1<? super lLi1LL.ILil, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        lLi1LL.ILil iLil = new lLi1LL.ILil();
        init.invoke(iLil);
        com.google.firebase.firestore.lLi1LL lli1llM6691lLi1LL = iLil.m6691lLi1LL();
        Intrinsics.checkNotNullExpressionValue(lli1llM6691lLi1LL, "builder.build()");
        return lli1llM6691lLi1LL;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final /* synthetic */ <T> T getField(DocumentSnapshot documentSnapshot, String field, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        Intrinsics.checkNotNullParameter(documentSnapshot, "<this>");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(serverTimestampBehavior, "serverTimestampBehavior");
        Intrinsics.reifiedOperationMarker(4, "T");
        throw null;
    }

    @NotNull
    public static final FirebaseFirestore getFirestore(@NotNull Firebase firebase) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        FirebaseFirestore firebaseFirestoreILil = FirebaseFirestore.ILil();
        Intrinsics.checkNotNullExpressionValue(firebaseFirestoreILil, "getInstance()");
        return firebaseFirestoreILil;
    }

    @NotNull
    public static final lIiI memoryCacheSettings(@NotNull Function1<? super lIiI.ILil, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        lIiI.ILil ILil2 = lIiI.ILil();
        Intrinsics.checkNotNullExpressionValue(ILil2, "newBuilder()");
        init.invoke(ILil2);
        lIiI liiiIL1Iii = ILil2.IL1Iii();
        Intrinsics.checkNotNullExpressionValue(liiiIL1Iii, "builder.build()");
        return liiiIL1Iii;
    }

    @NotNull
    public static final C2065ILl memoryEagerGcSettings(@NotNull Function1<? super C2065ILl.ILil, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        C2065ILl.ILil iLilIL1Iii = C2065ILl.IL1Iii();
        Intrinsics.checkNotNullExpressionValue(iLilIL1Iii, "newBuilder()");
        init.invoke(iLilIL1Iii);
        C2065ILl c2065ILlIL1Iii = iLilIL1Iii.IL1Iii();
        Intrinsics.checkNotNullExpressionValue(c2065ILlIL1Iii, "builder.build()");
        return c2065ILlIL1Iii;
    }

    @NotNull
    public static final LlLI1 memoryLruGcSettings(@NotNull Function1<? super LlLI1.ILil, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        LlLI1.ILil ILil2 = LlLI1.ILil();
        Intrinsics.checkNotNullExpressionValue(ILil2, "newBuilder()");
        init.invoke(ILil2);
        LlLI1 llLI1IL1Iii = ILil2.IL1Iii();
        Intrinsics.checkNotNullExpressionValue(llLI1IL1Iii, "builder.build()");
        return llLI1IL1Iii;
    }

    @NotNull
    public static final llL1ii persistentCacheSettings(@NotNull Function1<? super llL1ii.ILil, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        llL1ii.ILil iLilIL1Iii = llL1ii.IL1Iii();
        Intrinsics.checkNotNullExpressionValue(iLilIL1Iii, "newBuilder()");
        init.invoke(iLilIL1Iii);
        llL1ii lll1iiIL1Iii = iLilIL1Iii.IL1Iii();
        Intrinsics.checkNotNullExpressionValue(lll1iiIL1Iii, "builder.build()");
        return lll1iiIL1Iii;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @NotNull
    public static final Flow<iIi1> snapshots(@NotNull Query query, @NotNull MetadataChanges metadataChanges) {
        Intrinsics.checkNotNullParameter(query, "<this>");
        Intrinsics.checkNotNullParameter(metadataChanges, "metadataChanges");
        return FlowKt.callbackFlow(new AnonymousClass2(query, metadataChanges, null));
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final /* synthetic */ <T> T toObject(DocumentSnapshot documentSnapshot, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        Intrinsics.checkNotNullParameter(documentSnapshot, "<this>");
        Intrinsics.checkNotNullParameter(serverTimestampBehavior, "serverTimestampBehavior");
        Intrinsics.reifiedOperationMarker(4, "T");
        throw null;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final /* synthetic */ <T> List<T> toObjects(iIi1 iii1, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        Intrinsics.checkNotNullParameter(iii1, "<this>");
        Intrinsics.checkNotNullParameter(serverTimestampBehavior, "serverTimestampBehavior");
        Intrinsics.reifiedOperationMarker(4, "T");
        throw null;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final /* synthetic */ <T> Flow<T> dataObjects(IL1Iii iL1Iii, MetadataChanges metadataChanges) {
        Intrinsics.checkNotNullParameter(iL1Iii, "<this>");
        Intrinsics.checkNotNullParameter(metadataChanges, "metadataChanges");
        Flow<DocumentSnapshot> flowSnapshots = snapshots(iL1Iii, metadataChanges);
        Intrinsics.needClassReification();
        return new FirestoreKt$dataObjects$$inlined$map$2(flowSnapshots);
    }

    @NotNull
    public static final FirebaseFirestore firestore(@NotNull Firebase firebase, @NotNull String database) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Intrinsics.checkNotNullParameter(database, "database");
        FirebaseFirestore firebaseFirestoreIlil = FirebaseFirestore.Ilil(database);
        Intrinsics.checkNotNullExpressionValue(firebaseFirestoreIlil, "getInstance(database)");
        return firebaseFirestoreIlil;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final /* synthetic */ <T> T getField(DocumentSnapshot documentSnapshot, ILil fieldPath) {
        Intrinsics.checkNotNullParameter(documentSnapshot, "<this>");
        Intrinsics.checkNotNullParameter(fieldPath, "fieldPath");
        Intrinsics.reifiedOperationMarker(4, "T");
        throw null;
    }

    public static /* synthetic */ Flow snapshots$default(Query query, MetadataChanges metadataChanges, int i, Object obj) {
        if ((i & 1) != 0) {
            metadataChanges = MetadataChanges.EXCLUDE;
        }
        return snapshots(query, metadataChanges);
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final /* synthetic */ <T> T toObject(lIlii lilii) {
        Intrinsics.checkNotNullParameter(lilii, "<this>");
        Intrinsics.reifiedOperationMarker(4, "T");
        throw null;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final /* synthetic */ <T> T getField(DocumentSnapshot documentSnapshot, ILil fieldPath, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        Intrinsics.checkNotNullParameter(documentSnapshot, "<this>");
        Intrinsics.checkNotNullParameter(fieldPath, "fieldPath");
        Intrinsics.checkNotNullParameter(serverTimestampBehavior, "serverTimestampBehavior");
        Intrinsics.reifiedOperationMarker(4, "T");
        throw null;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final /* synthetic */ <T> T toObject(lIlii lilii, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        Intrinsics.checkNotNullParameter(lilii, "<this>");
        Intrinsics.checkNotNullParameter(serverTimestampBehavior, "serverTimestampBehavior");
        Intrinsics.reifiedOperationMarker(4, "T");
        throw null;
    }

    public static /* synthetic */ Flow dataObjects$default(IL1Iii iL1Iii, MetadataChanges metadataChanges, int i, Object obj) {
        if ((i & 1) != 0) {
            metadataChanges = MetadataChanges.EXCLUDE;
        }
        Intrinsics.checkNotNullParameter(iL1Iii, "<this>");
        Intrinsics.checkNotNullParameter(metadataChanges, "metadataChanges");
        Flow<DocumentSnapshot> flowSnapshots = snapshots(iL1Iii, metadataChanges);
        Intrinsics.needClassReification();
        return new FirestoreKt$dataObjects$$inlined$map$2(flowSnapshots);
    }
}
