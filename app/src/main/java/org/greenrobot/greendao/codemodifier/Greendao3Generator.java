package org.greenrobot.greendao.codemodifier;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.smartdigimkt.o1.b;
import freemarker.template.Template;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import lli.C3678LLlI1;
import lli.IIi;
import lli.L1l;
import lli.LL1IL;
import lli.LlLLL;
import lli.llI;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.greendao.codemodifier.Templates;
import org.greenrobot.osgi.framework.AdminPermission;
import org.greenrobot.osgi.framework.ServicePermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B-\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J'\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010%\u001a\u00020\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020#0\u000f¢\u0006\u0004\b%\u0010&J#\u0010)\u001a\u00020\f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010(\u001a\u00020#¢\u0006\u0004\b)\u0010*R\u0017\u0010,\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u00100\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/Greendao3Generator;", "", "Lorg/greenrobot/greendao/codemodifier/FormattingOptions;", "formattingOptions", "", "", "skipTestGeneration", CreativeInfoManager.b, "<init>", "(Lorg/greenrobot/greendao/codemodifier/FormattingOptions;Ljava/util/List;Ljava/lang/String;)V", "Lorg/greenrobot/greendao/codemodifier/ParsedEntity;", "parsedEntity", "", "checkClass", "(Lorg/greenrobot/greendao/codemodifier/ParsedEntity;)V", "", "Llli/LL1IL;", "mapping", "transformClass", "(Lorg/greenrobot/greendao/codemodifier/ParsedEntity;Ljava/util/Map;)V", "Lorg/greenrobot/greendao/codemodifier/EntityClassTransformer;", "transformer", "generateConstructors", "(Lorg/greenrobot/greendao/codemodifier/ParsedEntity;Lorg/greenrobot/greendao/codemodifier/EntityClassTransformer;)V", "generateGettersAndSetters", "entity", "generateToOneRelations", "(Llli/LL1IL;Lorg/greenrobot/greendao/codemodifier/ParsedEntity;Lorg/greenrobot/greendao/codemodifier/EntityClassTransformer;)V", "generateToManyRelations", "(Llli/LL1IL;Lorg/greenrobot/greendao/codemodifier/EntityClassTransformer;)V", "generateActiveMethodsAndFields", "(Lorg/greenrobot/greendao/codemodifier/EntityClassTransformer;)V", "", "Ljava/io/File;", "sourceFiles", "Lorg/greenrobot/greendao/codemodifier/SchemaOptions;", "schemaOptions", "run", "(Ljava/lang/Iterable;Ljava/util/Map;)V", "entities", "options", "generateSchema", "(Ljava/util/List;Lorg/greenrobot/greendao/codemodifier/SchemaOptions;)V", "Lorg/greenrobot/greendao/codemodifier/JdtCodeContext;", AdminPermission.CONTEXT, "Lorg/greenrobot/greendao/codemodifier/JdtCodeContext;", "getContext", "()Lorg/greenrobot/greendao/codemodifier/JdtCodeContext;", "Ljava/util/List;", "getSkipTestGeneration", "()Ljava/util/List;", "greendao-code-modifier"}, k = 1, mv = {1, 4, 0})
public final class Greendao3Generator {

    @NotNull
    private final JdtCodeContext context;

    @NotNull
    private final List<String> skipTestGeneration;

    public Greendao3Generator() {
        this(null, null, null, 7, null);
    }

    public Greendao3Generator(@Nullable FormattingOptions formattingOptions, @NotNull List<String> list, @NotNull String str) {
        this.skipTestGeneration = list;
        this.context = new JdtCodeContext(formattingOptions, str);
    }

    private final void generateActiveMethodsAndFields(EntityClassTransformer transformer) {
        transformer.defMethod("update", new String[0], new Function0<String>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator.generateActiveMethodsAndFields.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                Template activeUpdate = Templates.entity.INSTANCE.getActiveUpdate();
                Intrinsics.checkExpressionValueIsNotNull(activeUpdate, "activeUpdate");
                return TemplatesKt.invoke$default(activeUpdate, null, 1, null);
            }
        });
        transformer.defMethod("refresh", new String[0], new Function0<String>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator.generateActiveMethodsAndFields.2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                Template activeRefresh = Templates.entity.INSTANCE.getActiveRefresh();
                Intrinsics.checkExpressionValueIsNotNull(activeRefresh, "activeRefresh");
                return TemplatesKt.invoke$default(activeRefresh, null, 1, null);
            }
        });
        transformer.defMethod(b.z0, new String[0], new Function0<String>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator.generateActiveMethodsAndFields.3
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                Template activeDelete = Templates.entity.INSTANCE.getActiveDelete();
                Intrinsics.checkExpressionValueIsNotNull(activeDelete, "activeDelete");
                return TemplatesKt.invoke$default(activeDelete, null, 1, null);
            }
        });
    }

    private final void generateToOneRelations(final LL1IL entity, final ParsedEntity parsedEntity, EntityClassTransformer transformer) {
        final EntityClassTransformer entityClassTransformer = transformer;
        List listM13482LlLLL = entity.m13482LlLLL();
        Intrinsics.checkExpressionValueIsNotNull(listM13482LlLLL, "entity.toOneRelations");
        for (final IIi toOne : CollectionsKt.reversed(listM13482LlLLL)) {
            StringBuilder sb = new StringBuilder();
            Intrinsics.checkExpressionValueIsNotNull(toOne, "toOne");
            LL1IL ll1ilIlil = toOne.Ilil();
            Intrinsics.checkExpressionValueIsNotNull(ll1ilIlil, "toOne.targetEntity");
            sb.append(ll1ilIlil.iIlLiL());
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            LL1IL ll1ilIlil2 = toOne.Ilil();
            Intrinsics.checkExpressionValueIsNotNull(ll1ilIlil2, "toOne.targetEntity");
            sb.append(ll1ilIlil2.m13471ILl());
            entityClassTransformer.ensureImport(sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("set");
            String strI1I = toOne.I1I();
            Intrinsics.checkExpressionValueIsNotNull(strI1I, "toOne.name");
            sb2.append(StringsKt.capitalize(strI1I));
            String string = sb2.toString();
            LL1IL ll1ilIlil3 = toOne.Ilil();
            Intrinsics.checkExpressionValueIsNotNull(ll1ilIlil3, "toOne.targetEntity");
            String strM13487lIiI = ll1ilIlil3.m13487lIiI();
            Intrinsics.checkExpressionValueIsNotNull(strM13487lIiI, "toOne.targetEntity.className");
            entityClassTransformer.defMethod(string, new String[]{strM13487lIiI}, new Function0<String>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator$generateToOneRelations$$inlined$forEach$lambda$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    if (parsedEntity.getNotNullAnnotation() == null) {
                        IIi toOne2 = toOne;
                        Intrinsics.checkExpressionValueIsNotNull(toOne2, "toOne");
                        C3678LLlI1 c3678LLlI1 = toOne2.ILil()[0];
                        Intrinsics.checkExpressionValueIsNotNull(c3678LLlI1, "toOne.fkProperties[0]");
                        if (c3678LLlI1.I11L()) {
                            entityClassTransformer.ensureImport("org.greenrobot.greendao.annotation.NotNull");
                        }
                    }
                    Templates.entity entityVar = Templates.entity.INSTANCE;
                    IIi toOne3 = toOne;
                    Intrinsics.checkExpressionValueIsNotNull(toOne3, "toOne");
                    String notNullAnnotation = parsedEntity.getNotNullAnnotation();
                    if (notNullAnnotation == null) {
                        notNullAnnotation = "@NotNull";
                    }
                    return entityVar.oneRelationSetter(toOne3, notNullAnnotation);
                }
            });
            if (!toOne.m13462IiL()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("peak");
                String strI1I2 = toOne.I1I();
                Intrinsics.checkExpressionValueIsNotNull(strI1I2, "toOne.name");
                sb3.append(StringsKt.capitalize(strI1I2));
                entityClassTransformer.defMethod(sb3.toString(), new String[0], new Function0<String>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator$generateToOneRelations$1$2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        Templates.entity entityVar = Templates.entity.INSTANCE;
                        IIi toOne2 = toOne;
                        Intrinsics.checkExpressionValueIsNotNull(toOne2, "toOne");
                        return entityVar.oneRelationPeek(toOne2);
                    }
                });
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append(ServicePermission.GET);
            String strI1I3 = toOne.I1I();
            Intrinsics.checkExpressionValueIsNotNull(strI1I3, "toOne.name");
            sb4.append(StringsKt.capitalize(strI1I3));
            entityClassTransformer.defMethod(sb4.toString(), new String[0], new Function0<String>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator$generateToOneRelations$$inlined$forEach$lambda$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    Templates.entity entityVar = Templates.entity.INSTANCE;
                    IIi toOne2 = toOne;
                    Intrinsics.checkExpressionValueIsNotNull(toOne2, "toOne");
                    return entityVar.oneRelationGetter(toOne2, entity);
                }
            });
            if (toOne.m13462IiL()) {
                String str = toOne.I1I() + "__resolvedKey";
                String str2 = toOne.m13461IL()[0];
                Intrinsics.checkExpressionValueIsNotNull(str2, "toOne.resolvedKeyJavaType[0]");
                String str3 = toOne.m13461IL()[0];
                Intrinsics.checkExpressionValueIsNotNull(str3, "toOne.resolvedKeyJavaType[0]");
                EntityClassTransformer.defField$default(entityClassTransformer, str, new VariableType(str2, false, str3, null, 8, null), null, 4, null);
            } else {
                EntityClassTransformer.defField$default(transformer, toOne.I1I() + "__refreshed", new VariableType(TypedValues.Custom.S_BOOLEAN, true, TypedValues.Custom.S_BOOLEAN, null, 8, null), null, 4, null);
            }
            entityClassTransformer = transformer;
        }
    }

    private final void transformClass(ParsedEntity parsedEntity, Map<ParsedEntity, ? extends LL1IL> mapping) {
        LL1IL ll1il = mapping.get(parsedEntity);
        if (ll1il == null) {
            Intrinsics.throwNpe();
        }
        final LL1IL ll1il2 = ll1il;
        llI lliM13496l = ll1il2.m13496l();
        Intrinsics.checkExpressionValueIsNotNull(lliM13496l, "entity.schema");
        String strI1I = lliM13496l.I1I();
        EntityClassTransformer entityClassTransformerTransformer = this.context.transformer(parsedEntity);
        entityClassTransformerTransformer.ensureImport("org.greenrobot.greendao.annotation.Generated");
        entityClassTransformerTransformer.annotateLegacyKeepFields();
        StringBuilder sb = new StringBuilder();
        llI lliM13496l2 = ll1il2.m13496l();
        Intrinsics.checkExpressionValueIsNotNull(lliM13496l2, "entity.schema");
        sb.append(lliM13496l2.m13517iILLL1());
        sb.append("DaoSession");
        String string = sb.toString();
        Boolean boolM13479Ll1 = ll1il2.m13479Ll1();
        Intrinsics.checkExpressionValueIsNotNull(boolM13479Ll1, "entity.active");
        if (boolM13479Ll1.booleanValue()) {
            entityClassTransformerTransformer.ensureImport("org.greenrobot.greendao.DaoException");
            entityClassTransformerTransformer.defMethod("__setDaoSession", new String[]{strI1I + FilenameUtils.EXTENSION_SEPARATOR + string}, new Function0<String>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator.transformClass.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return Templates.entity.INSTANCE.daoSessionSetter(ll1il2);
                }
            });
            generateActiveMethodsAndFields(entityClassTransformerTransformer);
            generateToManyRelations(ll1il2, entityClassTransformerTransformer);
            generateToOneRelations(ll1il2, parsedEntity, entityClassTransformerTransformer);
        }
        generateGettersAndSetters(parsedEntity, entityClassTransformerTransformer);
        generateConstructors(parsedEntity, entityClassTransformerTransformer);
        Boolean boolM13479Ll12 = ll1il2.m13479Ll1();
        Intrinsics.checkExpressionValueIsNotNull(boolM13479Ll12, "entity.active");
        if (boolM13479Ll12.booleanValue()) {
            String str = ll1il2.iIlLiL() + FilenameUtils.EXTENSION_SEPARATOR + ll1il2.m13471ILl();
            String strM13471ILl = ll1il2.m13471ILl();
            Intrinsics.checkExpressionValueIsNotNull(strM13471ILl, "entity.classNameDao");
            entityClassTransformerTransformer.defField("myDao", new VariableType(str, false, strM13471ILl, null, 8, null), "Used for active entity operations.");
            entityClassTransformerTransformer.defField("daoSession", new VariableType(strI1I + FilenameUtils.EXTENSION_SEPARATOR + string, false, string, null, 8, null), "Used to resolve relations");
        }
        entityClassTransformerTransformer.writeToFile();
    }

    @NotNull
    public final JdtCodeContext getContext() {
        return this.context;
    }

    @NotNull
    public final List<String> getSkipTestGeneration() {
        return this.skipTestGeneration;
    }

    public final void run(@NotNull Iterable<? extends File> sourceFiles, @NotNull Map<String, SchemaOptions> schemaOptions) {
        if (schemaOptions.isEmpty()) {
            throw new IllegalArgumentException("There should be options for at least one schema");
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sourceFiles, 10));
        Iterator<? extends File> it = sourceFiles.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getParentFile());
        }
        List<File> listDistinct = CollectionsKt.distinct(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDistinct, 10));
        for (File it2 : listDistinct) {
            Intrinsics.checkExpressionValueIsNotNull(it2, "it");
            arrayList2.add(TuplesKt.to(it2, FunsKt.getJavaClassNames(it2)));
        }
        final Map map = MapsKt.toMap(arrayList2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        List list = SequencesKt.toList(SequencesKt.filterNotNull(SequencesKt.map(CollectionsKt.asSequence(sourceFiles), new Function1<File, ParsedEntity>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator$run$entities$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final ParsedEntity invoke(@NotNull File file) {
                JdtCodeContext context = this.this$0.getContext();
                Object obj = map.get(file.getParentFile());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                ParsedEntity parsedEntity = context.parse(file, (List) obj);
                if (parsedEntity == null || !parsedEntity.getProperties().isEmpty()) {
                    return parsedEntity;
                }
                System.err.println("Skipping entity " + parsedEntity.getName() + " as it has no properties.");
                return null;
            }
        })));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = new StringBuilder();
        sb.append("Parsed ");
        sb.append(list.size());
        sb.append(" entities in ");
        sb.append(jCurrentTimeMillis2);
        sb.append(" ms among ");
        sb.append(CollectionsKt.count(sourceFiles));
        sb.append(" source files: ");
        List list2 = list;
        sb.append(SequencesKt.joinToString$default(SequencesKt.map(CollectionsKt.asSequence(list2), new Function1<ParsedEntity, String>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator.run.2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final String invoke(@NotNull ParsedEntity parsedEntity) {
                return parsedEntity.getName();
            }
        }), null, null, null, 0, null, null, 63, null));
        System.out.println((Object) sb.toString());
        if (list.isEmpty()) {
            System.err.println("No entities found among specified files");
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list2) {
            String schema = ((ParsedEntity) obj).getSchema();
            Object arrayList3 = linkedHashMap.get(schema);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(schema, arrayList3);
            }
            ((List) arrayList3).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List<ParsedEntity> list3 = (List) entry.getValue();
            SchemaOptions schemaOptions2 = schemaOptions.get(str);
            if (schemaOptions2 == null) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : list2) {
                    if (Intrinsics.areEqual(((ParsedEntity) obj2).getSchema(), str)) {
                        arrayList4.add(obj2);
                    }
                }
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(((ParsedEntity) it3.next()).getName());
                }
                throw new RuntimeException(StringsKt.trimIndent("\n                        Undefined schema \\\"" + str + "\\\" (referenced in entities: " + CollectionsKt.joinToString$default(arrayList5, null, null, null, 0, null, null, 63, null) + ").\n                        Please, define non-default schemas explicitly inside build.gradle\n                        "));
            }
            generateSchema(list3, schemaOptions2);
        }
    }

    private final void checkClass(ParsedEntity parsedEntity) {
        if (parsedEntity.getPropertiesInConstructorOrder() == null) {
            List<ParsedProperty> properties = parsedEntity.getProperties();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(properties, 10));
            Iterator<T> it = properties.iterator();
            while (it.hasNext()) {
                arrayList.add(((ParsedProperty) it.next()).getVariable());
            }
            List<Method> constructors = parsedEntity.getConstructors();
            if (!(constructors instanceof Collection) || !constructors.isEmpty()) {
                Iterator<T> it2 = constructors.iterator();
                while (it2.hasNext()) {
                    if (((Method) it2.next()).hasFullSignature(parsedEntity.getName(), arrayList)) {
                        return;
                    }
                }
            }
            throw new RuntimeException("Can't find constructor for entity " + parsedEntity.getName() + " with all persistent fields. Note parameter names of such constructor should be equal to field names");
        }
    }

    private final void generateConstructors(final ParsedEntity parsedEntity, EntityClassTransformer transformer) {
        if (parsedEntity.getGenerateConstructors()) {
            List<ParsedProperty> propertiesInConstructorOrder = parsedEntity.getPropertiesInConstructorOrder();
            if (propertiesInConstructorOrder == null) {
                propertiesInConstructorOrder = parsedEntity.getProperties();
            }
            if (!propertiesInConstructorOrder.isEmpty()) {
                List<Method> constructors = parsedEntity.getConstructors();
                if (!(constructors instanceof Collection) || !constructors.isEmpty()) {
                    for (Method method : constructors) {
                        if (method.getParameters().isEmpty() && !method.getGenerated()) {
                            break;
                        }
                    }
                    transformer.defConstructor(CollectionsKt.emptyList(), new Function0<String>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator.generateConstructors.2
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return " @Generated(hash = " + EntityClassTransformerKt.getHASH_STUB() + ")\n                        public " + parsedEntity.getName() + "() {\n                        }";
                        }
                    });
                } else {
                    transformer.defConstructor(CollectionsKt.emptyList(), new Function0<String>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator.generateConstructors.2
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return " @Generated(hash = " + EntityClassTransformerKt.getHASH_STUB() + ")\n                        public " + parsedEntity.getName() + "() {\n                        }";
                        }
                    });
                }
            }
            List<ParsedProperty> list = propertiesInConstructorOrder;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ParsedProperty) it.next()).getVariable().getType().getName());
            }
            transformer.defConstructor(arrayList, new Function0<String>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator.generateConstructors.4
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    Templates.entity entityVar = Templates.entity.INSTANCE;
                    String name = parsedEntity.getName();
                    List<ParsedProperty> properties = parsedEntity.getProperties();
                    String notNullAnnotation = parsedEntity.getNotNullAnnotation();
                    if (notNullAnnotation == null) {
                        notNullAnnotation = "@NotNull";
                    }
                    return entityVar.constructor(name, properties, notNullAnnotation);
                }
            });
            return;
        }
        transformer.ensureDefaultConstructor();
    }

    private final void generateGettersAndSetters(ParsedEntity parsedEntity, EntityClassTransformer transformer) {
        if (!parsedEntity.getGenerateGettersSetters()) {
            System.out.println((Object) ("Not generating getters or setters for " + parsedEntity.getName() + FilenameUtils.EXTENSION_SEPARATOR));
            return;
        }
        for (final ParsedProperty parsedProperty : CollectionsKt.reversed(parsedEntity.getProperties())) {
            transformer.defMethodIfMissing("set" + StringsKt.capitalize(parsedProperty.getVariable().getName()), new String[]{parsedProperty.getVariable().getType().getName()}, new Function0<String>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator$generateGettersAndSetters$1$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return Templates.entity.INSTANCE.fieldSet(parsedProperty.getVariable());
                }
            });
            transformer.defMethodIfMissing(ServicePermission.GET + StringsKt.capitalize(parsedProperty.getVariable().getName()), new String[0], new Function0<String>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator$generateGettersAndSetters$1$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return Templates.entity.INSTANCE.fieldGet(parsedProperty.getVariable());
                }
            });
        }
    }

    private final void generateToManyRelations(final LL1IL entity, final EntityClassTransformer transformer) {
        List listM134991 = entity.m134991();
        Intrinsics.checkExpressionValueIsNotNull(listM134991, "entity.toManyRelations");
        for (final L1l toMany : CollectionsKt.reversed(listM134991)) {
            StringBuilder sb = new StringBuilder();
            Intrinsics.checkExpressionValueIsNotNull(toMany, "toMany");
            LL1IL ll1ilILil = toMany.ILil();
            Intrinsics.checkExpressionValueIsNotNull(ll1ilILil, "toMany.targetEntity");
            sb.append(ll1ilILil.iIlLiL());
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            LL1IL ll1ilILil2 = toMany.ILil();
            Intrinsics.checkExpressionValueIsNotNull(ll1ilILil2, "toMany.targetEntity");
            sb.append(ll1ilILil2.m13471ILl());
            transformer.ensureImport(sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("reset");
            String strIL1Iii = toMany.IL1Iii();
            Intrinsics.checkExpressionValueIsNotNull(strIL1Iii, "toMany.name");
            sb2.append(StringsKt.capitalize(strIL1Iii));
            transformer.defMethod(sb2.toString(), new String[0], new Function0<String>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator$generateToManyRelations$1$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    Templates.entity entityVar = Templates.entity.INSTANCE;
                    L1l toMany2 = toMany;
                    Intrinsics.checkExpressionValueIsNotNull(toMany2, "toMany");
                    return entityVar.manyRelationReset(toMany2);
                }
            });
            StringBuilder sb3 = new StringBuilder();
            sb3.append(ServicePermission.GET);
            String strIL1Iii2 = toMany.IL1Iii();
            Intrinsics.checkExpressionValueIsNotNull(strIL1Iii2, "toMany.name");
            sb3.append(StringsKt.capitalize(strIL1Iii2));
            transformer.defMethod(sb3.toString(), new String[0], new Function0<String>() { // from class: org.greenrobot.greendao.codemodifier.Greendao3Generator$generateToManyRelations$$inlined$forEach$lambda$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    Templates.entity entityVar = Templates.entity.INSTANCE;
                    L1l toMany2 = toMany;
                    Intrinsics.checkExpressionValueIsNotNull(toMany2, "toMany");
                    return entityVar.manyRelationGetter(toMany2, entity);
                }
            });
        }
    }

    public final void generateSchema(@NotNull List<ParsedEntity> entities, @NotNull SchemaOptions options) throws Exception {
        int i;
        int i2;
        int i3;
        boolean z;
        File outputDir = options.getOutputDir();
        File testsOutputDir = options.getTestsOutputDir();
        String name = options.getName();
        int version = options.getVersion();
        String daoPackage = options.getDaoPackage();
        if (daoPackage == null) {
            daoPackage = ((ParsedEntity) CollectionsKt.first((List) entities)).getPackageName();
        }
        llI lli2 = new llI(name, version, daoPackage);
        List<ParsedEntity> list = entities;
        Map<ParsedEntity, LL1IL> mapTranslate = GreendaoModelTranslator.INSTANCE.translate(list, lli2, options.getDaoPackage());
        String path = null;
        if (!this.skipTestGeneration.isEmpty()) {
            List<LL1IL> listM13520lLi1LL = lli2.m13520lLi1LL();
            Intrinsics.checkExpressionValueIsNotNull(listM13520lLi1LL, "schema.entities");
            for (LL1IL e : listM13520lLi1LL) {
                StringBuilder sb = new StringBuilder();
                Intrinsics.checkExpressionValueIsNotNull(e, "e");
                sb.append(e.iIi1());
                sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                sb.append(e.m13487lIiI());
                String string = sb.toString();
                List<String> list2 = this.skipTestGeneration;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    z = false;
                } else {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        if (StringsKt.endsWith$default(string, (String) it.next(), false, 2, (Object) null)) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                }
                e.LLL(z);
            }
        }
        outputDir.mkdirs();
        if (testsOutputDir != null) {
            testsOutputDir.mkdirs();
        }
        LlLLL llLLL = new LlLLL();
        String path2 = outputDir.getPath();
        String path3 = outputDir.getPath();
        if (testsOutputDir != null) {
            path = testsOutputDir.getPath();
        }
        llLLL.Ilil(lli2, path2, path3, path);
        for (ParsedEntity parsedEntity : list) {
            if (parsedEntity.getKeepSource()) {
                checkClass(parsedEntity);
                System.out.println((Object) ("Keep source for " + parsedEntity.getName()));
            } else {
                transformClass(parsedEntity, mapTranslate);
            }
        }
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<ParsedEntity> it2 = list.iterator();
            i = 0;
            while (it2.hasNext()) {
                if (it2.next().getKeepSource() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int i4 = 0;
        for (ParsedEntity parsedEntity2 : list) {
            List<Method> constructors = parsedEntity2.getConstructors();
            if ((constructors instanceof Collection) && constructors.isEmpty()) {
                i2 = 0;
            } else {
                Iterator<T> it3 = constructors.iterator();
                i2 = 0;
                while (it3.hasNext()) {
                    if (((Method) it3.next()).getKeep() && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            List<Method> methods = parsedEntity2.getMethods();
            if ((methods instanceof Collection) && methods.isEmpty()) {
                i3 = 0;
            } else {
                Iterator<T> it4 = methods.iterator();
                i3 = 0;
                while (it4.hasNext()) {
                    if (((Method) it4.next()).getKeep() && (i3 = i3 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i4 += i2 + i3;
        }
        if (i + i4 > 0) {
            System.err.println("Kept source for " + i + " classes and " + i4 + " methods because of @Keep annotation");
        }
    }

    public /* synthetic */ Greendao3Generator(FormattingOptions formattingOptions, List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : formattingOptions, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? "UTF-8" : str);
    }
}
