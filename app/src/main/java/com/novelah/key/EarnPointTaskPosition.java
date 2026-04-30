package com.novelah.key;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/novelah/key/EarnPointTaskPosition;", "", "description", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "TASK_PAGE", "HOME_PAGE", "NOVEL_PAGE", "VIDEO_PAGE", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EarnPointTaskPosition {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EarnPointTaskPosition[] $VALUES;

    @NotNull
    private final String description;
    public static final EarnPointTaskPosition TASK_PAGE = new EarnPointTaskPosition("TASK_PAGE", 0, "task_page");
    public static final EarnPointTaskPosition HOME_PAGE = new EarnPointTaskPosition("HOME_PAGE", 1, "home_page");
    public static final EarnPointTaskPosition NOVEL_PAGE = new EarnPointTaskPosition("NOVEL_PAGE", 2, "novel_page");
    public static final EarnPointTaskPosition VIDEO_PAGE = new EarnPointTaskPosition("VIDEO_PAGE", 3, "video_page");

    private static final /* synthetic */ EarnPointTaskPosition[] $values() {
        return new EarnPointTaskPosition[]{TASK_PAGE, HOME_PAGE, NOVEL_PAGE, VIDEO_PAGE};
    }

    @NotNull
    public static EnumEntries<EarnPointTaskPosition> getEntries() {
        return $ENTRIES;
    }

    static {
        EarnPointTaskPosition[] earnPointTaskPositionArr$values = $values();
        $VALUES = earnPointTaskPositionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(earnPointTaskPositionArr$values);
    }

    public static EarnPointTaskPosition valueOf(String str) {
        return (EarnPointTaskPosition) Enum.valueOf(EarnPointTaskPosition.class, str);
    }

    public static EarnPointTaskPosition[] values() {
        return (EarnPointTaskPosition[]) $VALUES.clone();
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.description;
    }

    private EarnPointTaskPosition(String str, int i, String str2) {
        this.description = str2;
    }
}
