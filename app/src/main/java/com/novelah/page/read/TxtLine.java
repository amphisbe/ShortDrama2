package com.novelah.page.read;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.novelah.page.read.BookView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001bH\u0016R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/novelah/page/read/TxtLine;", "", "<init>", "()V", "charsData", "", "Lcom/novelah/page/read/TxtChar;", "getCharsData", "()Ljava/util/List;", "setCharsData", "(Ljava/util/List;)V", "paragraphIndex", "", "getParagraphIndex", "()I", "setParagraphIndex", "(I)V", "paragraphId", "getParagraphId", "setParagraphId", "selectionMode", "Lcom/novelah/page/read/BookView$SelectMode;", "getSelectionMode", "()Lcom/novelah/page/read/BookView$SelectMode;", "setSelectionMode", "(Lcom/novelah/page/read/BookView$SelectMode;)V", "getLineData", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TxtLine {

    @Nullable
    private List<TxtChar> charsData;
    private int paragraphId;
    private int paragraphIndex;

    @NotNull
    private BookView.SelectMode selectionMode = BookView.SelectMode.Normal;

    @Nullable
    public final List<TxtChar> getCharsData() {
        return this.charsData;
    }

    @NotNull
    public final String getLineData() {
        List<TxtChar> list = this.charsData;
        String string = "";
        if (list != null && list != null && !list.isEmpty()) {
            for (TxtChar txtChar : list) {
                this.selectionMode = txtChar.getSelectionMode();
                char chardata = txtChar.getChardata();
                StringBuilder sb = new StringBuilder();
                sb.append((Object) string);
                sb.append(chardata);
                string = sb.toString();
            }
        }
        return string;
    }

    public final int getParagraphId() {
        return this.paragraphId;
    }

    public final int getParagraphIndex() {
        return this.paragraphIndex;
    }

    @NotNull
    public final BookView.SelectMode getSelectionMode() {
        return this.selectionMode;
    }

    public final void setCharsData(@Nullable List<TxtChar> list) {
        this.charsData = list;
    }

    public final void setParagraphId(int i) {
        this.paragraphId = i;
    }

    public final void setParagraphIndex(int i) {
        this.paragraphIndex = i;
    }

    public final void setSelectionMode(@NotNull BookView.SelectMode selectMode) {
        Intrinsics.checkNotNullParameter(selectMode, "<set-?>");
        this.selectionMode = selectMode;
    }

    @NotNull
    public String toString() {
        return "ShowLine [Linedata=" + getLineData() + "]";
    }
}
