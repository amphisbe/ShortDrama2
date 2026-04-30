package org.greenrobot.greendao.codemodifier;

import androidx.webkit.ProxyConfig;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p158lLili.IL1Iii;
import p2841.AbstractC3824IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/CodeCompare;", "", "<init>", "()V", "", "code", "unformatCode", "(Ljava/lang/String;)Ljava/lang/String;", "", "codeHash", "(Ljava/lang/String;)I", "L丨丨丨1/I丨iL;", "node", "", "isSameCode", "(L丨丨丨1/I丨iL;Ljava/lang/String;)Z", "Lkotlin/text/Regex;", "regexTooManySpaces", "Lkotlin/text/Regex;", "regexUselessSpaces", "regexJavaCommentMl", "regexJavaCommentSl", "regexGeneratedAnnotation", "LlLili丨丨/IL1Iii;", "murmur", "LlLili丨丨/IL1Iii;", "greendao-code-modifier"}, k = 1, mv = {1, 4, 0})
public final class CodeCompare {
    public static final CodeCompare INSTANCE = new CodeCompare();
    private static final Regex regexTooManySpaces = new Regex("[ \\n\\t\\r]+");
    private static final Regex regexUselessSpaces = new Regex("\\s?(\\W)\\s?");
    private static final Regex regexJavaCommentMl = new Regex("/\\*([^\\*]|\\*(?!/))*?\\*/");
    private static final Regex regexJavaCommentSl = new Regex("//(.*)$");
    private static final Regex regexGeneratedAnnotation = new Regex("@(org.greenrobot.greendao.annotation.)?Generated[(][^)]+[)]");
    private static final IL1Iii murmur = new IL1Iii();

    public final int codeHash(@NotNull String code) {
        IL1Iii iL1Iii = murmur;
        iL1Iii.reset();
        String strUnformatCode = unformatCode(regexGeneratedAnnotation.replace(code, ""));
        Charset charset = Charsets.UTF_8;
        if (strUnformatCode == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = strUnformatCode.getBytes(charset);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        iL1Iii.update(bytes);
        return (((int) iL1Iii.getValue()) << 1) >>> 1;
    }

    public final boolean isSameCode(@NotNull AbstractC3824IiL node, @NotNull String code) {
        CodeCompare codeCompare = INSTANCE;
        String string = node.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "node.toString()");
        return Intrinsics.areEqual(codeCompare.unformatCode(string), codeCompare.unformatCode(code));
    }

    @NotNull
    public final String unformatCode(@NotNull String code) {
        String strReplace = regexUselessSpaces.replace(regexTooManySpaces.replace(regexJavaCommentMl.replace(regexJavaCommentSl.replace(code, "/*$1*/"), new Function1<MatchResult, String>() { // from class: org.greenrobot.greendao.codemodifier.CodeCompare.unformatCode.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final String invoke(@NotNull MatchResult matchResult) {
                StringBuilder sb = new StringBuilder();
                sb.append("/*");
                String strReplace$default = StringsKt.replace$default(matchResult.getValue(), ProxyConfig.MATCH_ALL_SCHEMES, "", false, 4, (Object) null);
                if (strReplace$default == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                sb.append(StringsKt.trim((CharSequence) strReplace$default).toString());
                sb.append("*/");
                return sb.toString();
            }
        }), " "), "$1");
        if (strReplace != null) {
            return StringsKt.trim((CharSequence) strReplace).toString();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    private CodeCompare() {
    }
}
