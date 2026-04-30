package com.novelah.page.video;

import com.novelah.net.response.ShortVideoListResp;
import com.novelah.net.response.ShortVideoPlay;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/novelah/net/response/ShortVideoPlay;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.video.ShortVideoVM$initData$1$1$3$voteShortList$1", f = "ShortVideoVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ShortVideoVM$initData$1$1$3$voteShortList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<ShortVideoPlay>>, Object> {
    final /* synthetic */ ShortVideoListResp $resp;
    final /* synthetic */ int $time;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortVideoVM$initData$1$1$3$voteShortList$1(ShortVideoListResp shortVideoListResp, int i, Continuation<? super ShortVideoVM$initData$1$1$3$voteShortList$1> continuation) {
        super(2, continuation);
        this.$resp = shortVideoListResp;
        this.$time = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortVideoVM$initData$1$1$3$voteShortList$1(this.$resp, this.$time, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<ShortVideoPlay>> continuation) {
        return ((ShortVideoVM$initData$1$1$3$voteShortList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070 A[EDGE_INSN: B:31:0x0070->B:27:0x0070 BREAK  A[LOOP:0: B:8:0x001f->B:32:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[LOOP:0: B:8:0x001f->B:32:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            if (r0 != 0) goto L71
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            com.novelah.net.response.ShortVideoListResp r0 = r8.$resp
            java.util.List r0 = r0.getVoteShortSeriesList()
            if (r0 != 0) goto L1b
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L1b:
            java.util.Iterator r0 = r0.iterator()
        L1f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L70
            java.lang.Object r1 = r0.next()
            com.novelah.net.response.ShortVideoPlay r1 = (com.novelah.net.response.ShortVideoPlay) r1
            iLl.Ll丨1 r2 = iLl.Ll1.IL1Iii()
            long r3 = r1.getPlayletId()
            com.novelah.net.response.ShortVideoBean r2 = r2.ILil(r3)
            if (r2 != 0) goto L3a
            goto L66
        L3a:
            java.lang.Long r3 = r2.playletId
            long r4 = r1.getPlayletId()
            if (r3 != 0) goto L43
            goto L69
        L43:
            long r6 = r3.longValue()
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 != 0) goto L69
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.Long r2 = r2.updateTime
            if (r2 == 0) goto L58
            long r5 = r2.longValue()
            goto L5a
        L58:
            r5 = 0
        L5a:
            long r3 = r3 - r5
            int r2 = r8.$time
            r5 = 60000(0xea60, float:8.4078E-41)
            int r2 = r2 * r5
            long r5 = (long) r2
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 > 0) goto L69
        L66:
            r9.add(r1)
        L69:
            int r1 = r9.size()
            r2 = 3
            if (r1 < r2) goto L1f
        L70:
            return r9
        L71:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.video.ShortVideoVM$initData$1$1$3$voteShortList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
