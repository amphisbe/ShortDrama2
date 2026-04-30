package org.greenrobot.greendao.codemodifier;

import com.smartdigimkt.q0.b;
import freemarker.template.I1I;
import freemarker.template.Template;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lli.IIi;
import lli.L1l;
import lli.LL1IL;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.osgi.framework.ServicePermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/Templates;", "", "<init>", "()V", "", "path", "Lfreemarker/template/Template;", "kotlin.jvm.PlatformType", ServicePermission.GET, "(Ljava/lang/String;)Lfreemarker/template/Template;", "Lfreemarker/template/I1I;", b.i0, "Lfreemarker/template/I1I;", "entity", "greendao-code-modifier"}, k = 1, mv = {1, 4, 0})
public final class Templates {
    public static final Templates INSTANCE = new Templates();
    private static final I1I config;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010!R\u001c\u0010\n\u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010%R\u001c\u0010\u000e\u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010%R\u001c\u0010\u0012\u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%R\u001c\u0010\u0014\u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010%R\u001c\u0010\u0016\u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010%R\u001c\u0010\u001a\u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u001c\u0010\u001c\u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u001c\u0010 \u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%R\u001c\u0010\"\u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010%R\u001f\u0010&\u001a\n $*\u0004\u0018\u00010#0#8\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b'\u0010(R\u001f\u0010)\u001a\n $*\u0004\u0018\u00010#0#8\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010(R\u001f\u0010+\u001a\n $*\u0004\u0018\u00010#0#8\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010(¨\u0006-"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/Templates$entity;", "", "<init>", "()V", "", "className", "", "Lorg/greenrobot/greendao/codemodifier/ParsedProperty;", "properties", "notNullAnnotation", "constructor", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "Llli/LL1IL;", "entity", "daoSessionSetter", "(Llli/LL1IL;)Ljava/lang/String;", "Llli/I丨Ii;", "one", "oneRelationSetter", "(Llli/I丨Ii;Ljava/lang/String;)Ljava/lang/String;", "oneRelationGetter", "(Llli/I丨Ii;Llli/LL1IL;)Ljava/lang/String;", "oneRelationPeek", "(Llli/I丨Ii;)Ljava/lang/String;", "Llli/L丨1l;", "many", "manyRelationGetter", "(Llli/L丨1l;Llli/LL1IL;)Ljava/lang/String;", "manyRelationReset", "(Llli/L丨1l;)Ljava/lang/String;", "Lorg/greenrobot/greendao/codemodifier/Variable;", "variable", "fieldGet", "(Lorg/greenrobot/greendao/codemodifier/Variable;)Ljava/lang/String;", "fieldSet", "Lfreemarker/template/Template;", "kotlin.jvm.PlatformType", "Lfreemarker/template/Template;", "activeDelete", "getActiveDelete", "()Lfreemarker/template/Template;", "activeUpdate", "getActiveUpdate", "activeRefresh", "getActiveRefresh", "greendao-code-modifier"}, k = 1, mv = {1, 4, 0})
    public static final class entity {
        public static final entity INSTANCE = new entity();
        private static final Template activeDelete;
        private static final Template activeRefresh;
        private static final Template activeUpdate;
        private static final Template constructor;
        private static final Template daoSessionSetter;
        private static final Template fieldGet;
        private static final Template fieldSet;
        private static final Template manyRelationGetter;
        private static final Template manyRelationReset;
        private static final Template oneRelationGetter;
        private static final Template oneRelationPeek;
        private static final Template oneRelationSetter;

        static {
            Templates templates = Templates.INSTANCE;
            constructor = templates.get("entity/constructor.ftl");
            daoSessionSetter = templates.get("entity/dao_session_setter.ftl");
            oneRelationSetter = templates.get("entity/one_relation_setter.ftl");
            oneRelationGetter = templates.get("entity/one_relation_getter.ftl");
            oneRelationPeek = templates.get("entity/one_relation_peek.ftl");
            manyRelationGetter = templates.get("entity/many_relation_getter.ftl");
            manyRelationReset = templates.get("entity/many_relation_reset.ftl");
            fieldGet = templates.get("entity/field_get.ftl");
            fieldSet = templates.get("entity/field_set.ftl");
            activeDelete = templates.get("entity/active_delete.ftl");
            activeUpdate = templates.get("entity/active_update.ftl");
            activeRefresh = templates.get("entity/active_refresh.ftl");
        }

        @NotNull
        public final String constructor(@NotNull String className, @NotNull List<ParsedProperty> properties, @NotNull String notNullAnnotation) {
            Template constructor2 = constructor;
            Intrinsics.checkExpressionValueIsNotNull(constructor2, "constructor");
            return TemplatesKt.invoke(constructor2, MapsKt.mapOf(TuplesKt.to("className", className), TuplesKt.to("properties", properties), TuplesKt.to("notNullAnnotation", notNullAnnotation)));
        }

        @NotNull
        public final String daoSessionSetter(@NotNull LL1IL entity) {
            Template daoSessionSetter2 = daoSessionSetter;
            Intrinsics.checkExpressionValueIsNotNull(daoSessionSetter2, "daoSessionSetter");
            return TemplatesKt.invoke(daoSessionSetter2, MapsKt.mapOf(TuplesKt.to("entity", entity)));
        }

        @NotNull
        public final String fieldGet(@NotNull Variable variable) {
            Template fieldGet2 = fieldGet;
            Intrinsics.checkExpressionValueIsNotNull(fieldGet2, "fieldGet");
            return TemplatesKt.invoke(fieldGet2, MapsKt.mapOf(TuplesKt.to("variable", variable)));
        }

        @NotNull
        public final String fieldSet(@NotNull Variable variable) {
            Template fieldSet2 = fieldSet;
            Intrinsics.checkExpressionValueIsNotNull(fieldSet2, "fieldSet");
            return TemplatesKt.invoke(fieldSet2, MapsKt.mapOf(TuplesKt.to("variable", variable)));
        }

        public final Template getActiveDelete() {
            return activeDelete;
        }

        public final Template getActiveRefresh() {
            return activeRefresh;
        }

        public final Template getActiveUpdate() {
            return activeUpdate;
        }

        @NotNull
        public final String manyRelationGetter(@NotNull L1l many, @NotNull LL1IL entity) {
            Template manyRelationGetter2 = manyRelationGetter;
            Intrinsics.checkExpressionValueIsNotNull(manyRelationGetter2, "manyRelationGetter");
            return TemplatesKt.invoke(manyRelationGetter2, MapsKt.mapOf(TuplesKt.to("toMany", many), TuplesKt.to("entity", entity)));
        }

        @NotNull
        public final String manyRelationReset(@NotNull L1l many) {
            Template manyRelationReset2 = manyRelationReset;
            Intrinsics.checkExpressionValueIsNotNull(manyRelationReset2, "manyRelationReset");
            return TemplatesKt.invoke(manyRelationReset2, MapsKt.mapOf(TuplesKt.to("toMany", many)));
        }

        @NotNull
        public final String oneRelationGetter(@NotNull IIi one, @NotNull LL1IL entity) {
            Template oneRelationGetter2 = oneRelationGetter;
            Intrinsics.checkExpressionValueIsNotNull(oneRelationGetter2, "oneRelationGetter");
            return TemplatesKt.invoke(oneRelationGetter2, MapsKt.mapOf(TuplesKt.to("entity", entity), TuplesKt.to("toOne", one)));
        }

        @NotNull
        public final String oneRelationPeek(@NotNull IIi one) {
            Template oneRelationPeek2 = oneRelationPeek;
            Intrinsics.checkExpressionValueIsNotNull(oneRelationPeek2, "oneRelationPeek");
            return TemplatesKt.invoke(oneRelationPeek2, MapsKt.mapOf(TuplesKt.to("toOne", one)));
        }

        @NotNull
        public final String oneRelationSetter(@NotNull IIi one, @NotNull String notNullAnnotation) {
            Template oneRelationSetter2 = oneRelationSetter;
            Intrinsics.checkExpressionValueIsNotNull(oneRelationSetter2, "oneRelationSetter");
            return TemplatesKt.invoke(oneRelationSetter2, MapsKt.mapOf(TuplesKt.to("toOne", one), TuplesKt.to("notNullAnnotation", notNullAnnotation)));
        }

        private entity() {
        }
    }

    static {
        I1I i1i = new I1I(I1I.f15031IliLL1i);
        config = i1i;
        Package r2 = Templates.class.getPackage();
        Intrinsics.checkExpressionValueIsNotNull(r2, "this.javaClass.`package`");
        String name = r2.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "this.javaClass.`package`.name");
        i1i.m9911LII1(Templates.class, String.valueOf(IOUtils.DIR_SEPARATOR_UNIX) + StringsKt.replace$default(name, FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX, false, 4, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Template get(String path) {
        return config.I1LilL(path);
    }

    private Templates() {
    }
}
