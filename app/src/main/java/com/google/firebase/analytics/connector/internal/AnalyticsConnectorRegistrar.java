package com.google.firebase.analytics.connector.internal;

import I1LilL.I1I;
import I1LilL.L11I;
import I1LilL.iIi1;
import LLL1.IL;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.lLi1LL;
import java.util.Arrays;
import java.util.List;
import lLi.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Keep
@KeepForSdk
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    @Keep
    @KeepForSdk
    public List<I1I> getComponents() {
        return Arrays.asList(I1I.Ilil(lIlii.class).ILil(iIi1.m169Ll1(lLi1LL.class)).ILil(iIi1.m169Ll1(Context.class)).ILil(iIi1.m169Ll1(IL.class)).m146lLi1LL(new L11I() { // from class: il.丨il
            @Override // I1LilL.L11I
            public final Object create(I1LilL.lLi1LL lli1ll) {
                return lLi.iIi1.m13020IL((lLi1LL) lli1ll.IL1Iii(lLi1LL.class), (Context) lli1ll.IL1Iii(Context.class), (IL) lli1ll.IL1Iii(IL.class));
            }
        }).Ilil().m142IL(), p163li.L11I.ILil("fire-analytics", "22.1.2"));
    }
}
