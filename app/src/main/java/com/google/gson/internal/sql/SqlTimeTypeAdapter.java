package com.google.gson.internal.sql;

import com.google.gson.I1I;
import com.google.gson.JsonSyntaxException;
import com.google.gson.Lil;
import com.google.gson.LlLI1;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import p028IILLI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class SqlTimeTypeAdapter extends Lil {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final LlLI1 f27449ILil = new LlLI1() { // from class: com.google.gson.internal.sql.SqlTimeTypeAdapter.1
        @Override // com.google.gson.LlLI1
        public Lil IL1Iii(I1I i1i, iiLIL.IL1Iii iL1Iii) {
            if (iL1Iii.getRawType() != Time.class) {
                return null;
            }
            return new SqlTimeTypeAdapter();
        }
    };

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final DateFormat f27450IL1Iii;

    public SqlTimeTypeAdapter() {
        this.f27450IL1Iii = new SimpleDateFormat("hh:mm:ss a");
    }

    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo4432IL(ILil iLil, Time time) throws IOException {
        String str;
        if (time == null) {
            iLil.iIi1();
            return;
        }
        synchronized (this) {
            str = this.f27450IL1Iii.format((Date) time);
        }
        iLil.mo1138LIll(str);
    }

    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
    public Time ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
        Time time;
        if (iL1Iii.llI() == JsonToken.NULL) {
            iL1Iii.LL1IL();
            return null;
        }
        String strMo1130LLlI1 = iL1Iii.mo1130LLlI1();
        try {
            synchronized (this) {
                time = new Time(this.f27450IL1Iii.parse(strMo1130LLlI1).getTime());
            }
            return time;
        } catch (ParseException e) {
            throw new JsonSyntaxException("Failed parsing '" + strMo1130LLlI1 + "' as SQL Time; at path " + iL1Iii.mo1112ILl(), e);
        }
    }
}
