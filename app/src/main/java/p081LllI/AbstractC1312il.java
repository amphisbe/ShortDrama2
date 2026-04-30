package p081LllI;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: L丨llI.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class AbstractC1312il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static Map f23512I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static Pattern f23513IL1Iii = Pattern.compile("(&[a-z]*;|&#x?([a-f]|[A-F]|[0-9])*;|[\\s\n]+)");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static Pattern f23514ILil = Pattern.compile("(&[a-z]*;|&#x?([a-f]|[A-F]|[0-9])*;)");

    public static String IL1Iii(Matcher matcher, Map map) {
        Integer numValueOf;
        String strTrim = matcher.group(0).trim();
        String str = (String) map.get(strTrim);
        if (str != null) {
            return str;
        }
        if (strTrim.startsWith("&#")) {
            try {
                if (strTrim.startsWith("&#x")) {
                    numValueOf = Integer.decode("0x" + strTrim.substring(3, strTrim.length() - 1));
                } else {
                    numValueOf = Integer.valueOf(Integer.parseInt(strTrim.substring(2, strTrim.length() - 1)));
                }
                return "" + ((char) numValueOf.intValue());
            } catch (NumberFormatException unused) {
            }
        }
        return "";
    }

    static {
        HashMap map = new HashMap();
        f23512I1I = map;
        map.put("&nbsp;", " ");
        f23512I1I.put("&amp;", "&");
        f23512I1I.put("&quot;", "\"");
        f23512I1I.put("&cent;", "¢");
        f23512I1I.put("&lt;", "<");
        f23512I1I.put("&gt;", ">");
        f23512I1I.put("&sect;", "§");
        f23512I1I.put("&ldquo;", "“");
        f23512I1I.put("&rdquo;", "”");
        f23512I1I.put("&lsquo;", "‘");
        f23512I1I.put("&rsquo;", "’");
        f23512I1I.put("&ndash;", "–");
        f23512I1I.put("&mdash;", "—");
        f23512I1I.put("&horbar;", "―");
        f23512I1I.put("&apos;", "'");
        f23512I1I.put("&iexcl;", "¡");
        f23512I1I.put("&pound;", "£");
        f23512I1I.put("&curren;", "¤");
        f23512I1I.put("&yen;", "¥");
        f23512I1I.put("&brvbar;", "¦");
        f23512I1I.put("&uml;", "¨");
        f23512I1I.put("&copy;", "©");
        f23512I1I.put("&ordf;", "ª");
        f23512I1I.put("&laquo;", "«");
        f23512I1I.put("&not;", "¬");
        f23512I1I.put("&reg;", "®");
        f23512I1I.put("&macr;", "¯");
        f23512I1I.put("&deg;", "°");
        f23512I1I.put("&plusmn;", "±");
        f23512I1I.put("&sup2;", "²");
        f23512I1I.put("&sup3;", "³");
        f23512I1I.put("&acute;", "´");
        f23512I1I.put("&micro;", "µ");
        f23512I1I.put("&para;", "¶");
        f23512I1I.put("&middot;", "·");
        f23512I1I.put("&cedil;", "¸");
        f23512I1I.put("&sup1;", "¹");
        f23512I1I.put("&ordm;", "º");
        f23512I1I.put("&raquo;", "»");
        f23512I1I.put("&frac14;", "¼");
        f23512I1I.put("&frac12;", "½");
        f23512I1I.put("&frac34;", "¾");
        f23512I1I.put("&iquest;", "¿");
        f23512I1I.put("&times;", "×");
        f23512I1I.put("&divide;", "÷");
        f23512I1I.put("&Agrave;", "À");
        f23512I1I.put("&Aacute;", "Á");
        f23512I1I.put("&Acirc;", "Â");
        f23512I1I.put("&Atilde;", "Ã");
        f23512I1I.put("&Auml;", "Ä");
        f23512I1I.put("&Aring;", "Å");
        f23512I1I.put("&AElig;", "Æ");
        f23512I1I.put("&Ccedil;", "Ç");
        f23512I1I.put("&Egrave;", "È");
        f23512I1I.put("&Eacute;", "É");
        f23512I1I.put("&Ecirc;", "Ê");
        f23512I1I.put("&Euml;", "Ë");
        f23512I1I.put("&Igrave;", "Ì");
        f23512I1I.put("&Iacute;", "Í");
        f23512I1I.put("&Icirc;", "Î");
        f23512I1I.put("&Iuml;", "Ï");
        f23512I1I.put("&ETH;", "Ð");
        f23512I1I.put("&Ntilde;", "Ñ");
        f23512I1I.put("&Ograve;", "Ò");
        f23512I1I.put("&Oacute;", "Ó");
        f23512I1I.put("&Ocirc;", "Ô");
        f23512I1I.put("&Otilde;", "Õ");
        f23512I1I.put("&Ouml;", "Ö");
        f23512I1I.put("&Oslash;", "Ø");
        f23512I1I.put("&Ugrave;", "Ù");
        f23512I1I.put("&Uacute;", "Ú");
        f23512I1I.put("&Ucirc;", "Û");
        f23512I1I.put("&Uuml;", "Ü");
        f23512I1I.put("&Yacute;", "Ý");
        f23512I1I.put("&THORN;", "Þ");
        f23512I1I.put("&szlig;", "ß");
        f23512I1I.put("&agrave;", "à");
        f23512I1I.put("&aacute;", "á");
        f23512I1I.put("&acirc;", "â");
        f23512I1I.put("&atilde;", "ã");
        f23512I1I.put("&auml;", "ä");
        f23512I1I.put("&aring;", "å");
        f23512I1I.put("&aelig;", "æ");
        f23512I1I.put("&ccedil;", "ç");
        f23512I1I.put("&egrave;", "è");
        f23512I1I.put("&eacute;", "é");
        f23512I1I.put("&ecirc;", "ê");
        f23512I1I.put("&euml;", "ë");
        f23512I1I.put("&igrave;", "ì");
        f23512I1I.put("&iacute;", "í");
        f23512I1I.put("&icirc;", "î");
        f23512I1I.put("&iuml;", "ï");
        f23512I1I.put("&eth;", "ð");
        f23512I1I.put("&ntilde;", "ñ");
        f23512I1I.put("&ograve;", "ò");
        f23512I1I.put("&oacute;", "ó");
        f23512I1I.put("&ocirc;", "ô");
        f23512I1I.put("&otilde;", "õ");
        f23512I1I.put("&ouml;", "ö");
        f23512I1I.put("&oslash;", "ø");
        f23512I1I.put("&ugrave;", "ù");
        f23512I1I.put("&uacute;", "ú");
        f23512I1I.put("&ucirc;", "û");
        f23512I1I.put("&uuml;", "ü");
        f23512I1I.put("&yacute;", "ý");
        f23512I1I.put("&thorn;", "þ");
        f23512I1I.put("&yuml;", "ÿ");
    }

    public static String ILil(String str, boolean z) {
        Matcher matcher;
        StringBuffer stringBuffer = new StringBuffer();
        HashMap map = new HashMap(f23512I1I);
        if (z) {
            matcher = f23514ILil.matcher(str);
        } else {
            matcher = f23513IL1Iii.matcher(str);
            map.put("", " ");
            map.put(IOUtils.LINE_SEPARATOR_UNIX, " ");
        }
        while (matcher.find()) {
            try {
                matcher.appendReplacement(stringBuffer, IL1Iii(matcher, map));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }
}
