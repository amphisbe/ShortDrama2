package org.greenrobot.greendao.codemodifier;

import iI11.iILLL1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.formatter.ILil;
import org.jetbrains.annotations.NotNull;
import p210IlL.lI11lLL;
import p233L1.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0005¨\u0006\u0011"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/Formatter;", "", "Lorg/greenrobot/greendao/codemodifier/Formatting;", "formatting", "<init>", "(Lorg/greenrobot/greendao/codemodifier/Formatting;)V", "", "javaCode", "format", "(Ljava/lang/String;)Ljava/lang/String;", "Lorg/greenrobot/eclipse/jdt/internal/formatter/ILil;", "formatter", "Lorg/greenrobot/eclipse/jdt/internal/formatter/ILil;", "Lorg/greenrobot/greendao/codemodifier/Formatting;", "getFormatting", "()Lorg/greenrobot/greendao/codemodifier/Formatting;", "setFormatting", "greendao-code-modifier"}, k = 1, mv = {1, 4, 0})
public final class Formatter {
    private final ILil formatter;

    @NotNull
    private Formatting formatting;

    @NotNull
    public final String format(@NotNull String javaCode) {
        lLi1LL lli1llILil = this.formatter.ILil(4, javaCode, 0, javaCode.length(), 0, IOUtils.LINE_SEPARATOR_UNIX);
        iILLL1 iilll1 = new iILLL1(javaCode);
        if (lli1llILil == null) {
            throw new RuntimeException("Can't format the code. Check syntax correctness of the code.");
        }
        lli1llILil.m15841lLi1LL(iilll1);
        String str = iilll1.get();
        Intrinsics.checkExpressionValueIsNotNull(str, "doc.get()");
        return str;
    }

    @NotNull
    public final Formatting getFormatting() {
        return this.formatting;
    }

    public final void setFormatting(@NotNull Formatting formatting) {
        this.formatting = formatting;
    }

    public Formatter(@NotNull Formatting formatting) {
        int i;
        this.formatting = formatting;
        lI11lLL li11lllM15742llI11I = lI11lLL.m15742llI11I();
        Intrinsics.checkExpressionValueIsNotNull(li11lllM15742llI11I, "DefaultCodeFormatterOpti…JavaConventionsSettings()");
        lI11lLL li11lll = new lI11lLL(li11lllM15742llI11I.m15748I11IIi());
        li11lll.f19373Ii11I1 = this.formatting.getTabulation().getSize();
        if (this.formatting.getTabulation().getTabChar() == ' ') {
            i = 2;
        } else {
            i = 1;
        }
        li11lll.f33294iL = i;
        li11lll.f19425LlllL = this.formatting.getLineWidth();
        this.formatter = new ILil(li11lll);
    }
}
