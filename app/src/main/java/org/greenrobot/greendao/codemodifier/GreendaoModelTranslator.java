package org.greenrobot.greendao.codemodifier;

import com.thinkup.core.common.n.mo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lli.AbstractC3677lIII;
import lli.C3678LLlI1;
import lli.L111;
import lli.L1l;
import lli.LL1IL;
import lli.llI;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.greendao.generator.PropertyType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0012\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J9\u0010\u0019\u001a\u00020\u00112\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ9\u0010\u001b\u001a\u00020\u00112\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020%*\u00020\f2\u0006\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'J9\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b(\u0010\u000eR(\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/GreendaoModelTranslator;", "", "<init>", "()V", "", "Lorg/greenrobot/greendao/codemodifier/ParsedEntity;", "entities", "Llli/llI;", "schema", "", "daoPackage", "", "Llli/LL1IL;", "mapEntityClassesToEntities", "(Ljava/lang/Iterable;Llli/llI;Ljava/lang/String;)Ljava/util/Map;", "it", "entity", "", "addBasicProperties", "(Ljava/lang/String;Lorg/greenrobot/greendao/codemodifier/ParsedEntity;Llli/LL1IL;)V", "parsedEntity", "convertProperties", "(Lorg/greenrobot/greendao/codemodifier/ParsedEntity;Llli/LL1IL;)V", "addIndexes", "mapping", "resolveToOneRelations", "(Ljava/util/Map;Ljava/lang/Iterable;Llli/llI;)V", "resolveToManyRelations", "Lorg/greenrobot/greendao/codemodifier/ParsedProperty;", "property", "convertProperty", "(Llli/LL1IL;Lorg/greenrobot/greendao/codemodifier/ParsedProperty;)V", "javaTypeName", "Lorg/greenrobot/greendao/generator/PropertyType;", "convertPropertyType", "(Ljava/lang/String;)Lorg/greenrobot/greendao/generator/PropertyType;", "name", "Llli/丨丨LLlI1;", "findProperty", "(Llli/LL1IL;Ljava/lang/String;)Llli/丨丨LLlI1;", "translate", "", "WRAPPER_TYPES", "Ljava/util/List;", "getWRAPPER_TYPES", "()Ljava/util/List;", "setWRAPPER_TYPES", "(Ljava/util/List;)V", "greendao-code-modifier"}, k = 1, mv = {1, 4, 0})
public final class GreendaoModelTranslator {
    public static final GreendaoModelTranslator INSTANCE = new GreendaoModelTranslator();

    @NotNull
    private static List<String> WRAPPER_TYPES = CollectionsKt.listOf((Object[]) new String[]{"Boolean", "Byte", "Character", "Short", "Integer", "Long", "Float", "Double", "java.lang.Boolean", "java.lang.Byte", "java.lang.Character", "java.lang.Short", "java.lang.Integer", "java.lang.Long", "java.lang.Float", "java.lang.Double"});

    /* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Order.values().length];
            $EnumSwitchMapping$0 = iArr;
            Order order = Order.ASC;
            iArr[order.ordinal()] = 1;
            Order order2 = Order.DESC;
            iArr[order2.ordinal()] = 2;
            int[] iArr2 = new int[Order.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[order.ordinal()] = 1;
            iArr2[order2.ordinal()] = 2;
        }
    }

    private final Map<ParsedEntity, LL1IL> mapEntityClassesToEntities(Iterable<ParsedEntity> entities, llI schema, String daoPackage) {
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entities, 10));
        for (ParsedEntity parsedEntity : entities) {
            LL1IL entity = schema.IL1Iii(parsedEntity.getName());
            GreendaoModelTranslator greendaoModelTranslator = INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(entity, "entity");
            greendaoModelTranslator.addBasicProperties(daoPackage, parsedEntity, entity);
            if (parsedEntity.getDbName() != null) {
                entity.m13485ill(parsedEntity.getDbName());
            }
            if (parsedEntity.getActive()) {
                entity.m13472IIi(Boolean.TRUE);
            }
            entity.m13470IIiI(!parsedEntity.getCreateInDb());
            entity.m13500(parsedEntity.getPackageName());
            greendaoModelTranslator.convertProperties(parsedEntity, entity);
            greendaoModelTranslator.addIndexes(parsedEntity, entity);
            if (parsedEntity.getProtobufClassName() != null) {
                LL1IL protobufEntity = schema.ILil(StringsKt.substringAfterLast$default(parsedEntity.getProtobufClassName(), mo.ono, (String) null, 2, (Object) null));
                Intrinsics.checkExpressionValueIsNotNull(protobufEntity, "protobufEntity");
                greendaoModelTranslator.addBasicProperties(daoPackage, parsedEntity, protobufEntity);
                protobufEntity.m13485ill(entity.m13490llL1ii());
                protobufEntity.m13472IIi(Boolean.FALSE);
                protobufEntity.m13470IIiI(true);
                protobufEntity.m13500(StringsKt.substringBeforeLast$default(parsedEntity.getProtobufClassName(), mo.ono, (String) null, 2, (Object) null));
                greendaoModelTranslator.convertProperties(parsedEntity, protobufEntity);
                greendaoModelTranslator.addIndexes(parsedEntity, protobufEntity);
            }
            arrayList.add(TuplesKt.to(parsedEntity, entity));
        }
        return MapsKt.toMap(arrayList);
    }

    private final void resolveToManyRelations(Map<ParsedEntity, ? extends LL1IL> mapping, Iterable<ParsedEntity> entities, llI schema) {
        VariableType variableType;
        Object next;
        ParsedEntity next2;
        LL1IL ll1il;
        L1l l1lM13491lLi1LL;
        Object obj;
        ArrayList<ParsedEntity> arrayList = new ArrayList();
        for (ParsedEntity parsedEntity : entities) {
            if (!parsedEntity.getManyRelations().isEmpty()) {
                arrayList.add(parsedEntity);
            }
        }
        for (ParsedEntity parsedEntity2 : arrayList) {
            LL1IL ll1il2 = mapping.get(parsedEntity2);
            if (ll1il2 == null) {
                Intrinsics.throwNpe();
            }
            LL1IL ll1il3 = ll1il2;
            try {
                for (ManyRelation manyRelation : parsedEntity2.getManyRelations()) {
                    if (!Intrinsics.areEqual(manyRelation.getVariable().getType().getName(), "java.util.List")) {
                        throw new RuntimeException("Can't create 1-M relation for " + parsedEntity2.getName() + " on " + manyRelation.getVariable().getType().getName() + ' ' + manyRelation.getVariable().getName() + ". ToMany only supports java.util.List<T>");
                    }
                    List<VariableType> typeArguments = manyRelation.getVariable().getType().getTypeArguments();
                    if (typeArguments == null || (variableType = (VariableType) CollectionsKt.singleOrNull((List) typeArguments)) == null) {
                        throw new RuntimeException("Can't create 1-M relation on " + manyRelation.getVariable().getName() + ". ToMany type should have specified exactly one type argument");
                    }
                    List listM13520lLi1LL = schema.m13520lLi1LL();
                    Intrinsics.checkExpressionValueIsNotNull(listM13520lLi1LL, "schema.entities");
                    Iterator it = listM13520lLi1LL.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        LL1IL it2 = (LL1IL) next;
                        Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                        if (Intrinsics.areEqual(it2.m13487lIiI(), variableType.getSimpleName())) {
                            break;
                        }
                    }
                    LL1IL ll1il4 = (LL1IL) next;
                    if (ll1il4 == null) {
                        throw new RuntimeException(variableType.getName() + " is not an entity, but it is referenced for @ToMany relation in class (field: " + manyRelation.getVariable().getName() + ')');
                    }
                    if (!((manyRelation.getJoinEntitySpec() == null && manyRelation.getMappedBy() == null) ? !manyRelation.getJoinOnProperties().isEmpty() : true)) {
                        throw new RuntimeException("Can't create 1-M relation on " + manyRelation.getVariable().getName() + ". Either referencedJoinProperty, joinProperties or @JoinEntity must be used to describe the relation");
                    }
                    if (manyRelation.getMappedBy() != null) {
                        l1lM13491lLi1LL = ll1il3.m13473IL(ll1il4, INSTANCE.findProperty(ll1il4, manyRelation.getMappedBy()), manyRelation.getVariable().getName());
                    } else if (!manyRelation.getJoinOnProperties().isEmpty()) {
                        List<JoinOnProperty> joinOnProperties = manyRelation.getJoinOnProperties();
                        List<JoinOnProperty> list = joinOnProperties;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it3 = list.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(INSTANCE.findProperty(ll1il3, ((JoinOnProperty) it3.next()).getSource()));
                        }
                        Object[] array = arrayList2.toArray(new C3678LLlI1[0]);
                        if (array == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        C3678LLlI1[] c3678LLlI1Arr = (C3678LLlI1[]) array;
                        List<JoinOnProperty> list2 = joinOnProperties;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        Iterator<T> it4 = list2.iterator();
                        while (it4.hasNext()) {
                            arrayList3.add(INSTANCE.findProperty(ll1il4, ((JoinOnProperty) it4.next()).getTarget()));
                        }
                        Object[] array2 = arrayList3.toArray(new C3678LLlI1[0]);
                        if (array2 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        l1lM13491lLi1LL = ll1il3.Ilil(c3678LLlI1Arr, ll1il4, (C3678LLlI1[]) array2);
                        l1lM13491lLi1LL.m13502iILLL1(manyRelation.getVariable().getName());
                        Unit unit = Unit.INSTANCE;
                    } else {
                        if (manyRelation.getJoinEntitySpec() == null) {
                            throw new RuntimeException("Unknown @ToMany relation type");
                        }
                        JoinEntitySpec joinEntitySpec = manyRelation.getJoinEntitySpec();
                        Iterator<ParsedEntity> it5 = entities.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it5.next();
                            ParsedEntity parsedEntity3 = next2;
                            if (Intrinsics.areEqual(parsedEntity3.getName(), joinEntitySpec.getEntityName()) || Intrinsics.areEqual(parsedEntity3.getQualifiedClassName(), joinEntitySpec.getEntityName())) {
                                break;
                            }
                        }
                        ParsedEntity parsedEntity4 = next2;
                        if (parsedEntity4 == null || (ll1il = mapping.get(parsedEntity4)) == null) {
                            throw new RuntimeException("Can't find join entity with name " + joinEntitySpec.getEntityName());
                        }
                        GreendaoModelTranslator greendaoModelTranslator = INSTANCE;
                        l1lM13491lLi1LL = ll1il3.m13491lLi1LL(ll1il4, ll1il, greendaoModelTranslator.findProperty(ll1il, joinEntitySpec.getSourceIdProperty()), greendaoModelTranslator.findProperty(ll1il, joinEntitySpec.getTargetIdProperty()));
                        l1lM13491lLi1LL.m13502iILLL1(manyRelation.getVariable().getName());
                        Unit unit2 = Unit.INSTANCE;
                    }
                    if (manyRelation.getOrder() != null) {
                        if (manyRelation.getOrder().size() > 0) {
                            for (OrderProperty orderProperty : manyRelation.getOrder()) {
                                int i = WhenMappings.$EnumSwitchMapping$1[orderProperty.getOrder().ordinal()];
                                if (i == 1) {
                                    l1lM13491lLi1LL.Ilil(INSTANCE.findProperty(ll1il4, orderProperty.getName()));
                                } else if (i == 2) {
                                    l1lM13491lLi1LL.m13503lLi1LL(INSTANCE.findProperty(ll1il4, orderProperty.getName()));
                                }
                            }
                        } else {
                            List listI11L = ll1il4.I11L();
                            Intrinsics.checkExpressionValueIsNotNull(listI11L, "target.properties");
                            Iterator it6 = listI11L.iterator();
                            while (true) {
                                if (!it6.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                Object next3 = it6.next();
                                C3678LLlI1 it7 = (C3678LLlI1) next3;
                                Intrinsics.checkExpressionValueIsNotNull(it7, "it");
                                if (it7.llliI()) {
                                    obj = next3;
                                    break;
                                }
                            }
                            C3678LLlI1 c3678LLlI1 = (C3678LLlI1) obj;
                            if (c3678LLlI1 == null) {
                                throw new RuntimeException("@OrderBy used to order by primary key of entity (" + ll1il4.m13487lIiI() + ") without primary key");
                            }
                            l1lM13491lLi1LL.Ilil(c3678LLlI1);
                        }
                    }
                }
            } catch (Exception e) {
                throw new RuntimeException("Can't process " + parsedEntity2.getName() + ": " + e.getMessage(), e);
            }
        }
    }

    private final void resolveToOneRelations(Map<ParsedEntity, ? extends LL1IL> mapping, Iterable<ParsedEntity> entities, llI schema) {
        Object obj;
        Object next;
        ArrayList<ParsedEntity> arrayList = new ArrayList();
        for (ParsedEntity parsedEntity : entities) {
            if (!parsedEntity.getOneRelations().isEmpty()) {
                arrayList.add(parsedEntity);
            }
        }
        for (ParsedEntity parsedEntity2 : arrayList) {
            LL1IL ll1il = mapping.get(parsedEntity2);
            if (ll1il == null) {
                Intrinsics.throwNpe();
            }
            LL1IL ll1il2 = ll1il;
            for (OneRelation oneRelation : parsedEntity2.getOneRelations()) {
                List listM13520lLi1LL = schema.m13520lLi1LL();
                Intrinsics.checkExpressionValueIsNotNull(listM13520lLi1LL, "schema.entities");
                Iterator it = listM13520lLi1LL.iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    LL1IL it2 = (LL1IL) next;
                    Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                    if (Intrinsics.areEqual(it2.m13487lIiI(), oneRelation.getVariable().getType().getSimpleName())) {
                        break;
                    }
                }
                LL1IL ll1il3 = (LL1IL) next;
                if (ll1il3 == null) {
                    throw new RuntimeException("Class " + oneRelation.getVariable().getType().getName() + " marked with @ToOne in class " + parsedEntity2.getName() + " is not an entity");
                }
                if (oneRelation.getForeignKeyField() != null) {
                    List listI11L = ll1il2.I11L();
                    Intrinsics.checkExpressionValueIsNotNull(listI11L, "source.properties");
                    Iterator it3 = listI11L.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next2 = it3.next();
                        C3678LLlI1 it4 = (C3678LLlI1) next2;
                        Intrinsics.checkExpressionValueIsNotNull(it4, "it");
                        if (Intrinsics.areEqual(it4.m13534lIlii(), oneRelation.getForeignKeyField())) {
                            obj = next2;
                            break;
                        }
                    }
                    C3678LLlI1 c3678LLlI1 = (C3678LLlI1) obj;
                    if (c3678LLlI1 == null) {
                        throw new RuntimeException("Can't find " + oneRelation.getForeignKeyField() + " in " + parsedEntity2.getName() + " for @ToOne relation");
                    }
                    if (oneRelation.getColumnName() != null || oneRelation.getUnique()) {
                        throw new RuntimeException("If @ToOne with foreign property used, @Column and @Unique are ignored. See " + parsedEntity2.getName() + FilenameUtils.EXTENSION_SEPARATOR + oneRelation.getVariable().getName());
                    }
                    ll1il2.m13474IiL(ll1il3, c3678LLlI1, oneRelation.getVariable().getName());
                } else {
                    String name = oneRelation.getVariable().getName();
                    String columnName = oneRelation.getColumnName();
                    if (columnName == null) {
                        columnName = AbstractC3677lIII.I1I(oneRelation.getVariable().getName());
                    }
                    ll1il2.m13481L11I(name, ll1il3, columnName, oneRelation.isNotNull(), oneRelation.getUnique());
                }
            }
        }
    }

    @NotNull
    public final List<String> getWRAPPER_TYPES() {
        return WRAPPER_TYPES;
    }

    public final void setWRAPPER_TYPES(@NotNull List<String> list) {
        WRAPPER_TYPES = list;
    }

    private GreendaoModelTranslator() {
    }

    private final void addBasicProperties(String daoPackage, ParsedEntity it, LL1IL entity) {
        String packageName;
        entity.m13477LIll(it.getGenerateConstructors());
        if (daoPackage != null) {
            packageName = daoPackage;
        } else {
            packageName = it.getPackageName();
        }
        entity.m13475L11(packageName);
        if (daoPackage == null) {
            daoPackage = it.getPackageName();
        }
        entity.m13478LlIl(daoPackage);
        entity.m13492lliiI1(true);
    }

    private final void addIndexes(ParsedEntity it, LL1IL entity) {
        Object next;
        for (TableIndex tableIndex : it.getIndexes()) {
            L111 l111 = new L111();
            for (OrderProperty orderProperty : tableIndex.getFields()) {
                List listI11L = entity.I11L();
                Intrinsics.checkExpressionValueIsNotNull(listI11L, "entity.properties");
                Iterator it2 = listI11L.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        C3678LLlI1 it3 = (C3678LLlI1) next;
                        Intrinsics.checkExpressionValueIsNotNull(it3, "it");
                        if (Intrinsics.areEqual(it3.m13534lIlii(), orderProperty.getName())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C3678LLlI1 c3678LLlI1 = (C3678LLlI1) next;
                if (c3678LLlI1 != null) {
                    int i = WhenMappings.$EnumSwitchMapping$0[orderProperty.getOrder().ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            l111.ILil(c3678LLlI1);
                        }
                    } else {
                        l111.IL1Iii(c3678LLlI1);
                    }
                } else {
                    throw new RuntimeException("Can't find property " + orderProperty.getName() + " for index in " + entity.m13487lIiI());
                }
            }
            if (tableIndex.getName() != null) {
                l111.m13466IiL(tableIndex.getName());
            }
            if (tableIndex.getUnique()) {
                l111.m13468lLi1LL();
            }
            entity.IL1Iii(l111);
        }
    }

    private final void convertProperties(ParsedEntity parsedEntity, LL1IL entity) {
        List<ParsedProperty> propertiesInConstructorOrder = parsedEntity.getPropertiesInConstructorOrder();
        if (propertiesInConstructorOrder == null) {
            propertiesInConstructorOrder = parsedEntity.getProperties();
        }
        for (ParsedProperty parsedProperty : propertiesInConstructorOrder) {
            try {
                INSTANCE.convertProperty(entity, parsedProperty);
            } catch (Exception e) {
                throw new RuntimeException("Can't add property '" + parsedProperty.getVariable() + "' to entity " + parsedEntity.getName() + " due to: " + e.getMessage(), e);
            }
        }
    }

    private final void convertProperty(LL1IL entity, ParsedProperty property) {
        VariableType type;
        CustomType customType = property.getCustomType();
        if (customType == null || (type = customType.getColumnJavaType()) == null) {
            type = property.getVariable().getType();
        }
        PropertyType propertyTypeConvertPropertyType = convertPropertyType(type.getName());
        C3678LLlI1.IL1Iii iL1IiiILil = entity.ILil(propertyTypeConvertPropertyType, property.getVariable().getName());
        if (property.getVariable().getType().isPrimitive()) {
            iL1IiiILil.m13542iILLL1();
        } else if (WRAPPER_TYPES.contains(property.getVariable().getType().getName())) {
            iL1IiiILil.m13543lLi1LL();
        }
        if (property.isNotNull()) {
            iL1IiiILil.m13542iILLL1();
        }
        if (property.getUnique() && property.getIndex() != null) {
            throw new RuntimeException("greenDAO: having unique constraint and index on the field at the same time is redundant. Either @Unique or @Index should be used");
        }
        if (property.getUnique()) {
            iL1IiiILil.m13541L11I();
        }
        if (property.getIndex() != null) {
            iL1IiiILil.Ilil(property.getIndex().getName(), property.getIndex().getUnique());
        }
        if (property.getId() != null) {
            iL1IiiILil.m13540IiL();
            if (property.getId().getAutoincrement()) {
                iL1IiiILil.IL1Iii();
            }
        }
        if (property.getDbName() != null) {
            iL1IiiILil.I1I(property.getDbName());
        } else if (property.getId() != null && propertyTypeConvertPropertyType == PropertyType.Long) {
            iL1IiiILil.I1I("_id");
        }
        if (property.getCustomType() != null) {
            iL1IiiILil.ILil(property.getVariable().getType().getName(), property.getCustomType().getConverterClassName());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        if (r4.equals(com.safedk.android.utils.n.f) != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r4.equals("java.lang.Double") != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r4.equals("java.lang.Long") != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
    
        if (r4.equals("java.lang.Byte") != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r4.equals("java.lang.Boolean") != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0054, code lost:
    
        if (r4.equals("short") != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
    
        if (r4.equals(androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_FLOAT) != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
    
        if (r4.equals("Short") != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0071, code lost:
    
        if (r4.equals("Float") != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007a, code lost:
    
        if (r4.equals("java.util.Date") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0083, code lost:
    
        if (r4.equals(androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_BOOLEAN) != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0087, code lost:
    
        return org.greenrobot.greendao.generator.PropertyType.Boolean;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008e, code lost:
    
        if (r4.equals("long") != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0097, code lost:
    
        if (r4.equals("byte") != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a0, code lost:
    
        if (r4.equals("Long") != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a4, code lost:
    
        return org.greenrobot.greendao.generator.PropertyType.Long;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ab, code lost:
    
        if (r4.equals(androidx.media3.exoplayer.rtsp.RtspHeaders.DATE) != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00af, code lost:
    
        return org.greenrobot.greendao.generator.PropertyType.Date;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b6, code lost:
    
        if (r4.equals("Byte") != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ba, code lost:
    
        return org.greenrobot.greendao.generator.PropertyType.Byte;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c1, code lost:
    
        if (r4.equals(com.safedk.android.analytics.brandsafety.m.w) != false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ca, code lost:
    
        if (r4.equals("java.lang.Short") != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00ce, code lost:
    
        return org.greenrobot.greendao.generator.PropertyType.Short;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
    
        if (r4.equals("Double") != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00d5, code lost:
    
        if (r4.equals("java.lang.Float") != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00d9, code lost:
    
        return org.greenrobot.greendao.generator.PropertyType.Float;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00e0, code lost:
    
        if (r4.equals("Integer") != false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00e9, code lost:
    
        if (r4.equals("double") != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00ed, code lost:
    
        return org.greenrobot.greendao.generator.PropertyType.Double;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00ff, code lost:
    
        if (r4.equals("String") != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0103, code lost:
    
        return org.greenrobot.greendao.generator.PropertyType.String;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x010a, code lost:
    
        if (r4.equals("java.lang.Integer") != false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x010e, code lost:
    
        return org.greenrobot.greendao.generator.PropertyType.Int;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        if (r4.equals("Boolean") != false) goto L43;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final org.greenrobot.greendao.generator.PropertyType convertPropertyType(java.lang.String r4) {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.codemodifier.GreendaoModelTranslator.convertPropertyType(java.lang.String):org.greenrobot.greendao.generator.PropertyType");
    }

    private final C3678LLlI1 findProperty(@NotNull LL1IL ll1il, String str) {
        Object next;
        List properties = ll1il.I11L();
        Intrinsics.checkExpressionValueIsNotNull(properties, "properties");
        Iterator it = properties.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C3678LLlI1 it2 = (C3678LLlI1) next;
                Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                if (Intrinsics.areEqual(it2.m13534lIlii(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C3678LLlI1 c3678LLlI1 = (C3678LLlI1) next;
        if (c3678LLlI1 != null) {
            return c3678LLlI1;
        }
        throw new RuntimeException("Can't find " + str + " field in " + ll1il.m13487lIiI());
    }

    @NotNull
    public final Map<ParsedEntity, LL1IL> translate(@NotNull Iterable<ParsedEntity> entities, @NotNull llI schema, @Nullable String daoPackage) {
        Map<ParsedEntity, LL1IL> mapMapEntityClassesToEntities = mapEntityClassesToEntities(entities, schema, daoPackage);
        resolveToOneRelations(mapMapEntityClassesToEntities, entities, schema);
        resolveToManyRelations(mapMapEntityClassesToEntities, entities, schema);
        return mapMapEntityClassesToEntities;
    }
}
