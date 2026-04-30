package org.greenrobot.eclipse.jdt.internal.core.builder;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class AbortIncrementalBuildException extends RuntimeException {
    private static final long serialVersionUID = -8874662133883858502L;
    protected String qualifiedTypeName;

    public AbortIncrementalBuildException(String str) {
        this.qualifiedTypeName = str;
    }
}
