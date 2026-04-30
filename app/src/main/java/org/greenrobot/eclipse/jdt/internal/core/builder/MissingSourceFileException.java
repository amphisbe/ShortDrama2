package org.greenrobot.eclipse.jdt.internal.core.builder;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class MissingSourceFileException extends RuntimeException {
    private static final long serialVersionUID = -1416609004971115719L;
    protected String missingSourceFile;

    public MissingSourceFileException(String str) {
        this.missingSourceFile = str;
    }
}
