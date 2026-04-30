package com.google.firebase.auth;

import I1LilL.LL1IL;
import I1LilL.iIi1;
import I1LilL.lLi1LL;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.auth.FirebaseAuthRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p062Lii1ii.IL;
import p263lL1.IiL;
import p263lL1.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Keep
@KeepForSdk
public class FirebaseAuthRegistrar implements ComponentRegistrar {
    public static /* synthetic */ FirebaseAuth lambda$getComponents$0(LL1IL ll1il, LL1IL ll1il2, LL1IL ll1il3, LL1IL ll1il4, LL1IL ll1il5, lLi1LL lli1ll) {
        return new p017IiLi.lLi1LL((com.google.firebase.lLi1LL) lli1ll.IL1Iii(com.google.firebase.lLi1LL.class), lli1ll.mo154iILLL1(LLIIllII.ILil.class), lli1ll.mo154iILLL1(L11I.class), (Executor) lli1ll.I1I(ll1il), (Executor) lli1ll.I1I(ll1il2), (Executor) lli1ll.I1I(ll1il3), (ScheduledExecutorService) lli1ll.I1I(ll1il4), (Executor) lli1ll.I1I(ll1il5));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    @Keep
    public List<I1LilL.I1I> getComponents() {
        final LL1IL ll1ilIL1Iii = LL1IL.IL1Iii(p062Lii1ii.IL1Iii.class, Executor.class);
        final LL1IL ll1ilIL1Iii2 = LL1IL.IL1Iii(p062Lii1ii.ILil.class, Executor.class);
        final LL1IL ll1ilIL1Iii3 = LL1IL.IL1Iii(p062Lii1ii.I1I.class, Executor.class);
        final LL1IL ll1ilIL1Iii4 = LL1IL.IL1Iii(p062Lii1ii.I1I.class, ScheduledExecutorService.class);
        final LL1IL ll1ilIL1Iii5 = LL1IL.IL1Iii(IL.class, Executor.class);
        return Arrays.asList(I1LilL.I1I.m135lLi1LL(FirebaseAuth.class, p017IiLi.ILil.class).ILil(iIi1.m169Ll1(com.google.firebase.lLi1LL.class)).ILil(iIi1.m167ILl(L11I.class)).ILil(iIi1.ILL(ll1ilIL1Iii)).ILil(iIi1.ILL(ll1ilIL1Iii2)).ILil(iIi1.ILL(ll1ilIL1Iii3)).ILil(iIi1.ILL(ll1ilIL1Iii4)).ILil(iIi1.ILL(ll1ilIL1Iii5)).ILil(iIi1.m172il(LLIIllII.ILil.class)).m146lLi1LL(new I1LilL.L11I() { // from class: LLlIiil.LlLI1
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return FirebaseAuthRegistrar.lambda$getComponents$0(ll1ilIL1Iii, ll1ilIL1Iii2, ll1ilIL1Iii3, ll1ilIL1Iii4, ll1ilIL1Iii5, lli1ll);
            }
        }).m142IL(), IiL.IL1Iii(), p163li.L11I.ILil("fire-auth", "23.1.0"));
    }
}
