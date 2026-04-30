package com.novelah.util;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.NovelBean;
import com.novelah.page.read.ReadActivity;
import iLl.IL;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/novelah/util/NovelUtils;", "", "<init>", "()V", "goReading", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "novelId", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NovelUtils {

    @NotNull
    public static final NovelUtils INSTANCE = new NovelUtils();

    /* JADX INFO: renamed from: com.novelah.util.NovelUtils$goReading$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.util.NovelUtils$goReading$1", f = "NovelUtils.kt", i = {0, 1}, l = {53, 54, 57}, m = "invokeSuspend", n = {"doReadingDeferred", "vmNovelDetailInfoResp"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AppCompatActivity $activity;
        final /* synthetic */ String $novelId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.novelah.util.NovelUtils$goReading$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.util.NovelUtils$goReading$1$1", f = "NovelUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nNovelUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NovelUtils.kt\ncom/novelah/util/NovelUtils$goReading$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
        public static final class C06731 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AppCompatActivity $activity;
            final /* synthetic */ ChapterBean $doReadingResp;
            final /* synthetic */ GetNovelDetailInfoResp $vmNovelDetailInfoResp;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06731(GetNovelDetailInfoResp getNovelDetailInfoResp, ChapterBean chapterBean, AppCompatActivity appCompatActivity, Continuation<? super C06731> continuation) {
                super(2, continuation);
                this.$vmNovelDetailInfoResp = getNovelDetailInfoResp;
                this.$doReadingResp = chapterBean;
                this.$activity = appCompatActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C06731(this.$vmNovelDetailInfoResp, this.$doReadingResp, this.$activity, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C06731) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                NovelBean novelBeanI1I;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    GetNovelDetailInfoResp getNovelDetailInfoResp = this.$vmNovelDetailInfoResp;
                    ChapterBean chapterBean = this.$doReadingResp;
                    AppCompatActivity appCompatActivity = this.$activity;
                    IiL.ILil().I1I("chapterBeans", getNovelDetailInfoResp.getChapterList());
                    NovelBean novelInfo = getNovelDetailInfoResp.getNovelInfo();
                    if (novelInfo != null) {
                        novelBeanI1I = IL.m10291IL().I1I(novelInfo.getNovelId());
                    } else {
                        novelBeanI1I = null;
                    }
                    if (novelBeanI1I != null) {
                        novelInfo.setLastReadPosition(novelBeanI1I.getLastReadPosition());
                        novelInfo.setHisttoryChapterNum(novelBeanI1I.getHisttoryChapterNum());
                    }
                    if (chapterBean != null) {
                        if (novelInfo != null) {
                            novelInfo.setHisttoryChapterNum(chapterBean.getChapterNo());
                        }
                        if (novelInfo != null) {
                            novelInfo.setHistoryChapterId(chapterBean.getNovelChapterId());
                        }
                    }
                    if (novelInfo == null) {
                        return null;
                    }
                    ReadActivity.INSTANCE.open(appCompatActivity, novelInfo);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, AppCompatActivity appCompatActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$novelId = str;
            this.$activity = appCompatActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$novelId, this.$activity, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0089, code lost:
        
            if (r14 != r0) goto L30;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L33
                if (r1 == r4) goto L2b
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Exception -> L17
                goto L8c
            L17:
                r0 = move-exception
                r14 = r0
                goto L8f
            L1b:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L23:
                java.lang.Object r1 = r13.L$0
                com.novelah.net.response.GetNovelDetailInfoResp r1 = (com.novelah.net.response.GetNovelDetailInfoResp) r1
                kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Exception -> L17
                goto L74
            L2b:
                java.lang.Object r1 = r13.L$0
                kotlinx.coroutines.Deferred r1 = (kotlinx.coroutines.Deferred) r1
                kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Exception -> L17
                goto L64
            L33:
                kotlin.ResultKt.throwOnFailure(r14)
                java.lang.Object r14 = r13.L$0
                r6 = r14
                kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
                com.novelah.util.NovelUtils$goReading$1$detailDeferred$1 r9 = new com.novelah.util.NovelUtils$goReading$1$detailDeferred$1     // Catch: java.lang.Exception -> L17
                java.lang.String r14 = r13.$novelId     // Catch: java.lang.Exception -> L17
                r9.<init>(r14, r5)     // Catch: java.lang.Exception -> L17
                r10 = 3
                r11 = 0
                r7 = 0
                r8 = 0
                kotlinx.coroutines.Deferred r14 = kotlinx.coroutines.BuildersKt.async$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L17
                com.novelah.util.NovelUtils$goReading$1$doReadingDeferred$1 r9 = new com.novelah.util.NovelUtils$goReading$1$doReadingDeferred$1     // Catch: java.lang.Exception -> L17
                java.lang.String r1 = r13.$novelId     // Catch: java.lang.Exception -> L17
                r9.<init>(r1, r5)     // Catch: java.lang.Exception -> L17
                r10 = 3
                r11 = 0
                r7 = 0
                r8 = 0
                kotlinx.coroutines.Deferred r1 = kotlinx.coroutines.BuildersKt.async$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L17
                r13.L$0 = r1     // Catch: java.lang.Exception -> L17
                r13.label = r4     // Catch: java.lang.Exception -> L17
                java.lang.Object r14 = r14.await(r13)     // Catch: java.lang.Exception -> L17
                if (r14 != r0) goto L64
                goto L8b
            L64:
                com.novelah.net.response.GetNovelDetailInfoResp r14 = (com.novelah.net.response.GetNovelDetailInfoResp) r14     // Catch: java.lang.Exception -> L17
                r13.L$0 = r14     // Catch: java.lang.Exception -> L17
                r13.label = r3     // Catch: java.lang.Exception -> L17
                java.lang.Object r1 = r1.await(r13)     // Catch: java.lang.Exception -> L17
                if (r1 != r0) goto L71
                goto L8b
            L71:
                r12 = r1
                r1 = r14
                r14 = r12
            L74:
                com.novelah.net.response.ChapterBean r14 = (com.novelah.net.response.ChapterBean) r14     // Catch: java.lang.Exception -> L17
                kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> L17
                com.novelah.util.NovelUtils$goReading$1$1 r4 = new com.novelah.util.NovelUtils$goReading$1$1     // Catch: java.lang.Exception -> L17
                androidx.appcompat.app.AppCompatActivity r6 = r13.$activity     // Catch: java.lang.Exception -> L17
                r4.<init>(r1, r14, r6, r5)     // Catch: java.lang.Exception -> L17
                r13.L$0 = r5     // Catch: java.lang.Exception -> L17
                r13.label = r2     // Catch: java.lang.Exception -> L17
                java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r3, r4, r13)     // Catch: java.lang.Exception -> L17
                if (r14 != r0) goto L8c
            L8b:
                return r0
            L8c:
                kotlin.Unit r14 = (kotlin.Unit) r14     // Catch: java.lang.Exception -> L17
                goto L92
            L8f:
                r14.printStackTrace()
            L92:
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.util.NovelUtils.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void goReading(@NotNull AppCompatActivity activity, @NotNull String novelId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), Dispatchers.getIO(), null, new AnonymousClass1(novelId, activity, null), 2, null);
    }

    private NovelUtils() {
    }
}
