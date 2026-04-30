package com.google.firebase.datatransport;

import I1II.ILil;
import I1LilL.I1I;
import I1LilL.L11I;
import I1LilL.LL1IL;
import I1LilL.iIi1;
import I1LilL.lLi1LL;
import IIi1II.IL1Iii;
import L1li1.lL;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import java.util.Arrays;
import java.util.List;
import p123iliiL.InterfaceC3397il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ InterfaceC3397il I1I(lLi1LL lli1ll) {
        lL.m1675lLi1LL((Context) lli1ll.IL1Iii(Context.class));
        return lL.I1I().m1676iILLL1(IL1Iii.f170IiL);
    }

    public static /* synthetic */ InterfaceC3397il IL1Iii(lLi1LL lli1ll) {
        lL.m1675lLi1LL((Context) lli1ll.IL1Iii(Context.class));
        return lL.I1I().m1676iILLL1(IL1Iii.f171iILLL1);
    }

    public static /* synthetic */ InterfaceC3397il ILil(lLi1LL lli1ll) {
        lL.m1675lLi1LL((Context) lli1ll.IL1Iii(Context.class));
        return lL.I1I().m1676iILLL1(IL1Iii.f170IiL);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public List<I1I> getComponents() {
        return Arrays.asList(I1I.Ilil(InterfaceC3397il.class).m143IiL(LIBRARY_NAME).ILil(iIi1.m169Ll1(Context.class)).m146lLi1LL(new L11I() { // from class: I1II.I1I
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return TransportRegistrar.I1I(lli1ll);
            }
        }).m142IL(), I1I.I1I(LL1IL.IL1Iii(I1II.IL1Iii.class, InterfaceC3397il.class)).ILil(iIi1.m169Ll1(Context.class)).m146lLi1LL(new L11I() { // from class: I1II.I丨L
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return TransportRegistrar.ILil(lli1ll);
            }
        }).m142IL(), I1I.I1I(LL1IL.IL1Iii(ILil.class, InterfaceC3397il.class)).ILil(iIi1.m169Ll1(Context.class)).m146lLi1LL(new L11I() { // from class: I1II.l丨Li1LL
            @Override // I1LilL.L11I
            public final Object create(I1LilL.lLi1LL lli1ll) {
                return TransportRegistrar.IL1Iii(lli1ll);
            }
        }).m142IL(), p163li.L11I.ILil(LIBRARY_NAME, "19.0.0"));
    }
}
