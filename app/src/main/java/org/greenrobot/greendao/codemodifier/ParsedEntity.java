package org.greenrobot.greendao.codemodifier;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FilenameUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p2841.C3851I;
import p2841.L1iI1;
import p2841.iI1L1Ll;
import p2841.iI1LI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0007\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0007\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\u0006\u0010 \u001a\u00020\u0005\u0012\u0006\u0010!\u001a\u00020\u0005\u0012\u0006\u0010\"\u001a\u00020\u0005\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010,J\u0010\u0010.\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b0\u0010*J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003¢\u0006\u0004\b1\u0010*J\u0016\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003¢\u0006\u0004\b2\u0010*J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020\r0\u0007HÆ\u0003¢\u0006\u0004\b3\u0010*J\u0016\u00104\u001a\b\u0012\u0004\u0012\u00020\r0\u0007HÆ\u0003¢\u0006\u0004\b4\u0010*J\u0010\u00105\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b5\u00106J\u0016\u00107\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007HÆ\u0003¢\u0006\u0004\b7\u0010*J\u0010\u00108\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b8\u0010,J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010,J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007HÆ\u0003¢\u0006\u0004\b:\u0010*J\u0016\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00180\u0007HÆ\u0003¢\u0006\u0004\b;\u0010*J\u0016\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0007HÆ\u0003¢\u0006\u0004\b<\u0010*J\u0010\u0010=\u001a\u00020\u001cHÆ\u0003¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b?\u0010,J\u0010\u0010@\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b@\u0010/J\u0010\u0010A\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bA\u0010/J\u0010\u0010B\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bB\u0010/J\u0010\u0010C\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bC\u0010/J\u0012\u0010D\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bD\u0010,J\u0012\u0010E\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bE\u0010,J\u0012\u0010F\u001a\u0004\u0018\u00010%HÆ\u0003¢\u0006\u0004\bF\u0010GJ¾\u0002\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00072\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00072\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020\u00052\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%HÆ\u0001¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bJ\u0010,J\u0010\u0010L\u001a\u00020KHÖ\u0001¢\u0006\u0004\bL\u0010MJ\u001a\u0010O\u001a\u00020\u00052\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bO\u0010PR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010Q\u001a\u0004\bR\u0010,R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010Q\u001a\u0004\bS\u0010,R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010T\u001a\u0004\bU\u0010/R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010V\u001a\u0004\bW\u0010*R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010V\u001a\u0004\bX\u0010*R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010V\u001a\u0004\bY\u0010*R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010V\u001a\u0004\bZ\u0010*R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010V\u001a\u0004\b[\u0010*R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\\\u001a\u0004\b]\u00106R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010V\u001a\u0004\b^\u0010*R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010Q\u001a\u0004\b_\u0010,R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010Q\u001a\u0004\b`\u0010,R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010V\u001a\u0004\ba\u0010*R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010V\u001a\u0004\bb\u0010*R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010V\u001a\u0004\bc\u0010*R\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010d\u001a\u0004\be\u0010>R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010Q\u001a\u0004\bf\u0010,R\u0017\u0010\u001f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010T\u001a\u0004\bg\u0010/R\u0017\u0010 \u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010T\u001a\u0004\bh\u0010/R\u0017\u0010!\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010T\u001a\u0004\bi\u0010/R\u0017\u0010\"\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010T\u001a\u0004\bj\u0010/R\u0019\u0010#\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010Q\u001a\u0004\bk\u0010,R\u0019\u0010$\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010Q\u001a\u0004\bl\u0010,R\u0019\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\b&\u0010m\u001a\u0004\bn\u0010GR\u0011\u0010p\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bo\u0010,R\u0013\u0010t\u001a\u0004\u0018\u00010q8F¢\u0006\u0006\u001a\u0004\br\u0010sR\u0013\u0010v\u001a\u0004\u0018\u00010q8F¢\u0006\u0006\u001a\u0004\bu\u0010s¨\u0006w"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/ParsedEntity;", "", "", "name", "schema", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "Lorg/greenrobot/greendao/codemodifier/ParsedProperty;", "properties", "Lorg/greenrobot/greendao/codemodifier/TransientField;", "transientFields", "legacyTransientFields", "Lorg/greenrobot/greendao/codemodifier/Method;", "constructors", "methods", "L丨丨丨1/丨丨I丨;", "node", "L丨丨丨1/iI丨1LI;", "imports", "packageName", "dbName", "Lorg/greenrobot/greendao/codemodifier/OneRelation;", "oneRelations", "Lorg/greenrobot/greendao/codemodifier/ManyRelation;", "manyRelations", "Lorg/greenrobot/greendao/codemodifier/TableIndex;", "indexes", "Ljava/io/File;", "sourceFile", ShareConstants.FEED_SOURCE_PARAM, "keepSource", "createInDb", "generateConstructors", "generateGettersSetters", "protobufClassName", "notNullAnnotation", "L丨丨丨1/L1iI1;", "lastFieldDeclaration", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;L丨丨丨1/丨丨I丨;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/io/File;Ljava/lang/String;ZZZZLjava/lang/String;Ljava/lang/String;L丨丨丨1/L1iI1;)V", "getPropertiesInConstructorOrder", "()Ljava/util/List;", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "component5", "component6", "component7", "component8", "component9", "()L丨丨丨1/丨丨I丨;", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "()Ljava/io/File;", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "()L丨丨丨1/L1iI1;", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;L丨丨丨1/丨丨I丨;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/io/File;Ljava/lang/String;ZZZZLjava/lang/String;Ljava/lang/String;L丨丨丨1/L1iI1;)Lorg/greenrobot/greendao/codemodifier/ParsedEntity;", InAppPurchaseConstants.METHOD_TO_STRING, "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "getSchema", "Z", "getActive", "Ljava/util/List;", "getProperties", "getTransientFields", "getLegacyTransientFields", "getConstructors", "getMethods", "L丨丨丨1/丨丨I丨;", "getNode", "getImports", "getPackageName", "getDbName", "getOneRelations", "getManyRelations", "getIndexes", "Ljava/io/File;", "getSourceFile", "getSource", "getKeepSource", "getCreateInDb", "getGenerateConstructors", "getGenerateGettersSetters", "getProtobufClassName", "getNotNullAnnotation", "L丨丨丨1/L1iI1;", "getLastFieldDeclaration", "getQualifiedClassName", "qualifiedClassName", "L丨丨丨1/iI1L1丨Ll;", "getLastMethodDeclaration", "()L丨丨丨1/iI1L1丨Ll;", "lastMethodDeclaration", "getLastConstructorDeclaration", "lastConstructorDeclaration", "greendao-code-modifier"}, k = 1, mv = {1, 4, 0})
public final /* data */ class ParsedEntity {
    private final boolean active;

    @NotNull
    private final List<Method> constructors;
    private final boolean createInDb;

    @Nullable
    private final String dbName;
    private final boolean generateConstructors;
    private final boolean generateGettersSetters;

    @NotNull
    private final List<iI1LI> imports;

    @NotNull
    private final List<TableIndex> indexes;
    private final boolean keepSource;

    @Nullable
    private final L1iI1 lastFieldDeclaration;

    @NotNull
    private final List<TransientField> legacyTransientFields;

    @NotNull
    private final List<ManyRelation> manyRelations;

    @NotNull
    private final List<Method> methods;

    @NotNull
    private final String name;

    @NotNull
    private final C3851I node;

    @Nullable
    private final String notNullAnnotation;

    @NotNull
    private final List<OneRelation> oneRelations;

    @NotNull
    private final String packageName;

    @NotNull
    private final List<ParsedProperty> properties;

    @Nullable
    private final String protobufClassName;

    @NotNull
    private final String schema;

    @NotNull
    private final String source;

    @NotNull
    private final File sourceFile;

    @NotNull
    private final List<TransientField> transientFields;

    /* JADX WARN: Multi-variable type inference failed */
    public ParsedEntity(@NotNull String str, @NotNull String str2, boolean z, @NotNull List<ParsedProperty> list, @NotNull List<TransientField> list2, @NotNull List<TransientField> list3, @NotNull List<Method> list4, @NotNull List<Method> list5, @NotNull C3851I c3851i, @NotNull List<? extends iI1LI> list6, @NotNull String str3, @Nullable String str4, @NotNull List<OneRelation> list7, @NotNull List<ManyRelation> list8, @NotNull List<TableIndex> list9, @NotNull File file, @NotNull String str5, boolean z2, boolean z3, boolean z4, boolean z5, @Nullable String str6, @Nullable String str7, @Nullable L1iI1 l1iI1) {
        this.name = str;
        this.schema = str2;
        this.active = z;
        this.properties = list;
        this.transientFields = list2;
        this.legacyTransientFields = list3;
        this.constructors = list4;
        this.methods = list5;
        this.node = c3851i;
        this.imports = list6;
        this.packageName = str3;
        this.dbName = str4;
        this.oneRelations = list7;
        this.manyRelations = list8;
        this.indexes = list9;
        this.sourceFile = file;
        this.source = str5;
        this.keepSource = z2;
        this.createInDb = z3;
        this.generateConstructors = z4;
        this.generateGettersSetters = z5;
        this.protobufClassName = str6;
        this.notNullAnnotation = str7;
        this.lastFieldDeclaration = l1iI1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParsedEntity copy$default(ParsedEntity parsedEntity, String str, String str2, boolean z, List list, List list2, List list3, List list4, List list5, C3851I c3851i, List list6, String str3, String str4, List list7, List list8, List list9, File file, String str5, boolean z2, boolean z3, boolean z4, boolean z5, String str6, String str7, L1iI1 l1iI1, int i, Object obj) {
        L1iI1 l1iI12;
        String str8;
        String str9 = (i & 1) != 0 ? parsedEntity.name : str;
        String str10 = (i & 2) != 0 ? parsedEntity.schema : str2;
        boolean z6 = (i & 4) != 0 ? parsedEntity.active : z;
        List list10 = (i & 8) != 0 ? parsedEntity.properties : list;
        List list11 = (i & 16) != 0 ? parsedEntity.transientFields : list2;
        List list12 = (i & 32) != 0 ? parsedEntity.legacyTransientFields : list3;
        List list13 = (i & 64) != 0 ? parsedEntity.constructors : list4;
        List list14 = (i & 128) != 0 ? parsedEntity.methods : list5;
        C3851I c3851i2 = (i & 256) != 0 ? parsedEntity.node : c3851i;
        List list15 = (i & 512) != 0 ? parsedEntity.imports : list6;
        String str11 = (i & 1024) != 0 ? parsedEntity.packageName : str3;
        String str12 = (i & 2048) != 0 ? parsedEntity.dbName : str4;
        List list16 = (i & 4096) != 0 ? parsedEntity.oneRelations : list7;
        List list17 = (i & 8192) != 0 ? parsedEntity.manyRelations : list8;
        String str13 = str9;
        List list18 = (i & 16384) != 0 ? parsedEntity.indexes : list9;
        File file2 = (i & 32768) != 0 ? parsedEntity.sourceFile : file;
        String str14 = (i & 65536) != 0 ? parsedEntity.source : str5;
        boolean z7 = (i & 131072) != 0 ? parsedEntity.keepSource : z2;
        boolean z8 = (i & 262144) != 0 ? parsedEntity.createInDb : z3;
        boolean z9 = (i & 524288) != 0 ? parsedEntity.generateConstructors : z4;
        boolean z10 = (i & 1048576) != 0 ? parsedEntity.generateGettersSetters : z5;
        String str15 = (i & 2097152) != 0 ? parsedEntity.protobufClassName : str6;
        String str16 = (i & 4194304) != 0 ? parsedEntity.notNullAnnotation : str7;
        if ((i & 8388608) != 0) {
            str8 = str16;
            l1iI12 = parsedEntity.lastFieldDeclaration;
        } else {
            l1iI12 = l1iI1;
            str8 = str16;
        }
        return parsedEntity.copy(str13, str10, z6, list10, list11, list12, list13, list14, c3851i2, list15, str11, str12, list16, list17, list18, file2, str14, z7, z8, z9, z10, str15, str8, l1iI12);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<iI1LI> component10() {
        return this.imports;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDbName() {
        return this.dbName;
    }

    @NotNull
    public final List<OneRelation> component13() {
        return this.oneRelations;
    }

    @NotNull
    public final List<ManyRelation> component14() {
        return this.manyRelations;
    }

    @NotNull
    public final List<TableIndex> component15() {
        return this.indexes;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final File getSourceFile() {
        return this.sourceFile;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getKeepSource() {
        return this.keepSource;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getCreateInDb() {
        return this.createInDb;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSchema() {
        return this.schema;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getGenerateConstructors() {
        return this.generateConstructors;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getGenerateGettersSetters() {
        return this.generateGettersSetters;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getProtobufClassName() {
        return this.protobufClassName;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getNotNullAnnotation() {
        return this.notNullAnnotation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    @NotNull
    public final List<ParsedProperty> component4() {
        return this.properties;
    }

    @NotNull
    public final List<TransientField> component5() {
        return this.transientFields;
    }

    @NotNull
    public final List<TransientField> component6() {
        return this.legacyTransientFields;
    }

    @NotNull
    public final List<Method> component7() {
        return this.constructors;
    }

    @NotNull
    public final List<Method> component8() {
        return this.methods;
    }

    @NotNull
    public final ParsedEntity copy(@NotNull String name, @NotNull String schema, boolean active, @NotNull List<ParsedProperty> properties, @NotNull List<TransientField> transientFields, @NotNull List<TransientField> legacyTransientFields, @NotNull List<Method> constructors, @NotNull List<Method> methods, @NotNull C3851I node, @NotNull List<? extends iI1LI> imports, @NotNull String packageName, @Nullable String dbName, @NotNull List<OneRelation> oneRelations, @NotNull List<ManyRelation> manyRelations, @NotNull List<TableIndex> indexes, @NotNull File sourceFile, @NotNull String source, boolean keepSource, boolean createInDb, boolean generateConstructors, boolean generateGettersSetters, @Nullable String protobufClassName, @Nullable String notNullAnnotation, @Nullable L1iI1 lastFieldDeclaration) {
        return new ParsedEntity(name, schema, active, properties, transientFields, legacyTransientFields, constructors, methods, node, imports, packageName, dbName, oneRelations, manyRelations, indexes, sourceFile, source, keepSource, createInDb, generateConstructors, generateGettersSetters, protobufClassName, notNullAnnotation, lastFieldDeclaration);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParsedEntity)) {
            return false;
        }
        ParsedEntity parsedEntity = (ParsedEntity) other;
        return Intrinsics.areEqual(this.name, parsedEntity.name) && Intrinsics.areEqual(this.schema, parsedEntity.schema) && this.active == parsedEntity.active && Intrinsics.areEqual(this.properties, parsedEntity.properties) && Intrinsics.areEqual(this.transientFields, parsedEntity.transientFields) && Intrinsics.areEqual(this.legacyTransientFields, parsedEntity.legacyTransientFields) && Intrinsics.areEqual(this.constructors, parsedEntity.constructors) && Intrinsics.areEqual(this.methods, parsedEntity.methods) && Intrinsics.areEqual(this.node, parsedEntity.node) && Intrinsics.areEqual(this.imports, parsedEntity.imports) && Intrinsics.areEqual(this.packageName, parsedEntity.packageName) && Intrinsics.areEqual(this.dbName, parsedEntity.dbName) && Intrinsics.areEqual(this.oneRelations, parsedEntity.oneRelations) && Intrinsics.areEqual(this.manyRelations, parsedEntity.manyRelations) && Intrinsics.areEqual(this.indexes, parsedEntity.indexes) && Intrinsics.areEqual(this.sourceFile, parsedEntity.sourceFile) && Intrinsics.areEqual(this.source, parsedEntity.source) && this.keepSource == parsedEntity.keepSource && this.createInDb == parsedEntity.createInDb && this.generateConstructors == parsedEntity.generateConstructors && this.generateGettersSetters == parsedEntity.generateGettersSetters && Intrinsics.areEqual(this.protobufClassName, parsedEntity.protobufClassName) && Intrinsics.areEqual(this.notNullAnnotation, parsedEntity.notNullAnnotation) && Intrinsics.areEqual(this.lastFieldDeclaration, parsedEntity.lastFieldDeclaration);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v48, types: [int] */
    /* JADX WARN: Type inference failed for: r2v50, types: [int] */
    /* JADX WARN: Type inference failed for: r2v52, types: [int] */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.active;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode2 + r2) * 31;
        List<ParsedProperty> list = this.properties;
        int iHashCode3 = (i + (list != null ? list.hashCode() : 0)) * 31;
        List<TransientField> list2 = this.transientFields;
        int iHashCode4 = (iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<TransientField> list3 = this.legacyTransientFields;
        int iHashCode5 = (iHashCode4 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<Method> list4 = this.constructors;
        int iHashCode6 = (iHashCode5 + (list4 != null ? list4.hashCode() : 0)) * 31;
        List<Method> list5 = this.methods;
        int iHashCode7 = (iHashCode6 + (list5 != null ? list5.hashCode() : 0)) * 31;
        C3851I c3851i = this.node;
        int iHashCode8 = (iHashCode7 + (c3851i != null ? c3851i.hashCode() : 0)) * 31;
        List<iI1LI> list6 = this.imports;
        int iHashCode9 = (iHashCode8 + (list6 != null ? list6.hashCode() : 0)) * 31;
        String str3 = this.packageName;
        int iHashCode10 = (iHashCode9 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.dbName;
        int iHashCode11 = (iHashCode10 + (str4 != null ? str4.hashCode() : 0)) * 31;
        List<OneRelation> list7 = this.oneRelations;
        int iHashCode12 = (iHashCode11 + (list7 != null ? list7.hashCode() : 0)) * 31;
        List<ManyRelation> list8 = this.manyRelations;
        int iHashCode13 = (iHashCode12 + (list8 != null ? list8.hashCode() : 0)) * 31;
        List<TableIndex> list9 = this.indexes;
        int iHashCode14 = (iHashCode13 + (list9 != null ? list9.hashCode() : 0)) * 31;
        File file = this.sourceFile;
        int iHashCode15 = (iHashCode14 + (file != null ? file.hashCode() : 0)) * 31;
        String str5 = this.source;
        int iHashCode16 = (iHashCode15 + (str5 != null ? str5.hashCode() : 0)) * 31;
        boolean z2 = this.keepSource;
        ?? r22 = z2;
        if (z2) {
            r22 = 1;
        }
        int i2 = (iHashCode16 + r22) * 31;
        boolean z3 = this.createInDb;
        ?? r23 = z3;
        if (z3) {
            r23 = 1;
        }
        int i3 = (i2 + r23) * 31;
        boolean z4 = this.generateConstructors;
        ?? r24 = z4;
        if (z4) {
            r24 = 1;
        }
        int i4 = (i3 + r24) * 31;
        boolean z5 = this.generateGettersSetters;
        int i5 = (i4 + (z5 ? 1 : z5)) * 31;
        String str6 = this.protobufClassName;
        int iHashCode17 = (i5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.notNullAnnotation;
        int iHashCode18 = (iHashCode17 + (str7 != null ? str7.hashCode() : 0)) * 31;
        L1iI1 l1iI1 = this.lastFieldDeclaration;
        return iHashCode18 + (l1iI1 != null ? l1iI1.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ParsedEntity(name=" + this.name + ", schema=" + this.schema + ", active=" + this.active + ", properties=" + this.properties + ", transientFields=" + this.transientFields + ", legacyTransientFields=" + this.legacyTransientFields + ", constructors=" + this.constructors + ", methods=" + this.methods + ", node=" + this.node + ", imports=" + this.imports + ", packageName=" + this.packageName + ", dbName=" + this.dbName + ", oneRelations=" + this.oneRelations + ", manyRelations=" + this.manyRelations + ", indexes=" + this.indexes + ", sourceFile=" + this.sourceFile + ", source=" + this.source + ", keepSource=" + this.keepSource + ", createInDb=" + this.createInDb + ", generateConstructors=" + this.generateConstructors + ", generateGettersSetters=" + this.generateGettersSetters + ", protobufClassName=" + this.protobufClassName + ", notNullAnnotation=" + this.notNullAnnotation + ", lastFieldDeclaration=" + this.lastFieldDeclaration + ")";
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final L1iI1 getLastFieldDeclaration() {
        return this.lastFieldDeclaration;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final C3851I getNode() {
        return this.node;
    }

    public final boolean getActive() {
        return this.active;
    }

    @NotNull
    public final List<Method> getConstructors() {
        return this.constructors;
    }

    public final boolean getCreateInDb() {
        return this.createInDb;
    }

    @Nullable
    public final String getDbName() {
        return this.dbName;
    }

    public final boolean getGenerateConstructors() {
        return this.generateConstructors;
    }

    public final boolean getGenerateGettersSetters() {
        return this.generateGettersSetters;
    }

    @NotNull
    public final List<iI1LI> getImports() {
        return this.imports;
    }

    @NotNull
    public final List<TableIndex> getIndexes() {
        return this.indexes;
    }

    public final boolean getKeepSource() {
        return this.keepSource;
    }

    @Nullable
    public final iI1L1Ll getLastConstructorDeclaration() {
        Method method = (Method) CollectionsKt.lastOrNull((List) this.constructors);
        if (method != null) {
            return method.getNode();
        }
        return null;
    }

    @Nullable
    public final L1iI1 getLastFieldDeclaration() {
        return this.lastFieldDeclaration;
    }

    @Nullable
    public final iI1L1Ll getLastMethodDeclaration() {
        Method method = (Method) CollectionsKt.lastOrNull((List) this.methods);
        if (method != null) {
            return method.getNode();
        }
        return null;
    }

    @NotNull
    public final List<TransientField> getLegacyTransientFields() {
        return this.legacyTransientFields;
    }

    @NotNull
    public final List<ManyRelation> getManyRelations() {
        return this.manyRelations;
    }

    @NotNull
    public final List<Method> getMethods() {
        return this.methods;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final C3851I getNode() {
        return this.node;
    }

    @Nullable
    public final String getNotNullAnnotation() {
        return this.notNullAnnotation;
    }

    @NotNull
    public final List<OneRelation> getOneRelations() {
        return this.oneRelations;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    @NotNull
    public final List<ParsedProperty> getProperties() {
        return this.properties;
    }

    @Nullable
    public final List<ParsedProperty> getPropertiesInConstructorOrder() {
        Object next;
        List<ParsedProperty> list = this.properties;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ParsedProperty) it.next()).getVariable());
        }
        Set set = CollectionsKt.toSet(arrayList);
        Iterator<T> it2 = this.constructors.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (Intrinsics.areEqual(CollectionsKt.toSet(((Method) next).getParameters()), set)) {
                break;
            }
        }
        final Method method = (Method) next;
        if (method != null) {
            return CollectionsKt.sortedWith(this.properties, new Comparator<T>() { // from class: org.greenrobot.greendao.codemodifier.ParsedEntity$$special$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(method.getParameters().indexOf(((ParsedProperty) t).getVariable())), Integer.valueOf(method.getParameters().indexOf(((ParsedProperty) t2).getVariable())));
                }
            });
        }
        return null;
    }

    @Nullable
    public final String getProtobufClassName() {
        return this.protobufClassName;
    }

    @NotNull
    public final String getQualifiedClassName() {
        return this.packageName + FilenameUtils.EXTENSION_SEPARATOR + this.name;
    }

    @NotNull
    public final String getSchema() {
        return this.schema;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final File getSourceFile() {
        return this.sourceFile;
    }

    @NotNull
    public final List<TransientField> getTransientFields() {
        return this.transientFields;
    }
}
