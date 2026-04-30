package com.novelah.page.video.dialog;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.page.video.dialog.ShortListDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.video.dialog.ShortListDialog$PageAdapter$convert$4", f = "ShortListDialog.kt", i = {}, l = {386}, m = "invokeSuspend", n = {}, s = {})
public final class ShortListDialog$PageAdapter$convert$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<List<List<Integer>>> $episodeInfoList;
    final /* synthetic */ Ref.ObjectRef<List<String>> $groupList;
    final /* synthetic */ Ref.IntRef $indexPositionDes;
    final /* synthetic */ ShortListDialog.PageModel $item;
    final /* synthetic */ MagicIndicator $magicIndicator;
    final /* synthetic */ ViewPager2 $vpVideo;
    int label;

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.ShortListDialog$PageAdapter$convert$4$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.ShortListDialog$PageAdapter$convert$4$1", f = "ShortListDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<List<List<Integer>>> $episodeInfoList;
        final /* synthetic */ Ref.ObjectRef<List<String>> $groupList;
        final /* synthetic */ Ref.IntRef $indexPositionDes;
        final /* synthetic */ ShortListDialog.PageModel $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ShortListDialog.PageModel pageModel, Ref.ObjectRef<List<String>> objectRef, Ref.IntRef intRef, Ref.ObjectRef<List<List<Integer>>> objectRef2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$item = pageModel;
            this.$groupList = objectRef;
            this.$indexPositionDes = intRef;
            this.$episodeInfoList = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$item, this.$groupList, this.$indexPositionDes, this.$episodeInfoList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InterruptedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Thread.sleep(50L);
                int size = this.$item.getBean().getList().size();
                Ref.ObjectRef<List<String>> objectRef = this.$groupList;
                ShortListDialog.PageModel pageModel = this.$item;
                Ref.IntRef intRef = this.$indexPositionDes;
                Ref.ObjectRef<List<List<Integer>>> objectRef2 = this.$episodeInfoList;
                int i = 1;
                while (i <= size) {
                    int i2 = i + 30;
                    int iMin = Math.min(i + 29, size);
                    objectRef.element.add(i + "-" + iMin);
                    int lastReadEpisodesNo = pageModel.getBean().getLastReadEpisodesNo();
                    if (i <= lastReadEpisodesNo && lastReadEpisodesNo <= iMin) {
                        if (iMin % 30 == 0) {
                            int i3 = (iMin / 30) - 1;
                            intRef.element = i3;
                            if (i3 < 0) {
                                intRef.element = 0;
                            }
                        } else {
                            intRef.element = iMin / 30;
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(CollectionsKt.toList(new IntRange(i, iMin)));
                    objectRef2.element.add(arrayList);
                    i = i2;
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortListDialog$PageAdapter$convert$4(MagicIndicator magicIndicator, ViewPager2 viewPager2, Ref.IntRef intRef, ShortListDialog.PageModel pageModel, Ref.ObjectRef<List<String>> objectRef, Ref.ObjectRef<List<List<Integer>>> objectRef2, Continuation<? super ShortListDialog$PageAdapter$convert$4> continuation) {
        super(2, continuation);
        this.$magicIndicator = magicIndicator;
        this.$vpVideo = viewPager2;
        this.$indexPositionDes = intRef;
        this.$item = pageModel;
        this.$groupList = objectRef;
        this.$episodeInfoList = objectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortListDialog$PageAdapter$convert$4(this.$magicIndicator, this.$vpVideo, this.$indexPositionDes, this.$item, this.$groupList, this.$episodeInfoList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ShortListDialog$PageAdapter$convert$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LlLL.IL1Iii navigator;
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$item, this.$groupList, this.$indexPositionDes, this.$episodeInfoList, null);
            this.label = 1;
            if (BuildersKt.withContext(io2, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MagicIndicator magicIndicator = this.$magicIndicator;
        if (magicIndicator != null && (navigator = magicIndicator.getNavigator()) != null) {
            navigator.Ilil();
        }
        RecyclerView.Adapter adapter = this.$vpVideo.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        this.$vpVideo.setCurrentItem(this.$indexPositionDes.element);
        return Unit.INSTANCE;
    }
}
