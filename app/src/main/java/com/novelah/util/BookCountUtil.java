package com.novelah.util;

import com.example.mvvm.mmkv.MMKVUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/novelah/util/BookCountUtil;", "", "<init>", "()V", "getBookCountStr", "", "getAudioCountStr", "getPlayletCountStr", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BookCountUtil {

    @NotNull
    public static final BookCountUtil INSTANCE = new BookCountUtil();

    @NotNull
    public final String getAudioCountStr() {
        try {
            int i = Integer.parseInt(MMKVUtils.INSTANCE.getMapString("audio", "0"));
            if (i < 500) {
                return "";
            }
            return i + "+";
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    public final String getBookCountStr() {
        try {
            int i = Integer.parseInt(MMKVUtils.INSTANCE.getMapString("book", "0"));
            if (i < 500) {
                return "";
            }
            return i + "+";
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    public final String getPlayletCountStr() {
        try {
            int i = Integer.parseInt(MMKVUtils.INSTANCE.getMapString("playlet", "0"));
            if (i < 500) {
                return "";
            }
            return i + "+";
        } catch (Exception unused) {
            return "";
        }
    }

    private BookCountUtil() {
    }
}
