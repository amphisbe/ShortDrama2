package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1Lll;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class DescriptorProtos$SourceCodeInfo extends GeneratedMessageLite implements IIi {
    private static final DescriptorProtos$SourceCodeInfo DEFAULT_INSTANCE;
    public static final int LOCATION_FIELD_NUMBER = 1;
    private static volatile Li1l PARSER;
    private l1Lll.InterfaceC2088il location_ = GeneratedMessageLite.emptyProtobufList();

    public static final class IL1Iii extends GeneratedMessageLite.ILil implements IIi {
        public /* synthetic */ IL1Iii(llL1ii lll1ii) {
            this();
        }

        public IL1Iii addLocation(Location location) {
            copyOnWrite();
            ((DescriptorProtos$SourceCodeInfo) this.instance).addLocation(location);
            return this;
        }

        public IL1Iii setLocation(int i, Location location) {
            copyOnWrite();
            ((DescriptorProtos$SourceCodeInfo) this.instance).setLocation(i, location);
            return this;
        }

        private IL1Iii() {
            super(DescriptorProtos$SourceCodeInfo.DEFAULT_INSTANCE);
        }

        @Override // com.google.protobuf.IIi
        public Location getLocation(int i) {
            return ((DescriptorProtos$SourceCodeInfo) this.instance).getLocation(i);
        }

        @Override // com.google.protobuf.IIi
        public int getLocationCount() {
            return ((DescriptorProtos$SourceCodeInfo) this.instance).getLocationCount();
        }

        @Override // com.google.protobuf.IIi
        public List<Location> getLocationList() {
            return Collections.unmodifiableList(((DescriptorProtos$SourceCodeInfo) this.instance).getLocationList());
        }

        public IL1Iii addAllLocation(Iterable<? extends Location> iterable) {
            copyOnWrite();
            ((DescriptorProtos$SourceCodeInfo) this.instance).addAllLocation(iterable);
            return this;
        }

        public IL1Iii addLocation(int i, Location location) {
            copyOnWrite();
            ((DescriptorProtos$SourceCodeInfo) this.instance).addLocation(i, location);
            return this;
        }

        public IL1Iii clearLocation() {
            copyOnWrite();
            ((DescriptorProtos$SourceCodeInfo) this.instance).clearLocation();
            return this;
        }

        public IL1Iii removeLocation(int i) {
            copyOnWrite();
            ((DescriptorProtos$SourceCodeInfo) this.instance).removeLocation(i);
            return this;
        }

        public IL1Iii setLocation(int i, Location.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$SourceCodeInfo) this.instance).setLocation(i, (Location) iL1Iii.build());
            return this;
        }

        public IL1Iii addLocation(Location.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$SourceCodeInfo) this.instance).addLocation((Location) iL1Iii.build());
            return this;
        }

        public IL1Iii addLocation(int i, Location.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$SourceCodeInfo) this.instance).addLocation(i, (Location) iL1Iii.build());
            return this;
        }
    }

    public interface ILil extends iIlL1 {
        @Override // com.google.protobuf.iIlL1
        /* synthetic */ iil1 getDefaultInstanceForType();

        String getLeadingComments();

        ByteString getLeadingCommentsBytes();

        String getLeadingDetachedComments(int i);

        ByteString getLeadingDetachedCommentsBytes(int i);

        int getLeadingDetachedCommentsCount();

        List<String> getLeadingDetachedCommentsList();

        int getPath(int i);

        int getPathCount();

        List<Integer> getPathList();

        int getSpan(int i);

        int getSpanCount();

        List<Integer> getSpanList();

        String getTrailingComments();

        ByteString getTrailingCommentsBytes();

        boolean hasLeadingComments();

        boolean hasTrailingComments();

        @Override // com.google.protobuf.iIlL1
        /* synthetic */ boolean isInitialized();
    }

    public static final class Location extends GeneratedMessageLite implements ILil {
        private static final Location DEFAULT_INSTANCE;
        public static final int LEADING_COMMENTS_FIELD_NUMBER = 3;
        public static final int LEADING_DETACHED_COMMENTS_FIELD_NUMBER = 6;
        private static volatile Li1l PARSER = null;
        public static final int PATH_FIELD_NUMBER = 1;
        public static final int SPAN_FIELD_NUMBER = 2;
        public static final int TRAILING_COMMENTS_FIELD_NUMBER = 4;
        private int bitField0_;
        private int pathMemoizedSerializedSize = -1;
        private int spanMemoizedSerializedSize = -1;
        private l1Lll.IiL path_ = GeneratedMessageLite.emptyIntList();
        private l1Lll.IiL span_ = GeneratedMessageLite.emptyIntList();
        private String leadingComments_ = "";
        private String trailingComments_ = "";
        private l1Lll.InterfaceC2088il leadingDetachedComments_ = GeneratedMessageLite.emptyProtobufList();

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements ILil {
            public /* synthetic */ IL1Iii(llL1ii lll1ii) {
                this();
            }

            private IL1Iii() {
                super(Location.DEFAULT_INSTANCE);
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public String getLeadingComments() {
                return ((Location) this.instance).getLeadingComments();
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public ByteString getLeadingCommentsBytes() {
                return ((Location) this.instance).getLeadingCommentsBytes();
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public String getLeadingDetachedComments(int i) {
                return ((Location) this.instance).getLeadingDetachedComments(i);
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public ByteString getLeadingDetachedCommentsBytes(int i) {
                return ((Location) this.instance).getLeadingDetachedCommentsBytes(i);
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public int getLeadingDetachedCommentsCount() {
                return ((Location) this.instance).getLeadingDetachedCommentsCount();
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public List<String> getLeadingDetachedCommentsList() {
                return Collections.unmodifiableList(((Location) this.instance).getLeadingDetachedCommentsList());
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public int getPath(int i) {
                return ((Location) this.instance).getPath(i);
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public int getPathCount() {
                return ((Location) this.instance).getPathCount();
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public List<Integer> getPathList() {
                return Collections.unmodifiableList(((Location) this.instance).getPathList());
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public int getSpan(int i) {
                return ((Location) this.instance).getSpan(i);
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public int getSpanCount() {
                return ((Location) this.instance).getSpanCount();
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public List<Integer> getSpanList() {
                return Collections.unmodifiableList(((Location) this.instance).getSpanList());
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public String getTrailingComments() {
                return ((Location) this.instance).getTrailingComments();
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public ByteString getTrailingCommentsBytes() {
                return ((Location) this.instance).getTrailingCommentsBytes();
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public boolean hasLeadingComments() {
                return ((Location) this.instance).hasLeadingComments();
            }

            @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
            public boolean hasTrailingComments() {
                return ((Location) this.instance).hasTrailingComments();
            }

            public IL1Iii addAllLeadingDetachedComments(Iterable<String> iterable) {
                copyOnWrite();
                ((Location) this.instance).addAllLeadingDetachedComments(iterable);
                return this;
            }

            public IL1Iii addAllPath(Iterable<? extends Integer> iterable) {
                copyOnWrite();
                ((Location) this.instance).addAllPath(iterable);
                return this;
            }

            public IL1Iii addAllSpan(Iterable<? extends Integer> iterable) {
                copyOnWrite();
                ((Location) this.instance).addAllSpan(iterable);
                return this;
            }

            public IL1Iii addLeadingDetachedComments(String str) {
                copyOnWrite();
                ((Location) this.instance).addLeadingDetachedComments(str);
                return this;
            }

            public IL1Iii addLeadingDetachedCommentsBytes(ByteString byteString) {
                copyOnWrite();
                ((Location) this.instance).addLeadingDetachedCommentsBytes(byteString);
                return this;
            }

            public IL1Iii addPath(int i) {
                copyOnWrite();
                ((Location) this.instance).addPath(i);
                return this;
            }

            public IL1Iii addSpan(int i) {
                copyOnWrite();
                ((Location) this.instance).addSpan(i);
                return this;
            }

            public IL1Iii clearLeadingComments() {
                copyOnWrite();
                ((Location) this.instance).clearLeadingComments();
                return this;
            }

            public IL1Iii clearLeadingDetachedComments() {
                copyOnWrite();
                ((Location) this.instance).clearLeadingDetachedComments();
                return this;
            }

            public IL1Iii clearPath() {
                copyOnWrite();
                ((Location) this.instance).clearPath();
                return this;
            }

            public IL1Iii clearSpan() {
                copyOnWrite();
                ((Location) this.instance).clearSpan();
                return this;
            }

            public IL1Iii clearTrailingComments() {
                copyOnWrite();
                ((Location) this.instance).clearTrailingComments();
                return this;
            }

            public IL1Iii setLeadingComments(String str) {
                copyOnWrite();
                ((Location) this.instance).setLeadingComments(str);
                return this;
            }

            public IL1Iii setLeadingCommentsBytes(ByteString byteString) {
                copyOnWrite();
                ((Location) this.instance).setLeadingCommentsBytes(byteString);
                return this;
            }

            public IL1Iii setLeadingDetachedComments(int i, String str) {
                copyOnWrite();
                ((Location) this.instance).setLeadingDetachedComments(i, str);
                return this;
            }

            public IL1Iii setPath(int i, int i2) {
                copyOnWrite();
                ((Location) this.instance).setPath(i, i2);
                return this;
            }

            public IL1Iii setSpan(int i, int i2) {
                copyOnWrite();
                ((Location) this.instance).setSpan(i, i2);
                return this;
            }

            public IL1Iii setTrailingComments(String str) {
                copyOnWrite();
                ((Location) this.instance).setTrailingComments(str);
                return this;
            }

            public IL1Iii setTrailingCommentsBytes(ByteString byteString) {
                copyOnWrite();
                ((Location) this.instance).setTrailingCommentsBytes(byteString);
                return this;
            }
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static Location parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Location) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Location parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            llL1ii lll1ii = null;
            switch (llL1ii.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Location();
                case 2:
                    return new IL1Iii(lll1ii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0003\u0000\u0001'\u0002'\u0003ဈ\u0000\u0004ဈ\u0001\u0006\u001a", new Object[]{"bitField0_", "path_", "span_", "leadingComments_", "trailingComments_", "leadingDetachedComments_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (Location.class) {
                        try {
                            i1i = PARSER;
                            if (i1i == null) {
                                i1i = new GeneratedMessageLite.I1I(DEFAULT_INSTANCE);
                                PARSER = i1i;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return i1i;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Location location = new Location();
            DEFAULT_INSTANCE = location;
            GeneratedMessageLite.registerDefaultInstance(Location.class, location);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLeadingComments() {
            this.bitField0_ &= -2;
            this.leadingComments_ = getDefaultInstance().getLeadingComments();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTrailingComments() {
            this.bitField0_ &= -3;
            this.trailingComments_ = getDefaultInstance().getTrailingComments();
        }

        private void ensureLeadingDetachedCommentsIsMutable() {
            l1Lll.InterfaceC2088il interfaceC2088il = this.leadingDetachedComments_;
            if (interfaceC2088il.isModifiable()) {
                return;
            }
            this.leadingDetachedComments_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
        }

        private void ensurePathIsMutable() {
            l1Lll.IiL iiL = this.path_;
            if (iiL.isModifiable()) {
                return;
            }
            this.path_ = GeneratedMessageLite.mutableCopy(iiL);
        }

        private void ensureSpanIsMutable() {
            l1Lll.IiL iiL = this.span_;
            if (iiL.isModifiable()) {
                return;
            }
            this.span_ = GeneratedMessageLite.mutableCopy(iiL);
        }

        public static Location getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(Location location) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(location);
        }

        public static Location parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (Location) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static Location parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public String getLeadingComments() {
            return this.leadingComments_;
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public ByteString getLeadingCommentsBytes() {
            return ByteString.copyFromUtf8(this.leadingComments_);
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public String getLeadingDetachedComments(int i) {
            return (String) this.leadingDetachedComments_.get(i);
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public ByteString getLeadingDetachedCommentsBytes(int i) {
            return ByteString.copyFromUtf8((String) this.leadingDetachedComments_.get(i));
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public int getLeadingDetachedCommentsCount() {
            return this.leadingDetachedComments_.size();
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public List<String> getLeadingDetachedCommentsList() {
            return this.leadingDetachedComments_;
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public int getPath(int i) {
            return this.path_.getInt(i);
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public int getPathCount() {
            return this.path_.size();
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public List<Integer> getPathList() {
            return this.path_;
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public int getSpan(int i) {
            return this.span_.getInt(i);
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public int getSpanCount() {
            return this.span_.size();
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public List<Integer> getSpanList() {
            return this.span_;
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public String getTrailingComments() {
            return this.trailingComments_;
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public ByteString getTrailingCommentsBytes() {
            return ByteString.copyFromUtf8(this.trailingComments_);
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public boolean hasLeadingComments() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.DescriptorProtos$SourceCodeInfo.ILil
        public boolean hasTrailingComments() {
            return (this.bitField0_ & 2) != 0;
        }

        private Location() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllLeadingDetachedComments(Iterable<String> iterable) {
            ensureLeadingDetachedCommentsIsMutable();
            com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.leadingDetachedComments_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllPath(Iterable<? extends Integer> iterable) {
            ensurePathIsMutable();
            com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.path_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllSpan(Iterable<? extends Integer> iterable) {
            ensureSpanIsMutable();
            com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.span_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addLeadingDetachedComments(String str) {
            str.getClass();
            ensureLeadingDetachedCommentsIsMutable();
            this.leadingDetachedComments_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addLeadingDetachedCommentsBytes(ByteString byteString) {
            ensureLeadingDetachedCommentsIsMutable();
            this.leadingDetachedComments_.add(byteString.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPath(int i) {
            ensurePathIsMutable();
            this.path_.addInt(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addSpan(int i) {
            ensureSpanIsMutable();
            this.span_.addInt(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLeadingDetachedComments() {
            this.leadingDetachedComments_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPath() {
            this.path_ = GeneratedMessageLite.emptyIntList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSpan() {
            this.span_ = GeneratedMessageLite.emptyIntList();
        }

        public static Location parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLeadingComments(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.leadingComments_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLeadingCommentsBytes(ByteString byteString) {
            this.leadingComments_ = byteString.toStringUtf8();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLeadingDetachedComments(int i, String str) {
            str.getClass();
            ensureLeadingDetachedCommentsIsMutable();
            this.leadingDetachedComments_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPath(int i, int i2) {
            ensurePathIsMutable();
            this.path_.setInt(i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSpan(int i, int i2) {
            ensureSpanIsMutable();
            this.span_.setInt(i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTrailingComments(String str) {
            str.getClass();
            this.bitField0_ |= 2;
            this.trailingComments_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTrailingCommentsBytes(ByteString byteString) {
            this.trailingComments_ = byteString.toStringUtf8();
            this.bitField0_ |= 2;
        }

        public static Location parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static Location parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Location parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static Location parseFrom(InputStream inputStream) throws IOException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Location parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static Location parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static Location parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (Location) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLocation(Location location) {
        location.getClass();
        ensureLocationIsMutable();
        this.location_.add(location);
    }

    public static IL1Iii newBuilder() {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
    }

    public static DescriptorProtos$SourceCodeInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Li1l i1i;
        llL1ii lll1ii = null;
        switch (llL1ii.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new DescriptorProtos$SourceCodeInfo();
            case 2:
                return new IL1Iii(lll1ii);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"location_", Location.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Li1l li1l = PARSER;
                if (li1l != null) {
                    return li1l;
                }
                synchronized (DescriptorProtos$SourceCodeInfo.class) {
                    try {
                        i1i = PARSER;
                        if (i1i == null) {
                            i1i = new GeneratedMessageLite.I1I(DEFAULT_INSTANCE);
                            PARSER = i1i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return i1i;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    static {
        DescriptorProtos$SourceCodeInfo descriptorProtos$SourceCodeInfo = new DescriptorProtos$SourceCodeInfo();
        DEFAULT_INSTANCE = descriptorProtos$SourceCodeInfo;
        GeneratedMessageLite.registerDefaultInstance(DescriptorProtos$SourceCodeInfo.class, descriptorProtos$SourceCodeInfo);
    }

    private void ensureLocationIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.location_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.location_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    public static DescriptorProtos$SourceCodeInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IL1Iii newBuilder(DescriptorProtos$SourceCodeInfo descriptorProtos$SourceCodeInfo) {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder(descriptorProtos$SourceCodeInfo);
    }

    public static DescriptorProtos$SourceCodeInfo parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
    }

    public static Li1l parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.IIi
    public Location getLocation(int i) {
        return (Location) this.location_.get(i);
    }

    @Override // com.google.protobuf.IIi
    public int getLocationCount() {
        return this.location_.size();
    }

    @Override // com.google.protobuf.IIi
    public List<Location> getLocationList() {
        return this.location_;
    }

    public ILil getLocationOrBuilder(int i) {
        return (ILil) this.location_.get(i);
    }

    public List<? extends ILil> getLocationOrBuilderList() {
        return this.location_;
    }

    private DescriptorProtos$SourceCodeInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllLocation(Iterable<? extends Location> iterable) {
        ensureLocationIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.location_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLocation() {
        this.location_ = GeneratedMessageLite.emptyProtobufList();
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeLocation(int i) {
        ensureLocationIsMutable();
        this.location_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLocation(int i, Location location) {
        location.getClass();
        ensureLocationIsMutable();
        this.location_.set(i, location);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLocation(int i, Location location) {
        location.getClass();
        ensureLocationIsMutable();
        this.location_.add(i, location);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
    }
}
