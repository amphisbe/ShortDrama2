package com.novelah.net.response;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/novelah/net/response/OperateType;", "Ljava/io/Serializable;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "SEND", "CHECK", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OperateType implements Serializable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OperateType[] $VALUES;

    @NotNull
    private String value;
    public static final OperateType SEND = new OperateType("SEND", 0, "1");
    public static final OperateType CHECK = new OperateType("CHECK", 1, "2");

    private static final /* synthetic */ OperateType[] $values() {
        return new OperateType[]{SEND, CHECK};
    }

    @NotNull
    public static EnumEntries<OperateType> getEntries() {
        return $ENTRIES;
    }

    static {
        OperateType[] operateTypeArr$values = $values();
        $VALUES = operateTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(operateTypeArr$values);
    }

    public static OperateType valueOf(String str) {
        return (OperateType) Enum.valueOf(OperateType.class, str);
    }

    public static OperateType[] values() {
        return (OperateType[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public final void setValue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.value = str;
    }

    private OperateType(String str, int i, String str2) {
        this.value = str2;
    }
}
