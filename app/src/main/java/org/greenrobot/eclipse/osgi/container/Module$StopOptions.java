package org.greenrobot.eclipse.osgi.container;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public enum Module$StopOptions {
    TRANSIENT;

    public boolean isContained(Module$StopOptions... module$StopOptionsArr) {
        for (Module$StopOptions module$StopOptions : module$StopOptionsArr) {
            if (equals(module$StopOptions)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static Module$StopOptions[] valuesCustom() {
        Module$StopOptions[] module$StopOptionsArrValuesCustom = values();
        int length = module$StopOptionsArrValuesCustom.length;
        Module$StopOptions[] module$StopOptionsArr = new Module$StopOptions[length];
        System.arraycopy(module$StopOptionsArrValuesCustom, 0, module$StopOptionsArr, 0, length);
        return module$StopOptionsArr;
    }
}
