package com.novelah.page.novelDetail;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.mmkv.MMKVUtils;
import com.novelah.net.request.AddCollectReq;
import com.novelah.net.request.DoReadingReq;
import com.novelah.net.request.RemoveCollectReq;
import com.novelah.net.request.RewardConfigurationReq;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.GetNovelRelatedPlayletsResp;
import com.novelah.net.response.GuessLikeResp;
import com.novelah.net.response.NovelDetailCommentsResp;
import com.novelah.net.response.PointsConfiguration;
import com.novelah.page.myComment.entity.UpdateCommendZanRequest;
import com.novelah.page.myComment.fragment.book.MyBookCommentRepository;
import com.novelah.page.splash.SplashRepository;
import com.safedk.android.utils.j;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00101\u001a\u0002022\u0006\u00103\u001a\u000204J\u000e\u00105\u001a\u0002022\u0006\u00103\u001a\u000204J\u000e\u00106\u001a\u0002022\u0006\u00103\u001a\u000204J\u0016\u00107\u001a\u0002022\u0006\u00108\u001a\u0002042\u0006\u00109\u001a\u000204J\u0006\u0010:\u001a\u000202J\u0016\u0010;\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u0010<\u001a\u000204J\u0006\u0010=\u001a\u000202R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0013\"\u0004\b\u001c\u0010\u0015R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010\u0015R \u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010\u0015R \u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0013\"\u0004\b(\u0010\u0015R \u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0013\"\u0004\b,\u0010\u0015R \u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0013\"\u0004\b0\u0010\u0015¨\u0006>"}, d2 = {"Lcom/novelah/page/novelDetail/NovelDetailViewModel;", "Lcom/example/mvvm/base/BaseViewModel;", "<init>", "()V", "splashRepository", "Lcom/novelah/page/splash/SplashRepository;", "getSplashRepository", "()Lcom/novelah/page/splash/SplashRepository;", "splashRepository$delegate", "Lkotlin/Lazy;", "novelDetailRepository", "Lcom/novelah/page/novelDetail/NovelDetailRepository;", "getNovelDetailRepository", "()Lcom/novelah/page/novelDetail/NovelDetailRepository;", "novelDetailRepository$delegate", "vmNovelDetailInfoResp", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "getVmNovelDetailInfoResp", "()Landroidx/lifecycle/MutableLiveData;", "setVmNovelDetailInfoResp", "(Landroidx/lifecycle/MutableLiveData;)V", "vmAddCollectSuccess", "", "getVmAddCollectSuccess", "setVmAddCollectSuccess", "vmRemoveCollectSuccess", "getVmRemoveCollectSuccess", "setVmRemoveCollectSuccess", "vmGuessLikeResp", "Lcom/novelah/net/response/GuessLikeResp;", "getVmGuessLikeResp", "setVmGuessLikeResp", "vmCommentsResp", "Lcom/novelah/net/response/NovelDetailCommentsResp;", "getVmCommentsResp", "setVmCommentsResp", "vmGetNovelRelatedPlayletsResp", "Lcom/novelah/net/response/GetNovelRelatedPlayletsResp;", "getVmGetNovelRelatedPlayletsResp", "setVmGetNovelRelatedPlayletsResp", "vmPointsConfiguration", "Lcom/novelah/net/response/PointsConfiguration;", "getVmPointsConfiguration", "setVmPointsConfiguration", "vmChapterBean", "Lcom/novelah/net/response/ChapterBean;", "getVmChapterBean", "setVmChapterBean", "getNovelDetailInfo", "", "novelId", "", "addCollect", "removeCollect", "zan", "commentId", "option", "getRewardConfiguration", "doReading", "novelChapterId", "initConfigIfNotExist", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NovelDetailViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: splashRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy splashRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.novelDetail.LI11
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NovelDetailViewModel.splashRepository_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: novelDetailRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy novelDetailRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.novelDetail.LiL1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NovelDetailViewModel.novelDetailRepository_delegate$lambda$1();
        }
    });

    @NotNull
    private MutableLiveData<GetNovelDetailInfoResp> vmNovelDetailInfoResp = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<Boolean> vmAddCollectSuccess = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<Boolean> vmRemoveCollectSuccess = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<GuessLikeResp> vmGuessLikeResp = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<NovelDetailCommentsResp> vmCommentsResp = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<GetNovelRelatedPlayletsResp> vmGetNovelRelatedPlayletsResp = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<PointsConfiguration> vmPointsConfiguration = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<ChapterBean> vmChapterBean = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailViewModel$addCollect$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailViewModel$addCollect$1", f = "NovelDetailViewModel.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return NovelDetailViewModel.this.new AnonymousClass1(this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                NovelDetailRepository novelDetailRepository = NovelDetailViewModel.this.getNovelDetailRepository();
                AddCollectReq addCollectReq = new AddCollectReq(this.$novelId);
                this.label = 1;
                if (novelDetailRepository.addCollect(addCollectReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            NovelDetailViewModel.this.getVmAddCollectSuccess().setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailViewModel$doReading$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailViewModel$doReading$1", f = "NovelDetailViewModel.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28941 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelChapterId;
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28941(String str, String str2, Continuation<? super C28941> continuation) {
            super(1, continuation);
            this.$novelId = str;
            this.$novelChapterId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return NovelDetailViewModel.this.new C28941(this.$novelId, this.$novelChapterId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28941) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                NovelDetailRepository novelDetailRepository = NovelDetailViewModel.this.getNovelDetailRepository();
                DoReadingReq doReadingReq = new DoReadingReq(this.$novelId, this.$novelChapterId);
                this.label = 1;
                obj = novelDetailRepository.doReading(doReadingReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ChapterBean chapterBean = (ChapterBean) obj;
            if (chapterBean != null) {
                NovelDetailViewModel.this.getVmChapterBean().setValue(chapterBean);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailViewModel$getNovelDetailInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailViewModel$getNovelDetailInfo$1", f = "NovelDetailViewModel.kt", i = {0, 0, 0, 1, 1, 2}, l = {60, 61, 62, 63}, m = "invokeSuspend", n = {"commentsResp", "guessLikeResp", "getNovelRelatedPlaylets", "guessLikeResp", "getNovelRelatedPlaylets", "guessLikeResp"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
    public static final class C28951 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28951(String str, Continuation<? super C28951> continuation) {
            super(1, continuation);
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return NovelDetailViewModel.this.new C28951(this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28951) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00f3  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 251
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.novelDetail.NovelDetailViewModel.C28951.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailViewModel$getRewardConfiguration$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailViewModel$getRewardConfiguration$1", f = "NovelDetailViewModel.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28961 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C28961(Continuation<? super C28961> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return NovelDetailViewModel.this.new C28961(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28961) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                NovelDetailRepository novelDetailRepository = NovelDetailViewModel.this.getNovelDetailRepository();
                RewardConfigurationReq rewardConfigurationReq = new RewardConfigurationReq();
                this.label = 1;
                obj = novelDetailRepository.getRewardConfiguration(rewardConfigurationReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            PointsConfiguration pointsConfiguration = (PointsConfiguration) obj;
            if (pointsConfiguration != null) {
                NovelDetailViewModel.this.getVmPointsConfiguration().setValue(pointsConfiguration);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailViewModel$initConfigIfNotExist$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailViewModel$initConfigIfNotExist$1", f = "NovelDetailViewModel.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28971 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailViewModel$initConfigIfNotExist$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailViewModel$initConfigIfNotExist$1$1", f = "NovelDetailViewModel.kt", i = {1, 2, 2, 2}, l = {120, 121, 127}, m = "invokeSuspend", n = {j.c, j.c, "listItem", "adPositionList"}, s = {"L$0", "L$0", "L$1", "L$2"})
        @SourceDebugExtension({"SMAP\nNovelDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NovelDetailViewModel.kt\ncom/novelah/page/novelDetail/NovelDetailViewModel$initConfigIfNotExist$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n1#2:147\n*E\n"})
        public static final class C06451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            final /* synthetic */ NovelDetailViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06451(NovelDetailViewModel novelDetailViewModel, Continuation<? super C06451> continuation) {
                super(2, continuation);
                this.this$0 = novelDetailViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C06451(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C06451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0093  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00a2  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    Method dump skipped, instruction units count: 221
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.novelDetail.NovelDetailViewModel.C28971.C06451.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public C28971(Continuation<? super C28971> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return NovelDetailViewModel.this.new C28971(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28971) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C06451 c06451 = new C06451(NovelDetailViewModel.this, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, c06451, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailViewModel$removeCollect$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailViewModel$removeCollect$1", f = "NovelDetailViewModel.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28991 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28991(String str, Continuation<? super C28991> continuation) {
            super(1, continuation);
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return NovelDetailViewModel.this.new C28991(this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28991) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                NovelDetailRepository novelDetailRepository = NovelDetailViewModel.this.getNovelDetailRepository();
                RemoveCollectReq removeCollectReq = new RemoveCollectReq(this.$novelId);
                this.label = 1;
                if (novelDetailRepository.removeCollect(removeCollectReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            NovelDetailViewModel.this.getVmRemoveCollectSuccess().setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailViewModel$zan$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailViewModel$zan$1", f = "NovelDetailViewModel.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29001 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $commentId;
        final /* synthetic */ String $option;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29001(String str, String str2, Continuation<? super C29001> continuation) {
            super(1, continuation);
            this.$commentId = str;
            this.$option = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C29001(this.$commentId, this.$option, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29001) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MyBookCommentRepository.Companion companion = MyBookCommentRepository.INSTANCE;
                UpdateCommendZanRequest updateCommendZanRequest = new UpdateCommendZanRequest(this.$commentId, this.$option);
                this.label = 1;
                if (companion.updateCommendZan(updateCommendZanRequest, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailViewModel$getNovelDetailInfo$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailViewModel$getNovelDetailInfo$2", f = "NovelDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailViewModel$initConfigIfNotExist$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailViewModel$initConfigIfNotExist$2", f = "NovelDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28982 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28982(Continuation<? super C28982> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NovelDetailViewModel.this.new C28982(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28982) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                NovelDetailViewModel.super.onError();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NovelDetailRepository getNovelDetailRepository() {
        return (NovelDetailRepository) this.novelDetailRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SplashRepository getSplashRepository() {
        return (SplashRepository) this.splashRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NovelDetailRepository novelDetailRepository_delegate$lambda$1() {
        return new NovelDetailRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SplashRepository splashRepository_delegate$lambda$0() {
        return new SplashRepository();
    }

    public final void addCollect(@NotNull String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        if (novelId.length() == 0 || Intrinsics.areEqual(novelId, AbstractJsonLexerKt.NULL)) {
            return;
        }
        BaseViewModel.launch$default(this, new AnonymousClass1(novelId, null), null, 2, null);
    }

    public final void doReading(@NotNull String novelId, @NotNull String novelChapterId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(novelChapterId, "novelChapterId");
        BaseViewModel.launchWithLoading$default(this, new C28941(novelId, novelChapterId, null), null, 2, null);
    }

    public final void getNovelDetailInfo(@NotNull String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        if (novelId.length() == 0 || Intrinsics.areEqual(novelId, AbstractJsonLexerKt.NULL)) {
            return;
        }
        launch(new C28951(novelId, null), new AnonymousClass2(null));
    }

    public final void getRewardConfiguration() {
        BaseViewModel.launchWithLoading$default(this, new C28961(null), null, 2, null);
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmAddCollectSuccess() {
        return this.vmAddCollectSuccess;
    }

    @NotNull
    public final MutableLiveData<ChapterBean> getVmChapterBean() {
        return this.vmChapterBean;
    }

    @NotNull
    public final MutableLiveData<NovelDetailCommentsResp> getVmCommentsResp() {
        return this.vmCommentsResp;
    }

    @NotNull
    public final MutableLiveData<GetNovelRelatedPlayletsResp> getVmGetNovelRelatedPlayletsResp() {
        return this.vmGetNovelRelatedPlayletsResp;
    }

    @NotNull
    public final MutableLiveData<GuessLikeResp> getVmGuessLikeResp() {
        return this.vmGuessLikeResp;
    }

    @NotNull
    public final MutableLiveData<GetNovelDetailInfoResp> getVmNovelDetailInfoResp() {
        return this.vmNovelDetailInfoResp;
    }

    @NotNull
    public final MutableLiveData<PointsConfiguration> getVmPointsConfiguration() {
        return this.vmPointsConfiguration;
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmRemoveCollectSuccess() {
        return this.vmRemoveCollectSuccess;
    }

    public final void initConfigIfNotExist() {
        if (MMKVUtils.INSTANCE.getString("GetWapPageMenuRequest", "").length() > 0) {
            return;
        }
        launch(new C28971(null), new C28982(null));
    }

    public final void removeCollect(@NotNull String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        if (novelId.length() == 0 || Intrinsics.areEqual(novelId, AbstractJsonLexerKt.NULL)) {
            return;
        }
        BaseViewModel.launch$default(this, new C28991(novelId, null), null, 2, null);
    }

    public final void setVmAddCollectSuccess(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmAddCollectSuccess = mutableLiveData;
    }

    public final void setVmChapterBean(@NotNull MutableLiveData<ChapterBean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmChapterBean = mutableLiveData;
    }

    public final void setVmCommentsResp(@NotNull MutableLiveData<NovelDetailCommentsResp> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmCommentsResp = mutableLiveData;
    }

    public final void setVmGetNovelRelatedPlayletsResp(@NotNull MutableLiveData<GetNovelRelatedPlayletsResp> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmGetNovelRelatedPlayletsResp = mutableLiveData;
    }

    public final void setVmGuessLikeResp(@NotNull MutableLiveData<GuessLikeResp> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmGuessLikeResp = mutableLiveData;
    }

    public final void setVmNovelDetailInfoResp(@NotNull MutableLiveData<GetNovelDetailInfoResp> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmNovelDetailInfoResp = mutableLiveData;
    }

    public final void setVmPointsConfiguration(@NotNull MutableLiveData<PointsConfiguration> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmPointsConfiguration = mutableLiveData;
    }

    public final void setVmRemoveCollectSuccess(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmRemoveCollectSuccess = mutableLiveData;
    }

    public final void zan(@NotNull String commentId, @NotNull String option) {
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(option, "option");
        BaseViewModel.launch$default(this, new C29001(commentId, option, null), null, 2, null);
    }

    public static final /* synthetic */ NovelDetailRepository access$getNovelDetailRepository(NovelDetailViewModel novelDetailViewModel) {
        return novelDetailViewModel.getNovelDetailRepository();
    }
}
