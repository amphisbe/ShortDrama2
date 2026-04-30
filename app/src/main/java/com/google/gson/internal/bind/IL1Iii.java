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
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class IL1Iii extends Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ILil f27383IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f27384ILil;

    public static abstract class ILil {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final ILil f27385ILil = new C0472IL1Iii(Date.class);

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Class f27386IL1Iii;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public abstract Date mo6912IL(Date date);

        /* JADX INFO: renamed from: com.google.gson.internal.bind.IL1Iii$ILil$IL1Iii, reason: collision with other inner class name */
        public class C0472IL1Iii extends ILil {
            @Override // com.google.gson.internal.bind.IL1Iii.ILil
            /* JADX INFO: renamed from: I丨L */
            public Date mo6912IL(Date date) {
                return date;
            }

            public C0472IL1Iii(Class cls) {
                super(cls);
            }
        }

        public final LlLI1 I1I(IL1Iii iL1Iii) {
            return TypeAdapters.ILil(this.f27386IL1Iii, iL1Iii);
        }

        public final LlLI1 IL1Iii(int i, int i2) {
            return I1I(new IL1Iii(this, i, i2));
        }

        public final LlLI1 ILil(String str) {
            return I1I(new IL1Iii(this, str));
        }

        public ILil(Class cls) {
            this.f27386IL1Iii = cls;
        }
    }

    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo4432IL(p028IILLI.ILil iLil, Date date) throws IOException {
        String str;
        if (date == null) {
            iLil.iIi1();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f27384ILil.get(0);
        synchronized (this.f27384ILil) {
            str = dateFormat.format(date);
        }
        iLil.mo1138LIll(str);
    }

    public String toString() {
        DateFormat dateFormat = (DateFormat) this.f27384ILil.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    public IL1Iii(ILil iLil, String str) {
        ArrayList arrayList = new ArrayList();
        this.f27384ILil = arrayList;
        Objects.requireNonNull(iLil);
        this.f27383IL1Iii = iLil;
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    private Date Ilil(p028IILLI.IL1Iii iL1Iii) throws IOException {
        String strMo1130LLlI1 = iL1Iii.mo1130LLlI1();
        synchronized (this.f27384ILil) {
            try {
                Iterator it = this.f27384ILil.iterator();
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
    public Date ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
        if (iL1Iii.llI() == JsonToken.NULL) {
            iL1Iii.LL1IL();
            return null;
        }
        return this.f27383IL1Iii.mo6912IL(Ilil(iL1Iii));
    }

    public IL1Iii(ILil iLil, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        this.f27384ILil = arrayList;
        Objects.requireNonNull(iLil);
        this.f27383IL1Iii = iLil;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i, i2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (IL.m6902IL()) {
            arrayList.add(IiL.I1I(i, i2));
        }
    }
}
