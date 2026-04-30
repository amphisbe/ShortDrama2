package org.greenrobot.eclipse.jdt.internal.core;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public enum CompilationGroup {
    MAIN,
    TEST;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static CompilationGroup[] valuesCustom() {
        CompilationGroup[] compilationGroupArrValuesCustom = values();
        int length = compilationGroupArrValuesCustom.length;
        CompilationGroup[] compilationGroupArr = new CompilationGroup[length];
        System.arraycopy(compilationGroupArrValuesCustom, 0, compilationGroupArr, 0, length);
        return compilationGroupArr;
    }
}
