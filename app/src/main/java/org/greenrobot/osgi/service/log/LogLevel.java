package org.greenrobot.osgi.service.log;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public enum LogLevel {
    AUDIT,
    ERROR,
    WARN,
    INFO,
    DEBUG,
    TRACE;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static LogLevel[] valuesCustom() {
        LogLevel[] logLevelArrValuesCustom = values();
        int length = logLevelArrValuesCustom.length;
        LogLevel[] logLevelArr = new LogLevel[length];
        System.arraycopy(logLevelArrValuesCustom, 0, logLevelArr, 0, length);
        return logLevelArr;
    }

    public boolean implies(LogLevel logLevel) {
        if (ordinal() >= logLevel.ordinal()) {
            return true;
        }
        return false;
    }
}
