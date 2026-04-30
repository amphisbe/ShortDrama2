package org.greenrobot.greendao.gradle;

import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.gradle.api.Action;
import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.Task;
import org.gradle.api.file.FileCollection;
import org.gradle.api.logging.LogLevel;
import org.gradle.api.tasks.util.PatternFilterable;
import org.greenrobot.greendao.codemodifier.Greendao3Generator;
import org.greenrobot.greendao.codemodifier.SchemaOptions;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J.\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J8\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002J\b\u0010!\u001a\u00020\u0006H\u0002R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\""}, d2 = {"Lorg/greenrobot/greendao/gradle/Greendao3GradlePlugin;", "Lorg/gradle/api/Plugin;", "Lorg/gradle/api/Project;", "()V", "ANDROID_PLUGINS", "", "", "getANDROID_PLUGINS", "()Ljava/util/List;", "name", "getName", "()Ljava/lang/String;", "packageName", "getPackageName", "apply", "", "project", "collectSchemaOptions", "", "Lorg/greenrobot/greendao/codemodifier/SchemaOptions;", "daoPackage", "genSrcDir", "Ljava/io/File;", "options", "Lorg/greenrobot/greendao/gradle/GreendaoOptions;", "createGreendaoTask", "Lorg/gradle/api/Task;", "candidatesFile", "targetGenDir", CreativeInfoManager.b, "version", "getSourceProvider", "Lorg/greenrobot/greendao/gradle/SourceProvider;", "getVersion", "greendao-gradle-plugin"}, k = 1, mv = {1, 1, 15})
public final class Greendao3GradlePlugin implements Plugin<Project> {

    @NotNull
    private final String name = "greendao";

    @NotNull
    private final String packageName = "org/greenrobot/greendao";

    @NotNull
    private final List<String> ANDROID_PLUGINS = CollectionsKt.listOf((Object[]) new String[]{"android", "android-library", "com.android.application", "com.android.library", "com.android.feature"});

    /* JADX WARN: Multi-variable type inference failed */
    private final Map<String, SchemaOptions> collectSchemaOptions(String daoPackage, File genSrcDir, GreendaoOptions options) {
        String str;
        File file;
        SchemaOptions schemaOptions = new SchemaOptions("default", options.getSchemaVersion(), daoPackage, genSrcDir, options.getGenerateTests() ? options.getTargetGenDirTests() : null);
        Map<String, SchemaOptions> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("default", schemaOptions));
        Map<String, SchemaOptionsExtension> schemasMap = options.getSchemas().getSchemasMap();
        ArrayList<SchemaOptions> arrayList = new ArrayList(schemasMap.size());
        for (Map.Entry<String, SchemaOptionsExtension> entry : schemasMap.entrySet()) {
            String key = entry.getKey();
            SchemaOptionsExtension value = entry.getValue();
            Integer version = value.getVersion();
            int iIntValue = version != null ? version.intValue() : schemaOptions.getVersion();
            String daoPackage2 = value.getDaoPackage();
            if (daoPackage2 == null) {
                String daoPackage3 = schemaOptions.getDaoPackage();
                if (daoPackage3 != null) {
                    daoPackage2 = daoPackage3 + FilenameUtils.EXTENSION_SEPARATOR + key;
                    str = daoPackage2;
                } else {
                    str = null;
                }
            } else {
                str = daoPackage2;
            }
            File outputDir = schemaOptions.getOutputDir();
            if (options.getGenerateTests()) {
                File targetGenDirTests = value.getTargetGenDirTests();
                if (targetGenDirTests == null) {
                    targetGenDirTests = schemaOptions.getTestsOutputDir();
                }
                file = targetGenDirTests;
            } else {
                file = null;
            }
            arrayList.add(new SchemaOptions(key, iIntValue, str, outputDir, file));
        }
        for (SchemaOptions schemaOptions2 : arrayList) {
            Pair pair = TuplesKt.to(schemaOptions2.getName(), schemaOptions2);
            mapMutableMapOf.put(pair.getFirst(), pair.getSecond());
        }
        return mapMutableMapOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Task createGreendaoTask(final Project project, final File candidatesFile, final GreendaoOptions options, final File targetGenDir, final String encoding, final String version) {
        Task generateTask = project.task(this.name);
        generateTask.getLogging().captureStandardOutput(LogLevel.INFO);
        generateTask.getInputs().file(candidatesFile);
        generateTask.getInputs().property("plugin-version", version);
        generateTask.getInputs().property("source-encoding", encoding);
        final Map<String, SchemaOptions> mapCollectSchemaOptions = collectSchemaOptions(options.getDaoPackage(), targetGenDir, options);
        for (Map.Entry<String, SchemaOptions> entry : mapCollectSchemaOptions.entrySet()) {
            generateTask.getInputs().property("schema-" + entry.getKey(), entry.getValue().toString());
        }
        generateTask.getOutputs().files(new Object[]{project.fileTree(targetGenDir, UtilKt.Closure(new Function1<PatternFilterable, PatternFilterable>() { // from class: org.greenrobot.greendao.gradle.Greendao3GradlePlugin$createGreendaoTask$generateTask$1$outputFileTree$1
            @Override // kotlin.jvm.functions.Function1
            public final PatternFilterable invoke(@NotNull PatternFilterable patternFilterable) {
                return patternFilterable.include(new String[]{"**/*Dao.java", "**/DaoSession.java", "**/DaoMaster.java"});
            }
        }))});
        if (options.getGenerateTests()) {
            generateTask.getOutputs().dir(options.getTargetGenDirTests());
        }
        generateTask.doLast(new Action<Task>() { // from class: org.greenrobot.greendao.gradle.Greendao3GradlePlugin$createGreendaoTask$$inlined$apply$lambda$1
            public final void execute(Task task) {
                if (!candidatesFile.exists()) {
                    throw new IllegalArgumentException("Candidates file does not exist. Can't continue");
                }
                new Greendao3Generator(options.getFormatting().getData(), options.getSkipTestGeneration(), encoding).run(SequencesKt.asIterable(SequencesKt.map(SequencesKt.drop(CollectionsKt.asSequence(FilesKt.readLines$default(candidatesFile, null, 1, null)), 1), new Function1<String, File>() { // from class: org.greenrobot.greendao.gradle.Greendao3GradlePlugin$createGreendaoTask$generateTask$1$2$candidatesFiles$1
                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final File invoke(@NotNull String str) {
                        return new File(str);
                    }
                })), mapCollectSchemaOptions);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(generateTask, "generateTask");
        generateTask.setGroup(this.name);
        generateTask.setDescription("Generates source files for " + this.name);
        return generateTask;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getVersion() {
        Properties properties = new Properties();
        InputStream resourceAsStream = Greendao3GradlePlugin.class.getResourceAsStream(IOUtils.DIR_SEPARATOR_UNIX + this.packageName + "/gradle/version.properties");
        try {
            if (resourceAsStream != null) {
                try {
                    properties.load(resourceAsStream);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(resourceAsStream, null);
            }
            String property = properties.getProperty("version");
            return property != null ? property : "Unknown (bad build)";
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(resourceAsStream, th);
                throw th2;
            }
        }
    }

    public void apply(@NotNull final Project project) {
        project.getLogger().debug(this.name + " plugin starting...");
        project.getExtensions().create(this.name, GreendaoOptions.class, new Object[]{project});
        project.afterEvaluate(new Action<Project>() { // from class: org.greenrobot.greendao.gradle.Greendao3GradlePlugin.apply.1
            public final void execute(Project project2) {
                File targetGenDir;
                String version = Greendao3GradlePlugin.this.getVersion();
                project.getLogger().debug(Greendao3GradlePlugin.this.getName() + " plugin " + version + " preparing tasks...");
                File candidatesFile = project.file("build/cache/" + Greendao3GradlePlugin.this.getName() + "-candidates.list");
                SourceProvider sourceProvider = Greendao3GradlePlugin.this.getSourceProvider(project);
                String encoding = sourceProvider.getEncoding();
                if (encoding == null) {
                    encoding = "UTF-8";
                }
                String str = encoding;
                Map mapMapOf = MapsKt.mapOf(TuplesKt.to("type", DetectEntityCandidatesTask.class));
                DetectEntityCandidatesTask detectEntityCandidatesTaskTask = project.task(mapMapOf, Greendao3GradlePlugin.this.getName() + "Prepare");
                if (detectEntityCandidatesTaskTask == null) {
                    throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.greendao.gradle.DetectEntityCandidatesTask");
                }
                DetectEntityCandidatesTask detectEntityCandidatesTask = detectEntityCandidatesTaskTask;
                detectEntityCandidatesTask.setSourceFiles((FileCollection) sourceProvider.sourceTree().matching(UtilKt.Closure(new Function1<PatternFilterable, PatternFilterable>() { // from class: org.greenrobot.greendao.gradle.Greendao3GradlePlugin.apply.1.1
                    @Override // kotlin.jvm.functions.Function1
                    public final PatternFilterable invoke(@NotNull PatternFilterable patternFilterable) {
                        return patternFilterable.include(new String[]{"**/*.java"});
                    }
                })));
                detectEntityCandidatesTask.setCandidatesListFile(candidatesFile);
                detectEntityCandidatesTask.setVersion(version);
                detectEntityCandidatesTask.setCharset(str);
                detectEntityCandidatesTask.setGroup(Greendao3GradlePlugin.this.getName());
                detectEntityCandidatesTask.setDescription("Finds entity source files for " + Greendao3GradlePlugin.this.getName());
                GreendaoOptions options = (GreendaoOptions) project.getExtensions().getByType(GreendaoOptions.class);
                boolean z = options.getTargetGenDir() == null;
                if (z) {
                    targetGenDir = new File(project.getBuildDir(), "generated/source/" + Greendao3GradlePlugin.this.getName());
                } else {
                    targetGenDir = options.getTargetGenDir();
                    if (targetGenDir == null) {
                        Intrinsics.throwNpe();
                    }
                }
                File file = targetGenDir;
                Greendao3GradlePlugin greendao3GradlePlugin = Greendao3GradlePlugin.this;
                Project project3 = project;
                Intrinsics.checkExpressionValueIsNotNull(candidatesFile, "candidatesFile");
                Intrinsics.checkExpressionValueIsNotNull(options, "options");
                Task taskCreateGreendaoTask = greendao3GradlePlugin.createGreendaoTask(project3, candidatesFile, options, file, str, version);
                taskCreateGreendaoTask.dependsOn(new Object[]{detectEntityCandidatesTask});
                sourceProvider.addGeneratorTask(taskCreateGreendaoTask, file, z);
            }
        });
    }

    @NotNull
    public final List<String> getANDROID_PLUGINS() {
        return this.ANDROID_PLUGINS;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SourceProvider getSourceProvider(Project project) {
        if (project.getPlugins().hasPlugin("java")) {
            return new JavaPluginSourceProvider(project);
        }
        List<String> list = this.ANDROID_PLUGINS;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (project.getPlugins().hasPlugin((String) it.next())) {
                    return new AndroidPluginSourceProvider(project);
                }
            }
        }
        throw new RuntimeException("ObjectBox supports only Java and Android projects. None of the corresponding plugins have been applied to the project.");
    }
}
