package io.adjoe.sdk.internal;

import android.content.Context;
import androidx.startup.Initializer;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p034Il.C1213il;
import p034Il.iIlL1;
import p139il1Li.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@SourceDebugExtension({"SMAP\nStartupInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StartupInitializer.kt\nio/adjoe/sdk/internal/StartupInitializer\n+ 2 SharedPreferenceRepository.kt\nio/adjoe/sdk/internal/SharedPreferenceRepository\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n18#2:96\n106#2,18:97\n18#2:115\n106#2,18:116\n18#2:134\n106#2,18:135\n1#3:153\n*S KotlinDebug\n*F\n+ 1 StartupInitializer.kt\nio/adjoe/sdk/internal/StartupInitializer\n*L\n50#1:96\n50#1:97,18\n55#1:115\n55#1:116,18\n56#1:134\n56#1:135,18\n*E\n"})
public final class StartupInitializer implements Initializer<Unit> {
    /* JADX WARN: Can't wrap try/catch for region: R(25:7|(4:148|8|9|151)|(1:11)(2:15|(1:17)(2:18|(1:20)(2:21|(1:23)(24:24|152|(2:26|27)(2:30|(4:32|(1:34)(1:35)|(1:37)|38)(2:39|40))|(1:45)|46|153|47|48|(1:50)(2:54|(1:56)(2:57|(1:59)(2:60|(1:62)(17:63|154|(2:65|66)(2:69|(4:71|(1:73)(1:74)|(1:76)|77)(2:79|80))|78|82|150|83|84|(1:86)(2:90|(1:92)(2:93|(1:95)(2:96|(1:98)(2:99|(1:101)(2:102|(11:104|(1:106)(1:107)|(1:109)|110|(1:118)|(1:120)(1:121)|(1:126)|(1:128)(1:129)|(1:134)(1:133)|135|(2:137|155)(2:138|(2:140|156)(2:141|(2:143|157)(2:144|145))))(2:111|112))))))|87|(2:115|118)(0)|(0)(0)|(2:123|126)(0)|(0)(0)|(1:134)(0)|135|(0)(0)))))|51|78|82|150|83|84|(0)(0)|87|(0)(0)|(0)(0)|(0)(0)|(0)(0)|(0)(0)|135|(0)(0)))))|12|(0)|46|153|47|48|(0)(0)|51|78|82|150|83|84|(0)(0)|87|(0)(0)|(0)(0)|(0)(0)|(0)(0)|(0)(0)|135|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x029a, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0130, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0131, code lost:
    
        r4 = r6;
        r15 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01f9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0128 A[Catch: ClassCastException -> 0x0130, TRY_ENTER, TryCatch #4 {ClassCastException -> 0x0130, blocks: (B:47:0x0118, B:50:0x0128, B:54:0x0135, B:56:0x013f, B:57:0x014b, B:59:0x0155, B:60:0x0161, B:62:0x016b, B:63:0x0178), top: B:153:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0135 A[Catch: ClassCastException -> 0x0130, TryCatch #4 {ClassCastException -> 0x0130, blocks: (B:47:0x0118, B:50:0x0128, B:54:0x0135, B:56:0x013f, B:57:0x014b, B:59:0x0155, B:60:0x0161, B:62:0x016b, B:63:0x0178), top: B:153:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f2 A[Catch: ClassCastException -> 0x01f9, TRY_ENTER, TryCatch #1 {ClassCastException -> 0x01f9, blocks: (B:83:0x01e2, B:86:0x01f2, B:90:0x01fc, B:92:0x0206, B:93:0x0212, B:95:0x021c, B:96:0x0228, B:98:0x0232, B:99:0x023f, B:101:0x0249, B:102:0x0256, B:104:0x0260, B:106:0x0264, B:109:0x026c, B:110:0x0270, B:111:0x027d, B:112:0x0299), top: B:150:0x01e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01fc A[Catch: ClassCastException -> 0x01f9, TryCatch #1 {ClassCastException -> 0x01f9, blocks: (B:83:0x01e2, B:86:0x01f2, B:90:0x01fc, B:92:0x0206, B:93:0x0212, B:95:0x021c, B:96:0x0228, B:98:0x0232, B:99:0x023f, B:101:0x0249, B:102:0x0256, B:104:0x0260, B:106:0x0264, B:109:0x026c, B:110:0x0270, B:111:0x027d, B:112:0x0299), top: B:150:0x01e2 }] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IL1Iii(io.adjoe.sdk.internal.StartupInitializer r21, android.content.Context r22) {
        /*
            Method dump skipped, instruction units count: 872
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.StartupInitializer.IL1Iii(io.adjoe.sdk.internal.StartupInitializer, android.content.Context):void");
    }

    @Override // androidx.startup.Initializer
    public final Unit create(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        iIlL1.m1228L11I("StartupInitializer", "StartupInitializer called");
        if (lIlii.IL1Iii(context, "io.adjoe.sdk.Playtime.SDK_HASH") != null) {
            C3402ILl.ILil(context);
            p139il1Li.llliI.f30848IL1Iii.IL1Iii(new C1213il(this, context));
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.startup.Initializer
    public final List dependencies() {
        return CollectionsKt.emptyList();
    }
}
