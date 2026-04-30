package io.adjoe.protection;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class AdjoeProtectionNativeException extends AdjoeProtectionException {
    public AdjoeProtectionNativeException(Throwable th) {
        super("Init error", th);
    }

    @Override // io.adjoe.protection.AdjoeProtectionException, java.lang.Throwable
    public String getMessage() {
        return "AdjoeProtectionNative: " + super.getMessage();
    }
}
