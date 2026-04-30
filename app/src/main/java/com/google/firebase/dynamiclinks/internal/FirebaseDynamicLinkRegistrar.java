package com.google.firebase.dynamiclinks.internal;

import I1LilL.I1I;
import I1LilL.L11I;
import I1LilL.iIi1;
import I1LilL.lLi1LL;
import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.dynamiclinks.internal.FirebaseDynamicLinkRegistrar;
import java.util.Arrays;
import java.util.List;
import lLi.lIlii;
import p008II1LL.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Keep
@KeepForSdk
public final class FirebaseDynamicLinkRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-dl";

    public static /* synthetic */ com.google.firebase.dynamiclinks.ILil IL1Iii(lLi1LL lli1ll) {
        return new iILLL1((com.google.firebase.lLi1LL) lli1ll.IL1Iii(com.google.firebase.lLi1LL.class), lli1ll.mo154iILLL1(lIlii.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<I1I> getComponents() {
        return Arrays.asList(I1I.Ilil(com.google.firebase.dynamiclinks.ILil.class).m143IiL(LIBRARY_NAME).ILil(iIi1.m169Ll1(com.google.firebase.lLi1LL.class)).ILil(iIi1.m172il(lIlii.class)).m146lLi1LL(new L11I() { // from class: II丨丨1LL.l丨Li1LL
            @Override // I1LilL.L11I
            public final Object create(I1LilL.lLi1LL lli1ll) {
                return FirebaseDynamicLinkRegistrar.IL1Iii(lli1ll);
            }
        }).m142IL(), p163li.L11I.ILil(LIBRARY_NAME, "22.1.0"));
    }
}
