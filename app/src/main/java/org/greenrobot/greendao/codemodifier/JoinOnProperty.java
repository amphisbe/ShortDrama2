package org.greenrobot.greendao.codemodifier;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.share.internal.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/JoinOnProperty;", "", ShareConstants.FEED_SOURCE_PARAM, "", TypedValues.AttributesType.S_TARGET, "(Ljava/lang/String;Ljava/lang/String;)V", "getSource", "()Ljava/lang/String;", "getTarget", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
public final /* data */ class JoinOnProperty {

    @NotNull
    private final String source;

    @NotNull
    private final String target;

    public static /* synthetic */ JoinOnProperty copy$default(JoinOnProperty joinOnProperty, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = joinOnProperty.source;
        }
        if ((i & 2) != 0) {
            str2 = joinOnProperty.target;
        }
        return joinOnProperty.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    @NotNull
    public final JoinOnProperty copy(@NotNull String source, @NotNull String target) {
        return new JoinOnProperty(source, target);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JoinOnProperty)) {
            return false;
        }
        JoinOnProperty joinOnProperty = (JoinOnProperty) other;
        return Intrinsics.areEqual(this.source, joinOnProperty.source) && Intrinsics.areEqual(this.target, joinOnProperty.target);
    }

    public int hashCode() {
        String str = this.source;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.target;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "JoinOnProperty(source=" + this.source + ", target=" + this.target + ")";
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final String getTarget() {
        return this.target;
    }

    public JoinOnProperty(@NotNull String str, @NotNull String str2) {
        this.source = str;
        this.target = str2;
    }
}
