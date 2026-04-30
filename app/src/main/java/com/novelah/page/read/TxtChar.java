package com.novelah.page.read;

import android.graphics.Point;
import android.graphics.Rect;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.novelah.page.read.BookView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010;\u001a\u00020<H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\u001c\u0010&\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R\u001c\u0010)\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010 \"\u0004\b+\u0010\"R\u001a\u0010,\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\r\"\u0004\b4\u0010\u000fR\u001c\u00105\u001a\u0004\u0018\u000106X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/novelah/page/read/TxtChar;", "", "<init>", "()V", "chardata", "", "getChardata", "()C", "setChardata", "(C)V", "charType", "", "getCharType", "()I", "setCharType", "(I)V", "selectionMode", "Lcom/novelah/page/read/BookView$SelectMode;", "getSelectionMode", "()Lcom/novelah/page/read/BookView$SelectMode;", "setSelectionMode", "(Lcom/novelah/page/read/BookView$SelectMode;)V", "selected", "", "getSelected", "()Ljava/lang/Boolean;", "setSelected", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "topLeftPosition", "Landroid/graphics/Point;", "getTopLeftPosition", "()Landroid/graphics/Point;", "setTopLeftPosition", "(Landroid/graphics/Point;)V", "topRightPosition", "getTopRightPosition", "setTopRightPosition", "bottomLeftPosition", "getBottomLeftPosition", "setBottomLeftPosition", "bottomRightPosition", "getBottomRightPosition", "setBottomRightPosition", "charWidth", "", "getCharWidth", "()F", "setCharWidth", "(F)V", "Index", "getIndex", "setIndex", "rect", "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "setRect", "(Landroid/graphics/Rect;)V", InAppPurchaseConstants.METHOD_TO_STRING, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TxtChar {
    private int Index;

    /* JADX INFO: renamed from: bottomLeftPosition, reason: from kotlin metadata and from toString */
    @Nullable
    private Point BottomLeftPosition;

    /* JADX INFO: renamed from: bottomRightPosition, reason: from kotlin metadata and from toString */
    @Nullable
    private Point BottomRightPosition;
    private int charType;
    private float charWidth;

    @Nullable
    private Rect rect;

    /* JADX INFO: renamed from: topLeftPosition, reason: from kotlin metadata and from toString */
    @Nullable
    private Point TopLeftPosition;

    /* JADX INFO: renamed from: topRightPosition, reason: from kotlin metadata and from toString */
    @Nullable
    private Point TopRightPosition;
    private char chardata = ' ';

    @NotNull
    private BookView.SelectMode selectionMode = BookView.SelectMode.Normal;

    /* JADX INFO: renamed from: selected, reason: from kotlin metadata and from toString */
    @Nullable
    private Boolean Selected = Boolean.FALSE;

    @Nullable
    public final Point getBottomLeftPosition() {
        return this.BottomLeftPosition;
    }

    @Nullable
    public final Point getBottomRightPosition() {
        return this.BottomRightPosition;
    }

    public final int getCharType() {
        return this.charType;
    }

    public final float getCharWidth() {
        return this.charWidth;
    }

    public final char getChardata() {
        return this.chardata;
    }

    public final int getIndex() {
        return this.Index;
    }

    @Nullable
    public final Rect getRect() {
        return this.rect;
    }

    @Nullable
    public final Boolean getSelected() {
        return this.Selected;
    }

    @NotNull
    public final BookView.SelectMode getSelectionMode() {
        return this.selectionMode;
    }

    @Nullable
    public final Point getTopLeftPosition() {
        return this.TopLeftPosition;
    }

    @Nullable
    public final Point getTopRightPosition() {
        return this.TopRightPosition;
    }

    public final void setBottomLeftPosition(@Nullable Point point) {
        this.BottomLeftPosition = point;
    }

    public final void setBottomRightPosition(@Nullable Point point) {
        this.BottomRightPosition = point;
    }

    public final void setCharType(int i) {
        this.charType = i;
    }

    public final void setCharWidth(float f) {
        this.charWidth = f;
    }

    public final void setChardata(char c) {
        this.chardata = c;
    }

    public final void setIndex(int i) {
        this.Index = i;
    }

    public final void setRect(@Nullable Rect rect) {
        this.rect = rect;
    }

    public final void setSelected(@Nullable Boolean bool) {
        this.Selected = bool;
    }

    public final void setSelectionMode(@NotNull BookView.SelectMode selectMode) {
        Intrinsics.checkNotNullParameter(selectMode, "<set-?>");
        this.selectionMode = selectMode;
    }

    public final void setTopLeftPosition(@Nullable Point point) {
        this.TopLeftPosition = point;
    }

    public final void setTopRightPosition(@Nullable Point point) {
        this.TopRightPosition = point;
    }

    @NotNull
    public String toString() {
        return "ShowChar [chardata=" + this.chardata + ", Selected=" + this.Selected + ", TopLeftPosition=" + this.TopLeftPosition + ", TopRightPosition=" + this.TopRightPosition + ", BottomLeftPosition=" + this.BottomLeftPosition + ", BottomRightPosition=" + this.BottomRightPosition + ", charWidth=" + this.charWidth + ", Index=" + this.Index + "]";
    }
}
