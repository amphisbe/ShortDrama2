package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.f3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2192f3 implements N2 {
    @Override // com.inmobi.media.N2
    public final void a(Config config) {
        List<String> listEmptyList;
        AdConfig.ContextualDataConfig contextualData;
        Intrinsics.checkNotNullParameter(config, "config");
        synchronized (this) {
            try {
                C2224h3 c2224h3 = C2224h3.a;
                Intrinsics.checkNotNullExpressionValue("h3", "<get-TAG>(...)");
                C2224h3.e = (AdConfig) config;
                String str = C2224h3.g;
                AdConfig adConfig = C2224h3.e;
                if (adConfig == null || (contextualData = adConfig.getContextualData()) == null || (listEmptyList = contextualData.getSkipFields()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(C2240i3.j);
                arrayList.removeAll(listEmptyList);
                String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null);
                C2224h3.g = strJoinToString$default;
                if (!Intrinsics.areEqual(strJoinToString$default, str)) {
                    c2224h3.e();
                }
                C2224h3.a();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
