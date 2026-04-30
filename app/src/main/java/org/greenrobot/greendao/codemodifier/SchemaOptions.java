package org.greenrobot.greendao.codemodifier;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/SchemaOptions;", "", "name", "", "version", "", "daoPackage", "outputDir", "Ljava/io/File;", "testsOutputDir", "(Ljava/lang/String;ILjava/lang/String;Ljava/io/File;Ljava/io/File;)V", "getDaoPackage", "()Ljava/lang/String;", "getName", "getOutputDir", "()Ljava/io/File;", "getTestsOutputDir", "getVersion", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
public final /* data */ class SchemaOptions {

    @Nullable
    private final String daoPackage;

    @NotNull
    private final String name;

    @NotNull
    private final File outputDir;

    @Nullable
    private final File testsOutputDir;
    private final int version;

    public static /* synthetic */ SchemaOptions copy$default(SchemaOptions schemaOptions, String str, int i, String str2, File file, File file2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = schemaOptions.name;
        }
        if ((i2 & 2) != 0) {
            i = schemaOptions.version;
        }
        if ((i2 & 4) != 0) {
            str2 = schemaOptions.daoPackage;
        }
        if ((i2 & 8) != 0) {
            file = schemaOptions.outputDir;
        }
        if ((i2 & 16) != 0) {
            file2 = schemaOptions.testsOutputDir;
        }
        File file3 = file2;
        String str3 = str2;
        return schemaOptions.copy(str, i, str3, file, file3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDaoPackage() {
        return this.daoPackage;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final File getOutputDir() {
        return this.outputDir;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final File getTestsOutputDir() {
        return this.testsOutputDir;
    }

    @NotNull
    public final SchemaOptions copy(@NotNull String name, int version, @Nullable String daoPackage, @NotNull File outputDir, @Nullable File testsOutputDir) {
        return new SchemaOptions(name, version, daoPackage, outputDir, testsOutputDir);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SchemaOptions)) {
            return false;
        }
        SchemaOptions schemaOptions = (SchemaOptions) other;
        return Intrinsics.areEqual(this.name, schemaOptions.name) && this.version == schemaOptions.version && Intrinsics.areEqual(this.daoPackage, schemaOptions.daoPackage) && Intrinsics.areEqual(this.outputDir, schemaOptions.outputDir) && Intrinsics.areEqual(this.testsOutputDir, schemaOptions.testsOutputDir);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.version) * 31;
        String str2 = this.daoPackage;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        File file = this.outputDir;
        int iHashCode3 = (iHashCode2 + (file != null ? file.hashCode() : 0)) * 31;
        File file2 = this.testsOutputDir;
        return iHashCode3 + (file2 != null ? file2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SchemaOptions(name=" + this.name + ", version=" + this.version + ", daoPackage=" + this.daoPackage + ", outputDir=" + this.outputDir + ", testsOutputDir=" + this.testsOutputDir + ")";
    }

    @Nullable
    public final String getDaoPackage() {
        return this.daoPackage;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final File getOutputDir() {
        return this.outputDir;
    }

    @Nullable
    public final File getTestsOutputDir() {
        return this.testsOutputDir;
    }

    public final int getVersion() {
        return this.version;
    }

    public SchemaOptions(@NotNull String str, int i, @Nullable String str2, @NotNull File file, @Nullable File file2) {
        this.name = str;
        this.version = i;
        this.daoPackage = str2;
        this.outputDir = file;
        this.testsOutputDir = file2;
    }
}
