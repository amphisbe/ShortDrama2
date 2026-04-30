package org.greenrobot.greendao.codemodifier;

import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p2841.C3832ill;
import p2841.lI1I1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/KeepCommentVisitor;", "Lorg/greenrobot/greendao/codemodifier/LazyVisitor;", "L丨丨丨1/il丨l丨;", "entityUnit", "", "", "sourceSplit", "<init>", "(L丨丨丨1/il丨l丨;Ljava/util/List;)V", "L丨丨丨1/lI1I1;", "node", "", "visit", "(L丨丨丨1/lI1I1;)Z", "", "validateLineNumbers", "()V", "", "keepFieldsStartLineNumber", "I", "getKeepFieldsStartLineNumber", "()I", "setKeepFieldsStartLineNumber", "(I)V", "keepFieldsEndLineNumber", "getKeepFieldsEndLineNumber", "setKeepFieldsEndLineNumber", "L丨丨丨1/il丨l丨;", "getEntityUnit", "()L丨丨丨1/il丨l丨;", "Ljava/util/List;", "getSourceSplit", "()Ljava/util/List;", "greendao-code-modifier"}, k = 1, mv = {1, 4, 0})
public final class KeepCommentVisitor extends LazyVisitor {

    @NotNull
    private final C3832ill entityUnit;

    @NotNull
    private final List<String> sourceSplit;
    private int keepFieldsStartLineNumber = -1;
    private int keepFieldsEndLineNumber = -1;

    @NotNull
    public final C3832ill getEntityUnit() {
        return this.entityUnit;
    }

    public final int getKeepFieldsEndLineNumber() {
        return this.keepFieldsEndLineNumber;
    }

    public final int getKeepFieldsStartLineNumber() {
        return this.keepFieldsStartLineNumber;
    }

    @NotNull
    public final List<String> getSourceSplit() {
        return this.sourceSplit;
    }

    public final void setKeepFieldsEndLineNumber(int i) {
        this.keepFieldsEndLineNumber = i;
    }

    public final void setKeepFieldsStartLineNumber(int i) {
        this.keepFieldsStartLineNumber = i;
    }

    public final void validateLineNumbers() {
        int i;
        int i2 = this.keepFieldsStartLineNumber;
        if (i2 == -1 || (i = this.keepFieldsEndLineNumber) == -1 || i < i2) {
            this.keepFieldsStartLineNumber = -1;
            this.keepFieldsEndLineNumber = -1;
        }
    }

    @Override // org.greenrobot.greendao.codemodifier.LazyVisitor, p2841.AbstractC3828Ll1
    public boolean visit(@NotNull lI1I1 node) {
        int iM17662iiIIi11 = this.entityUnit.m17662iiIIi11(node.I11li1());
        String str = this.sourceSplit.get(iM17662iiIIi11 - 1);
        if (str == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        String string = StringsKt.trim((CharSequence) str).toString();
        if (StringsKt.startsWith$default(string, "// KEEP FIELDS END", false, 2, (Object) null)) {
            this.keepFieldsEndLineNumber = iM17662iiIIi11;
        } else if (StringsKt.startsWith$default(string, "// KEEP FIELDS", false, 2, (Object) null)) {
            this.keepFieldsStartLineNumber = iM17662iiIIi11;
        }
        return false;
    }

    public KeepCommentVisitor(@NotNull C3832ill c3832ill, @NotNull List<String> list) {
        this.entityUnit = c3832ill;
        this.sourceSplit = list;
    }
}
