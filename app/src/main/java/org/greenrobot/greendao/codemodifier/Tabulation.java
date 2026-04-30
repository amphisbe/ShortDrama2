package org.greenrobot.greendao.codemodifier;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/Tabulation;", "", "tabChar", "", "size", "", "(CI)V", "getSize", "()I", "getTabChar", "()C", "component1", "component2", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
public final /* data */ class Tabulation {
    private final int size;
    private final char tabChar;

    public static /* synthetic */ Tabulation copy$default(Tabulation tabulation, char c, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            c = tabulation.tabChar;
        }
        if ((i2 & 2) != 0) {
            i = tabulation.size;
        }
        return tabulation.copy(c, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final char getTabChar() {
        return this.tabChar;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    @NotNull
    public final Tabulation copy(char tabChar, int size) {
        return new Tabulation(tabChar, size);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tabulation)) {
            return false;
        }
        Tabulation tabulation = (Tabulation) other;
        return this.tabChar == tabulation.tabChar && this.size == tabulation.size;
    }

    public int hashCode() {
        return (this.tabChar * 31) + this.size;
    }

    @NotNull
    public String toString() {
        return "Tabulation(tabChar=" + this.tabChar + ", size=" + this.size + ")";
    }

    public final int getSize() {
        return this.size;
    }

    public final char getTabChar() {
        return this.tabChar;
    }

    public Tabulation(char c, int i) {
        this.tabChar = c;
        this.size = i;
    }
}
