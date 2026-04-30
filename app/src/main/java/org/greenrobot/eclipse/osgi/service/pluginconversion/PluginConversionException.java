package org.greenrobot.eclipse.osgi.service.pluginconversion;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class PluginConversionException extends Exception {
    private static final long serialVersionUID = 3258130258472284472L;
    private transient Throwable cause;

    public PluginConversionException() {
    }

    public PluginConversionException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public PluginConversionException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    public PluginConversionException(Throwable th) {
        this.cause = th;
    }
}
