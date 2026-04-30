package org.greenrobot.greendao.gradle;

import java.io.File;
import kotlin.Metadata;
import org.gradle.api.Project;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000eJ\u000e\u0010\r\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0006J\u000e\u0010\u0013\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lorg/greenrobot/greendao/gradle/SchemaOptionsExtension;", "", "project", "Lorg/gradle/api/Project;", "(Lorg/gradle/api/Project;)V", "daoPackage", "", "getDaoPackage", "()Ljava/lang/String;", "setDaoPackage", "(Ljava/lang/String;)V", "getProject", "()Lorg/gradle/api/Project;", "targetGenDirTests", "Ljava/io/File;", "getTargetGenDirTests", "()Ljava/io/File;", "setTargetGenDirTests", "(Ljava/io/File;)V", "version", "", "getVersion", "()Ljava/lang/Integer;", "setVersion", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "", "value", "greendao-gradle-plugin"}, k = 1, mv = {1, 1, 15})
public final class SchemaOptionsExtension {

    @Nullable
    private String daoPackage;

    @NotNull
    private final Project project;

    @Nullable
    private File targetGenDirTests;

    @Nullable
    private Integer version;

    public final void targetGenDirTests(@NotNull File value) {
        this.targetGenDirTests = value;
    }

    public final void daoPackage(@NotNull String value) {
        this.daoPackage = value;
    }

    @Nullable
    public final String getDaoPackage() {
        return this.daoPackage;
    }

    @NotNull
    public final Project getProject() {
        return this.project;
    }

    @Nullable
    public final File getTargetGenDirTests() {
        return this.targetGenDirTests;
    }

    @Nullable
    public final Integer getVersion() {
        return this.version;
    }

    public final void setDaoPackage(@Nullable String str) {
        this.daoPackage = str;
    }

    public final void setTargetGenDirTests(@Nullable File file) {
        this.targetGenDirTests = file;
    }

    public final void setVersion(@Nullable Integer num) {
        this.version = num;
    }

    public final void targetGenDirTests(@NotNull String value) {
        this.targetGenDirTests = this.project.file(value);
    }

    public SchemaOptionsExtension(@NotNull Project project) {
        this.project = project;
    }

    public final void version(int value) {
        this.version = Integer.valueOf(value);
    }
}
