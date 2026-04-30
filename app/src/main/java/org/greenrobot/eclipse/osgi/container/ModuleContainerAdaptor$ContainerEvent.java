package org.greenrobot.eclipse.osgi.container;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public enum ModuleContainerAdaptor$ContainerEvent {
    REFRESH,
    START_LEVEL,
    STARTED,
    STOPPED,
    STOPPED_UPDATE,
    STOPPED_REFRESH,
    STOPPED_TIMEOUT,
    ERROR,
    WARNING,
    INFO;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static ModuleContainerAdaptor$ContainerEvent[] valuesCustom() {
        ModuleContainerAdaptor$ContainerEvent[] moduleContainerAdaptor$ContainerEventArrValuesCustom = values();
        int length = moduleContainerAdaptor$ContainerEventArrValuesCustom.length;
        ModuleContainerAdaptor$ContainerEvent[] moduleContainerAdaptor$ContainerEventArr = new ModuleContainerAdaptor$ContainerEvent[length];
        System.arraycopy(moduleContainerAdaptor$ContainerEventArrValuesCustom, 0, moduleContainerAdaptor$ContainerEventArr, 0, length);
        return moduleContainerAdaptor$ContainerEventArr;
    }
}
