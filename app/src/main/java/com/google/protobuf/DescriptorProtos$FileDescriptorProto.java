package com.google.protobuf;

import com.google.protobuf.DescriptorProtos$DescriptorProto;
import com.google.protobuf.DescriptorProtos$EnumDescriptorProto;
import com.google.protobuf.DescriptorProtos$FieldDescriptorProto;
import com.google.protobuf.DescriptorProtos$FileOptions;
import com.google.protobuf.DescriptorProtos$ServiceDescriptorProto;
import com.google.protobuf.DescriptorProtos$SourceCodeInfo;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1Lll;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class DescriptorProtos$FileDescriptorProto extends GeneratedMessageLite implements InterfaceC21031 {
    private static final DescriptorProtos$FileDescriptorProto DEFAULT_INSTANCE;
    public static final int DEPENDENCY_FIELD_NUMBER = 3;
    public static final int ENUM_TYPE_FIELD_NUMBER = 5;
    public static final int EXTENSION_FIELD_NUMBER = 7;
    public static final int MESSAGE_TYPE_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 8;
    public static final int PACKAGE_FIELD_NUMBER = 2;
    private static volatile Li1l PARSER = null;
    public static final int PUBLIC_DEPENDENCY_FIELD_NUMBER = 10;
    public static final int SERVICE_FIELD_NUMBER = 6;
    public static final int SOURCE_CODE_INFO_FIELD_NUMBER = 9;
    public static final int SYNTAX_FIELD_NUMBER = 12;
    public static final int WEAK_DEPENDENCY_FIELD_NUMBER = 11;
    private int bitField0_;
    private DescriptorProtos$FileOptions options_;
    private DescriptorProtos$SourceCodeInfo sourceCodeInfo_;
    private byte memoizedIsInitialized = 2;
    private String name_ = "";
    private String package_ = "";
    private l1Lll.InterfaceC2088il dependency_ = GeneratedMessageLite.emptyProtobufList();
    private l1Lll.IiL publicDependency_ = GeneratedMessageLite.emptyIntList();
    private l1Lll.IiL weakDependency_ = GeneratedMessageLite.emptyIntList();
    private l1Lll.InterfaceC2088il messageType_ = GeneratedMessageLite.emptyProtobufList();
    private l1Lll.InterfaceC2088il enumType_ = GeneratedMessageLite.emptyProtobufList();
    private l1Lll.InterfaceC2088il service_ = GeneratedMessageLite.emptyProtobufList();
    private l1Lll.InterfaceC2088il extension_ = GeneratedMessageLite.emptyProtobufList();
    private String syntax_ = "";

    public static final class IL1Iii extends GeneratedMessageLite.ILil implements InterfaceC21031 {
        public /* synthetic */ IL1Iii(llL1ii lll1ii) {
            this();
        }

        public IL1Iii addEnumType(DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addEnumType(descriptorProtos$EnumDescriptorProto);
            return this;
        }

        public IL1Iii addExtension(DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addExtension(descriptorProtos$FieldDescriptorProto);
            return this;
        }

        public IL1Iii addMessageType(DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addMessageType(descriptorProtos$DescriptorProto);
            return this;
        }

        public IL1Iii addService(DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addService(descriptorProtos$ServiceDescriptorProto);
            return this;
        }

        public IL1Iii setEnumType(int i, DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setEnumType(i, descriptorProtos$EnumDescriptorProto);
            return this;
        }

        public IL1Iii setExtension(int i, DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setExtension(i, descriptorProtos$FieldDescriptorProto);
            return this;
        }

        public IL1Iii setMessageType(int i, DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setMessageType(i, descriptorProtos$DescriptorProto);
            return this;
        }

        public IL1Iii setOptions(DescriptorProtos$FileOptions descriptorProtos$FileOptions) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setOptions(descriptorProtos$FileOptions);
            return this;
        }

        public IL1Iii setService(int i, DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setService(i, descriptorProtos$ServiceDescriptorProto);
            return this;
        }

        public IL1Iii setSourceCodeInfo(DescriptorProtos$SourceCodeInfo descriptorProtos$SourceCodeInfo) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setSourceCodeInfo(descriptorProtos$SourceCodeInfo);
            return this;
        }

        private IL1Iii() {
            super(DescriptorProtos$FileDescriptorProto.DEFAULT_INSTANCE);
        }

        @Override // com.google.protobuf.InterfaceC21031
        public String getDependency(int i) {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getDependency(i);
        }

        @Override // com.google.protobuf.InterfaceC21031
        public ByteString getDependencyBytes(int i) {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getDependencyBytes(i);
        }

        @Override // com.google.protobuf.InterfaceC21031
        public int getDependencyCount() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getDependencyCount();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public List<String> getDependencyList() {
            return Collections.unmodifiableList(((DescriptorProtos$FileDescriptorProto) this.instance).getDependencyList());
        }

        @Override // com.google.protobuf.InterfaceC21031
        public DescriptorProtos$EnumDescriptorProto getEnumType(int i) {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getEnumType(i);
        }

        @Override // com.google.protobuf.InterfaceC21031
        public int getEnumTypeCount() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getEnumTypeCount();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public List<DescriptorProtos$EnumDescriptorProto> getEnumTypeList() {
            return Collections.unmodifiableList(((DescriptorProtos$FileDescriptorProto) this.instance).getEnumTypeList());
        }

        @Override // com.google.protobuf.InterfaceC21031
        public DescriptorProtos$FieldDescriptorProto getExtension(int i) {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getExtension(i);
        }

        @Override // com.google.protobuf.InterfaceC21031
        public int getExtensionCount() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getExtensionCount();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public List<DescriptorProtos$FieldDescriptorProto> getExtensionList() {
            return Collections.unmodifiableList(((DescriptorProtos$FileDescriptorProto) this.instance).getExtensionList());
        }

        @Override // com.google.protobuf.InterfaceC21031
        public DescriptorProtos$DescriptorProto getMessageType(int i) {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getMessageType(i);
        }

        @Override // com.google.protobuf.InterfaceC21031
        public int getMessageTypeCount() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getMessageTypeCount();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public List<DescriptorProtos$DescriptorProto> getMessageTypeList() {
            return Collections.unmodifiableList(((DescriptorProtos$FileDescriptorProto) this.instance).getMessageTypeList());
        }

        @Override // com.google.protobuf.InterfaceC21031
        public String getName() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getName();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public ByteString getNameBytes() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getNameBytes();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public DescriptorProtos$FileOptions getOptions() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getOptions();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public String getPackage() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getPackage();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public ByteString getPackageBytes() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getPackageBytes();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public int getPublicDependency(int i) {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getPublicDependency(i);
        }

        @Override // com.google.protobuf.InterfaceC21031
        public int getPublicDependencyCount() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getPublicDependencyCount();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public List<Integer> getPublicDependencyList() {
            return Collections.unmodifiableList(((DescriptorProtos$FileDescriptorProto) this.instance).getPublicDependencyList());
        }

        @Override // com.google.protobuf.InterfaceC21031
        public DescriptorProtos$ServiceDescriptorProto getService(int i) {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getService(i);
        }

        @Override // com.google.protobuf.InterfaceC21031
        public int getServiceCount() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getServiceCount();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public List<DescriptorProtos$ServiceDescriptorProto> getServiceList() {
            return Collections.unmodifiableList(((DescriptorProtos$FileDescriptorProto) this.instance).getServiceList());
        }

        @Override // com.google.protobuf.InterfaceC21031
        public DescriptorProtos$SourceCodeInfo getSourceCodeInfo() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getSourceCodeInfo();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public String getSyntax() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getSyntax();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public ByteString getSyntaxBytes() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getSyntaxBytes();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public int getWeakDependency(int i) {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getWeakDependency(i);
        }

        @Override // com.google.protobuf.InterfaceC21031
        public int getWeakDependencyCount() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).getWeakDependencyCount();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public List<Integer> getWeakDependencyList() {
            return Collections.unmodifiableList(((DescriptorProtos$FileDescriptorProto) this.instance).getWeakDependencyList());
        }

        @Override // com.google.protobuf.InterfaceC21031
        public boolean hasName() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).hasName();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public boolean hasOptions() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).hasOptions();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public boolean hasPackage() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).hasPackage();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public boolean hasSourceCodeInfo() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).hasSourceCodeInfo();
        }

        @Override // com.google.protobuf.InterfaceC21031
        public boolean hasSyntax() {
            return ((DescriptorProtos$FileDescriptorProto) this.instance).hasSyntax();
        }

        public IL1Iii addAllDependency(Iterable<String> iterable) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addAllDependency(iterable);
            return this;
        }

        public IL1Iii addAllEnumType(Iterable<? extends DescriptorProtos$EnumDescriptorProto> iterable) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addAllEnumType(iterable);
            return this;
        }

        public IL1Iii addAllExtension(Iterable<? extends DescriptorProtos$FieldDescriptorProto> iterable) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addAllExtension(iterable);
            return this;
        }

        public IL1Iii addAllMessageType(Iterable<? extends DescriptorProtos$DescriptorProto> iterable) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addAllMessageType(iterable);
            return this;
        }

        public IL1Iii addAllPublicDependency(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addAllPublicDependency(iterable);
            return this;
        }

        public IL1Iii addAllService(Iterable<? extends DescriptorProtos$ServiceDescriptorProto> iterable) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addAllService(iterable);
            return this;
        }

        public IL1Iii addAllWeakDependency(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addAllWeakDependency(iterable);
            return this;
        }

        public IL1Iii addDependency(String str) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addDependency(str);
            return this;
        }

        public IL1Iii addDependencyBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addDependencyBytes(byteString);
            return this;
        }

        public IL1Iii addEnumType(int i, DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addEnumType(i, descriptorProtos$EnumDescriptorProto);
            return this;
        }

        public IL1Iii addExtension(int i, DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addExtension(i, descriptorProtos$FieldDescriptorProto);
            return this;
        }

        public IL1Iii addMessageType(int i, DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addMessageType(i, descriptorProtos$DescriptorProto);
            return this;
        }

        public IL1Iii addPublicDependency(int i) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addPublicDependency(i);
            return this;
        }

        public IL1Iii addService(int i, DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addService(i, descriptorProtos$ServiceDescriptorProto);
            return this;
        }

        public IL1Iii addWeakDependency(int i) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addWeakDependency(i);
            return this;
        }

        public IL1Iii clearDependency() {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).clearDependency();
            return this;
        }

        public IL1Iii clearEnumType() {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).clearEnumType();
            return this;
        }

        public IL1Iii clearExtension() {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).clearExtension();
            return this;
        }

        public IL1Iii clearMessageType() {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).clearMessageType();
            return this;
        }

        public IL1Iii clearName() {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).clearName();
            return this;
        }

        public IL1Iii clearOptions() {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).clearOptions();
            return this;
        }

        public IL1Iii clearPackage() {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).clearPackage();
            return this;
        }

        public IL1Iii clearPublicDependency() {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).clearPublicDependency();
            return this;
        }

        public IL1Iii clearService() {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).clearService();
            return this;
        }

        public IL1Iii clearSourceCodeInfo() {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).clearSourceCodeInfo();
            return this;
        }

        public IL1Iii clearSyntax() {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).clearSyntax();
            return this;
        }

        public IL1Iii clearWeakDependency() {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).clearWeakDependency();
            return this;
        }

        public IL1Iii mergeOptions(DescriptorProtos$FileOptions descriptorProtos$FileOptions) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).mergeOptions(descriptorProtos$FileOptions);
            return this;
        }

        public IL1Iii mergeSourceCodeInfo(DescriptorProtos$SourceCodeInfo descriptorProtos$SourceCodeInfo) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).mergeSourceCodeInfo(descriptorProtos$SourceCodeInfo);
            return this;
        }

        public IL1Iii removeEnumType(int i) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).removeEnumType(i);
            return this;
        }

        public IL1Iii removeExtension(int i) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).removeExtension(i);
            return this;
        }

        public IL1Iii removeMessageType(int i) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).removeMessageType(i);
            return this;
        }

        public IL1Iii removeService(int i) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).removeService(i);
            return this;
        }

        public IL1Iii setDependency(int i, String str) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setDependency(i, str);
            return this;
        }

        public IL1Iii setEnumType(int i, DescriptorProtos$EnumDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setEnumType(i, (DescriptorProtos$EnumDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii setExtension(int i, DescriptorProtos$FieldDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setExtension(i, (DescriptorProtos$FieldDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii setMessageType(int i, DescriptorProtos$DescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setMessageType(i, (DescriptorProtos$DescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii setName(String str) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setName(str);
            return this;
        }

        public IL1Iii setNameBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setNameBytes(byteString);
            return this;
        }

        public IL1Iii setOptions(DescriptorProtos$FileOptions.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setOptions((DescriptorProtos$FileOptions) iL1Iii.build());
            return this;
        }

        public IL1Iii setPackage(String str) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setPackage(str);
            return this;
        }

        public IL1Iii setPackageBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setPackageBytes(byteString);
            return this;
        }

        public IL1Iii setPublicDependency(int i, int i2) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setPublicDependency(i, i2);
            return this;
        }

        public IL1Iii setService(int i, DescriptorProtos$ServiceDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setService(i, (DescriptorProtos$ServiceDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii setSourceCodeInfo(DescriptorProtos$SourceCodeInfo.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setSourceCodeInfo((DescriptorProtos$SourceCodeInfo) iL1Iii.build());
            return this;
        }

        public IL1Iii setSyntax(String str) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setSyntax(str);
            return this;
        }

        public IL1Iii setSyntaxBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setSyntaxBytes(byteString);
            return this;
        }

        public IL1Iii setWeakDependency(int i, int i2) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).setWeakDependency(i, i2);
            return this;
        }

        public IL1Iii addEnumType(DescriptorProtos$EnumDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addEnumType((DescriptorProtos$EnumDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addExtension(DescriptorProtos$FieldDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addExtension((DescriptorProtos$FieldDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addMessageType(DescriptorProtos$DescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addMessageType((DescriptorProtos$DescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addService(DescriptorProtos$ServiceDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addService((DescriptorProtos$ServiceDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addEnumType(int i, DescriptorProtos$EnumDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addEnumType(i, (DescriptorProtos$EnumDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addExtension(int i, DescriptorProtos$FieldDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addExtension(i, (DescriptorProtos$FieldDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addMessageType(int i, DescriptorProtos$DescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addMessageType(i, (DescriptorProtos$DescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addService(int i, DescriptorProtos$ServiceDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$FileDescriptorProto) this.instance).addService(i, (DescriptorProtos$ServiceDescriptorProto) iL1Iii.build());
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEnumType(DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto) {
        descriptorProtos$EnumDescriptorProto.getClass();
        ensureEnumTypeIsMutable();
        this.enumType_.add(descriptorProtos$EnumDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addExtension(DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
        descriptorProtos$FieldDescriptorProto.getClass();
        ensureExtensionIsMutable();
        this.extension_.add(descriptorProtos$FieldDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMessageType(DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto) {
        descriptorProtos$DescriptorProto.getClass();
        ensureMessageTypeIsMutable();
        this.messageType_.add(descriptorProtos$DescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addService(DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto) {
        descriptorProtos$ServiceDescriptorProto.getClass();
        ensureServiceIsMutable();
        this.service_.add(descriptorProtos$ServiceDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOptions() {
        this.options_ = null;
        this.bitField0_ &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSourceCodeInfo() {
        this.sourceCodeInfo_ = null;
        this.bitField0_ &= -9;
    }

    public static IL1Iii newBuilder() {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
    }

    public static DescriptorProtos$FileDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Li1l i1i;
        llL1ii lll1ii = null;
        switch (llL1ii.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new DescriptorProtos$FileDescriptorProto();
            case 2:
                return new IL1Iii(lll1ii);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0007\u0005\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004Л\u0005Л\u0006Л\u0007Л\bᐉ\u0002\tဉ\u0003\n\u0016\u000b\u0016\fဈ\u0004", new Object[]{"bitField0_", "name_", "package_", "dependency_", "messageType_", DescriptorProtos$DescriptorProto.class, "enumType_", DescriptorProtos$EnumDescriptorProto.class, "service_", DescriptorProtos$ServiceDescriptorProto.class, "extension_", DescriptorProtos$FieldDescriptorProto.class, "options_", "sourceCodeInfo_", "publicDependency_", "weakDependency_", "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Li1l li1l = PARSER;
                if (li1l != null) {
                    return li1l;
                }
                synchronized (DescriptorProtos$FileDescriptorProto.class) {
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
                return Byte.valueOf(this.memoizedIsInitialized);
            case 7:
                this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    static {
        DescriptorProtos$FileDescriptorProto descriptorProtos$FileDescriptorProto = new DescriptorProtos$FileDescriptorProto();
        DEFAULT_INSTANCE = descriptorProtos$FileDescriptorProto;
        GeneratedMessageLite.registerDefaultInstance(DescriptorProtos$FileDescriptorProto.class, descriptorProtos$FileDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.bitField0_ &= -2;
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPackage() {
        this.bitField0_ &= -3;
        this.package_ = getDefaultInstance().getPackage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSyntax() {
        this.bitField0_ &= -17;
        this.syntax_ = getDefaultInstance().getSyntax();
    }

    private void ensureDependencyIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.dependency_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.dependency_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    private void ensureEnumTypeIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.enumType_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.enumType_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    private void ensureExtensionIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.extension_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.extension_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    private void ensureMessageTypeIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.messageType_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.messageType_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    private void ensurePublicDependencyIsMutable() {
        l1Lll.IiL iiL = this.publicDependency_;
        if (iiL.isModifiable()) {
            return;
        }
        this.publicDependency_ = GeneratedMessageLite.mutableCopy(iiL);
    }

    private void ensureServiceIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.service_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.service_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    private void ensureWeakDependencyIsMutable() {
        l1Lll.IiL iiL = this.weakDependency_;
        if (iiL.isModifiable()) {
            return;
        }
        this.weakDependency_ = GeneratedMessageLite.mutableCopy(iiL);
    }

    public static DescriptorProtos$FileDescriptorProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IL1Iii newBuilder(DescriptorProtos$FileDescriptorProto descriptorProtos$FileDescriptorProto) {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder(descriptorProtos$FileDescriptorProto);
    }

    public static DescriptorProtos$FileDescriptorProto parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
    }

    public static Li1l parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.InterfaceC21031
    public String getDependency(int i) {
        return (String) this.dependency_.get(i);
    }

    @Override // com.google.protobuf.InterfaceC21031
    public ByteString getDependencyBytes(int i) {
        return ByteString.copyFromUtf8((String) this.dependency_.get(i));
    }

    @Override // com.google.protobuf.InterfaceC21031
    public int getDependencyCount() {
        return this.dependency_.size();
    }

    @Override // com.google.protobuf.InterfaceC21031
    public List<String> getDependencyList() {
        return this.dependency_;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public DescriptorProtos$EnumDescriptorProto getEnumType(int i) {
        return (DescriptorProtos$EnumDescriptorProto) this.enumType_.get(i);
    }

    @Override // com.google.protobuf.InterfaceC21031
    public int getEnumTypeCount() {
        return this.enumType_.size();
    }

    @Override // com.google.protobuf.InterfaceC21031
    public List<DescriptorProtos$EnumDescriptorProto> getEnumTypeList() {
        return this.enumType_;
    }

    public iIi1 getEnumTypeOrBuilder(int i) {
        return (iIi1) this.enumType_.get(i);
    }

    public List<? extends iIi1> getEnumTypeOrBuilderList() {
        return this.enumType_;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public DescriptorProtos$FieldDescriptorProto getExtension(int i) {
        return (DescriptorProtos$FieldDescriptorProto) this.extension_.get(i);
    }

    @Override // com.google.protobuf.InterfaceC21031
    public int getExtensionCount() {
        return this.extension_.size();
    }

    @Override // com.google.protobuf.InterfaceC21031
    public List<DescriptorProtos$FieldDescriptorProto> getExtensionList() {
        return this.extension_;
    }

    public llliI getExtensionOrBuilder(int i) {
        return (llliI) this.extension_.get(i);
    }

    public List<? extends llliI> getExtensionOrBuilderList() {
        return this.extension_;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public DescriptorProtos$DescriptorProto getMessageType(int i) {
        return (DescriptorProtos$DescriptorProto) this.messageType_.get(i);
    }

    @Override // com.google.protobuf.InterfaceC21031
    public int getMessageTypeCount() {
        return this.messageType_.size();
    }

    @Override // com.google.protobuf.InterfaceC21031
    public List<DescriptorProtos$DescriptorProto> getMessageTypeList() {
        return this.messageType_;
    }

    public lIlii getMessageTypeOrBuilder(int i) {
        return (lIlii) this.messageType_.get(i);
    }

    public List<? extends lIlii> getMessageTypeOrBuilderList() {
        return this.messageType_;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public String getName() {
        return this.name_;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    @Override // com.google.protobuf.InterfaceC21031
    public DescriptorProtos$FileOptions getOptions() {
        DescriptorProtos$FileOptions descriptorProtos$FileOptions = this.options_;
        return descriptorProtos$FileOptions == null ? DescriptorProtos$FileOptions.getDefaultInstance() : descriptorProtos$FileOptions;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public String getPackage() {
        return this.package_;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public ByteString getPackageBytes() {
        return ByteString.copyFromUtf8(this.package_);
    }

    @Override // com.google.protobuf.InterfaceC21031
    public int getPublicDependency(int i) {
        return this.publicDependency_.getInt(i);
    }

    @Override // com.google.protobuf.InterfaceC21031
    public int getPublicDependencyCount() {
        return this.publicDependency_.size();
    }

    @Override // com.google.protobuf.InterfaceC21031
    public List<Integer> getPublicDependencyList() {
        return this.publicDependency_;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public DescriptorProtos$ServiceDescriptorProto getService(int i) {
        return (DescriptorProtos$ServiceDescriptorProto) this.service_.get(i);
    }

    @Override // com.google.protobuf.InterfaceC21031
    public int getServiceCount() {
        return this.service_.size();
    }

    @Override // com.google.protobuf.InterfaceC21031
    public List<DescriptorProtos$ServiceDescriptorProto> getServiceList() {
        return this.service_;
    }

    public L1l getServiceOrBuilder(int i) {
        return (L1l) this.service_.get(i);
    }

    public List<? extends L1l> getServiceOrBuilderList() {
        return this.service_;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public DescriptorProtos$SourceCodeInfo getSourceCodeInfo() {
        DescriptorProtos$SourceCodeInfo descriptorProtos$SourceCodeInfo = this.sourceCodeInfo_;
        return descriptorProtos$SourceCodeInfo == null ? DescriptorProtos$SourceCodeInfo.getDefaultInstance() : descriptorProtos$SourceCodeInfo;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public String getSyntax() {
        return this.syntax_;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public ByteString getSyntaxBytes() {
        return ByteString.copyFromUtf8(this.syntax_);
    }

    @Override // com.google.protobuf.InterfaceC21031
    public int getWeakDependency(int i) {
        return this.weakDependency_.getInt(i);
    }

    @Override // com.google.protobuf.InterfaceC21031
    public int getWeakDependencyCount() {
        return this.weakDependency_.size();
    }

    @Override // com.google.protobuf.InterfaceC21031
    public List<Integer> getWeakDependencyList() {
        return this.weakDependency_;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public boolean hasName() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public boolean hasOptions() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public boolean hasPackage() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public boolean hasSourceCodeInfo() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.protobuf.InterfaceC21031
    public boolean hasSyntax() {
        return (this.bitField0_ & 16) != 0;
    }

    private DescriptorProtos$FileDescriptorProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDependency(Iterable<String> iterable) {
        ensureDependencyIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.dependency_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllEnumType(Iterable<? extends DescriptorProtos$EnumDescriptorProto> iterable) {
        ensureEnumTypeIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.enumType_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllExtension(Iterable<? extends DescriptorProtos$FieldDescriptorProto> iterable) {
        ensureExtensionIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.extension_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllMessageType(Iterable<? extends DescriptorProtos$DescriptorProto> iterable) {
        ensureMessageTypeIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.messageType_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllPublicDependency(Iterable<? extends Integer> iterable) {
        ensurePublicDependencyIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.publicDependency_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllService(Iterable<? extends DescriptorProtos$ServiceDescriptorProto> iterable) {
        ensureServiceIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.service_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllWeakDependency(Iterable<? extends Integer> iterable) {
        ensureWeakDependencyIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.weakDependency_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDependency(String str) {
        str.getClass();
        ensureDependencyIsMutable();
        this.dependency_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDependencyBytes(ByteString byteString) {
        ensureDependencyIsMutable();
        this.dependency_.add(byteString.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPublicDependency(int i) {
        ensurePublicDependencyIsMutable();
        this.publicDependency_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWeakDependency(int i) {
        ensureWeakDependencyIsMutable();
        this.weakDependency_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDependency() {
        this.dependency_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEnumType() {
        this.enumType_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtension() {
        this.extension_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMessageType() {
        this.messageType_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPublicDependency() {
        this.publicDependency_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearService() {
        this.service_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWeakDependency() {
        this.weakDependency_ = GeneratedMessageLite.emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOptions(DescriptorProtos$FileOptions descriptorProtos$FileOptions) {
        descriptorProtos$FileOptions.getClass();
        DescriptorProtos$FileOptions descriptorProtos$FileOptions2 = this.options_;
        if (descriptorProtos$FileOptions2 != null && descriptorProtos$FileOptions2 != DescriptorProtos$FileOptions.getDefaultInstance()) {
            this.options_ = (DescriptorProtos$FileOptions) ((DescriptorProtos$FileOptions.IL1Iii) DescriptorProtos$FileOptions.newBuilder(this.options_).mergeFrom((GeneratedMessageLite) descriptorProtos$FileOptions)).buildPartial();
        } else {
            this.options_ = descriptorProtos$FileOptions;
        }
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSourceCodeInfo(DescriptorProtos$SourceCodeInfo descriptorProtos$SourceCodeInfo) {
        descriptorProtos$SourceCodeInfo.getClass();
        DescriptorProtos$SourceCodeInfo descriptorProtos$SourceCodeInfo2 = this.sourceCodeInfo_;
        if (descriptorProtos$SourceCodeInfo2 != null && descriptorProtos$SourceCodeInfo2 != DescriptorProtos$SourceCodeInfo.getDefaultInstance()) {
            this.sourceCodeInfo_ = (DescriptorProtos$SourceCodeInfo) ((DescriptorProtos$SourceCodeInfo.IL1Iii) DescriptorProtos$SourceCodeInfo.newBuilder(this.sourceCodeInfo_).mergeFrom((GeneratedMessageLite) descriptorProtos$SourceCodeInfo)).buildPartial();
        } else {
            this.sourceCodeInfo_ = descriptorProtos$SourceCodeInfo;
        }
        this.bitField0_ |= 8;
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeEnumType(int i) {
        ensureEnumTypeIsMutable();
        this.enumType_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeExtension(int i) {
        ensureExtensionIsMutable();
        this.extension_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeMessageType(int i) {
        ensureMessageTypeIsMutable();
        this.messageType_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeService(int i) {
        ensureServiceIsMutable();
        this.service_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDependency(int i, String str) {
        str.getClass();
        ensureDependencyIsMutable();
        this.dependency_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnumType(int i, DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto) {
        descriptorProtos$EnumDescriptorProto.getClass();
        ensureEnumTypeIsMutable();
        this.enumType_.set(i, descriptorProtos$EnumDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtension(int i, DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
        descriptorProtos$FieldDescriptorProto.getClass();
        ensureExtensionIsMutable();
        this.extension_.set(i, descriptorProtos$FieldDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessageType(int i, DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto) {
        descriptorProtos$DescriptorProto.getClass();
        ensureMessageTypeIsMutable();
        this.messageType_.set(i, descriptorProtos$DescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ByteString byteString) {
        this.name_ = byteString.toStringUtf8();
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOptions(DescriptorProtos$FileOptions descriptorProtos$FileOptions) {
        descriptorProtos$FileOptions.getClass();
        this.options_ = descriptorProtos$FileOptions;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPackage(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.package_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPackageBytes(ByteString byteString) {
        this.package_ = byteString.toStringUtf8();
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPublicDependency(int i, int i2) {
        ensurePublicDependencyIsMutable();
        this.publicDependency_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setService(int i, DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto) {
        descriptorProtos$ServiceDescriptorProto.getClass();
        ensureServiceIsMutable();
        this.service_.set(i, descriptorProtos$ServiceDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSourceCodeInfo(DescriptorProtos$SourceCodeInfo descriptorProtos$SourceCodeInfo) {
        descriptorProtos$SourceCodeInfo.getClass();
        this.sourceCodeInfo_ = descriptorProtos$SourceCodeInfo;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSyntax(String str) {
        str.getClass();
        this.bitField0_ |= 16;
        this.syntax_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSyntaxBytes(ByteString byteString) {
        this.syntax_ = byteString.toStringUtf8();
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWeakDependency(int i, int i2) {
        ensureWeakDependencyIsMutable();
        this.weakDependency_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEnumType(int i, DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto) {
        descriptorProtos$EnumDescriptorProto.getClass();
        ensureEnumTypeIsMutable();
        this.enumType_.add(i, descriptorProtos$EnumDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addExtension(int i, DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
        descriptorProtos$FieldDescriptorProto.getClass();
        ensureExtensionIsMutable();
        this.extension_.add(i, descriptorProtos$FieldDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMessageType(int i, DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto) {
        descriptorProtos$DescriptorProto.getClass();
        ensureMessageTypeIsMutable();
        this.messageType_.add(i, descriptorProtos$DescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addService(int i, DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto) {
        descriptorProtos$ServiceDescriptorProto.getClass();
        ensureServiceIsMutable();
        this.service_.add(i, descriptorProtos$ServiceDescriptorProto);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
    }
}
