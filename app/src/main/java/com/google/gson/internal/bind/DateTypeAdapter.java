package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.Lil;
import com.google.gson.LlLI1;
import com.google.gson.internal.IL;
import com.google.gson.internal.IiL;
import com.google.gson.stream.JsonToken;
import i1iI.iILLL1;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class DateTypeAdapter extends Lil {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final LlLI1 f27379ILil = new LlLI1() { // from class: com.google.gson.internal.bind.DateTypeAdapter.1
        @Override // com.google.gson.LlLI1
        public Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
            if (iL1Iii.getRawType() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f27380IL1Iii;

    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo4432IL(p028IILLI.ILil iLil, Date date) throws IOException {
        String str;
        if (date == null) {
            iLil.iIi1();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f27380IL1Iii.get(0);
        synchronized (this.f27380IL1Iii) {
            str = dateFormat.format(date);
        }
        iLil.mo1138LIll(str);
    }

    public DateTypeAdapter() {
        ArrayList arrayList = new ArrayList();
        this.f27380IL1Iii = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (IL.m6902IL()) {
            arrayList.add(IiL.I1I(2, 2));
        }
    }

    public final Date Ilil(p028IILLI.IL1Iii iL1Iii) throws IOException {
        String strMo1130LLlI1 = iL1Iii.mo1130LLlI1();
        synchronized (this.f27380IL1Iii) {
            try {
                Iterator it = this.f27380IL1Iii.iterator();
                while (it.hasNext()) {
                    try {
                        return ((DateFormat) it.next()).parse(strMo1130LLlI1);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    return iILLL1.I1I(strMo1130LLlI1, new ParsePosition(0));
                } catch (ParseException e) {
                    throw new JsonSyntaxException("Failed parsing '" + strMo1130LLlI1 + "' as Date; at path " + iL1Iii.mo1112ILl(), e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Date ILil(p028IILLI.IL1Iii iL1Iii) {
        if (iL1Iii.llI() == JsonToken.NULL) {
            iL1Iii.LL1IL();
            return null;
        }
        return Ilil(iL1Iii);
    }
}
