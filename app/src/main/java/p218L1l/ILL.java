package p218L1l;

import LlLl111l.IL;
import android.util.Base64;
import android.util.JsonReader;
import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final LiiLI.IL1Iii f33384IL1Iii = new IL().m2653il(com.google.firebase.crashlytics.internal.model.IL1Iii.f26840IL1Iii).ILL(true).m2651L11I();

    public interface IL1Iii {
        Object IL1Iii(@NonNull JsonReader jsonReader) throws IOException;
    }

    public static CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii iIlLiL(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii.AbstractC0436IL1Iii abstractC0436IL1IiiIL1Iii = CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0435IL1Iii.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "name":
                    abstractC0436IL1IiiIL1Iii.I1I(jsonReader.nextString());
                    break;
                case "size":
                    abstractC0436IL1IiiIL1Iii.mo6644IL(jsonReader.nextLong());
                    break;
                case "uuid":
                    abstractC0436IL1IiiIL1Iii.m6645lLi1LL(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    abstractC0436IL1IiiIL1Iii.ILil(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0436IL1IiiIL1Iii.IL1Iii();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static CrashlyticsReport.lLi1LL m15793iILLl(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.ILil iLilIL1Iii = CrashlyticsReport.lLi1LL.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "startedAt":
                    iLilIL1Iii.mo6612lIiI(jsonReader.nextLong());
                    break;
                case "appQualitySessionId":
                    iLilIL1Iii.I1I(jsonReader.nextString());
                    break;
                case "identifier":
                    iLilIL1Iii.ILL(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "endedAt":
                    iLilIL1Iii.mo6613lLi1LL(Long.valueOf(jsonReader.nextLong()));
                    break;
                case "device":
                    iLilIL1Iii.Ilil(m15791llL1ii(jsonReader));
                    break;
                case "events":
                    iLilIL1Iii.mo6611iILLL1(m15777ILl(jsonReader, new IL1Iii() { // from class: 丨L1l.I丨L
                        @Override // 丨L1l.ILL.IL1Iii
                        public final Object IL1Iii(JsonReader jsonReader2) {
                            return ILL.m15790lIlii(jsonReader2);
                        }
                    }));
                    break;
                case "os":
                    iLilIL1Iii.mo6609Ll1(m15796(jsonReader));
                    break;
                case "app":
                    iLilIL1Iii.ILil(m15782Ll1(jsonReader));
                    break;
                case "user":
                    iLilIL1Iii.mo6606ILl(m15778IIi(jsonReader));
                    break;
                case "generator":
                    iLilIL1Iii.mo6608IiL(jsonReader.nextString());
                    break;
                case "crashed":
                    iLilIL1Iii.mo6607IL(jsonReader.nextBoolean());
                    break;
                case "generatorType":
                    iLilIL1Iii.mo6610L11I(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return iLilIL1Iii.IL1Iii();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static List m15777ILl(JsonReader jsonReader, IL1Iii iL1Iii) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(iL1Iii.IL1Iii(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    public String ILL(CrashlyticsReport.lLi1LL.IL il2) {
        return f33384IL1Iii.ILil(il2);
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public CrashlyticsReport m15799LIll(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                CrashlyticsReport crashlyticsReportM15787l1IIi1 = m15787l1IIi1(jsonReader);
                jsonReader.close();
                return crashlyticsReportM15787l1IIi1;
            } finally {
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String m15800ill(CrashlyticsReport crashlyticsReport) {
        return f33384IL1Iii.ILil(crashlyticsReport);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public CrashlyticsReport.lLi1LL.IL m15801il(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                CrashlyticsReport.lLi1LL.IL ilM15790lIlii = m15790lIlii(jsonReader);
                jsonReader.close();
                return ilM15790lIlii;
            } finally {
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    public static CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I I11L(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.AbstractC0434IL1Iii abstractC0434IL1IiiIL1Iii = CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.I1I.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC0434IL1IiiIL1Iii.I1I(m15777ILl(jsonReader, new C3792il()));
                    break;
                case "reason":
                    abstractC0434IL1IiiIL1Iii.Ilil(jsonReader.nextString());
                    break;
                case "type":
                    abstractC0434IL1IiiIL1Iii.mo6641lLi1LL(jsonReader.nextString());
                    break;
                case "causedBy":
                    abstractC0434IL1IiiIL1Iii.ILil(I11L(jsonReader));
                    break;
                case "overflowCount":
                    abstractC0434IL1IiiIL1Iii.mo6640IL(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0434IL1IiiIL1Iii.IL1Iii();
    }

    public static CrashlyticsReport.lLi1LL.IL.I1I I11li1(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii IL1Iii2 = CrashlyticsReport.lLi1LL.IL.I1I.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "batteryLevel":
                    IL1Iii2.ILil(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case "batteryVelocity":
                    IL1Iii2.I1I(jsonReader.nextInt());
                    break;
                case "orientation":
                    IL1Iii2.Ilil(jsonReader.nextInt());
                    break;
                case "diskUsed":
                    IL1Iii2.mo6622IL(jsonReader.nextLong());
                    break;
                case "ramUsed":
                    IL1Iii2.mo6623iILLL1(jsonReader.nextLong());
                    break;
                case "proximityOn":
                    IL1Iii2.mo6624lLi1LL(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return IL1Iii2.IL1Iii();
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static CrashlyticsReport.lLi1LL.iILLL1 m15778IIi(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.iILLL1.IL1Iii IL1Iii2 = CrashlyticsReport.lLi1LL.iILLL1.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("identifier")) {
                IL1Iii2.ILil(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return IL1Iii2.IL1Iii();
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static CrashlyticsReport.IL.ILil m15781L111(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.IL.ILil.IL1Iii IL1Iii2 = CrashlyticsReport.IL.ILil.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals("filename")) {
                if (!strNextName.equals(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENTS)) {
                    jsonReader.skipValue();
                } else {
                    IL1Iii2.ILil(Base64.decode(jsonReader.nextString(), 2));
                }
            } else {
                IL1Iii2.I1I(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return IL1Iii2.IL1Iii();
    }

    public static CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL LL1IL(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0441IL1Iii abstractC0441IL1IiiIL1Iii = CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC0441IL1IiiIL1Iii.ILil(m15777ILl(jsonReader, new C3792il()));
                    break;
                case "name":
                    abstractC0441IL1IiiIL1Iii.mo6651IL(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0441IL1IiiIL1Iii.I1I(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0441IL1IiiIL1Iii.IL1Iii();
    }

    public static CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii Lil(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii.AbstractC0430IL1Iii abstractC0430IL1IiiIL1Iii = CrashlyticsReport.IL1Iii.AbstractC0429IL1Iii.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "libraryName":
                    abstractC0430IL1IiiIL1Iii.mo6561IL(jsonReader.nextString());
                    break;
                case "arch":
                    abstractC0430IL1IiiIL1Iii.ILil(jsonReader.nextString());
                    break;
                case "buildId":
                    abstractC0430IL1IiiIL1Iii.I1I(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0430IL1IiiIL1Iii.IL1Iii();
    }

    public static CrashlyticsReport.I1I LlLI1(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.I1I.IL1Iii IL1Iii2 = CrashlyticsReport.I1I.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals("key")) {
                if (!strNextName.equals("value")) {
                    jsonReader.skipValue();
                } else {
                    IL1Iii2.I1I(jsonReader.nextString());
                }
            } else {
                IL1Iii2.ILil(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return IL1Iii2.IL1Iii();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static CrashlyticsReport.lLi1LL.IL1Iii m15782Ll1(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.IL1Iii.AbstractC0431IL1Iii abstractC0431IL1IiiIL1Iii = CrashlyticsReport.lLi1LL.IL1Iii.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "identifier":
                    abstractC0431IL1IiiIL1Iii.Ilil(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    abstractC0431IL1IiiIL1Iii.ILil(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    abstractC0431IL1IiiIL1Iii.I1I(jsonReader.nextString());
                    break;
                case "version":
                    abstractC0431IL1IiiIL1Iii.mo6604iILLL1(jsonReader.nextString());
                    break;
                case "installationUuid":
                    abstractC0431IL1IiiIL1Iii.mo6605lLi1LL(jsonReader.nextString());
                    break;
                case "displayVersion":
                    abstractC0431IL1IiiIL1Iii.mo6603IL(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0431IL1IiiIL1Iii.IL1Iii();
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public static CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil m15783L1l(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil.IL1Iii IL1Iii2 = CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.ILil.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals("variantId")) {
                if (!strNextName.equals("rolloutId")) {
                    jsonReader.skipValue();
                } else {
                    IL1Iii2.ILil(jsonReader.nextString());
                }
            } else {
                IL1Iii2.I1I(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return IL1Iii2.IL1Iii();
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static CrashlyticsReport.lLi1LL.IL.iILLL1 m15785LlLLL(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.IL.iILLL1.IL1Iii IL1Iii2 = CrashlyticsReport.lLi1LL.IL.iILLL1.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals("assignments")) {
                jsonReader.skipValue();
            } else {
                IL1Iii2.ILil(m15777ILl(jsonReader, new IL1Iii() { // from class: 丨L1l.iI丨LLL1
                    @Override // 丨L1l.ILL.IL1Iii
                    public final Object IL1Iii(JsonReader jsonReader2) {
                        return ILL.m157981(jsonReader2);
                    }
                }));
            }
        }
        jsonReader.endObject();
        return IL1Iii2.IL1Iii();
    }

    public static CrashlyticsReport.lLi1LL.IL.IL1Iii iIi1(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.IL.IL1Iii.AbstractC0433IL1Iii abstractC0433IL1IiiIL1Iii = CrashlyticsReport.lLi1LL.IL.IL1Iii.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appProcessDetails":
                    abstractC0433IL1IiiIL1Iii.ILil(m15777ILl(jsonReader, new IL1Iii() { // from class: 丨L1l.I1I
                        @Override // 丨L1l.ILL.IL1Iii
                        public final Object IL1Iii(JsonReader jsonReader2) {
                            return ILL.llI(jsonReader2);
                        }
                    }));
                    break;
                case "background":
                    abstractC0433IL1IiiIL1Iii.I1I(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    abstractC0433IL1IiiIL1Iii.mo6635lLi1LL(m15794lL(jsonReader));
                    break;
                case "internalKeys":
                    abstractC0433IL1IiiIL1Iii.mo6634iILLL1(m15777ILl(jsonReader, new IL1Iii() { // from class: 丨L1l.ILil
                        @Override // 丨L1l.ILL.IL1Iii
                        public final Object IL1Iii(JsonReader jsonReader2) {
                            return ILL.LlLI1(jsonReader2);
                        }
                    }));
                    break;
                case "customAttributes":
                    abstractC0433IL1IiiIL1Iii.Ilil(m15777ILl(jsonReader, new IL1Iii() { // from class: 丨L1l.ILil
                        @Override // 丨L1l.ILL.IL1Iii
                        public final Object IL1Iii(JsonReader jsonReader2) {
                            return ILL.LlLI1(jsonReader2);
                        }
                    }));
                    break;
                case "uiOrientation":
                    abstractC0433IL1IiiIL1Iii.mo6633IiL(jsonReader.nextInt());
                    break;
                case "currentProcessDetails":
                    abstractC0433IL1IiiIL1Iii.mo6632IL(llI(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0433IL1IiiIL1Iii.IL1Iii();
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static CrashlyticsReport m15787l1IIi1(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.ILil ILil2 = CrashlyticsReport.ILil();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "ndkPayload":
                    ILil2.mo6575il(m15797LLlI1(jsonReader));
                    break;
                case "sdkVersion":
                    ILil2.mo6570Ll1(jsonReader.nextString());
                    break;
                case "appQualitySessionId":
                    ILil2.I1I(jsonReader.nextString());
                    break;
                case "appExitInfo":
                    ILil2.ILil(m15788lIiI(jsonReader));
                    break;
                case "buildVersion":
                    ILil2.mo6568IL(jsonReader.nextString());
                    break;
                case "firebaseAuthenticationToken":
                    ILil2.mo6574lLi1LL(jsonReader.nextString());
                    break;
                case "gmpAppId":
                    ILil2.mo6569IiL(jsonReader.nextString());
                    break;
                case "installationUuid":
                    ILil2.mo6571L11I(jsonReader.nextString());
                    break;
                case "firebaseInstallationId":
                    ILil2.mo6572iILLL1(jsonReader.nextString());
                    break;
                case "platform":
                    ILil2.ILL(jsonReader.nextInt());
                    break;
                case "displayVersion":
                    ILil2.Ilil(jsonReader.nextString());
                    break;
                case "session":
                    ILil2.mo6573lIiI(m15793iILLl(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return ILil2.IL1Iii();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static CrashlyticsReport.IL1Iii m15788lIiI(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.IL1Iii.ILil iLilIL1Iii = CrashlyticsReport.IL1Iii.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    iLilIL1Iii.ILil(m15777ILl(jsonReader, new IL1Iii() { // from class: 丨L1l.IL1Iii
                        @Override // 丨L1l.ILL.IL1Iii
                        public final Object IL1Iii(JsonReader jsonReader2) {
                            return ILL.Lil(jsonReader2);
                        }
                    }));
                    break;
                case "pid":
                    iLilIL1Iii.mo6562IL(jsonReader.nextInt());
                    break;
                case "pss":
                    iLilIL1Iii.mo6566lLi1LL(jsonReader.nextLong());
                    break;
                case "rss":
                    iLilIL1Iii.mo6563IiL(jsonReader.nextLong());
                    break;
                case "timestamp":
                    iLilIL1Iii.mo6564L11I(jsonReader.nextLong());
                    break;
                case "processName":
                    iLilIL1Iii.Ilil(jsonReader.nextString());
                    break;
                case "reasonCode":
                    iLilIL1Iii.mo6565iILLL1(jsonReader.nextInt());
                    break;
                case "traceFile":
                    iLilIL1Iii.mo6567il(jsonReader.nextString());
                    break;
                case "importance":
                    iLilIL1Iii.I1I(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return iLilIL1Iii.IL1Iii();
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL m15789lIII(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL.AbstractC0439IL1Iii abstractC0439IL1IiiIL1Iii = CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0438IL.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "address":
                    abstractC0439IL1IiiIL1Iii.ILil(jsonReader.nextLong());
                    break;
                case "code":
                    abstractC0439IL1IiiIL1Iii.I1I(jsonReader.nextString());
                    break;
                case "name":
                    abstractC0439IL1IiiIL1Iii.mo6649IL(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0439IL1IiiIL1Iii.IL1Iii();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static CrashlyticsReport.lLi1LL.IL m15790lIlii(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.IL.ILil iLilIL1Iii = CrashlyticsReport.lLi1LL.IL.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "device":
                    iLilIL1Iii.I1I(I11li1(jsonReader));
                    break;
                case "rollouts":
                    iLilIL1Iii.Ilil(m15785LlLLL(jsonReader));
                    break;
                case "app":
                    iLilIL1Iii.ILil(iIi1(jsonReader));
                    break;
                case "log":
                    iLilIL1Iii.mo6656IL(m15795l(jsonReader));
                    break;
                case "type":
                    iLilIL1Iii.mo6657iILLL1(jsonReader.nextString());
                    break;
                case "timestamp":
                    iLilIL1Iii.mo6658lLi1LL(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return iLilIL1Iii.IL1Iii();
    }

    public static CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I llI(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I.AbstractC0432IL1Iii abstractC0432IL1IiiIL1Iii = CrashlyticsReport.lLi1LL.IL.IL1Iii.I1I.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    abstractC0432IL1IiiIL1Iii.mo6631IL(jsonReader.nextInt());
                    break;
                case "processName":
                    abstractC0432IL1IiiIL1Iii.Ilil(jsonReader.nextString());
                    break;
                case "defaultProcess":
                    abstractC0432IL1IiiIL1Iii.ILil(jsonReader.nextBoolean());
                    break;
                case "importance":
                    abstractC0432IL1IiiIL1Iii.I1I(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0432IL1IiiIL1Iii.IL1Iii();
    }

    public static CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil llliI(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.AbstractC0443IL1Iii abstractC0443IL1IiiIL1Iii = CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0440lLi1LL.AbstractC0442ILil.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    abstractC0443IL1IiiIL1Iii.mo6654IL(jsonReader.nextLong());
                    break;
                case "symbol":
                    abstractC0443IL1IiiIL1Iii.mo6655lLi1LL(jsonReader.nextString());
                    break;
                case "pc":
                    abstractC0443IL1IiiIL1Iii.Ilil(jsonReader.nextLong());
                    break;
                case "file":
                    abstractC0443IL1IiiIL1Iii.ILil(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0443IL1IiiIL1Iii.I1I(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0443IL1IiiIL1Iii.IL1Iii();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static CrashlyticsReport.lLi1LL.I1I m15791llL1ii(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.I1I.IL1Iii IL1Iii2 = CrashlyticsReport.lLi1LL.I1I.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "simulator":
                    IL1Iii2.mo6595L11I(jsonReader.nextBoolean());
                    break;
                case "manufacturer":
                    IL1Iii2.Ilil(jsonReader.nextString());
                    break;
                case "ram":
                    IL1Iii2.mo6594IiL(jsonReader.nextLong());
                    break;
                case "arch":
                    IL1Iii2.ILil(jsonReader.nextInt());
                    break;
                case "diskSpace":
                    IL1Iii2.mo6593IL(jsonReader.nextLong());
                    break;
                case "cores":
                    IL1Iii2.I1I(jsonReader.nextInt());
                    break;
                case "model":
                    IL1Iii2.mo6597lLi1LL(jsonReader.nextString());
                    break;
                case "state":
                    IL1Iii2.mo6598il(jsonReader.nextInt());
                    break;
                case "modelClass":
                    IL1Iii2.mo6596iILLL1(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return IL1Iii2.IL1Iii();
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil m15794lL(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.AbstractC0437ILil abstractC0437ILilIL1Iii = CrashlyticsReport.lLi1LL.IL.IL1Iii.ILil.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appExitInfo":
                    abstractC0437ILilIL1Iii.ILil(m15788lIiI(jsonReader));
                    break;
                case "threads":
                    abstractC0437ILilIL1Iii.mo6647lLi1LL(m15777ILl(jsonReader, new IL1Iii() { // from class: 丨L1l.I丨iL
                        @Override // 丨L1l.ILL.IL1Iii
                        public final Object IL1Iii(JsonReader jsonReader2) {
                            return ILL.LL1IL(jsonReader2);
                        }
                    }));
                    break;
                case "signal":
                    abstractC0437ILilIL1Iii.Ilil(m15789lIII(jsonReader));
                    break;
                case "binaries":
                    abstractC0437ILilIL1Iii.I1I(m15777ILl(jsonReader, new IL1Iii() { // from class: 丨L1l.L丨1丨1丨I
                        @Override // 丨L1l.ILL.IL1Iii
                        public final Object IL1Iii(JsonReader jsonReader2) {
                            return ILL.iIlLiL(jsonReader2);
                        }
                    }));
                    break;
                case "exception":
                    abstractC0437ILilIL1Iii.mo6646IL(I11L(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0437ILilIL1Iii.IL1Iii();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static CrashlyticsReport.lLi1LL.IL.AbstractC0444IL m15795l(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.IL.AbstractC0444IL.IL1Iii IL1Iii2 = CrashlyticsReport.lLi1LL.IL.AbstractC0444IL.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("content")) {
                IL1Iii2.ILil(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return IL1Iii2.IL1Iii();
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL m15796(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL.IL1Iii IL1Iii2 = CrashlyticsReport.lLi1LL.AbstractC0446lLi1LL.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildVersion":
                    IL1Iii2.ILil(jsonReader.nextString());
                    break;
                case "jailbroken":
                    IL1Iii2.I1I(jsonReader.nextBoolean());
                    break;
                case "version":
                    IL1Iii2.Ilil(jsonReader.nextString());
                    break;
                case "platform":
                    IL1Iii2.mo6662IL(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return IL1Iii2.IL1Iii();
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static CrashlyticsReport.IL m15797LLlI1(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.IL.IL1Iii IL1Iii2 = CrashlyticsReport.IL.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals(FileUploadManager.i)) {
                if (!strNextName.equals("orgId")) {
                    jsonReader.skipValue();
                } else {
                    IL1Iii2.I1I(jsonReader.nextString());
                }
            } else {
                IL1Iii2.ILil(m15777ILl(jsonReader, new IL1Iii() { // from class: 丨L1l.l丨Li1LL
                    @Override // 丨L1l.ILL.IL1Iii
                    public final Object IL1Iii(JsonReader jsonReader2) {
                        return ILL.m15781L111(jsonReader2);
                    }
                }));
            }
        }
        jsonReader.endObject();
        return IL1Iii2.IL1Iii();
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL m157981(JsonReader jsonReader) throws IOException {
        CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.IL1Iii IL1Iii2 = CrashlyticsReport.lLi1LL.IL.AbstractC0445lLi1LL.IL1Iii();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "parameterKey":
                    IL1Iii2.ILil(jsonReader.nextString());
                    break;
                case "templateVersion":
                    IL1Iii2.Ilil(jsonReader.nextLong());
                    break;
                case "rolloutVariant":
                    IL1Iii2.mo6660IL(m15783L1l(jsonReader));
                    break;
                case "parameterValue":
                    IL1Iii2.I1I(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return IL1Iii2.IL1Iii();
    }
}
