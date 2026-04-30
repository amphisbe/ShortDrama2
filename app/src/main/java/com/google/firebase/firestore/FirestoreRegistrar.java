package com.google.firebase.firestore;

import I1LilL.L11I;
import I1LilL.lLi1LL;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.RestrictTo;
import com.google.firebase.Ll1;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import java.util.Arrays;
import java.util.List;
import p163li.InterfaceC3670il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Keep
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class FirestoreRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fst";

    public static /* synthetic */ L11I IL1Iii(lLi1LL lli1ll) {
        return new L11I((Context) lli1ll.IL1Iii(Context.class), (com.google.firebase.lLi1LL) lli1ll.IL1Iii(com.google.firebase.lLi1LL.class), lli1ll.mo153L11I(p017IiLi.ILil.class), lli1ll.mo153L11I(LLIIllII.ILil.class), new p134iLiiI.IL1Iii(lli1ll.mo154iILLL1(InterfaceC3670il.class), lli1ll.mo154iILLL1(HeartBeatInfo.class), (Ll1) lli1ll.IL1Iii(Ll1.class)));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<I1LilL.I1I> getComponents() {
        return Arrays.asList(I1LilL.I1I.Ilil(L11I.class).m143IiL(LIBRARY_NAME).ILil(I1LilL.iIi1.m169Ll1(com.google.firebase.lLi1LL.class)).ILil(I1LilL.iIi1.m169Ll1(Context.class)).ILil(I1LilL.iIi1.m172il(HeartBeatInfo.class)).ILil(I1LilL.iIi1.m172il(InterfaceC3670il.class)).ILil(I1LilL.iIi1.IL1Iii(p017IiLi.ILil.class)).ILil(I1LilL.iIi1.IL1Iii(LLIIllII.ILil.class)).ILil(I1LilL.iIi1.m168IiL(Ll1.class)).m146lLi1LL(new L11I() { // from class: com.google.firebase.firestore.丨il
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return FirestoreRegistrar.IL1Iii(lli1ll);
            }
        }).m142IL(), p163li.L11I.ILil(LIBRARY_NAME, "25.1.1"));
    }
}
