package org.greenrobot.greendao.codemodifier;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/FormattingOptions;", "", "tabulation", "Lorg/greenrobot/greendao/codemodifier/Tabulation;", "lineWidth", "", "(Lorg/greenrobot/greendao/codemodifier/Tabulation;Ljava/lang/Integer;)V", "getLineWidth", "()Ljava/lang/Integer;", "setLineWidth", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTabulation", "()Lorg/greenrobot/greendao/codemodifier/Tabulation;", "setTabulation", "(Lorg/greenrobot/greendao/codemodifier/Tabulation;)V", "toFormatting", "Lorg/greenrobot/greendao/codemodifier/Formatting;", "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
public final class FormattingOptions {

    @Nullable
    private Integer lineWidth;

    @Nullable
    private Tabulation tabulation;

    public FormattingOptions() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public FormattingOptions(@Nullable Tabulation tabulation, @Nullable Integer num) {
        this.tabulation = tabulation;
        this.lineWidth = num;
    }

    @Nullable
    public final Integer getLineWidth() {
        return this.lineWidth;
    }

    @Nullable
    public final Tabulation getTabulation() {
        return this.tabulation;
    }

    public final void setLineWidth(@Nullable Integer num) {
        this.lineWidth = num;
    }

    public final void setTabulation(@Nullable Tabulation tabulation) {
        this.tabulation = tabulation;
    }

    @Nullable
    public final Formatting toFormatting() {
        Tabulation tabulation = this.tabulation;
        Integer num = this.lineWidth;
        if (tabulation == null || num == null) {
            return null;
        }
        return new Formatting(tabulation, num.intValue());
    }

    public /* synthetic */ FormattingOptions(Tabulation tabulation, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : tabulation, (i & 2) != 0 ? null : num);
    }
}
