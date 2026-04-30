package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class ap extends ag {
    final /* synthetic */ aq a;

    @Override // com.google.android.play.core.integrity.ag
    public final Task b(Activity activity, Bundle bundle) {
        return this.a.a.b(activity, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap(aq aqVar, String str, long j) {
        super(str, j);
        Objects.requireNonNull(aqVar);
        this.a = aqVar;
    }
}
