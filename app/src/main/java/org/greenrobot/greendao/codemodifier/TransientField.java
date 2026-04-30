package org.greenrobot.greendao.codemodifier;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.greendao.codemodifier.Generatable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p2841.L1iI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/TransientField;", "Lorg/greenrobot/greendao/codemodifier/Generatable;", "L丨丨丨1/L1iI1;", "Lorg/greenrobot/greendao/codemodifier/Variable;", "variable", "node", "Lorg/greenrobot/greendao/codemodifier/GeneratorHint;", ViewHierarchyConstants.HINT_KEY, "<init>", "(Lorg/greenrobot/greendao/codemodifier/Variable;L丨丨丨1/L1iI1;Lorg/greenrobot/greendao/codemodifier/GeneratorHint;)V", "component1", "()Lorg/greenrobot/greendao/codemodifier/Variable;", "component2", "()L丨丨丨1/L1iI1;", "component3", "()Lorg/greenrobot/greendao/codemodifier/GeneratorHint;", "copy", "(Lorg/greenrobot/greendao/codemodifier/Variable;L丨丨丨1/L1iI1;Lorg/greenrobot/greendao/codemodifier/GeneratorHint;)Lorg/greenrobot/greendao/codemodifier/TransientField;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lorg/greenrobot/greendao/codemodifier/Variable;", "getVariable", "L丨丨丨1/L1iI1;", "getNode", "Lorg/greenrobot/greendao/codemodifier/GeneratorHint;", "getHint", "greendao-code-modifier"}, k = 1, mv = {1, 4, 0})
public final /* data */ class TransientField implements Generatable<L1iI1> {

    @Nullable
    private final GeneratorHint hint;

    @NotNull
    private final L1iI1 node;

    @NotNull
    private final Variable variable;

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Variable getVariable() {
        return this.variable;
    }

    @Nullable
    public final GeneratorHint component3() {
        return getHint();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransientField)) {
            return false;
        }
        TransientField transientField = (TransientField) other;
        return Intrinsics.areEqual(this.variable, transientField.variable) && Intrinsics.areEqual(getNode(), transientField.getNode()) && Intrinsics.areEqual(getHint(), transientField.getHint());
    }

    public int hashCode() {
        Variable variable = this.variable;
        int iHashCode = (variable != null ? variable.hashCode() : 0) * 31;
        L1iI1 node = getNode();
        int iHashCode2 = (iHashCode + (node != null ? node.hashCode() : 0)) * 31;
        GeneratorHint hint = getHint();
        return iHashCode2 + (hint != null ? hint.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TransientField(variable=" + this.variable + ", node=" + getNode() + ", hint=" + getHint() + ")";
    }

    public static /* synthetic */ TransientField copy$default(TransientField transientField, Variable variable, L1iI1 l1iI1, GeneratorHint generatorHint, int i, Object obj) {
        if ((i & 1) != 0) {
            variable = transientField.variable;
        }
        if ((i & 2) != 0) {
            l1iI1 = transientField.getNode();
        }
        if ((i & 4) != 0) {
            generatorHint = transientField.getHint();
        }
        return transientField.copy(variable, l1iI1, generatorHint);
    }

    @NotNull
    public final TransientField copy(@NotNull Variable variable, @NotNull L1iI1 node, @Nullable GeneratorHint hint) {
        return new TransientField(variable, node, hint);
    }

    @Override // org.greenrobot.greendao.codemodifier.Generatable
    @Nullable
    public GeneratorHint getHint() {
        return this.hint;
    }

    @Override // org.greenrobot.greendao.codemodifier.Generatable
    @NotNull
    public L1iI1 getNode() {
        return this.node;
    }

    @NotNull
    public final Variable getVariable() {
        return this.variable;
    }

    public TransientField(@NotNull Variable variable, @NotNull L1iI1 l1iI1, @Nullable GeneratorHint generatorHint) {
        this.variable = variable;
        this.node = l1iI1;
        this.hint = generatorHint;
    }

    @NotNull
    public final L1iI1 component2() {
        return getNode();
    }

    @Override // org.greenrobot.greendao.codemodifier.Generatable
    public boolean getGenerated() {
        return Generatable.DefaultImpls.getGenerated(this);
    }

    @Override // org.greenrobot.greendao.codemodifier.Generatable
    public boolean getKeep() {
        return Generatable.DefaultImpls.getKeep(this);
    }
}
