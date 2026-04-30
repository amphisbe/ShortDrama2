package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;
import p078LiLlI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class SubscriptionDisposable extends ReferenceDisposable<IL> {
    private static final long serialVersionUID = -707001650852963139L;

    @Override // io.reactivex.disposables.ReferenceDisposable
    public void onDisposed(@NonNull IL il2) {
        il2.cancel();
    }

    public SubscriptionDisposable(IL il2) {
        super(il2);
    }
}
