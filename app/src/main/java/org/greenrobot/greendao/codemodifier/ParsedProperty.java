package org.greenrobot.greendao.codemodifier;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t¢\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003JW\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\tHÆ\u0001J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u000bHÖ\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/ParsedProperty;", "", "variable", "Lorg/greenrobot/greendao/codemodifier/Variable;", "id", "Lorg/greenrobot/greendao/codemodifier/EntityIdParams;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "Lorg/greenrobot/greendao/codemodifier/PropertyIndex;", "isNotNull", "", "dbName", "", "customType", "Lorg/greenrobot/greendao/codemodifier/CustomType;", "unique", "(Lorg/greenrobot/greendao/codemodifier/Variable;Lorg/greenrobot/greendao/codemodifier/EntityIdParams;Lorg/greenrobot/greendao/codemodifier/PropertyIndex;ZLjava/lang/String;Lorg/greenrobot/greendao/codemodifier/CustomType;Z)V", "getCustomType", "()Lorg/greenrobot/greendao/codemodifier/CustomType;", "getDbName", "()Ljava/lang/String;", "getId", "()Lorg/greenrobot/greendao/codemodifier/EntityIdParams;", "getIndex", "()Lorg/greenrobot/greendao/codemodifier/PropertyIndex;", "()Z", "getUnique", "getVariable", "()Lorg/greenrobot/greendao/codemodifier/Variable;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
public final /* data */ class ParsedProperty {

    @Nullable
    private final CustomType customType;

    @Nullable
    private final String dbName;

    @Nullable
    private final EntityIdParams id;

    @Nullable
    private final PropertyIndex index;
    private final boolean isNotNull;
    private final boolean unique;

    @NotNull
    private final Variable variable;

    public ParsedProperty(@NotNull Variable variable, @Nullable EntityIdParams entityIdParams, @Nullable PropertyIndex propertyIndex, boolean z, @Nullable String str, @Nullable CustomType customType, boolean z2) {
        this.variable = variable;
        this.id = entityIdParams;
        this.index = propertyIndex;
        this.isNotNull = z;
        this.dbName = str;
        this.customType = customType;
        this.unique = z2;
    }

    public static /* synthetic */ ParsedProperty copy$default(ParsedProperty parsedProperty, Variable variable, EntityIdParams entityIdParams, PropertyIndex propertyIndex, boolean z, String str, CustomType customType, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            variable = parsedProperty.variable;
        }
        if ((i & 2) != 0) {
            entityIdParams = parsedProperty.id;
        }
        if ((i & 4) != 0) {
            propertyIndex = parsedProperty.index;
        }
        if ((i & 8) != 0) {
            z = parsedProperty.isNotNull;
        }
        if ((i & 16) != 0) {
            str = parsedProperty.dbName;
        }
        if ((i & 32) != 0) {
            customType = parsedProperty.customType;
        }
        if ((i & 64) != 0) {
            z2 = parsedProperty.unique;
        }
        CustomType customType2 = customType;
        boolean z3 = z2;
        String str2 = str;
        PropertyIndex propertyIndex2 = propertyIndex;
        return parsedProperty.copy(variable, entityIdParams, propertyIndex2, z, str2, customType2, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variable getVariable() {
        return this.variable;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EntityIdParams getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PropertyIndex getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsNotNull() {
        return this.isNotNull;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDbName() {
        return this.dbName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CustomType getCustomType() {
        return this.customType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getUnique() {
        return this.unique;
    }

    @NotNull
    public final ParsedProperty copy(@NotNull Variable variable, @Nullable EntityIdParams id, @Nullable PropertyIndex index, boolean isNotNull, @Nullable String dbName, @Nullable CustomType customType, boolean unique) {
        return new ParsedProperty(variable, id, index, isNotNull, dbName, customType, unique);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParsedProperty)) {
            return false;
        }
        ParsedProperty parsedProperty = (ParsedProperty) other;
        return Intrinsics.areEqual(this.variable, parsedProperty.variable) && Intrinsics.areEqual(this.id, parsedProperty.id) && Intrinsics.areEqual(this.index, parsedProperty.index) && this.isNotNull == parsedProperty.isNotNull && Intrinsics.areEqual(this.dbName, parsedProperty.dbName) && Intrinsics.areEqual(this.customType, parsedProperty.customType) && this.unique == parsedProperty.unique;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        Variable variable = this.variable;
        int iHashCode = (variable != null ? variable.hashCode() : 0) * 31;
        EntityIdParams entityIdParams = this.id;
        int iHashCode2 = (iHashCode + (entityIdParams != null ? entityIdParams.hashCode() : 0)) * 31;
        PropertyIndex propertyIndex = this.index;
        int iHashCode3 = (iHashCode2 + (propertyIndex != null ? propertyIndex.hashCode() : 0)) * 31;
        boolean z = this.isNotNull;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode3 + r2) * 31;
        String str = this.dbName;
        int iHashCode4 = (i + (str != null ? str.hashCode() : 0)) * 31;
        CustomType customType = this.customType;
        int iHashCode5 = (iHashCode4 + (customType != null ? customType.hashCode() : 0)) * 31;
        boolean z2 = this.unique;
        return iHashCode5 + (z2 ? 1 : z2);
    }

    @NotNull
    public String toString() {
        return "ParsedProperty(variable=" + this.variable + ", id=" + this.id + ", index=" + this.index + ", isNotNull=" + this.isNotNull + ", dbName=" + this.dbName + ", customType=" + this.customType + ", unique=" + this.unique + ")";
    }

    public /* synthetic */ ParsedProperty(Variable variable, EntityIdParams entityIdParams, PropertyIndex propertyIndex, boolean z, String str, CustomType customType, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(variable, (i & 2) != 0 ? null : entityIdParams, (i & 4) != 0 ? null : propertyIndex, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : customType, (i & 64) != 0 ? false : z2);
    }

    @Nullable
    public final CustomType getCustomType() {
        return this.customType;
    }

    @Nullable
    public final String getDbName() {
        return this.dbName;
    }

    @Nullable
    public final EntityIdParams getId() {
        return this.id;
    }

    @Nullable
    public final PropertyIndex getIndex() {
        return this.index;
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
