package p209IlL1ll1;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p016IiL.iIlLiL;

/* JADX INFO: renamed from: 丨IlL1ll1.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class IiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f33150I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f33151IL1Iii = new ArrayList();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f33152ILil = 0;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final iIlLiL f19283IL = iIlLiL.m421IL(AbstractJsonLexerKt.COLON);

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final iIlLiL f33149Ilil = iIlLiL.m421IL('*');

    /* JADX INFO: renamed from: 丨IlL1ll1.I丨iL$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f33153I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f33154IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f33155ILil;

        public IL1Iii(int i, long j, int i2) {
            this.f33154IL1Iii = i;
            this.f33155ILil = j;
            this.f33153I1I = i2;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static SlowMotionData m15658lLi1LL(ParsableByteArray parsableByteArray, int i) throws ParserException {
        ArrayList arrayList = new ArrayList();
        List listM423lLi1LL = f33149Ilil.m423lLi1LL(parsableByteArray.readString(i));
        for (int i2 = 0; i2 < listM423lLi1LL.size(); i2++) {
            List listM423lLi1LL2 = f19283IL.m423lLi1LL((CharSequence) listM423lLi1LL.get(i2));
            if (listM423lLi1LL2.size() != 3) {
                throw ParserException.createForMalformedContainer(null, null);
            }
            try {
                arrayList.add(new SlowMotionData.Segment(Long.parseLong((String) listM423lLi1LL2.get(0)), Long.parseLong((String) listM423lLi1LL2.get(1)), 1 << (Integer.parseInt((String) listM423lLi1LL2.get(2)) - 1)));
            } catch (NumberFormatException e) {
                throw ParserException.createForMalformedContainer(null, e);
            }
        }
        return new SlowMotionData(arrayList);
    }

    public int I1I(ExtractorInput extractorInput, PositionHolder positionHolder, List list) throws IOException {
        int i = this.f33152ILil;
        long j = 0;
        if (i == 0) {
            long length = extractorInput.getLength();
            if (length != -1 && length >= 8) {
                j = length - 8;
            }
            positionHolder.position = j;
            this.f33152ILil = 1;
        } else if (i == 1) {
            IL1Iii(extractorInput, positionHolder);
        } else if (i == 2) {
            m15659IL(extractorInput, positionHolder);
        } else {
            if (i != 3) {
                throw new IllegalStateException();
            }
            Ilil(extractorInput, list);
            positionHolder.position = 0L;
        }
        return 1;
    }

    public final void IL1Iii(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        extractorInput.readFully(parsableByteArray.getData(), 0, 8);
        this.f33150I1I = parsableByteArray.readLittleEndianInt() + 8;
        if (parsableByteArray.readInt() != 1397048916) {
            positionHolder.position = 0L;
        } else {
            positionHolder.position = extractorInput.getPosition() - ((long) (this.f33150I1I - 12));
            this.f33152ILil = 2;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m15660iILLL1() {
        this.f33151IL1Iii.clear();
        this.f33152ILil = 0;
    }

    public static int ILil(String str) throws ParserException {
        str.getClass();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw ParserException.createForMalformedContainer("Invalid SEF name", null);
        }
    }

    public final void Ilil(ExtractorInput extractorInput, List list) throws IOException {
        long position = extractorInput.getPosition();
        int length = (int) ((extractorInput.getLength() - extractorInput.getPosition()) - ((long) this.f33150I1I));
        ParsableByteArray parsableByteArray = new ParsableByteArray(length);
        extractorInput.readFully(parsableByteArray.getData(), 0, length);
        for (int i = 0; i < this.f33151IL1Iii.size(); i++) {
            IL1Iii iL1Iii = (IL1Iii) this.f33151IL1Iii.get(i);
            parsableByteArray.setPosition((int) (iL1Iii.f33155ILil - position));
            parsableByteArray.skipBytes(4);
            int littleEndianInt = parsableByteArray.readLittleEndianInt();
            int iILil = ILil(parsableByteArray.readString(littleEndianInt));
            int i2 = iL1Iii.f33153I1I - (littleEndianInt + 8);
            if (iILil != 2192) {
                if (iILil != 2816 && iILil != 2817 && iILil != 2819 && iILil != 2820) {
                    throw new IllegalStateException();
                }
            } else {
                list.add(m15658lLi1LL(parsableByteArray, i2));
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m15659IL(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        long length = extractorInput.getLength();
        int i = this.f33150I1I - 20;
        ParsableByteArray parsableByteArray = new ParsableByteArray(i);
        extractorInput.readFully(parsableByteArray.getData(), 0, i);
        for (int i2 = 0; i2 < i / 12; i2++) {
            parsableByteArray.skipBytes(2);
            short littleEndianShort = parsableByteArray.readLittleEndianShort();
            if (littleEndianShort != 2192 && littleEndianShort != 2816 && littleEndianShort != 2817 && littleEndianShort != 2819 && littleEndianShort != 2820) {
                parsableByteArray.skipBytes(8);
            } else {
                this.f33151IL1Iii.add(new IL1Iii(littleEndianShort, (length - ((long) this.f33150I1I)) - ((long) parsableByteArray.readLittleEndianInt()), parsableByteArray.readLittleEndianInt()));
            }
        }
        if (this.f33151IL1Iii.isEmpty()) {
            positionHolder.position = 0L;
        } else {
            this.f33152ILil = 3;
            positionHolder.position = ((IL1Iii) this.f33151IL1Iii.get(0)).f33155ILil;
        }
    }
}
