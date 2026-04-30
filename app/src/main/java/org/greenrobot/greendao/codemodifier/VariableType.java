package org.greenrobot.greendao.codemodifier;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/VariableType;", "", "name", "", "isPrimitive", "", "originalName", "typeArguments", "", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;)V", "()Z", "getName", "()Ljava/lang/String;", "getOriginalName", "simpleName", "getSimpleName", "getTypeArguments", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
public final /* data */ class VariableType {
    private final boolean isPrimitive;

    @NotNull
    private final String name;

    @NotNull
    private final String originalName;

    @Nullable
    private final List<VariableType> typeArguments;

    public VariableType(@NotNull String str, boolean z, @NotNull String str2, @Nullable List<VariableType> list) {
        this.name = str;
        this.isPrimitive = z;
        this.originalName = str2;
        this.typeArguments = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VariableType copy$default(VariableType variableType, String str, boolean z, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = variableType.name;
        }
        if ((i & 2) != 0) {
            z = variableType.isPrimitive;
        }
        if ((i & 4) != 0) {
            str2 = variableType.originalName;
        }
        if ((i & 8) != 0) {
            list = variableType.typeArguments;
        }
        return variableType.copy(str, z, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPrimitive() {
        return this.isPrimitive;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOriginalName() {
        return this.originalName;
    }

    @Nullable
    public final List<VariableType> component4() {
        return this.typeArguments;
    }

    @NotNull
    public final VariableType copy(@NotNull String name, boolean isPrimitive, @NotNull String originalName, @Nullable List<VariableType> typeArguments) {
        return new VariableType(name, isPrimitive, originalName, typeArguments);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VariableType)) {
            return false;
        }
        VariableType variableType = (VariableType) other;
        return Intrinsics.areEqual(this.name, variableType.name) && this.isPrimitive == variableType.isPrimitive && Intrinsics.areEqual(this.originalName, variableType.originalName) && Intrinsics.areEqual(this.typeArguments, variableType.typeArguments);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z = this.isPrimitive;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode + r2) * 31;
        String str2 = this.originalName;
        int iHashCode2 = (i + (str2 != null ? str2.hashCode() : 0)) * 31;
        List<VariableType> list = this.typeArguments;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VariableType(name=" + this.name + ", isPrimitive=" + this.isPrimitive + ", originalName=" + this.originalName + ", typeArguments=" + this.typeArguments + ")";
    }

    public /* synthetic */ VariableType(String str, boolean z, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, str2, (i & 8) != 0 ? null : list);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getOriginalName() {
        return this.originalName;
    }

    @NotNull
    public final String getSimpleName() {
        return StringsKt.substringAfterLast$default(this.name, FilenameUtils.EXTENSION_SEPARATOR, (String) null, 2, (Object) null);
    }

    @Nullable
    public final List<VariableType> getTypeArguments() {
        return this.typeArguments;
    }

    public final boolean isPrimitive() {
        return this.isPrimitive;
    }
}
