package org.greenrobot.greendao.gradle;

import com.smartdigimkt.u3.b;
import groovy.lang.Closure;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.gradle.api.Project;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u0002002\u0006\u00101\u001a\u00020\u0006J\u0012\u0010\u000b\u001a\u0002002\n\u00102\u001a\u0006\u0012\u0002\b\u000303J\u000e\u0010\u000f\u001a\u0002002\u0006\u00104\u001a\u00020\u0010J\u000e\u0010\u0017\u001a\u0002002\u0006\u00105\u001a\u00020\u0018J\u0012\u0010\u001d\u001a\u0002002\n\u00102\u001a\u0006\u0012\u0002\b\u000303J\u001f\u0010!\u001a\u0002002\u0012\u00104\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000606\"\u00020\u0006¢\u0006\u0002\u00107J\u000e\u0010'\u001a\u0002002\u0006\u00108\u001a\u00020(J\u000e\u0010'\u001a\u0002002\u0006\u00109\u001a\u00020\u0006J\u000e\u0010-\u001a\u0002002\u0006\u00108\u001a\u00020(J\u000e\u0010-\u001a\u0002002\u0006\u00109\u001a\u00020\u0006R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R \u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,¨\u0006:"}, d2 = {"Lorg/greenrobot/greendao/gradle/GreendaoOptions;", "", "project", "Lorg/gradle/api/Project;", "(Lorg/gradle/api/Project;)V", "daoPackage", "", "getDaoPackage", "()Ljava/lang/String;", "setDaoPackage", "(Ljava/lang/String;)V", "formatting", "Lorg/greenrobot/greendao/gradle/FormattingExtension;", "getFormatting$greendao_gradle_plugin", "()Lorg/greenrobot/greendao/gradle/FormattingExtension;", "generateTests", "", "getGenerateTests", "()Z", "setGenerateTests", "(Z)V", "getProject", "()Lorg/gradle/api/Project;", "schemaVersion", "", "getSchemaVersion", "()I", "setSchemaVersion", "(I)V", "schemas", "Lorg/greenrobot/greendao/gradle/SchemasExtension;", "getSchemas$greendao_gradle_plugin", "()Lorg/greenrobot/greendao/gradle/SchemasExtension;", "skipTestGeneration", "", "getSkipTestGeneration", "()Ljava/util/List;", "setSkipTestGeneration", "(Ljava/util/List;)V", "targetGenDir", "Ljava/io/File;", "getTargetGenDir", "()Ljava/io/File;", "setTargetGenDir", "(Ljava/io/File;)V", "targetGenDirTests", "getTargetGenDirTests", "setTargetGenDirTests", "", b.a.A, "closure", "Lgroovy/lang/Closure;", "value", "version", "", "([Ljava/lang/String;)V", "dir", "path", "greendao-gradle-plugin"}, k = 1, mv = {1, 1, 15})
public class GreendaoOptions {

    @Nullable
    private String daoPackage;

    @NotNull
    private final FormattingExtension formatting;
    private boolean generateTests;

    @NotNull
    private final Project project;
    private int schemaVersion;

    @NotNull
    private final SchemasExtension schemas;

    @NotNull
    private List<String> skipTestGeneration;

    @Nullable
    private File targetGenDir;

    @NotNull
    private File targetGenDirTests;

    public final void targetGenDir(@NotNull File dir) {
        this.targetGenDir = dir;
    }

    public final void targetGenDirTests(@NotNull File dir) {
        this.targetGenDirTests = dir;
    }

    public final void daoPackage(@NotNull String pkg) {
        this.daoPackage = pkg;
    }

    public final void formatting(@NotNull Closure<?> closure) {
        closure.setDelegate(this.formatting);
        closure.call();
    }

    public final void generateTests(boolean value) {
        this.generateTests = value;
    }

    @Nullable
    public final String getDaoPackage() {
        return this.daoPackage;
    }

    @NotNull
    /* JADX INFO: renamed from: getFormatting$greendao_gradle_plugin, reason: from getter */
    public final FormattingExtension getFormatting() {
        return this.formatting;
    }

    public final boolean getGenerateTests() {
        return this.generateTests;
    }

    @NotNull
    public final Project getProject() {
        return this.project;
    }

    public final int getSchemaVersion() {
        return this.schemaVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: getSchemas$greendao_gradle_plugin, reason: from getter */
    public final SchemasExtension getSchemas() {
        return this.schemas;
    }

    @NotNull
    public final List<String> getSkipTestGeneration() {
        return this.skipTestGeneration;
    }

    @Nullable
    public final File getTargetGenDir() {
        return this.targetGenDir;
    }

    @NotNull
    public final File getTargetGenDirTests() {
        return this.targetGenDirTests;
    }

    public final void schemaVersion(int version) {
        this.schemaVersion = version;
    }

    public final void schemas(@NotNull Closure<?> closure) {
        closure.setDelegate(this.schemas);
        closure.call();
    }

    public final void setDaoPackage(@Nullable String str) {
        this.daoPackage = str;
    }

    public final void setGenerateTests(boolean z) {
        this.generateTests = z;
    }

    public final void setSchemaVersion(int i) {
        this.schemaVersion = i;
    }

    public final void setSkipTestGeneration(@NotNull List<String> list) {
        this.skipTestGeneration = list;
    }

    public final void setTargetGenDir(@Nullable File file) {
        this.targetGenDir = file;
    }

    public final void setTargetGenDirTests(@NotNull File file) {
        this.targetGenDirTests = file;
    }

    public final void skipTestGeneration(@NotNull String... value) {
        CollectionsKt.addAll(this.skipTestGeneration, value);
    }

    public final void targetGenDir(@NotNull String path) {
        this.targetGenDir = this.project.file(path);
    }

    public final void targetGenDirTests(@NotNull String path) {
        File file = this.project.file(path);
        Intrinsics.checkExpressionValueIsNotNull(file, "project.file(path)");
        this.targetGenDirTests = file;
    }

    public GreendaoOptions(@NotNull Project project) {
        this.project = project;
        File file = project.file("src/androidTest/java");
        Intrinsics.checkExpressionValueIsNotNull(file, "project.file(\"src/androidTest/java\")");
        this.targetGenDirTests = file;
        this.schemaVersion = 1;
        this.skipTestGeneration = new ArrayList();
        this.formatting = new FormattingExtension();
        this.schemas = new SchemasExtension(project);
    }
}
