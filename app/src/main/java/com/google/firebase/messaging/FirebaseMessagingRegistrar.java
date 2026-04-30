package com.google.firebase.messaging;

import I1LilL.L11I;
import I1LilL.LL1IL;
import I1LilL.iIi1;
import I1LilL.lLi1LL;
import LLL1.IL;
import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.Arrays;
import java.util.List;
import p104iLiliI.IiL;
import p123iliiL.InterfaceC3397il;
import p163li.InterfaceC3670il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Keep
@KeepForSdk
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging IL1Iii(LL1IL ll1il, lLi1LL lli1ll) {
        com.google.firebase.lLi1LL lli1ll2 = (com.google.firebase.lLi1LL) lli1ll.IL1Iii(com.google.firebase.lLi1LL.class);
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(lli1ll.IL1Iii(p145l1iII.IL1Iii.class));
        return new FirebaseMessaging(lli1ll2, null, lli1ll.mo154iILLL1(InterfaceC3670il.class), lli1ll.mo154iILLL1(HeartBeatInfo.class), (IiL) lli1ll.IL1Iii(IiL.class), lli1ll.mo152IiL(ll1il), (IL) lli1ll.IL1Iii(IL.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<I1LilL.I1I> getComponents() {
        final LL1IL ll1ilIL1Iii = LL1IL.IL1Iii(I1II.ILil.class, InterfaceC3397il.class);
        return Arrays.asList(I1LilL.I1I.Ilil(FirebaseMessaging.class).m143IiL(LIBRARY_NAME).ILil(iIi1.m169Ll1(com.google.firebase.lLi1LL.class)).ILil(iIi1.m168IiL(p145l1iII.IL1Iii.class)).ILil(iIi1.m172il(InterfaceC3670il.class)).ILil(iIi1.m172il(HeartBeatInfo.class)).ILil(iIi1.m169Ll1(IiL.class)).ILil(iIi1.m170L11I(ll1ilIL1Iii)).ILil(iIi1.m169Ll1(IL.class)).m146lLi1LL(new L11I() { // from class: liIi.丨丨
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return FirebaseMessagingRegistrar.IL1Iii(ll1ilIL1Iii, lli1ll);
            }
        }).I1I().m142IL(), p163li.L11I.ILil(LIBRARY_NAME, "24.1.0"));
    }
}
