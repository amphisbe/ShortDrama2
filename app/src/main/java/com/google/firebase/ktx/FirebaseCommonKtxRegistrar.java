package com.google.firebase.ktx;

import I1LilL.I1I;
import I1LilL.L11I;
import I1LilL.LL1IL;
import I1LilL.iIi1;
import I1LilL.lLi1LL;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import org.jetbrains.annotations.NotNull;
import p062Lii1ii.IL;
import p062Lii1ii.IL1Iii;
import p062Lii1ii.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ktx/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "LI1LilL/I1I;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
@SourceDebugExtension({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseCommonKtxRegistrar\n+ 2 Firebase.kt\ncom/google/firebase/ktx/FirebaseKt\n*L\n1#1,158:1\n152#2,6:159\n152#2,6:165\n152#2,6:171\n152#2,6:177\n*S KotlinDebug\n*F\n+ 1 Firebase.kt\ncom/google/firebase/ktx/FirebaseCommonKtxRegistrar\n*L\n143#1:159,6\n144#1:165,6\n145#1:171,6\n146#1:177,6\n*E\n"})
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<I1I> getComponents() {
        I1I i1iM142IL = I1I.I1I(LL1IL.IL1Iii(IL1Iii.class, CoroutineDispatcher.class)).ILil(iIi1.ILL(LL1IL.IL1Iii(IL1Iii.class, Executor.class))).m146lLi1LL(new L11I() { // from class: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$getComponents$$inlined$coroutineDispatcher$1
            @Override // I1LilL.L11I
            public final CoroutineDispatcher create(lLi1LL lli1ll) {
                Object objI1I = lli1ll.I1I(LL1IL.IL1Iii(IL1Iii.class, Executor.class));
                Intrinsics.checkNotNullExpressionValue(objI1I, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return ExecutorsKt.from((Executor) objI1I);
            }
        }).m142IL();
        Intrinsics.checkNotNullExpressionValue(i1iM142IL, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        I1I i1iM142IL2 = I1I.I1I(LL1IL.IL1Iii(p062Lii1ii.I1I.class, CoroutineDispatcher.class)).ILil(iIi1.ILL(LL1IL.IL1Iii(p062Lii1ii.I1I.class, Executor.class))).m146lLi1LL(new L11I() { // from class: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$getComponents$$inlined$coroutineDispatcher$2
            @Override // I1LilL.L11I
            public final CoroutineDispatcher create(lLi1LL lli1ll) {
                Object objI1I = lli1ll.I1I(LL1IL.IL1Iii(p062Lii1ii.I1I.class, Executor.class));
                Intrinsics.checkNotNullExpressionValue(objI1I, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return ExecutorsKt.from((Executor) objI1I);
            }
        }).m142IL();
        Intrinsics.checkNotNullExpressionValue(i1iM142IL2, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        I1I i1iM142IL3 = I1I.I1I(LL1IL.IL1Iii(ILil.class, CoroutineDispatcher.class)).ILil(iIi1.ILL(LL1IL.IL1Iii(ILil.class, Executor.class))).m146lLi1LL(new L11I() { // from class: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$getComponents$$inlined$coroutineDispatcher$3
            @Override // I1LilL.L11I
            public final CoroutineDispatcher create(lLi1LL lli1ll) {
                Object objI1I = lli1ll.I1I(LL1IL.IL1Iii(ILil.class, Executor.class));
                Intrinsics.checkNotNullExpressionValue(objI1I, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return ExecutorsKt.from((Executor) objI1I);
            }
        }).m142IL();
        Intrinsics.checkNotNullExpressionValue(i1iM142IL3, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        I1I i1iM142IL4 = I1I.I1I(LL1IL.IL1Iii(IL.class, CoroutineDispatcher.class)).ILil(iIi1.ILL(LL1IL.IL1Iii(IL.class, Executor.class))).m146lLi1LL(new L11I() { // from class: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$getComponents$$inlined$coroutineDispatcher$4
            @Override // I1LilL.L11I
            public final CoroutineDispatcher create(lLi1LL lli1ll) {
                Object objI1I = lli1ll.I1I(LL1IL.IL1Iii(IL.class, Executor.class));
                Intrinsics.checkNotNullExpressionValue(objI1I, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return ExecutorsKt.from((Executor) objI1I);
            }
        }).m142IL();
        Intrinsics.checkNotNullExpressionValue(i1iM142IL4, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        return CollectionsKt.listOf((Object[]) new I1I[]{i1iM142IL, i1iM142IL2, i1iM142IL3, i1iM142IL4});
    }
}
