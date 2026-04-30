package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ColorParser;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Pattern f26217I1I = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Pattern f5992IL = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ParsableByteArray f26218IL1Iii = new ParsableByteArray();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final StringBuilder f26219ILil = new StringBuilder();

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m5372ILl(ParsableByteArray parsableByteArray) {
        while (true) {
            for (boolean z = true; parsableByteArray.bytesLeft() > 0 && z; z = false) {
                if (I1I(parsableByteArray) || ILil(parsableByteArray)) {
                    break;
                }
            }
            return;
        }
    }

    public static void Ilil(String str, WebvttCssStyle webvttCssStyle) {
        Matcher matcher = f5992IL.matcher(p016IiL.I1I.Ilil(str));
        if (!matcher.matches()) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 22);
            sb.append("Invalid font-size: '");
            sb.append(str);
            sb.append("'.");
            Log.w("WebvttCssParser", sb.toString());
            return;
        }
        String str2 = (String) Assertions.checkNotNull(matcher.group(2));
        str2.getClass();
        switch (str2) {
            case "%":
                webvttCssStyle.setFontSizeUnit(3);
                break;
            case "em":
                webvttCssStyle.setFontSizeUnit(2);
                break;
            case "px":
                webvttCssStyle.setFontSizeUnit(1);
                break;
            default:
                throw new IllegalStateException();
        }
        webvttCssStyle.setFontSize(Float.parseFloat((String) Assertions.checkNotNull(matcher.group(1))));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m5378lLi1LL(ParsableByteArray parsableByteArray, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int position = parsableByteArray.getPosition();
        int iLimit = parsableByteArray.limit();
        while (position < iLimit && !z) {
            char c = (char) parsableByteArray.getData()[position];
            if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                z = true;
            } else {
                position++;
                sb.append(c);
            }
        }
        parsableByteArray.skipBytes(position - parsableByteArray.getPosition());
        return sb.toString();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m5373IiL(ParsableByteArray parsableByteArray, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int position = parsableByteArray.getPosition();
            String strM5376iILLL1 = m5376iILLL1(parsableByteArray, sb);
            if (strM5376iILLL1 == null) {
                return null;
            }
            if ("}".equals(strM5376iILLL1) || ";".equals(strM5376iILLL1)) {
                parsableByteArray.setPosition(position);
                z = true;
            } else {
                sb2.append(strM5376iILLL1);
            }
        }
        return sb2.toString();
    }

    public final void IL1Iii(WebvttCssStyle webvttCssStyle, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f26217I1I.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                webvttCssStyle.setTargetVoice((String) Assertions.checkNotNull(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrSplit = Util.split(str, "\\.");
        String str2 = strArrSplit[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            webvttCssStyle.setTargetTagName(str2.substring(0, iIndexOf2));
            webvttCssStyle.setTargetId(str2.substring(iIndexOf2 + 1));
        } else {
            webvttCssStyle.setTargetTagName(str2);
        }
        if (strArrSplit.length > 1) {
            webvttCssStyle.setTargetClasses((String[]) Util.nullSafeArrayCopyOfRange(strArrSplit, 1, strArrSplit.length));
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public List m5380IL(ParsableByteArray parsableByteArray) {
        this.f26219ILil.setLength(0);
        int position = parsableByteArray.getPosition();
        m5377lIiI(parsableByteArray);
        this.f26218IL1Iii.reset(parsableByteArray.getData(), parsableByteArray.getPosition());
        this.f26218IL1Iii.setPosition(position);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM5375L11I = m5375L11I(this.f26218IL1Iii, this.f26219ILil);
            if (strM5375L11I == null || !"{".equals(m5376iILLL1(this.f26218IL1Iii, this.f26219ILil))) {
                break;
            }
            WebvttCssStyle webvttCssStyle = new WebvttCssStyle();
            IL1Iii(webvttCssStyle, strM5375L11I);
            String str = null;
            boolean z = false;
            while (!z) {
                int position2 = this.f26218IL1Iii.getPosition();
                String strM5376iILLL1 = m5376iILLL1(this.f26218IL1Iii, this.f26219ILil);
                boolean z2 = strM5376iILLL1 == null || "}".equals(strM5376iILLL1);
                if (!z2) {
                    this.f26218IL1Iii.setPosition(position2);
                    m5379il(this.f26218IL1Iii, webvttCssStyle, this.f26219ILil);
                }
                str = strM5376iILLL1;
                z = z2;
            }
            if ("}".equals(str)) {
                arrayList.add(webvttCssStyle);
            }
        }
        return arrayList;
    }

    public static boolean I1I(ParsableByteArray parsableByteArray) {
        char cILL = ILL(parsableByteArray, parsableByteArray.getPosition());
        if (cILL != '\t' && cILL != '\n' && cILL != '\f' && cILL != '\r' && cILL != ' ') {
            return false;
        }
        parsableByteArray.skipBytes(1);
        return true;
    }

    public static char ILL(ParsableByteArray parsableByteArray, int i) {
        return (char) parsableByteArray.getData()[i];
    }

    public static boolean ILil(ParsableByteArray parsableByteArray) {
        int position = parsableByteArray.getPosition();
        int iLimit = parsableByteArray.limit();
        byte[] data = parsableByteArray.getData();
        if (position + 2 <= iLimit) {
            int i = position + 1;
            if (data[position] == 47) {
                int i2 = position + 2;
                if (data[i] != 42) {
                    return false;
                }
                while (true) {
                    int i3 = i2 + 1;
                    if (i3 < iLimit) {
                        if (((char) data[i2]) == '*' && ((char) data[i3]) == '/') {
                            i2 += 2;
                            iLimit = i2;
                        } else {
                            i2 = i3;
                        }
                    } else {
                        parsableByteArray.skipBytes(iLimit - parsableByteArray.getPosition());
                        return true;
                    }
                }
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static String m5374Ll1(ParsableByteArray parsableByteArray) {
        int position = parsableByteArray.getPosition();
        int iLimit = parsableByteArray.limit();
        boolean z = false;
        while (position < iLimit && !z) {
            int i = position + 1;
            if (((char) parsableByteArray.getData()[position]) == ')') {
                z = true;
            } else {
                z = false;
            }
            position = i;
        }
        return parsableByteArray.readString((position - 1) - parsableByteArray.getPosition()).trim();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m5375L11I(ParsableByteArray parsableByteArray, StringBuilder sb) {
        String strM5374Ll1;
        m5372ILl(parsableByteArray);
        if (parsableByteArray.bytesLeft() < 5 || !"::cue".equals(parsableByteArray.readString(5))) {
            return null;
        }
        int position = parsableByteArray.getPosition();
        String strM5376iILLL1 = m5376iILLL1(parsableByteArray, sb);
        if (strM5376iILLL1 == null) {
            return null;
        }
        if ("{".equals(strM5376iILLL1)) {
            parsableByteArray.setPosition(position);
            return "";
        }
        if ("(".equals(strM5376iILLL1)) {
            strM5374Ll1 = m5374Ll1(parsableByteArray);
        } else {
            strM5374Ll1 = null;
        }
        if (!")".equals(m5376iILLL1(parsableByteArray, sb))) {
            return null;
        }
        return strM5374Ll1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m5376iILLL1(ParsableByteArray parsableByteArray, StringBuilder sb) {
        m5372ILl(parsableByteArray);
        if (parsableByteArray.bytesLeft() == 0) {
            return null;
        }
        String strM5378lLi1LL = m5378lLi1LL(parsableByteArray, sb);
        if (!"".equals(strM5378lLi1LL)) {
            return strM5378lLi1LL;
        }
        char unsignedByte = (char) parsableByteArray.readUnsignedByte();
        StringBuilder sb2 = new StringBuilder(1);
        sb2.append(unsignedByte);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m5377lIiI(ParsableByteArray parsableByteArray) {
        while (!TextUtils.isEmpty(parsableByteArray.readLine())) {
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m5379il(ParsableByteArray parsableByteArray, WebvttCssStyle webvttCssStyle, StringBuilder sb) {
        m5372ILl(parsableByteArray);
        String strM5378lLi1LL = m5378lLi1LL(parsableByteArray, sb);
        if (!"".equals(strM5378lLi1LL) && ":".equals(m5376iILLL1(parsableByteArray, sb))) {
            m5372ILl(parsableByteArray);
            String strM5373IiL = m5373IiL(parsableByteArray, sb);
            if (strM5373IiL != null && !"".equals(strM5373IiL)) {
                int position = parsableByteArray.getPosition();
                String strM5376iILLL1 = m5376iILLL1(parsableByteArray, sb);
                if (!";".equals(strM5376iILLL1)) {
                    if ("}".equals(strM5376iILLL1)) {
                        parsableByteArray.setPosition(position);
                    } else {
                        return;
                    }
                }
                if ("color".equals(strM5378lLi1LL)) {
                    webvttCssStyle.setFontColor(ColorParser.parseCssColor(strM5373IiL));
                    return;
                }
                if ("background-color".equals(strM5378lLi1LL)) {
                    webvttCssStyle.setBackgroundColor(ColorParser.parseCssColor(strM5373IiL));
                    return;
                }
                boolean z = true;
                if ("ruby-position".equals(strM5378lLi1LL)) {
                    if ("over".equals(strM5373IiL)) {
                        webvttCssStyle.setRubyPosition(1);
                        return;
                    } else {
                        if ("under".equals(strM5373IiL)) {
                            webvttCssStyle.setRubyPosition(2);
                            return;
                        }
                        return;
                    }
                }
                if ("text-combine-upright".equals(strM5378lLi1LL)) {
                    if (!TtmlNode.COMBINE_ALL.equals(strM5373IiL) && !strM5373IiL.startsWith("digits")) {
                        z = false;
                    }
                    webvttCssStyle.setCombineUpright(z);
                    return;
                }
                if ("text-decoration".equals(strM5378lLi1LL)) {
                    if ("underline".equals(strM5373IiL)) {
                        webvttCssStyle.setUnderline(true);
                        return;
                    }
                    return;
                }
                if ("font-family".equals(strM5378lLi1LL)) {
                    webvttCssStyle.setFontFamily(strM5373IiL);
                    return;
                }
                if ("font-weight".equals(strM5378lLi1LL)) {
                    if ("bold".equals(strM5373IiL)) {
                        webvttCssStyle.setBold(true);
                    }
                } else if ("font-style".equals(strM5378lLi1LL)) {
                    if ("italic".equals(strM5373IiL)) {
                        webvttCssStyle.setItalic(true);
                    }
                } else if ("font-size".equals(strM5378lLi1LL)) {
                    Ilil(strM5373IiL, webvttCssStyle);
                }
            }
        }
    }
}
