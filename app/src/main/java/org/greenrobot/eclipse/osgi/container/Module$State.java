package org.greenrobot.eclipse.osgi.container;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public enum Module$State {
    INSTALLED,
    RESOLVED,
    LAZY_STARTING,
    STARTING,
    ACTIVE,
    STOPPING,
    UNINSTALLED;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static Module$State[] valuesCustom() {
        Module$State[] module$StateArrValuesCustom = values();
        int length = module$StateArrValuesCustom.length;
        Module$State[] module$StateArr = new Module$State[length];
        System.arraycopy(module$StateArrValuesCustom, 0, module$StateArr, 0, length);
        return module$StateArr;
    }
}
