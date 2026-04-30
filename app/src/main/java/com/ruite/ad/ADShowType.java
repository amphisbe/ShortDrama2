package com.ruite.ad;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/ruite/ad/ADShowType;", "", "<init>", "(Ljava/lang/String;I)V", "Banner", "Native", "Reward", "Interstitial", "easyad_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ADShowType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ADShowType[] $VALUES;
    public static final ADShowType Banner = new ADShowType("Banner", 0);
    public static final ADShowType Native = new ADShowType("Native", 1);
    public static final ADShowType Reward = new ADShowType("Reward", 2);
    public static final ADShowType Interstitial = new ADShowType("Interstitial", 3);

    private static final /* synthetic */ ADShowType[] $values() {
        return new ADShowType[]{Banner, Native, Reward, Interstitial};
    }

    @NotNull
    public static EnumEntries<ADShowType> getEntries() {
        return $ENTRIES;
    }

    static {
        ADShowType[] aDShowTypeArr$values = $values();
        $VALUES = aDShowTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(aDShowTypeArr$values);
    }

    public static ADShowType valueOf(String str) {
        return (ADShowType) Enum.valueOf(ADShowType.class, str);
    }

    public static ADShowType[] values() {
        return (ADShowType[]) $VALUES.clone();
    }

    private ADShowType(String str, int i) {
    }
}
