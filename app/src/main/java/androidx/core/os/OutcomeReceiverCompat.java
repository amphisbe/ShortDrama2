package androidx.core.os;

import java.lang.Throwable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public interface OutcomeReceiverCompat<R, E extends Throwable> {
    void onError(E e);

    void onResult(R r);
}
