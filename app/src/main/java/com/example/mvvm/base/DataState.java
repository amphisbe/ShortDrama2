package com.example.mvvm.base;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/example/mvvm/base/DataState;", "", "<init>", "(Ljava/lang/String;I)V", "Loading", "ShowContent", "Empty", "Error", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DataState[] $VALUES;
    public static final DataState Loading = new DataState("Loading", 0);
    public static final DataState ShowContent = new DataState("ShowContent", 1);
    public static final DataState Empty = new DataState("Empty", 2);
    public static final DataState Error = new DataState("Error", 3);

    private static final /* synthetic */ DataState[] $values() {
        return new DataState[]{Loading, ShowContent, Empty, Error};
    }

    @NotNull
    public static EnumEntries<DataState> getEntries() {
        return $ENTRIES;
    }

    static {
        DataState[] dataStateArr$values = $values();
        $VALUES = dataStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(dataStateArr$values);
    }

    public static DataState valueOf(String str) {
        return (DataState) Enum.valueOf(DataState.class, str);
    }

    public static DataState[] values() {
        return (DataState[]) $VALUES.clone();
    }

    private DataState(String str, int i) {
    }
}
