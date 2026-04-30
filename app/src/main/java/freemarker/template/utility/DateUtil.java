package freemarker.template.utility;

import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.oo.o;
import java.text.ParseException;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class DateUtil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final TimeZone f29818IL1Iii = TimeZone.getTimeZone("UTC");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Pattern f29820ILil = Pattern.compile("(-?[0-9]+)-([0-9]{2})-([0-9]{2})(Z|(?:[-+][0-9]{2}:[0-9]{2}))?");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Pattern f29817I1I = Pattern.compile("(-?[0-9]{4,}?)([0-9]{2})([0-9]{2})");

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Pattern f15116IL = Pattern.compile("(-?[0-9]{4,})-([0-9]{2})-([0-9]{2})");

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final Pattern f29821Ilil = Pattern.compile("([0-9]{2}):([0-9]{2}):([0-9]{2})(?:\\.([0-9]+))?(Z|(?:[-+][0-9]{2}:[0-9]{2}))?");

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Pattern f15120lLi1LL = Pattern.compile("([0-9]{2})(?:([0-9]{2})(?:([0-9]{2})(?:[\\.,]([0-9]+))?)?)?(Z|(?:[-+][0-9]{2}(?:[0-9]{2})?))?");

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final Pattern f15119iILLL1 = Pattern.compile("([0-9]{2})(?::([0-9]{2})(?::([0-9]{2})(?:[\\.,]([0-9]+))?)?)?(Z|(?:[-+][0-9]{2}(?::[0-9]{2})?))?");

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final Pattern f15117IiL = Pattern.compile("(-?[0-9]+)-([0-9]{2})-([0-9]{2})T([0-9]{2}):([0-9]{2}):([0-9]{2})(?:\\.([0-9]+))?(Z|(?:[-+][0-9]{2}:[0-9]{2}))?");

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final Pattern f15118L11I = Pattern.compile("(-?[0-9]{4,}?)([0-9]{2})([0-9]{2})T([0-9]{2})(?:([0-9]{2})(?:([0-9]{2})(?:[\\.,]([0-9]+))?)?)?(Z|(?:[-+][0-9]{2}(?:[0-9]{2})?))?");

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final Pattern f15121il = Pattern.compile("(-?[0-9]{4,})-([0-9]{2})-([0-9]{2})T([0-9]{2})(?::([0-9]{2})(?::([0-9]{2})(?:[\\.,]([0-9]+))?)?)?(Z|(?:[-+][0-9]{2}(?::[0-9]{2})?))?");

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final Pattern f29819ILL = Pattern.compile("Z|(?:[-+][0-9]{2}:[0-9]{2})");

    public static final class DateParseException extends ParseException {
        public DateParseException(String str) {
            super(str, 0);
        }
    }

    public static final class I1I implements IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public GregorianCalendar f29822IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public TimeZone f29823ILil;

        @Override // freemarker.template.utility.DateUtil.IL1Iii
        public Date IL1Iii(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, TimeZone timeZone) {
            GregorianCalendar gregorianCalendar = this.f29822IL1Iii;
            if (gregorianCalendar == null) {
                GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone, Locale.US);
                this.f29822IL1Iii = gregorianCalendar2;
                gregorianCalendar2.setLenient(false);
                this.f29822IL1Iii.setGregorianChange(new Date(Long.MIN_VALUE));
            } else if (this.f29823ILil != timeZone) {
                gregorianCalendar.setTimeZone(timeZone);
                this.f29823ILil = timeZone;
            }
            this.f29822IL1Iii.set(0, i);
            this.f29822IL1Iii.set(1, i2);
            this.f29822IL1Iii.set(2, i3);
            this.f29822IL1Iii.set(5, i4);
            this.f29822IL1Iii.set(11, i5);
            this.f29822IL1Iii.set(12, i6);
            this.f29822IL1Iii.set(13, i7);
            this.f29822IL1Iii.set(14, i8);
            if (z) {
                this.f29822IL1Iii.add(5, 1);
            }
            return this.f29822IL1Iii.getTime();
        }
    }

    public interface IL1Iii {
        Date IL1Iii(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, TimeZone timeZone);
    }

    public interface ILil {
        GregorianCalendar IL1Iii(TimeZone timeZone, Date date);
    }

    /* JADX INFO: renamed from: freemarker.template.utility.DateUtil$I丨L, reason: invalid class name */
    public static final class IL implements ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public GregorianCalendar f29824IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public TimeZone f29825ILil;

        @Override // freemarker.template.utility.DateUtil.ILil
        public GregorianCalendar IL1Iii(TimeZone timeZone, Date date) {
            GregorianCalendar gregorianCalendar = this.f29824IL1Iii;
            if (gregorianCalendar == null) {
                GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone, Locale.US);
                this.f29824IL1Iii = gregorianCalendar2;
                gregorianCalendar2.setGregorianChange(new Date(Long.MIN_VALUE));
            } else if (this.f29825ILil != timeZone) {
                gregorianCalendar.setTimeZone(timeZone);
                this.f29825ILil = timeZone;
            }
            this.f29824IL1Iii.setTime(date);
            return this.f29824IL1Iii;
        }
    }

    public static String ILil(Date date, boolean z, boolean z2, boolean z3, int i, TimeZone timeZone, ILil iLil) {
        return I1I(date, z, z2, z3, i, timeZone, false, iLil);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m9960IL(Date date, boolean z, boolean z2, boolean z3, int i, TimeZone timeZone, ILil iLil) {
        return I1I(date, z, z2, z3, i, timeZone, true, iLil);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m9964iILLL1(String str) throws DateParseException {
        if (str == null) {
            return 0;
        }
        if (str.length() > 3) {
            str = str.substring(0, 3);
        }
        int iM9968lLi1LL = m9968lLi1LL(str, "partial-seconds", 0, Integer.MAX_VALUE);
        return str.length() == 1 ? iM9968lLi1LL * 100 : str.length() == 2 ? iM9968lLi1LL * 10 : iM9968lLi1LL;
    }

    public static String I1I(Date date, boolean z, boolean z2, boolean z3, int i, TimeZone timeZone, boolean z4, ILil iLil) {
        int i2;
        int iIL1Iii;
        int i3;
        if (!z4 && !z2 && z3) {
            throw new IllegalArgumentException("ISO 8601:2004 doesn't specify any formats where the offset is shown but the time isn't.");
        }
        TimeZone timeZone2 = timeZone == null ? f29818IL1Iii : timeZone;
        GregorianCalendar gregorianCalendarIL1Iii = iLil.IL1Iii(timeZone2, date);
        if (z2) {
            i2 = !z ? 18 : 29;
        } else {
            i2 = (z4 ? 6 : 0) + 10;
        }
        char[] cArr = new char[i2];
        boolean z5 = true;
        if (z) {
            int i4 = gregorianCalendarIL1Iii.get(1);
            if (i4 > 0 && gregorianCalendarIL1Iii.get(0) == 0) {
                i4 = (-i4) + (!z4 ? 1 : 0);
            }
            int i5 = 4;
            if (i4 < 0 || i4 >= 9999) {
                String strValueOf = String.valueOf(i4);
                char[] cArr2 = new char[(i2 - 4) + strValueOf.length()];
                int i6 = 0;
                i5 = 0;
                while (i6 < strValueOf.length()) {
                    cArr2[i5] = strValueOf.charAt(i6);
                    i6++;
                    i5++;
                }
                cArr = cArr2;
            } else {
                cArr[0] = (char) ((i4 / 1000) + 48);
                cArr[1] = (char) (((i4 % 1000) / 100) + 48);
                cArr[2] = (char) (((i4 % 100) / 10) + 48);
                cArr[3] = (char) ((i4 % 10) + 48);
            }
            cArr[i5] = '-';
            int iIL1Iii2 = IL1Iii(cArr, i5 + 1, gregorianCalendarIL1Iii.get(2) + 1);
            cArr[iIL1Iii2] = '-';
            iIL1Iii = IL1Iii(cArr, iIL1Iii2 + 1, gregorianCalendarIL1Iii.get(5));
            if (z2) {
                cArr[iIL1Iii] = 'T';
                iIL1Iii++;
            }
        } else {
            iIL1Iii = 0;
        }
        if (z2) {
            iIL1Iii = IL1Iii(cArr, iIL1Iii, gregorianCalendarIL1Iii.get(11));
            if (i >= 5) {
                cArr[iIL1Iii] = AbstractJsonLexerKt.COLON;
                iIL1Iii = IL1Iii(cArr, iIL1Iii + 1, gregorianCalendarIL1Iii.get(12));
                if (i >= 6) {
                    cArr[iIL1Iii] = AbstractJsonLexerKt.COLON;
                    iIL1Iii = IL1Iii(cArr, iIL1Iii + 1, gregorianCalendarIL1Iii.get(13));
                    if (i >= 7) {
                        int i7 = gregorianCalendarIL1Iii.get(14);
                        int i8 = i != 8 ? 0 : 3;
                        if (i7 != 0 || i8 != 0) {
                            if (i7 > 999) {
                                throw new RuntimeException("Calendar.MILLISECOND > 999");
                            }
                            int i9 = iIL1Iii + 1;
                            cArr[iIL1Iii] = FilenameUtils.EXTENSION_SEPARATOR;
                            while (true) {
                                iIL1Iii = i9 + 1;
                                cArr[i9] = (char) ((i7 / 100) + 48);
                                i8--;
                                i7 = (i7 % 100) * 10;
                                if (i7 == 0 && i8 <= 0) {
                                    break;
                                }
                                i9 = iIL1Iii;
                            }
                        }
                    }
                }
            }
        }
        if (z3) {
            if (timeZone2 == f29818IL1Iii) {
                i3 = iIL1Iii + 1;
                cArr[iIL1Iii] = 'Z';
            } else {
                int offset = timeZone2.getOffset(date.getTime());
                if (offset < 0) {
                    offset = -offset;
                    z5 = false;
                }
                int i10 = offset / 1000;
                int i11 = i10 % 60;
                int i12 = i10 / 60;
                int i13 = i12 % 60;
                int i14 = i12 / 60;
                if (i11 == 0 && i13 == 0 && i14 == 0) {
                    i3 = iIL1Iii + 1;
                    cArr[iIL1Iii] = 'Z';
                } else {
                    int i15 = iIL1Iii + 1;
                    cArr[iIL1Iii] = z5 ? '+' : '-';
                    int iIL1Iii3 = IL1Iii(cArr, i15, i14);
                    cArr[iIL1Iii3] = AbstractJsonLexerKt.COLON;
                    iIL1Iii = IL1Iii(cArr, iIL1Iii3 + 1, i13);
                    if (i11 != 0) {
                        cArr[iIL1Iii] = AbstractJsonLexerKt.COLON;
                        iIL1Iii = IL1Iii(cArr, iIL1Iii + 1, i11);
                    }
                }
            }
            iIL1Iii = i3;
        }
        return new String(cArr, 0, iIL1Iii);
    }

    public static int IL1Iii(char[] cArr, int i, int i2) {
        int i3 = i + 1;
        cArr[i] = (char) ((i2 / 10) + 48);
        int i4 = i + 2;
        cArr[i3] = (char) ((i2 % 10) + 48);
        return i4;
    }

    public static Date ILL(String str, TimeZone timeZone, IL1Iii iL1Iii) throws DateParseException {
        Pattern pattern = f15116IL;
        Matcher matcher = pattern.matcher(str);
        if (!matcher.matches()) {
            Pattern pattern2 = f29817I1I;
            Matcher matcher2 = pattern2.matcher(str);
            if (!matcher2.matches()) {
                throw new DateParseException("The value didn't match the expected pattern: " + pattern + " or " + pattern2);
            }
            matcher = matcher2;
        }
        return m9969il(matcher, timeZone, false, iL1Iii);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static TimeZone m9959ILl(String str, TimeZone timeZone) throws DateParseException {
        if (str == null) {
            return timeZone;
        }
        if (str.equals("Z")) {
            return f29818IL1Iii;
        }
        StringBuilder sb = new StringBuilder(9);
        sb.append("GMT");
        sb.append(str.charAt(0));
        String strSubstring = str.substring(1, 3);
        m9968lLi1LL(strSubstring, "offset-hours", 0, 23);
        sb.append(strSubstring);
        if (str.length() > 3) {
            int i = str.charAt(3) == ':' ? 4 : 3;
            String strSubstring2 = str.substring(i, i + 2);
            m9968lLi1LL(strSubstring2, "offset-minutes", 0, 59);
            sb.append(AbstractJsonLexerKt.COLON);
            sb.append(strSubstring2);
        }
        return TimeZone.getTimeZone(sb.toString());
    }

    public static Date Lil(Matcher matcher, TimeZone timeZone, IL1Iii iL1Iii) throws DateParseException {
        int i;
        boolean z;
        int i2;
        NullArgumentException.check("defaultTZ", timeZone);
        try {
            int iM9968lLi1LL = m9968lLi1LL(matcher.group(1), "hour-of-day", 0, 24);
            if (iM9968lLi1LL == 24) {
                z = true;
                i = 0;
            } else {
                i = iM9968lLi1LL;
                z = false;
            }
            String strGroup = matcher.group(2);
            int iM9968lLi1LL2 = strGroup != null ? m9968lLi1LL(strGroup, "minute", 0, 59) : 0;
            String strGroup2 = matcher.group(3);
            int iM9968lLi1LL3 = strGroup2 != null ? m9968lLi1LL(strGroup2, "second", 0, 60) : 0;
            int iM9964iILLL1 = m9964iILLL1(matcher.group(4));
            TimeZone timeZoneM9959ILl = m9959ILl(matcher.group(5), timeZone);
            if (!z) {
                i2 = 1;
            } else {
                if (iM9968lLi1LL2 != 0 || iM9968lLi1LL3 != 0 || iM9964iILLL1 != 0) {
                    throw new DateParseException("Hour 24 is only allowed in the case of midnight.");
                }
                i2 = 2;
            }
            return iL1Iii.IL1Iii(1, 1970, 0, i2, i, iM9968lLi1LL2, iM9968lLi1LL3, iM9964iILLL1, false, timeZoneM9959ILl);
        } catch (IllegalArgumentException unused) {
            throw new DateParseException("Unexpected time calculation faliure.");
        }
    }

    public static Date LlLI1(String str, TimeZone timeZone, IL1Iii iL1Iii) throws DateParseException {
        Pattern pattern = f29820ILil;
        Matcher matcher = pattern.matcher(str);
        if (matcher.matches()) {
            return m9969il(matcher, timeZone, true, iL1Iii);
        }
        throw new DateParseException("The value didn't match the expected pattern: " + pattern);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static Date m9962Ll1(String str, TimeZone timeZone, IL1Iii iL1Iii) throws DateParseException {
        Pattern pattern = f15121il;
        Matcher matcher = pattern.matcher(str);
        if (!matcher.matches()) {
            Pattern pattern2 = f15118L11I;
            Matcher matcher2 = pattern2.matcher(str);
            if (!matcher2.matches()) {
                throw new DateParseException("The value (" + str + ") didn't match the expected pattern: " + pattern + " or " + pattern2);
            }
            matcher = matcher2;
        }
        return m9963L11I(matcher, timeZone, false, iL1Iii);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Date m9963L11I(Matcher matcher, TimeZone timeZone, boolean z, IL1Iii iL1Iii) throws DateParseException {
        int i;
        boolean z2;
        NullArgumentException.check("defaultTZ", timeZone);
        try {
            int iM9968lLi1LL = m9968lLi1LL(matcher.group(1), "year", Integer.MIN_VALUE, Integer.MAX_VALUE);
            if (iM9968lLi1LL <= 0) {
                iM9968lLi1LL = (-iM9968lLi1LL) + (!z ? 1 : 0);
                if (iM9968lLi1LL == 0) {
                    throw new DateParseException("Year 0 is not allowed in XML schema dates. BC 1 is -1, AD 1 is 1.");
                }
                i = 0;
            } else {
                i = 1;
            }
            int iM9968lLi1LL2 = m9968lLi1LL(matcher.group(2), o.C0953o.mm, 1, 12) - 1;
            int iM9968lLi1LL3 = m9968lLi1LL(matcher.group(3), "day-of-month", 1, 31);
            int iM9968lLi1LL4 = m9968lLi1LL(matcher.group(4), "hour-of-day", 0, 24);
            if (iM9968lLi1LL4 == 24) {
                z2 = true;
                iM9968lLi1LL4 = 0;
            } else {
                z2 = false;
            }
            String strGroup = matcher.group(5);
            int iM9968lLi1LL5 = strGroup != null ? m9968lLi1LL(strGroup, "minute", 0, 59) : 0;
            String strGroup2 = matcher.group(6);
            int iM9968lLi1LL6 = strGroup2 != null ? m9968lLi1LL(strGroup2, "second", 0, 60) : 0;
            int iM9964iILLL1 = m9964iILLL1(matcher.group(7));
            TimeZone timeZoneM9959ILl = m9959ILl(matcher.group(8), timeZone);
            if (!z2 || (iM9968lLi1LL5 == 0 && iM9968lLi1LL6 == 0 && iM9964iILLL1 == 0)) {
                return iL1Iii.IL1Iii(i, iM9968lLi1LL, iM9968lLi1LL2, iM9968lLi1LL3, iM9968lLi1LL4, iM9968lLi1LL5, iM9968lLi1LL6, iM9964iILLL1, z2, timeZoneM9959ILl);
            }
            throw new DateParseException("Hour 24 is only allowed in the case of midnight.");
        } catch (IllegalArgumentException unused) {
            throw new DateParseException("Date-time calculation faliure. Probably the date-time is formally correct, but refers to an unexistent date-time (like February 30).");
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static Date m9965lIiI(String str, TimeZone timeZone, IL1Iii iL1Iii) throws DateParseException {
        Pattern pattern = f15119iILLL1;
        Matcher matcher = pattern.matcher(str);
        if (!matcher.matches()) {
            Pattern pattern2 = f15120lLi1LL;
            Matcher matcher2 = pattern2.matcher(str);
            if (!matcher2.matches()) {
                throw new DateParseException("The value didn't match the expected pattern: " + pattern + " or " + pattern2);
            }
            matcher = matcher2;
        }
        return Lil(matcher, timeZone, iL1Iii);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static Date m9966lIlii(String str, TimeZone timeZone, IL1Iii iL1Iii) throws DateParseException {
        Pattern pattern = f29821Ilil;
        Matcher matcher = pattern.matcher(str);
        if (matcher.matches()) {
            return Lil(matcher, timeZone, iL1Iii);
        }
        throw new DateParseException("The value didn't match the expected pattern: " + pattern);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static Date m9967llL1ii(String str, TimeZone timeZone, IL1Iii iL1Iii) throws DateParseException {
        Pattern pattern = f15117IiL;
        Matcher matcher = pattern.matcher(str);
        if (matcher.matches()) {
            return m9963L11I(matcher, timeZone, true, iL1Iii);
        }
        throw new DateParseException("The value didn't match the expected pattern: " + pattern);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m9968lLi1LL(String str, String str2, int i, int i2) throws DateParseException {
        if (str == null) {
            throw new DateParseException("The " + str2 + " part is missing.");
        }
        int i3 = str.startsWith("-") ? 1 : 0;
        int i4 = i3;
        while (i3 < str.length() - 1 && str.charAt(i3) == '0') {
            i3++;
        }
        if (i3 != 0) {
            str = str.substring(i3);
        }
        try {
            int i5 = Integer.parseInt(str);
            if (i4 != 0) {
                i5 = -i5;
            }
            if (i5 < i) {
                throw new DateParseException("The " + str2 + " part must be at least " + i + mo.ono);
            }
            if (i5 <= i2) {
                return i5;
            }
            throw new DateParseException("The " + str2 + " part can't be more than " + i2 + mo.ono);
        } catch (NumberFormatException unused) {
            throw new DateParseException("The " + str2 + " part is a malformed integer.");
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Date m9969il(Matcher matcher, TimeZone timeZone, boolean z, IL1Iii iL1Iii) throws DateParseException {
        int i;
        int i2;
        NullArgumentException.check("defaultTZ", timeZone);
        try {
            int iM9968lLi1LL = m9968lLi1LL(matcher.group(1), "year", Integer.MIN_VALUE, Integer.MAX_VALUE);
            if (iM9968lLi1LL <= 0) {
                int i3 = (-iM9968lLi1LL) + (!z ? 1 : 0);
                if (i3 == 0) {
                    throw new DateParseException("Year 0 is not allowed in XML schema dates. BC 1 is -1, AD 1 is 1.");
                }
                i = i3;
                i2 = 0;
            } else {
                i = iM9968lLi1LL;
                i2 = 1;
            }
            int iM9968lLi1LL2 = m9968lLi1LL(matcher.group(2), o.C0953o.mm, 1, 12) - 1;
            int iM9968lLi1LL3 = m9968lLi1LL(matcher.group(3), "day-of-month", 1, 31);
            if (z) {
                timeZone = m9959ILl(matcher.group(4), timeZone);
            }
            return iL1Iii.IL1Iii(i2, i, iM9968lLi1LL2, iM9968lLi1LL3, 0, 0, 0, 0, false, timeZone);
        } catch (IllegalArgumentException unused) {
            throw new DateParseException("Date calculation faliure. Probably the date is formally correct, but refers to an unexistent date (like February 30).");
        }
    }

    public static TimeZone Ilil(String str) throws UnrecognizedTimeZoneException {
        if (m9961IiL(str)) {
            if (str.equalsIgnoreCase("UTC")) {
                return f29818IL1Iii;
            }
            return TimeZone.getTimeZone(str);
        }
        TimeZone timeZone = TimeZone.getTimeZone(str);
        if (!m9961IiL(timeZone.getID())) {
            return timeZone;
        }
        throw new UnrecognizedTimeZoneException(str);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m9961IiL(String str) {
        if (str.length() < 3) {
            return false;
        }
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        char cCharAt3 = str.charAt(2);
        if (((cCharAt != 'G' && cCharAt != 'g') || ((cCharAt2 != 'M' && cCharAt2 != 'm') || (cCharAt3 != 'T' && cCharAt3 != 't'))) && (((cCharAt != 'U' && cCharAt != 'u') || ((cCharAt2 != 'T' && cCharAt2 != 't') || (cCharAt3 != 'C' && cCharAt3 != 'c'))) && ((cCharAt != 'U' && cCharAt != 'u') || ((cCharAt2 != 'T' && cCharAt2 != 't') || cCharAt3 != '1')))) {
            return false;
        }
        if (str.length() == 3) {
            return true;
        }
        String strSubstring = str.substring(3);
        if (strSubstring.startsWith("+")) {
            if (!strSubstring.equals("+0") && !strSubstring.equals("+00") && !strSubstring.equals("+00:00")) {
                return false;
            }
            return true;
        }
        if (!strSubstring.equals("-0") && !strSubstring.equals("-00") && !strSubstring.equals("-00:00")) {
            return false;
        }
        return true;
    }
}
