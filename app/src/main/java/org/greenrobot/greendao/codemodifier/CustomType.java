package org.greenrobot.greendao.codemodifier;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/CustomType;", "", "converterClassName", "", "columnJavaType", "Lorg/greenrobot/greendao/codemodifier/VariableType;", "(Ljava/lang/String;Lorg/greenrobot/greendao/codemodifier/VariableType;)V", "getColumnJavaType", "()Lorg/greenrobot/greendao/codemodifier/VariableType;", "getConverterClassName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
public final /* data */ class CustomType {

    @NotNull
    private final VariableType columnJavaType;

    @NotNull
    private final String converterClassName;

    public static /* synthetic */ CustomType copy$default(CustomType customType, String str, VariableType variableType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customType.converterClassName;
        }
        if ((i & 2) != 0) {
            variableType = customType.columnJavaType;
        }
        return customType.copy(str, variableType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConverterClassName() {
        return this.converterClassName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VariableType getColumnJavaType() {
        return this.columnJavaType;
    }

    @NotNull
    public final CustomType copy(@NotNull String converterClassName, @NotNull VariableType columnJavaType) {
        return new CustomType(converterClassName, columnJavaType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomType)) {
            return false;
        }
        CustomType customType = (CustomType) other;
        return Intrinsics.areEqual(this.converterClassName, customType.converterClassName) && Intrinsics.areEqual(this.columnJavaType, customType.columnJavaType);
    }

    public int hashCode() {
        String str = this.converterClassName;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        VariableType variableType = this.columnJavaType;
        return iHashCode + (variableType != null ? variableType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CustomType(converterClassName=" + this.converterClassName + ", columnJavaType=" + this.columnJavaType + ")";
    }

    @NotNull
    public final VariableType getColumnJavaType() {
        return this.columnJavaType;
    }

    @NotNull
    public final String getConverterClassName() {
        return this.converterClassName;
    }

    public CustomType(@NotNull String str, @NotNull VariableType variableType) {
        this.converterClassName = str;
        this.columnJavaType = variableType;
    }
}
