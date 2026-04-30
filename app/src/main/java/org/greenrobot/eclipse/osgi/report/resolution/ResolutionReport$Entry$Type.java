package org.greenrobot.eclipse.osgi.report.resolution;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public enum ResolutionReport$Entry$Type {
    FILTERED_BY_RESOLVER_HOOK,
    MISSING_CAPABILITY,
    SINGLETON_SELECTION,
    UNRESOLVED_PROVIDER,
    USES_CONSTRAINT_VIOLATION;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static ResolutionReport$Entry$Type[] valuesCustom() {
        ResolutionReport$Entry$Type[] resolutionReport$Entry$TypeArrValuesCustom = values();
        int length = resolutionReport$Entry$TypeArrValuesCustom.length;
        ResolutionReport$Entry$Type[] resolutionReport$Entry$TypeArr = new ResolutionReport$Entry$Type[length];
        System.arraycopy(resolutionReport$Entry$TypeArrValuesCustom, 0, resolutionReport$Entry$TypeArr, 0, length);
        return resolutionReport$Entry$TypeArr;
    }
}
