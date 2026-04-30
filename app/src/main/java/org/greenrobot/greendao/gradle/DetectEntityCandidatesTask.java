package org.greenrobot.greendao.gradle;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import org.gradle.api.DefaultTask;
import org.gradle.api.file.FileCollection;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.InputFiles;
import org.gradle.api.tasks.OutputFile;
import org.gradle.api.tasks.TaskAction;
import org.gradle.work.ChangeType;
import org.gradle.work.FileChange;
import org.gradle.work.InputChanges;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0019\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J \u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020 H\u0002J(\u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020 H\u0002J\u001e\u0010\"\u001a\u00020\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0$2\u0006\u0010%\u001a\u00020\u0004H\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000e¨\u0006&"}, d2 = {"Lorg/greenrobot/greendao/gradle/DetectEntityCandidatesTask;", "Lorg/gradle/api/DefaultTask;", "()V", "candidatesListFile", "Ljava/io/File;", "getCandidatesListFile", "()Ljava/io/File;", "setCandidatesListFile", "(Ljava/io/File;)V", "charset", "", "getCharset", "()Ljava/lang/String;", "setCharset", "(Ljava/lang/String;)V", "sourceFiles", "Lorg/gradle/api/file/FileCollection;", "getSourceFiles", "()Lorg/gradle/api/file/FileCollection;", "setSourceFiles", "(Lorg/gradle/api/file/FileCollection;)V", BidResponsed.KEY_TOKEN, "", "version", "getVersion", "setVersion", AdminPermission.EXECUTE, "", "inputChanges", "Lorg/gradle/work/InputChanges;", "processComplete", "candidatesFile", "Ljava/nio/charset/Charset;", "processIncremental", "writeCandidates", "candidates", "Lkotlin/sequences/Sequence;", "outputFile", "greendao-gradle-plugin"}, k = 1, mv = {1, 1, 15})
public class DetectEntityCandidatesTask extends DefaultTask {

    @OutputFile
    @Nullable
    private File candidatesListFile;

    @InputFiles
    @Nullable
    private FileCollection sourceFiles;
    private final char[] token;

    @Input
    @NotNull
    private String version = "unknown";

    @Input
    @NotNull
    private String charset = "UTF-8";

    private final void processComplete(File candidatesFile, FileCollection sourceFiles, final Charset charset) {
        final char[] cArr = new char[8192];
        writeCandidates(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence((Iterable) sourceFiles), new Function1<File, Boolean>() { // from class: org.greenrobot.greendao.gradle.DetectEntityCandidatesTask.processComplete.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(File file) {
                return Boolean.valueOf(invoke2(file));
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2(File it) {
                Util util = Util.INSTANCE;
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                return util.containsIgnoreSpaces(it, DetectEntityCandidatesTask.this.token, cArr, charset);
            }
        }), new Function1<File, String>() { // from class: org.greenrobot.greendao.gradle.DetectEntityCandidatesTask.processComplete.2
            @Override // kotlin.jvm.functions.Function1
            public final String invoke(File it) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                return it.getPath();
            }
        }), candidatesFile);
    }

    private final void processIncremental(InputChanges inputChanges, FileCollection sourceFiles, File candidatesFile, Charset charset) {
        char[] cArr = new char[8192];
        Set set = CollectionsKt.toSet(CollectionsKt.drop(FilesKt.readLines$default(candidatesFile, null, 1, null), 1));
        Set mutableSet = CollectionsKt.toMutableSet(set);
        Iterable<FileChange> fileChanges = inputChanges.getFileChanges(sourceFiles);
        Intrinsics.checkExpressionValueIsNotNull(fileChanges, "inputChanges.getFileChanges(sourceFiles)");
        boolean z = false;
        for (FileChange change : fileChanges) {
            Intrinsics.checkExpressionValueIsNotNull(change, "change");
            if (change.getChangeType() == ChangeType.ADDED || change.getChangeType() == ChangeType.MODIFIED) {
                File file = change.getFile();
                Intrinsics.checkExpressionValueIsNotNull(file, "file");
                if (file.isFile()) {
                    if (Util.INSTANCE.containsIgnoreSpaces(file, this.token, cArr, charset)) {
                        Intrinsics.checkExpressionValueIsNotNull(file.getPath(), "file.path");
                        z |= !mutableSet.add(r4);
                    } else {
                        mutableSet.remove(file.getPath());
                    }
                }
            } else if (change.getChangeType() == ChangeType.REMOVED) {
                File file2 = change.getFile();
                Intrinsics.checkExpressionValueIsNotNull(file2, "change.file");
                mutableSet.remove(file2.getPath());
            }
        }
        if (!Intrinsics.areEqual(mutableSet, set) || z) {
            writeCandidates(CollectionsKt.asSequence(mutableSet), candidatesFile);
        }
    }

    private final void writeCandidates(Sequence<String> candidates, File outputFile) {
        PrintWriter printWriter = new PrintWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(outputFile), Charsets.UTF_8), 8192));
        try {
            printWriter.println(System.currentTimeMillis());
            Iterator it = SequencesKt.sorted(candidates).iterator();
            while (it.hasNext()) {
                printWriter.println((String) it.next());
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(printWriter, null);
        } finally {
        }
    }

    @TaskAction
    public final void execute(@NotNull InputChanges inputChanges) {
        File file = this.candidatesListFile;
        if (file == null) {
            throw new IllegalStateException("candidates should be defined");
        }
        FileCollection fileCollection = this.sourceFiles;
        if (fileCollection == null) {
            throw new IllegalStateException("source files should be defined");
        }
        Charset charsetForName = Charset.forName(this.charset);
        Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(charsetName)");
        if (inputChanges.isIncremental() && file.exists()) {
            processIncremental(inputChanges, fileCollection, file, charsetForName);
        } else {
            processComplete(file, fileCollection, charsetForName);
        }
    }

    @Nullable
    public final File getCandidatesListFile() {
        return this.candidatesListFile;
    }

    @NotNull
    public final String getCharset() {
        return this.charset;
    }

    @Nullable
    public final FileCollection getSourceFiles() {
        return this.sourceFiles;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public final void setCandidatesListFile(@Nullable File file) {
        this.candidatesListFile = file;
    }

    public final void setCharset(@NotNull String str) {
        this.charset = str;
    }

    public final void setSourceFiles(@Nullable FileCollection fileCollection) {
        this.sourceFiles = fileCollection;
    }

    public final void setVersion(@NotNull String str) {
        this.version = str;
    }

    public DetectEntityCandidatesTask() {
        char[] charArray = "org.greenrobot.greendao.annotation".toCharArray();
        Intrinsics.checkExpressionValueIsNotNull(charArray, "(this as java.lang.String).toCharArray()");
        this.token = charArray;
    }
}
