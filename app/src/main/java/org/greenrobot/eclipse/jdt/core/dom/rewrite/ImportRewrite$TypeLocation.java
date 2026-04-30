package org.greenrobot.eclipse.jdt.core.dom.rewrite;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public enum ImportRewrite$TypeLocation {
    PARAMETER,
    RETURN_TYPE,
    FIELD,
    TYPE_PARAMETER,
    TYPE_BOUND,
    TYPE_ARGUMENT,
    ARRAY_CONTENTS,
    LOCAL_VARIABLE,
    CAST,
    INSTANCEOF,
    NEW,
    RECEIVER,
    EXCEPTION,
    OTHER,
    UNKNOWN;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static ImportRewrite$TypeLocation[] valuesCustom() {
        ImportRewrite$TypeLocation[] importRewrite$TypeLocationArrValuesCustom = values();
        int length = importRewrite$TypeLocationArrValuesCustom.length;
        ImportRewrite$TypeLocation[] importRewrite$TypeLocationArr = new ImportRewrite$TypeLocation[length];
        System.arraycopy(importRewrite$TypeLocationArrValuesCustom, 0, importRewrite$TypeLocationArr, 0, length);
        return importRewrite$TypeLocationArr;
    }
}
