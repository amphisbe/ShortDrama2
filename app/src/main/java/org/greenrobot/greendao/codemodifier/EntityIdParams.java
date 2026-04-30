package org.greenrobot.greendao.codemodifier;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/EntityIdParams;", "", "autoincrement", "", "(Z)V", "getAutoincrement", "()Z", "component1", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
public final /* data */ class EntityIdParams {
    private final boolean autoincrement;

    public static /* synthetic */ EntityIdParams copy$default(EntityIdParams entityIdParams, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = entityIdParams.autoincrement;
        }
        return entityIdParams.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAutoincrement() {
        return this.autoincrement;
    }

    @NotNull
    public final EntityIdParams copy(boolean autoincrement) {
        return new EntityIdParams(autoincrement);
    }

    public boolean equals(@Nullable Object other) {
        if (this != other) {
            return (other instanceof EntityIdParams) && this.autoincrement == ((EntityIdParams) other).autoincrement;
        }
        return true;
    }

    public int hashCode() {
        boolean z = this.autoincrement;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    @NotNull
    public String toString() {
        return "EntityIdParams(autoincrement=" + this.autoincrement + ")";
    }

    public final boolean getAutoincrement() {
        return this.autoincrement;
    }

    public EntityIdParams(boolean z) {
        this.autoincrement = z;
    }
}
