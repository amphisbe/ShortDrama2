package org.greenrobot.greendao.codemodifier;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/JoinEntitySpec;", "", "entityName", "", "sourceIdProperty", "targetIdProperty", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEntityName", "()Ljava/lang/String;", "getSourceIdProperty", "getTargetIdProperty", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
public final /* data */ class JoinEntitySpec {

    @NotNull
    private final String entityName;

    @NotNull
    private final String sourceIdProperty;

    @NotNull
    private final String targetIdProperty;

    public static /* synthetic */ JoinEntitySpec copy$default(JoinEntitySpec joinEntitySpec, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = joinEntitySpec.entityName;
        }
        if ((i & 2) != 0) {
            str2 = joinEntitySpec.sourceIdProperty;
        }
        if ((i & 4) != 0) {
            str3 = joinEntitySpec.targetIdProperty;
        }
        return joinEntitySpec.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntityName() {
        return this.entityName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSourceIdProperty() {
        return this.sourceIdProperty;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTargetIdProperty() {
        return this.targetIdProperty;
    }

    @NotNull
    public final JoinEntitySpec copy(@NotNull String entityName, @NotNull String sourceIdProperty, @NotNull String targetIdProperty) {
        return new JoinEntitySpec(entityName, sourceIdProperty, targetIdProperty);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JoinEntitySpec)) {
            return false;
        }
        JoinEntitySpec joinEntitySpec = (JoinEntitySpec) other;
        return Intrinsics.areEqual(this.entityName, joinEntitySpec.entityName) && Intrinsics.areEqual(this.sourceIdProperty, joinEntitySpec.sourceIdProperty) && Intrinsics.areEqual(this.targetIdProperty, joinEntitySpec.targetIdProperty);
    }

    public int hashCode() {
        String str = this.entityName;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.sourceIdProperty;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.targetIdProperty;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "JoinEntitySpec(entityName=" + this.entityName + ", sourceIdProperty=" + this.sourceIdProperty + ", targetIdProperty=" + this.targetIdProperty + ")";
    }

    @NotNull
    public final String getEntityName() {
        return this.entityName;
    }

    @NotNull
    public final String getSourceIdProperty() {
        return this.sourceIdProperty;
    }

    @NotNull
    public final String getTargetIdProperty() {
        return this.targetIdProperty;
    }

    public JoinEntitySpec(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this.entityName = str;
        this.sourceIdProperty = str2;
        this.targetIdProperty = str3;
    }
}
