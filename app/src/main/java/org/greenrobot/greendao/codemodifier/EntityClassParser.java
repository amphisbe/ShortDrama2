package org.greenrobot.greendao.codemodifier;

import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import java.io.File;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046LIIi.IL;
import p2841.AbstractC3824IiL;
import p2841.C3832ill;
import p2841.L11I;
import p2841.LIll;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B!\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/EntityClassParser;", "", "jdtOptions", "Ljava/util/Hashtable;", "", CreativeInfoManager.b, "(Ljava/util/Hashtable;Ljava/lang/String;)V", "getEncoding", "()Ljava/lang/String;", "getJdtOptions", "()Ljava/util/Hashtable;", "parse", "Lorg/greenrobot/greendao/codemodifier/ParsedEntity;", "javaFile", "Ljava/io/File;", "classesInPackage", "", "Companion", "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
public final class EntityClassParser {

    @NotNull
    private final String encoding;

    @NotNull
    private final Hashtable<String, String> jdtOptions;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int AST_PARSER_LEVEL = 8;

    @NotNull
    private static final int[] ignoredProblemIds = {16777218, 570425394, 33554502, 33554515, 67108964, 67108984, 134217857, 67109135, 268435846, 67109264, 16777541, 536871543, 67109498};

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/EntityClassParser$Companion;", "", "()V", "AST_PARSER_LEVEL", "", "getAST_PARSER_LEVEL", "()I", "ignoredProblemIds", "", "getIgnoredProblemIds", "()[I", "shouldReportProblem", "", "problemId", "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getAST_PARSER_LEVEL() {
            return EntityClassParser.AST_PARSER_LEVEL;
        }

        @NotNull
        public final int[] getIgnoredProblemIds() {
            return EntityClassParser.ignoredProblemIds;
        }

        public final boolean shouldReportProblem(int problemId) {
            return !ArraysKt.contains(getIgnoredProblemIds(), problemId);
        }
    }

    @NotNull
    public final String getEncoding() {
        return this.encoding;
    }

    @NotNull
    public final Hashtable<String, String> getJdtOptions() {
        return this.jdtOptions;
    }

    @Nullable
    public final ParsedEntity parse(@NotNull File javaFile, @NotNull List<String> classesInPackage) {
        Charset charsetForName = Charset.forName(this.encoding);
        Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(charsetName)");
        String text = FilesKt.readText(javaFile, charsetForName);
        L11I l11iM17427lLi1LL = L11I.m17427lLi1LL(AST_PARSER_LEVEL);
        l11iM17427lLi1LL.m17436il(this.jdtOptions);
        l11iM17427lLi1LL.m17431Ll1(8);
        ArrayList arrayList = null;
        l11iM17427lLi1LL.ILL(new String[0], new String[0], null, true);
        l11iM17427lLi1LL.m17435llL1ii("/" + javaFile.getPath());
        l11iM17427lLi1LL.m17432L11I(true);
        l11iM17427lLi1LL.m17434lIiI(true);
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        char[] charArray = text.toCharArray();
        Intrinsics.checkExpressionValueIsNotNull(charArray, "(this as java.lang.String).toCharArray()");
        l11iM17427lLi1LL.LlLI1(charArray);
        AbstractC3824IiL abstractC3824IiLIL1Iii = l11iM17427lLi1LL.IL1Iii(null);
        if (abstractC3824IiLIL1Iii == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.eclipse.jdt.core.dom.CompilationUnit");
        }
        C3832ill c3832ill = (C3832ill) abstractC3824IiLIL1Iii;
        IL[] ilArrM17664i11i = c3832ill.m17664i11i();
        if (ilArrM17664i11i != null) {
            arrayList = new ArrayList();
            for (IL it : ilArrM17664i11i) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                boolean zShouldReportProblem = INSTANCE.shouldReportProblem(it.ILil());
                if (!zShouldReportProblem) {
                    System.out.println("[Verbose] Ignoring parser problem in " + javaFile + AbstractJsonLexerKt.COLON + it.mo1981IiL() + ": " + it + FilenameUtils.EXTENSION_SEPARATOR);
                }
                if (zShouldReportProblem) {
                    arrayList.add(it);
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            KeepCommentVisitor keepCommentVisitor = new KeepCommentVisitor(c3832ill, StringsKt.split$default((CharSequence) text, new String[]{IOUtils.LINE_SEPARATOR_UNIX}, false, 0, 6, (Object) null));
            List commentList = c3832ill.iI();
            Intrinsics.checkExpressionValueIsNotNull(commentList, "commentList");
            for (Object obj : commentList) {
                if (obj instanceof LIll) {
                    ((LIll) obj).ILil(keepCommentVisitor);
                }
            }
            keepCommentVisitor.validateLineNumbers();
            EntityClassASTVisitor entityClassASTVisitor = new EntityClassASTVisitor(text, classesInPackage, keepCommentVisitor.getKeepFieldsStartLineNumber(), keepCommentVisitor.getKeepFieldsEndLineNumber());
            c3832ill.ILil(entityClassASTVisitor);
            return entityClassASTVisitor.createParsedEntity(javaFile, text);
        }
        System.err.println("Found " + arrayList.size() + " problem(s) parsing \"" + javaFile + "\":");
        int i = 0;
        for (Object obj2 : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            IL problem = (IL) obj2;
            PrintStream printStream = System.err;
            StringBuilder sb = new StringBuilder();
            sb.append('#');
            sb.append(i2);
            sb.append(" @");
            Intrinsics.checkExpressionValueIsNotNull(problem, "problem");
            sb.append(problem.mo1981IiL());
            sb.append(": ");
            sb.append(problem);
            sb.append(" (ID: ");
            sb.append(problem.ILil());
            sb.append("; error: ");
            sb.append(problem.Ilil());
            sb.append(')');
            printStream.println(sb.toString());
            i = i2;
        }
        IL first = (IL) arrayList.get(0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Found ");
        sb2.append(arrayList.size());
        sb2.append(" problem(s) parsing \"");
        sb2.append(javaFile);
        sb2.append("\". First problem:\n");
        sb2.append(first);
        sb2.append(" (");
        Intrinsics.checkExpressionValueIsNotNull(first, "first");
        sb2.append(first.ILil());
        sb2.append(" at line ");
        sb2.append(first.mo1981IiL());
        sb2.append(").\n");
        sb2.append("Run gradle with --info for more details.");
        throw new RuntimeException(sb2.toString());
    }

    public EntityClassParser(@NotNull Hashtable<String, String> hashtable, @NotNull String str) {
        this.jdtOptions = hashtable;
        this.encoding = str;
    }
}
