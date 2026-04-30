package p181ll1iI;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class ILil implements Cursor, AutoCloseable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final int f17765L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final CursorWindow f17766ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f17767;

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return null;
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        this.f17767 = 0;
        return this.f17765L11 > 0;
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void deactivate() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int i) {
        return this.f17766ill.getBlob(this.f17767, i);
    }

    @Override // android.database.Cursor
    public int getColumnCount() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public int getColumnIndex(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public int getColumnIndexOrThrow(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public String getColumnName(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public int getCount() {
        return this.f17766ill.getNumRows();
    }

    @Override // android.database.Cursor
    public double getDouble(int i) {
        return this.f17766ill.getDouble(this.f17767, i);
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public float getFloat(int i) {
        return this.f17766ill.getFloat(this.f17767, i);
    }

    @Override // android.database.Cursor
    public int getInt(int i) {
        return this.f17766ill.getInt(this.f17767, i);
    }

    @Override // android.database.Cursor
    public long getLong(int i) {
        return this.f17766ill.getLong(this.f17767, i);
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.f17767;
    }

    @Override // android.database.Cursor
    public short getShort(int i) {
        return this.f17766ill.getShort(this.f17767, i);
    }

    @Override // android.database.Cursor
    public String getString(int i) {
        return this.f17766ill.getString(this.f17767, i);
    }

    @Override // android.database.Cursor
    public int getType(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean isAfterLast() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean isBeforeFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean isClosed() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean isFirst() {
        return this.f17767 == 0;
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        return this.f17767 == this.f17765L11 - 1;
    }

    @Override // android.database.Cursor
    public boolean isNull(int i) {
        return this.f17766ill.isNull(this.f17767, i);
    }

    @Override // android.database.Cursor
    public boolean move(int i) {
        return moveToPosition(this.f17767 + i);
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        int i = this.f17765L11;
        if (i <= 0) {
            return false;
        }
        this.f17767 = i - 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        int i = this.f17767;
        if (i >= this.f17765L11 - 1) {
            return false;
        }
        this.f17767 = i + 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int i) {
        if (i < 0 || i >= this.f17765L11) {
            return false;
        }
        this.f17767 = i;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        int i = this.f17767;
        if (i <= 0) {
            return false;
        }
        this.f17767 = i - 1;
        return true;
    }

    @Override // android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public boolean requery() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public Bundle respond(Bundle bundle) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        throw new UnsupportedOperationException();
    }

    public ILil(CursorWindow cursorWindow) {
        this.f17766ill = cursorWindow;
        this.f17765L11 = cursorWindow.getNumRows();
    }
}
