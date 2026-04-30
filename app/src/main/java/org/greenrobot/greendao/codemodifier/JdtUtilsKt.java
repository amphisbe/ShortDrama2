package org.greenrobot.greendao.codemodifier;

import com.thinkup.core.common.n.mo;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.osgi.framework.ServicePermission;
import p2841.AbstractC3824IiL;
import p2841.C3832ill;
import p2841.C3842L;
import p2841.C3854l1L;
import p2841.I;
import p2841.I11IIi;
import p2841.I11L;
import p2841.IL1;
import p2841.LllL;
import p2841.i1lL1l;
import p2841.iI1LI;
import p2841.iIli1;
import p2841.iL11ll;
import p2841.iil1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aA\u0010\u000f\u001a\u00020\u0002*\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011¢\u0006\u0004\b\u0005\u0010\u0013\u001a\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aA\u0010\u001b\u001a\u00020\u0002*\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r¢\u0006\u0004\b\u001b\u0010\u001c\"\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0015\u0010\"\u001a\u00020\u0002*\u00020\t8F¢\u0006\u0006\u001a\u0004\b \u0010!\"\u0015\u0010$\u001a\u00020\u0002*\u00020\t8F¢\u0006\u0006\u001a\u0004\b#\u0010!\"\u0017\u0010)\u001a\u0004\u0018\u00010&*\u00020%8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"", "L丨丨丨1/iI丨1LI;", "", "qualifiedName", "", "has", "(Ljava/lang/Iterable;Ljava/lang/String;)Z", "isStrict", "(Ljava/lang/Iterable;)Z", "L丨丨丨1/I11II丨i;", "outerClassName", "imports", "sourcePkg", "", "classesInPackage", "resolveName", "(L丨丨丨1/I11II丨i;Ljava/lang/String;Ljava/lang/Iterable;Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "Lkotlin/reflect/KClass;", "klass", "(Ljava/lang/Iterable;Lkotlin/reflect/KClass;)Z", "L丨丨丨1/IL1;", "fieldName", "L丨丨丨1/I丨;", ServicePermission.GET, "(L丨丨丨1/IL1;Ljava/lang/String;)L丨丨丨1/I丨;", "L丨丨丨1/丨丨LllL;", "containingClassIdentifier", "typeName", "(L丨丨丨1/丨丨LllL;Ljava/lang/String;Ljava/lang/Iterable;Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "", "JavaLangTypes", "Ljava/util/Set;", "getSimpleName", "(L丨丨丨1/I11II丨i;)Ljava/lang/String;", "simpleName", "getQualifier", "qualifier", "L丨丨丨1/I丨iL;", "", "getLineNumber", "(L丨丨丨1/I丨iL;)Ljava/lang/Integer;", "lineNumber", "greendao-code-modifier"}, k = 2, mv = {1, 4, 0})
public final class JdtUtilsKt {
    private static final Set<String> JavaLangTypes = SetsKt.setOf((Object[]) new String[]{"Long", "Byte", "Integer", "Boolean", "Short", "Float", "Double", "String"});

    public static final boolean has(Iterable<? extends iI1LI> iterable, String str) {
        String strSubstringBeforeLast = StringsKt.substringBeforeLast(str, FilenameUtils.EXTENSION_SEPARATOR, "");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        for (iI1LI ii1li : iterable) {
            I11IIi name = ii1li.iI();
            Intrinsics.checkExpressionValueIsNotNull(name, "name");
            if (Intrinsics.areEqual(name.m17197I(), str)) {
                return true;
            }
            if (ii1li.m17499LlLiLL() && (name instanceof C3842L) && Intrinsics.areEqual(((C3842L) name).m17197I(), strSubstringBeforeLast)) {
                return true;
            }
        }
        return false;
    }

    public static final String getQualifier(I11IIi i11IIi) {
        if (!(i11IIi instanceof C3842L)) {
            return "";
        }
        I11IIi i11IIiM17764i11i = ((C3842L) i11IIi).m17764i11i();
        Intrinsics.checkExpressionValueIsNotNull(i11IIiM17764i11i, "this.qualifier");
        String strM17197I = i11IIiM17764i11i.m17197I();
        Intrinsics.checkExpressionValueIsNotNull(strM17197I, "this.qualifier.fullyQualifiedName");
        return strM17197I;
    }

    public static final String getSimpleName(I11IIi i11IIi) {
        if (!(i11IIi instanceof C3842L)) {
            String strM17197I = i11IIi.m17197I();
            Intrinsics.checkExpressionValueIsNotNull(strM17197I, "this.fullyQualifiedName");
            return strM17197I;
        }
        iL11ll il11llI1 = ((C3842L) i11IIi).I1();
        Intrinsics.checkExpressionValueIsNotNull(il11llI1, "this.name");
        String strM17197I2 = il11llI1.m17197I();
        Intrinsics.checkExpressionValueIsNotNull(strM17197I2, "this.name.fullyQualifiedName");
        return strM17197I2;
    }

    public static final boolean isStrict(Iterable<? extends iI1LI> iterable) {
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        for (iI1LI ii1li : iterable) {
            if (ii1li.m17499LlLiLL() && !ii1li.m17498I()) {
                return false;
            }
        }
        return true;
    }

    public static final String typeName(LllL lllL, String str, Iterable<? extends iI1LI> iterable, String str2, List<String> list) {
        if (lllL instanceof iIli1) {
            I11IIi name = ((iIli1) lllL).ill1LI1l();
            Intrinsics.checkExpressionValueIsNotNull(name, "name");
            return resolveName(name, str, iterable, str2, list);
        }
        if (lllL instanceof I11L) {
            StringBuilder sb = new StringBuilder();
            LllL elementType = ((I11L) lllL).I1IILIIL();
            Intrinsics.checkExpressionValueIsNotNull(elementType, "elementType");
            sb.append(typeName(elementType, null, iterable, str2, list));
            sb.append("[]");
            return sb.toString();
        }
        if (!(lllL instanceof i1lL1l)) {
            if (lllL instanceof C3854l1L) {
                LllL type = ((C3854l1L) lllL).L1iI1();
                Intrinsics.checkExpressionValueIsNotNull(type, "type");
                return typeName(type, null, iterable, str2, list);
            }
            String string = lllL.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "toString()");
            return string;
        }
        StringBuilder sb2 = new StringBuilder();
        i1lL1l i1ll1l = (i1lL1l) lllL;
        LllL qualifier = i1ll1l.m17673lIIiIlL();
        Intrinsics.checkExpressionValueIsNotNull(qualifier, "qualifier");
        sb2.append(typeName(qualifier, null, iterable, str2, list));
        sb2.append(mo.ono);
        iL11ll name2 = i1ll1l.ill1LI1l();
        Intrinsics.checkExpressionValueIsNotNull(name2, "name");
        sb2.append(name2.I1());
        return sb2.toString();
    }

    public static final I get(IL1 il1, String str) {
        Object next;
        List listL1iI1 = il1.L1iI1();
        Intrinsics.checkExpressionValueIsNotNull(listL1iI1, "values()");
        Iterator it = SequencesKt.map(CollectionsKt.asSequence(listL1iI1), new Function1<Object, iil1>() { // from class: org.greenrobot.greendao.codemodifier.JdtUtilsKt.get.1
            @Override // kotlin.jvm.functions.Function1
            public final iil1 invoke(Object obj) {
                if (obj != null) {
                    return (iil1) obj;
                }
                throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.eclipse.jdt.core.dom.MemberValuePair");
            }
        }).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                iL11ll il11llII = ((iil1) next).iI();
                Intrinsics.checkExpressionValueIsNotNull(il11llII, "it.name");
                if (Intrinsics.areEqual(il11llII.I1(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        iil1 iil1Var = (iil1) next;
        if (iil1Var == null) {
            return null;
        }
        return iil1Var.m17628LlLiLL();
    }

    public static final Integer getLineNumber(AbstractC3824IiL abstractC3824IiL) {
        AbstractC3824IiL abstractC3824IiLIIlLiL = abstractC3824IiL.iIlLiL();
        if (abstractC3824IiLIIlLiL instanceof C3832ill) {
            return Integer.valueOf(((C3832ill) abstractC3824IiLIIlLiL).m17662iiIIi11(abstractC3824IiL.I11li1()));
        }
        return null;
    }

    public static final String resolveName(I11IIi i11IIi, String str, Iterable<? extends iI1LI> iterable, String str2, List<String> list) {
        iI1LI next;
        String simpleName = i11IIi.m17197I();
        if (i11IIi instanceof iL11ll) {
            Iterator<? extends iI1LI> it = iterable.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    I11IIi i11IIiII = next.iI();
                    Intrinsics.checkExpressionValueIsNotNull(i11IIiII, "it.name");
                    if (Intrinsics.areEqual(getSimpleName(i11IIiII), simpleName)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            iI1LI ii1li = next;
            if (ii1li != null) {
                I11IIi i11IIiII2 = ii1li.iI();
                Intrinsics.checkExpressionValueIsNotNull(i11IIiII2, "it.name");
                String strM17197I = i11IIiII2.m17197I();
                if (strM17197I != null) {
                    return strM17197I;
                }
            }
            if (list.contains(simpleName)) {
                if (str2 != null) {
                    simpleName = str2 + FilenameUtils.EXTENSION_SEPARATOR + simpleName;
                }
            } else if (isStrict(iterable) && !JavaLangTypes.contains(simpleName)) {
                if (str != null) {
                    if (str2 != null) {
                        simpleName = str2 + FilenameUtils.EXTENSION_SEPARATOR + str + FilenameUtils.EXTENSION_SEPARATOR + simpleName;
                    } else {
                        simpleName = str + FilenameUtils.EXTENSION_SEPARATOR + simpleName;
                    }
                }
            } else if (!JavaLangTypes.contains(simpleName)) {
                throw new IllegalArgumentException("Can't resolve qualified name for " + simpleName + ". Try to not use on-demand imports or specify qualified name explicitly (line " + getLineNumber(i11IIi) + ')');
            }
            Intrinsics.checkExpressionValueIsNotNull(simpleName, "run {\n                //…          }\n            }");
            return simpleName;
        }
        if (i11IIi instanceof C3842L) {
            C3842L c3842l = (C3842L) i11IIi;
            if (Character.isUpperCase(c3842l.m17197I().charAt(0))) {
                StringBuilder sb = new StringBuilder();
                I11IIi qualifier = c3842l.m17764i11i();
                Intrinsics.checkExpressionValueIsNotNull(qualifier, "qualifier");
                sb.append(resolveName(qualifier, str, iterable, str2, list));
                sb.append(mo.ono);
                iL11ll il11llI1 = c3842l.I1();
                Intrinsics.checkExpressionValueIsNotNull(il11llI1, "this.name");
                sb.append(il11llI1.I1());
                return sb.toString();
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "simpleName");
        return simpleName;
    }

    public static final boolean has(Iterable<? extends iI1LI> iterable, KClass<?> kClass) {
        String qualifiedName = kClass.getQualifiedName();
        if (qualifiedName != null) {
            return has(iterable, qualifiedName);
        }
        return false;
    }
}
