package com.google.protobuf;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.protobuf.ByteString;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.protobuf.i丨LI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class iLI extends ByteString {
    static final int[] minLengthByDepth = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;
    private final ByteString left;
    private final int leftLength;
    private final ByteString right;
    private final int totalLength;
    private final int treeDepth;

    /* JADX INFO: renamed from: com.google.protobuf.i丨LI$I1I */
    public static final class I1I implements Iterator {
        private final ArrayDeque<iLI> breadCrumbs;
        private ByteString.AbstractC2081il next;

        public /* synthetic */ I1I(ByteString byteString, IL1Iii iL1Iii) {
            this(byteString);
        }

        private I1I(ByteString byteString) {
            if (!(byteString instanceof iLI)) {
                this.breadCrumbs = null;
                this.next = (ByteString.AbstractC2081il) byteString;
                return;
            }
            iLI ili2 = (iLI) byteString;
            ArrayDeque<iLI> arrayDeque = new ArrayDeque<>(ili2.getTreeDepth());
            this.breadCrumbs = arrayDeque;
            arrayDeque.push(ili2);
            this.next = getLeafByLeft(ili2.left);
        }

        private ByteString.AbstractC2081il getLeafByLeft(ByteString byteString) {
            while (byteString instanceof iLI) {
                iLI ili2 = (iLI) byteString;
                this.breadCrumbs.push(ili2);
                byteString = ili2.left;
            }
            return (ByteString.AbstractC2081il) byteString;
        }

        private ByteString.AbstractC2081il getNextNonEmptyLeaf() {
            ByteString.AbstractC2081il leafByLeft;
            do {
                ArrayDeque<iLI> arrayDeque = this.breadCrumbs;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                leafByLeft = getLeafByLeft(this.breadCrumbs.pop().right);
            } while (leafByLeft.isEmpty());
            return leafByLeft;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.next != null;
        }

        @Override // java.util.Iterator
        public ByteString.AbstractC2081il next() {
            ByteString.AbstractC2081il abstractC2081il = this.next;
            if (abstractC2081il == null) {
                throw new NoSuchElementException();
            }
            this.next = getNextNonEmptyLeaf();
            return abstractC2081il;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.i丨LI$IL1Iii */
    public class IL1Iii extends ByteString.I1I {
        ByteString.IiL current = nextPiece();
        final I1I pieces;

        public IL1Iii() {
            this.pieces = new I1I(iLI.this, null);
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [com.google.protobuf.ByteString$I丨iL] */
        private ByteString.IiL nextPiece() {
            if (this.pieces.hasNext()) {
                return this.pieces.next().iterator2();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.current != null;
        }

        @Override // com.google.protobuf.ByteString.I1I, com.google.protobuf.ByteString.IiL
        public byte nextByte() {
            ByteString.IiL iiL = this.current;
            if (iiL == null) {
                throw new NoSuchElementException();
            }
            byte bNextByte = iiL.nextByte();
            if (!this.current.hasNext()) {
                this.current = nextPiece();
            }
            return bNextByte;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.i丨LI$ILil */
    public static class ILil {
        private final ArrayDeque<ByteString> prefixesStack;

        private ILil() {
            this.prefixesStack = new ArrayDeque<>();
        }

        private int getDepthBinForLength(int i) {
            int iBinarySearch = Arrays.binarySearch(iLI.minLengthByDepth, i);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        public /* synthetic */ ILil(IL1Iii iL1Iii) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ByteString balance(ByteString byteString, ByteString byteString2) {
            doBalance(byteString);
            doBalance(byteString2);
            ByteString byteStringPop = this.prefixesStack.pop();
            while (!this.prefixesStack.isEmpty()) {
                byteStringPop = new iLI(this.prefixesStack.pop(), byteStringPop, null);
            }
            return byteStringPop;
        }

        private void doBalance(ByteString byteString) {
            if (byteString.isBalanced()) {
                insert(byteString);
                return;
            }
            if (byteString instanceof iLI) {
                iLI ili2 = (iLI) byteString;
                doBalance(ili2.left);
                doBalance(ili2.right);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString.getClass());
            }
        }

        private void insert(ByteString byteString) {
            IL1Iii iL1Iii;
            int depthBinForLength = getDepthBinForLength(byteString.size());
            int iMinLength = iLI.minLength(depthBinForLength + 1);
            if (!this.prefixesStack.isEmpty() && this.prefixesStack.peek().size() < iMinLength) {
                int iMinLength2 = iLI.minLength(depthBinForLength);
                ByteString byteStringPop = this.prefixesStack.pop();
                while (true) {
                    iL1Iii = null;
                    if (this.prefixesStack.isEmpty() || this.prefixesStack.peek().size() >= iMinLength2) {
                        break;
                    } else {
                        byteStringPop = new iLI(this.prefixesStack.pop(), byteStringPop, iL1Iii);
                    }
                }
                iLI ili2 = new iLI(byteStringPop, byteString, iL1Iii);
                while (!this.prefixesStack.isEmpty()) {
                    if (this.prefixesStack.peek().size() >= iLI.minLength(getDepthBinForLength(ili2.size()) + 1)) {
                        break;
                    } else {
                        ili2 = new iLI(this.prefixesStack.pop(), ili2, iL1Iii);
                    }
                }
                this.prefixesStack.push(ili2);
                return;
            }
            this.prefixesStack.push(byteString);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.i丨LI$I丨L, reason: invalid class name */
    public class IL extends InputStream {
        private ByteString.AbstractC2081il currentPiece;
        private int currentPieceIndex;
        private int currentPieceOffsetInRope;
        private int currentPieceSize;
        private int mark;
        private I1I pieceIterator;

        private int readSkipInternal(byte[] bArr, int i, int i2) {
            int i3 = i2;
            while (i3 > 0) {
                advanceIfCurrentPieceFullyRead();
                if (this.currentPiece == null) {
                    break;
                }
                int iMin = Math.min(this.currentPieceSize - this.currentPieceIndex, i3);
                if (bArr != null) {
                    this.currentPiece.copyTo(bArr, this.currentPieceIndex, i, iMin);
                    i += iMin;
                }
                this.currentPieceIndex += iMin;
                i3 -= iMin;
            }
            return i2 - i3;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            bArr.getClass();
            if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
                throw new IndexOutOfBoundsException();
            }
            int skipInternal = readSkipInternal(bArr, i, i2);
            if (skipInternal != 0) {
                return skipInternal;
            }
            if (i2 > 0 || availableInternal() == 0) {
                return -1;
            }
            return skipInternal;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            initialize();
            readSkipInternal(null, 0, this.mark);
        }

        public IL() {
            initialize();
        }

        private void advanceIfCurrentPieceFullyRead() {
            if (this.currentPiece != null) {
                int i = this.currentPieceIndex;
                int i2 = this.currentPieceSize;
                if (i == i2) {
                    this.currentPieceOffsetInRope += i2;
                    this.currentPieceIndex = 0;
                    if (!this.pieceIterator.hasNext()) {
                        this.currentPiece = null;
                        this.currentPieceSize = 0;
                    } else {
                        ByteString.AbstractC2081il next = this.pieceIterator.next();
                        this.currentPiece = next;
                        this.currentPieceSize = next.size();
                    }
                }
            }
        }

        private int availableInternal() {
            return iLI.this.size() - (this.currentPieceOffsetInRope + this.currentPieceIndex);
        }

        private void initialize() {
            I1I i1i = new I1I(iLI.this, null);
            this.pieceIterator = i1i;
            ByteString.AbstractC2081il next = i1i.next();
            this.currentPiece = next;
            this.currentPieceSize = next.size();
            this.currentPieceIndex = 0;
            this.currentPieceOffsetInRope = 0;
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            this.mark = this.currentPieceOffsetInRope + this.currentPieceIndex;
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            if (j < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j > 2147483647L) {
                j = 2147483647L;
            }
            return readSkipInternal(null, 0, (int) j);
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return availableInternal();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            advanceIfCurrentPieceFullyRead();
            ByteString.AbstractC2081il abstractC2081il = this.currentPiece;
            if (abstractC2081il == null) {
                return -1;
            }
            int i = this.currentPieceIndex;
            this.currentPieceIndex = i + 1;
            return abstractC2081il.byteAt(i) & 255;
        }
    }

    public /* synthetic */ iLI(ByteString byteString, ByteString byteString2, IL1Iii iL1Iii) {
        this(byteString, byteString2);
    }

    @Override // com.google.protobuf.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (this.totalLength != byteString.size()) {
            return false;
        }
        if (this.totalLength == 0) {
            return true;
        }
        int iPeekCachedHashCode = peekCachedHashCode();
        int iPeekCachedHashCode2 = byteString.peekCachedHashCode();
        if (iPeekCachedHashCode == 0 || iPeekCachedHashCode2 == 0 || iPeekCachedHashCode == iPeekCachedHashCode2) {
            return equalsFragments(byteString);
        }
        return false;
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(OutputStream outputStream) throws IOException {
        this.left.writeTo(outputStream);
        this.right.writeTo(outputStream);
    }

    private iLI(ByteString byteString, ByteString byteString2) {
        this.left = byteString;
        this.right = byteString2;
        int size = byteString.size();
        this.leftLength = size;
        this.totalLength = size + byteString2.size();
        this.treeDepth = Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1;
    }

    private boolean equalsFragments(ByteString byteString) {
        IL1Iii iL1Iii = null;
        I1I i1i = new I1I(this, iL1Iii);
        ByteString.AbstractC2081il abstractC2081il = (ByteString.AbstractC2081il) i1i.next();
        I1I i1i2 = new I1I(byteString, iL1Iii);
        ByteString.AbstractC2081il abstractC2081il2 = (ByteString.AbstractC2081il) i1i2.next();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = abstractC2081il.size() - i;
            int size2 = abstractC2081il2.size() - i2;
            int iMin = Math.min(size, size2);
            if (!(i == 0 ? abstractC2081il.equalsRange(abstractC2081il2, i2, iMin) : abstractC2081il2.equalsRange(abstractC2081il, i, iMin))) {
                return false;
            }
            i3 += iMin;
            int i4 = this.totalLength;
            if (i3 >= i4) {
                if (i3 == i4) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                i = 0;
                abstractC2081il = (ByteString.AbstractC2081il) i1i.next();
            } else {
                i += iMin;
                abstractC2081il = abstractC2081il;
            }
            if (iMin == size2) {
                abstractC2081il2 = (ByteString.AbstractC2081il) i1i2.next();
                i2 = 0;
            } else {
                i2 += iMin;
            }
        }
    }

    public static int minLength(int i) {
        int[] iArr = minLengthByDepth;
        if (i >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[i];
    }

    public static iLI newInstanceForTest(ByteString byteString, ByteString byteString2) {
        return new iLI(byteString, byteString2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.google.protobuf.ByteString
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList arrayList = new ArrayList();
        I1I i1i = new I1I(this, null);
        while (i1i.hasNext()) {
            arrayList.add(i1i.next().asReadOnlyByteBuffer());
        }
        return arrayList;
    }

    @Override // com.google.protobuf.ByteString
    public byte byteAt(int i) {
        ByteString.checkIndex(i, this.totalLength);
        return internalByteAt(i);
    }

    @Override // com.google.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer) {
        this.left.copyTo(byteBuffer);
        this.right.copyTo(byteBuffer);
    }

    @Override // com.google.protobuf.ByteString
    public void copyToInternal(byte[] bArr, int i, int i2, int i3) {
        int i4 = i + i3;
        int i5 = this.leftLength;
        if (i4 <= i5) {
            this.left.copyToInternal(bArr, i, i2, i3);
        } else {
            if (i >= i5) {
                this.right.copyToInternal(bArr, i - i5, i2, i3);
                return;
            }
            int i6 = i5 - i;
            this.left.copyToInternal(bArr, i, i2, i6);
            this.right.copyToInternal(bArr, 0, i2 + i6, i3 - i6);
        }
    }

    @Override // com.google.protobuf.ByteString
    public int getTreeDepth() {
        return this.treeDepth;
    }

    @Override // com.google.protobuf.ByteString
    public byte internalByteAt(int i) {
        int i2 = this.leftLength;
        return i < i2 ? this.left.internalByteAt(i) : this.right.internalByteAt(i - i2);
    }

    @Override // com.google.protobuf.ByteString
    public boolean isBalanced() {
        return this.totalLength >= minLength(this.treeDepth);
    }

    @Override // com.google.protobuf.ByteString
    public boolean isValidUtf8() {
        int iPartialIsValidUtf8 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        ByteString byteString = this.right;
        return byteString.partialIsValidUtf8(iPartialIsValidUtf8, 0, byteString.size()) == 0;
    }

    @Override // com.google.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: iterator */
    public Iterator<Byte> iterator2() {
        return new IL1Iii();
    }

    @Override // com.google.protobuf.ByteString
    public InputStream newInput() {
        return new IL();
    }

    @Override // com.google.protobuf.ByteString
    public int partialHash(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.leftLength;
        if (i4 <= i5) {
            return this.left.partialHash(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.right.partialHash(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.right.partialHash(this.left.partialHash(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.google.protobuf.ByteString
    public int partialIsValidUtf8(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.leftLength;
        if (i4 <= i5) {
            return this.left.partialIsValidUtf8(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.right.partialIsValidUtf8(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.right.partialIsValidUtf8(this.left.partialIsValidUtf8(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.google.protobuf.ByteString
    public int size() {
        return this.totalLength;
    }

    @Override // com.google.protobuf.ByteString
    public ByteString substring(int i, int i2) {
        int iCheckRange = ByteString.checkRange(i, i2, this.totalLength);
        if (iCheckRange == 0) {
            return ByteString.EMPTY;
        }
        if (iCheckRange == this.totalLength) {
            return this;
        }
        int i3 = this.leftLength;
        return i2 <= i3 ? this.left.substring(i, i2) : i >= i3 ? this.right.substring(i - i3, i2 - i3) : new iLI(this.left.substring(i), this.right.substring(0, i2 - this.leftLength));
    }

    @Override // com.google.protobuf.ByteString
    public String toStringInternal(Charset charset) {
        return new String(toByteArray(), charset);
    }

    @Override // com.google.protobuf.ByteString
    public void writeToInternal(OutputStream outputStream, int i, int i2) throws IOException {
        int i3 = i + i2;
        int i4 = this.leftLength;
        if (i3 <= i4) {
            this.left.writeToInternal(outputStream, i, i2);
        } else {
            if (i >= i4) {
                this.right.writeToInternal(outputStream, i - i4, i2);
                return;
            }
            int i5 = i4 - i;
            this.left.writeToInternal(outputStream, i, i5);
            this.right.writeToInternal(outputStream, 0, i2 - i5);
        }
    }

    @Override // com.google.protobuf.ByteString
    public void writeToReverse(AbstractC2085Ll1 abstractC2085Ll1) throws IOException {
        this.right.writeToReverse(abstractC2085Ll1);
        this.left.writeToReverse(abstractC2085Ll1);
    }

    public static ByteString concatenate(ByteString byteString, ByteString byteString2) {
        if (byteString2.size() == 0) {
            return byteString;
        }
        if (byteString.size() == 0) {
            return byteString2;
        }
        int size = byteString.size() + byteString2.size();
        if (size < 128) {
            return concatenateBytes(byteString, byteString2);
        }
        if (byteString instanceof iLI) {
            iLI ili2 = (iLI) byteString;
            if (ili2.right.size() + byteString2.size() < 128) {
                return new iLI(ili2.left, concatenateBytes(ili2.right, byteString2));
            }
            if (ili2.left.getTreeDepth() > ili2.right.getTreeDepth() && ili2.getTreeDepth() > byteString2.getTreeDepth()) {
                return new iLI(ili2.left, new iLI(ili2.right, byteString2));
            }
        }
        if (size < minLength(Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1)) {
            return new ILil(null).balance(byteString, byteString2);
        }
        return new iLI(byteString, byteString2);
    }

    private static ByteString concatenateBytes(ByteString byteString, ByteString byteString2) {
        int size = byteString.size();
        int size2 = byteString2.size();
        byte[] bArr = new byte[size + size2];
        byteString.copyTo(bArr, 0, 0, size);
        byteString2.copyTo(bArr, 0, size, size2);
        return ByteString.wrap(bArr);
    }

    @Override // com.google.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public AbstractC2082ILl newCodedInput() {
        return AbstractC2082ILl.newInstance((Iterable<ByteBuffer>) asReadOnlyByteBufferList(), true);
    }

    public Object writeReplace() {
        return ByteString.wrap(toByteArray());
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(AbstractC2085Ll1 abstractC2085Ll1) throws IOException {
        this.left.writeTo(abstractC2085Ll1);
        this.right.writeTo(abstractC2085Ll1);
    }
}
