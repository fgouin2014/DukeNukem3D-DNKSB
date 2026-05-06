package org.apache.commons.io.input;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public class Tailer implements Runnable {
    private final long delay;
    private final boolean end;
    private final File file;
    private final TailerListener listener;
    private volatile boolean run;

    public Tailer(File file, TailerListener listener) {
        this(file, listener, 1000L);
    }

    public Tailer(File file, TailerListener listener, long delay) {
        this(file, listener, 1000L, false);
    }

    public Tailer(File file, TailerListener listener, long delay, boolean end) {
        this.run = true;
        this.file = file;
        this.delay = delay;
        this.end = end;
        this.listener = listener;
        listener.init(this);
    }

    public static Tailer create(File file, TailerListener listener, long delay, boolean end) {
        Tailer tailer = new Tailer(file, listener, delay, end);
        Thread thread = new Thread(tailer);
        thread.setDaemon(true);
        thread.start();
        return tailer;
    }

    public static Tailer create(File file, TailerListener listener, long delay) {
        return create(file, listener, delay, false);
    }

    public static Tailer create(File file, TailerListener listener) {
        return create(file, listener, 1000L, false);
    }

    public File getFile() {
        return this.file;
    }

    public long getDelay() {
        return this.delay;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        RandomAccessFile reader;
        RandomAccessFile reader2 = null;
        long last = 0;
        long position = 0;
        while (true) {
            try {
                reader = reader2;
                if (!this.run || reader != null) {
                    break;
                }
                try {
                    reader2 = new RandomAccessFile(this.file, "r");
                } catch (FileNotFoundException e) {
                    this.listener.fileNotFound();
                    reader2 = reader;
                }
                if (reader2 == null) {
                    try {
                        try {
                            try {
                                Thread.sleep(this.delay);
                            } catch (Exception e2) {
                                e = e2;
                                this.listener.handle(e);
                                IOUtils.closeQuietly(reader2);
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (InterruptedException e3) {
                    }
                } else {
                    position = this.end ? this.file.length() : 0L;
                    last = System.currentTimeMillis();
                    reader2.seek(position);
                }
                th = th;
            } catch (Exception e4) {
                e = e4;
                reader2 = reader;
                this.listener.handle(e);
                IOUtils.closeQuietly(reader2);
                return;
            } catch (Throwable th2) {
                th = th2;
                reader2 = reader;
            }
            IOUtils.closeQuietly(reader2);
            throw th;
        }
        while (this.run) {
            long length = this.file.length();
            if (length < position) {
                this.listener.fileRotated();
                RandomAccessFile save = reader;
                try {
                    reader2 = new RandomAccessFile(this.file, "r");
                    position = 0;
                } catch (FileNotFoundException e5) {
                    reader2 = reader;
                }
                try {
                    IOUtils.closeQuietly(save);
                    reader = reader2;
                } catch (FileNotFoundException e6) {
                    this.listener.fileNotFound();
                    reader = reader2;
                }
            } else {
                if (length > position) {
                    last = System.currentTimeMillis();
                    position = readLines(reader);
                } else if (FileUtils.isFileNewer(this.file, last)) {
                    reader.seek(0L);
                    last = System.currentTimeMillis();
                    position = readLines(reader);
                }
                try {
                    Thread.sleep(this.delay);
                } catch (InterruptedException e7) {
                }
            }
        }
        IOUtils.closeQuietly(reader);
    }

    public void stop() {
        this.run = false;
    }

    private long readLines(RandomAccessFile reader) throws IOException {
        String line = reader.readLine();
        while (line != null) {
            this.listener.handle(line);
            line = reader.readLine();
        }
        return reader.getFilePointer();
    }
}
