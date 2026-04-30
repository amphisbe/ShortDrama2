package p237i11i;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: 丨i1丨1i.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f33521I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f33522IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f33523ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Pattern f19773IL = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final Pattern f33520Ilil = Pattern.compile("GET /(.*) HTTP");

    public static IL I1I(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (TextUtils.isEmpty(line)) {
                return new IL(sb.toString());
            }
            sb.append(line);
            sb.append('\n');
        }
    }

    public final long IL1Iii(String str) {
        Matcher matcher = f19773IL.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }

    public final String ILil(String str) {
        Matcher matcher = f33520Ilil.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    public String toString() {
        return "GetRequest{rangeOffset=" + this.f33523ILil + ", partial=" + this.f33521I1I + ", uri='" + this.f33522IL1Iii + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public IL(String str) {
        boolean z;
        lIiI.m16359IL(str);
        long jIL1Iii = IL1Iii(str);
        this.f33523ILil = Math.max(0L, jIL1Iii);
        if (jIL1Iii >= 0) {
            z = true;
        } else {
            z = false;
        }
        this.f33521I1I = z;
        this.f33522IL1Iii = ILil(str);
    }
}
