package com.novelah.page.download;

import com.inmobi.unification.sdk.InitializationStatus;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/novelah/page/download/DownloadState;", "", "<init>", "(Ljava/lang/String;I)V", "Nothing", "Downloading", InitializationStatus.SUCCESS, "Fail", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DownloadState[] $VALUES;
    public static final DownloadState Nothing = new DownloadState("Nothing", 0);
    public static final DownloadState Downloading = new DownloadState("Downloading", 1);
    public static final DownloadState Success = new DownloadState(InitializationStatus.SUCCESS, 2);
    public static final DownloadState Fail = new DownloadState("Fail", 3);

    private static final /* synthetic */ DownloadState[] $values() {
        return new DownloadState[]{Nothing, Downloading, Success, Fail};
    }

    @NotNull
    public static EnumEntries<DownloadState> getEntries() {
        return $ENTRIES;
    }

    static {
        DownloadState[] downloadStateArr$values = $values();
        $VALUES = downloadStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(downloadStateArr$values);
    }

    public static DownloadState valueOf(String str) {
        return (DownloadState) Enum.valueOf(DownloadState.class, str);
    }

    public static DownloadState[] values() {
        return (DownloadState[]) $VALUES.clone();
    }

    private DownloadState(String str, int i) {
    }
}
