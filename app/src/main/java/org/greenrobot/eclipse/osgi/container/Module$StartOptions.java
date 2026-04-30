package org.greenrobot.eclipse.osgi.container;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public enum Module$StartOptions {
    TRANSIENT,
    USE_ACTIVATION_POLICY,
    TRANSIENT_RESUME,
    TRANSIENT_IF_AUTO_START,
    LAZY_TRIGGER;

    public boolean isContained(Module$StartOptions... module$StartOptionsArr) {
        for (Module$StartOptions module$StartOptions : module$StartOptionsArr) {
            if (equals(module$StartOptions)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static Module$StartOptions[] valuesCustom() {
        Module$StartOptions[] module$StartOptionsArrValuesCustom = values();
        int length = module$StartOptionsArrValuesCustom.length;
        Module$StartOptions[] module$StartOptionsArr = new Module$StartOptions[length];
        System.arraycopy(module$StartOptionsArrValuesCustom, 0, module$StartOptionsArr, 0, length);
        return module$StartOptionsArr;
    }
}
