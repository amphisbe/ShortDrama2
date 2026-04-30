package org.greenrobot.greendao.codemodifier;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007¢\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007HÆ\u0003JM\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/ManyRelation;", "", "variable", "Lorg/greenrobot/greendao/codemodifier/Variable;", "mappedBy", "", "joinOnProperties", "", "Lorg/greenrobot/greendao/codemodifier/JoinOnProperty;", "joinEntitySpec", "Lorg/greenrobot/greendao/codemodifier/JoinEntitySpec;", "order", "Lorg/greenrobot/greendao/codemodifier/OrderProperty;", "(Lorg/greenrobot/greendao/codemodifier/Variable;Ljava/lang/String;Ljava/util/List;Lorg/greenrobot/greendao/codemodifier/JoinEntitySpec;Ljava/util/List;)V", "getJoinEntitySpec", "()Lorg/greenrobot/greendao/codemodifier/JoinEntitySpec;", "getJoinOnProperties", "()Ljava/util/List;", "getMappedBy", "()Ljava/lang/String;", "getOrder", "getVariable", "()Lorg/greenrobot/greendao/codemodifier/Variable;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
public final /* data */ class ManyRelation {

    @Nullable
    private final JoinEntitySpec joinEntitySpec;

    @NotNull
    private final List<JoinOnProperty> joinOnProperties;

    @Nullable
    private final String mappedBy;

    @Nullable
    private final List<OrderProperty> order;

    @NotNull
    private final Variable variable;

    public ManyRelation(@NotNull Variable variable, @Nullable String str, @NotNull List<JoinOnProperty> list, @Nullable JoinEntitySpec joinEntitySpec, @Nullable List<OrderProperty> list2) {
        this.variable = variable;
        this.mappedBy = str;
        this.joinOnProperties = list;
        this.joinEntitySpec = joinEntitySpec;
        this.order = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManyRelation copy$default(ManyRelation manyRelation, Variable variable, String str, List list, JoinEntitySpec joinEntitySpec, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            variable = manyRelation.variable;
        }
        if ((i & 2) != 0) {
            str = manyRelation.mappedBy;
        }
        if ((i & 4) != 0) {
            list = manyRelation.joinOnProperties;
        }
        if ((i & 8) != 0) {
            joinEntitySpec = manyRelation.joinEntitySpec;
        }
        if ((i & 16) != 0) {
            list2 = manyRelation.order;
        }
        List list3 = list2;
        List list4 = list;
        return manyRelation.copy(variable, str, list4, joinEntitySpec, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variable getVariable() {
        return this.variable;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMappedBy() {
        return this.mappedBy;
    }

    @NotNull
    public final List<JoinOnProperty> component3() {
        return this.joinOnProperties;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final JoinEntitySpec getJoinEntitySpec() {
        return this.joinEntitySpec;
    }

    @Nullable
    public final List<OrderProperty> component5() {
        return this.order;
    }

    @NotNull
    public final ManyRelation copy(@NotNull Variable variable, @Nullable String mappedBy, @NotNull List<JoinOnProperty> joinOnProperties, @Nullable JoinEntitySpec joinEntitySpec, @Nullable List<OrderProperty> order) {
        return new ManyRelation(variable, mappedBy, joinOnProperties, joinEntitySpec, order);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManyRelation)) {
            return false;
        }
        ManyRelation manyRelation = (ManyRelation) other;
        return Intrinsics.areEqual(this.variable, manyRelation.variable) && Intrinsics.areEqual(this.mappedBy, manyRelation.mappedBy) && Intrinsics.areEqual(this.joinOnProperties, manyRelation.joinOnProperties) && Intrinsics.areEqual(this.joinEntitySpec, manyRelation.joinEntitySpec) && Intrinsics.areEqual(this.order, manyRelation.order);
    }

    public int hashCode() {
        Variable variable = this.variable;
        int iHashCode = (variable != null ? variable.hashCode() : 0) * 31;
        String str = this.mappedBy;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        List<JoinOnProperty> list = this.joinOnProperties;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        JoinEntitySpec joinEntitySpec = this.joinEntitySpec;
        int iHashCode4 = (iHashCode3 + (joinEntitySpec != null ? joinEntitySpec.hashCode() : 0)) * 31;
        List<OrderProperty> list2 = this.order;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ManyRelation(variable=" + this.variable + ", mappedBy=" + this.mappedBy + ", joinOnProperties=" + this.joinOnProperties + ", joinEntitySpec=" + this.joinEntitySpec + ", order=" + this.order + ")";
    }

    public /* synthetic */ ManyRelation(Variable variable, String str, List list, JoinEntitySpec joinEntitySpec, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(variable, (i & 2) != 0 ? null : str, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? null : joinEntitySpec, (i & 16) != 0 ? null : list2);
    }

    @Nullable
    public final JoinEntitySpec getJoinEntitySpec() {
        return this.joinEntitySpec;
    }

    @NotNull
    public final List<JoinOnProperty> getJoinOnProperties() {
        return this.joinOnProperties;
    }

    @Nullable
    public final String getMappedBy() {
        return this.mappedBy;
    }

    @Nullable
    public final List<OrderProperty> getOrder() {
        return this.order;
    }

    @NotNull
    public final Variable getVariable() {
        return this.variable;
    }
}
