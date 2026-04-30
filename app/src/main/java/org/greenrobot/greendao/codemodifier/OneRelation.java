package org.greenrobot.greendao.codemodifier;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000eR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/OneRelation;", "", "variable", "Lorg/greenrobot/greendao/codemodifier/Variable;", "foreignKeyField", "", "columnName", "isNotNull", "", "unique", "(Lorg/greenrobot/greendao/codemodifier/Variable;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getColumnName", "()Ljava/lang/String;", "getForeignKeyField", "()Z", "getUnique", "getVariable", "()Lorg/greenrobot/greendao/codemodifier/Variable;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
public final /* data */ class OneRelation {

    @Nullable
    private final String columnName;

    @Nullable
    private final String foreignKeyField;
    private final boolean isNotNull;
    private final boolean unique;

    @NotNull
    private final Variable variable;

    public OneRelation(@NotNull Variable variable, @Nullable String str, @Nullable String str2, boolean z, boolean z2) {
        this.variable = variable;
        this.foreignKeyField = str;
        this.columnName = str2;
        this.isNotNull = z;
        this.unique = z2;
    }

    public static /* synthetic */ OneRelation copy$default(OneRelation oneRelation, Variable variable, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            variable = oneRelation.variable;
        }
        if ((i & 2) != 0) {
            str = oneRelation.foreignKeyField;
        }
        if ((i & 4) != 0) {
            str2 = oneRelation.columnName;
        }
        if ((i & 8) != 0) {
            z = oneRelation.isNotNull;
        }
        if ((i & 16) != 0) {
            z2 = oneRelation.unique;
        }
        boolean z3 = z2;
        String str3 = str2;
        return oneRelation.copy(variable, str, str3, z, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variable getVariable() {
        return this.variable;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getForeignKeyField() {
        return this.foreignKeyField;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getColumnName() {
        return this.columnName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsNotNull() {
        return this.isNotNull;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getUnique() {
        return this.unique;
    }

    @NotNull
    public final OneRelation copy(@NotNull Variable variable, @Nullable String foreignKeyField, @Nullable String columnName, boolean isNotNull, boolean unique) {
        return new OneRelation(variable, foreignKeyField, columnName, isNotNull, unique);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneRelation)) {
            return false;
        }
        OneRelation oneRelation = (OneRelation) other;
        return Intrinsics.areEqual(this.variable, oneRelation.variable) && Intrinsics.areEqual(this.foreignKeyField, oneRelation.foreignKeyField) && Intrinsics.areEqual(this.columnName, oneRelation.columnName) && this.isNotNull == oneRelation.isNotNull && this.unique == oneRelation.unique;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public int hashCode() {
        Variable variable = this.variable;
        int iHashCode = (variable != null ? variable.hashCode() : 0) * 31;
        String str = this.foreignKeyField;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.columnName;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.isNotNull;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode3 + r1) * 31;
        boolean z2 = this.unique;
        return i + (z2 ? 1 : z2);
    }

    @NotNull
    public String toString() {
        return "OneRelation(variable=" + this.variable + ", foreignKeyField=" + this.foreignKeyField + ", columnName=" + this.columnName + ", isNotNull=" + this.isNotNull + ", unique=" + this.unique + ")";
    }

    public /* synthetic */ OneRelation(Variable variable, String str, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(variable, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
    }

    @Nullable
    public final String getColumnName() {
        return this.columnName;
    }

    @Nullable
    public final String getForeignKeyField() {
        return this.foreignKeyField;
    }

    public final boolean getUnique() {
        return this.unique;
    }

    @NotNull
    public final Variable getVariable() {
        return this.variable;
    }

    public final boolean isNotNull() {
        return this.isNotNull;
    }
}
