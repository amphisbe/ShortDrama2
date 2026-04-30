package com.tapjoy;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/tapjoy/TJLogLevel;", "", "DEBUG", "INFO", "WARNING", "ERROR", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TJLogLevel {
    public static final TJLogLevel DEBUG;
    public static final TJLogLevel ERROR;
    public static final TJLogLevel INFO;
    public static final TJLogLevel WARNING;
    public static final /* synthetic */ TJLogLevel[] a;
    public static final /* synthetic */ EnumEntries b;

    @NotNull
    public static EnumEntries<TJLogLevel> getEntries() {
        return b;
    }

    public static TJLogLevel valueOf(String str) {
        return (TJLogLevel) Enum.valueOf(TJLogLevel.class, str);
    }

    public static TJLogLevel[] values() {
        return (TJLogLevel[]) a.clone();
    }

    static {
        TJLogLevel tJLogLevel = new TJLogLevel(0, "DEBUG");
        DEBUG = tJLogLevel;
        TJLogLevel tJLogLevel2 = new TJLogLevel(1, "INFO");
        INFO = tJLogLevel2;
        TJLogLevel tJLogLevel3 = new TJLogLevel(2, "WARNING");
        WARNING = tJLogLevel3;
        TJLogLevel tJLogLevel4 = new TJLogLevel(3, "ERROR");
        ERROR = tJLogLevel4;
        TJLogLevel[] tJLogLevelArr = {tJLogLevel, tJLogLevel2, tJLogLevel3, tJLogLevel4};
        a = tJLogLevelArr;
        b = EnumEntriesKt.enumEntries(tJLogLevelArr);
    }

    public TJLogLevel(int i, String str) {
    }
}
