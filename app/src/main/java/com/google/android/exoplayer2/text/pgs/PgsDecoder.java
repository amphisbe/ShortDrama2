package com.google.android.exoplayer2.text.pgs;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class PgsDecoder extends SimpleSubtitleDecoder {
    private static final byte INFLATE_HEADER = 120;
    private static final int SECTION_TYPE_BITMAP_PICTURE = 21;
    private static final int SECTION_TYPE_END = 128;
    private static final int SECTION_TYPE_IDENTIFIER = 22;
    private static final int SECTION_TYPE_PALETTE = 20;
    private final ParsableByteArray buffer;
    private final IL1Iii cueBuilder;
    private final ParsableByteArray inflatedBuffer;

    @Nullable
    private Inflater inflater;

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f26169I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ParsableByteArray f26170IL1Iii = new ParsableByteArray();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int[] f26171ILil = new int[256];

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f26172Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f5938IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public int f5939IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int f5940L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f5941iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f5942lLi1LL;

        public final void Ilil(ParsableByteArray parsableByteArray, int i) {
            int unsignedInt24;
            if (i < 4) {
                return;
            }
            parsableByteArray.skipBytes(3);
            int i2 = i - 4;
            if ((parsableByteArray.readUnsignedByte() & 128) != 0) {
                if (i2 < 7 || (unsignedInt24 = parsableByteArray.readUnsignedInt24()) < 4) {
                    return;
                }
                this.f5939IiL = parsableByteArray.readUnsignedShort();
                this.f5940L11I = parsableByteArray.readUnsignedShort();
                this.f26170IL1Iii.reset(unsignedInt24 - 4);
                i2 = i - 11;
            }
            int position = this.f26170IL1Iii.getPosition();
            int iLimit = this.f26170IL1Iii.limit();
            if (position >= iLimit || i2 <= 0) {
                return;
            }
            int iMin = Math.min(i2, iLimit - position);
            parsableByteArray.readBytes(this.f26170IL1Iii.getData(), position, iMin);
            this.f26170IL1Iii.setPosition(position + iMin);
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public void m5331IiL() {
            this.f5938IL = 0;
            this.f26172Ilil = 0;
            this.f5942lLi1LL = 0;
            this.f5941iILLL1 = 0;
            this.f5939IiL = 0;
            this.f5940L11I = 0;
            this.f26170IL1Iii.reset(0);
            this.f26169I1I = false;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Cue m5330IL() {
            int unsignedByte;
            if (this.f5938IL == 0 || this.f26172Ilil == 0 || this.f5939IiL == 0 || this.f5940L11I == 0 || this.f26170IL1Iii.limit() == 0 || this.f26170IL1Iii.getPosition() != this.f26170IL1Iii.limit() || !this.f26169I1I) {
                return null;
            }
            this.f26170IL1Iii.setPosition(0);
            int i = this.f5939IiL * this.f5940L11I;
            int[] iArr = new int[i];
            int i2 = 0;
            while (i2 < i) {
                int unsignedByte2 = this.f26170IL1Iii.readUnsignedByte();
                if (unsignedByte2 != 0) {
                    unsignedByte = i2 + 1;
                    iArr[i2] = this.f26171ILil[unsignedByte2];
                } else {
                    int unsignedByte3 = this.f26170IL1Iii.readUnsignedByte();
                    if (unsignedByte3 != 0) {
                        unsignedByte = ((unsignedByte3 & 64) == 0 ? unsignedByte3 & 63 : ((unsignedByte3 & 63) << 8) | this.f26170IL1Iii.readUnsignedByte()) + i2;
                        Arrays.fill(iArr, i2, unsignedByte, (unsignedByte3 & 128) == 0 ? 0 : this.f26171ILil[this.f26170IL1Iii.readUnsignedByte()]);
                    }
                }
                i2 = unsignedByte;
            }
            return new Cue.Builder().setBitmap(Bitmap.createBitmap(iArr, this.f5939IiL, this.f5940L11I, Bitmap.Config.ARGB_8888)).setPosition(this.f5942lLi1LL / this.f5938IL).setPositionAnchor(0).setLine(this.f5941iILLL1 / this.f26172Ilil, 0).setLineAnchor(0).setSize(this.f5939IiL / this.f5938IL).setBitmapHeight(this.f5940L11I / this.f26172Ilil).build();
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final void m5332iILLL1(ParsableByteArray parsableByteArray, int i) {
            if (i % 5 != 2) {
                return;
            }
            parsableByteArray.skipBytes(2);
            Arrays.fill(this.f26171ILil, 0);
            int i2 = i / 5;
            for (int i3 = 0; i3 < i2; i3++) {
                int unsignedByte = parsableByteArray.readUnsignedByte();
                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                int unsignedByte3 = parsableByteArray.readUnsignedByte();
                int unsignedByte4 = parsableByteArray.readUnsignedByte();
                double d = unsignedByte2;
                double d2 = unsignedByte3 - 128;
                double d3 = unsignedByte4 - 128;
                this.f26171ILil[unsignedByte] = (Util.constrainValue((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (parsableByteArray.readUnsignedByte() << 24) | (Util.constrainValue((int) ((1.402d * d2) + d), 0, 255) << 16) | Util.constrainValue((int) (d + (d3 * 1.772d)), 0, 255);
            }
            this.f26169I1I = true;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m5333lLi1LL(ParsableByteArray parsableByteArray, int i) {
            if (i < 19) {
                return;
            }
            this.f5938IL = parsableByteArray.readUnsignedShort();
            this.f26172Ilil = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(11);
            this.f5942lLi1LL = parsableByteArray.readUnsignedShort();
            this.f5941iILLL1 = parsableByteArray.readUnsignedShort();
        }
    }

    public PgsDecoder() {
        super("PgsDecoder");
        this.buffer = new ParsableByteArray();
        this.inflatedBuffer = new ParsableByteArray();
        this.cueBuilder = new IL1Iii();
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    public Subtitle decode(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.buffer.reset(bArr, i);
        maybeInflateData(this.buffer);
        this.cueBuilder.m5331IiL();
        ArrayList arrayList = new ArrayList();
        while (this.buffer.bytesLeft() >= 3) {
            Cue nextSection = readNextSection(this.buffer, this.cueBuilder);
            if (nextSection != null) {
                arrayList.add(nextSection);
            }
        }
        return new p241iIli1.IL1Iii(Collections.unmodifiableList(arrayList));
    }

    private void maybeInflateData(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.bytesLeft() > 0 && parsableByteArray.peekUnsignedByte() == 120) {
            if (this.inflater == null) {
                this.inflater = new Inflater();
            }
            if (Util.inflate(parsableByteArray, this.inflatedBuffer, this.inflater)) {
                parsableByteArray.reset(this.inflatedBuffer.getData(), this.inflatedBuffer.limit());
            }
        }
    }

    @Nullable
    private static Cue readNextSection(ParsableByteArray parsableByteArray, IL1Iii iL1Iii) {
        int iLimit = parsableByteArray.limit();
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int position = parsableByteArray.getPosition() + unsignedShort;
        Cue cueM5330IL = null;
        if (position > iLimit) {
            parsableByteArray.setPosition(iLimit);
            return null;
        }
        if (unsignedByte != 128) {
            switch (unsignedByte) {
                case 20:
                    iL1Iii.m5332iILLL1(parsableByteArray, unsignedShort);
                    break;
                case 21:
                    iL1Iii.Ilil(parsableByteArray, unsignedShort);
                    break;
                case 22:
                    iL1Iii.m5333lLi1LL(parsableByteArray, unsignedShort);
                    break;
            }
        } else {
            cueM5330IL = iL1Iii.m5330IL();
            iL1Iii.m5331IiL();
        }
        parsableByteArray.setPosition(position);
        return cueM5330IL;
    }
}
