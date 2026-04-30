package org.greenrobot.eclipse.osgi.container;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public enum Module$Settings {
    AUTO_START,
    USE_ACTIVATION_POLICY,
    PARALLEL_ACTIVATION;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static Module$Settings[] valuesCustom() {
        Module$Settings[] module$SettingsArrValuesCustom = values();
        int length = module$SettingsArrValuesCustom.length;
        Module$Settings[] module$SettingsArr = new Module$Settings[length];
        System.arraycopy(module$SettingsArrValuesCustom, 0, module$SettingsArr, 0, length);
        return module$SettingsArr;
    }
}
