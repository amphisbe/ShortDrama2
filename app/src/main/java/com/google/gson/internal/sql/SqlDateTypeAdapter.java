package com.google.gson.internal.sql;

import com.google.gson.I1I;
import com.google.gson.JsonSyntaxException;
import com.google.gson.Lil;
import com.google.gson.LlLI1;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import p028IILLI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class SqlDateTypeAdapter extends Lil {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final LlLI1 f27447ILil = new LlLI1() { // from class: com.google.gson.internal.sql.SqlDateTypeAdapter.1
        @Override // com.google.gson.LlLI1
        public Lil IL1Iii(I1I i1i, iiLIL.IL1Iii iL1Iii) {
            if (iL1Iii.getRawType() != Date.class) {
                return null;
            }
            return new SqlDateTypeAdapter();
        }
    };

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final DateFormat f27448IL1Iii;

    public SqlDateTypeAdapter() {
        this.f27448IL1Iii = new SimpleDateFormat("MMM d, yyyy");
    }

    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo4432IL(ILil iLil, Date date) throws IOException {
        String str;
        if (date == null) {
            iLil.iIi1();
            return;
        }
        synchronized (this) {
            str = this.f27448IL1Iii.format((java.util.Date) date);
        }
        iLil.mo1138LIll(str);
    }

    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
    public Date ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
        java.util.Date date;
        if (iL1Iii.llI() == JsonToken.NULL) {
            iL1Iii.LL1IL();
            return null;
        }
        String strMo1130LLlI1 = iL1Iii.mo1130LLlI1();
        try {
            synchronized (this) {
                date = this.f27448IL1Iii.parse(strMo1130LLlI1);
            }
            return new Date(date.getTime());
        } catch (ParseException e) {
            throw new JsonSyntaxException("Failed parsing '" + strMo1130LLlI1 + "' as SQL Date; at path " + iL1Iii.mo1112ILl(), e);
        }
    }
}
