package org.greenrobot.greendao.gradle;

import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import java.io.File;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.gradle.api.Task;
import org.gradle.api.file.FileTree;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0012"}, d2 = {"Lorg/greenrobot/greendao/gradle/SourceProvider;", "", CreativeInfoManager.b, "", "getEncoding", "()Ljava/lang/String;", "addGeneratorTask", "", "generatorTask", "Lorg/gradle/api/Task;", "targetGenDir", "Ljava/io/File;", "writeToBuildFolder", "", "sourceFiles", "Lkotlin/sequences/Sequence;", "Lorg/gradle/api/file/FileTree;", "sourceTree", "greendao-gradle-plugin"}, k = 1, mv = {1, 1, 15})
public interface SourceProvider {
    void addGeneratorTask(@NotNull Task generatorTask, @NotNull File targetGenDir, boolean writeToBuildFolder);

    @Nullable
    String getEncoding();

    @NotNull
    Sequence<FileTree> sourceFiles();

    @NotNull
    FileTree sourceTree();

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public static final class DefaultImpls {
        @NotNull
        public static FileTree sourceTree(SourceProvider sourceProvider) {
            Iterator<FileTree> it = sourceProvider.sourceFiles().iterator();
            if (it.hasNext()) {
                FileTree next = it.next();
                while (it.hasNext()) {
                    next = next.plus(it.next());
                    Intrinsics.checkExpressionValueIsNotNull(next, "a + b");
                }
                Intrinsics.checkExpressionValueIsNotNull(next, "sourceFiles().reduce { a, b -> a + b }");
                return next;
            }
            throw new UnsupportedOperationException("Empty sequence can't be reduced.");
        }
    }
}
