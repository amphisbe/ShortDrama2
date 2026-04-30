package L1iI1;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import org.apache.commons.io.IOUtils;
import p237i11i.iILLL1;

/* JADX INFO: renamed from: L1iI1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class IL {

    /* JADX INFO: renamed from: L1iI1.I丨L$ILil */
    public static final class ILil implements Comparator {
        public ILil() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return ILil(file.lastModified(), file2.lastModified());
        }

        public final int ILil(long j, long j2) {
            return Long.compare(j, j2);
        }
    }

    public static List IL1Iii(File file) {
        LinkedList linkedList = new LinkedList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return linkedList;
        }
        List listAsList = Arrays.asList(fileArrListFiles);
        Collections.sort(listAsList, new ILil());
        return listAsList;
    }

    public static void I1I(File file) throws IOException {
        long length = file.length();
        if (length == 0) {
            m1642IL(file);
            return;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
        long j = length - 1;
        randomAccessFile.seek(j);
        byte b = randomAccessFile.readByte();
        randomAccessFile.seek(j);
        randomAccessFile.write(b);
        randomAccessFile.close();
    }

    public static void ILil(File file) throws IOException {
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new IOException("File " + file + " is not directory!");
            }
            return;
        }
        if (file.mkdirs()) {
        } else {
            throw new IOException(String.format("Directory %s can't be created", file.getAbsolutePath()));
        }
    }

    public static void Ilil(File file) throws IOException {
        if (file.exists()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!file.setLastModified(jCurrentTimeMillis)) {
                I1I(file);
                if (file.lastModified() < jCurrentTimeMillis) {
                    iILLL1.m16357iILLL1("Last modified date {} is not set for file {}", new Date(file.lastModified()).toString() + IOUtils.LINE_SEPARATOR_UNIX + file.getAbsolutePath());
                }
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m1642IL(File file) throws IOException {
        if (file.delete() && file.createNewFile()) {
            return;
        }
        throw new IOException("Error recreate zero-size file " + file);
    }
}
