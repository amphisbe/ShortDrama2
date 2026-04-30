package org.greenrobot.greendao;

import android.database.Cursor;
import java.util.List;

/* JADX INFO: renamed from: org.greenrobot.greendao.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f32838IL1Iii;

    public List IL1Iii(Cursor cursor) {
        return this.f32838IL1Iii.loadAllAndCloseCursor(cursor);
    }

    public Object ILil(Cursor cursor) {
        return this.f32838IL1Iii.loadUniqueAndCloseCursor(cursor);
    }

    public lLi1LL(IL1Iii iL1Iii) {
        this.f32838IL1Iii = iL1Iii;
    }
}
