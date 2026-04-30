package org.greenrobot.eclipse.osgi.container;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public enum ModuleContainerAdaptor$ModuleEvent {
    INSTALLED,
    LAZY_ACTIVATION,
    RESOLVED,
    STARTED,
    STARTING,
    STOPPED,
    STOPPING,
    UNINSTALLED,
    UNRESOLVED,
    UPDATED;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static ModuleContainerAdaptor$ModuleEvent[] valuesCustom() {
        ModuleContainerAdaptor$ModuleEvent[] moduleContainerAdaptor$ModuleEventArrValuesCustom = values();
        int length = moduleContainerAdaptor$ModuleEventArrValuesCustom.length;
        ModuleContainerAdaptor$ModuleEvent[] moduleContainerAdaptor$ModuleEventArr = new ModuleContainerAdaptor$ModuleEvent[length];
        System.arraycopy(moduleContainerAdaptor$ModuleEventArrValuesCustom, 0, moduleContainerAdaptor$ModuleEventArr, 0, length);
        return moduleContainerAdaptor$ModuleEventArr;
    }
}
