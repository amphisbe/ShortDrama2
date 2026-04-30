package com.google.gson.internal.sql;

import com.google.gson.I1I;
import com.google.gson.Lil;
import com.google.gson.LlLI1;
import java.sql.Timestamp;
import java.util.Date;
import p028IILLI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class SqlTimestampTypeAdapter extends Lil {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final LlLI1 f27451ILil = new LlLI1() { // from class: com.google.gson.internal.sql.SqlTimestampTypeAdapter.1
        @Override // com.google.gson.LlLI1
        public Lil IL1Iii(I1I i1i, iiLIL.IL1Iii iL1Iii) {
            if (iL1Iii.getRawType() != Timestamp.class) {
                return null;
            }
            return new SqlTimestampTypeAdapter(i1i.Lil(Date.class));
        }
    };

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Lil f27452IL1Iii;

    public SqlTimestampTypeAdapter(Lil lil) {
        this.f27452IL1Iii = lil;
    }

    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
    public Timestamp ILil(p028IILLI.IL1Iii iL1Iii) {
        Date date = (Date) this.f27452IL1Iii.ILil(iL1Iii);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo4432IL(ILil iLil, Timestamp timestamp) {
        this.f27452IL1Iii.mo4432IL(iLil, timestamp);
    }
}
