package com.google.firebase.installations;

import I1LilL.I1I;
import I1LilL.LL1IL;
import I1LilL.iIi1;
import I1LilL.lLi1LL;
import Li1iLi.LlLLL;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p062Lii1ii.ILil;
import p104iLiliI.IiL;
import p263lL1.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static /* synthetic */ IiL IL1Iii(lLi1LL lli1ll) {
        return new IL1Iii((com.google.firebase.lLi1LL) lli1ll.IL1Iii(com.google.firebase.lLi1LL.class), lli1ll.mo154iILLL1(L11I.class), (ExecutorService) lli1ll.I1I(LL1IL.IL1Iii(p062Lii1ii.IL1Iii.class, ExecutorService.class)), LlLLL.IL1Iii((Executor) lli1ll.I1I(LL1IL.IL1Iii(ILil.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<I1I> getComponents() {
        return Arrays.asList(I1I.Ilil(IiL.class).m143IiL(LIBRARY_NAME).ILil(iIi1.m169Ll1(com.google.firebase.lLi1LL.class)).ILil(iIi1.m172il(L11I.class)).ILil(iIi1.ILL(LL1IL.IL1Iii(p062Lii1ii.IL1Iii.class, ExecutorService.class))).ILil(iIi1.ILL(LL1IL.IL1Iii(ILil.class, Executor.class))).m146lLi1LL(new I1LilL.L11I() { // from class: iLiliI丨.L丨1丨1丨I
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return FirebaseInstallationsRegistrar.IL1Iii(lli1ll);
            }
        }).m142IL(), p263lL1.IiL.IL1Iii(), p163li.L11I.ILil(LIBRARY_NAME, "18.0.0"));
    }
}
