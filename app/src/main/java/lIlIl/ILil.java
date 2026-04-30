package lIlIl;

import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ILil extends TagPayloadReader {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public long[] f31090I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public long f31091ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long[] f16926IL;

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean ILil(ParsableByteArray parsableByteArray) {
        return true;
    }

    public ILil() {
        super(new DummyTrackOutput());
        this.f31091ILil = -9223372036854775807L;
        this.f31090I1I = new long[0];
        this.f16926IL = new long[0];
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Object m12912IiL(ParsableByteArray parsableByteArray, int i) {
        if (i == 0) {
            return m12917il(parsableByteArray);
        }
        if (i == 1) {
            return m12915iILLL1(parsableByteArray);
        }
        if (i == 2) {
            return m12911ILl(parsableByteArray);
        }
        if (i == 3) {
            return m12913Ll1(parsableByteArray);
        }
        if (i == 8) {
            return ILL(parsableByteArray);
        }
        if (i == 10) {
            return m12916lIiI(parsableByteArray);
        }
        if (i != 11) {
            return null;
        }
        return m12914L11I(parsableByteArray);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static HashMap m12913Ll1(ParsableByteArray parsableByteArray) {
        HashMap map = new HashMap();
        while (true) {
            String strM12911ILl = m12911ILl(parsableByteArray);
            int iLil = Lil(parsableByteArray);
            if (iLil == 9) {
                return map;
            }
            Object objM12912IiL = m12912IiL(parsableByteArray, iLil);
            if (objM12912IiL != null) {
                map.put(strM12911ILl, objM12912IiL);
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Date m12914L11I(ParsableByteArray parsableByteArray) {
        Date date = new Date((long) m12917il(parsableByteArray).doubleValue());
        parsableByteArray.skipBytes(2);
        return date;
    }

    public long[] Ilil() {
        return this.f16926IL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long m12918IL() {
        return this.f31091ILil;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long[] m12919lLi1LL() {
        return this.f31090I1I;
    }

    public static HashMap ILL(ParsableByteArray parsableByteArray) {
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        HashMap map = new HashMap(unsignedIntToInt);
        for (int i = 0; i < unsignedIntToInt; i++) {
            String strM12911ILl = m12911ILl(parsableByteArray);
            Object objM12912IiL = m12912IiL(parsableByteArray, Lil(parsableByteArray));
            if (objM12912IiL != null) {
                map.put(strM12911ILl, objM12912IiL);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static String m12911ILl(ParsableByteArray parsableByteArray) {
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int position = parsableByteArray.getPosition();
        parsableByteArray.skipBytes(unsignedShort);
        return new String(parsableByteArray.getData(), position, unsignedShort);
    }

    public static int Lil(ParsableByteArray parsableByteArray) {
        return parsableByteArray.readUnsignedByte();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Boolean m12915iILLL1(ParsableByteArray parsableByteArray) {
        boolean z = true;
        if (parsableByteArray.readUnsignedByte() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static ArrayList m12916lIiI(ParsableByteArray parsableByteArray) {
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        ArrayList arrayList = new ArrayList(unsignedIntToInt);
        for (int i = 0; i < unsignedIntToInt; i++) {
            Object objM12912IiL = m12912IiL(parsableByteArray, Lil(parsableByteArray));
            if (objM12912IiL != null) {
                arrayList.add(objM12912IiL);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Double m12917il(ParsableByteArray parsableByteArray) {
        return Double.valueOf(Double.longBitsToDouble(parsableByteArray.readLong()));
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean I1I(ParsableByteArray parsableByteArray, long j) {
        if (Lil(parsableByteArray) != 2 || !"onMetaData".equals(m12911ILl(parsableByteArray)) || Lil(parsableByteArray) != 8) {
            return false;
        }
        HashMap mapILL = ILL(parsableByteArray);
        Object obj = mapILL.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f31091ILil = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapILL.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f31090I1I = new long[size];
                this.f16926IL = new long[size];
                for (int i = 0; i < size; i++) {
                    Object obj5 = list.get(i);
                    Object obj6 = list2.get(i);
                    if ((obj6 instanceof Double) && (obj5 instanceof Double)) {
                        this.f31090I1I[i] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                        this.f16926IL[i] = ((Double) obj5).longValue();
                    } else {
                        this.f31090I1I = new long[0];
                        this.f16926IL = new long[0];
                        break;
                    }
                }
            }
        }
        return false;
    }
}
