package org.greenrobot.greendao.gradle;

import com.google.android.gms.cast.MediaTrack;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import java.io.File;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.gradle.api.Project;
import org.gradle.api.Task;
import org.gradle.api.file.FileTree;
import org.gradle.api.file.SourceDirectorySet;
import org.gradle.api.plugins.JavaPluginConvention;
import org.gradle.api.tasks.SourceSet;
import org.gradle.api.tasks.TaskContainer;
import org.gradle.api.tasks.TaskOutputs;
import org.gradle.api.tasks.compile.CompileOptions;
import org.gradle.api.tasks.compile.JavaCompile;
import org.greenrobot.greendao.gradle.SourceProvider;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lorg/greenrobot/greendao/gradle/JavaPluginSourceProvider;", "Lorg/greenrobot/greendao/gradle/SourceProvider;", "project", "Lorg/gradle/api/Project;", "(Lorg/gradle/api/Project;)V", CreativeInfoManager.b, "", "getEncoding", "()Ljava/lang/String;", "javaPlugin", "Lorg/gradle/api/plugins/JavaPluginConvention;", "getProject", "()Lorg/gradle/api/Project;", "addGeneratorTask", "", "generatorTask", "Lorg/gradle/api/Task;", "targetGenDir", "Ljava/io/File;", "writeToBuildFolder", "", "sourceFiles", "Lkotlin/sequences/Sequence;", "Lorg/gradle/api/file/FileTree;", "greendao-gradle-plugin"}, k = 1, mv = {1, 1, 15})
public final class JavaPluginSourceProvider implements SourceProvider {
    private final JavaPluginConvention javaPlugin;

    @NotNull
    private final Project project;

    @Override // org.greenrobot.greendao.gradle.SourceProvider
    public void addGeneratorTask(@NotNull Task generatorTask, @NotNull File targetGenDir, boolean writeToBuildFolder) {
        SourceSet mainSourceSet = (SourceSet) this.javaPlugin.getSourceSets().maybeCreate(MediaTrack.ROLE_MAIN);
        TaskContainer tasks = this.project.getTasks();
        Intrinsics.checkExpressionValueIsNotNull(mainSourceSet, "mainSourceSet");
        JavaCompile byName = tasks.getByName(mainSourceSet.getCompileJavaTaskName());
        if (byName == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.gradle.api.tasks.compile.JavaCompile");
        }
        JavaCompile javaCompile = byName;
        javaCompile.dependsOn(new Object[]{generatorTask});
        if (writeToBuildFolder) {
            mainSourceSet.getJava().srcDir(targetGenDir);
            FileTree source = javaCompile.getSource();
            TaskOutputs outputs = generatorTask.getOutputs();
            Intrinsics.checkExpressionValueIsNotNull(outputs, "generatorTask.outputs");
            javaCompile.setSource(source.plus(outputs.getFiles()));
        }
    }

    @Override // org.greenrobot.greendao.gradle.SourceProvider
    @Nullable
    public String getEncoding() {
        CompileOptions options;
        Iterable iterableWithType = this.project.getTasks().withType(JavaCompile.class);
        Intrinsics.checkExpressionValueIsNotNull(iterableWithType, "project.tasks.withType(JavaCompile::class.java)");
        JavaCompile javaCompile = (JavaCompile) CollectionsKt.firstOrNull(iterableWithType);
        if (javaCompile == null || (options = javaCompile.getOptions()) == null) {
            return null;
        }
        return options.getEncoding();
    }

    @NotNull
    public final Project getProject() {
        return this.project;
    }

    @Override // org.greenrobot.greendao.gradle.SourceProvider
    @NotNull
    public Sequence<FileTree> sourceFiles() {
        Iterable sourceSets = this.javaPlugin.getSourceSets();
        Intrinsics.checkExpressionValueIsNotNull(sourceSets, "javaPlugin.sourceSets");
        return SequencesKt.map(CollectionsKt.asSequence(sourceSets), new Function1<SourceSet, FileTree>() { // from class: org.greenrobot.greendao.gradle.JavaPluginSourceProvider.sourceFiles.1
            @Override // kotlin.jvm.functions.Function1
            public final FileTree invoke(SourceSet it) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                SourceDirectorySet allJava = it.getAllJava();
                Intrinsics.checkExpressionValueIsNotNull(allJava, "it.allJava");
                return allJava.getAsFileTree();
            }
        });
    }

    public JavaPluginSourceProvider(@NotNull Project project) {
        this.project = project;
        Object plugin = project.getConvention().getPlugin(JavaPluginConvention.class);
        Intrinsics.checkExpressionValueIsNotNull(plugin, "project.convention.getPl…inConvention::class.java)");
        this.javaPlugin = (JavaPluginConvention) plugin;
    }

    @Override // org.greenrobot.greendao.gradle.SourceProvider
    @NotNull
    public FileTree sourceTree() {
        return SourceProvider.DefaultImpls.sourceTree(this);
    }
}
