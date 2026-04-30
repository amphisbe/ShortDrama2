package com.blankj.utilcode.util;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: com.blankj.utilcode.util.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class lIiI {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static SimpleDateFormat f24828Ilil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final char[] f24826IL1Iii = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final String f24827ILil = System.getProperty("file.separator");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final String f24825I1I = System.getProperty("line.separator");

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final IL f4427IL = new IL(null);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final ExecutorService f4429lLi1LL = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final SimpleArrayMap f4428iILLL1 = new SimpleArrayMap();

    /* JADX INFO: renamed from: com.blankj.utilcode.util.lIi丨I$I1I */
    public static class I1I implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ File f4430ill;

        public I1I(File file) {
            this.f4430ill = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4430ill.delete()) {
                return;
            }
            Objects.toString(this.f4430ill);
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.lIi丨I$IL1Iii */
    public static class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ String f4431L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f4432ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ IiL f4433;

        public IL1Iii(int i, IiL iiL, String str) {
            this.f4432ill = i;
            this.f4433 = iiL;
            this.f4431L11 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            lIiI.I11li1(this.f4432ill, this.f4433.f24837IL1Iii, this.f4433.f24836I1I + this.f4431L11);
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.lIi丨I$I丨L, reason: invalid class name */
    public static final class IL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f24829I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f24830IL1Iii;

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public boolean f24831ILL;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f24832ILil;

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public int f4434ILl;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public boolean f24833Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public String f4435IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public boolean f4436IiL;

        /* JADX INFO: renamed from: Lil, reason: collision with root package name */
        public int f24834Lil;

        /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
        public int f24835LlLI1;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public boolean f4437Ll1;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public boolean f4438L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public String f4439iILLL1;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public int f4440lIiI;

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public String f4441lIlii;

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public int f4442llL1ii;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f4443lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public boolean f4444il;

        public /* synthetic */ IL(IL1Iii iL1Iii) {
            this();
        }

        public IL() {
            this.f24829I1I = "util";
            this.f4435IL = ".txt";
            this.f24833Ilil = true;
            this.f4443lLi1LL = true;
            this.f4439iILLL1 = "";
            this.f4436IiL = true;
            this.f4438L11I = true;
            this.f4444il = false;
            this.f24831ILL = true;
            this.f4437Ll1 = true;
            this.f4440lIiI = 2;
            this.f4434ILl = 2;
            this.f24834Lil = 1;
            this.f24835LlLI1 = 0;
            this.f4442llL1ii = -1;
            this.f4441lIlii = I11L.m4115il();
            if (!I11L.m4112lIlii() || iIlLiL.IL1Iii().getExternalFilesDir(null) == null) {
                this.f24830IL1Iii = iIlLiL.IL1Iii().getFilesDir() + lIiI.f24827ILil + "log" + lIiI.f24827ILil;
                return;
            }
            this.f24830IL1Iii = iIlLiL.IL1Iii().getExternalFilesDir(null) + lIiI.f24827ILil + "log" + lIiI.f24827ILil;
        }

        public final String ILL() {
            String str = this.f4441lIlii;
            return str == null ? "" : str.replace(":", "_");
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public final int m4145ILl() {
            return this.f24835LlLI1;
        }

        public final boolean Lil() {
            return this.f4443lLi1LL;
        }

        public final boolean LlLI1() {
            return this.f4444il;
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final int m4147Ll1() {
            return this.f4442llL1ii;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final String m4148L11I() {
            return this.f24829I1I;
        }

        public final boolean iIi1() {
            return this.f24833Ilil;
        }

        public final boolean iIlLiL() {
            return this.f4437Ll1;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final String m4149iILLL1() {
            return this.f4435IL;
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public final int m4150lIiI() {
            return this.f24834Lil;
        }

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public final boolean m4151lIlii() {
            return this.f4438L11I;
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public final boolean m4152llL1ii() {
            return this.f24831ILL;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final String m4153lLi1LL() {
            String str = this.f24832ILil;
            return str == null ? this.f24830IL1Iii : str;
        }

        public String toString() {
            return "process: " + ILL() + lIiI.f24825I1I + "switch: " + iIi1() + lIiI.f24825I1I + "console: " + Lil() + lIiI.f24825I1I + "tag: " + m4154il() + lIiI.f24825I1I + "head: " + m4151lIlii() + lIiI.f24825I1I + "file: " + LlLI1() + lIiI.f24825I1I + "dir: " + m4153lLi1LL() + lIiI.f24825I1I + "filePrefix: " + m4148L11I() + lIiI.f24825I1I + "border: " + m4152llL1ii() + lIiI.f24825I1I + "singleTag: " + iIlLiL() + lIiI.f24825I1I + "consoleFilter: " + Ilil() + lIiI.f24825I1I + "fileFilter: " + m4146IiL() + lIiI.f24825I1I + "stackDeep: " + m4150lIiI() + lIiI.f24825I1I + "stackOffset: " + m4145ILl() + lIiI.f24825I1I + "saveDays: " + m4147Ll1() + lIiI.f24825I1I + "formatter: " + lIiI.f4428iILLL1;
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final String m4154il() {
            return I11L.iIi1(this.f4439iILLL1) ? "" : this.f4439iILLL1;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static /* synthetic */ lLi1LL m4144IL(IL il2) {
            il2.getClass();
            return null;
        }

        public final char Ilil() {
            return lIiI.f24826IL1Iii[this.f4440lIiI - 2];
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final char m4146IiL() {
            return lIiI.f24826IL1Iii[this.f4434ILl - 2];
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.lIi丨I$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 {
        public static void I1I(ClipData clipData, StringBuilder sb) {
            ClipData.Item itemAt = clipData.getItemAt(0);
            if (itemAt == null) {
                sb.append("ClipData.Item {}");
                return;
            }
            sb.append("ClipData.Item { ");
            String htmlText = itemAt.getHtmlText();
            if (htmlText != null) {
                sb.append("H:");
                sb.append(htmlText);
                sb.append("}");
                return;
            }
            CharSequence text = itemAt.getText();
            if (text != null) {
                sb.append("T:");
                sb.append(text);
                sb.append("}");
                return;
            }
            Uri uri = itemAt.getUri();
            if (uri != null) {
                sb.append("U:");
                sb.append(uri);
                sb.append("}");
                return;
            }
            Intent intent = itemAt.getIntent();
            if (intent == null) {
                sb.append("NULL");
                sb.append("}");
            } else {
                sb.append("I:");
                sb.append(Ilil(intent));
                sb.append("}");
            }
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static String m4157iILLL1(Object obj) {
            return m4156IiL(obj, -1);
        }

        public static String IL1Iii(Object obj) {
            if (obj instanceof Object[]) {
                return Arrays.deepToString((Object[]) obj);
            }
            if (obj instanceof boolean[]) {
                return Arrays.toString((boolean[]) obj);
            }
            if (obj instanceof byte[]) {
                return Arrays.toString((byte[]) obj);
            }
            if (obj instanceof char[]) {
                return Arrays.toString((char[]) obj);
            }
            if (obj instanceof double[]) {
                return Arrays.toString((double[]) obj);
            }
            if (obj instanceof float[]) {
                return Arrays.toString((float[]) obj);
            }
            if (obj instanceof int[]) {
                return Arrays.toString((int[]) obj);
            }
            if (obj instanceof long[]) {
                return Arrays.toString((long[]) obj);
            }
            if (obj instanceof short[]) {
                return Arrays.toString((short[]) obj);
            }
            throw new IllegalArgumentException("Array has incompatible type: " + obj.getClass());
        }

        public static String Ilil(Intent intent) {
            boolean z;
            StringBuilder sb = new StringBuilder(128);
            sb.append("Intent { ");
            String action = intent.getAction();
            boolean z2 = false;
            boolean z3 = true;
            if (action != null) {
                sb.append("act=");
                sb.append(action);
                z = false;
            } else {
                z = true;
            }
            Set<String> categories = intent.getCategories();
            if (categories != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("cat=[");
                for (String str : categories) {
                    if (!z3) {
                        sb.append(AbstractJsonLexerKt.COMMA);
                    }
                    sb.append(str);
                    z3 = false;
                }
                sb.append("]");
                z = false;
            }
            Uri data = intent.getData();
            if (data != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("dat=");
                sb.append(data);
                z = false;
            }
            String type = intent.getType();
            if (type != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("typ=");
                sb.append(type);
                z = false;
            }
            int flags = intent.getFlags();
            if (flags != 0) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("flg=0x");
                sb.append(Integer.toHexString(flags));
                z = false;
            }
            String str2 = intent.getPackage();
            if (str2 != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("pkg=");
                sb.append(str2);
                z = false;
            }
            ComponentName component = intent.getComponent();
            if (component != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("cmp=");
                sb.append(component.flattenToShortString());
                z = false;
            }
            Rect sourceBounds = intent.getSourceBounds();
            if (sourceBounds != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("bnds=");
                sb.append(sourceBounds.toShortString());
                z = false;
            }
            ClipData clipData = intent.getClipData();
            if (clipData != null) {
                if (!z) {
                    sb.append(' ');
                }
                I1I(clipData, sb);
                z = false;
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("extras={");
                sb.append(ILil(extras));
                sb.append(AbstractJsonLexerKt.END_OBJ);
            } else {
                z2 = z;
            }
            Intent selector = intent.getSelector();
            if (selector != null) {
                if (!z2) {
                    sb.append(' ');
                }
                sb.append("sel={");
                sb.append(selector == intent ? "(this Intent)" : Ilil(selector));
                sb.append("}");
            }
            sb.append(" }");
            return sb.toString();
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static String m4155IL(String str) {
            try {
                StreamSource streamSource = new StreamSource(new StringReader(str));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
                transformerNewTransformer.setOutputProperty("indent", "yes");
                transformerNewTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
                transformerNewTransformer.transform(streamSource, streamResult);
                return streamResult.getWriter().toString().replaceFirst(">", ">" + lIiI.f24825I1I);
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static String m4158lLi1LL(Object obj) {
            if (obj instanceof CharSequence) {
                return I11L.m4114lLi1LL(obj.toString());
            }
            try {
                return I11L.m4111lIiI().I11li1(obj);
            } catch (Throwable unused) {
                return obj.toString();
            }
        }

        public static String ILil(Bundle bundle) {
            String strILil;
            Iterator<String> it = bundle.keySet().iterator();
            if (!it.hasNext()) {
                return "Bundle {}";
            }
            StringBuilder sb = new StringBuilder(128);
            sb.append("Bundle { ");
            while (true) {
                String next = it.next();
                Object obj = bundle.get(next);
                sb.append(next);
                sb.append('=');
                if (obj instanceof Bundle) {
                    if (obj == bundle) {
                        strILil = "(this Bundle)";
                    } else {
                        strILil = ILil((Bundle) obj);
                    }
                    sb.append(strILil);
                } else {
                    sb.append(lIiI.m4135lIiI(obj));
                }
                if (!it.hasNext()) {
                    sb.append(" }");
                    return sb.toString();
                }
                sb.append(AbstractJsonLexerKt.COMMA);
                sb.append(' ');
            }
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public static String m4156IiL(Object obj, int i) {
            if (obj.getClass().isArray()) {
                return IL1Iii(obj);
            }
            if (obj instanceof Throwable) {
                return I11L.m4108Ll1((Throwable) obj);
            }
            if (obj instanceof Bundle) {
                return ILil((Bundle) obj);
            }
            if (obj instanceof Intent) {
                return Ilil((Intent) obj);
            }
            if (i == 32) {
                return m4158lLi1LL(obj);
            }
            if (i == 48) {
                return m4155IL(obj.toString());
            }
            return obj.toString();
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.lIi丨I$l丨Li1LL, reason: invalid class name */
    public interface lLi1LL {
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static IiL m4130L111(String str) {
        String strSubstring;
        String strM4154il;
        char c = 2;
        IL il2 = f4427IL;
        if (il2.f4436IiL || il2.m4151lIlii()) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int iM4145ILl = il2.m4145ILl() + 3;
            if (iM4145ILl >= stackTrace.length) {
                String strLil = Lil(stackTrace[3]);
                if (il2.f4436IiL && I11L.iIi1(str)) {
                    int iIndexOf = strLil.indexOf(46);
                    if (iIndexOf != -1) {
                        strLil = strLil.substring(0, iIndexOf);
                    }
                } else {
                    strLil = str;
                }
                return new IiL(strLil, null, ": ");
            }
            StackTraceElement stackTraceElement = stackTrace[iM4145ILl];
            String strLil2 = Lil(stackTraceElement);
            if (il2.f4436IiL && I11L.iIi1(str)) {
                int iIndexOf2 = strLil2.indexOf(46);
                strSubstring = iIndexOf2 == -1 ? strLil2 : strLil2.substring(0, iIndexOf2);
            } else {
                strSubstring = str;
            }
            if (il2.m4151lIlii()) {
                String name = Thread.currentThread().getName();
                String string = new Formatter().format("%s, %s.%s(%s:%d)", name, stackTraceElement.getClassName(), stackTraceElement.getMethodName(), strLil2, Integer.valueOf(stackTraceElement.getLineNumber())).toString();
                String str2 = " [" + string + "]: ";
                if (il2.m4150lIiI() <= 1) {
                    return new IiL(strSubstring, new String[]{string}, str2);
                }
                int iMin = Math.min(il2.m4150lIiI(), stackTrace.length - iM4145ILl);
                String[] strArr = new String[iMin];
                strArr[0] = string;
                int length = name.length() + 2;
                String string2 = new Formatter().format("%" + length + CmcdData.STREAMING_FORMAT_SS, "").toString();
                int i = 1;
                while (i < iMin) {
                    StackTraceElement stackTraceElement2 = stackTrace[i + iM4145ILl];
                    Formatter formatter = new Formatter();
                    String className = stackTraceElement2.getClassName();
                    String methodName = stackTraceElement2.getMethodName();
                    String strLil3 = Lil(stackTraceElement2);
                    Integer numValueOf = Integer.valueOf(stackTraceElement2.getLineNumber());
                    char c2 = c;
                    Object[] objArr = new Object[5];
                    objArr[0] = string2;
                    objArr[1] = className;
                    objArr[c2] = methodName;
                    objArr[3] = strLil3;
                    objArr[4] = numValueOf;
                    strArr[i] = formatter.format("%s%s.%s(%s:%d)", objArr).toString();
                    i++;
                    c = c2;
                }
                return new IiL(strSubstring, strArr, str2);
            }
            strM4154il = strSubstring;
        } else {
            strM4154il = il2.m4154il();
        }
        return new IiL(strM4154il, null, ": ");
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.lIi丨I$ILil */
    public static class ILil implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return lIiI.m4137lIlii(str);
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.lIi丨I$I丨iL, reason: invalid class name */
    public static final class IiL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f24836I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f24837IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String[] f24838ILil;

        public IiL(String str, String[] strArr, String str2) {
            this.f24837IL1Iii = str;
            this.f24838ILil = strArr;
            this.f24836I1I = str2;
        }
    }

    public static void I11L(String str, String str2) {
        m4138llL1ii(str, "************* Log Head ****************\nDate of Log        : " + str2 + "\nDevice Manufacturer: " + Build.MANUFACTURER + "\nDevice Model       : " + Build.MODEL + "\nAndroid Version    : " + Build.VERSION.RELEASE + "\nAndroid SDK        : " + Build.VERSION.SDK_INT + "\nApp VersionName    : " + I11L.m4107IiL() + "\nApp VersionCode    : " + I11L.m4110iILLL1() + "\n************* Log Head ****************\n\n");
    }

    public static String ILL(String str) {
        Matcher matcher = Pattern.compile("[0-9]{4}_[0-9]{2}_[0-9]{2}").matcher(str);
        return matcher.find() ? matcher.group() : "";
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m4129IiL(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!I11L.ILil(file.getParentFile())) {
            return false;
        }
        try {
            m4132L11I(str, str2);
            boolean zCreateNewFile = file.createNewFile();
            if (!zCreateNewFile) {
                return zCreateNewFile;
            }
            I11L(str, str2);
            return zCreateNewFile;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static String LL1IL(int i, String str, String[] strArr, String str2) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        if (f4427IL.m4152llL1ii()) {
            sb.append(" ");
            String str3 = f24825I1I;
            sb.append(str3);
            sb.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            sb.append(str3);
            if (strArr != null) {
                for (String str4 : strArr) {
                    sb.append("│ ");
                    sb.append(str4);
                    sb.append(f24825I1I);
                }
                sb.append("├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                sb.append(f24825I1I);
            }
            String[] strArrSplit = str2.split(f24825I1I);
            int length = strArrSplit.length;
            while (i2 < length) {
                String str5 = strArrSplit[i2];
                sb.append("│ ");
                sb.append(str5);
                sb.append(f24825I1I);
                i2++;
            }
            sb.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        } else {
            if (strArr != null) {
                sb.append(" ");
                sb.append(f24825I1I);
                int length2 = strArr.length;
                while (i2 < length2) {
                    sb.append(strArr[i2]);
                    sb.append(f24825I1I);
                    i2++;
                }
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    public static SimpleDateFormat LlLI1() {
        if (f24828Ilil == null) {
            f24828Ilil = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss.SSS ", Locale.getDefault());
        }
        return f24828Ilil;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static String m4131Ll1(int i, Object obj) {
        return obj == null ? AbstractJsonLexerKt.NULL : i == 32 ? iILLL1.m4156IiL(obj, 32) : i == 48 ? iILLL1.m4156IiL(obj, 48) : m4135lIiI(obj);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m4132L11I(String str, String str2) {
        File[] fileArrListFiles;
        IL il2 = f4427IL;
        if (il2.m4147Ll1() > 0 && (fileArrListFiles = new File(str).getParentFile().listFiles(new ILil())) != null && fileArrListFiles.length > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd", Locale.getDefault());
            try {
                long time = simpleDateFormat.parse(str2).getTime() - (((long) il2.m4147Ll1()) * 86400000);
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    name.getClass();
                    if (simpleDateFormat.parse(ILL(name)).getTime() <= time) {
                        f4429lLi1LL.execute(new I1I(file));
                    }
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static void m4133LlLLL(int i, String str, String str2) {
        if (!f4427IL.m4152llL1ii()) {
            Log.println(i, str, str2);
            return;
        }
        for (String str3 : str2.split(f24825I1I)) {
            Log.println(i, str, "│ " + str3);
        }
    }

    public static void iIi1(int i, String str, Object... objArr) {
        IL il2 = f4427IL;
        if (il2.iIi1()) {
            int i2 = i & 15;
            int i3 = i & 240;
            if (il2.Lil() || il2.LlLI1() || i3 == 16) {
                if (i2 >= il2.f4440lIiI || i2 >= il2.f4434ILl) {
                    IiL iiLM4130L111 = m4130L111(str);
                    String strM4136lIII = m4136lIII(i3, objArr);
                    if (il2.Lil() && i3 != 16 && i2 >= il2.f4440lIiI) {
                        iIlLiL(i2, iiLM4130L111.f24837IL1Iii, iiLM4130L111.f24838ILil, strM4136lIII);
                    }
                    if ((il2.LlLI1() || i3 == 16) && i2 >= il2.f4434ILl) {
                        f4429lLi1LL.execute(new IL1Iii(i2, iiLM4130L111, strM4136lIII));
                    }
                }
            }
        }
    }

    public static void iIlLiL(int i, String str, String[] strArr, String str2) {
        if (f4427IL.iIlLiL()) {
            m41431(i, str, LL1IL(i, str, strArr, str2));
            return;
        }
        m4141lL(i, str, true);
        llliI(i, str, strArr);
        m4142l(i, str, str2);
        m4141lL(i, str, false);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static String m4135lIiI(Object obj) {
        if (obj == null) {
            return AbstractJsonLexerKt.NULL;
        }
        SimpleArrayMap simpleArrayMap = f4428iILLL1;
        if (!simpleArrayMap.isEmpty()) {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(simpleArrayMap.get(m4127ILl(obj)));
        }
        return iILLL1.m4157iILLL1(obj);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static String m4136lIII(int i, Object... objArr) {
        String string;
        if (objArr != null) {
            if (objArr.length == 1) {
                string = m4131Ll1(i, objArr[0]);
            } else {
                StringBuilder sb = new StringBuilder();
                int length = objArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    Object obj = objArr[i2];
                    sb.append("args");
                    sb.append("[");
                    sb.append(i2);
                    sb.append("]");
                    sb.append(" = ");
                    sb.append(m4135lIiI(obj));
                    sb.append(f24825I1I);
                }
                string = sb.toString();
            }
        } else {
            string = AbstractJsonLexerKt.NULL;
        }
        return string.length() == 0 ? "log nothing" : string;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static boolean m4137lIlii(String str) {
        return str.matches("^" + f4427IL.m4148L11I() + "_[0-9]{4}_[0-9]{2}_[0-9]{2}_.*$");
    }

    public static void llliI(int i, String str, String[] strArr) {
        if (strArr != null) {
            for (String str2 : strArr) {
                if (f4427IL.m4152llL1ii()) {
                    str2 = "│ " + str2;
                }
                Log.println(i, str, str2);
            }
            if (f4427IL.m4152llL1ii()) {
                Log.println(i, str, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
            }
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static void m4138llL1ii(String str, String str2) {
        IL.m4144IL(f4427IL);
        I11L.m4117l(str, str2, true);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m4140il(Object... objArr) {
        iIi1(6, f4427IL.m4154il(), objArr);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static void m4141lL(int i, String str, boolean z) {
        if (f4427IL.m4152llL1ii()) {
            Log.println(i, str, z ? "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────" : "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        }
    }

    public static void I11li1(int i, String str, String str2) {
        String str3 = LlLI1().format(new Date());
        String strSubstring = str3.substring(0, 10);
        String strSubstring2 = str3.substring(11);
        StringBuilder sb = new StringBuilder();
        IL il2 = f4427IL;
        sb.append(il2.m4153lLi1LL());
        sb.append(il2.m4148L11I());
        sb.append("_");
        sb.append(strSubstring);
        sb.append("_");
        sb.append(il2.ILL());
        sb.append(il2.m4149iILLL1());
        String string = sb.toString();
        if (!m4129IiL(string, strSubstring)) {
            return;
        }
        m4138llL1ii(string, strSubstring2 + f24826IL1Iii[i - 2] + "/" + str + str2 + f24825I1I);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static Class m4127ILl(Object obj) {
        String string;
        Class<?> cls = obj.getClass();
        if (cls.isAnonymousClass() || cls.isSynthetic()) {
            Type[] genericInterfaces = cls.getGenericInterfaces();
            if (genericInterfaces.length == 1) {
                Type rawType = genericInterfaces[0];
                while (rawType instanceof ParameterizedType) {
                    rawType = ((ParameterizedType) rawType).getRawType();
                }
                string = rawType.toString();
            } else {
                Type genericSuperclass = cls.getGenericSuperclass();
                while (genericSuperclass instanceof ParameterizedType) {
                    genericSuperclass = ((ParameterizedType) genericSuperclass).getRawType();
                }
                string = genericSuperclass.toString();
            }
            if (string.startsWith("class ")) {
                string = string.substring(6);
            } else if (string.startsWith("interface ")) {
                string = string.substring(10);
            }
            try {
                return Class.forName(string);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        return cls;
    }

    public static String Lil(StackTraceElement stackTraceElement) {
        String fileName = stackTraceElement.getFileName();
        if (fileName != null) {
            return fileName;
        }
        String className = stackTraceElement.getClassName();
        String[] strArrSplit = className.split("\\.");
        if (strArrSplit.length > 0) {
            className = strArrSplit[strArrSplit.length - 1];
        }
        int iIndexOf = className.indexOf(36);
        if (iIndexOf != -1) {
            className = className.substring(0, iIndexOf);
        }
        return className + ".java";
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static void m4142l(int i, String str, String str2) {
        int length = str2.length();
        int i2 = length / 1100;
        if (i2 > 0) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = i4 + 1100;
                m4133LlLLL(i, str, str2.substring(i4, i5));
                i3++;
                i4 = i5;
            }
            if (i4 != length) {
                m4133LlLLL(i, str, str2.substring(i4, length));
                return;
            }
            return;
        }
        m4133LlLLL(i, str, str2);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static void m41431(int i, String str, String str2) {
        int i2;
        int length = str2.length();
        IL il2 = f4427IL;
        int i3 = 1100;
        if (il2.m4152llL1ii()) {
            i2 = (length - 113) / 1100;
        } else {
            i2 = length / 1100;
        }
        if (i2 > 0) {
            int i4 = 1;
            if (il2.m4152llL1ii()) {
                Log.println(i, str, str2.substring(0, 1100) + f24825I1I + "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                while (i4 < i2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(" ");
                    String str3 = f24825I1I;
                    sb.append(str3);
                    sb.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    sb.append(str3);
                    sb.append("│ ");
                    int i5 = i3 + 1100;
                    sb.append(str2.substring(i3, i5));
                    sb.append(str3);
                    sb.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    Log.println(i, str, sb.toString());
                    i4++;
                    i3 = i5;
                }
                if (i3 != length - 113) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(" ");
                    String str4 = f24825I1I;
                    sb2.append(str4);
                    sb2.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    sb2.append(str4);
                    sb2.append("│ ");
                    sb2.append(str2.substring(i3, length));
                    Log.println(i, str, sb2.toString());
                    return;
                }
                return;
            }
            Log.println(i, str, str2.substring(0, 1100));
            while (i4 < i2) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(" ");
                sb3.append(f24825I1I);
                int i6 = i3 + 1100;
                sb3.append(str2.substring(i3, i6));
                Log.println(i, str, sb3.toString());
                i4++;
                i3 = i6;
            }
            if (i3 != length) {
                Log.println(i, str, " " + f24825I1I + str2.substring(i3, length));
                return;
            }
            return;
        }
        Log.println(i, str, str2);
    }
}
