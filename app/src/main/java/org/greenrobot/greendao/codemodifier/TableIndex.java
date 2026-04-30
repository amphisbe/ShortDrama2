package org.greenrobot.greendao.codemodifier;

import com.facebook.GraphRequest;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/TableIndex;", "", "name", "", GraphRequest.FIELDS_PARAM, "", "Lorg/greenrobot/greendao/codemodifier/OrderProperty;", "unique", "", "(Ljava/lang/String;Ljava/util/List;Z)V", "getFields", "()Ljava/util/List;", "getName", "()Ljava/lang/String;", "getUnique", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
public final /* data */ class TableIndex {

    @NotNull
    private final List<OrderProperty> fields;

    @Nullable
    private final String name;
    private final boolean unique;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TableIndex copy$default(TableIndex tableIndex, String str, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tableIndex.name;
        }
        if ((i & 2) != 0) {
            list = tableIndex.fields;
        }
        if ((i & 4) != 0) {
            z = tableIndex.unique;
        }
        return tableIndex.copy(str, list, z);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<OrderProperty> component2() {
        return this.fields;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getUnique() {
        return this.unique;
    }

    @NotNull
    public final TableIndex copy(@Nullable String name, @NotNull List<OrderProperty> fields, boolean unique) {
        return new TableIndex(name, fields, unique);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TableIndex)) {
            return false;
        }
        TableIndex tableIndex = (TableIndex) other;
        return Intrinsics.areEqual(this.name, tableIndex.name) && Intrinsics.areEqual(this.fields, tableIndex.fields) && this.unique == tableIndex.unique;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<OrderProperty> list = this.fields;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        boolean z = this.unique;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode2 + r1;
    }

    @NotNull
    public String toString() {
        return "TableIndex(name=" + this.name + ", fields=" + this.fields + ", unique=" + this.unique + ")";
    }

    @NotNull
    public final List<OrderProperty> getFields() {
        return this.fields;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final boolean getUnique() {
        return this.unique;
    }

    public TableIndex(@Nullable String str, @NotNull List<OrderProperty> list, boolean z) {
        this.name = str;
        this.fields = list;
        this.unique = z;
    }
}
