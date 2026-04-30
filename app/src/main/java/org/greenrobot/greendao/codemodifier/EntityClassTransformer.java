package org.greenrobot.greendao.codemodifier;

import com.facebook.share.internal.ShareConstants;
import com.tapjoy.TJAdUnitConstants;
import com.thinkup.core.common.n.mo;
import iI11.iILLL1;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.greendao.codemodifier.GeneratorHint;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p151lIiI11i.IL1Iii;
import p151lIiI11i.ILil;
import p2841.AbstractC3824IiL;
import p2841.C3832ill;
import p2841.C3851I;
import p2841.L1iI1;
import p2841.LL1IL;
import p2841.iI1L1Ll;
import p2841.iI1LI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0010\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u0011*\u0006\u0012\u0002\b\u00030\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0005¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u000e¢\u0006\u0004\b%\u0010&J)\u0010*\u001a\u00020\u00112\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050'2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050)¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0011¢\u0006\u0004\b,\u0010-J7\u0010/\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00052\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050.\"\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050)¢\u0006\u0004\b/\u00100J7\u00101\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00052\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050.\"\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050)¢\u0006\u0004\b1\u00100J)\u00105\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00052\u0006\u00103\u001a\u0002022\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0011¢\u0006\u0004\b7\u0010-J\r\u00108\u001a\u00020\u0011¢\u0006\u0004\b8\u0010-J\u000f\u00109\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b9\u0010:R\u001c\u0010<\u001a\n ;*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001c\u0010E\u001a\n ;*\u0004\u0018\u00010D0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001c\u0010H\u001a\n ;*\u0004\u0018\u00010G0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001c\u0010J\u001a\n ;*\u0004\u0018\u00010G0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010IR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u000e0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00050K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010MR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010O\u001a\u0004\bP\u0010QR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010R\u001a\u0004\bS\u0010TR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010U\u001a\u0004\bV\u0010WR\u0018\u0010Z\u001a\u00020\u0005*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bX\u0010Y¨\u0006["}, d2 = {"Lorg/greenrobot/greendao/codemodifier/EntityClassTransformer;", "", "Lorg/greenrobot/greendao/codemodifier/ParsedEntity;", "parsedEntity", "Ljava/util/Hashtable;", "", "jdtOptions", "Lorg/greenrobot/greendao/codemodifier/FormattingOptions;", "formattingOptions", "Ljava/nio/charset/Charset;", "charset", "<init>", "(Lorg/greenrobot/greendao/codemodifier/ParsedEntity;Ljava/util/Hashtable;Lorg/greenrobot/greendao/codemodifier/FormattingOptions;Ljava/nio/charset/Charset;)V", "code", "L丨丨丨1/I丨iL;", "replaceOld", "insertAfter", "", "insertMethod", "(Ljava/lang/String;L丨丨丨1/I丨iL;L丨丨丨1/I丨iL;)V", "insertField", "(Ljava/lang/String;L丨丨丨1/I丨iL;)V", "newNode", "oldNode", "orInsertAfter", "replaceNode", "(L丨丨丨1/I丨iL;L丨丨丨1/I丨iL;L丨丨丨1/I丨iL;)V", "Lorg/greenrobot/greendao/codemodifier/Generatable;", "checkKeepPresent", "(Lorg/greenrobot/greendao/codemodifier/Generatable;)V", ShareConstants.FEED_SOURCE_PARAM, "replaceHashStub", "(Ljava/lang/String;)Ljava/lang/String;", "name", "ensureImport", "(Ljava/lang/String;)V", "node", "remove", "(L丨丨丨1/I丨iL;)V", "", "paramTypes", "Lkotlin/Function0;", "defConstructor", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "ensureDefaultConstructor", "()V", "", "defMethod", "(Ljava/lang/String;[Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "defMethodIfMissing", "Lorg/greenrobot/greendao/codemodifier/VariableType;", "type", "comment", "defField", "(Ljava/lang/String;Lorg/greenrobot/greendao/codemodifier/VariableType;Ljava/lang/String;)V", "annotateLegacyKeepFields", "writeToFile", "writeToString", "()Ljava/lang/String;", "kotlin.jvm.PlatformType", "cu", "L丨丨丨1/I丨iL;", "Lorg/greenrobot/greendao/codemodifier/Formatting;", "formatting", "Lorg/greenrobot/greendao/codemodifier/Formatting;", "Lorg/greenrobot/greendao/codemodifier/Formatter;", "formatter", "Lorg/greenrobot/greendao/codemodifier/Formatter;", "LlIiI丨11i/IL1Iii;", "astRewrite", "LlIiI丨11i/IL1Iii;", "LlIiI丨11i/ILil;", "importsRewrite", "LlIiI丨11i/ILil;", "bodyRewrite", "", "keepNodes", "Ljava/util/Set;", "addedImports", "Lorg/greenrobot/greendao/codemodifier/ParsedEntity;", "getParsedEntity", "()Lorg/greenrobot/greendao/codemodifier/ParsedEntity;", "Ljava/util/Hashtable;", "getJdtOptions", "()Ljava/util/Hashtable;", "Ljava/nio/charset/Charset;", "getCharset", "()Ljava/nio/charset/Charset;", "getSourceLine", "(L丨丨丨1/I丨iL;)Ljava/lang/String;", "sourceLine", "greendao-code-modifier"}, k = 1, mv = {1, 4, 0})
public final class EntityClassTransformer {
    private final Set<String> addedImports;
    private final IL1Iii astRewrite;
    private final ILil bodyRewrite;

    @NotNull
    private final Charset charset;
    private final AbstractC3824IiL cu;
    private final Formatter formatter;
    private final Formatting formatting;
    private final ILil importsRewrite;

    @NotNull
    private final Hashtable<String, String> jdtOptions;
    private final Set<AbstractC3824IiL> keepNodes;

    @NotNull
    private final ParsedEntity parsedEntity;

    public EntityClassTransformer(@NotNull ParsedEntity parsedEntity, @NotNull Hashtable<String, String> hashtable, @Nullable FormattingOptions formattingOptions, @NotNull Charset charset) {
        this.parsedEntity = parsedEntity;
        this.jdtOptions = hashtable;
        this.charset = charset;
        AbstractC3824IiL cu = parsedEntity.getNode().iIlLiL();
        this.cu = cu;
        Formatting formattingDetect = (formattingOptions == null || (formattingDetect = formattingOptions.toFormatting()) == null) ? Formatting.INSTANCE.detect(parsedEntity.getSource(), formattingOptions) : formattingDetect;
        this.formatting = formattingDetect;
        this.formatter = new Formatter(formattingDetect);
        Intrinsics.checkExpressionValueIsNotNull(cu, "cu");
        IL1Iii IL1Iii2 = IL1Iii.IL1Iii(cu.m17309Ll1());
        this.astRewrite = IL1Iii2;
        this.importsRewrite = IL1Iii2.Ilil(cu, C3832ill.f34317I11L);
        this.bodyRewrite = IL1Iii2.Ilil(parsedEntity.getNode(), C3851I.f20937LLlI1);
        this.keepNodes = new LinkedHashSet();
        this.addedImports = new LinkedHashSet();
        Tabulation tabulation = formattingDetect.getTabulation();
        hashtable.put("org.greenrobot.eclipse.jdt.core.formatter.tabulation.char", tabulation.getTabChar() == ' ' ? "space" : "tab");
        hashtable.put("org.greenrobot.eclipse.jdt.core.formatter.tabulation.size", String.valueOf(tabulation.getSize()));
    }

    private final void replaceNode(AbstractC3824IiL newNode, AbstractC3824IiL oldNode, AbstractC3824IiL orInsertAfter) {
        if (oldNode != null) {
            this.bodyRewrite.I1I(newNode, oldNode, null);
            remove(oldNode);
        } else if (orInsertAfter != null) {
            this.bodyRewrite.I1I(newNode, orInsertAfter, null);
        } else {
            this.bodyRewrite.m12902IL(newNode, null);
        }
    }

    public final void ensureImport(@NotNull String name) {
        String strSubstringBeforeLast = StringsKt.substringBeforeLast(name, FilenameUtils.EXTENSION_SEPARATOR, "");
        String strSubstringAfterLast = StringsKt.substringAfterLast(strSubstringBeforeLast, mo.ono, "");
        if (Intrinsics.areEqual(strSubstringBeforeLast, this.parsedEntity.getPackageName()) || Intrinsics.areEqual(strSubstringAfterLast, this.parsedEntity.getName()) || JdtUtilsKt.has(this.parsedEntity.getImports(), name) || this.addedImports.contains(name)) {
            return;
        }
        AbstractC3824IiL cu = this.cu;
        Intrinsics.checkExpressionValueIsNotNull(cu, "cu");
        iI1LI id = cu.m17309Ll1().I11li1();
        Intrinsics.checkExpressionValueIsNotNull(id, "id");
        AbstractC3824IiL cu2 = this.cu;
        Intrinsics.checkExpressionValueIsNotNull(cu2, "cu");
        p2841.IL1Iii iL1IiiM17309Ll1 = cu2.m17309Ll1();
        List listSplit$default = StringsKt.split$default((CharSequence) name, new char[]{FilenameUtils.EXTENSION_SEPARATOR}, false, 0, 6, (Object) null);
        if (listSplit$default == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.util.Collection<T>");
        }
        Object[] array = listSplit$default.toArray(new String[0]);
        if (array == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        id.m17500iILilI(iL1IiiM17309Ll1.m17250LlLLL((String[]) array));
        this.importsRewrite.m12902IL(id, null);
        this.addedImports.add(name);
    }

    public static /* synthetic */ void defField$default(EntityClassTransformer entityClassTransformer, String str, VariableType variableType, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        entityClassTransformer.defField(str, variableType, str2);
    }

    private final String getSourceLine(@NotNull AbstractC3824IiL abstractC3824IiL) {
        return this.parsedEntity.getSourceFile().getPath() + AbstractJsonLexerKt.COLON + JdtUtilsKt.getLineNumber(abstractC3824IiL);
    }

    private final void insertField(String code, AbstractC3824IiL replaceOld) {
        if (replaceOld != null && CodeCompare.INSTANCE.isSameCode(replaceOld, code)) {
            this.keepNodes.add(replaceOld);
            return;
        }
        AbstractC3824IiL newField = this.astRewrite.ILil(this.formatter.format(code), 23);
        Intrinsics.checkExpressionValueIsNotNull(newField, "newField");
        replaceNode(newField, replaceOld, this.parsedEntity.getLastFieldDeclaration());
    }

    public static /* synthetic */ void insertField$default(EntityClassTransformer entityClassTransformer, String str, AbstractC3824IiL abstractC3824IiL, int i, Object obj) {
        if ((i & 2) != 0) {
            abstractC3824IiL = null;
        }
        entityClassTransformer.insertField(str, abstractC3824IiL);
    }

    private final void insertMethod(String code, AbstractC3824IiL replaceOld, AbstractC3824IiL insertAfter) {
        if (replaceOld != null && CodeCompare.INSTANCE.isSameCode(replaceOld, code)) {
            this.keepNodes.add(replaceOld);
            return;
        }
        AbstractC3824IiL newMethod = this.astRewrite.ILil(this.formatter.format(code), 31);
        Intrinsics.checkExpressionValueIsNotNull(newMethod, "newMethod");
        replaceNode(newMethod, replaceOld, insertAfter);
    }

    private final String replaceHashStub(String source) {
        return StringsKt.replace$default(source, EntityClassTransformerKt.getHASH_STUB(), String.valueOf(CodeCompare.INSTANCE.codeHash(source)), false, 4, (Object) null);
    }

    public final void annotateLegacyKeepFields() {
        if (this.parsedEntity.getLegacyTransientFields().isEmpty()) {
            return;
        }
        ensureImport("org.greenrobot.greendao.annotation.Transient");
        for (TransientField transientField : this.parsedEntity.getLegacyTransientFields()) {
            insertField("@Transient\n                       private " + transientField.getVariable().getType().getSimpleName() + ' ' + transientField.getVariable().getName() + ';', transientField.getNode());
        }
    }

    public final void defConstructor(@NotNull List<String> paramTypes, @NotNull Function0<String> code) {
        iI1L1Ll node;
        Object next;
        Object next2;
        Iterator<T> it = this.parsedEntity.getConstructors().iterator();
        while (true) {
            node = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Method) next).hasSignature(this.parsedEntity.getName(), paramTypes)) {
                    break;
                }
            }
        }
        Method method = (Method) next;
        if (method != null) {
            if (!method.getGenerated()) {
                checkKeepPresent(method);
                return;
            }
            String strReplaceHashStub = replaceHashStub(code.invoke());
            iI1L1Ll node2 = method.getNode();
            AbstractC3824IiL lastConstructorDeclaration = this.parsedEntity.getLastConstructorDeclaration();
            if (lastConstructorDeclaration == null) {
                lastConstructorDeclaration = this.parsedEntity.getLastFieldDeclaration();
            }
            insertMethod(strReplaceHashStub, node2, lastConstructorDeclaration);
            return;
        }
        Iterator<T> it2 = this.parsedEntity.getConstructors().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it2.next();
                if (((Method) next2).getGenerated()) {
                    break;
                }
            }
        }
        Method method2 = (Method) next2;
        if (method2 == null) {
            String strReplaceHashStub2 = replaceHashStub(code.invoke());
            AbstractC3824IiL lastConstructorDeclaration2 = this.parsedEntity.getLastConstructorDeclaration();
            if (lastConstructorDeclaration2 == null) {
                lastConstructorDeclaration2 = this.parsedEntity.getLastFieldDeclaration();
            }
            insertMethod(strReplaceHashStub2, null, lastConstructorDeclaration2);
            return;
        }
        if (method2.getParameters().isEmpty() || paramTypes.isEmpty()) {
            this.keepNodes.add(method2.getNode());
        } else {
            node = method2.getNode();
        }
        String strReplaceHashStub3 = replaceHashStub(code.invoke());
        AbstractC3824IiL lastConstructorDeclaration3 = this.parsedEntity.getLastConstructorDeclaration();
        if (lastConstructorDeclaration3 == null) {
            lastConstructorDeclaration3 = this.parsedEntity.getLastFieldDeclaration();
        }
        insertMethod(strReplaceHashStub3, node, lastConstructorDeclaration3);
    }

    public final void defField(@NotNull String name, @NotNull VariableType type, @Nullable String comment) {
        Object next;
        String str;
        Iterator<T> it = this.parsedEntity.getTransientFields().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((TransientField) next).getVariable().getName(), name)) {
                    break;
                }
            }
        }
        TransientField transientField = (TransientField) next;
        if (transientField != null && !transientField.getGenerated()) {
            checkKeepPresent(transientField);
            return;
        }
        if (!type.isPrimitive() && !Intrinsics.areEqual(type.getName(), type.getSimpleName())) {
            ensureImport(type.getName());
        }
        StringBuilder sb = new StringBuilder();
        if (comment != null) {
            str = "/** " + comment + " */\n";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append("@Generated(hash = ");
        sb.append(EntityClassTransformerKt.getHASH_STUB());
        sb.append(")\nprivate transient ");
        sb.append(type.getSimpleName());
        sb.append(' ');
        sb.append(name);
        sb.append(';');
        insertField(replaceHashStub(sb.toString()), transientField != null ? transientField.getNode() : null);
    }

    public final void defMethod(@NotNull String name, @NotNull String[] paramTypes, @NotNull Function0<String> code) {
        Object next;
        Iterator<T> it = this.parsedEntity.getMethods().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Method) next).hasSignature(name, ArraysKt.toList(paramTypes))) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Method method = (Method) next;
        if (method != null && !method.getGenerated()) {
            checkKeepPresent(method);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : paramTypes) {
            if (StringsKt.contains$default((CharSequence) str, FilenameUtils.EXTENSION_SEPARATOR, false, 2, (Object) null)) {
                arrayList.add(str);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ensureImport((String) it2.next());
        }
        String strReplaceHashStub = replaceHashStub(code.invoke());
        iI1L1Ll node = method != null ? method.getNode() : null;
        AbstractC3824IiL lastMethodDeclaration = this.parsedEntity.getLastMethodDeclaration();
        if (lastMethodDeclaration == null) {
            lastMethodDeclaration = this.parsedEntity.getLastConstructorDeclaration();
        }
        if (lastMethodDeclaration == null) {
            lastMethodDeclaration = this.parsedEntity.getLastFieldDeclaration();
        }
        insertMethod(strReplaceHashStub, node, lastMethodDeclaration);
    }

    public final void defMethodIfMissing(@NotNull String name, @NotNull String[] paramTypes, @NotNull Function0<String> code) {
        Object next;
        Iterator<T> it = this.parsedEntity.getMethods().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Method) next).hasSignature(name, ArraysKt.toList(paramTypes))) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (((Method) next) == null) {
            ArrayList arrayList = new ArrayList();
            for (String str : paramTypes) {
                if (StringsKt.contains$default((CharSequence) str, FilenameUtils.EXTENSION_SEPARATOR, false, 2, (Object) null)) {
                    arrayList.add(str);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ensureImport((String) it2.next());
            }
            String strInvoke = code.invoke();
            AbstractC3824IiL lastMethodDeclaration = this.parsedEntity.getLastMethodDeclaration();
            if (lastMethodDeclaration == null) {
                lastMethodDeclaration = this.parsedEntity.getLastConstructorDeclaration();
            }
            if (lastMethodDeclaration == null) {
                lastMethodDeclaration = this.parsedEntity.getLastFieldDeclaration();
            }
            insertMethod(strInvoke, null, lastMethodDeclaration);
        }
    }

    public final void ensureDefaultConstructor() {
        Object next;
        Iterator<T> it = this.parsedEntity.getConstructors().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Method) next).getParameters().isEmpty()) {
                    break;
                }
            }
        }
        Method method = (Method) next;
        if (method != null && !method.getGenerated()) {
            this.keepNodes.add(method.getNode());
            return;
        }
        String str = "public " + this.parsedEntity.getName() + "() {\n                    }";
        iI1L1Ll node = method != null ? method.getNode() : null;
        AbstractC3824IiL lastConstructorDeclaration = this.parsedEntity.getLastConstructorDeclaration();
        if (lastConstructorDeclaration == null) {
            lastConstructorDeclaration = this.parsedEntity.getLastFieldDeclaration();
        }
        insertMethod(str, node, lastConstructorDeclaration);
    }

    @NotNull
    public final Charset getCharset() {
        return this.charset;
    }

    @NotNull
    public final Hashtable<String, String> getJdtOptions() {
        return this.jdtOptions;
    }

    @NotNull
    public final ParsedEntity getParsedEntity() {
        return this.parsedEntity;
    }

    public final void remove(@NotNull AbstractC3824IiL node) {
        this.bodyRewrite.m12904lLi1LL(node, null);
    }

    @Nullable
    public final String writeToString() {
        Function1<Iterable<? extends Generatable<?>>, Unit> function1 = new Function1<Iterable<? extends Generatable<?>>, Unit>() { // from class: org.greenrobot.greendao.codemodifier.EntityClassTransformer.writeToString.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Iterable<? extends Generatable<?>> iterable) {
                invoke2(iterable);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Iterable<? extends Generatable<?>> iterable) {
                Iterator it = SequencesKt.filter(CollectionsKt.asSequence(iterable), new Function1<Generatable<?>, Boolean>() { // from class: org.greenrobot.greendao.codemodifier.EntityClassTransformer.writeToString.1.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(Generatable<?> generatable) {
                        return Boolean.valueOf(invoke2(generatable));
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final boolean invoke2(@NotNull Generatable<?> generatable) {
                        return generatable.getGenerated() && !EntityClassTransformer.this.keepNodes.contains(generatable.getNode());
                    }
                }).iterator();
                while (it.hasNext()) {
                    EntityClassTransformer.this.remove(((Generatable) it.next()).getNode());
                }
            }
        };
        ParsedEntity parsedEntity = this.parsedEntity;
        function1.invoke2((Iterable<? extends Generatable<?>>) parsedEntity.getConstructors());
        function1.invoke2((Iterable<? extends Generatable<?>>) parsedEntity.getMethods());
        function1.invoke2((Iterable<? extends Generatable<?>>) parsedEntity.getTransientFields());
        iILLL1 iilll1 = new iILLL1(this.parsedEntity.getSource());
        this.astRewrite.m12901il(iilll1, this.jdtOptions).m15841lLi1LL(iilll1);
        String str = iilll1.get();
        if (Intrinsics.areEqual(str, this.parsedEntity.getSource())) {
            return null;
        }
        return str;
    }

    private final void checkKeepPresent(@NotNull Generatable<?> generatable) {
        String str;
        LL1IL node = generatable.getNode();
        if (node instanceof iI1L1Ll) {
            if (((iI1L1Ll) node).m17454iILiiLl()) {
                str = "constructor";
            } else {
                str = TJAdUnitConstants.String.METHOD;
            }
        } else if (node instanceof L1iI1) {
            str = "field";
        } else {
            str = "declaration";
        }
        GeneratorHint hint = generatable.getHint();
        if (Intrinsics.areEqual(hint, GeneratorHint.Keep.INSTANCE)) {
            System.out.println((Object) ("Keep " + str + " in " + getSourceLine(node)));
            return;
        }
        if (hint != null) {
            return;
        }
        throw new RuntimeException(StringsKt.trimIndent("Can't replace " + str + " in " + getSourceLine(node) + " with generated version.\n                    If you would like to keep it, it should be explicitly marked with @Keep annotation.\n                    Otherwise please mark it with @Generated annotation"));
    }

    public final void writeToFile() {
        String strWriteToString = writeToString();
        if (strWriteToString != null) {
            System.out.println((Object) ("Change " + this.parsedEntity.getSourceFile().getPath()));
            FilesKt.writeText(this.parsedEntity.getSourceFile(), strWriteToString, this.charset);
            return;
        }
        System.out.println((Object) ("Skip " + this.parsedEntity.getSourceFile().getPath()));
    }

    public /* synthetic */ EntityClassTransformer(ParsedEntity parsedEntity, Hashtable hashtable, FormattingOptions formattingOptions, Charset charset, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsedEntity, hashtable, formattingOptions, (i & 8) != 0 ? Charsets.UTF_8 : charset);
    }
}
