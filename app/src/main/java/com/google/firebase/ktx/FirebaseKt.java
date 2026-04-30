package com.google.firebase.ktx;

import I1LilL.I1I;
import I1LilL.L11I;
import I1LilL.LL1IL;
import I1LilL.iIi1;
import I1LilL.lLi1LL;
import android.content.Context;
import com.google.firebase.Ll1;
import java.lang.annotation.Annotation;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\b\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\b\u0010\f\u001a+\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\b\u0010\r\u001a\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\"\n\b\u0000\u0010\u000f\u0018\u0001*\u00020\u000eH\u0082\b¢\u0006\u0004\b\u0012\u0010\u0013\"\u0015\u0010\u0004\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u0015\u0010\u000b\u001a\u00020\n*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/google/firebase/ktx/Firebase;", "", "name", "Lcom/google/firebase/l丨Li1LL;", "app", "(Lcom/google/firebase/ktx/Firebase;Ljava/lang/String;)Lcom/google/firebase/l丨Li1LL;", "Landroid/content/Context;", AdminPermission.CONTEXT, "initialize", "(Lcom/google/firebase/ktx/Firebase;Landroid/content/Context;)Lcom/google/firebase/l丨Li1LL;", "Lcom/google/firebase/Ll丨1;", "options", "(Lcom/google/firebase/ktx/Firebase;Landroid/content/Context;Lcom/google/firebase/Ll丨1;)Lcom/google/firebase/l丨Li1LL;", "(Lcom/google/firebase/ktx/Firebase;Landroid/content/Context;Lcom/google/firebase/Ll丨1;Ljava/lang/String;)Lcom/google/firebase/l丨Li1LL;", "", "T", "LI1LilL/I1I;", "Lkotlinx/coroutines/CoroutineDispatcher;", "coroutineDispatcher", "()LI1LilL/I1I;", "getApp", "(Lcom/google/firebase/ktx/Firebase;)Lcom/google/firebase/l丨Li1LL;", "getOptions", "(Lcom/google/firebase/ktx/Firebase;)Lcom/google/firebase/Ll丨1;", "com.google.firebase-firebase-common"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FirebaseKt {
    private static final /* synthetic */ <T extends Annotation> I1I coroutineDispatcher() {
        Intrinsics.reifiedOperationMarker(4, "T");
        I1I.ILil iLilI1I = I1I.I1I(LL1IL.IL1Iii(Annotation.class, CoroutineDispatcher.class));
        Intrinsics.reifiedOperationMarker(4, "T");
        I1I.ILil ILil2 = iLilI1I.ILil(iIi1.ILL(LL1IL.IL1Iii(Annotation.class, Executor.class)));
        Intrinsics.needClassReification();
        I1I i1iM142IL = ILil2.m146lLi1LL(new L11I() { // from class: com.google.firebase.ktx.FirebaseKt.coroutineDispatcher.1
            @Override // I1LilL.L11I
            public final CoroutineDispatcher create(lLi1LL lli1ll) {
                Intrinsics.reifiedOperationMarker(4, "T");
                Object objI1I = lli1ll.I1I(LL1IL.IL1Iii(Annotation.class, Executor.class));
                Intrinsics.checkNotNullExpressionValue(objI1I, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return ExecutorsKt.from((Executor) objI1I);
            }
        }).m142IL();
        Intrinsics.checkNotNullExpressionValue(i1iM142IL, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        return i1iM142IL;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @Nullable
    public static final com.google.firebase.lLi1LL initialize(@NotNull Firebase firebase, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return com.google.firebase.lLi1LL.iIi1(context);
    }

    @NotNull
    public static final com.google.firebase.lLi1LL app(@NotNull Firebase firebase, @NotNull String name) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        com.google.firebase.lLi1LL lli1llM6746ILl = com.google.firebase.lLi1LL.m6746ILl(name);
        Intrinsics.checkNotNullExpressionValue(lli1llM6746ILl, "getInstance(name)");
        return lli1llM6746ILl;
    }

    @NotNull
    public static final com.google.firebase.lLi1LL getApp(@NotNull Firebase firebase) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        com.google.firebase.lLi1LL lli1llM6748lIiI = com.google.firebase.lLi1LL.m6748lIiI();
        Intrinsics.checkNotNullExpressionValue(lli1llM6748lIiI, "getInstance()");
        return lli1llM6748lIiI;
    }

    @NotNull
    public static final Ll1 getOptions(@NotNull Firebase firebase) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Ll1 ll1LlLI1 = getApp(Firebase.INSTANCE).LlLI1();
        Intrinsics.checkNotNullExpressionValue(ll1LlLI1, "Firebase.app.options");
        return ll1LlLI1;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @NotNull
    public static final com.google.firebase.lLi1LL initialize(@NotNull Firebase firebase, @NotNull Context context, @NotNull Ll1 options) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        com.google.firebase.lLi1LL lli1llIIlLiL = com.google.firebase.lLi1LL.iIlLiL(context, options);
        Intrinsics.checkNotNullExpressionValue(lli1llIIlLiL, "initializeApp(context, options)");
        return lli1llIIlLiL;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.", replaceWith = @ReplaceWith(expression = "", imports = {}))
    @NotNull
    public static final com.google.firebase.lLi1LL initialize(@NotNull Firebase firebase, @NotNull Context context, @NotNull Ll1 options, @NotNull String name) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(name, "name");
        com.google.firebase.lLi1LL lli1llI11li1 = com.google.firebase.lLi1LL.I11li1(context, options, name);
        Intrinsics.checkNotNullExpressionValue(lli1llI11li1, "initializeApp(context, options, name)");
        return lli1llI11li1;
    }
}
