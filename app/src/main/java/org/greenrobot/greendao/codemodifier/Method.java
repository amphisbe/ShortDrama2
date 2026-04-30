package org.greenrobot.greendao.codemodifier;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.greendao.codemodifier.Generatable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p2841.iI1L1Ll;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ@\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0014J\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b&\u0010\u0014R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u001a¨\u0006-"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/Method;", "Lorg/greenrobot/greendao/codemodifier/Generatable;", "L丨丨丨1/iI1L1丨Ll;", "", "name", "", "Lorg/greenrobot/greendao/codemodifier/Variable;", "parameters", "node", "Lorg/greenrobot/greendao/codemodifier/GeneratorHint;", ViewHierarchyConstants.HINT_KEY, "<init>", "(Ljava/lang/String;Ljava/util/List;L丨丨丨1/iI1L1丨Ll;Lorg/greenrobot/greendao/codemodifier/GeneratorHint;)V", "paramsTypes", "", "hasSignature", "(Ljava/lang/String;Ljava/util/List;)Z", "params", "hasFullSignature", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()L丨丨丨1/iI1L1丨Ll;", "component4", "()Lorg/greenrobot/greendao/codemodifier/GeneratorHint;", "copy", "(Ljava/lang/String;Ljava/util/List;L丨丨丨1/iI1L1丨Ll;Lorg/greenrobot/greendao/codemodifier/GeneratorHint;)Lorg/greenrobot/greendao/codemodifier/Method;", InAppPurchaseConstants.METHOD_TO_STRING, "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "Ljava/util/List;", "getParameters", "L丨丨丨1/iI1L1丨Ll;", "getNode", "Lorg/greenrobot/greendao/codemodifier/GeneratorHint;", "getHint", "greendao-code-modifier"}, k = 1, mv = {1, 4, 0})
public final /* data */ class Method implements Generatable<iI1L1Ll> {

    @Nullable
    private final GeneratorHint hint;

    @NotNull
    private final String name;

    @NotNull
    private final iI1L1Ll node;

    @NotNull
    private final List<Variable> parameters;

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<Variable> component2() {
        return this.parameters;
    }

    @Nullable
    public final GeneratorHint component4() {
        return getHint();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Method)) {
            return false;
        }
        Method method = (Method) other;
        return Intrinsics.areEqual(this.name, method.name) && Intrinsics.areEqual(this.parameters, method.parameters) && Intrinsics.areEqual(getNode(), method.getNode()) && Intrinsics.areEqual(getHint(), method.getHint());
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<Variable> list = this.parameters;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        iI1L1Ll node = getNode();
        int iHashCode3 = (iHashCode2 + (node != null ? node.hashCode() : 0)) * 31;
        GeneratorHint hint = getHint();
        return iHashCode3 + (hint != null ? hint.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Method(name=" + this.name + ", parameters=" + this.parameters + ", node=" + getNode() + ", hint=" + getHint() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Method copy$default(Method method, String str, List list, iI1L1Ll ii1l1ll, GeneratorHint generatorHint, int i, Object obj) {
        if ((i & 1) != 0) {
            str = method.name;
        }
        if ((i & 2) != 0) {
            list = method.parameters;
        }
        if ((i & 4) != 0) {
            ii1l1ll = method.getNode();
        }
        if ((i & 8) != 0) {
            generatorHint = method.getHint();
        }
        return method.copy(str, list, ii1l1ll, generatorHint);
    }

    @NotNull
    public final Method copy(@NotNull String name, @NotNull List<Variable> parameters, @NotNull iI1L1Ll node, @Nullable GeneratorHint hint) {
        return new Method(name, parameters, node, hint);
    }

    @Override // org.greenrobot.greendao.codemodifier.Generatable
    @Nullable
    public GeneratorHint getHint() {
        return this.hint;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Override // org.greenrobot.greendao.codemodifier.Generatable
    @NotNull
    public iI1L1Ll getNode() {
        return this.node;
    }

    @NotNull
    public final List<Variable> getParameters() {
        return this.parameters;
    }

    public final boolean hasFullSignature(@NotNull String name, @NotNull List<Variable> params) {
        return Intrinsics.areEqual(this.name, name) && Intrinsics.areEqual(this.parameters, params);
    }

    public final boolean hasSignature(@NotNull String name, @NotNull List<String> paramsTypes) {
        if (!Intrinsics.areEqual(this.name, name)) {
            return false;
        }
        List<Variable> list = this.parameters;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Variable) it.next()).getType().getName());
        }
        if (Intrinsics.areEqual(arrayList, paramsTypes)) {
            return true;
        }
        List<Variable> list2 = this.parameters;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((Variable) it2.next()).getType().getSimpleName());
        }
        return Intrinsics.areEqual(arrayList2, paramsTypes);
    }

    public Method(@NotNull String str, @NotNull List<Variable> list, @NotNull iI1L1Ll ii1l1ll, @Nullable GeneratorHint generatorHint) {
        this.name = str;
        this.parameters = list;
        this.node = ii1l1ll;
        this.hint = generatorHint;
    }

    @NotNull
    public final iI1L1Ll component3() {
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
