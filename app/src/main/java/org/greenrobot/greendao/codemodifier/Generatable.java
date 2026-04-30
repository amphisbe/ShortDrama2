package org.greenrobot.greendao.codemodifier;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.greendao.codemodifier.GeneratorHint;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p2841.LL1IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0011"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/Generatable;", "L丨丨丨1/LL1IL;", "NodeType", "", "Lorg/greenrobot/greendao/codemodifier/GeneratorHint;", "getHint", "()Lorg/greenrobot/greendao/codemodifier/GeneratorHint;", ViewHierarchyConstants.HINT_KEY, "getNode", "()L丨丨丨1/LL1IL;", "node", "", "getGenerated", "()Z", "generated", "getKeep", "keep", "greendao-code-modifier"}, k = 1, mv = {1, 4, 0})
public interface Generatable<NodeType extends LL1IL> {
    boolean getGenerated();

    @Nullable
    GeneratorHint getHint();

    boolean getKeep();

    @NotNull
    NodeType getNode();

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public static final class DefaultImpls {
        public static <NodeType extends LL1IL> boolean getGenerated(Generatable<NodeType> generatable) {
            return generatable.getHint() instanceof GeneratorHint.Generated;
        }

        public static <NodeType extends LL1IL> boolean getKeep(Generatable<NodeType> generatable) {
            return Intrinsics.areEqual(generatable.getHint(), GeneratorHint.Keep.INSTANCE);
        }
    }
}
