package com.novelah;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.App$onCreate$6$uploadAdValueInfo$1$1", f = "App.kt", i = {}, l = {362, 383, 404, TypedValues.CycleType.TYPE_WAVE_PHASE}, m = "invokeSuspend", n = {}, s = {})
public final class App$onCreate$6$uploadAdValueInfo$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ JSONObject $adValue;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public App$onCreate$6$uploadAdValueInfo$1$1(JSONObject jSONObject, Continuation<? super App$onCreate$6$uploadAdValueInfo$1$1> continuation) {
        super(2, continuation);
        this.$adValue = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new App$onCreate$6$uploadAdValueInfo$1$1(this.$adValue, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((App$onCreate$6$uploadAdValueInfo$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0076, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0098, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ac, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ae, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L22
            if (r1 == r5) goto L1d
            if (r1 == r4) goto L1d
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            goto L1d
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1d:
            kotlin.ResultKt.throwOnFailure(r8)
            goto Laf
        L22:
            kotlin.ResultKt.throwOnFailure(r8)
            com.novelah.util.AppsFlyerUtils r8 = com.novelah.util.AppsFlyerUtils.INSTANCE
            com.novelah.App$Companion r1 = com.novelah.App.INSTANCE
            com.novelah.App r1 = r1.getInstance()
            org.json.JSONObject r6 = r7.$adValue
            r8.logAdRevenue(r1, r6)
            org.json.JSONObject r8 = r7.$adValue
            java.lang.String r1 = "adType"
            java.lang.String r8 = r8.getString(r1)
            java.lang.String r6 = "admob"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r6)
            r6 = 0
            if (r8 == 0) goto L57
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            com.novelah.App$onCreate$6$uploadAdValueInfo$1$1$bean$1 r1 = new com.novelah.App$onCreate$6$uploadAdValueInfo$1$1$bean$1
            org.json.JSONObject r2 = r7.$adValue
            r1.<init>(r2, r6)
            r7.label = r5
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7)
            if (r8 != r0) goto Laf
            goto Lae
        L57:
            org.json.JSONObject r8 = r7.$adValue
            java.lang.String r8 = r8.getString(r1)
            java.lang.String r5 = "pangle"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r5)
            if (r8 == 0) goto L79
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            com.novelah.App$onCreate$6$uploadAdValueInfo$1$1$bean$2 r1 = new com.novelah.App$onCreate$6$uploadAdValueInfo$1$1$bean$2
            org.json.JSONObject r2 = r7.$adValue
            r1.<init>(r2, r6)
            r7.label = r4
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7)
            if (r8 != r0) goto Laf
            goto Lae
        L79:
            org.json.JSONObject r8 = r7.$adValue
            java.lang.String r8 = r8.getString(r1)
            java.lang.String r1 = "topon"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1)
            if (r8 == 0) goto L9b
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            com.novelah.App$onCreate$6$uploadAdValueInfo$1$1$bean$3 r1 = new com.novelah.App$onCreate$6$uploadAdValueInfo$1$1$bean$3
            org.json.JSONObject r2 = r7.$adValue
            r1.<init>(r2, r6)
            r7.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7)
            if (r8 != r0) goto Laf
            goto Lae
        L9b:
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            com.novelah.App$onCreate$6$uploadAdValueInfo$1$1$bean$4 r1 = new com.novelah.App$onCreate$6$uploadAdValueInfo$1$1$bean$4
            org.json.JSONObject r3 = r7.$adValue
            r1.<init>(r3, r6)
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7)
            if (r8 != r0) goto Laf
        Lae:
            return r0
        Laf:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.App$onCreate$6$uploadAdValueInfo$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
