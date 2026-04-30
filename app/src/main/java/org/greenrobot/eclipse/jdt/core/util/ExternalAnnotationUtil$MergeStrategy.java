package org.greenrobot.eclipse.jdt.core.util;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public enum ExternalAnnotationUtil$MergeStrategy {
    REPLACE_SIGNATURE,
    OVERWRITE_ANNOTATIONS,
    ADD_ANNOTATIONS;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static ExternalAnnotationUtil$MergeStrategy[] valuesCustom() {
        ExternalAnnotationUtil$MergeStrategy[] externalAnnotationUtil$MergeStrategyArrValuesCustom = values();
        int length = externalAnnotationUtil$MergeStrategyArrValuesCustom.length;
        ExternalAnnotationUtil$MergeStrategy[] externalAnnotationUtil$MergeStrategyArr = new ExternalAnnotationUtil$MergeStrategy[length];
        System.arraycopy(externalAnnotationUtil$MergeStrategyArrValuesCustom, 0, externalAnnotationUtil$MergeStrategyArr, 0, length);
        return externalAnnotationUtil$MergeStrategyArr;
    }
}
