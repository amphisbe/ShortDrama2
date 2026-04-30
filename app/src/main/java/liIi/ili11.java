package liIi;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.Objects;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: liIi.ili丨11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class ili11 {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Pattern f17089IL = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f31260I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f31261IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f31262ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m13136IL(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2);
            str = str.substring(8);
        }
        if (str == null || !f17089IL.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static ili11 m13137iILLL1(String str) {
        return new ili11("U", str);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static ili11 m13138lLi1LL(String str) {
        return new ili11(ExifInterface.LATITUDE_SOUTH, str);
    }

    public String I1I() {
        return this.f31261IL1Iii;
    }

    public String ILil() {
        return this.f31262ILil;
    }

    public String Ilil() {
        return this.f31260I1I;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ili11)) {
            return false;
        }
        ili11 ili11Var = (ili11) obj;
        return this.f31261IL1Iii.equals(ili11Var.f31261IL1Iii) && this.f31262ILil.equals(ili11Var.f31262ILil);
    }

    public int hashCode() {
        return Objects.hashCode(this.f31262ILil, this.f31261IL1Iii);
    }

    public ili11(String str, String str2) {
        this.f31261IL1Iii = m13136IL(str2, str);
        this.f31262ILil = str;
        this.f31260I1I = str + "!" + str2;
    }

    public static ili11 IL1Iii(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new ili11(strArrSplit[0], strArrSplit[1]);
    }
}
